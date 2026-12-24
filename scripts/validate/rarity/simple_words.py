# -*- coding: utf-8 -*-
"""Какие слова поймёт ученик уровня A1–B1: словарь CEFR-J + слова базы с редкостью COMMON/UNCOMMON."""
import re
import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent))
import registry as G  # noqa: E402

RULES = [("s", ""), ("es", ""), ("ies", "y"), ("ed", ""), ("ed", "e"), ("ied", "y"), ("ing", ""), ("ing", "e"),
         ("er", ""), ("er", "e"), ("est", ""), ("est", "e"), ("ier", "y"), ("iest", "y"), ("ly", ""), ("ily", "y"),
         ("y", ""), ("y", "e"), ("ves", "f"), ("ves", "fe")]
IRREGULAR = set("""went gone made kept held worn wore found felt built bought brought taught caught thought told sold left lost met
paid said sent spent stood understood won wrote written ate eaten drank drunk drove driven fell fallen flew flown gave given
grew grown knew known ran rose risen sang sung sat saw seen shook shaken shone shown spoke spoken stole stolen swam swept swum
threw thrown took taken tore torn woke bent blown blew bound broke broken chose chosen dug dealt drawn drew fed fought froze
frozen hidden hid hung laid lain led lent lit rode ridden shot shut slept slid spun spread stuck struck swung wound got gotten
came became began begun heard forgot forgotten rang rung sank sunk born lying beaten children women men feet teeth people mice
geese tail better best worse worst less least more most further onto upon whose whom cannot""".split())
_easy = None


def easy():
    global _easy
    if _easy is None:
        _easy = {w for w, p in G.lexicon().items() if min(G.CEFR[c] for c in p.values()) <= 1}
        _easy |= {t for w, v in G.load().items() if min(G.RARITY.index(r["rarity"]) for r in v) <= 1
                  for t in re.findall("[a-z]+", w)}
    return _easy


def forms(t):
    yield t
    for a, b in RULES:
        if t.endswith(a) and len(t) - len(a) > 1:
            x = t[:-len(a)]
            yield x + b
            if a in ("ed", "ing", "er", "est", "y") and len(x) > 2 and x[-1] == x[-2]:
                yield x[:-1]


def hard_words(text, headword):
    """Слова текста, которых ученик A1–B1, скорее всего, не знает (имена собственные не считаются)."""
    own = {f for t in re.findall("[a-z]+", headword.lower()) for f in forms(t)}
    text = re.sub(r"[’']\w+|n[’']t\b", "", text or "")
    out = []
    for m in re.finditer(r"[^\W\d_]+", text):
        t = m[0]
        start = not re.sub(r"[\s\"“«(–—-]+$", "", text[:m.start()]) or re.search(r"[.!?:][\"”]?\s*[\"“]?$", text[:m.start()])
        if t[0].isupper() and not start:
            continue
        t = t.lower()
        if len(t) < 3 or t in IRREGULAR or not t.isascii() or own & set(forms(t)) or any(f in easy() for f in forms(t)):
            continue
        out.append(t)
    return out
