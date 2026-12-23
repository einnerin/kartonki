"""Examples that are near-copies of each other (one gives away the other's blank:
«Open your mouth wide and say 'ah'» → open / mouth). Compares the given sets against
ALL en-ru words.  Usage: template_dupes.py <setId>...   (exit 1 if any found)"""
import re
import sys
from pathlib import Path
sys.path.insert(0, str(Path(__file__).parent))
from common import load_set  # noqa: E402
from _parser import parse_words, ROOT  # noqa: E402

STOP = {"the", "a", "an", "to", "and", "of", "in", "on", "is", "it", "i", "my", "his", "her", "was", "for", "at", "so", "you", "your"}


def toks(s):
    return {t for t in re.findall(r"[a-z']+", (s or "").lower()) if t not in STOP}


allw = [w for kt in Path(ROOT).glob("WordDataEnglish*.kt") for w in parse_words(kt) if w["lang"] == "en-ru"]
found = 0
for sid in map(int, sys.argv[1:]):
    for w in load_set(sid):
        a = toks(w["example"])
        if len(a) < 3:
            continue
        for o in allw:
            if o["id"] == w["id"] or o["id"] < w["id"] and o["setId"] in map(int, sys.argv[1:]):
                continue
            b = toks(o["example"])
            if not b:
                continue
            j = len(a & b) / len(a | b)
            if j >= 0.5:
                found += 1
                print(f"{w['id']} {w['original']}: «{w['example']}»\n   ≈ {o['id']} {o['original']} (set {o['setId']}): «{o['example']}»  J={j:.2f}")
sys.exit(1 if found else 0)
