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


A, I, H, O, P, Q, R, S = map(load, ("validate_american_english", "validate_ipa", "validate_option_person", "validate_option_difficulty", "validate_option_pos", "validate_quiz_reviewed", "validate_rarity_registry", "validate_simple_definitions"))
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
    "трудный пример к COMMON — блок": run(S, example="The mouse squirmed in the box.") == 1,
    "два слова труднее A2 в примере к COMMON — блок": run(S, example="The ripe mango and the mouse had a pit.") == 1,
    "одно слово труднее A2 в примере — проходит": run(S, example="The mouse ate a ripe apple.") == 0,
    "имя в начале предложения не трудное": run(S, example="Anna saw a mouse in the kitchen.") == 0,
    "американское — проходит": run(A) == 0,
    "colour — блок": run(A, example="The colour of the mouse is brown.") == 1,
    "lorry в вариантах — блок": run(A, fillInBlankDistractors=["lorry"]) == 1,
    "верная транскрипция — проходит": not I.problems("muffin", "[ˈmʌfɪn]") and not I.problems("washing machine", "[ˈwɑʃɪŋ məˌʃin]"),
    "британское произношение, долгота, нет ударения — блок": all(I.problems(*x) for x in (
        ("fillet", "[ˈfɪlɪt]"), ("vegan", "[ˈviːgən]"), ("lion", "[laɪən]"), ("burrow", "[bəroʊ]"), ("muffin", "[ˈməfɪn]"))),
    "трудное слово среди лёгких вариантов — блок": run(O, original="tarn", rarity="LEGENDARY", fillInBlankDistractors=["meadow", "forest", "desert"]) == 1,
    "трудное слово среди трудных — проходит": run(O, original="tarn", rarity="LEGENDARY", fillInBlankDistractors=["scree", "moraine", "desert"]) == 0,
    "лёгкое слово среди лёгких — проходит": run(O, fillInBlankDistractors=["table"]) == 0,
    "существительные при прилагательном — блок": run(P, original="nuclear", pos="adjective", fillInBlankDistractors=["wooden", "kitchen"]) == 1,
    "прилагательные и причастия при прилагательном — проходит": run(P, original="nuclear", pos="adjective", fillInBlankDistractors=["wooden", "broken", "boring"]) == 0,
    "слова нет в списке частей речи — блок": run(P, fillInBlankDistractors=["zzword"]) == 1,
    "человек среди предметов — блок": run(H, original="boss", definition="The person at work who tells you what to do.", fillInBlankDistractors=["desk", "puppy", "elevator", "dentist"]) == 1,
    "человек среди людей — проходит": run(H, original="boss", definition="The person at work who tells you what to do.", fillInBlankDistractors=["dentist", "bus driver", "elevator"]) == 0,
    "предмет, в определении которого есть человек, — не человек": not H.is_person("noun", "A seat for one person, with four legs.") and not H.is_person("noun", "The way a person walks."),
    "без судьи и аудитора — блок": run(Q) == 1,
    "формы": [A.american(x) for x in "colours organising travelled centre promise exercise glamour central surprised".split()]
             == ["colors", "organizing", "traveled", "center", None, None, None, None, None],
    "имена собственные не трудные": simple_words.hard_words("My friend Anna lives in Berlin.", "x") == [],
}
from _parser import ROOT, parse_registry_order  # noqa: E402
checks["глобальные проверки видят все файлы со словами"] = {f.name for f in ROOT.glob("WordDataEnglish*.kt")} <= set(parse_registry_order())
import subprocess  # noqa: E402
_code = """
import sys; sys.path.insert(0, 'scripts/validate')
import find_real_dupes as F
w = lambda s, t, r: dict(lang='en-ru', original='button', translation=t, rarity=r, file='нет.kt', setId=s)
same = F.check_rarity_collisions([w(1, 'пуговица', 'COMMON'), w(2, 'пуговица', 'RARE')], set())[1]
diff = F.check_rarity_collisions([w(1, 'пуговица', 'COMMON'), w(2, 'кнопка', 'RARE')], set())[1]
sys.exit(0 if same and not diff else 1)
"""
checks["разная редкость: ловит одно значение, пропускает разные"] = subprocess.run(
    [sys.executable, "-c", _code], cwd=Path(__file__).resolve().parents[3]).returncode == 0
# одно слово в одном значении = одна редкость во всём списке (исключения — разные значения с общим словом в переводе)
DIFFERENT = {"hand", "column", "epoch", "cloud", "funnel", "wing", "story"}
clash = {w for w, v in G.load().items() for a in v for b in v
         if a["rarity"] != b["rarity"] and G.senses(a["translation"]) & G.senses(b["translation"])} - DIFFERENT
checks[f"список без противоречий {sorted(clash)}"] = not clash
bad = [k for k, ok in checks.items() if not ok]
print(f"{len(checks) - len(bad)} из {len(checks)} прошли" + "".join("\n❌ " + b for b in bad))
sys.exit(bool(bad))
