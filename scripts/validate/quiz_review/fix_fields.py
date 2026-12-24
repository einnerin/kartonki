"""Apply manual field fixes found in review.  Usage: fix_fields.py fixes.json
fixes.json: {"<id>": {"original"|"transliteration"|"pos"|"translation"|"definition"|"definitionNative"|"example"|"exampleNative": "...",
                       "fillInBlankDistractors": [...], "addConflicts": [id, ...]}}
Conflicts are added symmetrically. Re-run record.py for the touched sets afterwards."""
import json
import re
import sys
from pathlib import Path
from merge_apply import set_field, set_list, kstr
import merge_apply
sys.path.insert(0, str(Path(__file__).parent.parent))
from _parser import ROOT as DATA, extract_field  # noqa: E402

fixes = {int(k): v for k, v in json.load(open(sys.argv[1], encoding="utf-8")).items()}
# symmetric conflicts
add = {}
for wid, f in fixes.items():
    for o in f.get("addConflicts", []):
        add.setdefault(wid, set()).add(o); add.setdefault(o, set()).add(wid)
todo = set(fixes) | set(add)
for kt in sorted(Path(DATA).glob("WordDataEnglish*.kt")):
    s = open(kt, encoding="utf-8", newline="").read()
    merge_apply.NL = "\r\n" if "\r\n" in s else "\n"
    changed = False
    for wid in sorted(todo):
        m = re.search(r"WordEntity\(\s*id = %d," % wid, s)
        if not m:
            continue
        nxt = re.search(r"\r?\n\s*(WordEntity\(|//|\)\s*\r?\n)", s[m.end():])
        start, end = m.start(), m.end() + nxt.start()
        b = s[start:end]
        f = fixes.get(wid, {})
        for k in ("original", "transliteration", "pos", "translation", "definition", "definitionNative", "example", "exampleNative"):
            if k in f:
                b = set_field(b, k, f[k])
        if "fillInBlankDistractors" in f:
            b = set_list(b, "fillInBlankDistractors", f["fillInBlankDistractors"], kstr)
        if wid in add:
            cm = re.search(r"quizConflicts\s*=\s*listOf\(([^)]*)\)", b)
            cur = {int(t.strip().rstrip("L")) for t in cm.group(1).split(",") if t.strip()} if cm else set()
            b = set_list(b, "quizConflicts", sorted(cur | add[wid]), lambda x: f"{x}L")
        s = s[:start] + b + s[end:]
        todo.discard(wid); changed = True
        print(f"fixed {wid}")
    if changed:
        open(kt, "w", encoding="utf-8", newline="").write(s)
if todo:
    sys.exit(f"not found: {sorted(todo)}")
