"""Step 3: build BLIND judge inputs from the generator output (judge never sees gen reasoning).
   fib_blind.json      — sentence with blank + candidates (answer mixed in, shuffled)
   pairs_blind.json    — the set's words (after gen fixes), no conflicts given
Usage: blind.py <setId>..."""
import sys
from common import set_dir, load, dump, blank, shuffled

for sid in map(int, sys.argv[1:]):
    d = set_dir(sid)
    words = {w["id"]: w for w in load(d / "words.json")}
    gen = {g["id"]: g for g in load(d / "gen.json")["words"]}
    fib, pairs = [], []
    for wid, w in words.items():
        g = gen[wid]
        ex = g.get("example") or w["example"]
        s = blank(ex or "", w["original"])
        if s and g.get("distractors"):
            fib.append({"id": wid, "sentence": s,
                        "candidates": shuffled(set(g["distractors"]) | {w["original"]}, wid)})
        fx = g.get("fixes") or {}
        pairs.append({"id": wid, "word": w["original"], "pos": w["pos"],
                      "translation": fx.get("translation", w["translation"]),
                      "definition": fx.get("definition", w["definition"]),
                      "definitionNative": fx.get("definitionNative", w["definitionNative"])})
    dump(d / "fib_blind.json", fib)
    dump(d / "pairs_blind.json", shuffled(pairs, sid))
    print(f"setId={sid}: fib items {len(fib)}, words {len(pairs)}")
