package com.example.kartonki.quiz

import com.example.kartonki.domain.model.Rarity
import com.example.kartonki.domain.model.StudyQuizType
import com.example.kartonki.domain.model.Word
import com.example.kartonki.domain.quiz.QuizBuilder
import org.junit.Assert.*
import org.junit.Test

class QuizBuilderTest {

    // ── Test-word factory ──────────────────────────────────────────────────────

    private fun makeWord(
        id: Long,
        original: String = "word$id",
        translation: String = "перевод$id",
        pos: String? = "noun",
        semanticGroup: String? = "groupA",
        definition: String? = "A word$id is a thing.",
        definitionNative: String? = "Это определение word$id.",
        example: String? = "I see a word$id here.",
        exampleNative: String? = "Я вижу word$id здесь.",
        isFillInBlankSafe: Boolean = true,
        fillInBlankExclusions: List<Long> = emptyList(),
        fillInBlankDistractors: List<String> = listOf("alpha$id", "beta$id", "gamma$id", "delta$id"),
    ) = Word(
        id = id, original = original, translation = translation, rarity = Rarity.COMMON,
        pos = pos, semanticGroup = semanticGroup, definition = definition,
        definitionNative = definitionNative, example = example, exampleNative = exampleNative,
        isFillInBlankSafe = isFillInBlankSafe, fillInBlankExclusions = fillInBlankExclusions, fillInBlankDistractors = fillInBlankDistractors,
    )

    /** 20 fully-populated words — enough for all quiz types. */
    private val fullWords: List<Word> = (1L..20L).map { makeWord(it) }

    // ── Invariant: correct answer always in options ────────────────────────────

    @Test fun `correct answer always present in options - MULTIPLE_CHOICE_TRANSLATION`() {
        fullWords.forEach { word ->
            val step = QuizBuilder.buildQuizStep(word, StudyQuizType.MULTIPLE_CHOICE_TRANSLATION, fullWords)
            assertTrue("Correct answer '${step.correctAnswer}' not in options ${step.options}",
                step.options.any { it.equals(step.correctAnswer, ignoreCase = true) })
        }
    }

    @Test fun `correct answer always present in options - MULTIPLE_CHOICE_DEFINITION`() {
        fullWords.forEach { word ->
            val step = QuizBuilder.buildQuizStep(word, StudyQuizType.MULTIPLE_CHOICE_DEFINITION, fullWords)
            assertTrue("Correct answer '${step.correctAnswer}' not in options",
                step.options.any { it.equals(step.correctAnswer, ignoreCase = true) })
        }
    }

    @Test fun `correct answer always present in options - MULTIPLE_CHOICE_DEFINITION_NATIVE`() {
        fullWords.forEach { word ->
            val step = QuizBuilder.buildQuizStep(word, StudyQuizType.MULTIPLE_CHOICE_DEFINITION_NATIVE, fullWords)
            assertTrue("Correct answer '${step.correctAnswer}' not in options",
                step.options.any { it.equals(step.correctAnswer, ignoreCase = true) })
        }
    }

    @Test fun `correct answer always present in options - MULTIPLE_CHOICE_WORD_FROM_DEF`() {
        fullWords.forEach { word ->
            val step = QuizBuilder.buildQuizStep(word, StudyQuizType.MULTIPLE_CHOICE_WORD_FROM_DEF, fullWords)
            assertTrue("Correct answer '${step.correctAnswer}' not in options",
                step.options.any { it.equals(step.correctAnswer, ignoreCase = true) })
        }
    }

    @Test fun `correct answer always present in options - MULTIPLE_CHOICE_WORD_FROM_DEF_NATIVE`() {
        fullWords.forEach { word ->
            val step = QuizBuilder.buildQuizStep(word, StudyQuizType.MULTIPLE_CHOICE_WORD_FROM_DEF_NATIVE, fullWords)
            assertTrue("Correct answer '${step.correctAnswer}' not in options",
                step.options.any { it.equals(step.correctAnswer, ignoreCase = true) })
        }
    }

    @Test fun `correct answer always present in options - FILL_IN_BLANK`() {
        fullWords.forEach { word ->
            val step = QuizBuilder.buildQuizStep(word, StudyQuizType.FILL_IN_BLANK, fullWords)
            assertTrue("Correct answer '${step.correctAnswer}' not in options",
                step.options.any { it.equals(step.correctAnswer, ignoreCase = true) })
        }
    }

    // ── Invariant: exactly 4 options ──────────────────────────────────────────

    @Test fun `options always have exactly 4 items for all quiz types`() {
        StudyQuizType.values().forEach { type ->
            fullWords.forEach { word ->
                val step = QuizBuilder.buildQuizStep(word, type, fullWords)
                assertEquals("Type $type word '${word.original}': expected 4 options, got ${step.options.size}",
                    4, step.options.size)
            }
        }
    }

    // ── Invariant: fill-in-blank produces a blank ──────────────────────────────

    @Test fun `FILL_IN_BLANK question contains blank marker`() {
        val step = QuizBuilder.buildQuizStep(fullWords[0], StudyQuizType.FILL_IN_BLANK, fullWords)
        if (step.type == StudyQuizType.FILL_IN_BLANK) {
            assertTrue("FILL_IN_BLANK question has no blank: '${step.question}'",
                step.question.contains("_____"))
        }
    }

    @Test fun `FILL_IN_BLANK sentence differs from original example`() {
        val word = makeWord(99, original = "apple", example = "I ate an apple today.")
        val allWords = listOf(word) + (1L..6L).map { makeWord(it) }
        val step = QuizBuilder.buildQuizStep(word, StudyQuizType.FILL_IN_BLANK, allWords)
        if (step.type == StudyQuizType.FILL_IN_BLANK) {
            assertNotEquals("Sentence should have a blank inserted", word.example, step.question)
        }
    }

    @Test fun `word absent from sentence triggers fallback to translation quiz`() {
        val word = makeWord(99, original = "apple", example = "I ate the fruit.")  // "apple" not in sentence
        val allWords = listOf(word) + (1L..6L).map { makeWord(it) }
        val step = QuizBuilder.buildQuizStep(word, StudyQuizType.FILL_IN_BLANK, allWords)
        assertEquals("Expected fallback to MULTIPLE_CHOICE_TRANSLATION when word absent from sentence",
            StudyQuizType.MULTIPLE_CHOICE_TRANSLATION, step.type)
    }

    // ── Correct content for each quiz type ────────────────────────────────────

    @Test fun `MULTIPLE_CHOICE_TRANSLATION correct answer is translation`() {
        val word = fullWords[0]
        val step = QuizBuilder.buildQuizStep(word, StudyQuizType.MULTIPLE_CHOICE_TRANSLATION, fullWords)
        assertEquals(word.translation, step.correctAnswer)
    }

    @Test fun `MULTIPLE_CHOICE_DEFINITION correct answer is definition`() {
        val word = fullWords[0]
        val step = QuizBuilder.buildQuizStep(word, StudyQuizType.MULTIPLE_CHOICE_DEFINITION, fullWords)
        assertEquals(word.definition, step.correctAnswer)
    }

    @Test fun `MULTIPLE_CHOICE_DEFINITION_NATIVE correct answer is definitionNative`() {
        val word = fullWords[0]
        val step = QuizBuilder.buildQuizStep(word, StudyQuizType.MULTIPLE_CHOICE_DEFINITION_NATIVE, fullWords)
        assertEquals(word.definitionNative, step.correctAnswer)
    }

    @Test fun `MULTIPLE_CHOICE_WORD_FROM_DEF correct answer is original word`() {
        val word = fullWords[0]
        val step = QuizBuilder.buildQuizStep(word, StudyQuizType.MULTIPLE_CHOICE_WORD_FROM_DEF, fullWords)
        assertEquals(word.original, step.correctAnswer)
    }

    @Test fun `FILL_IN_BLANK correct answer is original word`() {
        val word = fullWords[0]
        val step = QuizBuilder.buildQuizStep(word, StudyQuizType.FILL_IN_BLANK, fullWords)
        if (step.type == StudyQuizType.FILL_IN_BLANK) assertEquals(word.original, step.correctAnswer)
    }

    // ── Distractor quality ─────────────────────────────────────────────────────

    @Test fun `distractors never include the target word itself`() {
        fullWords.forEach { word ->
            val distractors = QuizBuilder.pickDistractors(word, fullWords)
            assertFalse("Distractor list for '${word.original}' includes itself",
                distractors.any { it.id == word.id })
        }
    }

    @Test fun `distractors rank same-pos-and-group words first (tier 1)`() {
        val target = makeWord(1, pos = "noun", semanticGroup = "animals")
        val tier1  = (2L..5L).map { makeWord(it, pos = "noun", semanticGroup = "animals") }
        val tier2  = (6L..8L).map { makeWord(it, pos = "noun", semanticGroup = "food") }
        val tier3  = (9L..11L).map { makeWord(it, pos = "verb", semanticGroup = "actions") }
        val all    = listOf(target) + tier1 + tier2 + tier3

        // The closest 7 (tier 1 + tier 2 here) are shuffled together for variety; the
        // farthest tier never gets into that window.
        val window = (tier1 + tier2).map { it.id }.toSet()
        val firstThrees = (1..200).map {
            val d = QuizBuilder.pickDistractors(target, all)
            assertEquals("closest window must be tiers 1+2", window, d.take(7).map { it.id }.toSet())
            d.take(3).map { it.id }.toSet()
        }.toSet()
        assertTrue("first 3 options should vary between plays", firstThrees.size > 10)
    }

    @Test fun `synonyms never become distractors`() {
        val leg  = makeWord(1, original = "leg",  translation = "нога")
        val foot = makeWord(2, original = "foot", translation = "нога (ступня)")
        val ache = makeWord(3, original = "ache", translation = "ноющая боль")
        val pain = makeWord(4, original = "pain", translation = "боль")
        val work = makeWord(5, original = "work", translation = "работа (место)")
        val job  = makeWord(6, original = "job",  translation = "работа, должность")
        val others = (10L..30L).map { makeWord(it) }
        val pool = listOf(leg, foot, ache, pain, work, job) + others
        listOf(leg to foot, ache to pain, work to job).forEach { (a, b) ->
            assertTrue(QuizBuilder.translationsOverlap(a.translation, b.translation))
            repeat(50) {
                StudyQuizType.entries.forEach { type ->
                    val step = QuizBuilder.buildQuizStep(a, type, pool)
                    val forbidden = setOf(b.original, b.translation, b.definition, b.definitionNative)
                    assertTrue("$type for ${a.original} offered synonym ${b.original}: ${step.options}",
                        step.options.none { it in forbidden })
                }
            }
        }
        assertFalse(QuizBuilder.translationsOverlap("стол", "столица"))
        assertFalse(QuizBuilder.translationsOverlap("перевод1", "перевод2"))
    }

    @Test fun `translation containing the headword gets no translation quizzes`() {
        val w = makeWord(1, original = "de facto", translation = "de facto (фактически)")
        val types = QuizBuilder.availableQuizTypesFor(w, (1L..20L).map { makeWord(it) } + w)
        assertFalse(StudyQuizType.MULTIPLE_CHOICE_TRANSLATION in types)
        assertFalse(StudyQuizType.MULTIPLE_CHOICE_REVERSE_TRANSLATION in types)
    }

    @Test fun `FILL_IN_BLANK needs exactly one occurrence of the headword`() {
        val twice = makeWord(1, original = "diffusion", example = "Stable Diffusion turned text-to-image diffusion into a toy.")
        val inside = makeWord(2, original = "neck", example = "She wore a gold necklace around her neck.")
        val ok = makeWord(3, original = "neck", example = "The giraffe has a very long neck.")
        assertNull(QuizBuilder.blankSentenceFor(twice))
        assertNull(QuizBuilder.blankSentenceFor(inside))
        assertEquals("The giraffe has a very long _____.", QuizBuilder.blankSentenceFor(ok))
    }

    @Test fun `distractors for word without pos or semanticGroup are just shuffled`() {
        val noPosWord = makeWord(1, pos = null, semanticGroup = null)
        val others    = (2L..6L).map { makeWord(it, pos = null, semanticGroup = null) }
        val all       = listOf(noPosWord) + others
        val distractors = QuizBuilder.pickDistractors(noPosWord, all)
        assertEquals("Should have all other words as distractors", others.size, distractors.size)
        assertTrue("Should not include the word itself", distractors.none { it.id == noPosWord.id })
    }

    // ── FILL_IN_BLANK: wrong options only from the verified whitelist ──────────

    @Test fun `FILL_IN_BLANK wrong options come only from the whitelist`() {
        val target = makeWord(1, original = "knee", example = "He bent his knee and knelt down.",
            fillInBlankDistractors = listOf("elbow", "wrist", "nose", "chin", "ear"))
        val pool = listOf(target) + (2L..30L).map { makeWord(it) }
        repeat(200) {
            val step = QuizBuilder.buildQuizStep(target, StudyQuizType.FILL_IN_BLANK, pool)
            assertEquals(StudyQuizType.FILL_IN_BLANK, step.type)
            val wrongs = step.options - "knee"
            assertEquals(3, wrongs.size)
            assertTrue("non-whitelisted option: $wrongs", wrongs.all { it in target.fillInBlankDistractors })
            val pvp = com.example.kartonki.ui.screen.pvp.PvpGameLogic.buildQuiz(target, pool)
            if (pvp.question.contains("_____")) assertTrue("PvP non-whitelisted option: ${pvp.options}",
                (pvp.options - "knee").all { it in target.fillInBlankDistractors })
        }
    }

    @Test fun `FILL_IN_BLANK options vary between plays`() {
        val target = makeWord(1, original = "knee", example = "He bent his knee and knelt down.",
            fillInBlankDistractors = (1..15).map { "opt$it" })
        val seen = (1..100).flatMap {
            QuizBuilder.buildQuizStep(target, StudyQuizType.FILL_IN_BLANK, listOf(target)).options
        }.toSet()
        assertTrue("only ${seen.size - 1} distinct wrong options over 100 plays", seen.size - 1 >= 12)
    }

    @Test fun `word with fewer than 3 usable whitelist options gets no FILL_IN_BLANK`() {
        // "Knee" duplicates the headword ignoring case, blanks don't count.
        val target = makeWord(1, original = "knee", example = "He bent his knee and knelt down.",
            fillInBlankDistractors = listOf("elbow", "Knee", " ", "wrist"))
        val pool = listOf(target) + (2L..30L).map { makeWord(it) }
        assertFalse(StudyQuizType.FILL_IN_BLANK in QuizBuilder.availableQuizTypesFor(target, pool))
        assertEquals(listOf("elbow", "wrist"), QuizBuilder.fillBlankWrongOptions(target))
        repeat(50) {
            assertFalse(com.example.kartonki.ui.screen.pvp.PvpGameLogic.buildQuiz(target, pool).question.contains("_____"))
        }
    }

    // ── Quiz type selection ────────────────────────────────────────────────────

    @Test fun `every quiz type can be selected for a word with all fields`() {
        val word = fullWords.first()
        val selectedTypes = (1..2000).map {
            QuizBuilder.pickQuizType(word, fullWords)
        }.toSet()
        val allTypes = StudyQuizType.values().toSet()
        assertEquals("Every quiz type should be selectable for a fully-populated word",
            allTypes, selectedTypes)
    }

    @Test fun `only translation types selected when all context types are disabled`() {
        val word = fullWords.first()
        val translationTypes = setOf(
            StudyQuizType.MULTIPLE_CHOICE_TRANSLATION,
            StudyQuizType.MULTIPLE_CHOICE_REVERSE_TRANSLATION,
        )
        val types = (1..300).map {
            QuizBuilder.pickQuizType(word, fullWords, enabledTypes = setOf("translation"))
        }.toSet()
        assertEquals(translationTypes, types)
    }

    @Test fun `definition mode foreign excludes native definition types`() {
        val word = fullWords.first()
        val types = (1..500).map {
            QuizBuilder.pickQuizType(word, fullWords, definitionMode = "foreign")
        }.toSet()
        assertFalse(StudyQuizType.MULTIPLE_CHOICE_DEFINITION_NATIVE in types)
        assertFalse(StudyQuizType.MULTIPLE_CHOICE_WORD_FROM_DEF_NATIVE in types)
    }

    @Test fun `definition mode native excludes foreign definition types`() {
        val word = fullWords.first()
        val types = (1..500).map {
            QuizBuilder.pickQuizType(word, fullWords, definitionMode = "native")
        }.toSet()
        assertFalse(StudyQuizType.MULTIPLE_CHOICE_DEFINITION in types)
        assertFalse(StudyQuizType.MULTIPLE_CHOICE_WORD_FROM_DEF in types)
    }

    @Test fun `word with no definition cannot get definition quiz types`() {
        val noDefWord = makeWord(1, definition = null, definitionNative = null)
        val allWords  = listOf(noDefWord) + (2L..20L).map { makeWord(it) }
        val types = (1..500).map { QuizBuilder.pickQuizType(noDefWord, allWords) }.toSet()
        assertFalse(StudyQuizType.MULTIPLE_CHOICE_DEFINITION in types)
        assertFalse(StudyQuizType.MULTIPLE_CHOICE_WORD_FROM_DEF in types)
        assertFalse(StudyQuizType.MULTIPLE_CHOICE_DEFINITION_NATIVE in types)
        assertFalse(StudyQuizType.MULTIPLE_CHOICE_WORD_FROM_DEF_NATIVE in types)
    }

    @Test fun `word with no example cannot get fill-in-blank quiz types`() {
        val noExWord = makeWord(1, example = null, exampleNative = null)
        val allWords = listOf(noExWord) + (2L..20L).map { makeWord(it) }
        val types = (1..500).map { QuizBuilder.pickQuizType(noExWord, allWords) }.toSet()
        assertFalse(StudyQuizType.FILL_IN_BLANK in types)
    }

    @Test fun `word with isFillInBlankSafe=false cannot get fill-in-blank quiz types`() {
        val unsafeWord = makeWord(1, isFillInBlankSafe = false)
        val allWords = listOf(unsafeWord) + (2L..20L).map { makeWord(it) }
        val types = (1..500).map { QuizBuilder.pickQuizType(unsafeWord, allWords) }.toSet()
        assertFalse("Unsafe word must not be given FILL_IN_BLANK even with a valid example",
            StudyQuizType.FILL_IN_BLANK in types)
    }

    @Test fun `safe word with example can still get fill-in-blank quiz types`() {
        val safeWord = makeWord(1, isFillInBlankSafe = true)
        val allWords = listOf(safeWord) + (2L..20L).map { makeWord(it) }
        val types = (1..500).map { QuizBuilder.pickQuizType(safeWord, allWords) }.toSet()
        assertTrue("Safe word with example should be able to receive FILL_IN_BLANK",
            StudyQuizType.FILL_IN_BLANK in types)
    }

    @Test fun `FILL_IN_BLANK receives roughly double weight vs other quiz types`() {
        val word = fullWords.first()
        val counts = (1..10_000).groupingBy { QuizBuilder.pickQuizType(word, fullWords) }.eachCount()
        val fibCount = counts[StudyQuizType.FILL_IN_BLANK] ?: 0
        val translationCount = counts[StudyQuizType.MULTIPLE_CHOICE_TRANSLATION] ?: 0
        // With 1 pool-entry each for translation + 4 definition types + 2 for fill-in-blank,
        // the pool has 7 entries → fill-in-blank has 2/7 ≈ 28.6% vs 1/7 ≈ 14.3% each.
        // Ratio of fib/translation should be roughly 2; allow 1.5–2.5 for statistical noise.
        val ratio = fibCount.toDouble() / translationCount
        assertTrue("FILL_IN_BLANK should appear ~2x as often as TRANSLATION; " +
                "got fib=$fibCount, translation=$translationCount (ratio=$ratio)",
            ratio in 1.5..2.5)
    }

    // ── Fallback behaviour ────────────────────────────────────────────────────

    @Test fun `fallbackTranslation always produces valid step with correct answer in options`() {
        (1..20).forEach { n ->
            val word = makeWord(99)
            val context = (1L..n.toLong()).map { makeWord(it) }
            val step = QuizBuilder.fallbackTranslation(word, context + word)
            assertTrue("Fallback: correct answer must be in options",
                step.options.contains(step.correctAnswer))
            assertEquals(StudyQuizType.MULTIPLE_CHOICE_TRANSLATION, step.type)
        }
    }

    // ── Hebrew / RTL words ────────────────────────────────────────────────────

    @Test fun `hebrew words produce valid quiz steps`() {
        val hebrewWords = (1L..20L).map { id ->
            Word(id = id, original = "מילה$id", translation = "перевод$id", rarity = Rarity.COMMON,
                languagePair = "he-ru", pos = "noun", semanticGroup = "hardware",
                definition = "מילה $id היא.", definitionNative = "Это слово $id.",
                example = "אני רואה מילה$id כאן.", exampleNative = "Я вижу מילה$id здесь.",
                transliteration = "mila$id")
        }
        StudyQuizType.values().forEach { type ->
            val step = QuizBuilder.buildQuizStep(hebrewWords[0], type, hebrewWords)
            assertEquals("Hebrew $type: expected 4 options", 4, step.options.size)
            assertTrue("Hebrew $type: correct answer must be in options",
                step.options.any { it.equals(step.correctAnswer, ignoreCase = true) })
        }
    }

    // ── HebrewBlankMatcher integration via FILL_IN_BLANK ──────────────────────

    private fun hebrewWord(
        id: Long,
        original: String,
        example: String?,
    ) = Word(
        id = id, original = original, translation = "перевод$id", rarity = Rarity.COMMON,
        languagePair = "he-ru", pos = "noun", semanticGroup = "test",
        definition = "תֵּאוּר $id.", definitionNative = "Это слово $id.",
        example = example, exampleNative = "Русский пример $id.",
        transliteration = "translit$id",
        fillInBlankDistractors = listOf("אלף$id", "בית$id", "גימל$id"),
    )

    @Test fun `FILL_IN_BLANK hebrew with prefix lamed produces correct blank`() {
        // original "בֵּית מִשְׁפָּט" appears as "לְבֵית מִשְׁפָּט" in example (prefix ל).
        // Strict replace would fail; HebrewBlankMatcher should succeed.
        val word = hebrewWord(1, "בֵּית מִשְׁפָּט",
            example = "הַתְּבִיעָה הֻגְּשָׁה לְבֵית מִשְׁפָּט בְּתֵל אָבִיב.")
        val pool = (2L..20L).map { hebrewWord(it, "מילה$it", "אני רואה מילה$it.") }
        val step = QuizBuilder.buildQuizStep(word, StudyQuizType.FILL_IN_BLANK, pool + word)
        assertEquals(StudyQuizType.FILL_IN_BLANK, step.type)
        assertTrue("Question must contain blank marker; got: ${step.question}",
            step.question.contains("_____"))
        assertEquals(word.original, step.correctAnswer)
    }

    @Test fun `FILL_IN_BLANK hebrew with double-prefix multi-token`() {
        // Compound phrase: article ה on both noun and adjective.
        val word = hebrewWord(1, "קַלְמָר עֲנָק",
            example = "הַקַּלְמָר הָעֲנָק נֵאֱבַק עִם לִוְיָתָן.")
        val pool = (2L..20L).map { hebrewWord(it, "מילה$it", "אני רואה מילה$it.") }
        val step = QuizBuilder.buildQuizStep(word, StudyQuizType.FILL_IN_BLANK, pool + word)
        assertTrue(step.question.contains("_____"))
        assertEquals(word.original, step.correctAnswer)
    }

    @Test fun `FILL_IN_BLANK hebrew suffix-flexion falls back to translation`() {
        // Real form mismatch: original singular, example uses possessive suffix.
        // Matcher returns null → fallbackTranslation kicks in.
        val word = hebrewWord(1, "חוֹטֶם",
            example = "הַמְּשׁוֹרֵר תֵּאֵר אֶת חוֹטְמָהּ הָעֲדִין.")
        val pool = (2L..20L).map { hebrewWord(it, "מילה$it", "אני רואה מילה$it.") }
        val step = QuizBuilder.buildQuizStep(word, StudyQuizType.FILL_IN_BLANK, pool + word)
        // Fallback to MULTIPLE_CHOICE_TRANSLATION when blank can't be made
        assertEquals(StudyQuizType.MULTIPLE_CHOICE_TRANSLATION, step.type)
        assertEquals(word.translation, step.correctAnswer)
    }

    @Test fun `FILL_IN_BLANK english still uses strict replace (case-insensitive)`() {
        // English path: whole-word, case-insensitive replace.
        val word = makeWord(1, original = "cookie",
            example = "I baked a Cookie for my daughter.")
        val step = QuizBuilder.buildQuizStep(word, StudyQuizType.FILL_IN_BLANK, fullWords + word)
        assertTrue("Whole-word replace should swap 'Cookie' (case-insensitive)",
            step.question.contains("_____"))
    }

    @Test fun `FILL_IN_BLANK does not match headword inside a longer word`() {
        // "run" appears only inside "running" — a substring match would blank the
        // middle of a word ("I love _____ning daily."). Word-bounded match must
        // reject it and fall back to translation.
        val word = makeWord(99, original = "run", example = "I love running daily.")
        val allWords = listOf(word) + (1L..6L).map { makeWord(it) }
        val step = QuizBuilder.buildQuizStep(word, StudyQuizType.FILL_IN_BLANK, allWords)
        assertEquals("Substring 'run' inside 'running' must NOT make a blank — should fall back",
            StudyQuizType.MULTIPLE_CHOICE_TRANSLATION, step.type)
    }

    @Test fun `FILL_IN_BLANK blanks a standalone headword`() {
        val word = makeWord(99, original = "run", example = "I run every morning.")
        val allWords = listOf(word) + (1L..6L).map { makeWord(it) }
        val step = QuizBuilder.buildQuizStep(word, StudyQuizType.FILL_IN_BLANK, allWords)
        assertEquals(StudyQuizType.FILL_IN_BLANK, step.type)
        assertTrue("Standalone 'run' must be blanked", step.question.contains("_____"))
    }

    @Test fun `availableQuizTypesFor omits FILL_IN_BLANK when headword only appears inside a longer word`() {
        // Guards the ProblemWords mastery deadlock: availableQuizTypesFor must not
        // promise FILL_IN_BLANK when buildQuizStep would silently downgrade it.
        val word = makeWord(99, original = "run", example = "I love running.", isFillInBlankSafe = true)
        val allWords = listOf(word) + (1L..10L).map { makeWord(it) }
        val types = QuizBuilder.availableQuizTypesFor(word, allWords)
        assertFalse("FILL_IN_BLANK must not be 'available' when no standalone headword in example",
            StudyQuizType.FILL_IN_BLANK in types)
    }

    @Test fun `FILL_IN_BLANK falls back when example empty`() {
        val word = hebrewWord(1, "כֶּלֶב", example = "")
        val pool = (2L..20L).map { hebrewWord(it, "מילה$it", "אני רואה מילה$it.") }
        // availableQuizTypesFor filters out FILL_IN_BLANK when example is null/blank,
        // but buildQuizStep handles the case via fallback when invoked directly.
        // Empty example string still hits matcher → returns null → fallback.
        val step = QuizBuilder.buildQuizStep(word, StudyQuizType.FILL_IN_BLANK, pool + word)
        assertEquals(StudyQuizType.MULTIPLE_CHOICE_TRANSLATION, step.type)
    }

    @Test fun `FILL_IN_BLANK hebrew with bare ה article on single word`() {
        val word = hebrewWord(1, "כֶּלֶב", example = "הַכֶּלֶב נָבַח כָּל הַלַּיְלָה.")
        val pool = (2L..20L).map { hebrewWord(it, "מילה$it", "אני רואה מילה$it.") }
        val step = QuizBuilder.buildQuizStep(word, StudyQuizType.FILL_IN_BLANK, pool + word)
        assertEquals(StudyQuizType.FILL_IN_BLANK, step.type)
        assertTrue(step.question.contains("_____"))
    }

    // ── Difficulty tiers by word level ────────────────────────────────────────

    private fun typesAtLevel(level: Int, enabled: Set<String> = setOf("translation", "definition", "fill_blank")) =
        (1..2000).map {
            QuizBuilder.pickQuizType(fullWords.first(), fullWords, enabledTypes = enabled, wordLevel = level)
        }.toSet()

    @Test fun `level 0 word gets only translation in both directions`() {
        assertEquals(
            setOf(StudyQuizType.MULTIPLE_CHOICE_TRANSLATION, StudyQuizType.MULTIPLE_CHOICE_REVERSE_TRANSLATION),
            typesAtLevel(0),
        )
    }

    @Test fun `level 1 word adds native definitions but no foreign text`() {
        assertEquals(
            setOf(
                StudyQuizType.MULTIPLE_CHOICE_TRANSLATION,
                StudyQuizType.MULTIPLE_CHOICE_REVERSE_TRANSLATION,
                StudyQuizType.MULTIPLE_CHOICE_DEFINITION_NATIVE,
                StudyQuizType.MULTIPLE_CHOICE_WORD_FROM_DEF_NATIVE,
            ),
            typesAtLevel(1),
        )
    }

    @Test fun `level 2 and max level words get every quiz type`() {
        assertEquals(StudyQuizType.entries.toSet(), typesAtLevel(2))
        assertEquals(StudyQuizType.entries.toSet(), typesAtLevel(5))
    }

    @Test fun `tier falls back to enabled types when settings leave the tier empty`() {
        // Translation disabled → level-0 tier is empty; must still respect the settings
        // (never resurrect a disabled type) and pick from what IS enabled.
        val types = typesAtLevel(0, enabled = setOf("fill_blank"))
        assertEquals(setOf(StudyQuizType.FILL_IN_BLANK), types)
    }

    @Test fun `buildSteps treats words without progress as level 0`() {
        val levels = mapOf(fullWords[0].id to 3) // only word 1 has progress
        repeat(50) {
            val steps = QuizBuilder.buildSteps(fullWords, levelsByWord = levels)
            val tier0 = QuizBuilder.typesForLevel(0)
            steps.filter { it.word.id != fullWords[0].id }.forEach {
                assertTrue("New word ${it.word.id} got ${it.type}", it.type in tier0)
            }
        }
    }

    @Test fun `buildSteps without levels keeps the untiered mix`() {
        val types = (1..30).flatMap { QuizBuilder.buildSteps(fullWords).map { it.type } }.toSet()
        assertTrue(StudyQuizType.FILL_IN_BLANK in types)
        assertTrue(StudyQuizType.MULTIPLE_CHOICE_DEFINITION in types)
    }

    // ── Reverse translation (native → foreign) ────────────────────────────────

    @Test fun `REVERSE_TRANSLATION asks the translation and expects the foreign word`() {
        repeat(50) {
            val word = fullWords.random()
            val step = QuizBuilder.buildQuizStep(word, StudyQuizType.MULTIPLE_CHOICE_REVERSE_TRANSLATION, fullWords)
            assertEquals(StudyQuizType.MULTIPLE_CHOICE_REVERSE_TRANSLATION, step.type)
            assertEquals(word.translation, step.question)
            assertEquals(word.original, step.correctAnswer)
            assertEquals(4, step.options.size)
            assertEquals(4, step.options.toSet().size)
            assertTrue(step.options.contains(word.original))
        }
    }

    @Test fun `REVERSE_TRANSLATION never offers a synonym with the same translation`() {
        val target = makeWord(1, original = "big", translation = "большой")
        val synonym = makeWord(2, original = "large", translation = "Большой ")
        val pool = listOf(target, synonym) + (3L..20L).map { makeWord(it) }
        repeat(200) {
            val step = QuizBuilder.buildQuizStep(target, StudyQuizType.MULTIPLE_CHOICE_REVERSE_TRANSLATION, pool)
            assertFalse("Synonym 'large' is also correct for 'большой'", "large" in step.options)
        }
    }

    // ── Other senses of the same word are never distractors ─────────────────────

    /**
     * key = «тональность» must never be offered «ключ» (another key) — both would be right,
     * only one counted. Same for March/march (case) and for PvP, whose pool is the whole
     * collection. Every quiz type, many shuffles.
     */
    @Test fun `other senses of the same word never appear as options`() {
        val music = makeWord(1, original = "key", translation = "тональность",
            definition = "The main note of a piece.", definitionNative = "Главная нота пьесы.",
            example = "The song is in the key of D.")
        val door = makeWord(2, original = "Key", translation = "ключ",
            definition = "A metal thing that opens a lock.", definitionNative = "Открывает замок.",
            example = "I lost my key again.")
        val pool = listOf(music, door) + (10L..20L).map { makeWord(it) }
        repeat(200) {
            StudyQuizType.entries.forEach { type ->
                val step = QuizBuilder.buildQuizStep(music, type, pool)
                val forbidden = setOf("ключ", "A metal thing that opens a lock.", "Открывает замок.")
                assertTrue("$type offered another sense: ${step.options}", step.options.none { it in forbidden })
                assertEquals("$type: options must be unique ignoring case: ${step.options}",
                    step.options.size, step.options.map { it.trim().lowercase() }.toSet().size)
            }
            val pvp = com.example.kartonki.ui.screen.pvp.PvpGameLogic.buildQuiz(music, pool)
            assertTrue("PvP offered another sense: ${pvp.options}",
                pvp.options.none { it == "ключ" || it == "A metal thing that opens a lock." || it == "Key" })
        }
    }

    /** Closed world: options only from the word's own set, never a reviewed conflict. */
    @Test fun `options come only from the own set and never from quizConflicts`() {
        val target = makeWord(1).copy(setId = 5, quizConflicts = listOf(2L))
        val conflict = makeWord(2).copy(setId = 5)                       // e.g. sunshine/sunlight
        val reverseConflict = makeWord(3).copy(setId = 5, quizConflicts = listOf(1L)) // symmetric
        val mates = (4L..12L).map { makeWord(it).copy(setId = 5) }
        val foreign = (100L..130L).map { makeWord(it).copy(setId = 9) }
        val pool = listOf(target, conflict, reverseConflict) + mates + foreign
        val allowed = mates.flatMap { listOfNotNull(it.original, it.translation, it.definition, it.definitionNative) }.toSet() +
            listOfNotNull(target.original, target.translation, target.definition, target.definitionNative) +
            target.fillInBlankDistractors
        repeat(100) {
            StudyQuizType.entries.forEach { type ->
                val step = QuizBuilder.buildQuizStep(target, type, pool)
                assertTrue("$type used a foreign/conflicting word: ${step.options}", step.options.all { it in allowed })
            }
            val pvp = com.example.kartonki.ui.screen.pvp.PvpGameLogic.buildQuiz(target, pool)
            assertTrue("PvP used a foreign/conflicting word: ${pvp.options}", pvp.options.all { it in allowed })
        }
    }

    /** «Мой ответ тоже правильный»: a disputed option is never offered for that word again. */
    @Test fun `disputed options are never offered again`() {
        val pool = (1L..12L).map { makeWord(it) }
        val disputedTr = pool[1].translation
        val target = pool[0].copy(disputedOptions = setOf(disputedTr, "alpha1"))
        val p2 = listOf(target) + pool.drop(1)
        repeat(200) {
            val tr = QuizBuilder.buildQuizStep(target, StudyQuizType.MULTIPLE_CHOICE_TRANSLATION, p2)
            assertFalse(disputedTr in tr.options)
            val fib = QuizBuilder.buildQuizStep(target, StudyQuizType.FILL_IN_BLANK, p2)
            assertFalse("alpha1" in fib.options)
            assertFalse(disputedTr in com.example.kartonki.ui.screen.pvp.PvpGameLogic.buildQuiz(target, p2).options)
        }
    }

    // ── Wrong options are always the same part of speech ───────────────────────

    @Test fun `exactly 3 same-pos set-mates - other parts of speech never mix in`() {
        val verb = makeWord(1, pos = "verb")
        val verbs = (2L..4L).map { makeWord(it, pos = "verb", semanticGroup = "groupB") }
        val nouns = (5L..25L).map { makeWord(it, pos = "noun") }
        val pool = listOf(verb) + verbs + nouns
        repeat(100) {
            assertEquals(verbs.map { it.id }.toSet(), QuizBuilder.pickDistractors(verb, pool).take(3).map { it.id }.toSet())
            val step = QuizBuilder.buildQuizStep(verb, StudyQuizType.MULTIPLE_CHOICE_REVERSE_TRANSLATION, pool)
            assertEquals(verbs.map { it.original }.toSet(), step.options.toSet() - verb.original)
        }
    }

    @Test fun `fewer than 3 same-pos set-mates - options come from the whitelist, in lesson and PvP`() {
        val list = listOf("hire", "scold", "visit", "obey", "take in")
        val verb = makeWord(1, original = "adopt", pos = "verb", example = "They want to adopt a boy.",
            fillInBlankDistractors = list).copy(quizConflicts = listOf(2L))
        val synonym = makeWord(2, original = "take in", pos = "verb")
        val pool = listOf(verb, synonym, makeWord(3, pos = "verb")) + (5L..25L).map { makeWord(it) }
        val types = QuizBuilder.availableQuizTypesFor(verb, pool)
        assertEquals(setOf(StudyQuizType.MULTIPLE_CHOICE_REVERSE_TRANSLATION, StudyQuizType.MULTIPLE_CHOICE_WORD_FROM_DEF,
            StudyQuizType.MULTIPLE_CHOICE_WORD_FROM_DEF_NATIVE, StudyQuizType.FILL_IN_BLANK), types)
        repeat(100) {
            (types - StudyQuizType.FILL_IN_BLANK).forEach { type ->
                val step = QuizBuilder.buildQuizStep(verb, type, pool)
                assertEquals(type, step.type)
                assertEquals(4, step.options.toSet().size)
                assertTrue("${step.options}", (step.options - "adopt").all { it in list && it != "take in" })
            }
            val pvp = com.example.kartonki.ui.screen.pvp.PvpGameLogic.buildQuiz(verb, pool)
            assertEquals("adopt", pvp.correctAnswer)
            assertTrue("${pvp.options}", (pvp.options - "adopt").all { it in list })
        }
        // A brand-new word (level 0) still gets a translation question.
        assertEquals(StudyQuizType.MULTIPLE_CHOICE_REVERSE_TRANSLATION, QuizBuilder.pickQuizType(verb, pool, wordLevel = 0))
    }
}
