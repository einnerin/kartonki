package com.example.kartonki.domain.quiz

import com.example.kartonki.domain.model.StudyQuizType
import com.example.kartonki.domain.model.StudyStep
import com.example.kartonki.domain.model.Word

/**
 * Pure, stateless quiz-generation logic.
 * Extracted from StudySessionViewModel so it can be unit-tested without Android dependencies.
 *
 * Rules for every quiz step:
 *  - Exactly 4 options
 *  - correctAnswer is always present in options
 *  - FILL_IN_BLANK* falls back to MULTIPLE_CHOICE_TRANSLATION when the word is absent from the sentence
 */
object QuizBuilder {

    fun buildSteps(
        words: List<Word>,
        distractorPool: List<Word> = emptyList(),
        definitionMode: String = "both",
        enabledTypes: Set<String> = setOf("translation", "definition", "fill_blank"),
        excludedTypesByWord: Map<Long, Set<StudyQuizType>> = emptyMap(),
        levelsByWord: Map<Long, Int>? = null,
    ): List<StudyStep.Quiz> {
        // Merge session words with extra distractor words (deduplicated). The extras are never
        // shown as quiz questions — they only appear as wrong-answer options.
        val fullPool = (words + distractorPool).distinctBy { it.id }
        return words.shuffled().map { word ->
            val excluded = excludedTypesByWord[word.id] ?: emptySet()
            // levelsByWord == null → no difficulty tiering (ProblemWords). A word missing
            // from a non-null map has never been answered → level 0.
            val level = levelsByWord?.let { it[word.id] ?: 0 }
            buildQuizStep(
                word,
                pickQuizType(word, words, definitionMode, enabledTypes, excluded, level),
                words,
                fullPool,
            )
        }
    }

    /**
     * Quiz types allowed for a word at progress [level] (0..5) — difficulty tiers so that
     * a brand-new word isn't first met through an English definition or sentence:
     *  - level 0 (new / not yet answered right): translation in both directions only;
     *  - level 1: + native-language definitions;
     *  - level 2+: everything, incl. foreign definitions and FILL_IN_BLANK (weighted ×2).
     *
     * Not applied in ProblemWords sessions: their mastery needs 3 DISTINCT types, which
     * a tier cap could make unreachable.
     */
    internal fun typesForLevel(level: Int): Set<StudyQuizType> = when {
        level <= 0 -> setOf(
            StudyQuizType.MULTIPLE_CHOICE_TRANSLATION,
            StudyQuizType.MULTIPLE_CHOICE_REVERSE_TRANSLATION,
        )
        level == 1 -> setOf(
            StudyQuizType.MULTIPLE_CHOICE_TRANSLATION,
            StudyQuizType.MULTIPLE_CHOICE_REVERSE_TRANSLATION,
            StudyQuizType.MULTIPLE_CHOICE_DEFINITION_NATIVE,
            StudyQuizType.MULTIPLE_CHOICE_WORD_FROM_DEF_NATIVE,
        )
        else -> StudyQuizType.entries.toSet()
    }

    /**
     * Returns the set of quiz types that are physically possible for [word] given
     * the current [allWords] pool and user settings. Used by both [pickQuizType]
     * and by the ProblemWords mastery logic (to cap the "3 distinct types"
     * requirement at the number of types actually available for the word).
     */
    fun availableQuizTypesFor(
        word: Word,
        allWords: List<Word>,
        definitionMode: String = "both",
        enabledTypes: Set<String> = setOf("translation", "definition", "fill_blank"),
    ): Set<StudyQuizType> {
        val available = mutableSetOf<StudyQuizType>()

        if ("translation" in enabledTypes && allWords.size >= 4) {
            available.add(StudyQuizType.MULTIPLE_CHOICE_TRANSLATION)
            available.add(StudyQuizType.MULTIPLE_CHOICE_REVERSE_TRANSLATION)
        }

        if ("definition" in enabledTypes) {
            val defForeign = definitionMode == "foreign" || definitionMode == "both"
            val defNative  = definitionMode == "native"  || definitionMode == "both"
            val foreignDefCount = allWords.count { it.definition != null }
            val nativeDefCount  = allWords.count { it.definitionNative != null }
            if (defForeign && word.definition != null && foreignDefCount >= 4) {
                available.add(StudyQuizType.MULTIPLE_CHOICE_DEFINITION)
                available.add(StudyQuizType.MULTIPLE_CHOICE_WORD_FROM_DEF)
            }
            if (defNative && word.definitionNative != null && nativeDefCount >= 4) {
                available.add(StudyQuizType.MULTIPLE_CHOICE_DEFINITION_NATIVE)
                available.add(StudyQuizType.MULTIPLE_CHOICE_WORD_FROM_DEF_NATIVE)
            }
        }

        if ("fill_blank" in enabledTypes) {
            // isFillInBlankSafe=false marks hopeless cases (form_mismatch or truly
            // generic examples); same-semanticGroup ambiguity is handled by
            // fillInBlankExclusions at distractor-pick time.
            // See docs/claude/fill-in-blank-pipeline.md.
            //
            // blankSentenceFor != null is the key guard: only promise FILL_IN_BLANK
            // when the headword can actually be located in the example. Otherwise
            // buildQuizStep would silently downgrade to MULTIPLE_CHOICE_TRANSLATION,
            // and ProblemWords mastery (which caps its distinct-type threshold at
            // this set's size) could wedge — the word would never reach a threshold
            // it can't physically answer.
            if (word.isFillInBlankSafe && allWords.size >= 4 && blankSentenceFor(word) != null) {
                available.add(StudyQuizType.FILL_IN_BLANK)
            }
        }

        return available
    }

    /**
     * Renders [word]'s example with the headword replaced by a blank, or null if
     * the headword cannot be located in the example (so FILL_IN_BLANK isn't viable).
     *
     * Hebrew uses the prefix-aware matcher (handles ה/ב/ל/מ/כ/ו/ש attached to the
     * root); other languages use a whole-word, case-insensitive match — word-bounded
     * via Unicode-letter lookarounds so e.g. "run" does NOT match inside "running"
     * (which would otherwise blank the middle of a longer word).
     *
     * The single source of truth for both [availableQuizTypesFor] and [buildQuizStep],
     * so "available" never disagrees with what build can actually produce.
     */
    internal fun blankSentenceFor(word: Word): String? {
        val raw = word.example ?: return null
        return if (word.languagePair == "he-ru") {
            HebrewBlankMatcher.replaceOriginalWithBlank(raw, word.original)
        } else {
            // (?<!\p{L}) / (?!\p{L}) — not preceded/followed by a letter, i.e. a
            // standalone word. find()/first match → exactly ONE blank even if the
            // headword appears multiple times in the example.
            val pat = Regex("(?<!\\p{L})" + Regex.escape(word.original) + "(?!\\p{L})", RegexOption.IGNORE_CASE)
            val match = pat.find(raw) ?: return null
            raw.substring(0, match.range.first) + "_____" + raw.substring(match.range.last + 1)
        }
    }

    // internal = accessible from the test source-set (same module) but not from outside the module
    internal fun pickQuizType(
        word: Word,
        allWords: List<Word>,
        definitionMode: String = "both",
        enabledTypes: Set<String> = setOf("translation", "definition", "fill_blank"),
        excludedTypes: Set<StudyQuizType> = emptySet(),
        wordLevel: Int? = null,
    ): StudyQuizType {
        val available = availableQuizTypesFor(word, allWords, definitionMode, enabledTypes)
        // Filter out types the caller doesn't want (e.g. already-mastered types in
        // problem-word sessions). If that leaves nothing, fall back to the full
        // available set — caller's exclusion was aspirational, but a quiz must exist.
        val unexcluded = (available - excludedTypes).ifEmpty { available }
        // Difficulty tier by the word's progress level (see typesForLevel). If the user's
        // settings leave nothing in the tier (e.g. translation disabled), use whatever is
        // enabled rather than ignore the settings.
        val pool = if (wordLevel == null) unexcluded
                   else (unexcluded intersect typesForLevel(wordLevel)).ifEmpty { unexcluded }
        if (pool.isEmpty()) return StudyQuizType.MULTIPLE_CHOICE_TRANSLATION

        // Weight FILL_IN_BLANK twice (when present and not excluded) so it gets
        // ~2× pick probability vs other types. Rationale: FILL_IN_BLANK is the
        // most engaging recall-from-context quiz, and the exclusions pipeline
        // guarantees non-frustrating distractors.
        val weighted = if (StudyQuizType.FILL_IN_BLANK in pool) {
            pool.toList() + StudyQuizType.FILL_IN_BLANK
        } else {
            pool.toList()
        }
        return weighted.random()
    }

    internal fun buildQuizStep(
        word: Word,
        type: StudyQuizType,
        allWords: List<Word>,
        distractorPool: List<Word> = allWords,
    ): StudyStep.Quiz {
        val others = pickDistractors(word, distractorPool)
        return when (type) {
            StudyQuizType.MULTIPLE_CHOICE_TRANSLATION -> {
                val wrongs = uniqueDistractorTexts(others, correct = word.translation, count = 3) {
                    it.translation
                }
                if (wrongs.size < 3) return fallbackTranslation(word, distractorPool)
                StudyStep.Quiz(word = word, type = type, question = word.original,
                    options = (wrongs + word.translation).shuffled(),
                    correctAnswer = word.translation)
            }
            StudyQuizType.MULTIPLE_CHOICE_REVERSE_TRANSLATION -> {
                // Native translation → pick the foreign word. Distractors with the SAME
                // translation are skipped: for "большой" both "big" and "large" would be
                // correct, and the user couldn't know which one the app expects.
                val wrongs = uniqueDistractorTexts(
                    others.filter { !it.translation.trim().equals(word.translation.trim(), ignoreCase = true) },
                    correct = word.original, count = 3,
                ) { it.original }
                if (wrongs.size < 3) return fallbackTranslation(word, distractorPool)
                StudyStep.Quiz(word = word, type = type, question = word.translation,
                    options = (wrongs + word.original).shuffled(),
                    correctAnswer = word.original)
            }
            StudyQuizType.MULTIPLE_CHOICE_DEFINITION -> {
                val wrongs = uniqueDistractorTexts(others, correct = word.definition!!, count = 3) {
                    it.definition
                }
                if (wrongs.size < 3) return fallbackTranslation(word, distractorPool)
                StudyStep.Quiz(word = word, type = type, question = word.original,
                    options = (wrongs + word.definition!!).shuffled(),
                    correctAnswer = word.definition!!)
            }
            StudyQuizType.MULTIPLE_CHOICE_DEFINITION_NATIVE -> {
                val wrongs = uniqueDistractorTexts(others, correct = word.definitionNative!!, count = 3) {
                    it.definitionNative
                }
                if (wrongs.size < 3) return fallbackTranslation(word, distractorPool)
                StudyStep.Quiz(word = word, type = type, question = word.original,
                    options = (wrongs + word.definitionNative!!).shuffled(),
                    correctAnswer = word.definitionNative!!)
            }
            StudyQuizType.MULTIPLE_CHOICE_WORD_FROM_DEF -> {
                val wrongs = uniqueDistractorTexts(
                    others.filter { it.definition != null }, correct = word.original, count = 3,
                ) { it.original }
                if (wrongs.size < 3) return fallbackTranslation(word, distractorPool)
                StudyStep.Quiz(word = word, type = type, question = word.definition!!,
                    options = (wrongs + word.original).shuffled(),
                    correctAnswer = word.original)
            }
            StudyQuizType.MULTIPLE_CHOICE_WORD_FROM_DEF_NATIVE -> {
                val wrongs = uniqueDistractorTexts(
                    others.filter { it.definitionNative != null }, correct = word.original, count = 3,
                ) { it.original }
                if (wrongs.size < 3) return fallbackTranslation(word, distractorPool)
                StudyStep.Quiz(word = word, type = type, question = word.definitionNative!!,
                    options = (wrongs + word.original).shuffled(),
                    correctAnswer = word.original)
            }
            StudyQuizType.FILL_IN_BLANK -> {
                val sentence = blankSentenceFor(word)
                    ?: return fallbackTranslation(word, distractorPool)
                val fillBlankDistractors = pickDistractors(word, distractorPool, forFillInBlank = true)
                val wrongs = uniqueDistractorTexts(
                    fillBlankDistractors, correct = word.original, count = 3,
                ) { it.original }
                if (wrongs.size < 3) return fallbackTranslation(word, distractorPool)
                StudyStep.Quiz(word = word, type = type, question = sentence,
                    options = (wrongs + word.original).shuffled(),
                    correctAnswer = word.original)
            }
        }
    }

    /**
     * Picks up to [count] distractor strings via [textOf], skipping nulls/blanks
     * AND any duplicate of either the correct answer or another already-picked
     * distractor. Without this guard, two different `Word`s with the same
     * translation/definition (synonyms) could surface as duplicate quiz options
     * — a UI nightmare where the user has to guess which of two identical
     * answers the app expects.
     */
    private inline fun uniqueDistractorTexts(
        candidates: List<Word>,
        correct: String,
        count: Int,
        textOf: (Word) -> String?,
    ): List<String> {
        val seen = HashSet<String>().apply { add(optionKey(correct)) }
        val result = ArrayList<String>(count)
        for (c in candidates) {
            val t = textOf(c) ?: continue
            if (t.isBlank()) continue
            if (seen.add(optionKey(t))) {
                result += t
                if (result.size == count) break
            }
        }
        return result
    }

    /**
     * Returns distractor words ranked by semantic proximity.
     *
     * Default order (TRANSLATION, DEFINITION): closest first — makes the quiz harder.
     *  Tier 1 — same pos AND semanticGroup (closest, trickiest distractors)
     *  Tier 2 — same pos only
     *  Tier 3 — everything else
     *
     * When [forFillInBlank] is true, tiers 1 and 2 swap: far distractors come first.
     * This avoids picking distractors that would also grammatically and semantically
     * fit the blank in the example sentence. Additionally, any word whose id is in
     * `word.fillInBlankExclusions` is removed upfront — these are words the LLM
     * labeling pass identified as able to fit this word's example.
     */
    internal fun pickDistractors(
        word: Word,
        allWords: List<Word>,
        forFillInBlank: Boolean = false,
    ): List<Word> {
        val excludedIds = if (forFillInBlank) word.fillInBlankExclusions.toSet() else emptySet()
        val candidates = allWords.filter {
            it.id != word.id &&
                it.languagePair == word.languagePair &&
                it.id !in excludedIds &&
                !sameHeadword(it, word) &&
                // FILL_IN_BLANK: set-mates only — the exclusions were verified against them alone.
                (!forFillInBlank || word.setId == 0L || it.setId == word.setId)
        }
        if (word.pos == null && word.semanticGroup == null) return candidates.shuffled()
        val sameSem = candidates.filter { it.pos == word.pos && it.semanticGroup == word.semanticGroup }.shuffled()
        val diffSem = candidates.filter { it.pos == word.pos && it.semanticGroup != word.semanticGroup }.shuffled()
        val diffPos = candidates.filter { it.pos != word.pos }.shuffled()
        return if (forFillInBlank) diffSem + sameSem + diffPos else sameSem + diffSem + diffPos
    }

    /**
     * Another sense of the SAME word (key = «ключ» vs key = «тональность», March vs march).
     * Such a word is never a distractor: its translation / definition is also a correct
     * meaning of the question word, so the quiz would have two right answers and only one
     * would count. In PvP the pool is the whole collection, so this is reachable on purpose.
     */
    internal fun sameHeadword(a: Word, b: Word): Boolean =
        a.original.trim().equals(b.original.trim(), ignoreCase = true)

    /**
     * Options are compared the way answers are checked — case-insensitively, trimmed —
     * so «March» and «march» can't both be shown (both would be accepted as correct).
     */
    internal fun optionKey(text: String): String = text.trim().lowercase()

    internal fun fallbackTranslation(word: Word, allWords: List<Word>): StudyStep.Quiz {
        val candidates = allWords.filter {
            it.id != word.id && it.languagePair == word.languagePair && !sameHeadword(it, word)
        }.shuffled()
        // Dedup against the correct answer (and each other) — a synonym distractor with
        // the same translation would otherwise surface as a second visually-identical
        // correct option. Mirrors the main MULTIPLE_CHOICE_TRANSLATION path.
        val wrongs = uniqueDistractorTexts(candidates, correct = word.translation, count = 3) { it.translation }
        // Pad with numbered placeholders if the pool is too small (< 3 distractors).
        val paddedWrongs = wrongs + List(maxOf(0, 3 - wrongs.size)) { i -> "—${i + 1}" }
        return StudyStep.Quiz(
            word = word, type = StudyQuizType.MULTIPLE_CHOICE_TRANSLATION,
            question = word.original,
            options = (paddedWrongs + word.translation).shuffled(),
            correctAnswer = word.translation,
        )
    }
}
