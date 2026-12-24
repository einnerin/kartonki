"""Dump the would-be final data of sets (words.json + generator fixes; or applied data with
--applied) for the auditor agent; --applied also saves audit_snapshot.json (what the auditor saw) and audit_in.jsonl; --peek only prints, one JSON per line.  Usage: audit_dump.py [--applied] <setId>..."""
import json
import sys
from common import set_dir, load, load_set, dump
from evidence import snapshot

applied = "--applied" in sys.argv
KEYS = ["setId", "id", "original", "translation", "definition", "definitionNative", "example",
        "exampleNative", "fillInBlankDistractors", "quizConflicts"]
for sid in (int(a) for a in sys.argv[1:] if a.isdigit()):
    if applied:
        ws = load_set(sid)
        if "--peek" not in sys.argv:
            dump(set_dir(sid) / "audit_snapshot.json", {str(w["id"]): snapshot(w) for w in ws})
            (set_dir(sid) / "audit_in.jsonl").write_text(
                "\n".join(json.dumps({k: w.get(k) for k in KEYS}, ensure_ascii=False) for w in ws) + "\n", encoding="utf-8")
            print(f"setId={sid}: {len(ws)} слов → {set_dir(sid) / 'audit_in.jsonl'}")
            continue
        for w in ws:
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
