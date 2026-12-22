package com.example.kartonki.data.repository

import com.example.kartonki.data.db.dao.ProgressDao
import com.example.kartonki.data.db.dao.PvpMatchDao
import com.example.kartonki.data.db.dao.StudyStreakDao
import com.example.kartonki.data.db.dao.WordDao
import com.example.kartonki.data.db.entity.PvpMatchEntity
import com.example.kartonki.domain.model.PlayerStats
import com.example.kartonki.domain.model.Rarity
import com.example.kartonki.domain.model.Word
import com.example.kartonki.domain.model.WordStat
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class StatsRepository @Inject constructor(
    private val progressDao: ProgressDao,
    private val studyStreakDao: StudyStreakDao,
    private val pvpMatchDao: PvpMatchDao,
    private val wordDao: WordDao,
) {
    /** [learnedThreshold] — the «изучено» setting, see StudyConstants.isLearned. */
    suspend fun getPlayerStats(learnedThreshold: Int = 1): PlayerStats {
        val allProgress = progressDao.getAll()
        val totalCorrect   = allProgress.sumOf { it.correctCount }
        val totalIncorrect = allProgress.sumOf { it.incorrectCount }
        val totalAnswers   = totalCorrect + totalIncorrect
        val accuracy       = if (totalAnswers > 0) totalCorrect.toFloat() / totalAnswers else 0f
        val wordsLearned   = allProgress.count {
            com.example.kartonki.ui.screen.study.StudyConstants.isLearned(it.level, learnedThreshold)
        }

        val sortedDays = studyStreakDao.getAll().map { it.date }.sorted()
        val currentStreak = calculateCurrentStreak(sortedDays.sortedDescending())
        val longestStreak = calculateLongestStreak(sortedDays)

        val pvp = computePvpStats(pvpMatchDao.getAll())

        return PlayerStats(
            wordsLearned  = wordsLearned,
            accuracy      = accuracy,
            currentStreak = currentStreak,
            longestStreak = longestStreak,
            pvpWins       = pvp.wins,
            pvpLosses     = pvp.losses,
            pvpDraws      = pvp.draws,
            bestPvpScore  = pvp.bestScore,
        )
    }

    /** Aggregated PvP counters — extracted as a pure function for unit testing. */
    internal data class PvpStats(val wins: Int, val losses: Int, val draws: Int, val bestScore: Int)

    /**
     * Aggregate device-owner PvP record from raw match rows.
     *
     * Wins/losses are derived from [PvpMatchEntity.deviceOwnerIndex] (role), NOT
     * name comparison — the old `winnerName == player1Name` flipped wins into
     * losses whenever both players were called "Игрок" (default pass-and-play).
     * Legacy rows with deviceOwnerIndex = null are skipped: we can't reconstruct
     * who the device owner was, so they don't contribute to either counter.
     *
     * Draws still come from `winnerName == null` (covers both legacy and new
     * draw rows). bestScore is the device owner's own best across role-known
     * matches — for online PvP where the client was P2 this used to incorrectly
     * report the opponent's high.
     */
    internal companion object {
        internal fun computePvpStats(matches: List<PvpMatchEntity>): PvpStats {
            val withRole = matches.filter { it.deviceOwnerIndex != null }
            fun myScore(m: PvpMatchEntity)  = if (m.deviceOwnerIndex == 0) m.player1Score else m.player2Score
            fun oppScore(m: PvpMatchEntity) = if (m.deviceOwnerIndex == 0) m.player2Score else m.player1Score
            return PvpStats(
                wins      = withRole.count { myScore(it) > oppScore(it) },
                losses    = withRole.count { myScore(it) < oppScore(it) },
                draws     = matches.count { it.winnerName == null },
                bestScore = withRole.maxOfOrNull(::myScore) ?: 0,
            )
        }
    }

    suspend fun getWordStats(): List<WordStat> {
        val allProgress = progressDao.getAll()
        if (allProgress.isEmpty()) return emptyList()
        // Fetch ONLY the words referenced by progress, not all ~17k seeded words.
        // For a typical user with a few hundred attempted words, this drops the
        // memory footprint of this call by an order of magnitude.
        val wordMap = wordDao.getWordsByIds(allProgress.map { it.wordId })
            .associateBy { it.id }

        return allProgress.mapNotNull { progress ->
            val word   = wordMap[progress.wordId] ?: return@mapNotNull null
            val rarity = runCatching { Rarity.valueOf(word.rarity) }.getOrElse { Rarity.COMMON }
            val total     = progress.correctCount + progress.incorrectCount
            val errorRate = if (total > 0) progress.incorrectCount.toFloat() / total else 0f
            WordStat(
                wordId       = word.id,
                original     = word.original,
                translation  = word.translation,
                rarity       = rarity,
                encounters   = total,
                errorRate    = errorRate,
                level        = progress.level,
                nextReviewAt = progress.nextReviewAt,
            )
        }
    }

    /**
     * Filters all progress rows by the "problem" criteria — high error rate
     * and enough wrong answers — and returns matching (errorRate, word) pairs
     * sorted worst-first. No `take` here: callers decide whether to limit.
     *
     * Both [getProblemWords] and [getProblemWordCount] funnel through this so
     * the count never disagrees with the displayed list.
     */
    private suspend fun problemPairs(
        source: String,
        languagePair: String,
        minErrors: Int,
        minErrorRate: Float,
        dismissedIds: Set<Long>,
    ): List<Pair<Float, com.example.kartonki.data.db.entity.WordEntity>> {
        val allProgress = progressDao.getAll()
        // Filter on progress alone first — we don't need WordEntity to decide
        // whether a row qualifies as "problem". Drops the candidate set to a
        // handful before we touch the words table.
        val candidates = allProgress.mapNotNull { p ->
            if (p.wordId in dismissedIds) return@mapNotNull null
            if (p.isMastered) return@mapNotNull null   // mastered → out of the problem list (history kept)
            val (encounters, errors) = when (source) {
                "pve_only" -> {
                    // maxOf(0, …) — guards against pvpCount > totalCount
                    // due to a race between PvE and PvP write paths. Without
                    // it errorRate could become negative or NaN.
                    val pveCorrect   = maxOf(0, p.correctCount - p.pvpCorrectCount)
                    val pveIncorrect = maxOf(0, p.incorrectCount - p.pvpIncorrectCount)
                    (pveCorrect + pveIncorrect) to pveIncorrect
                }
                "pvp_only" -> {
                    (p.pvpCorrectCount + p.pvpIncorrectCount) to p.pvpIncorrectCount
                }
                else -> (p.correctCount + p.incorrectCount) to p.incorrectCount
            }
            // N WRONG answers (the setting «Неверных ответов для попадания в список ошибок»),
            // not N answers of any kind: otherwise 1 slip out of 2 answers already
            // qualified. The error-rate guard keeps well-known words out.
            if (errors < minErrors) return@mapNotNull null
            val errorRate = errors.toFloat() / encounters
            if (errorRate <= minErrorRate) return@mapNotNull null
            Triple(p.wordId, errorRate, Unit)
        }
        if (candidates.isEmpty()) return emptyList()

        // Single batched lookup for the surviving words.
        val wordMap = wordDao.getWordsByIds(candidates.map { it.first })
            .associateBy { it.id }
        // Keep only words of the selected study language — "работа над ошибками"
        // must match the chosen language, not mix en-ru and he-ru mistakes.
        return candidates.mapNotNull { (wid, rate, _) ->
            wordMap[wid]?.takeIf { it.languagePair == languagePair }?.let { rate to it }
        }.sortedByDescending { it.first }
    }

    /**
     * Returns up to [limit] words with a high error rate (> [minErrorRate]) and
     * at least [minErrors] wrong answers, sorted worst-first.
     *
     * @param source "both" | "pve_only" | "pvp_only"
     * @param dismissedIds word IDs the user permanently removed from the
     *   problem-words list (via trash button in ProblemWordsListScreen).
     *   These are filtered out regardless of their error rate.
     */
    suspend fun getProblemWords(
        source: String = "both",
        languagePair: String,
        minErrors: Int = 2,
        minErrorRate: Float = 0.30f,
        limit: Int = 25,
        dismissedIds: Set<Long> = emptySet(),
    ): List<Word> {
        return problemPairs(source, languagePair, minErrors, minErrorRate, dismissedIds)
            .take(limit)
            .map { (_, entity) ->
                val rarity = runCatching { Rarity.valueOf(entity.rarity) }.getOrElse { Rarity.COMMON }
                Word(
                    id              = entity.id,
                    original        = entity.original,
                    translation     = entity.translation,
                    definition      = entity.definition,
                    example         = entity.example,
                    rarity          = rarity,
                    languagePair    = entity.languagePair,
                    pos             = entity.pos,
                    semanticGroup   = entity.semanticGroup,
                    transliteration = entity.transliteration,
                    definitionNative = entity.definitionNative,
                    exampleNative   = entity.exampleNative,
                    isFillInBlankSafe = entity.isFillInBlankSafe,
                    fillInBlankExclusions = entity.fillInBlankExclusions,
                )
            }
    }

    /**
     * Returns the TOTAL number of problem words — not capped by any list-level
     * limit. The list screen pages by 200, but the count above the list (and
     * the chip on the study screen) must reflect reality, otherwise users see
     * "25 проблемных" while the list shows 50+.
     */
    suspend fun getProblemWordCount(
        source: String = "both",
        languagePair: String,
        minErrors: Int = 2,
        minErrorRate: Float = 0.30f,
        dismissedIds: Set<Long> = emptySet(),
    ): Int = problemPairs(source, languagePair, minErrors, minErrorRate, dismissedIds).size

    private fun calculateCurrentStreak(sortedDesc: List<Long>): Int {
        if (sortedDesc.isEmpty()) return 0
        var streak      = 0
        var expectedDay = localEpochDay(todayMs())
        for (day in sortedDesc) {
            val d = localEpochDay(day)
            when {
                d == expectedDay -> { streak++; expectedDay-- }
                d <  expectedDay -> return streak   // gap → streak ends
                // d > expectedDay: duplicate entry for an already-counted day → skip
            }
        }
        return streak
    }

    private fun calculateLongestStreak(sortedAsc: List<Long>): Int {
        if (sortedAsc.isEmpty()) return 0
        var longest = 1
        var current = 1
        for (i in 1 until sortedAsc.size) {
            when (localEpochDay(sortedAsc[i]) - localEpochDay(sortedAsc[i - 1])) {
                0L   -> { /* same-day duplicate → neither extends nor breaks the run */ }
                1L   -> { current++; if (current > longest) longest = current }
                else -> current = 1
            }
        }
        return longest
    }

}
