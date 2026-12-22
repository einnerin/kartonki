package com.example.kartonki.data.db

import androidx.room.Room
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import kotlinx.coroutines.runBlocking
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith

/**
 * Real-SQLite check of the progress write path on a FRESH schema (as on a new
 * install — Room-created tables, no migration DEFAULTs). Regression for the v45
 * bug where insertIfAbsent silently inserted nothing and no answer was saved.
 */
@RunWith(AndroidJUnit4::class)
class ProgressDaoTest {

    private lateinit var db: AppDatabase

    @Before
    fun setUp() {
        db = Room.inMemoryDatabaseBuilder(
            InstrumentationRegistry.getInstrumentation().targetContext,
            AppDatabase::class.java,
        ).allowMainThreadQueries().build()
    }

    @After
    fun tearDown() = db.close()

    @Test
    fun studyAnswer_onFreshSchema_createsAndUpdatesRow() = runBlocking {
        val dao = db.progressDao()
        dao.insertIfAbsent(42L)
        dao.applyStudyResult(42L, correctDelta = 1, incorrectDelta = 0, level = 1, nextReviewAt = 1000L)

        val row = dao.getProgress(42L)
        assertNotNull("insertIfAbsent must create the row on a fresh schema", row)
        assertEquals(1, row!!.correctCount)
        assertEquals(1, row.level)
        assertFalse(row.isMastered)
    }

    @Test
    fun pvpAnswer_onFreshSchema_isCounted() = runBlocking {
        val dao = db.progressDao()
        dao.insertIfAbsent(7L)
        dao.applyPvpResult(7L, correctDelta = 0, incorrectDelta = 1, pvpCorrectDelta = 0, pvpIncorrectDelta = 1)

        val row = dao.getProgress(7L)
        assertNotNull(row)
        assertEquals(1, row!!.incorrectCount)
        assertEquals(1, row.pvpIncorrectCount)
    }
}
