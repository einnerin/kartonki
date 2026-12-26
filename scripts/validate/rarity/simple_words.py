# -*- coding: utf-8 -*-
"""Какие слова поймёт ученик: до B1 (словари CEFR + COMMON/UNCOMMON базы) или только до A2 (словари + COMMON)."""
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
# имена, народы и страны: в начале предложения их не отличить от обычного слова по заглавной букве
NAMES = set("""anna tom ben emma kate alice russian russia spanish spain italy italian chicago canada canadian mexico mexican
picasso norway""".split())
_easy = {}


def easy(top="B1"):
    """Слова не труднее top: "B1" или "A2"."""
    if top not in _easy:
        levels, rarity = (("A1", "A2"), 0) if top == "A2" else (("A1", "A2", "B1"), 1)
        _easy[top] = {w for w, p in G.lexicon().items() if set(p.values()) & set(levels)}
        _easy[top] |= {t for w, v in G.load().items() if min(G.RARITY.index(r["rarity"]) for r in v) <= rarity
                       for t in re.findall("[a-z]+", w)}
    return _easy[top]


def forms(t):
    yield t
    for a, b in RULES:
        if t.endswith(a) and len(t) - len(a) > 1:
            x = t[:-len(a)]
            yield x + b
            if a in ("ed", "ing", "er", "est", "y") and len(x) > 2 and x[-1] == x[-2]:
                yield x[:-1]


def hard_words(text, headword, top="B1"):
    """Слова текста труднее top (имена собственные не считаются)."""
    own = {f for t in re.findall("[a-z]+", headword.lower()) for f in forms(t)}
    text = re.sub(r"[’']\w+|n[’']t\b", "", text or "")
    out = []
    for m in re.finditer(r"[^\W\d_]+", text):
        t = m[0]
        start = not re.sub(r"[\s\"“«(–—-]+$", "", text[:m.start()]) or re.search(r"[.!?:][\"”]?\s*[\"“]?$", text[:m.start()])
        if t[0].isupper() and not start:
            continue
        t = t.lower()
        if len(t) < 3 or t in IRREGULAR or not t.isascii() or own & set(forms(t)) or t in NAMES or any(f in easy(top) for f in forms(t)):
            continue
        out.append(t)
    return out
