#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""Варианты для вставки не должны выдавать трудное слово методом исключения.

Ответ tarn среди meadow, forest, desert угадывается как единственное незнакомое слово. Для EPIC и LEGENDARY
не меньше 2/3 вариантов должны быть сопоставимы по трудности: не легче ответа больше чем на одну ступень
по rarity/registry.tsv, а чего там нет — по словарям CEFR. Неизвестные слова сопоставимыми не считаются.
Строгие наборы — блок, старые пропускаются.
Usage: validate_option_difficulty.py <setId> [--force]
"""
import io
import re
import sys
from functools import lru_cache
from math import ceil
from pathlib import Path

sys.stdout = io.TextIOWrapper(sys.stdout.buffer, encoding="utf-8", errors="replace")
HERE = Path(__file__).resolve().parent
sys.path[:0] = [str(HERE), str(HERE / "rarity")]
import registry as G  # noqa: E402
from _parser import words_for_set_id  # noqa: E402

FROM = G.RARITY.index("EPIC")


@lru_cache
def lexicon():
    return dict(G.lexicon())


def level(rows, option):
    """Ступень самого простого значения слова; формы (stones, carved) — по начальной форме."""
    o = option.lower().strip()
    forms = [o]
    for end, repl in (("ies", ("y",)), ("es", ("", "e")), ("s", ("",)), ("ied", ("y",)), ("ed", ("", "e")), ("ing", ("", "e"))):
        if o.endswith(end) and len(o) - len(end) > 2:
            for r in repl:
                b = o[: -len(end)] + r
                forms += [b, b[:-1]] if len(b) > 3 and b[-1] == b[-2] else [b]
    for f in forms:
        if rows.get(f):
            return min(G.RARITY.index(r["rarity"]) for r in rows[f])
    for f in forms:   # не наше слово — ступень из словарей CEFR
        if lexicon().get(f):
            return min(G.CEFR[c] for c in lexicon()[f].values())
    return None


def problem(rows, rarity, options):
    r = G.RARITY.index(rarity)
    if r < FROM or not options:
        return None
    easy = [o for o in options if (level(rows, o) if level(rows, o) is not None else -1) < r - 1]
    need = ceil(len(options) * 2 / 3)
    have = len(options) - len(easy)
    if have < need:
        return f"сопоставимых по трудности вариантов {have} из {len(options)}, нужно {need}; слишком лёгкие или не в списке: {', '.join(easy)}"
    return None


def validate(set_id, force=False):
    if not force and not G.is_strict(set_id):
        print(f"✅ setId={set_id}: не проверяется (иврит или ещё не доведённый набор)")
        return 0
    rows = G.load()
    bad = [f'{w["id"]} {w["original"]}: {p}' for w in words_for_set_id(set_id)
           if (p := problem(rows, w["rarity"], w.get("fillInBlankDistractors") or []))]
    if bad:
        print(f"❌ setId={set_id}: ответ угадывается методом исключения ({len(bad)})")
        print("\n".join("    " + b for b in bad))
        return 1
    print(f"✅ setId={set_id}: трудность вариантов")
    return 0


if __name__ == "__main__":
    sys.exit(validate(int(sys.argv[1]), force="--force" in sys.argv))
