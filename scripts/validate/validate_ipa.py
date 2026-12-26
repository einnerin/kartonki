#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""Транскрипция: единый стиль, ударение, американское произношение по словарю CMU.

Строгие наборы — блок, старые пропускаются. Словарь ошибся или дан редкий вариант → строка в ipa/exceptions.tsv
(слово <TAB> наша транскрипция <TAB> причина). Омографы (router-станок / router-прибор) словарь не различает —
их смотрит аудитор.
Usage: validate_ipa.py <setId> [--force]; исправить стиль автоматически — edit_words.py ipa <setId>...
"""
import io
import re
import sys
from pathlib import Path

sys.stdout = io.TextIOWrapper(sys.stdout.buffer, encoding="utf-8", errors="replace")
HERE = Path(__file__).resolve().parent
sys.path[:0] = [str(HERE), str(HERE / "rarity"), str(HERE / "ipa")]
import cmu  # noqa: E402
import registry as G  # noqa: E402
from _parser import ROOT, words_for_set_id  # noqa: E402

EXC = HERE / "ipa" / "exceptions.tsv"
# запрещено: долгота, британские и фонетические знаки, tʃ/dʒ вместо ʧ/ʤ, одиночные e/a/o
BAD = re.compile(r"[ːɹɡɒɐɨɾʔ']|tʃ|dʒ|e(?!ɪ)|a(?![ɪʊ])|o(?!ʊ)")
VOWEL = re.compile(r"aɪ|aʊ|eɪ|oʊ|ɔɪ|[ɑæɛəʌɪiʊuɔɜ]")


def exceptions():
    return {tuple(x.split("\t")[:2]) for x in EXC.read_text(encoding="utf-8").splitlines() if x and x[0] != "#"}


def problems(word, ipa, exc=frozenset()):
    if not re.fullmatch(r"\[[^\[\]]+\]", ipa or ""):
        return ["нет транскрипции в [ ]"]
    out = []
    if BAD.search(ipa):
        out.append(f"знаки не нашего стиля: {', '.join(BAD.findall(ipa))}")
    elif cmu.clean(ipa) != ipa:
        out.append(f"под ударением ʌ / ɜr: {cmu.clean(ipa)}")
    if len(VOWEL.findall(ipa)) > 1 and "ˈ" not in ipa:
        out.append("нет ударения ˈ")
    if (word, ipa) not in exc:
        c = cmu.check(word, ipa)
        if c and not c.startswith("нет"):
            out.append(f"расходится со словарём CMU — {c}")
    return out


def validate(set_id, force=False):
    if not force and not G.is_strict(set_id):
        print(f"✅ setId={set_id}: не проверяется (иврит или ещё не доведённый набор)")
        return 0
    exc, bad = exceptions(), []
    texts = [t for p in sorted(ROOT.glob("WordData*.kt")) if re.search(rf"\bsetId = {set_id},", t := p.read_text(encoding="utf-8"))]
    for w in words_for_set_id(set_id):   # слова набора могут лежать в двух файлах (87)
        text = next(t for t in texts if re.search(rf"\bid = {w['id']},", t))
        i = re.search(rf"\bid = {w['id']},", text).start()
        nxt = text.find("WordEntity(", i)
        m = re.search(r'\btransliteration = "([^"]*)"', text[i:nxt if nxt > 0 else None])
        bad += [f'{w["id"]} {w["original"]} {m and m[1]}: {p}' for p in problems(w["original"], m and m[1], exc)]
    if bad:
        print(f"❌ setId={set_id}: транскрипция ({len(bad)})")
        print("\n".join("    " + b for b in bad))
        return 1
    print(f"✅ setId={set_id}: транскрипция")
    return 0


if __name__ == "__main__":
    sys.exit(validate(int(sys.argv[1]), force="--force" in sys.argv))
