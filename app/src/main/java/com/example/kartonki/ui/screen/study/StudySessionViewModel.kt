package com.example.kartonki.ui.screen.study

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.kartonki.data.db.entity.ProgressEntity
import com.example.kartonki.data.preferences.UserPreferencesRepository
import com.example.kartonki.data.repository.AchievementRepository
import com.example.kartonki.data.repository.PackRepository
import com.example.kartonki.data.repository.ProgressRepository
import com.example.kartonki.data.repository.WordSetRepository
import com.example.kartonki.domain.model.StudyStep
import com.example.kartonki.domain.model.Word
import com.example.kartonki.ui.navigation.Route
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed class AnswerState {
    object Unanswered : AnswerState()
    data class Answered(
        val isCorrect: Boolean,
        val correctAnswer: String,
        val selectedAnswer: String,
        /** «Мой ответ тоже правильный» pressed — re-counted as correct. */
        val disputed: Boolean = false,
    ) : AnswerState()
}

data class SessionUiState(
    val isLoading: Boolean = true,
    val isEmpty: Boolean = false,
    val steps: List<StudyStep> = emptyList(),
    val currentStepIndex: Int = 0,
    val correctCount: Int = 0,
    val incorrectCount: Int = 0,
    val isSessionComplete: Boolean = false,
    /** Every word of the set is marked «знаю» — offer «Повторить все слова». */
    val allWordsKnown: Boolean = false,
    /** Words marked «Я знаю это слово» during this lesson (shown on the result screen). */
    val knownCount: Int = 0,
    val answerState: AnswerState = AnswerState.Unanswered,
) {
    val currentStep: StudyStep? get() = steps.getOrNull(currentStepIndex)
    val progress: Float get() = if (steps.isEmpty()) 0f else currentStepIndex.toFloat() / steps.size
    val totalSteps: Int get() = steps.size
    /** At least one question is behind and the lesson isn't finished — leaving loses it. */
    val isUnderWay: Boolean get() = !isLoading && !isSessionComplete && currentStep != null &&
        (currentStepIndex > 0 || answerState != AnswerState.Unanswered)
}

@HiltViewModel
class StudySessionViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val wordSetRepository: WordSetRepository,
    private val progressRepository: ProgressRepository,
    private val achievementRepository: AchievementRepository,
    private val packRepository: PackRepository,
    private val prefs: UserPreferencesRepository,
    private val analytics: com.example.kartonki.analytics.AnalyticsManager,
) : ViewModel() {

    private val setId: Long = checkNotNull(savedStateHandle[Route.StudySession.ARG_SET_ID])

    private val _uiState = MutableStateFlow(SessionUiState())
    val uiState: StateFlow<SessionUiState> = _uiState.asStateFlow()

    private val sessionStartedAtMs: Long = System.currentTimeMillis()
    private var sessionStartedLogged = false
    private var sessionFinishedLogged = false
    private var currentStepShownAtMs: Long = 0L
    private val seenWordIdsInSession = mutableSetOf<Long>()

    init {
        loadSession()
    }

    /**
     * @param includeKnown also study words marked «Я знаю это слово» («Повторить все слова»).
     * By default they are left out, so the lesson is shorter than the set.
     */
    fun loadSession(includeKnown: Boolean = false) {
        viewModelScope.launch {
            _uiState.update {
                it.copy(
                    isLoading = true,
                    isSessionComplete = false,
                    allWordsKnown = false,
                    correctCount = 0,
                    incorrectCount = 0,
                    knownCount = 0,
                    answerState = AnswerState.Unanswered,
                )
            }
            val disputes = prefs.getDisputedOptions()
            val setWords = wordSetRepository.getWordsInSet(setId)
                .map { w -> disputes[w.id]?.let { w.copy(disputedOptions = it) } ?: w }
            if (setWords.isEmpty()) {
                _uiState.update { it.copy(isLoading = false, isEmpty = true) }
                return@launch
            }
            val known = if (includeKnown) emptySet() else progressRepository.getKnownWordIdsInSet(setId)
            val words = setWords.filter { it.id !in known }
            if (words.isEmpty()) {
                _uiState.update { it.copy(isLoading = false, allWordsKnown = true) }
                return@launch
            }
            // Options come only from the word's own set (QuizBuilder.canDistract) — so the
            // pool is the whole set, incl. words marked «знаю» (they aren't asked, but stay
            // good wrong options).
            val distractorExtras = setWords.filter { it.id in known }
            // Word progress levels pick the difficulty tier of each quiz (QuizBuilder.typesForLevel):
            // a brand-new word gets translation quizzes, not an English definition.
            val levelsByWord = progressRepository.getProgressForWords(words.map { it.id })
                .mapValues { it.value.level }
            val steps = buildQuizStepsFromPrefs(
                prefs, words, distractorExtras, levelsByWord = levelsByWord,
            )
            _uiState.update {
                it.copy(isLoading = false, isEmpty = false, steps = steps, currentStepIndex = 0)
            }
            if (!sessionStartedLogged) {
                sessionStartedLogged = true
                analytics.log(
                    com.example.kartonki.analytics.AnalyticsEvent.SessionStarted(
                        mode = com.example.kartonki.analytics.SessionMode.SET_STUDY,
                        deckLevel = null,
                        deckSize = words.size,
                        deckAvgRarity = null,
                    )
                )
            }
            logWordSeenIfNew()
        }
    }

    fun onMultipleChoiceAnswer(selected: String) {
        val step = _uiState.value.currentStep as? StudyStep.Quiz ?: return
        if (_uiState.value.answerState != AnswerState.Unanswered) return
        val isCorrect = selected.equals(step.correctAnswer, ignoreCase = true)
        recordAnswer(step, isCorrect, selected)
    }

    /**
     * «Я знаю это слово»: no answer is recorded — the word leaves this lesson (all its
     * remaining steps) and future lessons of the set, and counts as learned.
     */
    fun onKnowWord() {
        val state = _uiState.value
        val step = state.currentStep as? StudyStep.Quiz ?: return
        if (state.answerState != AnswerState.Unanswered) return
        val wordId = step.word.id
        viewModelScope.launch { progressRepository.markKnown(wordId) }
        // Keep steps up to the current one, drop this word's later steps; then advance as usual.
        val idx = state.currentStepIndex
        val steps = state.steps.filterIndexed { i, s ->
            i <= idx || (s as? StudyStep.Quiz)?.word?.id != wordId
        }
        _uiState.update { it.copy(steps = steps, knownCount = it.knownCount + 1) }
        advanceStep()
    }

    /**
     * «Мой ответ тоже правильный»: the chosen wrong option also fits. The answer is re-counted
     * as correct (progress restored from before the answer, then saved as right), the option
     * is never offered for this word again, and the dispute is logged so the data gets fixed.
     */
    fun onDisputeAnswer() {
        val state = _uiState.value
        val step = state.currentStep as? StudyStep.Quiz ?: return
        val answered = state.answerState as? AnswerState.Answered ?: return
        if (answered.isCorrect || answered.disputed) return
        prefs.addDisputedOption(step.word.id, answered.selectedAnswer)
        analytics.log(
            com.example.kartonki.analytics.AnalyticsEvent.AnswerDisputed(
                wordId = step.word.id, quizType = step.type.name, option = answered.selectedAnswer,
            )
        )
        _uiState.update {
            it.copy(
                answerState = answered.copy(disputed = true),
                correctCount = it.correctCount + 1,
                incorrectCount = (it.incorrectCount - 1).coerceAtLeast(0),
            )
        }
        val wordId = step.word.id
        viewModelScope.launch {
            lastSaveJob?.join()
            val before = lastAnswerSnapshot?.takeIf { it.first == wordId }
            // Undo the wrong answer exactly, then record it as right.
            progressRepository.upsert(before?.second ?: com.example.kartonki.data.db.entity.ProgressEntity(wordId = wordId))
            saveProgress(step.word, isCorrect = true)
        }
    }

    fun onAnsweredContinue() {
        _uiState.update { it.copy(answerState = AnswerState.Unanswered) }
        advanceStep()
    }

    private fun recordAnswer(step: StudyStep.Quiz, isCorrect: Boolean, selected: String) {
        val responseMs = if (currentStepShownAtMs > 0) System.currentTimeMillis() - currentStepShownAtMs else 0L
        _uiState.update {
            it.copy(
                answerState = AnswerState.Answered(isCorrect, step.correctAnswer, selected),
                correctCount = if (isCorrect) it.correctCount + 1 else it.correctCount,
                incorrectCount = if (!isCorrect) it.incorrectCount + 1 else it.incorrectCount,
            )
        }
        analytics.log(
            com.example.kartonki.analytics.AnalyticsEvent.QuizAnswered(
                wordId = step.word.id,
                quizType = step.type.name,
                correct = isCorrect,
                responseMs = responseMs,
                distractorCount = step.options.size.coerceAtLeast(1) - 1,
                attemptNumber = 1,
            )
        )
        saveProgress(step.word, isCorrect)
    }

    private fun advanceStep() {
        val next = _uiState.value.currentStepIndex + 1
        if (next >= _uiState.value.steps.size) {
            val incorrectCount = _uiState.value.incorrectCount
            val correctCount = _uiState.value.correctCount
            val totalSteps = _uiState.value.steps.size
            _uiState.update { it.copy(isSessionComplete = true) }
            // A lesson where every word was skipped with «знаю» is not an activity: no study
            // day, no token progress — otherwise 25 taps would farm packs.
            if (correctCount + incorrectCount > 0) {
                viewModelScope.launch {
                    achievementRepository.recordStudyDay(incorrectCount)
                    packRepository.onActivityCompleted()
                }
            }
            if (!sessionFinishedLogged) {
                sessionFinishedLogged = true
                analytics.log(
                    com.example.kartonki.analytics.AnalyticsEvent.SessionFinished(
                        mode = com.example.kartonki.analytics.SessionMode.SET_STUDY,
                        durationSec = (System.currentTimeMillis() - sessionStartedAtMs) / 1000,
                        wordsReviewed = totalSteps,
                        correctCount = correctCount,
                        completed = true,
                    )
                )
            }
        } else {
            _uiState.update { it.copy(currentStepIndex = next) }
            logWordSeenIfNew()
        }
    }

    private fun logWordSeenIfNew() {
        val step = _uiState.value.currentStep ?: return
        val word = when (step) {
            is StudyStep.Quiz -> step.word
        }
        currentStepShownAtMs = System.currentTimeMillis()
        if (seenWordIdsInSession.add(word.id)) {
            analytics.log(
                com.example.kartonki.analytics.AnalyticsEvent.WordSeen(
                    wordId = word.id,
                    setId = setId.toInt(),
                    rarity = word.rarity.name,
                    languagePair = word.languagePair,
                    sessionMode = com.example.kartonki.analytics.SessionMode.SET_STUDY,
                )
            )
        }
    }

    override fun onCleared() {
        super.onCleared()
        // Если выходим без завершения — фиксируем abandon
        if (sessionStartedLogged && !sessionFinishedLogged) {
            val state = _uiState.value
            val total = state.steps.size.coerceAtLeast(1)
            val percent = ((state.currentStepIndex * 100) / total).coerceIn(0, 100)
            analytics.log(
                com.example.kartonki.analytics.AnalyticsEvent.SessionAbandoned(
                    mode = com.example.kartonki.analytics.SessionMode.SET_STUDY,
                    completedPercent = percent,
                    reason = com.example.kartonki.analytics.AbandonReason.BACK_PRESS,
                )
            )
        }
    }

    /** Progress row of the last answered word as it was BEFORE that answer (for a dispute). */
    private var lastAnswerSnapshot: Pair<Long, com.example.kartonki.data.db.entity.ProgressEntity?>? = null
    private var lastSaveJob: kotlinx.coroutines.Job? = null

    private fun saveProgress(word: Word, isCorrect: Boolean) {
        lastSaveJob = viewModelScope.launch {
            val current = progressRepository.getProgress(word.id)
            lastAnswerSnapshot = word.id to current
            val currentLevel = current?.level ?: 0
            val newLevel = if (isCorrect) minOf(currentLevel + 1, StudyConstants.MAX_LEVEL)
                           else maxOf(currentLevel - 1, 0)
            val intervalMs = StudyConstants.LEVEL_INTERVALS_DAYS[newLevel] * StudyConstants.MILLIS_PER_DAY
            progressRepository.applyStudyResult(
                wordId = word.id,
                isCorrect = isCorrect,
                level = newLevel,
                nextReviewAt = System.currentTimeMillis() + intervalMs,
            )
        }
    }
}
