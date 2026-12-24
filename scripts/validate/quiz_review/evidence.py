"""Доказательства проверки набора: судья и аудитор видели ИМЕННО то, что сейчас в базе.

record.py не отметит строгий набор, пока здесь есть хоть одна строка.
Usage: evidence.py <setId>...   (0 строк = всё подтверждено)"""
import sys
from common import set_dir, load, load_set, blank

MIN_FIB = 12
MAX_CONFLICTS = 17   # 24 соседа − 17 = 7 вариантов; больше конфликтов — общее слово среди своих частных (fruit среди фруктов)
TEXT = ["original", "translation", "definition", "definitionNative", "example", "exampleNative"]


def snapshot(w):
    return {**{k: w[k] for k in TEXT}, "fib": sorted(w.get("fillInBlankDistractors") or [])}


def pair_row(w):
    return {"id": w["id"], "word": w["original"], "pos": w["pos"], "translation": w["translation"],
            "definition": w["definition"], "definitionNative": w["definitionNative"]}


def stale(sid):
    """(слова с неподтверждённым предложением/вариантами, слова с неподтверждённым переводом/определением)"""
    d, ws = set_dir(sid), load_set(sid)
    ids = {w["id"] for w in ws}
    try:
        fib = {x["id"]: x for x in load(d / "fib_blind.json")}
        judged = {x["id"] for x in load(d / "judge_fib.json")}
    except FileNotFoundError:
        fib, judged = {}, set()
    try:
        pairs = {x["id"]: x for x in load(d / "pairs_blind.json")}
        load(d / "judge_pairs.json")
    except FileNotFoundError:
        pairs = {}
    f = [w["id"] for w in ws if w["fillInBlankDistractors"] and not (
        w["id"] in judged and w["id"] in fib and fib[w["id"]]["sentence"] == blank(w["example"], w["original"])
        and {w["original"], *w["fillInBlankDistractors"]} <= set(fib[w["id"]]["candidates"]))]
    p = [w["id"] for w in ws if pairs.get(w["id"]) != pair_row(w)]
    if set(pairs) - ids:   # из набора ушли слова — пары остались, это не мешает
        pass
    return f, p


def problems(sid):
    d, ws = set_dir(sid), load_set(sid)
    name = {w["id"]: w["original"] for w in ws}
    f, p = stale(sid)
    out = []
    if len(ws) != 25:
        out.append(f"в наборе {len(ws)} слов, нужно 25")
    if f:
        out.append(f"предложение/варианты не видел судья: {[name[i] for i in f]}")
    if p:
        out.append(f"перевод/определение не видел судья: {[name[i] for i in p]}")
    if not f and any(w["fillInBlankDistractors"] for w in ws):
        jf = {x["id"]: x for x in load(d / "judge_fib.json")}
        for w in ws:
            if not w["fillInBlankDistractors"]:
                continue
            fits = {x.lower() for x in jf[w["id"]].get("fits", [])}
            bad = fits | {x.lower() for x in jf[w["id"]].get("grammar_giveaway", [])}
            if w["original"].lower() not in fits:
                out.append(f'{w["original"]}: судья не принял само слово в предложении')
            hit = [x for x in w["fillInBlankDistractors"] if x.lower() in bad]
            if hit:
                out.append(f'{w["original"]}: судья забраковал варианты {hit}')
    for w in ws:
        if 0 < len(w["fillInBlankDistractors"]) < MIN_FIB:
            out.append(f'{w["original"]}: вариантов {len(w["fillInBlankDistractors"])}, нужно ≥{MIN_FIB} (или ни одного)')
        if len(w["quizConflicts"]) > MAX_CONFLICTS:
            out.append(f'{w["original"]}: конфликтов {len(w["quizConflicts"])} — вариантов для заданий не остаётся, слово перенести в другой набор')
    if not p:
        conf = {w["id"]: set(w["quizConflicts"]) for w in ws}
        for a, b, *_ in load(d / "judge_pairs.json")["conflicts"]:
            if a in conf and b in conf and not (b in conf[a] and a in conf[b]):
                out.append(f"конфликт судьи не внесён: {name[a]} ~ {name[b]}")
    try:
        snap, audit = load(d / "audit_snapshot.json"), load(d / "audit.json")
    except FileNotFoundError:
        return out + ["нет аудита: audit_dump.py --applied → агент-аудитор → audit.json"]
    found = {}
    for x in audit["findings"]:
        found.setdefault(int(x["id"]), []).append(x)
        if not str(x.get("resolution", "")).strip():
            out.append(f'замечание аудитора без решения: {name.get(int(x["id"]), x["id"])} — {x["problem"][:80]}')
    for w in ws:
        if snap.get(str(w["id"])) != snapshot(w) and w["id"] not in found:
            out.append(f'{w["original"]}: изменено после аудита без замечания аудитора')
    return out


if __name__ == "__main__":
    n = 0
    for s in map(int, sys.argv[1:]):
        for line in problems(s):
            n += 1
            print(f"setId={s}: {line}")
    print(f"{n} неподтверждённых")
    sys.exit(n > 0)
