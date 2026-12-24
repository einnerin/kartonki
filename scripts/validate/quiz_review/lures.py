"""Definitions that name a SET-MATE (its English word or the stem of its Russian translation),
or their own headword / translation stem. In «which word matches this definition» the named
set-mate is an option that looks like the answer.  Usage: lures.py <setId>... [--mates]
Default: only own word / own translation (real defects). --mates also lists set-mate mentions
(harder lures, not ambiguity — informational).
Pairs already in quizConflicts are skipped (they never meet in a quiz)."""
import re
import sys
from pathlib import Path
sys.path.insert(0, str(Path(__file__).parent))
from common import load_set  # noqa: E402


def stems(tr):
    out = set()
    for part in re.split(r"[/,;()]", tr or ""):
        for t in re.findall(r"[а-яё]+", part.lower().replace("ё", "е")):
            if len(t) >= 4:
                out.add(t[:max(4, len(t) - 2)])
    return out


def en_hit(word, text):
    w = word.lower()
    stem = w[:-1] if len(w) > 4 and w.endswith("s") else w
    return re.search(r"\b" + re.escape(stem) + r"(s|es|ed|ing|er|est)?\b", (text or "").lower()) is not None


def ru_hit(st, text):
    t = (text or "").lower().replace("ё", "е")
    return any(re.search(r"(?<![а-я])" + re.escape(s), t) for s in st)


STOP = {"the", "and", "that", "for", "with", "off", "out", "one", "not", "from", "into", "over", "down", "your", "someone", "something"}
n = 0
for sid in (int(a) for a in sys.argv[1:] if a.isdigit()):
    ws = load_set(sid)
    for w in ws:
        conf = set(w.get("quizConflicts") or [])
        if en_hit(w["original"], w["definition"]):
            n += 1; print(f"set {sid} {w['id']} {w['original']}: own word in definition: {w['definition']}")
        elif len(_parts := re.findall(r"[a-z]{3,}", w["original"].lower())) > 1:   # compound: «price tag» → «…price…»
            _leak = [p for p in _parts if p not in STOP and en_hit(p, w["definition"])]
            if _leak:
                n += 1; print(f"set {sid} {w['id']} {w['original']}: part of the answer {_leak} in definition: {w['definition']}")
        _m = re.search(r"\b(a|an)\s+" + re.escape(w["original"].lower()) + r"\b", w["example"].lower())
        if _m:
            _v = re.compile(r"^([aeiou]|x-|hour|honest|heir)")
            for _d in (w.get("fillInBlankDistractors") or []):
                if (_m.group(1) == "a") == bool(_v.match(_d.lower()) and not re.match(r"^(u[nr]i|use|usu|ubiq|utop|unanim|ukul|eu|one|once)", _d.lower())):
                    n += 1; print(f"set {sid} {w['id']} {w['original']}: option '{_d}' clashes with article «{_m.group(1)}» (SeedDataAuditTest fails)")
        if w["example"].lower().count(w["original"].lower()) > 1:
            n += 1; print(f"set {sid} {w['id']} {w['original']}: headword occurs >1x in example (SeedDataAuditTest fails): {w['example']}")
        if ru_hit(stems(w["translation"]), w["definitionNative"]):
            n += 1; print(f"set {sid} {w['id']} {w['original']}: own translation in definitionNative: {w['definitionNative']}")
        for o in (ws if "--mates" in sys.argv else []):
            if o["id"] == w["id"] or o["id"] in conf or w["id"] in (o.get("quizConflicts") or []):
                continue
            if len(o["original"]) >= 3 and en_hit(o["original"], w["definition"]):
                n += 1; print(f"set {sid} {w['id']} {w['original']}: definition names set-mate «{o['original']}»: {w['definition']}")
            if ru_hit(stems(o["translation"]), w["definitionNative"]):
                n += 1; print(f"set {sid} {w['id']} {w['original']}: definitionNative names set-mate «{o['original']}» ({o['translation']}): {w['definitionNative']}")
print(f"{n} finding(s)")
