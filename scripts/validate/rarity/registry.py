#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""Единый список редкости английских слов — registry.tsv (правила: README.md рядом).

Строка: word <TAB> translation <TAB> rarity <TAB> ratings <TAB> source.
Одно слово может стоять несколько раз — по разным значениям (перевод показывает значение).

    python scripts/validate/rarity/registry.py look <слово>...   # что записано
    python scripts/validate/rarity/registry.py check <setId>...  # сверить набор
"""
import csv
import re
import sys
from collections import defaultdict
from pathlib import Path

HERE = Path(__file__).resolve().parent
sys.path.insert(0, str(HERE.parent))
REGISTRY = HERE / "registry.tsv"
LEGACY = HERE / "legacy_sets.txt"
RARITY = ["COMMON", "UNCOMMON", "RARE", "EPIC", "LEGENDARY"]
CEFR = {"A1": 0, "A2": 1, "B1": 1, "B2": 2, "C1": 3, "C2": 4}


def senses(translation):
    """Основы слов перевода: «покупатель, клиент» ~ «клиент / покупатель»."""
    t = re.sub(r"\([^)]*\)", " ", (translation or "").lower().replace("ё", "е"))
    words = re.findall(r"[а-яa-z]+", t) or re.findall(r"[а-яa-z]+", (translation or "").lower())
    return {w[:max(4, len(w) - 2)] for w in words if len(w) > 2} or set(words)


def load(path=REGISTRY):
    rows = defaultdict(list)
    for line in path.read_text(encoding="utf-8").splitlines():
        if not line.strip() or line.startswith("#"):
            continue
        word, tr, rarity, ratings, source = line.split("\t")
        assert rarity in RARITY, line
        rows[word.lower()].append(dict(word=word, translation=tr, rarity=rarity, ratings=ratings, source=source))
    return rows


def save(rows, path=REGISTRY):
    flat = sorted((r for v in rows.values() for r in v), key=lambda r: (r["word"].lower(), r["translation"]))
    head = "# word\ttranslation (sense)\trarity\tratings A,B,C (0..4)\tsource — правила в README.md, руками не подгонять\n"
    with open(path, "w", encoding="utf-8", newline="\n") as f:
        f.write(head + "".join("\t".join((r["word"], r["translation"], r["rarity"], r["ratings"], r["source"])) + "\n" for r in flat))


def find(rows, word, translation):
    """Запись для слова в этом значении: точный перевод, иначе наибольшее совпадение основ."""
    cand = rows.get(word.lower(), [])
    for r in cand:
        if r["translation"] == translation:
            return r
    key = senses(translation)
    best = max(cand, key=lambda r: len(key & senses(r["translation"])), default=None)
    return best if best and key & senses(best["translation"]) else None


def legacy_sets():
    return {int(x) for x in re.findall(r"^\d+", LEGACY.read_text(encoding="utf-8"), re.M)}


def is_strict(set_id):
    """Строгий = новый или уже доведённый до стандарта английский набор."""
    return 1 <= set_id < 1000 and set_id not in legacy_sets()


def lexicon():
    out = defaultdict(dict)
    for f in sorted((HERE / "lexicon").glob("*.csv"), reverse=True):  # CEFR-J после Octanove: он важнее
        for r in csv.DictReader(open(f, encoding="utf-8-sig")):
            for h in r["headword"].split("/"):
                if r["CEFR"] in CEFR:
                    out[h.strip().lower()][r["pos"]] = r["CEFR"]
    return out


if __name__ == "__main__":
    sys.stdout.reconfigure(encoding="utf-8")
    rows = load()
    if sys.argv[1:2] == ["look"]:
        lex = lexicon()
        for w in sys.argv[2:]:
            for r in rows.get(w.lower(), []) or [dict(translation="— нет в списке, нужна оценка (rate.py)", rarity="?", ratings="", source="")]:
                print(f'{w}: {r["rarity"]} «{r["translation"]}» {r["ratings"]} {r["source"]}  CEFR {dict(lex.get(w.lower(), {})) or "—"}')
    elif sys.argv[1:2] == ["check"]:
        import validate_rarity_registry as v
        sys.exit(max(v.validate(int(s), force=True) for s in sys.argv[2:]))
    else:
        sys.exit(__doc__)
