Read `prompts/auditor.md` next to this file first: its rules, limits and output format apply. An auditor who skims misses planted errors. Work through the words one at a time and leave a record for each.

For every word do all of this before moving on:
1. FILL_IN_BLANK. Put each of the options into the blank, one by one, and read the whole sentence. Would an American accept it, even as a less likely reading? Is it ungrammatical in a way that gives the answer away? Note the most dangerous option and why it still fails.
2. Set-mates. Which set-mate is nearest in meaning? Would its translation, `definition` or `definitionNative` also suit this word, or would it fit the example? If yes and it is not in `quizConflicts`, that is a finding.
3. Texts. Is every statement true? Is the English natural, American, grammatical? Does either definition contain the headword, the translation or a word with the same root? Is the translation right for THIS sense? Does `exampleNative` say exactly what `example` says (numbers, names, places, tense) and agree in gender and number with the Russian translation?

Write `audit_log.json` in the set's folder: [{"id":…,"worst_option":"…","why_it_fails":"…","nearest_mate":<id>,"mate_ok":"conflict | why it cannot be confused"}], one entry per word, every word. Then write the findings, in the format of auditor.md, to `audit.json`. Real defects only: an empty list is a fine result if the record supports it. Final message: number of findings by severity and one line per finding.
