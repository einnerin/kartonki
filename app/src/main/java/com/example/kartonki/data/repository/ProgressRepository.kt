package com.example.kartonki.data.repository

import com.example.kartonki.ui.screen.study.StudyConstants
import com.example.kartonki.data.db.dao.ProgressDao
import com.example.kartonki.data.db.entity.ProgressEntity
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ProgressRepository @Inject constructor(private val progressDao: ProgressDao) {

    suspend fun getProgress(wordId: Long): ProgressEntity? = progressDao.getProgress(wordId)

    fun getDueWords(now: Long = System.currentTimeMillis()): Flow<List<ProgressEntity>> =
        progressDao.getDueWords(now)

    suspend fun getProgressForSet(setId: Long): List<ProgressEntity> =
        progressDao.getProgressForSet(setId)

    /** Fetches progress rows for multiple words in a single query, keyed by wordId. */
    suspend fun getProgressForWords(wordIds: List<Long>): Map<Long, ProgressEntity> =
        progressDao.getProgressForWords(wordIds).associateBy { it.wordId }

    /**
     * Fetches progress for all words in the given sets in a single query.
     * Returns a map from setId → count of LEARNED words (StudyConstants.isLearned).
     */
    suspend fun getIntroducedCountsForSets(setIds: List<Long>, threshold: Int = 1): Map<Long, Int> {
        val rows = progressDao.getProgressLevelsForSets(setIds)
        val result = mutableMapOf<Long, Int>()
        for (row in rows) {
            if (StudyConstants.isLearned(row.level, threshold)) result[row.setId] = (result[row.setId] ?: 0) + 1
        }
        return result
    }

    suspend fun upsert(progress: ProgressEntity) = progressDao.upsert(progress)

    /**
     * Atomic study-result write. Counters are incremented in SQL (additive), so a
     * concurrent PvE/PvP answer on the same word can't lose an increment the way the
     * old read-modify-write `upsert` did. [level]/[nextReviewAt] are computed by the
     * caller from the current level and set absolutely (only Study mutates them).
     */
    suspend fun applyStudyResult(wordId: Long, isCorrect: Boolean, level: Int, nextReviewAt: Long) {
        progressDao.insertIfAbsent(wordId)
        progressDao.applyStudyResult(
            wordId = wordId,
            correctDelta = if (isCorrect) 1 else 0,
            incorrectDelta = if (!isCorrect) 1 else 0,
            level = level,
            nextReviewAt = nextReviewAt,
        )
    }

    /** Atomic PvP-result write — additive counter increments, no level change. */
    suspend fun applyPvpResult(wordId: Long, isCorrect: Boolean) {
        progressDao.insertIfAbsent(wordId)
        progressDao.applyPvpResult(
            wordId = wordId,
            correctDelta = if (isCorrect) 1 else 0,
            incorrectDelta = if (!isCorrect) 1 else 0,
            pvpCorrectDelta = if (isCorrect) 1 else 0,
            pvpIncorrectDelta = if (!isCorrect) 1 else 0,
        )
    }

    /** Marks a word mastered (drops it from the problem list) without erasing its mistake history. */
    suspend fun markMastered(wordId: Long, level: Int, nextReviewAt: Long) =
        progressDao.markMastered(wordId, level, nextReviewAt)

    /** «Я знаю это слово» — no check question (decided 2026-12-23: not a ranked mode). */
    suspend fun markKnown(wordId: Long) {
        progressDao.insertIfAbsent(wordId)
        progressDao.markKnown(
            wordId = wordId,
            level = StudyConstants.MAX_LEVEL,
            nextReviewAt = System.currentTimeMillis() +
                StudyConstants.LEVEL_INTERVALS_DAYS[StudyConstants.MAX_LEVEL] * StudyConstants.MILLIS_PER_DAY,
        )
    }

    suspend fun unmarkKnown(wordId: Long) = progressDao.unmarkKnown(wordId)

    suspend fun getKnownWordIdsInSet(setId: Long): Set<Long> =
        progressDao.getKnownWordIdsInSet(setId).toSet()
}
