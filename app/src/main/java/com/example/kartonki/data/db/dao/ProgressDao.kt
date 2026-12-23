package com.example.kartonki.data.db.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.kartonki.data.db.dao.SetProgressRow
import com.example.kartonki.data.db.entity.ProgressEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ProgressDao {
    @Query("SELECT * FROM progress WHERE wordId = :wordId")
    suspend fun getProgress(wordId: Long): ProgressEntity?

    @Query("SELECT * FROM progress WHERE nextReviewAt <= :now ORDER BY nextReviewAt ASC")
    fun getDueWords(now: Long): Flow<List<ProgressEntity>>

    @Query("""
        SELECT progress.* FROM progress
        INNER JOIN words ON progress.wordId = words.id
        WHERE words.setId = :setId
    """)
    suspend fun getProgressForSet(setId: Long): List<ProgressEntity>

    @Query("SELECT * FROM progress")
    suspend fun getAll(): List<ProgressEntity>

    @Query("SELECT * FROM progress WHERE wordId IN (:wordIds)")
    suspend fun getProgressForWords(wordIds: List<Long>): List<ProgressEntity>

    /**
     * Returns (setId, level) for every word in the given sets that has a progress row.
     * Used to compute "introducedWords" counts for all sets in one query.
     */
    @Query("""
        SELECT w.setId AS setId, p.level AS level, p.correctCount AS correctCount
        FROM progress p
        INNER JOIN words w ON p.wordId = w.id
        WHERE w.setId IN (:setIds)
    """)
    suspend fun getProgressLevelsForSets(setIds: List<Long>): List<SetProgressRow>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(progress: ProgressEntity)

    /**
     * Creates a zero-initialised row if none exists. Paired with the additive
     * [applyStudyResult]/[applyPvpResult] updates so callers never have to do a
     * read-modify-write of the whole row (which clobbered concurrent writes — a
     * PvE and a PvP answer on the same word could lose one of the increments).
     *
     * EVERY NOT NULL column must be listed: on a fresh install Room creates the table
     * without DEFAULTs, and `OR IGNORE` silently swallows a NOT NULL violation — the
     * row is never created and the follow-up UPDATE hits 0 rows. That is exactly how
     * isMastered (DB v45) broke all progress saving on fresh installs.
     * Guarded by RawInsertColumnsTest (JVM) and ProgressDaoTest (device).
     */
    @Query("""
        INSERT OR IGNORE INTO progress
            (wordId, correctCount, incorrectCount, level, nextReviewAt, pvpCorrectCount, pvpIncorrectCount, isMastered, isKnown)
        VALUES (:wordId, 0, 0, 0, 0, 0, 0, 0, 0)
    """)
    suspend fun insertIfAbsent(wordId: Long)

    /**
     * Additive counter increments; level/nextReviewAt set absolutely (only Study mutates them).
     * A wrong answer (incorrectDelta>0) clears isMastered so a word that becomes hard again
     * can return to the problem list.
     */
    @Query("""
        UPDATE progress SET
            correctCount   = correctCount + :correctDelta,
            incorrectCount = incorrectCount + :incorrectDelta,
            level          = CASE WHEN :incorrectDelta > 0 AND isKnown = 1 THEN COALESCE(levelBeforeKnown, :level) ELSE :level END,
            nextReviewAt   = :nextReviewAt,
            isMastered     = CASE WHEN :incorrectDelta > 0 THEN 0 ELSE isMastered END,
            isKnown        = CASE WHEN :incorrectDelta > 0 THEN 0 ELSE isKnown END,
            levelBeforeKnown = CASE WHEN :incorrectDelta > 0 THEN NULL ELSE levelBeforeKnown END
        WHERE wordId = :wordId
    """)
    suspend fun applyStudyResult(wordId: Long, correctDelta: Int, incorrectDelta: Int, level: Int, nextReviewAt: Long)

    /** PvP only touches counters — all four incremented additively. A wrong PvP answer also un-masters. */
    @Query("""
        UPDATE progress SET
            correctCount      = correctCount + :correctDelta,
            incorrectCount    = incorrectCount + :incorrectDelta,
            pvpCorrectCount   = pvpCorrectCount + :pvpCorrectDelta,
            pvpIncorrectCount = pvpIncorrectCount + :pvpIncorrectDelta,
            level             = CASE WHEN :incorrectDelta > 0 AND isKnown = 1 THEN COALESCE(levelBeforeKnown, level) ELSE level END,
            isMastered        = CASE WHEN :incorrectDelta > 0 THEN 0 ELSE isMastered END,
            isKnown           = CASE WHEN :incorrectDelta > 0 THEN 0 ELSE isKnown END,
            levelBeforeKnown  = CASE WHEN :incorrectDelta > 0 THEN NULL ELSE levelBeforeKnown END
        WHERE wordId = :wordId
    """)
    suspend fun applyPvpResult(wordId: Long, correctDelta: Int, incorrectDelta: Int, pvpCorrectDelta: Int, pvpIncorrectDelta: Int)

    /**
     * Marks a word mastered — excludes it from the problem list via isMastered and parks it
     * at max level / far next-review, WITHOUT zeroing incorrectCount (keeps accuracy honest).
     * No-op if the word has no progress row (it would have one, being a problem word).
     */
    @Query("UPDATE progress SET isMastered = 1, level = :level, nextReviewAt = :nextReviewAt WHERE wordId = :wordId")
    suspend fun markMastered(wordId: Long, level: Int, nextReviewAt: Long)

    /** «Я знаю это слово»: out of lessons, parked at [level] (max) so it counts as learned. */
    /** Remembers the current level (once — re-marking keeps the original) in levelBeforeKnown. */
    @Query("""
        UPDATE progress SET
            levelBeforeKnown = CASE WHEN isKnown = 1 THEN levelBeforeKnown ELSE level END,
            isKnown = 1, level = :level, nextReviewAt = :nextReviewAt
        WHERE wordId = :wordId
    """)
    suspend fun markKnown(wordId: Long, level: Int, nextReviewAt: Long)

    /** «Вернуть в изучение»: back into lessons AND back to the level it had before the mark. */
    @Query("""
        UPDATE progress SET
            level = CASE WHEN isKnown = 1 THEN COALESCE(levelBeforeKnown, level) ELSE level END,
            isKnown = 0, levelBeforeKnown = NULL
        WHERE wordId = :wordId
    """)
    suspend fun unmarkKnown(wordId: Long)

    @Query("""
        SELECT p.wordId FROM progress p
        INNER JOIN words w ON p.wordId = w.id
        WHERE w.setId = :setId AND p.isKnown = 1
    """)
    suspend fun getKnownWordIdsInSet(setId: Long): List<Long>

    @Query("SELECT wordId FROM progress WHERE correctCount >= 10")
    suspend fun getEarnedWordIds(): List<Long>

    @Query("SELECT COALESCE(SUM(correctCount), 0) FROM progress")
    suspend fun getTotalCorrectCount(): Long

    @Query("""
        SELECT COALESCE(SUM(p.correctCount), 0) FROM progress p
        INNER JOIN words w ON p.wordId = w.id
        WHERE w.languagePair = :languagePair
    """)
    suspend fun getTotalCorrectCountForLang(languagePair: String): Long

    @Query("""
        SELECT COUNT(*) FROM progress p
        INNER JOIN words w ON p.wordId = w.id
        WHERE p.level >= :minLevel AND w.languagePair = :languagePair
    """)
    suspend fun getWordCountAtMinLevelForLang(minLevel: Int, languagePair: String): Int

    /**
     * Number of distinct set TOPICS («Животные», «Город»…) with at least one correctly
     * answered word — the «Исследователь» achievement. Deliberately not semanticGroup:
     * a single set spans 4-5 semantic groups, so that unlocked after the very first
     * lesson; and only correct answers count, not every word merely seen.
     */
    @Query("""
        SELECT COUNT(DISTINCT s.topic) FROM progress p
        INNER JOIN words w ON p.wordId = w.id
        INNER JOIN word_sets s ON w.setId = s.id
        WHERE p.correctCount > 0 AND s.topic != '' AND w.languagePair = :languagePair
    """)
    suspend fun getLearnedTopicCountForLang(languagePair: String): Int

    /**
     * Correctly answered single words (no spaces — «police station» is a phrase, not a
     * word) at least [minLength] characters long — the «Буквоед» achievement. Used to
     * count every progress row, so one wrong answer on a long phrase unlocked it.
     */
    @Query("""
        SELECT COUNT(*) FROM progress p
        INNER JOIN words w ON p.wordId = w.id
        WHERE p.correctCount > 0 AND length(w.original) >= :minLength
          AND instr(w.original, ' ') = 0 AND w.languagePair = :languagePair
    """)
    suspend fun getLearnedLongWordCountForLang(minLength: Int, languagePair: String): Int
}
