#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""Варианты для вставки — той же части речи, что ответ: nuclear среди kitchen, golf, skiing угадывается без знания слова.

Части речи — pos/words.tsv (Викисловарь + словари CEFR), ручные решения — pos/exceptions.tsv (слово, часть речи, почему).
Одиночного слова нет в списке — блок: пополнить командой fetch. Словосочетание не из списка проверяется
по главному слову (существительное — последнее, глагол — первое), у остальных частей речи пропускается.
Строгие наборы — блок, старые пропускаются.
Usage: validate_option_pos.py <setId> [--force]
       validate_option_pos.py fetch <setId>…     # дописать недостающие слова (сеть, медленно)
"""
import io
import re
import sys
from functools import lru_cache
from pathlib import Path

sys.stdout = io.TextIOWrapper(sys.stdout.buffer, encoding="utf-8", errors="replace")
HERE = Path(__file__).resolve().parent
sys.path[:0] = [str(HERE), str(HERE / "rarity")]
import registry as G  # noqa: E402
from _parser import words_for_set_id  # noqa: E402

LIST, EXC = HERE / "pos" / "words.tsv", HERE / "pos" / "exceptions.tsv"
WIKT = {"noun": "noun", "proper noun": "noun", "verb": "verb", "adjective": "adjective", "adverb": "adverb",
        "pronoun": "pronoun", "preposition": "preposition", "conjunction": "conjunction", "determiner": "determiner",
        "article": "determiner", "numeral": "numeral", "number": "numeral", "interjection": "interjection",
        "participle": "adjective", "prepositional phrase": "adjective adverb", "phrase": "phrase"}
CHECKED = {"noun", "verb", "adjective", "adverb"}   # служебные слова: границы между частями речи размыты


@lru_cache
def table():
    out = {}
    for p in (LIST, EXC):
        if p.exists():
            for line in p.read_text(encoding="utf-8").splitlines():
                if line and not line.startswith("#"):
                    w, pos = line.split("\t")[:2]
                    out.setdefault(w, set()).update(pos.split())
    return out


def kinds(option, pos):
    """Части речи варианта; None — слова нет в списке; пустое множество — проверить нельзя."""
    o = option.lower().strip()
    if o in table():
        k = set(table()[o])
    elif " " in o:
        part = o.split()[-1] if pos == "noun" else o.split()[0] if pos == "verb" else ""
        return kinds(part, pos) if part and table().get(part) else set()
    else:
        return None
    if "verb" in k and re.search(r"(ed|ing)$", o):
        k.add("adjective")   # причастие; broken, torn и подобные есть в словаре как прилагательные
    if "verb" in k and o.endswith("ing"):
        k.add("noun")        # герундий
    return k


def problems(pos, options):
    if pos not in CHECKED:
        return []
    out = []
    for o in options or []:
        k = kinds(o, pos)
        if k is None:
            out.append((o, "нет в списке"))
        elif k and pos not in k:
            out.append((o, "/".join(sorted(k))))
    return out


def validate(set_id, force=False):
    if not force and not G.is_strict(set_id):
        print(f"✅ setId={set_id}: не проверяется (иврит или ещё не доведённый набор)")
        return 0
    bad = [f'{w["id"]} {w["original"]} ({w["pos"]}): ' + ", ".join(f"{o} — {k}" for o, k in p)
           for w in words_for_set_id(set_id) if (p := problems(w["pos"], w.get("fillInBlankDistractors")))]
    if bad:
        print(f"❌ setId={set_id}: варианты другой части речи ({len(bad)}); «нет в списке» → validate_option_pos.py fetch {set_id}")
        print("\n".join("    " + b for b in bad))
        return 1
    print(f"✅ setId={set_id}: части речи вариантов")
    return 0


def fetch(set_ids, words=()):
    sys.path.insert(0, str(HERE / "batch"))
    import wikt
    raw = {o.strip() for s in set_ids for w in words_for_set_id(s) if w["pos"] in CHECKED for o in w.get("fillInBlankDistractors") or []}
    raw |= {w.strip() for w in words}
    need = {o.lower() for o in raw}
    need |= {p for o in need if " " in o for p in (o.split()[0], o.split()[-1])}
    need = sorted(w for w in need if w not in table())
    if not need:
        return print("все слова в списке")
    # British, Jurassic: в словаре статьи с большой буквы
    capital = {o.lower(): o for o in raw if o != o.lower()}
    cache, lex = wikt.fetch(need + [capital[w] for w in need if w in capital]), dict(G.lexicon())
    rows = {}
    if LIST.exists():
        rows = dict(l.split("\t")[:2] for l in LIST.read_text(encoding="utf-8").splitlines() if l)
    lost = []
    for w in need:
        heads = [h for v in {w, capital.get(w, w)} for h in (cache.get(v) or {}).get("defs") or {}]
        k = {x for h in heads for x in WIKT.get(h.lower(), "").split()} | (set(lex.get(w, {})) & set(WIKT.values()))
        if k:
            rows[w] = " ".join(sorted(k))
        elif " " not in w:
            lost.append(w)
    LIST.write_text("".join(f"{w}\t{k}\n" for w, k in sorted(rows.items())), encoding="utf-8", newline="\n")
    print(f"добавлено {len(need) - len(lost)}; не найдены (опечатка? иначе — в exceptions.tsv): {', '.join(lost) or 'нет'}")


if __name__ == "__main__":
    if sys.argv[1] == "fetch":
        fetch([int(x) for x in sys.argv[2:]])
    else:
        sys.exit(validate(int(sys.argv[1]), force="--force" in sys.argv))
