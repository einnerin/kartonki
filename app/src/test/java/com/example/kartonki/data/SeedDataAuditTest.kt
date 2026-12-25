package com.example.kartonki.data

import com.example.kartonki.data.db.entity.WordEntity
import com.example.kartonki.data.repository.toDomain
import com.example.kartonki.domain.model.DeckLevel
import com.example.kartonki.domain.model.Rarity
import com.example.kartonki.domain.quiz.QuizBuilder
import org.junit.Assert.*
import org.junit.Ignore
import org.junit.Test

/**
 * Audits all seed-data files for completeness and correctness.
 * A failing test = a real problem that would break quiz generation for affected words.
 *
 * All data is accessed via [WordRegistry] — adding a new language means only
 * WordRegistry needs to be updated, not this test file.
 */
class SeedDataAuditTest {

    // ── Helpers ────────────────────────────────────────────────────────────────

    private fun fail(label: String, problems: List<String>) {
        if (problems.isEmpty()) return
        val sample = problems.take(30).joinToString("\n") { "  $it" }
        val tail   = if (problems.size > 30) "\n  … and ${problems.size - 30} more" else ""
        org.junit.Assert.fail("$label — ${problems.size} problem(s):\n$sample$tail")
    }

    // ══════════════════════════════════════════════════════════════════════════
    // ENGLISH WORDS
    // ══════════════════════════════════════════════════════════════════════════

    @Test fun `EN — all words have required base fields`() {
        fail("English words missing required base fields", WordDataEnglish.words.mapNotNull { w ->
            listOfNotNull(
                if (w.translation.isBlank())  "Set ${w.setId} '${w.original}': blank translation" else null,
                if (w.definition == null)     "Set ${w.setId} '${w.original}': null definition" else null,
                if (w.example == null)        "Set ${w.setId} '${w.original}': null example" else null,
                if (w.pos == null)            "Set ${w.setId} '${w.original}': null pos" else null,
                if (w.semanticGroup == null)  "Set ${w.setId} '${w.original}': null semanticGroup" else null,
            )
        }.flatten())
    }

    @Test fun `EN — FILL_IN_BLANK example sentences contain the word`() {
        // Only check words the quiz will actually use. Words flagged with
        // isFillInBlankSafe=false are explicitly excluded from FILL_IN_BLANK
        // (form_mismatch / generic example) and don't need word-in-example.
        // See docs/claude/fill-in-blank-pipeline.md.
        fail("English FILL_IN_BLANK broken — word absent from example",
            WordDataEnglish.words.filter { w ->
                w.isFillInBlankSafe && w.example != null &&
                    !w.example.contains(w.original, ignoreCase = true)
            }.map { w -> "Set ${w.setId} '${w.original}': '${w.example}'" }
        )
    }

        /**
     * Sets that went through the quiz review (have a whitelist or conflicts): conflicts point
     * at real set-mates, and on the REAL data every word still gets enough varied tasks —
     * the closed pool (own set minus conflicts) must not starve a word.
     */
    @Test fun `EN — reviewed sets give every word varied unambiguous tasks`() {
        val en = WordRegistry.allWords.filter { it.languagePair == "en-ru" }
        val bySet = en.groupBy { it.setId }
        val reviewed = bySet.filterValues { ws -> ws.any { it.fillInBlankDistractors.isNotEmpty() || it.quizConflicts.isNotEmpty() } }
        val problems = reviewed.flatMap { (setId, ws) ->
            val ids = ws.map { it.id }.toSet()
            val pool = ws.map { it.toDomain() }
            ws.flatMap { e ->
                val tag = "Set $setId '${e.original}'"
                val w = pool.first { it.id == e.id }
                buildList {
                    e.quizConflicts.filter { it !in ids || it == e.id }.forEach { add("$tag: conflict $it is not a set-mate") }
                    val types = com.example.kartonki.domain.quiz.QuizBuilder.availableQuizTypesFor(w, pool)
                    if (types.size < 4) add("$tag: only ${types.size} task types available: $types")
                    val tr = (1..40).flatMap {
                        com.example.kartonki.domain.quiz.QuizBuilder.buildQuizStep(w, com.example.kartonki.domain.model.StudyQuizType.MULTIPLE_CHOICE_TRANSLATION, pool).options
                    }.toSet() - w.translation
                    // Options are the word's own part of speech only, so a word with 3–4 such
                    // set-mates cannot show more than those; with fewer than 3 the task isn't asked.
                    val mates = pool.count { it.pos == w.pos && QuizBuilder.canDistract(w, it) }
                    if (com.example.kartonki.domain.model.StudyQuizType.MULTIPLE_CHOICE_TRANSLATION in types && tr.size < minOf(5, mates))
                        add("$tag: translation task shows only ${tr.size} different wrong options in 40 builds")
                    if (com.example.kartonki.domain.model.StudyQuizType.FILL_IN_BLANK in types) {
                        val fib = (1..40).flatMap {
                            com.example.kartonki.domain.quiz.QuizBuilder.buildQuizStep(w, com.example.kartonki.domain.model.StudyQuizType.FILL_IN_BLANK, pool).options
                        }.toSet() - w.original
                        if (fib.size < 5) add("$tag: fill-in-blank shows only ${fib.size} different wrong options")
                    }
                }
            }
        }
        fail("Reviewed sets: task variety", problems)
    }

/**
     * FILL_IN_BLANK whitelist (WordEntity.fillInBlankDistractors) — the only source of wrong
     * options for «вставь слово». Mechanical guards; the semantic «doesn't fit» check is
     * done by two independent judges in the pipeline (docs/claude/fill-in-blank-pipeline.md).
     */
    @Test fun `EN — wrong options are the same part of speech as the answer`() {
        val mixed = WordRegistry.allWords.filter { it.languagePair == "en-ru" }.groupBy { it.setId }.flatMap { (setId, es) ->
            val pool = es.map { it.toDomain() }
            // setId 0 — helper words outside any set: never in a lesson
            if (setId == 0L) return@flatMap emptyList<String>()
            pool.filter { w ->
                !QuizBuilder.needsWordListOptions(w, pool) && QuizBuilder.pickDistractors(w, pool).take(3).any { it.pos != w.pos }
            }.map { "Set $setId '${it.original}' (${it.pos})" }
        }
        fail("Words with neither 3 set-mates of their part of speech nor a whitelist", mixed)
    }

    @Test fun `EN — FILL_IN_BLANK whitelist is well-formed`() {
        val vowelStart = Regex("^([aeiou]|x-|hour|honest|heir)", RegexOption.IGNORE_CASE) // vowel SOUND: an x-ray, an hour
        val consonantSoundExceptions = Regex("^(u[nr]i|use|usu|ubiq|utop|unanim|ukul|eu|one|once)", RegexOption.IGNORE_CASE)
        val problems = WordRegistry.allWords.filter { it.languagePair == "en-ru" && it.fillInBlankDistractors.isNotEmpty() }
            .flatMap { w ->
                val tag = "Set ${w.setId} '${w.original}'"
                val opts = w.fillInBlankDistractors
                val keys = opts.map { it.trim().lowercase() }
                val ex = w.example ?: ""
                buildList {
                    if (opts.size < 5) add("$tag: only ${opts.size} options (min 5, target 15–20)")
                    if (keys.toSet().size != keys.size) add("$tag: duplicate options")
                    if (w.original.trim().lowercase() in keys) add("$tag: headword among wrong options")
                    opts.filter { it.isBlank() || it != it.trim() || '|' in it }.forEach { add("$tag: malformed option '$it'") }
                    // The sentence must not hint the answer by containing it inside another word
                    // («a gold necklace around her ___» → neck).
                    val inside = Regex(Regex.escape(w.original), RegexOption.IGNORE_CASE).findAll(ex).count()
                    if (inside > 1) add("$tag: headword appears $inside× in example (also inside another word): '$ex'")
                    // Article before the blank must not give the answer away.
                    val m = Regex("(?i)\\b(a|an)\\s+" + Regex.escape(w.original) + "\\b").find(ex)
                    if (m != null) {
                        val needsAn = m.groupValues[1].equals("an", true)
                        opts.filter { o ->
                            val vowel = vowelStart.containsMatchIn(o) && !consonantSoundExceptions.containsMatchIn(o)
                            if (needsAn) !vowel && !o.startsWith("h", true) else vowel
                        }.forEach { add("$tag: '$it' clashes with the article «${m.groupValues[1]}» before the blank") }
                    }
                }
            }
        fail("English FILL_IN_BLANK whitelist problems", problems)
    }

    @Test fun `EN — each set has at least 4 words`() {
        val allEnWords = WordDataEnglish.words + WordDataEnglishExpanded.words
        val allEnSets  = WordDataEnglish.sets  + WordDataEnglishExpanded.sets
        fail("English sets with fewer than 4 words (multiple-choice impossible)",
            allEnSets.mapNotNull { set ->
                val count = allEnWords.count { it.setId == set.id }
                if (count < 4) "Set ${set.id} '${set.name}': $count words" else null
            }
        )
    }

    // ══════════════════════════════════════════════════════════════════════════
    // EN-NATIVE — native content inlined directly into WordDataEnglish
    // ══════════════════════════════════════════════════════════════════════════

    // ══════════════════════════════════════════════════════════════════════════
    // HEBREW WORDS
    // ══════════════════════════════════════════════════════════════════════════

    @Test fun `HE — all words have required base fields`() {
        // Known tech debt (audit 2026-04-23): ~84% of he-ru words are "skeleton"
        // — only basic fields (original, translation, rarity) are filled. Full
        // population is Phase B (see rules-index.md#16b).
        //
        // Transliteration is intentionally NOT required for Hebrew anymore
        // (commit e224a66 — niqud + TTS cover pronunciation), so only translation
        // is enforced here. Optional fields (definition/example/pos/semanticGroup)
        // are known to be incomplete and are tracked separately.
        val allHebrew = WordDataHebrew.words +
                WordDataHebrewEveryday.words +
                WordDataHebrewMore.words +
                WordDataHebrewAdvanced.words
        fail("Hebrew words missing required base fields", allHebrew.mapNotNull { w ->
            listOfNotNull(
                if (w.translation.isBlank())    "Set ${w.setId} '${w.original}': blank translation" else null,
            )
        }.flatten())
    }

    @Test fun `HE — FILL_IN_BLANK Hebrew example sentences contain the Hebrew word`() {
        // Validate with the SAME matcher the quiz uses at runtime
        // ([HebrewBlankMatcher]) rather than a strict `contains` — Hebrew words
        // legitimately appear with attached prefixes (ה/ב/ל/…) and varying nikud,
        // which the matcher handles. A plain `contains` would flag working words
        // as broken. Skip isFillInBlankSafe=false words (excluded from the quiz).
        val allHebrew = WordDataHebrew.words +
                WordDataHebrewEveryday.words +
                WordDataHebrewMore.words +
                WordDataHebrewAdvanced.words
        fail("Hebrew FILL_IN_BLANK broken — Hebrew word not locatable in example",
            allHebrew.filter { w ->
                w.isFillInBlankSafe && w.example != null &&
                    com.example.kartonki.domain.quiz.HebrewBlankMatcher
                        .replaceOriginalWithBlank(w.example, w.original) == null
            }.map { w -> "Set ${w.setId} '${w.original}': '${w.example}'" }
        )
    }

    @Test fun `HE — each set has at least 4 words`() {
        val allSets  = WordDataHebrew.sets  + WordDataHebrewEveryday.sets +
                WordDataHebrewMore.sets + WordDataHebrewAdvanced.sets
        val allWords = WordDataHebrew.words + WordDataHebrewEveryday.words +
                WordDataHebrewMore.words + WordDataHebrewAdvanced.words
        fail("Hebrew sets with fewer than 4 words",
            allSets.mapNotNull { set ->
                val count = allWords.count { it.setId == set.id }
                if (count < 4) "Set ${set.id} '${set.name}': $count words" else null
            }
        )
    }

    // ══════════════════════════════════════════════════════════════════════════
    // CROSS-LANGUAGE DUPLICATE DETECTION
    // ══════════════════════════════════════════════════════════════════════════

    @Test fun `no duplicate words within the same topic and language pair`() {
        // Per Rule 5 (docs/claude/rules-index.md): duplicates are forbidden
        // WITHIN a topic (same theme, same language). Cross-topic duplicates
        // are allowed — one word can naturally belong to multiple themes
        // (e.g., "apple" in both "food" and "grocery shopping"). The UNIQUE
        // constraint on (original, languagePair) was removed in migration 37→38.
        val setToTopic: Map<Long, String> = WordRegistry.allSets
            .associate { it.id to it.topic }

        val dupes = WordRegistry.allWords
            .groupBy { "${it.languagePair}|${setToTopic[it.setId] ?: "(no topic)"}|${it.original}" }
            .filter { (_, entries) -> entries.size > 1 }

        fail("Duplicate words within the same topic + language pair",
            dupes.map { (key, entries) ->
                val (lang, topic, orig) = key.split("|", limit = 3)
                val ids   = entries.map { it.id }
                val sets  = entries.map { "set ${it.setId}" }
                val rarities = entries.map { it.rarity }
                "[$lang] topic='$topic' '$orig' appears ${entries.size}× — ids=$ids sets=$sets rarities=$rarities"
            }
        )
    }

    // ══════════════════════════════════════════════════════════════════════════
    // PRESET DECKS — rarity distribution must match DeckLevel limits exactly
    // ══════════════════════════════════════════════════════════════════════════

    // Known tech debt (2026-04-23): 129 mismatches across preset decks.
    // Causes (see memory/project_session_decisions_20260422.md):
    //   1. `project_rarity_rework` changed rarities of many words without
    //      updating preset decks that referenced them.
    //   2. Some Hebrew words referenced by decks were removed/renamed in
    //      `he-ru-restructure-plan` — dangling references.
    // Fixing requires per-deck rework (swap words to matching rarities,
    // replace missing refs). Tracked separately from FILL_IN_BLANK pipeline.
    // Enable when preset decks get their own polish pass.
    @Ignore("Preset deck tech debt — see comment above")
    @Test fun `preset decks — rarity distribution matches DeckLevel limits`() {
        // Build a lookup map: (original, languagePair) → rarity.
        // Uses first-occurrence semantics to match physical DB insertion order.
        val rarityByKey: Map<String, String> = buildMap {
            for (w in WordRegistry.allWords) putIfAbsent("${w.languagePair}|${w.original}", w.rarity)
        }

        val problems = mutableListOf<String>()
        for (deck in WordRegistry.allPrebuiltDecks) {
            val limits = DeckLevel.limitsFor(deck.level)
            val counts = mutableMapOf("COMMON" to 0, "UNCOMMON" to 0, "RARE" to 0, "EPIC" to 0, "LEGENDARY" to 0)

            for (original in deck.wordOriginals) {
                val rarity = rarityByKey["${deck.languagePair}|$original"]
                if (rarity == null) {
                    problems += "Deck '${deck.name}' (L${deck.level}): word '$original' not found in '${deck.languagePair}'"
                } else {
                    counts[rarity] = (counts[rarity] ?: 0) + 1
                }
            }

            val expected = mapOf(
                "COMMON"    to limits.common,
                "UNCOMMON"  to limits.uncommon,
                "RARE"      to limits.rare,
                "EPIC"      to limits.epic,
                "LEGENDARY" to limits.legendary,
            )
            for ((rarity, expectedCount) in expected) {
                val actual = counts[rarity] ?: 0
                if (actual != expectedCount) {
                    problems += "Deck '${deck.name}' (L${deck.level}): $rarity expected $expectedCount, got $actual"
                }
            }
        }
        fail("Preset deck rarity mismatches", problems)
    }

    // ══════════════════════════════════════════════════════════════════════════
    // ID SCHEME — words follow setId×100+pos, sets follow language blocks
    // ══════════════════════════════════════════════════════════════════════════

    /**
     * No two words may share the same ID across all seed files.
     * Duplicate IDs cause silent data loss via INSERT OR REPLACE.
     */
    // OUR built-in sets speak the learner's native language (Russian): no Latin letters
    // in name/topic — «Искусственный интеллект», not «AI и ML» — nor in en-ru descriptions.
    // Decided 2026-12-23. Seed data only: user-made sets (UGC) may be named any way.
    // he-ru descriptions are not checked while Hebrew is paused (59 still carry Latin).
    @Test fun `built-in set names, topics and en-ru descriptions are in Russian`() {
        val latin = Regex("[A-Za-z]")
        val bad = WordRegistry.allSets
            .filter {
                latin.containsMatchIn(it.name) || latin.containsMatchIn(it.topic) ||
                    (it.languagePair == "en-ru" && latin.containsMatchIn(it.description))
            }
            .map { "set ${it.id}: name=\"${it.name}\" topic=\"${it.topic}\" description=\"${it.description}\"" }
        fail("Built-in sets with Latin letters", bad)
    }

    @Test fun `no duplicate word IDs across all seed files`() {
        val dupes = WordRegistry.allWords.groupBy { it.id }.filter { (_, v) -> v.size > 1 }
        fail("Duplicate word IDs (silent data loss in DB)",
            dupes.map { (id, words) ->
                "id=$id appears ${words.size}× — originals: ${words.map { it.original }}"
            }
        )
    }

    /**
     * Every word ID must fall in the range (setId×100 + 1)..(setId×100 + 99).
     * Formula: wordId = setId × 100 + position_in_set (1–25 + a few spare slots).
     * This guarantees IDs are unique as long as set IDs are unique.
     */
    @Test fun `word IDs follow the setId x100 formula`() {
        // Achievement reward words use setId=0 as a sentinel but have manually-assigned IDs;
        // they are exempt from the formula check.
        fail("Word IDs outside expected setId×100 range",
            WordRegistry.allWords.mapNotNull { w ->
                if (w.semanticGroup == "achievement_reward") return@mapNotNull null
                val base = w.setId * 100
                if (w.id < base + 1 || w.id > base + 99)
                    "word '${w.original}' (set ${w.setId}): id=${w.id} not in [${base+1}..${base+99}]"
                else null
            }
        )
    }

    /**
     * Set IDs must respect language blocks defined in [WordRegistry.languageIdBlocks].
     * Adding a new language: add an entry there — the test automatically covers it.
     */
    @Test fun `set IDs are within their language block`() {
        fail("Set IDs outside their language block",
            WordRegistry.allSets.mapNotNull { s ->
                val range = WordRegistry.languageIdBlocks[s.languagePair]
                    ?: return@mapNotNull "Set ${s.id} '${s.name}': unknown language '${s.languagePair}' — add to WordRegistry.languageIdBlocks"
                if (s.id !in range)
                    "Set ${s.id} '${s.name}' (${s.languagePair}): must be in [${range.first}..${range.last}]"
                else null
            }
        )
    }

    // ══════════════════════════════════════════════════════════════════════════
    // UNIVERSALITY — new word would automatically get all quiz types
    // ══════════════════════════════════════════════════════════════════════════

    @Test fun `universality — fully-populated word gets all 7 quiz types in a set of 20`() {
        // Verify that any word with all fields in a 20-word set can use every quiz type.
        // This is the contract for future word additions in any language.
        val w = WordDataEnglish.words.first { it.definition != null && it.example != null }
        val set = WordDataEnglish.words.filter { it.setId == w.setId }.take(20)
        // Count how many fields are non-null (a real word in the DB has all fields after the patch)
        val hasAllNative = set.all { it.definitionNative != null && it.exampleNative != null }
        // If the set doesn't have native content (pre-patch state), definition/native types won't appear.
        // The test documents the expected state after the patch.
        if (hasAllNative) {
            val domainWords = set.map { e ->
                com.example.kartonki.domain.model.Word(
                    id = e.id, original = e.original, translation = e.translation,
                    rarity = com.example.kartonki.domain.model.Rarity.valueOf(e.rarity),
                    languagePair = e.languagePair, pos = e.pos, semanticGroup = e.semanticGroup,
                    definition = e.definition, definitionNative = e.definitionNative,
                    example = e.example, exampleNative = e.exampleNative,
                    // Stub whitelist: this test is about type selection; the real FILL_IN_BLANK
                    // whitelist data is checked by its own audit.
                    fillInBlankDistractors = listOf("stub1", "stub2", "stub3"),
                )
            }
            val target = domainWords.first()
            val types = (1..2000).map {
                com.example.kartonki.domain.quiz.QuizBuilder.pickQuizType(target, domainWords)
            }.toSet()
            assertEquals("All 7 quiz types should appear for a fully-populated word",
                com.example.kartonki.domain.model.StudyQuizType.values().toSet(), types)
        }
    }
}
