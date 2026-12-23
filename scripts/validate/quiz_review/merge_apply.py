"""Step 5: merge generator + blind judges, apply to WordData*.kt, print stats.

Rules (fail-safe):
  * whitelist = generator options MINUS everything the judge says fits / gives the answer away;
  * if the judge does not accept the headword itself → the sentence is broken → no FILL_IN_BLANK;
  * < MIN_FIB options left → no FILL_IN_BLANK (empty list);
  * conflicts = UNION of generator and judge (either one is enough), symmetric, own set only.
Usage: merge_apply.py <setId> [--dry]"""
import re
import sys
from common import set_dir, load, dump, find_file_for_set_id, blank

MIN_FIB = 5
NL = "\n"


def kstr(t):
    return '"' + t.replace("\\", "\\\\").replace('"', '\\"').replace("$", "\\$") + '"'


def set_field(block, field, value):
    pat = re.compile(r'(\b' + field + r'\s*=\s*)"(?:[^"\\]|\\.)*"')
    if not pat.search(block):
        raise SystemExit(f"field {field} not found in block")
    return pat.sub(lambda m: m.group(1) + kstr(value), block, count=1)


def set_list(block, field, items, render):
    block = re.sub(r',?\s*\b' + field + r'\s*=\s*listOf\((?:[^()"]|"(?:[^"\\]|\\.)*")*\)', '', block)
    if not items:
        return block
    i = block.rstrip().rfind(')')
    indent = NL + "            "
    return block[:i].rstrip() + "," + indent + field + " = listOf(" + ", ".join(render(x) for x in items) + ")" + block[i:]


def main(sid, dry):
    d = set_dir(sid)
    words = {w["id"]: w for w in load(d / "words.json")}
    gen = load(d / "gen.json")
    gw = {g["id"]: g for g in gen["words"]}
    jf = {j["id"]: j for j in load(d / "judge_fib.json")}
    jp = load(d / "judge_pairs.json")
    stats = {"set": sid, "proposed": 0, "rejected": 0, "no_fib": [], "short": [], "answer_rejected": []}
    final = {}
    for wid, w in words.items():
        g = gw[wid]
        ex = g.get("example") or w["example"]
        j = jf.get(wid, {"fits": [], "grammar_giveaway": []})
        bad = {x.lower() for x in j.get("fits", []) + j.get("grammar_giveaway", [])} - {w["original"].lower()}
        props = g.get("distractors") or []
        keep = [x for x in props if x.lower() not in bad and x.lower() != w["original"].lower()]
        stats["proposed"] += len(props)
        stats["rejected"] += len(props) - len(keep)
        if props and w["original"].lower() not in {x.lower() for x in j.get("fits", [])}:
            stats["answer_rejected"].append(w["original"]); keep = []
        if blank(ex or "", w["original"]) is None:
            keep = []
        if len(keep) < MIN_FIB:
            if keep or props:
                stats["no_fib"].append(w["original"])
            keep = []
        elif len(keep) < 15:
            stats["short"].append(f'{w["original"]}:{len(keep)}')
        final[wid] = {"example": ex, "exampleNative": g.get("exampleNative") or w["exampleNative"],
                      "rewritten": bool(g.get("rewritten")), "fixes": g.get("fixes") or {}, "fib": keep, "conf": set()}
    pairs = [(a, b) for a, b, *_ in gen.get("conflicts", [])] + [(a, b) for a, b, *_ in jp.get("conflicts", [])]
    gset = {frozenset(p[:2]) for p in gen.get("conflicts", [])}
    jset = {frozenset(p[:2]) for p in jp.get("conflicts", [])}
    for a, b in pairs:
        if a in final and b in final and a != b:
            final[a]["conf"].add(b); final[b]["conf"].add(a)
    stats.update(conf_gen=len(gset), conf_judge=len(jset), conf_both=len(gset & jset), conf_union=len(gset | jset))
    stats["reject_rate"] = round(stats["rejected"] / max(1, stats["proposed"]), 3)
    dump(d / "final.json", {str(k): {**v, "conf": sorted(v["conf"])} for k, v in final.items()})
    dump(d / "stats.json", stats)
    print(stats)
    if dry:
        return
    kt = find_file_for_set_id(sid)
    s = open(kt, encoding="utf-8", newline="").read()   # keep the file's own line endings
    global NL
    NL = "\r\n" if "\r\n" in s else "\n"
    for wid, f in final.items():
        m = re.search(r"WordEntity\(id = %d," % wid, s)
        if not m:
            raise SystemExit(f"id {wid} not found")
        nxt = re.search(r"\r?\n\s*(WordEntity\(|//|\)\s*\r?\n)", s[m.end():])
        start, end = m.start(), m.end() + nxt.start()
        b = s[start:end]
        if f["rewritten"]:
            b = set_field(b, "example", f["example"]); b = set_field(b, "exampleNative", f["exampleNative"])
        for k in ("translation", "definition", "definitionNative"):
            v = f["fixes"].get(k)
            if v:
                if k != "translation":
                    v = v[0].upper() + v[1:]   # definitions start with a capital
                b = set_field(b, k, v)
        dm = re.search(r'\bdefinition\s*=\s*"([a-z])', b)   # old data: some start lowercase
        if dm:
            b = b[:dm.start(1)] + dm.group(1).upper() + b[dm.end(1):]
        if f["fib"]:
            b = re.sub(r",?\s*isFillInBlankSafe\s*=\s*false", "", b)
        b = set_list(b, "fillInBlankDistractors", f["fib"], kstr)
        b = set_list(b, "quizConflicts", f["conf"], lambda x: f"{x}L")
        s = s[:start] + b + s[end:]
    open(kt, "w", encoding="utf-8", newline="").write(s)
    print(f"applied → {kt.name}")


if __name__ == "__main__":
    main(int(sys.argv[1]), "--dry" in sys.argv)
