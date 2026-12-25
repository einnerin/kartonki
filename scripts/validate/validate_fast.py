#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""Все проверки набора одним процессом: база разбирается один раз. Список CHECKS — единственный;
новая проверка = файл validate_<имя>.py с функцией validate(set_id) + строка в CHECKS.

  validate_fast.py <setId>…          кратко: только нарушения
  validate_fast.py --full <setId>…   вывод каждой проверки, вместе с предупреждениями
  validate_fast.py --all             вся база, итог по наборам (аудит)
Exit 0 — всё пройдено, 1 — есть блокирующее нарушение."""
import sys, io, os, importlib, contextlib
sys.path.insert(0, "scripts/validate")


def _fresh_devnull_stdout():
    return io.TextIOWrapper(io.FileIO(os.devnull, "w"), encoding="utf-8", errors="replace")


def _fresh_real_stdout():
    return io.TextIOWrapper(io.FileIO(1, "w", closefd=False), encoding="utf-8",
                            errors="replace", line_buffering=True)

CHECKS = [
    "validate_fields_filled", "validate_pos_values", "validate_group_sizes",
    "validate_text_lengths", "validate_rarity_spread", "validate_no_duplicates",
    "validate_no_cognates", "validate_no_headword_in_def",
    "validate_no_translation_in_defnative", "validate_text_terminators",
    "validate_original_in_example", "validate_original_strict_in_example",
    "validate_no_foreign_in_examplenative", "validate_no_clerical",
    "validate_blank_ambiguity_hebrew", "validate_no_foreign_script_in_original",
    "validate_no_mixed_script_in_words", "validate_example_variety",
    "validate_fillinblank_exclusions_fresh", "validate_blank_ambiguity",
    "validate_rarity_registry", "validate_simple_definitions",
    "validate_american_english", "validate_ipa", "validate_option_difficulty", "validate_option_pos", "validate_option_person", "validate_quiz_reviewed",
]

mods = []
for name in CHECKS:
    # each validator re-wraps sys.stdout at import; give each a fresh isolated
    # buffer so the chained re-wrapping never closes a shared/real stream.
    sys.stdout = _fresh_devnull_stdout()
    try:
        mods.append((name, importlib.import_module(name)))
    except Exception as e:  # pragma: no cover
        # молча пропущенная проверка = дыра в защите
        sys.__stderr__.write(f"import {name} failed: {e}\n")
        sys.exit(1)
sys.stdout = _fresh_real_stdout()


def run(setids, full=False):
    fails = {}
    for sid in setids:
        for name, mod in mods:
            buf = io.StringIO()
            try:
                with contextlib.redirect_stdout(buf), contextlib.redirect_stderr(buf):
                    rc = mod.validate(sid)
            except SystemExit as e:
                rc = e.code if isinstance(e.code, int) else 1
            except Exception as e:
                rc = 1
                buf.write(f"{name}: исключение: {e}")
            if full:
                print(f"── {name} ──\n{buf.getvalue().strip()}")
            if rc not in (0, None):
                fails.setdefault(sid, []).append((name, buf.getvalue().strip()))
    return fails


def main(argv):
    full, everything = "--full" in argv, "--all" in argv
    try:
        sids = [int(a) for a in argv if a not in ("--full", "--all")]
    except ValueError:
        sys.exit(__doc__)
    if everything:
        from _parser import ROOT, parse_words
        sids = sorted({w["setId"] for f in ROOT.glob("WordData*.kt") for w in parse_words(f) if w["setId"]})
    if not sids:
        return 0
    fails = run(sids, full)
    if not fails:
        print(f"✅ validate_fast: все {len(mods)} проверки пройдены для {len(sids)} setId")
        return 0
    for sid in sorted(fails):
        print(f"❌ setId={sid}: блокирующие нарушения:")
        for name, out in fails[sid]:
            print(f"    ▸ {name}: {out.splitlines()[0] if out else ''}")
            print(f"      детали: python scripts/validate/{name}.py {sid}")
    print(f"Результат: {len(sids) - len(fails)}/{len(sids)} setId прошли, {len(fails)} с нарушениями")
    return 1


if __name__ == "__main__":
    sys.exit(main(sys.argv[1:]))
