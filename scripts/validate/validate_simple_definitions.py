#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""Простое слово нельзя объяснять трудными: «mouse» через «rodent».

COMMON: в definition 0 трудных слов, в example ≤1. UNCOMMON: ≤1 и ≤2.
Трудное = нет в словаре A1–B1 (rarity/simple_words.py). Строгие наборы — блок, старые пропускаются.
"""
import io
import sys
from pathlib import Path

sys.stdout = io.TextIOWrapper(sys.stdout.buffer, encoding="utf-8", errors="replace")
sys.path[:0] = [str(Path(__file__).parent), str(Path(__file__).parent / "rarity")]
from _parser import words_for_set_id  # noqa: E402
import registry as G  # noqa: E402
from simple_words import hard_words  # noqa: E402

LIMIT = {"COMMON": (0, 1), "UNCOMMON": (1, 2)}


def validate(set_id, force=False):
    if not force and not G.is_strict(set_id):
        print(f"✅ setId={set_id}: не проверяется (иврит или ещё не доведённый набор)")
        return 0
    bad = []
    for w in words_for_set_id(set_id):
        if w["rarity"] not in LIMIT:
            continue
        for field, limit in zip(("definition", "example"), LIMIT[w["rarity"]]):
            hard = hard_words(w[field], w["original"])
            if len(hard) > limit:
                bad.append(f'{w["id"]} {w["original"]} ({w["rarity"]}) {field}: {", ".join(hard)} (можно ≤{limit}) — {w[field]}')
    if bad:
        print(f"❌ setId={set_id}: текст труднее самого слова ({len(bad)})")
        print("\n".join("    " + b for b in bad))
        return 1
    print(f"✅ setId={set_id}: тексты простых слов простые")
    return 0


if __name__ == "__main__":
    sys.exit(validate(int(sys.argv[1]), force="--force" in sys.argv))
