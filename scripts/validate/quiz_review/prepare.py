"""Step 1: dump a set's words for the generator agent.  Usage: prepare.py <setId>..."""
import sys
from common import load_set, set_dir, dump, find_file_for_set_id

for sid in map(int, sys.argv[1:]):
    words = load_set(sid)
    if not words:
        sys.exit(f"setId={sid}: no words")
    out = [{k: w.get(k) for k in ["id", "original", "translation", "rarity", "pos", "semanticGroup",
                                   "definition", "definitionNative", "example", "exampleNative"]} for w in words]
    dump(set_dir(sid) / "words.json", out)
    print(f"setId={sid}: {len(out)} words → {set_dir(sid) / 'words.json'} ({find_file_for_set_id(sid).name})")
