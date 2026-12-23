package com.example.kartonki.data.repository

import com.example.kartonki.data.db.entity.WordEntity
import com.example.kartonki.domain.model.Rarity
import com.example.kartonki.domain.model.Word

/**
 * The ONE WordEntity → Word mapping. There used to be four hand-written copies
 * (WordSetRepository, PackRepository, CollectionRepository, StatsRepository) that had
 * already drifted (one dropped fillInBlankExclusions, one fell back on an unknown
 * rarity while the others crashed). A new WordEntity field goes here — and only here.
 */
internal fun WordEntity.toDomain(): Word = Word(
    id = id,
    original = original,
    translation = translation,
    definition = definition,
    definitionNative = definitionNative,
    example = example,
    exampleNative = exampleNative,
    rarity = runCatching { Rarity.valueOf(rarity) }.getOrElse { Rarity.COMMON },
    languagePair = languagePair,
    pos = pos,
    semanticGroup = semanticGroup,
    transliteration = transliteration,
    isFillInBlankSafe = isFillInBlankSafe,
    fillInBlankExclusions = fillInBlankExclusions,
    senseNote = senseNote,
    setId = setId,
    fillInBlankDistractors = fillInBlankDistractors,
    quizConflicts = quizConflicts,
)
