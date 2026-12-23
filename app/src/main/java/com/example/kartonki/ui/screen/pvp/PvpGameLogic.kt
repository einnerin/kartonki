package com.example.kartonki.ui.screen.pvp

import com.example.kartonki.domain.model.Word
import com.example.kartonki.domain.quiz.QuizBuilder

/**
 * Quiz data produced by [PvpGameLogic.buildQuiz]. Shared between local and online PvP.
 */
data class PvpQuiz(
    val playedCard: Word,
    val question: String,
    val questionLabel: String,
    val options: List<String>,
    val correctAnswer: String,
)

/**
 * Pure, stateless game logic shared between local pass-and-play and online PvP.
 * All functions are side-effect-free and deterministic (except the random shuffles).
 */
object PvpGameLogic {

    const val HAND_SIZE = 10
    const val TIMER_DURATION = 30
    const val AFK_LIMIT = 3
    const val TIMER_TICK_MS = 1000L
    const val WRONG_ANSWER_DELAY_MS = 800L

    fun buildHand(cards: List<Word>): List<Word> =
        if (cards.size <= HAND_SIZE) cards.shuffled()
        else cards.shuffled().take(HAND_SIZE)

    fun streakToMultiplier(streak: Int): Int = when {
        streak >= 15 -> 4
        streak >= 10 -> 3
        streak >= 5  -> 2
        else         -> 1
    }

    /**
     * Returns distractor candidates ordered by semantic similarity:
     *  tier1 = same pos + same semanticGroup (best distractors)
     *  tier2 = same pos, different semanticGroup
     *  tier3 = different pos (fallback)
     */
    fun pickDistractors(word: Word, allWords: List<Word>): List<Word> {
        // Other senses of the same word and synonyms are never distractors (two correct
        // answers) — see QuizBuilder.canDistract.
        val candidates = allWords.filter { QuizBuilder.canDistract(word, it) }
        if (word.pos == null && word.semanticGroup == null) return candidates.shuffled()
        val tier1 = candidates.filter { it.pos == word.pos && it.semanticGroup == word.semanticGroup }.shuffled()
        val tier2 = candidates.filter { it.pos == word.pos && it.semanticGroup != word.semanticGroup }.shuffled()
        val tier3 = candidates.filter { it.pos != word.pos }.shuffled()
        return QuizBuilder.varietyWindow(tier1 + tier2 + tier3)
    }

    /**
     * Builds a quiz for [word] using [allWords] as the distractor pool.
     * Randomly picks from translation / definition / fill_blank based on available data.
     * Returns null if fewer than 3 distractors are available.
     *
     * Shares the single-player FILL_IN_BLANK safety guards via [QuizBuilder]:
     *  - fill_blank only when [Word.isFillInBlankSafe] AND the headword can actually
     *    be located in the example ([QuizBuilder.blankSentenceFor] != null) — the
     *    naive String.replace used before silently left the answer visible in the
     *    sentence when the example didn't contain the headword verbatim (Hebrew
     *    inflection, conjugated phrasal verbs).
     *  - fill_blank wrong options come only from the word's verified whitelist
     *    ([QuizBuilder.fillBlankWrongOptions]).
     *  - every option set is de-duplicated so synonyms never surface as two
     *    visually identical (and both-correct) choices.
     */
    fun buildQuiz(word: Word, allWords: List<Word>): PvpQuiz {
        val others = pickDistractors(word, allWords)
        // A tiny distractor pool can't fill a multiple-choice/definition/fill-blank
        // question, but translationQuiz pads with placeholders and always builds a
        // playable 4-option quiz. Falling back here (instead of returning null) keeps
        // the PvP game from freezing — a null forced the caller to stop the timer and
        // bail mid-turn with no recovery (local + online).
        if (others.size < 3) return translationQuiz(word, others)

        // Same guard as the single-player pipeline: only offer fill_blank when it's
        // flagged safe and the blank can actually be formed.
        val blankSentence = if (word.isFillInBlankSafe && word.example != null)
            QuizBuilder.blankSentenceFor(word) else null

        val candidates = buildList {
            if (!QuizBuilder.translationRevealsHeadword(word)) add("translation")
            if (word.definition != null && others.count { it.definition != null } >= 3) add("definition")
            if (blankSentence != null && QuizBuilder.fillBlankWrongOptions(word).size >= 3) add("fill_blank")
        }

        // Empty only if the translation reveals the headword and no other type fits —
        // translation is then still the least bad option.
        val chosenType = candidates.randomOrNull() ?: "translation"
        return when (chosenType) {
            "definition" -> {
                val wrongs = uniqueDistractorTexts(others, correct = word.definition!!, blocked = word.disputedOptions) { it.definition }
                if (wrongs.size < 3) return translationQuiz(word, others)
                PvpQuiz(
                    playedCard = word,
                    question = word.original,
                    questionLabel = "Выберите определение:",
                    options = (wrongs + word.definition!!).shuffled(),
                    correctAnswer = word.definition!!,
                )
            }
            "fill_blank" -> {
                // Only the word's verified whitelist — same as the lesson. Any other word may
                // also fit the blank (cardigan: «She put on her ___ because it was cold» →
                // boots, jeans …), and nobody checked it for this sentence.
                val wrongs = QuizBuilder.fillBlankWrongOptions(word).shuffled().take(3)
                if (wrongs.size < 3) return translationQuiz(word, others)
                PvpQuiz(
                    playedCard = word,
                    question = blankSentence!!,
                    questionLabel = "Выберите слово для пропуска:",
                    options = (wrongs + word.original).shuffled(),
                    correctAnswer = word.original,
                )
            }
            else -> translationQuiz(word, others)
        }
    }

    fun translationQuiz(word: Word, others: List<Word>): PvpQuiz {
        val wrongs = uniqueDistractorTexts(others, correct = word.translation, blocked = word.disputedOptions) { it.translation }
        // Pad with placeholders if the pool is too small, so we always render 4 options.
        val padded = wrongs + List(maxOf(0, 3 - wrongs.size)) { i -> "—${i + 1}" }
        return PvpQuiz(
            playedCard = word,
            question = word.original,
            questionLabel = "Выберите перевод:",
            options = (padded + word.translation).shuffled(),
            correctAnswer = word.translation,
        )
    }

    /**
     * Picks up to 3 distractor strings via [textOf], skipping nulls/blanks and any
     * duplicate of the correct answer or an already-picked distractor. Mirrors
     * QuizBuilder.uniqueDistractorTexts so PvP options are never two identical
     * (and both-correct) choices.
     */
    private inline fun uniqueDistractorTexts(
        candidates: List<Word>,
        correct: String,
        blocked: Set<String> = emptySet(),
        textOf: (Word) -> String?,
    ): List<String> {
        val seen = HashSet<String>().apply { add(QuizBuilder.optionKey(correct)); blocked.forEach { add(QuizBuilder.optionKey(it)) } }
        val result = ArrayList<String>(3)
        for (c in candidates) {
            val t = textOf(c) ?: continue
            if (t.isBlank()) continue
            if (seen.add(QuizBuilder.optionKey(t))) {
                result += t
                if (result.size == 3) break
            }
        }
        return result
    }
}
