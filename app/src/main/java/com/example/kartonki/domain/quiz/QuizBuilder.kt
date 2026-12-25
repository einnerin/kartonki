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
                // fullPool, not words: with 1–3 session words (problem words, a set mostly
                // marked «знаю») every type looked unavailable → always TRANSLATION.
                pickQuizType(word, fullPool, definitionMode, enabledTypes, excluded, level),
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
        // Count only words that may really be options for THIS word (own set, no synonyms) —
        // the same filter buildQuizStep uses, so «available» never promises a type that
        // would silently fall back.
        val cands = allWords.filter { canDistract(word, it) }

        // A translation that contains the headword («de facto (фактически)», «USB») gives
        // the answer away in both translation directions.
        // Too few set-mates of the same part of speech → only types whose options are
        // foreign words (taken from the whitelist, see needsWordListOptions).
        val wordListOnly = needsWordListOptions(word, allWords)
        if ("translation" in enabledTypes && cands.size >= 3 && !translationRevealsHeadword(word)) {
            if (!wordListOnly) available.add(StudyQuizType.MULTIPLE_CHOICE_TRANSLATION)
            available.add(StudyQuizType.MULTIPLE_CHOICE_REVERSE_TRANSLATION)
        }

        if ("definition" in enabledTypes) {
            val defForeign = definitionMode == "foreign" || definitionMode == "both"
            val defNative  = definitionMode == "native"  || definitionMode == "both"
            val foreignDefCount = cands.count { it.definition != null }
            val nativeDefCount  = cands.count { it.definitionNative != null }
            if (defForeign && word.definition != null && foreignDefCount >= 3) {
                if (!wordListOnly) available.add(StudyQuizType.MULTIPLE_CHOICE_DEFINITION)
                available.add(StudyQuizType.MULTIPLE_CHOICE_WORD_FROM_DEF)
            }
            if (defNative && word.definitionNative != null && nativeDefCount >= 3) {
                if (!wordListOnly) available.add(StudyQuizType.MULTIPLE_CHOICE_DEFINITION_NATIVE)
                available.add(StudyQuizType.MULTIPLE_CHOICE_WORD_FROM_DEF_NATIVE)
            }
        }

        if ("fill_blank" in enabledTypes) {
            // isFillInBlankSafe=false marks hopeless cases (form_mismatch or truly
            // generic examples). Wrong options come only from the verified whitelist
            // (fillBlankWrongOptions) — fewer than 3 there → no FILL_IN_BLANK.
            // See docs/claude/fill-in-blank-pipeline.md.
            //
            // blankSentenceFor != null is the key guard: only promise FILL_IN_BLANK
            // when the headword can actually be located in the example. Otherwise
            // buildQuizStep would silently downgrade to MULTIPLE_CHOICE_TRANSLATION,
            // and ProblemWords mastery (which caps its distinct-type threshold at
            // this set's size) could wedge — the word would never reach a threshold
            // it can't physically answer.
            if (word.isFillInBlankSafe && blankSentenceFor(word) != null &&
                fillBlankWrongOptions(word).size >= 3) {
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
            // standalone word.
            val pat = Regex("(?<!\\p{L})" + Regex.escape(word.original) + "(?!\\p{L})", RegexOption.IGNORE_CASE)
            val matches = pat.findAll(raw).toList()
            // Exactly one occurrence, or the answer stays visible next to the blank
            // («Stable _____ turned text-to-image diffusion…»). For headwords of 4+ letters
            // also not inside another word: «a gold necklace around her _____» → neck.
            if (matches.size != 1) return null
            if (word.original.trim().length >= 4 &&
                Regex(Regex.escape(word.original.trim()), RegexOption.IGNORE_CASE).findAll(raw).count() > 1) return null
            val match = matches.single()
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
        // Non-null → the three «pick the foreign word» types take their options from here.
        val wordList = if (needsWordListOptions(word, distractorPool))
            wordListOptions(word, distractorPool).shuffled().take(3) else null
        return when (type) {
            StudyQuizType.MULTIPLE_CHOICE_TRANSLATION -> {
                val wrongs = uniqueDistractorTexts(others, correct = word.translation, count = 3, blocked = word.disputedOptions) {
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
                val wrongs = wordList ?: uniqueDistractorTexts(
                    others.filter { !it.translation.trim().equals(word.translation.trim(), ignoreCase = true) },
                    correct = word.original, count = 3, blocked = word.disputedOptions,
                ) { it.original }
                if (wrongs.size < 3) return fallbackTranslation(word, distractorPool)
                StudyStep.Quiz(word = word, type = type, question = word.translation,
                    options = (wrongs + word.original).shuffled(),
                    correctAnswer = word.original)
            }
            StudyQuizType.MULTIPLE_CHOICE_DEFINITION -> {
                val wrongs = uniqueDistractorTexts(others, correct = word.definition!!, count = 3, blocked = word.disputedOptions) {
                    it.definition
                }
                if (wrongs.size < 3) return fallbackTranslation(word, distractorPool)
                StudyStep.Quiz(word = word, type = type, question = word.original,
                    options = (wrongs + word.definition!!).shuffled(),
                    correctAnswer = word.definition!!)
            }
            StudyQuizType.MULTIPLE_CHOICE_DEFINITION_NATIVE -> {
                val wrongs = uniqueDistractorTexts(others, correct = word.definitionNative!!, count = 3, blocked = word.disputedOptions) {
                    it.definitionNative
                }
                if (wrongs.size < 3) return fallbackTranslation(word, distractorPool)
                StudyStep.Quiz(word = word, type = type, question = word.original,
                    options = (wrongs + word.definitionNative!!).shuffled(),
                    correctAnswer = word.definitionNative!!)
            }
            StudyQuizType.MULTIPLE_CHOICE_WORD_FROM_DEF -> {
                val wrongs = wordList ?: uniqueDistractorTexts(
                    others.filter { it.definition != null }, correct = word.original, count = 3, blocked = word.disputedOptions,
                ) { it.original }
                if (wrongs.size < 3) return fallbackTranslation(word, distractorPool)
                StudyStep.Quiz(word = word, type = type, question = word.definition!!,
                    options = (wrongs + word.original).shuffled(),
                    correctAnswer = word.original)
            }
            StudyQuizType.MULTIPLE_CHOICE_WORD_FROM_DEF_NATIVE -> {
                val wrongs = wordList ?: uniqueDistractorTexts(
                    others.filter { it.definitionNative != null }, correct = word.original, count = 3, blocked = word.disputedOptions,
                ) { it.original }
                if (wrongs.size < 3) return fallbackTranslation(word, distractorPool)
                StudyStep.Quiz(word = word, type = type, question = word.definitionNative!!,
                    options = (wrongs + word.original).shuffled(),
                    correctAnswer = word.original)
            }
            StudyQuizType.FILL_IN_BLANK -> {
                val sentence = blankSentenceFor(word)
                    ?: return fallbackTranslation(word, distractorPool)
                val wrongs = fillBlankWrongOptions(word).shuffled().take(3)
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
        blocked: Set<String> = emptySet(),
        textOf: (Word) -> String?,
    ): List<String> {
        val seen = HashSet<String>().apply { add(optionKey(correct)); blocked.forEach { add(optionKey(it)) } }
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
     * Variety: shuffle the closest [VARIETY_WINDOW] candidates instead of always taking the
     * first 3. 14% of words have exactly 3 same-group set-mates, so the options were the
     * same 3 words every time — players learned the option set, not the word. The window is
     * still the closest tier(s), so difficulty stays.
     */
    internal fun varietyWindow(ordered: List<Word>): List<Word> =
        ordered.take(VARIETY_WINDOW).shuffled() + ordered.drop(VARIETY_WINDOW)

    private const val VARIETY_WINDOW = 7

    /**
     * May [candidate] be a wrong option for [word]? From the same set; not the same word,
     * not another sense of it, not a synonym — neither one the set review marked
     * ([Word.quizConflicts]) nor one with an overlapping translation (leg «нога» vs foot
     * «нога (ступня)»): its translation, definition and headword would be correct too.
     */
    internal fun canDistract(word: Word, candidate: Word): Boolean =
        candidate.id != word.id &&
            candidate.languagePair == word.languagePair &&
            // Closed world: options only from the word's own set — the set's pairs are the
            // ones reviewed for synonyms (quizConflicts). 0 = unknown set (tests).
            (word.setId == 0L || candidate.setId == word.setId) &&
            candidate.id !in word.quizConflicts && word.id !in candidate.quizConflicts &&
            !sameHeadword(candidate, word) &&
            !translationsOverlap(candidate.translation, word.translation)

    /**
     * Do two Russian translations share a meaning? Compared by alternatives — the parts
     * between «/ , ;», without «(…)» notes, ё→е, case-insensitive. Overlap = some
     * alternative of one equals an alternative of the other, or all its words occur in one
     * («боль» vs «ноющая боль»). Errs on the side of «overlap»: a false positive only
     * removes one candidate, a false negative shows two correct answers.
     */
    internal fun translationsOverlap(a: String, b: String): Boolean {
        val altA = translationAlternatives(a)
        val altB = translationAlternatives(b)
        if (altA.isEmpty() || altB.isEmpty()) return false
        return altA.any { x ->
            altB.any { y ->
                x == y || x.split(' ').toSet().let { xs -> y.split(' ').containsAll(xs) } ||
                    y.split(' ').toSet().let { ys -> x.split(' ').containsAll(ys) }
            }
        }
    }

    private val parenRegex = Regex("\\([^)]*\\)")
    private val altSplitRegex = Regex("[/,;]")
    private val wsRegex = Regex("\\s+")

    internal fun translationAlternatives(t: String): List<String> =
        t.lowercase().replace('ё', 'е').replace(parenRegex, " ")
            .split(altSplitRegex)
            .map { it.replace(Regex("[^\\p{L}\\p{N} -]"), " ").replace(wsRegex, " ").trim() }
            .filter { it.isNotEmpty() }

    /** «de facto (фактически)», «USB», «силуэт города / skyline» — answer inside the translation. */
    internal fun translationRevealsHeadword(word: Word): Boolean =
        Regex("(?<!\\p{L})" + Regex.escape(word.original.trim()) + "(?!\\p{L})", RegexOption.IGNORE_CASE)
            .containsMatchIn(word.translation)

    /**
     * Returns distractor words ranked by semantic proximity. Shared by the lesson and PvP.
     *
     * Closest first — makes the quiz harder:
     *  Tier 1 — same pos AND semanticGroup (closest, trickiest distractors)
     *  Tier 2 — same pos only
     *  Tier 3 — other pos: last resort, never mixed into the variety window. A lone verb
     *           among nouns gives itself away («усыновить» → relative, divorce, adopt).
     * Not used by FILL_IN_BLANK: that type draws only from the word's own verified
     * whitelist ([fillBlankWrongOptions]).
     */
    internal fun pickDistractors(
        word: Word,
        allWords: List<Word>,
    ): List<Word> {
        val candidates = allWords.filter { canDistract(word, it) }
        if (word.pos == null && word.semanticGroup == null) return candidates.shuffled()
        val sameSem = candidates.filter { it.pos == word.pos && it.semanticGroup == word.semanticGroup }.shuffled()
        val diffSem = candidates.filter { it.pos == word.pos && it.semanticGroup != word.semanticGroup }.shuffled()
        val diffPos = candidates.filter { it.pos != word.pos }.shuffled()
        return varietyWindow(sameSem + diffSem) + diffPos
    }

    /**
     * Fewer than 3 usable set-mates of the word's part of speech, but its whitelist can fill
     * a question. Then only «pick the foreign word» questions are asked, with options from
     * the whitelist — it holds words of the same part of speech and form.
     */
    internal fun needsWordListOptions(word: Word, allWords: List<Word>): Boolean =
        word.pos != null &&
            allWords.count { it.pos == word.pos && canDistract(word, it) } < 3 &&
            wordListOptions(word, allWords).size >= 3

    /** The whitelist without set-mates that may not stand next to [word] (synonyms, quizConflicts). */
    internal fun wordListOptions(word: Word, allWords: List<Word>): List<String> {
        val barred = allWords
            .filter { it.id != word.id && it.setId == word.setId && !canDistract(word, it) }
            .mapTo(HashSet()) { optionKey(it.original) }
        return fillBlankWrongOptions(word).filter { optionKey(it) !in barred }
    }

    /**
     * FILL_IN_BLANK wrong options come ONLY from the word's verified whitelist
     * ([Word.fillInBlankDistractors]) — never from other words, whose fit in this
     * sentence nobody checked. Deduped case-insensitively, the headword itself removed.
     * Shared by the lesson and PvP.
     */
    fun fillBlankWrongOptions(word: Word): List<String> {
        val seen = hashSetOf(optionKey(word.original)).apply { word.disputedOptions.forEach { add(optionKey(it)) } }
        return word.fillInBlankDistractors.filter { it.isNotBlank() && seen.add(optionKey(it)) }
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
        // Same proximity order and synonym guard as the normal path — the random pool used
        // before made fallback questions trivially easy.
        val candidates = pickDistractors(word, allWords)
        // Dedup against the correct answer (and each other) — a synonym distractor with
        // the same translation would otherwise surface as a second visually-identical
        // correct option. Mirrors the main MULTIPLE_CHOICE_TRANSLATION path.
        val wrongs = uniqueDistractorTexts(candidates, correct = word.translation, count = 3, blocked = word.disputedOptions) { it.translation }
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
