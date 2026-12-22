package com.example.kartonki.ui.screen.study

/** Shared spaced-repetition constants used by both study-session ViewModels. */
object StudyConstants {
    const val MAX_LEVEL = 5
    val LEVEL_INTERVALS_DAYS = intArrayOf(0, 1, 3, 7, 14, 30)
    const val MILLIS_PER_DAY = 24L * 60 * 60 * 1000

    /**
     * When the word was last answered in a lesson / problem session. Every such answer
     * sets nextReviewAt = now + LEVEL_INTERVALS_DAYS[newLevel] (and markMastered does the
     * same with MAX_LEVEL), so subtracting the level's interval recovers «now» exactly —
     * no extra column needed. Rows never answered in a lesson (PvP-only: nextReviewAt=0)
     * come out ≤ 0, i.e. oldest.
     */
    /**
     * THE definition of «изучено» (learned) everywhere — set list, set screen, player
     * stats: the word's level is at least [threshold] = the «Верных ответов, чтобы слово
     * считалось изученным» setting (default 1 → level > 0). Level is +1 per correct,
     * −1 per wrong answer, so a forgotten word stops counting. Achievements («Знаток»,
     * «Полиглот») deliberately keep their own level-3+ rule — revisit separately.
     */
    fun isLearned(level: Int, threshold: Int): Boolean =
        level >= threshold.coerceIn(1, MAX_LEVEL)

    fun lastStudiedAt(level: Int, nextReviewAt: Long): Long =
        nextReviewAt - LEVEL_INTERVALS_DAYS[level.coerceIn(0, MAX_LEVEL)] * MILLIS_PER_DAY

    /**
     * Default number of DISTINCT quiz types a word must be answered correctly in
     * across problem-word sessions before it is considered "mastered".
     *
     * Rationale: one correct answer on MULTIPLE_CHOICE_TRANSLATION (4 options)
     * is 25% guess-rate — not a reliable mastery signal. Requiring distinct
     * quiz types forces the user to recognize the word from multiple angles
     * (translation, definition, context) before we declare it learned.
     *
     * Capped per-word by the number of quiz types actually available: a word
     * with no [definition] or no [example] may only have 1-2 types possible;
     * for such words mastery = all available types answered.
     */
    const val MASTERY_DISTINCT_TYPES = 3
}
