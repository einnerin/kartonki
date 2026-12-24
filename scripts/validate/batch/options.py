#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""Замена вариантов для вставки у трудных слов (EPIC, LEGENDARY), где ответ угадывается методом исключения.

  options.py make <setId>...   → quiz_review/_work/<id>/options_in.json (слова + запас трудных слов)
  options.py check <setId>...  проверить options_out.json {"<id>": [15 вариантов]}
  options.py apply <setId>...  записать в WordData*.kt; дальше recheck.py make → судья, audit_dump.py → аудитор
"""
import json
import random
import subprocess
import sys
from collections import Counter
from pathlib import Path

V = Path(__file__).resolve().parent.parent
sys.path[:0] = [str(V), str(V / "rarity"), str(V / "quiz_review")]
import registry as G  # noqa: E402
_out = [sys.stdout]
import validate_option_difficulty as D  # noqa: E402
_out.append(sys.stdout)   # валидаторы подменяют stdout при импорте; старый нельзя терять
from validate_american_english import scan  # noqa: E402
_out.append(sys.stdout)
from _parser import ROOT, parse_sets, parse_words  # noqa: E402
from common import blank, load_set, set_dir  # noqa: E402

sys.stdout.reconfigure(encoding="utf-8")
rows = G.load()


def rd(p):
    return json.loads(p.read_text(encoding="utf-8"))


def make(ids):
    topic, words = {}, []
    for f in sorted(ROOT.glob("WordDataEnglish*.kt")):
        topic.update({s["id"]: s["topic"] for s in parse_sets(f)})
        words += [w for w in parse_words(f) if w["setId"]]
    for s in ids:
        ws = load_set(s)
        todo = [w for w in ws if D.problem(rows, w["rarity"], w["fillInBlankDistractors"])]
        if not todo:
            continue
        pool = {}
        for p in {w["pos"] for w in todo}:
            hard = {}
            for w in words:
                lv = D.level(rows, w["original"])
                if w["pos"] == p and lv is not None and lv >= 2 and not scan(w["original"]):
                    hard.setdefault(w["original"], (topic[w["setId"]] == topic[s], G.RARITY[lv], w["translation"]))
            near = [k for k, v in hard.items() if v[0]]
            far = [k for k, v in hard.items() if not v[0]]
            rnd = random.Random(s)
            rnd.shuffle(near), rnd.shuffle(far)
            pool[p] = [f"{k} [{hard[k][1]}] {hard[k][2]}" for k in near[:170] + far[:130]]
        out = dict(set=s, topic=topic[s], words=[dict(
            id=w["id"], word=w["original"], pos=w["pos"], rarity=w["rarity"], translation=w["translation"],
            sentence=blank(w["example"], w["original"]), comparable_from=G.RARITY[G.RARITY.index(w["rarity"]) - 1],
            current=w["fillInBlankDistractors"], conflicts=[x["original"] for x in ws if x["id"] in w["quizConflicts"]]) for w in todo], pool=pool)
        (set_dir(s) / "options_in.json").write_text(json.dumps(out, ensure_ascii=False, indent=1), encoding="utf-8")
        (set_dir(s) / "options_out.json").unlink(missing_ok=True)
        print(s, len(todo))


def check(ids):
    import re
    n = 0
    for s in ids:
        src, new = rd(set_dir(s) / "options_in.json"), rd(set_dir(s) / "options_out.json")
        use = Counter(o.lower() for v in new.values() for o in v)
        e = [f"extra or missing ids: {set(new) ^ {str(w['id']) for w in src['words']}}"] if set(new) != {str(w["id"]) for w in src["words"]} else []
        for w in src["words"]:
            v = new.get(str(w["id"]), [])
            low = {o.lower() for o in v}
            say = lambda m: e.append(f'{w["id"]} {w["word"]}: {m}')
            if len(v) != 15 or len(low) != 15 or w["word"].lower() in low:
                say(f"need 15 different options without the answer, got {len(v)}")
            p = D.problem(rows, w["rarity"], v)
            if p:
                say(f"needs 10+ options of level {w['comparable_from']} or harder in our list; too easy or not in the list: {p.split(': ')[-1]}")
            for o in v:
                if scan(o):
                    say(f"British option {o}")
                if re.search(r"(?<![A-Za-z])" + re.escape(o) + r"(?![A-Za-z])", w["sentence"], re.I):
                    say(f"option already in the sentence: {o}")
                if o in w["conflicts"]:
                    say(f"option is a near-synonym set-mate: {o}")
            m = re.search(r"\b(a|an) _____", w["sentence"], re.I)
            for o in v if m else []:
                vow = bool(re.match(r"[aeiou]|hour|honest|heir", o.lower())) and not re.match(r"u[nr]i|use|usu|uten|ukul|eu|one|once", o.lower())
                if vow != (m[1].lower() == "an"):
                    say(f"option {o} clashes with article {m[1]}")
        e += [f"option used for {c} words (max 5): {o}" for o, c in use.items() if c > 5]
        n += len(e)
        print(f"set {s}: {len(e)} problems" + "".join("\n  " + x for x in e))
    return n


def apply(ids):
    if check(ids):
        sys.exit("сначала исправить")
    fx = {k: {"fillInBlankDistractors": v} for s in ids for k, v in rd(set_dir(s) / "options_out.json").items()}
    p = set_dir(ids[0]) / "options_fix.json"
    p.write_text(json.dumps(fx, ensure_ascii=False), encoding="utf-8")
    subprocess.run([sys.executable, "fix_fields.py", str(p)], cwd=V / "quiz_review", check=True, stdout=subprocess.DEVNULL)
    print("слов:", len(fx))


if __name__ == "__main__":
    if len(sys.argv) < 3:
        sys.exit(__doc__)
    ids = [int(x) for x in sys.argv[2:]]
    sys.exit(bool({"make": make, "check": check, "apply": apply}[sys.argv[1]](ids)))
