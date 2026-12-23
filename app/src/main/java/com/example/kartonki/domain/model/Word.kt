package com.example.kartonki.domain.model

data class Word(
    val id: Long = 0,
    val original: String,
    val translation: String,
    val definition: String? = null,          // definition in the foreign language
    val definitionNative: String? = null,    // definition in the native language (Russian)
    val example: String? = null,             // example sentence in the foreign language
    val exampleNative: String? = null,       // example sentence in the native language (Russian)
    val rarity: Rarity,
    val languagePair: String = "en-ru",
    val pos: String? = null,
    val semanticGroup: String? = null,
    val transliteration: String? = null,
    val isFillInBlankSafe: Boolean = true,   // false → skip this word in FILL_IN_BLANK quiz
    val fillInBlankExclusions: List<Long> = emptyList(), // words that also fit this example's blank — filtered from FILL_IN_BLANK distractors
    // Which sense of an ambiguous headword is meant, e.g. "key" → "в музыке" (translation
    // «тональность»). Shown next to the FOREIGN word only where it is the prompt (quiz
    // question, card, answer panel) — never in answer options, where it would give the
    // answer away. Not part of `original`: FILL_IN_BLANK matches `original` verbatim.
    val senseNote: String? = null,
    /** The word's own set (e.g. to pull a problem word's set-mates in as distractors). */
    val setId: Long = 0L,
    /** FILL_IN_BLANK whitelist — see WordEntity.fillInBlankDistractors. */
    val fillInBlankDistractors: List<String> = emptyList(),
    /** Set-mates that must never be an option for this word — see WordEntity.quizConflicts. */
    val quizConflicts: List<Long> = emptyList(),
    /**
     * Runtime only (not stored with the word): options the player marked «Мой ответ тоже
     * правильный» for this word — never offered again. From UserPreferencesRepository.
     */
    val disputedOptions: Set<String> = emptySet(),
)
