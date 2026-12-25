# Task: recompose word sets (one group of sets)
App: Russian speakers learn American English with card sets of exactly 25 words. Each set has a topic, a level 1–5 and a description. Work in the repository root; your group name is given in your prompt.
Input (in the batch folder): `in_<group>.tsv` (all words of the group with fixed rarity; `?` = not rated), `topics.txt` (all topics and sets of the app), `other_topics.json` (words of sets outside this batch, by topic), `missing_words.txt` (frequent A1–B1 words the app does not have yet).

Rules
1. Rarity (COMMON<UNCOMMON<RARE<EPIC<LEGENDARY) is a property of the word and is FIXED. A set may contain only 2 adjacent rarities allowed by its level: L1 COM+UNC; L2 COM+UNC or UNC+RARE; L3 UNC+RARE or RARE+EPIC; L4 RARE+EPIC or EPIC+LEG; L5 EPIC+LEG. A set may be purely one rarity of its pair.
2. Fix this mainly by MOVING words between the sets of the group. Set ids stay, but level, description and topic of a set may change. Give every set a clear theme a learner understands (birds, tools, garden, bakery…), not a leftover pile; words that do not fit any theme are replaced.
3. Topics: put a set into the topic where a learner would look for it, choosing only from existing topics in topics.txt (sets about animals → «Животные», shopping → «Шоппинг и покупки», countries → «География и страны», weather terms → «Погода и климат» …). Within one topic no word may repeat, also against other_topics.json. Each big topic should cover levels 1–5.
4. Drop: proper names, brands, titles; words that test trivia rather than English; useless oddities no learner will ever meet; awkward free phrases that are not vocabulary units ("small table"); same-root pairs inside one set (cook/cooking: keep one, or move the other to another set); second words with the same translation in a set. Drop only for a reason, usually 3–12% of the group.
5. Fill the holes with USEFUL new words of the right rarity: first from missing_words.txt when they belong to the topic (sock, soap, steak, ham, meal, dish, refrigerator, sweater, …), then other words worth learning. American forms only. `expect` = honest rarity by CEFR (COMMON A1, UNCOMMON A2–B1, RARE B2, EPIC C1, LEGENDARY C2+/really rare words).
6. A general word must not sit among its own particulars: mammal in a set of mammals, fruit in a set of fruits, seasoning among spices, accessory among accessories. In a quiz it conflicts with nearly every set-mate and no wrong options are left. Put it into a neighboring set (mammal → reptiles and sea animals).
7. The same word in the same sense should not be taught twice in related topics (skillet in Food and in Home): give the place to a new word.
8. No lonely part of speech: a verb or adjective needs at least 3 set-mates of the same part of speech, or it stands out among nouns in every quiz. Gather verbs in one set or drop the lonely one.
9. Do not put in one set several words whose Russian translations are practically the same or whose meanings are indistinguishable to a learner, if you can separate them.
10. description: Russian, short and concrete, no Latin letters, no words about level, unique in its topic, true for the new contents.

Output `plan_<group>.json` in the batch folder (UTF-8):
{"sets":[{"id":1,"topic":"…","level":1,"description":"…","words":[101,102,{"word":"sock","pos":"noun","translation":"носок","expect":"COMMON"}]}],
 "dropped":[{"id":105,"why":"…"}],
 "reserve":[{"word":"…","pos":"noun","translation":"…","expect":"RARE","fits":[set ids]}],
 "doubts":[{"id":123,"rarity_should_be":"EPIC","why":"…"}]}
reserve: about 1.5 spare new words per hole (at least 3 per rarity used by holes), because the blind rating of new words may disagree with you. doubts: words whose fixed rarity looks clearly wrong to you (still obey it).
Check with `PYTHONIOENCODING=utf-8 python scripts/validate/batch/batch.py plan <batch name> <group>` until it prints 0 errors. Then reread every set once more as a learner: is the theme coherent, is every word worth learning? Edit nothing except your plan file (helper scripts only inside the batch folder with the prefix tmp_<group>_).
Final message: 1–2 lines per set (id, topic, level, theme), number of new and dropped words, open problems.
