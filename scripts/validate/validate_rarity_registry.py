#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""Редкость слова обязана совпадать с единым списком scripts/validate/rarity/registry.tsv.

Строгие наборы (новые и доведённые) — блок; старые из legacy_sets.txt пропускаются.
Слова нет в списке → сначала слепая оценка: scripts/validate/rarity/README.md.
Также: пара редкостей должна подходить полю level (docs/claude/word-sets.md).
"""
import io
import sys
from pathlib import Path

sys.stdout = io.TextIOWrapper(sys.stdout.buffer, encoding="utf-8", errors="replace")
sys.path[:0] = [str(Path(__file__).parent), str(Path(__file__).parent / "rarity")]
from _parser import ROOT, parse_sets, words_for_set_id  # noqa: E402
import registry as G  # noqa: E402

PAIRS = {1: [(0, 1)], 2: [(0, 1), (1, 2)], 3: [(1, 2), (2, 3)], 4: [(2, 3), (3, 4)], 5: [(3, 4)]}
_rows = _levels = None


def validate(set_id, force=False):
    global _rows, _levels
    if not force and not G.is_strict(set_id):
        print(f"✅ setId={set_id}: не проверяется (иврит или ещё не доведённый набор)")
        return 0
    if _rows is None:
        _rows = G.load()
        _levels = {s["id"]: s.get("level") for f in ROOT.glob("WordData*.kt") for s in parse_sets(f)}
    bad = []
    used = set()
    for w in words_for_set_id(set_id):
        used.add(G.RARITY.index(w["rarity"]))
        r = G.find(_rows, w["original"], w["translation"])
        if r is None:
            why = "значения" if w["original"].lower() in _rows else "слова"
            bad.append(f'{w["original"]} «{w["translation"]}»: такого {why} нет в списке → оценить (rarity/rate.py)')
        elif r["rarity"] != w["rarity"]:
            bad.append(f'{w["original"]} «{w["translation"]}»: стоит {w["rarity"]}, в списке {r["rarity"]} → заменить/перенести слово')
    level = _levels.get(set_id)
    if level in PAIRS and used and not any(used <= set(p) for p in PAIRS[level]):
        bad.append(f"level={level} не подходит к редкостям {[G.RARITY[i] for i in sorted(used)]}")
    if bad:
        print(f"❌ setId={set_id}: редкость расходится со списком ({len(bad)})")
        print("\n".join("    " + b for b in bad))
        return 1
    print(f"✅ setId={set_id}: редкость совпадает со списком")
    return 0


if __name__ == "__main__":
    sys.exit(validate(int(sys.argv[1]), force="--force" in sys.argv))
