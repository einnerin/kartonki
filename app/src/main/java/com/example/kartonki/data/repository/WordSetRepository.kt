package com.example.kartonki.data.repository

import com.example.kartonki.data.db.dao.SetRarityCount
import com.example.kartonki.data.db.dao.WordDao
import com.example.kartonki.data.db.dao.WordSetDao
import com.example.kartonki.data.db.entity.WordSetEntity
import com.example.kartonki.domain.model.Word
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class WordSetRepository @Inject constructor(
    private val wordSetDao: WordSetDao,
    private val wordDao: WordDao,
) {
    suspend fun toggleFavorite(setId: Long) {
        val set = wordSetDao.getSetById(setId) ?: return
        wordSetDao.setFavorite(setId, !set.isFavorite)
    }

    suspend fun getSetsByLanguage(languagePair: String): List<WordSetEntity> =
        wordSetDao.getSetsByLanguage(languagePair)

    suspend fun getSetById(id: Long): WordSetEntity? = wordSetDao.getSetById(id)

    suspend fun getWordsInSet(setId: Long): List<Word> =
        wordSetDao.getWordsInSet(setId).map { it.toDomain() }

    suspend fun getWordCountInSet(setId: Long): Int = wordSetDao.getWordCountInSet(setId)

    /**
     * All words of the given sets — the FILL_IN_BLANK distractor pool (set-mates of the
     * question words, see Word.setId), regardless of collection status.
     */
    suspend fun getWordsInSets(setIds: Collection<Long>): List<Word> =
        if (setIds.isEmpty()) emptyList()
        else setIds.distinct().chunked(500).flatMap { wordDao.getWordsBySetIds(it) }.map { it.toDomain() }

    /** Returns all words for the given IDs directly from the words table, ignoring collection status. */
    suspend fun getWordsByIds(ids: List<Long>): List<Word> =
        wordDao.getWordsByIds(ids).map { it.toDomain() }

    /** id → senseNote of the (few) ambiguous words — see Word.senseNote. */
    suspend fun getSenseNotes(): Map<Long, String> =
        wordDao.getSenseNotes().associate { it.id to it.senseNote }

    /** Fetches word counts for many sets in one query, keyed by setId. */
    suspend fun getWordCountsForSets(setIds: List<Long>): Map<Long, Int> =
        wordSetDao.getWordCountsForSets(setIds).associate { it.setId to it.count }

    /** Fetches rarity composition for many sets in one query, grouped by setId. */
    suspend fun getRarityCountsForSets(setIds: List<Long>): Map<Long, List<SetRarityCount>> =
        wordSetDao.getRarityCountsForSets(setIds).groupBy { it.setId }
}
