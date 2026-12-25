#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""Целостность всей английской базы сразу: ничего не потерялось и не съехало после партии правок.

Каждый набор: 25 слов, номера setId*100+1…25, 1–2 смежные редкости (у строгих — подходящие уровню), заголовок ровно один.
Каждая ссылка (quizConflicts, fillInBlankExclusions) ведёт на существующее слово; конфликты — внутри набора и взаимны.
Трудность вариантов готовых наборов: новая оценка редкости в registry.tsv может испортить вариант в давно готовом наборе.
Usage: python scripts/validate/check_whole_base.py
"""
import sys
from collections import Counter, defaultdict
from pathlib import Path

HERE = Path(__file__).resolve().parent
sys.path[:0] = [str(HERE), str(HERE / "rarity")]
import registry as G  # noqa: E402
from _parser import ROOT, parse_sets, parse_words  # noqa: E402
from validate_option_difficulty import problem  # noqa: E402  (stdout уже в utf-8)

PAIRS = {1: [(0, 1)], 2: [(0, 1), (1, 2)], 3: [(1, 2), (2, 3)], 4: [(2, 3), (3, 4)], 5: [(3, 4)]}


def main():
    sets, words, by_set, err = Counter(), {}, defaultdict(list), []
    rows = G.load()
    level = {}
    for f in sorted(ROOT.glob("WordDataEnglish*.kt")):
        for s in parse_sets(f):
            sets[s["id"]] += 1
            level[s["id"]] = s["level"]
        for w in parse_words(f):
            if w["id"] in words:
                err.append(f'слово {w["id"]} записано дважды')
            words[w["id"]] = w
            by_set[w["setId"]].append(w)
    err += [f"набор {s}: заголовков {c}" for s, c in sets.items() if c != 1]
    err += [f"набор {s}: слова есть, заголовка нет" for s in by_set if s and s not in sets]
    for s in sets:
        ws = by_set[s]
        if sorted(w["id"] for w in ws) != [s * 100 + n for n in range(1, 26)]:
            err.append(f"набор {s}: слов {len(ws)} или номера не {s}01…{s}25")
        r = {G.RARITY.index(w["rarity"]) for w in ws}
        if r and max(r) - min(r) > 1:
            err.append(f"набор {s}: редкости не смежные {sorted(r)}")
        if G.is_strict(s) and not any(r <= set(p) for p in PAIRS[level[s]]):
            err.append(f"набор {s}: редкости {sorted(r)} не для уровня {level[s]}")
        for w in ws:
            if G.is_strict(s) and (p := problem(rows, w["rarity"], w.get("fillInBlankDistractors") or [])):
                err.append(f'{w["id"]} {w["original"]}: {p}')
            for c in w.get("quizConflicts") or []:
                if c // 100 != s or c not in words:
                    err.append(f'{w["id"]} {w["original"]}: конфликт с {c} не из своего набора')
                elif G.is_strict(s) and w["id"] not in (words[c].get("quizConflicts") or []):
                    err.append(f'{w["id"]} {w["original"]}: конфликт с {c} не взаимный')
            for c in w.get("fillInBlankExclusions") or []:
                if c not in words:
                    err.append(f'{w["id"]} {w["original"]}: исключение на несуществующее слово {c}')
    strict = sum(G.is_strict(s) for s in sets)
    print(f"наборов {len(sets)} (готовых {strict}, старых {len(sets) - strict}), слов {sum(len(by_set[s]) for s in sets)}")
    print(f"❌ ошибок {len(err)}\n" + "\n".join("    " + e for e in err[:60]) if err else "✅ вся база цела")
    return bool(err)


if __name__ == "__main__":
    sys.exit(main())
