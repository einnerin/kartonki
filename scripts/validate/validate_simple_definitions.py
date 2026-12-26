#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""Простое слово нельзя объяснять трудными: «mouse» через «rodent»; пример к нему тоже простой.

Слов труднее B1 — COMMON: 0 в definition и в example. UNCOMMON: ≤1 и ≤2.
Слов труднее A2 — COMMON: ≤1 в example (новичок знает A1–A2). Словари — rarity/simple_words.py. Строгие наборы — блок, старые пропускаются.
"""
import io
import sys
from pathlib import Path

sys.stdout = io.TextIOWrapper(sys.stdout.buffer, encoding="utf-8", errors="replace")
sys.path[:0] = [str(Path(__file__).parent), str(Path(__file__).parent / "rarity")]
from _parser import words_for_set_id  # noqa: E402
import registry as G  # noqa: E402
from simple_words import hard_words  # noqa: E402

# (поле, самый трудный «простой» уровень, сколько слов труднее него можно)
LIMIT = {"COMMON": (("definition", "B1", 0), ("example", "B1", 0), ("example", "A2", 1)),
         "UNCOMMON": (("definition", "B1", 1), ("example", "B1", 2))}


def validate(set_id, force=False):
    if not force and not G.is_strict(set_id):
        print(f"✅ setId={set_id}: не проверяется (иврит или ещё не доведённый набор)")
        return 0
    bad = []
    for w in words_for_set_id(set_id):
        for field, top, limit in LIMIT.get(w["rarity"], ()):
            hard = hard_words(w[field], w["original"], top)
            if len(hard) > limit:
                bad.append(f'{w["id"]} {w["original"]} ({w["rarity"]}) {field}: труднее {top}: {", ".join(hard)} (можно ≤{limit}) — {w[field]}')
    if bad:
        print(f"❌ setId={set_id}: текст труднее самого слова ({len(bad)})")
        print("\n".join("    " + b for b in bad))
        return 1
    print(f"✅ setId={set_id}: тексты простых слов простые")
    return 0


if __name__ == "__main__":
    sys.exit(validate(int(sys.argv[1]), force="--force" in sys.argv))
