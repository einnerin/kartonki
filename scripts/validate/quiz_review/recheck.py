"""Слепая проверка данных, уже записанных в WordData*.kt (новый набор, перенос слов, правки после аудита).

  recheck.py make <setId>...   → _work/<id>/recheck.json: только то, чего судья ещё не видел
  recheck.py merge <setId>...  ← _work/<id>/judge_recheck.json от судьи; вносит конфликты, печатает, что исправить
judge_recheck.json: {"fib":[{"id","fits":[],"grammar_giveaway":[],"comment"}], "conflicts":[[id1,id2,"почему"]]}"""
import subprocess
import sys
from common import set_dir, load, dump, load_set, blank, shuffled, HERE
from evidence import stale, pair_row, problems


def old(path, default):
    return load(path) if path.exists() else default


mode = sys.argv[1]
for sid in map(int, sys.argv[2:]):
    d, ws = set_dir(sid), load_set(sid)
    if mode == "make":
        f, p = stale(sid)
        dump(d / "recheck.json", {
            "fib": [{"id": w["id"], "sentence": blank(w["example"], w["original"]),
                     "candidates": shuffled(set(w["fillInBlankDistractors"]) | {w["original"]}, w["id"])} for w in ws if w["id"] in f],
            "focus": p, "words": shuffled([pair_row(w) for w in ws], sid)})
        (d / "judge_recheck.json").unlink(missing_ok=True)
        print(f"setId={sid}: предложений {len(f)}, слов для пар {len(p)} → {d / 'recheck.json'}")
    else:
        q, j = load(d / "recheck.json"), load(d / "judge_recheck.json")
        ids = {w["id"] for w in ws}
        miss = {x["id"] for x in q["fib"]} - {x["id"] for x in j["fib"]}
        if miss:
            sys.exit(f"setId={sid}: судья пропустил {miss}")
        fib = {x["id"]: x for x in old(d / "fib_blind.json", []) if x["id"] in ids} | {x["id"]: x for x in q["fib"]}
        jf = {x["id"]: x for x in old(d / "judge_fib.json", []) if x["id"] in ids} | {x["id"]: x for x in j["fib"]}
        focus = set(q["focus"])
        conf = [c for c in old(d / "judge_pairs.json", {"conflicts": []})["conflicts"]
                if c[0] in ids and c[1] in ids and not focus & set(c[:2])] + j["conflicts"]
        dump(d / "fib_blind.json", list(fib.values())); dump(d / "judge_fib.json", list(jf.values()))
        dump(d / "pairs_blind.json", q["words"]); dump(d / "judge_pairs.json", {"conflicts": conf})
        have = {w["id"]: set(w["quizConflicts"]) for w in ws}
        fix = {}
        for a, b, *_ in conf:   # лишний конфликт безвреден, пропущенный — ошибка в игре: вносим все
            if b not in have[a] or a not in have[b]:
                fix.setdefault(str(a), {"addConflicts": []})["addConflicts"].append(b)
        if fix:
            tmp = HERE / "_work" / "_judge_conflicts.json"
            dump(tmp, fix)
            subprocess.run([sys.executable, str(HERE / "fix_fields.py"), str(tmp)], check=True, cwd=HERE, stdout=subprocess.DEVNULL)
            print(f"setId={sid}: внесено конфликтов {sum(len(v['addConflicts']) for v in fix.values())}")
        for line in problems(sid):
            print(f"setId={sid}: {line}")
