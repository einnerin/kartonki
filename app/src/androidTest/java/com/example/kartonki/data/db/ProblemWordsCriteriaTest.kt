package com.example.kartonki.data.db

import androidx.room.Room
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import com.example.kartonki.data.db.entity.WordEntity
import com.example.kartonki.data.repository.StatsRepository
import kotlinx.coroutines.runBlocking
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith

/**
 * «Работа над ошибками»: the setting «Неверных ответов для попадания в список ошибок»
 * = N means N WRONG answers (plus the >30% error-rate guard), not N answers of any kind.
 */
@RunWith(AndroidJUnit4::class)
class ProblemWordsCriteriaTest {

    private lateinit var db: AppDatabase
    private lateinit var stats: StatsRepository

    @Before
    fun setUp() {
        db = Room.inMemoryDatabaseBuilder(
            InstrumentationRegistry.getInstrumentation().targetContext,
            AppDatabase::class.java,
        ).allowMainThreadQueries().build()
        stats = StatsRepository(db.progressDao(), db.studyStreakDao(), db.pvpMatchDao(), db.wordDao())
    }

    @After
    fun tearDown() = db.close()

    private suspend fun answer(id: Long, correct: Int, wrong: Int) {
        db.progressDao().insertIfAbsent(id)
        db.progressDao().applyStudyResult(id, correctDelta = correct, incorrectDelta = wrong, level = 0, nextReviewAt = 0L)
    }

    @Test
    fun problemList_countsWrongAnswersNotAttempts() = runBlocking {
        db.wordDao().insertAll((1L..3L).map {
            WordEntity(id = it, original = "w$it", translation = "с$it", rarity = "COMMON")
        })
        answer(1, correct = 1, wrong = 1)   // one slip in two answers
        answer(2, correct = 1, wrong = 2)   // two wrong, 67%
        answer(3, correct = 16, wrong = 4)  // four wrong, but only 20% — known word

        val ids = stats.getProblemWords(languagePair = "en-ru", minErrors = 2).map { it.id }.toSet()
        assertEquals(setOf(2L), ids)
        assertEquals(1, stats.getProblemWordCount(languagePair = "en-ru", minErrors = 2))
        // Setting = 1: a single wrong answer is enough (word 1 at 50% qualifies too).
        assertEquals(setOf(1L, 2L), stats.getProblemWords(languagePair = "en-ru", minErrors = 1).map { it.id }.toSet())
    }
}
