#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""Слепая оценка редкости новых слов → registry.tsv.

  rate.py make <words.tsv> [имя]   words.tsv: word <TAB> pos <TAB> перевод. Слова, уже записанные в этом
                                   значении, отсеиваются. → _work/<имя>/in.tsv
  три НЕЗАВИСИМЫХ агента, каждому свой метод из rating_rules.md → _work/<имя>/{a,b,c}.txt
  rate.py merge [имя]              медиана трёх; словарь CEFR в споре только понижает → registry.tsv

Промпт агенту: «Read rating_rules.md and _work/<имя>/in.tsv. Rate every item with Method A (B / C).
Write _work/<имя>/a.txt. Open no other files.»"""
import re
import shutil
import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent))
import registry as G  # noqa: E402

sys.stdout.reconfigure(encoding="utf-8")
CUTS = [95, 90, 45, 20]  # метод B, % знающих → уровень (подобрано на 8,9 тыс. слов, 2026-12)


def main():
    mode, args = sys.argv[1], sys.argv[2:]
    name = args[-1] if (mode == "merge" and args) or len(args) > 1 else "new"
    d = G.HERE / "_work" / name
    rows = G.load()
    if mode == "make":
        if d.exists():
            shutil.rmtree(d)
        d.mkdir(parents=True)
        out = []
        for line in Path(args[0]).read_text(encoding="utf-8").splitlines():
            if not line.strip():
                continue
            w, pos, tr = line.split("\t")[:3]
            r = G.find(rows, w, tr)
            if r:
                print(f'есть: {w} «{r["translation"]}» {r["rarity"]}')
            else:
                out.append(f"{len(out) + 1}\t{w}\t{pos}\t{tr}")
        (d / "in.tsv").write_text("\n".join(out) + "\n", encoding="utf-8")
        print(f"на оценку: {len(out)} → {d / 'in.tsv'}")
        return
    lex, votes = G.lexicon(), {}
    items = [x.split("\t") for x in (d / "in.tsv").read_text(encoding="utf-8").splitlines() if x]
    for m in "abc":
        for line in (d / f"{m}.txt").read_text(encoding="utf-8").splitlines():
            if line.strip():
                i, v, *flag = line.split("\t")
                v = int(v)
                votes.setdefault(i, {})[m] = sum(v < c for c in CUTS) if m == "b" else v
                if flag and flag[0].strip() in ("N", "X"):
                    print("ФЛАГ", flag[0], "(N — имя собственное, X — подозрительный перевод):", next(x[1] for x in items if x[0] == i))
    for i, w, pos, tr in items:
        t = [votes[i][m] for m in "abc"]
        same = [r for r in rows.get(w.lower(), []) if r["translation"] == tr]
        if same:   # спорная метка: шесть голосов вместе; меняем только при явном большинстве
            r = same[0]
            six = sorted([int(x) for x in re.findall(r"\d", r["ratings"])] + t)
            mid = {six[(len(six) - 1) // 2], six[len(six) // 2]}
            if len(mid) == 1 and G.RARITY[six[len(six) // 2]] != r["rarity"]:
                print(f'ПЕРЕОЦЕНКА {w} «{tr}» {r["rarity"]} → {G.RARITY[six[len(six) // 2]]} {six}')
                r["rarity"] = G.RARITY[six[len(six) // 2]]
                r["ratings"] += ";" + ",".join(map(str, t))
                r["source"] += f"; переоценка {name}"
            continue
        lv = sorted(t)[1]
        e = lex.get(w.lower(), {})
        c = e.get(pos)
        if c and min(t) <= G.CEFR[c] < lv:
            lv = G.CEFR[c]
        wide = "  ⚠ оценки разошлись, посмотри сам" if max(t) - min(t) > 1 else ""
        print(f"{G.RARITY[lv]:10} {w} «{tr}» {t} CEFR {c or '—'}{wide}")
        rows[w.lower()].append(dict(word=w, translation=tr, rarity=G.RARITY[lv], ratings=",".join(map(str, t)), source=name))
    G.save(rows)
    print(f"записано {len(items)} → registry.tsv")


if __name__ == "__main__":
    main()
