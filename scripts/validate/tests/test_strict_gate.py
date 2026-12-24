#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""Тесты строгих проверок новых наборов. Запуск из корня: python scripts/validate/tests/test_strict_gate.py"""
import importlib
import sys
from pathlib import Path

V = Path(__file__).resolve().parent.parent
sys.path[:0] = [str(V), str(V / "rarity"), str(V / "quiz_review")]
_keep = []


def load(name):
    _keep.append(sys.stdout)   # валидаторы заменяют stdout при импорте; старый объект нельзя терять
    return importlib.import_module(name)


A, Q, R, S = map(load, ("validate_american_english", "validate_quiz_reviewed", "validate_rarity_registry", "validate_simple_definitions"))
import registry as G  # noqa: E402
import simple_words  # noqa: E402

sys.stdout.reconfigure(encoding="utf-8")
W = dict(id=99901, setId=999, original="mouse", translation="мышь", rarity="COMMON", pos="noun",
         definition="A small animal with a long tail.", definitionNative="Маленький зверёк с длинным хвостом.",
         example="The cat ran after the mouse.", exampleNative="Кошка побежала за mouse.",
         fillInBlankDistractors=["table"], quizConflicts=[])


def run(mod, **change):
    mod.words_for_set_id = mod.load_set = lambda _: [{**W, **change}]
    return mod.validate(999)


checks = {
    "новый набор строгий": G.is_strict(999),
    "иврит не строгий": not G.is_strict(1001),
    "редкость из списка — проходит": run(R) == 0,
    "завышенная редкость — блок": run(R, rarity="LEGENDARY") == 1,
    "неоценённое слово — блок": run(R, original="zzword") == 1,
    "неоценённое значение — блок": run(R, translation="компьютерная периферия") == 1,
    "простое определение — проходит": run(S) == 0,
    "трудное определение — блок": run(S, definition="A small rodent with a long tail.") == 1,
    "американское — проходит": run(A) == 0,
    "colour — блок": run(A, example="The colour of the mouse is brown.") == 1,
    "lorry в вариантах — блок": run(A, fillInBlankDistractors=["lorry"]) == 1,
    "без судьи и аудитора — блок": run(Q) == 1,
    "формы": [A.american(x) for x in "colours organising travelled centre promise exercise glamour central surprised".split()]
             == ["colors", "organizing", "traveled", "center", None, None, None, None, None],
    "имена собственные не трудные": simple_words.hard_words("My friend Anna lives in Berlin.", "x") == [],
}
# одно слово в одном значении = одна редкость во всём списке (исключения — разные значения с общим словом в переводе)
DIFFERENT = {"hand", "column", "epoch"}
clash = {w for w, v in G.load().items() for a in v for b in v
         if a["rarity"] != b["rarity"] and G.senses(a["translation"]) & G.senses(b["translation"])} - DIFFERENT
checks[f"список без противоречий {sorted(clash)}"] = not clash
bad = [k for k, ok in checks.items() if not ok]
print(f"{len(checks) - len(bad)} из {len(checks)} прошли" + "".join("\n❌ " + b for b in bad))
sys.exit(bool(bad))
