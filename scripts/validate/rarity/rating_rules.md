# Blind difficulty rating of English vocabulary (American English)

Input: `in.tsv` (UTF-8), one item per line: id, headword, part of speech, Russian translation. The translation only tells you WHICH SENSE is meant.

Rules for every method:
1. Rate how hard the ENGLISH WORDS are for a learner, never how well people know the subject (film history, art, cooking, science).
2. A phrase or compound whose meaning follows from its parts gets the difficulty of its HARDEST part, nothing extra: "family meal" = A1, "Kuleshov effect" = A2-B1 (effect), "magic lantern" = B2 (lantern), "German Expressionism" = C1 (Expressionism).
3. If the sense cannot be worked out from the parts ("passion fruit" = maracuja, "prime number"), rate the item as a whole, in that sense.
4. A familiar simple word in a narrow sense ("temper" chocolate, "dredge" in flour) is harder than its usual sense, but at most C1, never the top level.
5. The top level (C2+) is only for words that are themselves rare: specialist terms, archaic or literary words.
6. Do not make a word easier because it resembles a Russian or international word.
7. Judge each item yourself from your knowledge of English. Read ONLY this file and your input file. Do not open the repository, other scratchpad files, dictionaries, word lists or the web. Do not compute ratings with a script or heuristic (a script is fine only for writing the file and checking ids). Do not edit the repository.
8. Keep the same care to the last line; do not drift towards the middle.

Flag for each item: N = a proper name, title or a word made from a person's name, so it tests culture, not English (Dogme 95, Lynchian; NOT ordinary country/language names or established words such as "sandwich"); X = translation or headword looks wrong; - = none.

## Method A: CEFR stage
Value = stage at which a typical learner comes to know this sense: 0 = A1; 1 = A2-B1; 2 = B2; 3 = C1; 4 = C2+.

## Method B: share of knowers
Picture 100 adult learners who have solidly reached B2, from varied countries, not specialists. Value = integer 0-100: how many understand this English item in this sense when they see it alone. Use the whole range and discriminate finely near the top (A1 words 98-100, B1 words about 85-95).

## Method C: where it is first met
Value = the simplest kind of English in which a learner would normally first need this item: 0 = first-year beginner textbook; 1 = everyday conversation, simple stories, travel; 2 = ordinary news, TV series, popular novels; 3 = serious journalism, essays, demanding literature, general academic text; 4 = only specialist, archaic or highly literary text.

Output: one line per item, id<TAB>value<TAB>flag, every id exactly once.
