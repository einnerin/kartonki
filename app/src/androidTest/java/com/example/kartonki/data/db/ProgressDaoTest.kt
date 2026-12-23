package com.example.kartonki.data.db

import androidx.room.Room
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import com.example.kartonki.data.db.entity.WordEntity
import com.example.kartonki.data.db.entity.WordSetEntity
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

    /** «Исследователь»: one set = one topic, however many semantic groups it spans. */
    @Test
    fun learnedTopicCount_countsTopicsWithCorrectAnswersOnly() = runBlocking {
        val dao = db.progressDao()
        // Set 1 «Животные» with 5 different semantic groups; sets 2..5 in other topics.
        db.wordSetDao().insertSets(
            listOf(
                WordSetEntity(id = 1, name = "Животные", topic = "Животные"),
                WordSetEntity(id = 2, name = "Город", topic = "Город"),
                WordSetEntity(id = 3, name = "Еда", topic = "Еда"),
                WordSetEntity(id = 4, name = "Спорт", topic = "Спорт"),
                WordSetEntity(id = 5, name = "Работа", topic = "Работа"),
            )
        )
        val animals = (1L..5L).map {
            WordEntity(id = it, original = "a$it", translation = "ж$it", rarity = "COMMON",
                setId = 1, semanticGroup = "group$it")
        }
        val others = (2L..5L).map {
            WordEntity(id = it * 100, original = "w$it", translation = "с$it", rarity = "COMMON", setId = it)
        }
        db.wordDao().insertAll(animals + others)

        // First lesson: every animal answered correctly → still only ONE topic.
        animals.forEach {
            dao.insertIfAbsent(it.id)
            dao.applyStudyResult(it.id, correctDelta = 1, incorrectDelta = 0, level = 1, nextReviewAt = 0L)
        }
        assertEquals(1, dao.getLearnedTopicCountForLang("en-ru"))

        // Words merely SEEN (answered wrong) in other topics don't count.
        others.forEach {
            dao.insertIfAbsent(it.id)
            dao.applyStudyResult(it.id, correctDelta = 0, incorrectDelta = 1, level = 0, nextReviewAt = 0L)
        }
        assertEquals(1, dao.getLearnedTopicCountForLang("en-ru"))

        // A correct answer in each of the other 4 topics → 5.
        others.forEach {
            dao.applyStudyResult(it.id, correctDelta = 1, incorrectDelta = 0, level = 1, nextReviewAt = 0L)
        }
        assertEquals(5, dao.getLearnedTopicCountForLang("en-ru"))
        assertEquals(0, dao.getLearnedTopicCountForLang("he-ru"))
    }

    /** «Буквоед»: a correct answer on a single long word; phrases and wrong answers don't count. */
    @Test
    fun learnedLongWordCount_needsCorrectAnswerOnSingleWord() = runBlocking {
        val dao = db.progressDao()
        db.wordDao().insertAll(
            listOf(
                WordEntity(id = 1, original = "police station", translation = "полицейский участок", rarity = "COMMON"),
                WordEntity(id = 2, original = "perspicacious", translation = "проницательный", rarity = "LEGENDARY"),
            )
        )
        listOf(1L, 2L).forEach { dao.insertIfAbsent(it) }

        // A phrase of 14 chars, answered correctly — not a word.
        dao.applyStudyResult(1L, correctDelta = 1, incorrectDelta = 0, level = 1, nextReviewAt = 0L)
        // A long word, answered WRONG — merely seen.
        dao.applyStudyResult(2L, correctDelta = 0, incorrectDelta = 1, level = 0, nextReviewAt = 0L)
        assertEquals(0, dao.getLearnedLongWordCountForLang(13, "en-ru"))

        dao.applyStudyResult(2L, correctDelta = 1, incorrectDelta = 0, level = 1, nextReviewAt = 0L)
        assertEquals(1, dao.getLearnedLongWordCountForLang(13, "en-ru"))
    }

    /** «Я знаю это слово»: marked words are found per set; a wrong answer (study or PvP) un-marks. */
    @Test
    fun knownWord_markedPerSet_andClearedByWrongAnswer() = runBlocking {
        db.wordSetDao().insertSets(listOf(WordSetEntity(id = 1, name = "A", topic = "A")))
        db.wordDao().insertAll(
            (1L..3L).map { WordEntity(id = it, original = "w$it", translation = "с$it", rarity = "COMMON", setId = 1) }
        )
        val dao = db.progressDao()
        // Marking a word with no progress row yet — as from the set's word list.
        dao.insertIfAbsent(1L); dao.markKnown(1L, level = 5, nextReviewAt = 0L)
        dao.insertIfAbsent(2L); dao.markKnown(2L, level = 5, nextReviewAt = 0L)
        assertEquals(setOf(1L, 2L), dao.getKnownWordIdsInSet(1L).toSet())
        assertEquals(5, dao.getProgress(1L)!!.level)

        dao.applyPvpResult(1L, correctDelta = 0, incorrectDelta = 1, pvpCorrectDelta = 0, pvpIncorrectDelta = 1)
        dao.applyStudyResult(2L, correctDelta = 1, incorrectDelta = 0, level = 5, nextReviewAt = 0L)
        assertEquals("wrong PvP answer must return the word to lessons; a correct one must not",
            setOf(2L), dao.getKnownWordIdsInSet(1L).toSet())

        dao.unmarkKnown(2L)
        assertEquals(emptySet<Long>(), dao.getKnownWordIdsInSet(1L).toSet())
        assertEquals("wrong answer on a marked word restores its pre-mark level", 0, dao.getProgress(1L)!!.level)
    }

    /** «Вернуть в изучение» fully undoes the mark: the pre-mark level comes back. */
    @Test
    fun unmarkKnown_restoresLevelBeforeMark() = runBlocking {
        val dao = db.progressDao()
        dao.insertIfAbsent(5L)
        dao.applyStudyResult(5L, correctDelta = 1, incorrectDelta = 0, level = 2, nextReviewAt = 0L)
        dao.markKnown(5L, level = 5, nextReviewAt = 0L)
        dao.markKnown(5L, level = 5, nextReviewAt = 0L)   // re-mark must not overwrite the saved level
        assertEquals(5, dao.getProgress(5L)!!.level)
        dao.unmarkKnown(5L)
        val row = dao.getProgress(5L)!!
        assertEquals(2, row.level)
        assertFalse(row.isKnown)
        assertEquals(null, row.levelBeforeKnown)

        dao.insertIfAbsent(6L)                            // brand-new word marked from the list
        dao.markKnown(6L, level = 5, nextReviewAt = 0L)
        dao.unmarkKnown(6L)
        assertEquals("a new word goes back to 0 — out of «Изучено»", 0, dao.getProgress(6L)!!.level)
    }
}
