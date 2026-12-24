#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""Нужные слова A1–B2, которых ещё нет в базе: источник для новых наборов и замен.
   gaps.py [A1|A2|B1|B2] [часть речи]      без аргументов — сводка"""
import re
import sys
from pathlib import Path

HERE = Path(__file__).resolve().parent
sys.path[:0] = [str(HERE), str(HERE.parent)]
import registry as G  # noqa: E402
from _parser import ROOT, parse_words  # noqa: E402
from validate_american_english import american  # noqa: E402

sys.stdout.reconfigure(encoding="utf-8")
SERVICE = {"determiner", "pronoun", "preposition", "conjunction", "modal auxiliary", "be-verb", "do-verb", "have-verb",
           "number", "infinitive-to", "interjection"}
have = {re.sub(r"^(to|a|an|the) ", "", w["original"].lower())
        for f in ROOT.glob("WordDataEnglish*.kt") for w in parse_words(f)}
miss, total = {}, {}
for w, p in G.lexicon().items():
    lv = min(p.values())
    if set(p) & SERVICE or american(w) or " " in w and len(w.split()) > 3:
        continue
    total[lv] = total.get(lv, 0) + 1
    if w not in have:
        miss.setdefault(lv, []).append((w, p))
want = sys.argv[1] if len(sys.argv) > 1 else None
for lv in ("A1", "A2", "B1", "B2"):
    if want in (None, lv):
        print(f"{lv}: нет {len(miss[lv])} из {total[lv]}")
    if want == lv:
        pos = sys.argv[2] if len(sys.argv) > 2 else None
        print(", ".join(w for w, p in sorted(miss[lv]) if pos is None or p.get(pos) == lv))
