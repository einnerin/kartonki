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
    /**
     * The word's own set. FILL_IN_BLANK distractors come ONLY from this set: the
     * fillInBlankExclusions pipeline checks a word's example against its set-mates only,
     * so a word from another set might also fit the blank. 0 = unknown (tests) → no filter.
     */
    val setId: Long = 0L,
)
