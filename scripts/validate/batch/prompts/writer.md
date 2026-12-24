# Task: bring one word set (25 words) to publishing quality
App: Russian speakers learn AMERICAN English with cards and quizzes. Work folder `<batch>/w/<setId>/`.
Read `in.json`: set topic, level, description and the 25 words. A word has `n` (its number), rarity (fixed), existing texts where the word already existed (they may be fine, mediocre or wrong), and `ref` = dictionary evidence: `cmu` (American pronunciation), `defs` (Wiktionary senses), `ru` (Wiktionary translations). Evidence can be incomplete or have odd senses first; use judgment.

For EVERY word deliver final fields. Keep an existing text when it is really good; otherwise rewrite it. Do not degrade good lively text into dry text. All 25 were moved around, so judge each text against its NEW set-mates.

Fields
- original: American spelling, dictionary form (nouns singular unless only plural; no "to"). Do not change the word itself; only fix a British spelling or case.
- transliteration: IPA in square brackets, General American, ONE style: ˈ ˌ stress marks for words of 2+ syllables, symbols æ ɑ ɔ ɛ ə ʌ ɪ i ʊ u eɪ aɪ aʊ oʊ ɔɪ ər ɜr r g ʃ ʒ ʧ ʤ θ ð ŋ. Stressed "u" in cup = ʌ, stressed "er" in bird = ɜr, unstressed ər/ə. No length marks (ː), no ɹ ɡ ɒ tʃ dʒ e. Follow `cmu` unless it is an obvious error or a rarer variant.
- translation: the natural Russian equivalent a good dictionary gives for exactly this sense, lower case, 1–2 variants separated by ", ", no slashes. If the Russian word is ambiguous or the English word has a more common other meaning, add a short clarification in parentheses: «плоскость» no, «рубанок» yes; «мышь (животное)».
- definition: English, ≤16 words and ≤90 characters, one sentence. Correct and specific: it must fit this word and NO other word of the set. Must not contain the headword, its root, or (for compounds) its parts.
- definitionNative: Russian, ≤90 characters, living language of a good teacher, not a dictionary and not bureaucratic; must not contain the translation, its root, any word from the clarification in brackets, or the English word. Do not start many definitions the same way (no more than 60% of the set use "— например, …" lists).
- example: one natural American sentence, ≤14 words and ≤90 characters, headword exactly once, in exactly the form of `original` (also not inside another word). The situation must make the meaning clear, so that ONLY this word fits the blank. No textbook emptiness, no names of brands, no politics, no checkable facts except universally known ones.
- exampleNative: exact, natural Russian translation of the example with the ENGLISH headword left inside it instead of its translation («Этот park — моё любимое место»). Same tense, same details, nothing added or lost. Gender, number and case of surrounding Russian words agree with the Russian translation of the headword (first variant). The sentence must read well when the Russian word is put in.
- pos: full name (noun, verb, adjective, adverb, phrase). Must match the sense, the translation and the example. A verb is translated by a verb, a noun by a noun.
- group: English snake_case label of a subgroup inside the set; 3–8 groups per set, prefix shared by the set (e.g. kitchen_tools, kitchen_furniture).
- distractors: 15 single words or short phrases that fit the blank GRAMMATICALLY (same part of speech, same number and countability, right for a/an) but are clearly IMPOSSIBLE by meaning for a native speaker. Test each one by reading the sentence with it. Not absurd-looking: ordinary words of about the same difficulty or easier, spelled in American English, varied (do not repeat the same list for several words). Prefer words of the same broad field when they are clearly wrong. Never a synonym, hypernym or anything that could also make sense, even in an unusual reading.
- conflicts: numbers `n` of all set-mates for which a quiz could have two right answers: synonyms, near-synonyms, general/particular (bird–eagle), translations that overlap, definitions that fit both. Generous, but not every topic neighbor.

Simplicity: the text must not be harder than the word. COMMON: definition only A1–B1 words, example at most one harder word. UNCOMMON: at most 1 harder word in definition, 2 in example. For the higher rarities keep definitions simple too. American forms everywhere (color, gray, apartment, truck, faucet).
Facts must be correct: biology, cooking, geology, history of costume. When not sure, look it up or say something you are sure about.

Output `out.json` in the same folder (UTF-8): [{"n":1,"original":…,"transliteration":…,"translation":…,"definition":…,"definitionNative":…,"example":…,"exampleNative":…,"pos":…,"group":…,"distractors":[…15…],"conflicts":[…]}, … 25 items in order].
Then run from the repository root `PYTHONIOENCODING=utf-8 python scripts/validate/batch/batch.py check <batch name> <setId>` and fix until it prints 0 problems (a pronunciation remark may stay if you are sure the dictionary entry is worse; say so in the final message). Then reread all 25 entries once more, slowly, as a learner and as an editor, and correct what is weak. Edit nothing outside your folder. Final message: at most 5 lines, only doubts and things that need a decision.

Known pitfalls (found by editors in earlier sets; check each one)
- conflicts: also set-mates that would fit the example sentence itself (same action, sound, place or use), not only synonyms.
- A distractor must not be a set-mate listed in conflicts; not a part, neighbor or accessory of the headword's thing that could stand in the same place (cuffs–breeches, ring–ruff); not something bizarre (doorknob in a frying pan sentence) either.
- Homographs (router the tool / the device, bow, tear, lead): pronunciation must match THIS sense, `cmu` may list both.
- exampleNative: put the Russian translation in and reread. Multiword verb translations («варить пашот») clash with a following «его»; «чтобы + инфинитив, пока не…», «won't stay closed» word for word are calques. Do not solve cases with «с помощью X» when natural Russian would use another structure; vary it.
- definitionNative must not use the translation of a set-mate, and must not call a plant, animal or thing by a wrong gender: give it a noun to lean on, or agree with the translation.
- Do not put a garment, animal or dish into a place, era or on a wearer that contradicts its definition.
- Check every pair of set-mates once: could the definition of one describe the other?
