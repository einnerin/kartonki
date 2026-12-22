package com.example.kartonki.study

import com.example.kartonki.ui.screen.study.StudyConstants
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class StudyConstantsTest {

    private val now = 1_800_000_000_000L
    private val day = StudyConstants.MILLIS_PER_DAY

    @Test fun `lastStudiedAt recovers the answer time for every level`() {
        for (level in 0..StudyConstants.MAX_LEVEL) {
            val nextReviewAt = now + StudyConstants.LEVEL_INTERVALS_DAYS[level] * day
            assertEquals("level $level", now, StudyConstants.lastStudiedAt(level, nextReviewAt))
        }
    }

    @Test fun `word missed today is more recent than a mastered word studied a month ago`() {
        // Missed today → level 0, review «now». Mastered 30 days ago → level 5, review
        // 30 days after that = also «now». Raw nextReviewAt ties; lastStudiedAt must not.
        val missedToday = StudyConstants.lastStudiedAt(level = 0, nextReviewAt = now)
        val studiedMonthAgo = now - 30 * day
        val mastered = StudyConstants.lastStudiedAt(level = 5, nextReviewAt = studiedMonthAgo + 30 * day)
        assertEquals(studiedMonthAgo, mastered)
        assertTrue(missedToday > mastered)
    }

    @Test fun `PvP-only row without lesson answers sorts as oldest`() {
        assertTrue(StudyConstants.lastStudiedAt(level = 0, nextReviewAt = 0L) <= 0L)
    }

    @Test fun `learned means level at least the threshold, default level above 0`() {
        assertTrue(!StudyConstants.isLearned(level = 0, threshold = 1))
        assertTrue(StudyConstants.isLearned(level = 1, threshold = 1))
        assertTrue(!StudyConstants.isLearned(level = 2, threshold = 3))
        assertTrue(StudyConstants.isLearned(level = 3, threshold = 3))
        // A threshold above MAX_LEVEL (old «10» option) must stay reachable.
        assertTrue(StudyConstants.isLearned(level = 5, threshold = 10))
        // Threshold 0/negative never makes level 0 count as learned.
        assertTrue(!StudyConstants.isLearned(level = 0, threshold = 0))
    }
}
