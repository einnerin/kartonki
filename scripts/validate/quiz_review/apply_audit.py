"""Внести замечания аудитора (_work/<setId>/audit.json) и записать по каждому решение.

  apply_audit.py <setId>... [--reject <id слова>:<номер замечания>="причина"]...
Сначала прочитай замечания сам: аудитор тоже ошибается. Отклонённое остаётся с причиной.
Затем recheck.py make → судья → merge → record.py."""
import json
import subprocess
import sys
from common import set_dir, load, dump, load_set, HERE

rej = {}
for a in sys.argv[1:]:
    if "=" in a:
        k, v = a.split("=", 1)
        rej[tuple(map(int, k.split(":")))] = v
todo = {}
for sid in (int(a) for a in sys.argv[1:] if a.isdigit()):
    p = set_dir(sid) / "audit.json"
    audit, ws, seen = load(p), {w["id"]: w for w in load_set(sid)}, {}
    for f in audit["findings"]:
        i = int(f["id"])
        n = seen[i] = seen.get(i, 0) + 1
        if f.get("resolution"):
            continue
        if (i, n) in rej:
            f["resolution"] = "отклонено: " + rej[i, n]
            continue
        t = todo.setdefault(str(i), {})
        for k, v in f["fix"].items():
            if k == "removeOptions":
                cur = t.get("fillInBlankDistractors", ws[i]["fillInBlankDistractors"])
                t["fillInBlankDistractors"] = [x for x in cur if x not in v]
            elif k == "addConflicts":
                t[k] = t.get(k, []) + v
            else:
                t[k] = v
        f["resolution"] = "исправлено"
    dump(p, audit)
out = HERE / "_work" / "_audit_fixes.json"
out.write_text(json.dumps(todo, ensure_ascii=False), encoding="utf-8")
if todo:
    subprocess.run([sys.executable, str(HERE / "fix_fields.py"), str(out)], check=True, cwd=HERE)
print(f"слов исправлено: {len(todo)}, отклонено: {len(rej)}")
