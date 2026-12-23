"""Dump the would-be final data of sets (words.json + generator fixes; or applied data with
--applied) for the auditor agent, one JSON per line.  Usage: audit_dump.py [--applied] <setId>..."""
import json
import sys
from common import set_dir, load, load_set

applied = "--applied" in sys.argv
KEYS = ["setId", "id", "original", "translation", "definition", "definitionNative", "example",
        "exampleNative", "fillInBlankDistractors", "quizConflicts"]
for sid in (int(a) for a in sys.argv[1:] if a.isdigit()):
    if applied:
        for w in load_set(sid):
            print(json.dumps({k: w.get(k) for k in KEYS}, ensure_ascii=False))
        continue
    d = set_dir(sid)
    gen = load(d / "gen.json")
    conf = {}
    for a, b, *_ in gen.get("conflicts", []):
        conf.setdefault(a, set()).add(b); conf.setdefault(b, set()).add(a)
    g = {x["id"]: x for x in gen["words"]}
    for w in load(d / "words.json"):
        x = g[w["id"]]
        out = {**w, **(x.get("fixes") or {}), "setId": sid, "example": x["example"], "exampleNative": x["exampleNative"],
               "fillInBlankDistractors": x.get("distractors") or [], "quizConflicts": sorted(conf.get(w["id"], []))}
        print(json.dumps({k: out.get(k) for k in KEYS}, ensure_ascii=False))
