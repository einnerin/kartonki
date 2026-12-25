#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""После build: выравнивает метки редкости в СТАРЫХ наборах по отчёту find_real_dupes (раздел 10) — берётся метка готового набора.

Не трогает готовые наборы. Если старый набор из-за этого перестал бы держать 2 смежные редкости — сообщает: решать вручную.
Usage: git add <WordData*.kt> && python scripts/validate/batch/align_old_labels.py
"""
import re
import subprocess
import sys
from pathlib import Path

V = Path(__file__).resolve().parent.parent
sys.path[:0] = [str(V), str(V / "rarity")]
import registry as G  # noqa: E402
from _parser import ROOT, parse_words  # noqa: E402

sys.stdout.reconfigure(encoding="utf-8")
rep = subprocess.run([sys.executable, str(V / "find_real_dupes.py")], capture_output=True).stdout.decode("utf-8", "replace")
part = rep.split("=== 10.")[1].split("Pre-existing")[0] if "=== 10." in rep else ""
words = {}
for f in ROOT.glob("WordDataEnglish*.kt"):
    for w in parse_words(f):
        words.setdefault((w["setId"], w["original"].lower()), dict(w, file=f))
rar = {}
for w in words.values():
    rar.setdefault(w["setId"], []).append(w)
edits = {}
for block in re.split(r"\n  '", part)[1:]:
    word = block.split("'")[0].lower()
    ids = [int(x) for x in re.findall(r"setId=(\d+)", block)]
    good = {words[i, word]["rarity"] for i in ids if G.is_strict(i) and (i, word) in words}
    if len(good) != 1:
        print(f"вручную: {word} {ids} — метки готовых наборов {sorted(good)}")
        continue
    new = good.pop()
    for i in ids:
        w = words.get((i, word))
        if not w or G.is_strict(i) or w["rarity"] == new:
            continue
        r = {G.RARITY.index(x["rarity"]) for x in rar[i] if x is not w} | {G.RARITY.index(new)}
        if max(r) - min(r) > 1:
            print(f"вручную: {word} в наборе {i}: {new} там не помещается")
            continue
        w["rarity"] = new
        edits.setdefault(w["file"], []).append((w["id"], new))
        print(f"{word}: набор {i} → {new}")
for f, l in edits.items():
    t = f.read_bytes().decode("utf-8")
    for wid, new in l:
        a = re.search(rf"\bid\s*=\s*{wid}\s*,", t).start()
        b = t.find("WordEntity(", a)
        b = b if b > 0 else len(t)
        s, n = re.subn(r'rarity\s*=\s*"[A-Z]+"', f'rarity = "{new}"', t[a:b], count=1)
        assert n == 1, wid
        t = t[:a] + s + t[b:]
    f.write_bytes(t.encode("utf-8"))
