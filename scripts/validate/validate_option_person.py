#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""Среди вариантов для вставки к слову-человеку должны быть люди: boss среди desk, puppy, elevator угадывается без знания слова.

Слово-человек узнаётся по определению («A person who…», «Someone who…»). Люди среди вариантов — такие же слова базы
и список pos/people.txt; у словосочетаний смотрим и главное (последнее) слово. Нужно не меньше трети вариантов.
Если пример подходит любому человеку, переписать пример, а не убирать людей из вариантов.
Строгие наборы — блок, старые пропускаются.
Usage: validate_option_person.py <setId> [--force]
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
from _parser import ROOT, extract_field, parse_blocks, words_for_set_id  # noqa: E402

PEOPLE = HERE / "pos" / "people.txt"
WHO = re.compile(
    r"^(someone|somebody)\b|"
    r"^(an?|the|one|any|your)\s+(?:(?!(?:an?|the|one|of|for|that|when|or|and|with|in)\b)[\w'-]+,?\s+){0,3}?(person|man|woman|child|boy|girl|kid|worker|specialist|scientist|"
    r"doctor|expert|artist|musician|servant|player|officer|athlete|student|criminal|soldier)\b(?!['’-])(?!\s+(?:wears?|uses?|has|gets?|keeps?|does)\b)", re.I)


def is_person(pos, definition):
    return pos == "noun" and bool(WHO.match(definition or ""))


@lru_cache
def people():
    out = {l.strip().lower() for l in PEOPLE.read_text(encoding="utf-8").splitlines() if l.strip() and l[0] != "#"}
    for p in ROOT.glob("WordDataEnglish*.kt"):
        for b in parse_blocks(p.read_text(encoding="utf-8"), "WordEntity"):
            if is_person(extract_field(b, "pos"), extract_field(b, "definition")):
                out.add(extract_field(b, "original").lower())
    return out


def human(option):
    o = option.lower().strip()
    return any(f in people() for w in (o, o.split()[-1]) for f in (w, w.removesuffix("s")))


def problem(pos, definition, options):
    if not options or not is_person(pos, definition):
        return None
    things = [o for o in options if not human(o)]
    have, need = len(options) - len(things), ceil(len(options) / 3)
    return f"людей среди вариантов {have} из {len(options)}, нужно {need}; не люди или нет в pos/people.txt: {', '.join(things)}" if have < need else None


def validate(set_id, force=False):
    if not force and not G.is_strict(set_id):
        print(f"✅ setId={set_id}: не проверяется (иврит или ещё не доведённый набор)")
        return 0
    bad = [f'{w["id"]} {w["original"]}: {p}' for w in words_for_set_id(set_id)
           if (p := problem(w["pos"], w["definition"], w.get("fillInBlankDistractors")))]
    if bad:
        print(f"❌ setId={set_id}: слово-человек среди предметов ({len(bad)})")
        print("\n".join("    " + b for b in bad))
        return 1
    print(f"✅ setId={set_id}: люди среди вариантов")
    return 0


if __name__ == "__main__":
    sys.exit(validate(int(sys.argv[1]), force="--force" in sys.argv))
