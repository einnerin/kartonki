#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""Новый (строгий) набор нельзя закоммитить без слепого судьи и аудитора.

quiz_review/record.py ставит `audit:<setId>` только при доказательствах (quiz_review/evidence.py).
Старые наборы проверяет validate_fillinblank_exclusions_fresh по `review:<setId>`.
"""
import io
import sys
from pathlib import Path

sys.stdout = io.TextIOWrapper(sys.stdout.buffer, encoding="utf-8", errors="replace")
sys.path[:0] = [str(Path(__file__).parent), str(Path(__file__).parent / "rarity"), str(Path(__file__).parent / "quiz_review")]
import registry as G  # noqa: E402
from common import load_set, review_hash  # noqa: E402
from generate_fill_in_blank_exclusions import load_pipeline_hashes  # noqa: E402


def validate(set_id, force=False):
    if not force and not G.is_strict(set_id):
        print(f"✅ setId={set_id}: не проверяется (иврит или ещё не доведённый набор)")
        return 0
    want = load_pipeline_hashes().get(f"audit:{set_id}")
    if want == review_hash(load_set(set_id)):
        print(f"✅ setId={set_id}: судья и аудитор видели текущую версию")
        return 0
    print(f"❌ setId={set_id}: " + ("изменён после проверки заданий" if want else "задания не проверены судьёй и аудитором"))
    print("    Порядок: .claude/skills/add-words/SKILL.md, шаги 6–8 → quiz_review/record.py")
    return 1


if __name__ == "__main__":
    sys.exit(validate(int(sys.argv[1]), force="--force" in sys.argv))
