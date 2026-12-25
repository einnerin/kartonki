package com.example.kartonki.ui.screen.study

import androidx.compose.foundation.layout.heightIn
import androidx.compose.material3.TextButton
import androidx.compose.ui.text.AnnotatedString
import com.example.kartonki.ui.component.QuestionLayout
import com.example.kartonki.ui.component.withSense
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.draw.clip
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDirection
import androidx.compose.ui.unit.sp
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.kartonki.domain.model.StudyQuizType
import com.example.kartonki.domain.model.StudyStep
import com.example.kartonki.ui.theme.LocalAppStrings
import com.example.kartonki.ui.theme.LocalAutoSpeak
import com.example.kartonki.ui.theme.LocalTtsManager
import com.example.kartonki.ui.theme.CONTRAST_LARGE_TEXT
import com.example.kartonki.ui.theme.readable

private val ColorCorrect       = Color(0xFF66BB6A)
private val ColorCorrectBorder = Color(0xFF4CAF50)
private val ColorIncorrect     = Color(0xFFEF5350)
private val ColorIncorrectBorder = Color(0xFFC62828)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StudySessionScreen(
    onNavigateBack: () -> Unit,
    onNavigateHome: () -> Unit,
    viewModel: StudySessionViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val onBack = lessonExitGuard(uiState.isUnderWay, onExit = onNavigateBack)

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(LocalAppStrings.current.studyTitle) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = LocalAppStrings.current.back)
                    }
                },
            )
        },
    ) { innerPadding ->
        Box(modifier = Modifier.fillMaxSize().padding(innerPadding)) {
            when {
                uiState.isLoading -> CircularProgressIndicator(Modifier.align(Alignment.Center))
                uiState.isEmpty -> EmptyContent(Modifier.align(Alignment.Center), onNavigateBack)
                uiState.allWordsKnown -> AllKnownContent(
                    onStudyAll = { viewModel.loadSession(includeKnown = true) },
                    onBack = onNavigateBack,
                    modifier = Modifier.align(Alignment.Center).padding(24.dp),
                )
                uiState.isSessionComplete -> SessionCompleteContent(
                    correctCount = uiState.correctCount,
                    incorrectCount = uiState.incorrectCount,
                    knownCount = uiState.knownCount,
                    onNewSession = { viewModel.loadSession() },
                    onNavigateHome = onNavigateHome,
                    modifier = Modifier.fillMaxSize().padding(24.dp),
                )
                else -> Column(Modifier.fillMaxSize()) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(4.dp)
                            .clip(RoundedCornerShape(2.dp))
                            .background(MaterialTheme.colorScheme.surfaceVariant),
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth(uiState.progress)
                                .fillMaxHeight()
                                .background(MaterialTheme.colorScheme.primary),
                        )
                    }
                    Text(
                        text = "${uiState.currentStepIndex + 1} / ${uiState.totalSteps}",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.align(Alignment.End).padding(end = 16.dp, top = 2.dp),
                    )
                    // weight(1f) instead of fillMaxSize: in a Column the latter
                    // requests infinite height and forces an extra measurement
                    // pass, while weight(1f) cleanly takes the space remaining
                    // after the progress bar and counter.
                    when (val step = uiState.currentStep) {
                        is StudyStep.Quiz -> QuizContent(
                            step = step,
                            answerState = uiState.answerState,
                            onOptionSelected = { viewModel.onMultipleChoiceAnswer(it) },
                            onContinue = { viewModel.onAnsweredContinue() },
                            onKnowWord = { viewModel.onKnowWord() },
                            onDispute = { viewModel.onDisputeAnswer() },
                            modifier = Modifier
                                .fillMaxWidth()
                                .weight(1f)
                                .padding(16.dp),
                        )
                        null -> {}
                    }
                }
            }
        }
    }
}

@Composable
internal fun QuizContent(
    step: StudyStep.Quiz,
    answerState: AnswerState,
    onOptionSelected: (String) -> Unit,
    onContinue: () -> Unit,
    modifier: Modifier = Modifier,
    /** «Я знаю это слово» — set lessons only (null hides it, e.g. in problem words). */
    onKnowWord: (() -> Unit)? = null,
    /** «Мой ответ тоже правильный» after a wrong answer — set lessons only (null hides it). */
    onDispute: (() -> Unit)? = null,
) {
    val answered = answerState as? AnswerState.Answered
    val s = LocalAppStrings.current
    val ttsManager = LocalTtsManager.current
    val autoSpeak = LocalAutoSpeak.current

    val isHebrew = step.word.languagePair.startsWith("he")
    // Options are RTL when they contain Hebrew words or Hebrew definitions.
    val isHebrewOptionsRtl = isHebrew && step.type in setOf(
        StudyQuizType.MULTIPLE_CHOICE_REVERSE_TRANSLATION,
        StudyQuizType.MULTIPLE_CHOICE_DEFINITION,
        StudyQuizType.MULTIPLE_CHOICE_WORD_FROM_DEF,
        StudyQuizType.MULTIPLE_CHOICE_WORD_FROM_DEF_NATIVE,
        StudyQuizType.FILL_IN_BLANK,
    )

    Column(modifier = modifier) {
        QuestionLayout(
            questionKey = step,
            modifier = Modifier.weight(1f),
            question = {
                val label = when (step.type) {
                    StudyQuizType.MULTIPLE_CHOICE_TRANSLATION          -> s.studyQTranslation
                    StudyQuizType.MULTIPLE_CHOICE_REVERSE_TRANSLATION  -> s.studyQReverseTranslation
                    StudyQuizType.MULTIPLE_CHOICE_DEFINITION           -> s.studyQDefinition
                    StudyQuizType.MULTIPLE_CHOICE_DEFINITION_NATIVE    -> s.studyQDefinitionNative
                    StudyQuizType.MULTIPLE_CHOICE_WORD_FROM_DEF        -> s.studyQWordFromDef
                    StudyQuizType.MULTIPLE_CHOICE_WORD_FROM_DEF_NATIVE -> s.studyQWordFromDefNative
                    StudyQuizType.FILL_IN_BLANK                        -> s.studyQFillBlank
                }
                Text(
                    text = label,
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.SemiBold,
                )
                // Question is RTL for all types where the question text is primarily Hebrew:
                // translation (word.original), definition (word.original or word.definition),
                // word-from-def (word.definition), fill-in-blank (word.example).
                // Excluded: DEFINITION_NATIVE (question = Russian), WORD_FROM_DEF_NATIVE (Russian).
                val isHebrewQuestionRtl = isHebrew && step.type in setOf(
                    StudyQuizType.MULTIPLE_CHOICE_TRANSLATION,
                    StudyQuizType.MULTIPLE_CHOICE_DEFINITION,
                    StudyQuizType.MULTIPLE_CHOICE_DEFINITION_NATIVE,
                    StudyQuizType.MULTIPLE_CHOICE_WORD_FROM_DEF,
                    StudyQuizType.FILL_IN_BLANK,
                )
                Surface(
                    color = MaterialTheme.colorScheme.surfaceVariant,
                    shape = MaterialTheme.shapes.medium,
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    // Force the question-card's layout direction explicitly. textDirection
                    // on the Text style alone is unreliable when the string starts with
                    // neutral chars (e.g. FILL_IN_BLANK begins with the underscore blank
                    // "_____ tahanat haotobus?" — without an explicit layout direction
                    // the paragraph renders LTR-aligned, putting the blank on the left
                    // instead of at the right where the Hebrew sentence logically begins).
                    val questionDirection =
                        if (isHebrewQuestionRtl) LayoutDirection.Rtl else LayoutDirection.Ltr
                    CompositionLocalProvider(LocalLayoutDirection provides questionDirection) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier.padding(horizontal = 20.dp, vertical = 24.dp),
                        ) {
                            // Sense hint («key (в музыке)») only when the prompt IS the foreign
                            // word — not for reverse translation / definitions / sentences.
                            val questionIsForeignWord = step.type in setOf(
                                StudyQuizType.MULTIPLE_CHOICE_TRANSLATION,
                                StudyQuizType.MULTIPLE_CHOICE_DEFINITION,
                                StudyQuizType.MULTIPLE_CHOICE_DEFINITION_NATIVE,
                            )
                            Text(
                                text = if (questionIsForeignWord) withSense(step.question, step.word.senseNote)
                                       else AnnotatedString(step.question),
                                style = MaterialTheme.typography.headlineMedium.copy(
                                    textDirection = if (isHebrewQuestionRtl) TextDirection.Rtl else TextDirection.Ltr,
                                ),
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurface,
                                textAlign = TextAlign.Center,
                            )
                        }
                    }
                }
                if (answered != null) {
                    TranslationPanel(
                        original = step.word.original,
                        senseNote = step.word.senseNote,
                        translation = step.word.translation,
                        transliteration = if (isHebrew) null else step.word.transliteration,
                        languagePair = step.word.languagePair,
                        isCorrect = answered.isCorrect || answered.disputed,
                        isRtl = isHebrew,
                    )
                    if (!answered.isCorrect && onDispute != null) {
                        if (answered.disputed) {
                            Text(
                                "Засчитано как правильный ответ. Спасибо — этот вариант больше не появится, а мы поправим задание.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                textAlign = TextAlign.Center,
                                modifier = Modifier.fillMaxWidth(),
                            )
                        } else {
                            TextButton(
                                onClick = onDispute,
                                modifier = Modifier.fillMaxWidth().heightIn(min = 48.dp),
                            ) {
                                Text(
                                    "Мой ответ тоже правильный",
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                )
                            }
                        }
                    }
                }
            },
            options = {
                MultipleChoiceSection(
                    options = step.options,
                    answered = answered,
                    optionsRtl = isHebrewOptionsRtl,
                    onOptionSelected = {
                        onOptionSelected(it)
                        if (autoSpeak) ttsManager?.speak(step.word.original, step.word.languagePair)
                    },
                )
            },
        )
        // Same height before and after the answer, so the options don't move.
        Box(
            modifier = Modifier.fillMaxWidth().padding(top = 8.dp).height(52.dp),
            contentAlignment = Alignment.Center,
        ) {
            if (answered != null) {
                Button(onClick = onContinue, modifier = Modifier.fillMaxSize()) {
                    Text(s.studyContinue)
                }
            } else if (onKnowWord != null) {
                TextButton(onClick = onKnowWord, modifier = Modifier.fillMaxSize()) {
                    Text(
                        "✓  Я знаю это слово — не показывать",
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }
        }
    }
}

@Composable
private fun MultipleChoiceSection(
    options: List<String>,
    answered: AnswerState.Answered?,
    optionsRtl: Boolean = false,
    onOptionSelected: (String) -> Unit,
) {
    // Force the options' layout direction explicitly. Same reason as the
    // question card (StudySessionScreen): textDirection style alone is
    // unreliable when strings start with neutral chars or contain multi-word
    // Hebrew that should flow RTL. Wrapping the entire Column in
    // LocalLayoutDirection=Rtl makes each option button reliably right-aligned
    // (and the Text inside RTL-flowed).
    val optionsLayoutDirection =
        if (optionsRtl) LayoutDirection.Rtl else LayoutDirection.Ltr
    CompositionLocalProvider(LocalLayoutDirection provides optionsLayoutDirection) {
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            options.forEach { option ->
                val isCorrect  = answered != null && option.equals(answered.correctAnswer, ignoreCase = true)
                val isSelected = answered != null && option.equals(answered.selectedAnswer, ignoreCase = true)
                val isWrong    = isSelected && !isCorrect

                val (bgColor, borderColor, textColor) = when {
                    answered == null -> Triple(
                        MaterialTheme.colorScheme.surfaceVariant,
                        MaterialTheme.colorScheme.outline,
                        MaterialTheme.colorScheme.onSurface,
                    )
                    isCorrect -> Triple(ColorCorrect.copy(alpha = 0.22f), ColorCorrectBorder, ColorCorrect.readable())
                    isWrong   -> Triple(ColorIncorrect.copy(alpha = 0.22f), ColorIncorrectBorder, ColorIncorrect.readable())
                    else      -> Triple(
                        MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f),
                        MaterialTheme.colorScheme.outline.copy(alpha = 0.3f),
                        MaterialTheme.colorScheme.onSurface.copy(alpha = 0.35f),
                    )
                }

                OutlinedButton(
                    onClick = { onOptionSelected(option) },
                    enabled = answered == null,
                    shape = RoundedCornerShape(12.dp),
                    border = androidx.compose.foundation.BorderStroke(
                        width = if (isCorrect || isWrong) 2.dp else 1.dp,
                        color = borderColor,
                    ),
                    colors = ButtonDefaults.outlinedButtonColors(
                        containerColor = bgColor,
                        contentColor = textColor,
                        disabledContainerColor = bgColor,
                        disabledContentColor = textColor,
                    ),
                    modifier = Modifier.fillMaxWidth().heightIn(min = 52.dp),
                ) {
                    Text(
                        text = option,
                        textAlign = TextAlign.Center,
                        style = MaterialTheme.typography.bodyLarge.copy(
                            textDirection = if (optionsRtl) TextDirection.Rtl else TextDirection.Ltr,
                        ),
                        fontWeight = if (isCorrect || isWrong) FontWeight.Bold else FontWeight.Normal,
                    )
                }
            }
        }
    }
}

@Composable
private fun TranslationPanel(
    original: String,
    senseNote: String? = null,
    translation: String,
    transliteration: String? = null,
    languagePair: String,
    isCorrect: Boolean,
    isRtl: Boolean = false,
) {
    val ttsManager = LocalTtsManager.current
    val accentColor = if (isCorrect) ColorCorrect else ColorIncorrect
    val bgColor     = accentColor.copy(alpha = 0.15f)
    val borderColor = if (isCorrect) ColorCorrectBorder else ColorIncorrectBorder

    Surface(
        color = bgColor,
        shape = RoundedCornerShape(12.dp),
        border = BorderStroke(1.dp, borderColor.copy(alpha = 0.6f)),
        modifier = Modifier.fillMaxWidth(),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp),
        ) {
            // ── Слово + кнопка озвучки ───────────────────────────────────────
            // Для иврита всё содержимое (слово, транслитерация, перевод)
            // прижимается к правому краю — визуально согласованный блок.
            // Кнопка 🔊 всегда справа физически (привычное место).
            val textAlign = if (isRtl) TextAlign.Right else TextAlign.Left
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = withSense(original, senseNote),
                    style = MaterialTheme.typography.titleLarge.copy(
                        textDirection = if (isRtl) TextDirection.Rtl else TextDirection.Ltr,
                    ),
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface,
                    textAlign = textAlign,
                    modifier = Modifier.weight(1f),
                )
                if (ttsManager != null) {
                    IconButton(
                        onClick = { ttsManager.speak(original, languagePair) },
                        modifier = Modifier.size(32.dp),
                    ) {
                        Text("🔊", fontSize = 16.sp)
                    }
                }
            }

            // ── Транслитерация (если есть) ──────────────────────────────────
            if (transliteration != null) {
                Text(
                    text = transliteration,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f),
                    textAlign = textAlign,
                    modifier = Modifier.fillMaxWidth(),
                )
            }

            // ── Перевод во всю ширину ───────────────────────────────────────
            Text(
                text = translation,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = accentColor.readable(),
                textAlign = textAlign,
                modifier = Modifier.fillMaxWidth(),
            )
        }
    }
}

@Composable
private fun SessionCompleteContent(
    correctCount: Int,
    incorrectCount: Int,
    knownCount: Int,
    onNewSession: () -> Unit,
    onNavigateHome: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val s = LocalAppStrings.current
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {
        Text("🎉", style = MaterialTheme.typography.displayLarge)
        Spacer(Modifier.height(16.dp))
        Text(
            text = s.studySessionComplete,
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold, textAlign = TextAlign.Center,
        )
        Spacer(Modifier.height(24.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(32.dp)) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text("$correctCount", style = MaterialTheme.typography.displaySmall,
                    color = ColorCorrect.readable(CONTRAST_LARGE_TEXT), fontWeight = FontWeight.Bold)
                Text(s.studyCorrectLabel,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text("$incorrectCount", style = MaterialTheme.typography.displaySmall,
                    color = ColorIncorrect.readable(CONTRAST_LARGE_TEXT), fontWeight = FontWeight.Bold)
                Text(s.studyIncorrectLabel,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
        if (knownCount > 0) {
            Spacer(Modifier.height(16.dp))
            Text(
                "Отмечено как знакомые: $knownCount — больше не попадутся в уроках этого набора",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center,
            )
        }
        Spacer(Modifier.height(40.dp))
        Button(onClick = onNewSession, modifier = Modifier.fillMaxWidth()) {
            Text(s.studyNewSession)
        }
        Spacer(Modifier.height(12.dp))
        // "На главную" must really go Home — popBackStack only returned to the set screen.
        OutlinedButton(onClick = onNavigateHome, modifier = Modifier.fillMaxWidth()) {
            Text(s.studyBackHome)
        }
    }
}

/** Every word of the set is marked «знаю». */
@Composable
private fun AllKnownContent(onStudyAll: () -> Unit, onBack: () -> Unit, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        Text("✓", style = MaterialTheme.typography.displayMedium, color = ColorCorrect.readable(CONTRAST_LARGE_TEXT))
        Text(
            "Все слова этого набора отмечены как знакомые",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center,
        )
        Text(
            "Вернуть отдельные слова в изучение можно в списке слов набора.",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center,
        )
        Button(onClick = onStudyAll, modifier = Modifier.fillMaxWidth()) { Text("Повторить все слова") }
        OutlinedButton(onClick = onBack, modifier = Modifier.fillMaxWidth()) { Text("Назад") }
    }
}

@Composable
private fun EmptyContent(modifier: Modifier = Modifier, onBack: () -> Unit) {
    val s = LocalAppStrings.current
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        Text(s.studyNoWords, textAlign = TextAlign.Center)
        OutlinedButton(onClick = onBack) { Text(s.studyBack) }
    }
}
