#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""Доведение партии старых наборов до стандарта. Порядок работы — README.md рядом.

  batch.py init <имя> <группа>=<setId,...> ...   входы планировщикам
  batch.py plan <имя> <группа>                   проверить план состава plan_<группа>.json
  batch.py rate <имя>                            новые и спорные слова → на слепую оценку
  batch.py compose <имя> [write]                 план + список редкости; write — входы авторам
  batch.py check <имя> <setId>...                механическая проверка текстов автора
  batch.py build <имя> [<setId>...]              тексты → WordData*.kt
  batch.py audit <имя> [<setId>...]              входы аудитору и лексикографу
"""
import json
import random
import re
import subprocess
import sys
from collections import Counter, defaultdict
from pathlib import Path

HERE = Path(__file__).resolve().parent
V = HERE.parent
sys.path[:0] = [str(V), str(V / "rarity"), str(V / "ipa"), str(V / "quiz_review"), str(HERE)]
import cmu  # noqa: E402
import registry as G  # noqa: E402
import wikt  # noqa: E402
from _parser import ROOT, parse_sets, parse_words  # noqa: E402
from common import load_set, set_dir  # noqa: E402
from simple_words import hard_words  # noqa: E402
_out = [sys.stdout]                          # валидаторы подменяют stdout при импорте; старый нельзя терять
from validate_american_english import scan  # noqa: E402
_out.append(sys.stdout)
from validate_simple_definitions import LIMIT  # noqa: E402
_out.append(sys.stdout)
_out.append(sys.stdout)
from validate_ipa import exceptions, problems as ipa_problems  # noqa: E402
_out.append(sys.stdout)
from validate_option_difficulty import problem as too_easy  # noqa: E402
_out.append(sys.stdout)
from validate_option_pos import problems as pos_problems  # noqa: E402

sys.stdout.reconfigure(encoding="utf-8")
PAIRS = {1: [(0, 1)], 2: [(0, 1), (1, 2)], 3: [(1, 2), (2, 3)], 4: [(2, 3), (3, 4)], 5: [(3, 4)]}
MAX_CONFLICTS = 17          # меньше 7 возможных вариантов — слову не место в этом наборе
STOP = {"the", "and", "that", "for", "with", "off", "out", "one", "not", "from", "into", "over", "down"}
FIELDS = ["original", "transliteration", "translation", "definition", "definitionNative", "example", "exampleNative", "pos", "group"]


def rd(p):
    return json.loads(Path(p).read_text(encoding="utf-8"))


def wr(p, o):
    Path(p).parent.mkdir(parents=True, exist_ok=True)
    Path(p).write_text(json.dumps(o, ensure_ascii=False, indent=1), encoding="utf-8")


def ipa_of(text, wid):
    pat = rf"\bid\s*=\s*{wid}\s*,"
    if not re.search(pat, text):  # слова набора лежат не в том файле, где объявлен сам набор
        text = next(t for t in (f.read_text(encoding="utf-8") for f in ROOT.glob("WordData*.kt")) if re.search(pat, t))
    i = re.search(pat, text).start()
    j = text.find("WordEntity(", i)
    m = re.search(r'\btransliteration = "([^"]*)"', text[i:j if j > 0 else None])
    return m and m[1]


class Batch:
    def __init__(self, name):
        self.d = HERE / "_work" / name
        self.rows = G.load()
        self.sets, self.words = {}, defaultdict(list)
        for f in sorted(ROOT.glob("WordDataEnglish*.kt")):
            for s in parse_sets(f):
                self.sets[s["id"]] = dict(s, file=f)
            for w in parse_words(f):
                self.words[w["setId"]].append(w)
        if not self.sets:
            sys.exit("не прочитано ни одного набора — разбор сломан")
        self.groups = rd(self.d / "groups.json") if (self.d / "groups.json").exists() else {}

    @property
    def all(self):
        return [s for g in self.groups.values() for s in g]

    def by_id(self):
        # состав ДО правок: после build данные уже новые, а планы ссылаются на старые id
        return {int(k): v for k, v in rd(self.d / "before.json").items()}

    def rr(self, w):
        r = G.find(self.rows, w["original"], w["translation"])
        return G.RARITY.index(r["rarity"]) if r else None

    def plan(self, g):
        return rd(self.d / f"plan_{g}.json")

    def resolve(self, w, ow):
        return ow[w] if isinstance(w, int) else dict(original=w["word"], translation=w["translation"], pos=w["pos"])


def init(b, args):
    b.groups = {g: [int(x) for x in ids.split(",")] for g, ids in (a.split("=") for a in args)}
    assert len(set(b.all)) == len(b.all), "набор указан дважды"
    wr(b.d / "groups.json", b.groups)
    before = {}
    for g, ids in b.groups.items():
        out = []
        for s in ids:
            i = b.sets[s]
            text = i["file"].read_text(encoding="utf-8")
            out.append(f'## set {s} | topic «{i["topic"]}» | level {i["level"]} | {i["description"]}')
            for w in b.words[s]:
                before[w["id"]] = dict(w, transliteration=ipa_of(text, w["id"]))
                r = b.rr(w)
                out.append("\t".join([str(w["id"]), w["original"], w["pos"] or "", w["translation"], G.RARITY[r] if r is not None else "?"]))
        (b.d / f"in_{g}.tsv").write_text("\n".join(out) + "\n", encoding="utf-8")
    wr(b.d / "before.json", before)
    other = defaultdict(list)
    for i, s in b.sets.items():
        if i not in b.all:
            other[s["topic"]] += [w["original"] for w in b.words[i]]
    wr(b.d / "other_topics.json", other)
    (b.d / "topics.txt").write_text("".join(
        t + ": " + "; ".join(f'{i} L{s["level"]} {s["description"]}' for i, s in sorted(b.sets.items()) if s["topic"] == t) + "\n"
        for t in sorted({s["topic"] for s in b.sets.values()})), encoding="utf-8")
    gaps = [subprocess.run([sys.executable, str(V / "rarity/gaps.py"), lv], capture_output=True).stdout.decode("utf-8") for lv in ("A1", "A2", "B1")]
    (b.d / "missing_words.txt").write_text("\n".join(gaps), encoding="utf-8")
    print(f"наборов {len(b.all)} → {b.d}")


def plan_errors(b, g):
    p, ow, other = b.plan(g), b.by_id(), rd(b.d / "other_topics.json")
    ids = {i for i in ow if i // 100 in b.groups[g]}
    err, use, by_topic, desc = [], Counter(), defaultdict(list), Counter()
    topics = {s["topic"] for s in b.sets.values()}
    if sorted(s["id"] for s in p["sets"]) != sorted(b.groups[g]):
        err.append(f"set ids must be exactly {sorted(b.groups[g])}")
    for i, s in b.sets.items():
        if i not in b.all:
            desc[s["topic"], s["description"]] += 1
    mine = {(s["topic"], s["description"]) for s in p["sets"]}
    for s in p["sets"]:
        n, rar, seen, trs = s["id"], [], set(), Counter()
        desc[s["topic"], s["description"]] += 1
        if s["topic"] not in topics:
            err.append(f"{n}: unknown topic {s['topic']}")
        if len(s["words"]) != 25:
            err.append(f"{n}: {len(s['words'])} words")
        for w in s["words"]:
            if isinstance(w, int):
                if w not in ids:
                    err.append(f"{n}: id {w} not in this group")
                    continue
                use[w] += 1
            q = b.resolve(w, ow)
            r = b.rr(q)
            if r is None and not isinstance(w, int):
                r = G.RARITY.index(w["expect"])
            o = q["original"].lower()
            if scan(q["original"]) and not isinstance(w, int):
                err.append(f"{n}: British {o}")
            if o in seen:
                err.append(f"{n}: twice {o}")
            seen.add(o)
            trs[q["translation"].lower()] += 1
            by_topic[s["topic"]].append(o)
            if r is not None:
                rar.append((r, o))
        rs = {r for r, _ in rar}
        if not any(rs <= set(x) for x in PAIRS[s["level"]]):
            err.append(f"{n} level {s['level']}: rarities " + str({G.RARITY[k]: [o for r, o in rar if r == k][:8] for k in sorted(rs)}))
        err += [f"{n}: same translation twice: {t}" for t, c in trs.items() if c > 1]
    err += [f"description not unique in topic {t}: {d}" for (t, d), c in desc.items() if c > 1 and (t, d) in mine]
    dropped = {d["id"] for d in p.get("dropped", [])}
    err += [f"id {i} {ow[i]['original']}: used {use[i]}, dropped {i in dropped}" for i in sorted(ids) if use[i] + (i in dropped) != 1]
    for t, l in by_topic.items():
        err += [f"topic {t}: {o} twice" for o, c in Counter(l).items() if c > 1]
        err += [f"topic {t}: {o} is already in another set of this topic" for o in sorted(set(l) & {x.lower() for x in other.get(t, [])})]
    return err


def rate(b):
    """Слепой список: новые слова + запас + спорные метки вперемешку (спорные — отдельной папкой после оценки)."""
    ow, items, doubt = b.by_id(), {}, {}
    for g in b.groups:
        p = b.plan(g)
        for w in [w for s in p["sets"] for w in s["words"] if not isinstance(w, int)] + p.get("reserve", []):
            r = G.find(b.rows, w["word"], w["translation"])
            if r and r["translation"] != w["translation"]:
                print(f'проверь, то ли это значение: {w["word"]} «{w["translation"]}» ~ в списке «{r["translation"]}» {r["rarity"]}')
            if not r:
                items[w["word"].lower(), w["translation"]] = (w["word"], w["pos"], w["translation"])
        for d in p.get("doubts", []):
            w = ow[d["id"]]
            doubt[w["original"]] = (w["original"], w["pos"] or "", w["translation"])
    rows = [*items.values(), *doubt.values()]
    random.Random(len(rows)).shuffle(rows)
    d = V / "rarity" / "_work" / b.d.name
    d.mkdir(parents=True, exist_ok=True)
    (d / "in.tsv").write_text("".join(f"{i}\t{w}\t{p}\t{t}\n" for i, (w, p, t) in enumerate(rows, 1)), encoding="utf-8")
    print(f"на оценку {len(rows)}, из них спорных {len(doubt)} → {d / 'in.tsv'}\nдальше: workflows/rate.js → rate.py merge {b.d.name}")


def compose(b, write):
    ow, bad, sets = b.by_id(), 0, []
    for g in b.groups:
        for s in b.plan(g)["sets"]:
            full = [(b.resolve(w, ow), w) for w in s["words"]]
            rs = Counter(b.rr(q) for q, _ in full)
            if not any(set(rs) <= set(x) for x in PAIRS[s["level"]]):
                bad += 1
                best = max(PAIRS[s["level"]], key=lambda x: sum(rs[i] for i in x))
                print(f'{s["id"]} L{s["level"]}: не подходят для {[G.RARITY[i] for i in best]}:', [(q["original"], b.rr(q)) for q, _ in full if b.rr(q) not in best])
            sets.append((s, full))
    print("наборов с неподходящей редкостью:", bad)
    if bad or not write:
        return bad
    ref = wikt.fetch([q["original"] for _, full in sets for q, _ in full])
    for s, full in sets:
        out = []
        for n, (q, w) in enumerate(full, 1):
            o = dict(n=n, original=q["original"], rarity=G.RARITY[b.rr(q)], pos=q["pos"], translation=q["translation"])
            if isinstance(w, int):
                o["existing"] = {k: q.get(k) for k in ("transliteration", "definition", "definitionNative", "example", "exampleNative")}
                o["existing"]["distractors"] = q["fillInBlankDistractors"]
            else:
                o["new"] = True
            k = ref.get(q["original"]) or {}
            o["ref"] = dict(cmu=cmu.refs(q["original"]) or "not listed", defs={a: x[:5] for a, x in k.get("defs", {}).items()}, ru=[x for x in k.get("ru", []) if x[1]][:6])
            out.append(o)
        wr(b.d / "w" / str(s["id"]) / "in.json", dict(set=s["id"], topic=s["topic"], level=s["level"], description=s["description"], words=out))
    print("входы авторам →", b.d / "w")
    return 0


def stems(t):
    return {x[:max(4, len(x) - 2)] for x in re.findall(r"[а-я]+", re.sub(r"\([^)]*\)", " ", t.lower().replace("ё", "е"))) if len(x) >= 4}


def text_errors(b, sid):
    d, exc = b.d / "w" / str(sid), exceptions()
    src, words, err = {w["n"]: w for w in rd(d / "in.json")["words"]}, rd(d / "out.json"), []
    if [o["n"] for o in words] != list(range(1, 26)):
        return ["n must be 1..25 in order"]
    conf = {o["n"]: set(o["conflicts"]) & set(src) for o in words}
    for x in list(conf):
        for y in list(conf[x]):
            conf[y].add(x)
    for o in words:
        w, n, r = o["original"], o["n"], src[o["n"]]["rarity"]
        say = lambda m: err.append(f"{n} {w}: {m}")
        for k in FIELDS:
            if not str(o.get(k) or "").strip():
                say(f"empty {k}")
        if w.lower() != src[n]["original"].lower() and not scan(src[n]["original"]):
            say(f'headword changed from {src[n]["original"]}')
        if len(o["definition"]) > 90 or len(o["definition"].split()) > 16:
            say("definition too long")
        if len(o["definitionNative"]) > 90:
            say(f'definitionNative too long ({len(o["definitionNative"])})')
        if len(o["example"]) > 90 or len(o["example"].split()) > 14:
            say("example too long")
        if len(re.findall(r"(?<![A-Za-z])" + re.escape(w) + r"(?![A-Za-z])", o["example"])) != 1 or o["example"].lower().count(w.lower()) != 1:
            say("example must contain the headword exactly once in the same form (also not inside another word)")
        if not re.search(r"(?<![A-Za-z])" + re.escape(w) + r"(?![A-Za-z])", o["exampleNative"], re.I):
            say("exampleNative must contain the English headword")
        for p in re.findall("[a-z]+", w.lower()):
            if p not in STOP and len(p) > 2 and re.search(r"\b" + re.escape(p[:-1] if len(p) > 4 and p[-1] in "esy" else p), o["definition"].lower()):
                say(f"definition contains the root of the answer: {p}")
            if len(p) > 3 and p in o["definitionNative"].lower():
                say("definitionNative contains the English word")
        ru = o["definitionNative"].lower().replace("ё", "е")
        # вместе со скобками: пояснение тоже видно в ответе
        for s in stems(o["translation"].replace("(", " ").replace(")", " ")):
            if re.search(r"(?<![а-я])" + s, ru):
                say(f"definitionNative contains a word of the translation (notes in brackets count too): {s}")
        if "/" in o["translation"]:
            say("slash in translation")
        for k in ("original", "definition", "example"):
            for x in scan(o[k]):
                say(f"British {k}: {x}")
        ds, low = o["distractors"], {x.lower() for x in o["distractors"]}
        for x in ds:
            for y in scan(x):
                say(f"British option {y}")
            if re.search(r"(?<![A-Za-z])" + re.escape(x) + r"(?![A-Za-z])", o["example"], re.I):
                say(f"option already in the sentence: {x}")
        if p := too_easy(b.rows, r, ds):
            say("answer can be guessed by elimination, at least 2/3 of the options must be hard words: " + p.split(": ")[-1])
        for x, k in pos_problems(o["pos"], ds):
            if k != "нет в списке":   # незнакомые слова дописывает основная сессия: validate_option_pos.py fetch
                say(f"option {x} is a {k}, the answer is a {o['pos']}: options must be the same part of speech")
        if len(low) != len(ds) or len(ds) < 14 or w.lower() in low:
            say(f"distractors: need 15 different, got {len(ds)}")
        m = re.search(r"\b(a|an)\s+" + re.escape(w) + r"\b", o["example"], re.I)
        for x in ds if m else []:
            v = bool(re.match(r"[aeiou]|hour|honest|heir", x.lower())) and not re.match(r"u[nr]i|use|usu|uten|ukul|eu|one|once", x.lower())
            if v != (m[1].lower() == "an"):
                say(f"option {x} clashes with article {m[1]}")
        for k, top, lim in LIMIT.get(r, ()):
            h = hard_words(o[k], w, top)
            if len(h) > lim:
                say(f"{k} has words above {top}, more than allowed (max {lim}): {h}")
        for p in ipa_problems(w, o["transliteration"], exc):
            say(f"transliteration: {p}")
        if len(conf[n]) > MAX_CONFLICTS:
            say(f"conflicts with {len(conf[n])} set-mates, fewer than 7 wrong options are left: the word does not belong in this set")
        for q in words:
            if q["n"] == n:
                continue
            if q["n"] in conf[n]:
                if q["original"].lower() in low:
                    say(f'option {q["original"]} is also in conflicts')
            elif len(stems(q["translation"])) == 1 and any(len(x) > 4 and re.search(r"(?<![а-я])" + x, ru) for x in stems(q["translation"])):
                say(f'definitionNative names set-mate {q["original"]} ({q["translation"]}): reword or add a conflict')
    for k in ("translation", "definition", "definitionNative"):
        err += [f"same {k} twice: {t}" for t, c in Counter(o[k].lower() for o in words).items() if c > 1]
    g = len({o["group"] for o in words})
    if not 3 <= g <= 8:
        err.append(f"{g} groups, need 3-8")
    return err


def build(b, ids):
    from edit_words import Data, close
    from merge_apply import kstr
    data, new = Data(), {}
    slots = defaultdict(list)
    for i, *_, block in data.blocks():
        if re.search(rf"\bsetId = {i // 100}\b", block):   # карточки достижений (setId = 0) стоят в чужом блоке номеров
            slots[i // 100].append(i)
    for s in ids:
        src, words, sl = rd(b.d / "w" / str(s) / "in.json"), rd(b.d / "w" / str(s) / "out.json"), sorted(slots[s])
        assert len(sl) == 25 == len(words), (s, len(sl), len(words))
        conf = defaultdict(set)
        for o in words:
            for c in o["conflicts"]:
                conf[o["n"]].add(c)
                conf[c].add(o["n"])
        for o, q in zip(words, src["words"]):
            n = o["n"]
            t = [f'WordEntity(id = {sl[n - 1]}, setId = {s}, languagePair = "en-ru", rarity = "{q["rarity"]}",',
                 f'            original = {kstr(o["original"])}, transliteration = {kstr(cmu.clean(o["transliteration"]))}, translation = {kstr(o["translation"])},']
            t += [f"            {k} = {kstr(o[k])}," for k in ("definition", "definitionNative", "example", "exampleNative")]
            t.append(f'            pos = {kstr(o["pos"])}, semanticGroup = {kstr(o["group"])},')
            if conf[n]:
                t.append("            quizConflicts = listOf(" + ", ".join(f"{sl[c - 1]}L" for c in sorted(conf[n])) + "),")
            t.append("            fillInBlankDistractors = listOf(" + ", ".join(kstr(x) for x in o["distractors"]) + "))")
            new[sl[n - 1]] = "\n".join(t)
            r = G.find(b.rows, o["original"], o["translation"])
            if not r or r["rarity"] != q["rarity"]:   # автор уточнил перевод — значение то же, запись нужна под новым переводом
                old = G.find(b.rows, q["original"], q["translation"])
                b.rows[o["original"].lower()].append(dict(old, word=o["original"], translation=o["translation"]))
                print(f'{s} {o["original"]}: в список добавлен перевод «{o["translation"]}» ({old["rarity"]}, было «{q["translation"]}»)')
        hits = 0
        for p, t in data.text.items():
            for m in re.finditer(r"WordSetEntity\(", t):
                e = close(t, m.start() + 13)
                h = t[m.start():e]
                if not re.search(rf"\bid = {s},", h):
                    continue
                for k, v in (("name", kstr(src["topic"])), ("topic", kstr(src["topic"])), ("description", kstr(src["description"])), ("level", str(src["level"]))):
                    h, c = re.subn(rf'\b{k} = (?:"(?:[^"\\]|\\.)*"|\d+)', lambda _: f"{k} = {v}", h)
                    assert c == 1, (s, k, c)
                data.text[p] = t[:m.start()] + h + t[e:]
                hits += 1
                break
        assert hits == 1, (s, "заголовок набора", hits)
    data.replace(new)
    data.save()
    G.save(b.rows)
    print("слов записано:", len(new))


def audit(b, ids):
    subprocess.run([sys.executable, "audit_dump.py", "--applied", *map(str, ids)], cwd=V / "quiz_review", check=True, stdout=subprocess.DEVNULL)
    ref = wikt.fetch([w["original"] for s in ids for w in load_set(s)])
    for s in ids:
        text, out = b.sets[s]["file"].read_text(encoding="utf-8"), []
        for w in load_set(s):
            k = ref.get(w["original"]) or {}
            out.append(dict(id=w["id"], word=w["original"], pos=w["pos"], ipa=ipa_of(text, w["id"]),
                            **{f: w[f] for f in ("translation", "definition", "definitionNative", "example", "exampleNative")},
                            wiktionary=dict(ipa=k.get("ipa", [])[:4], defs=k.get("defs", {}), ru=[x for x in k.get("ru", []) if x[1]][:12])))
        d = set_dir(s)
        (d / "lex_in.json").write_text(json.dumps(out, ensure_ascii=False, indent=0), encoding="utf-8")
        for f in ("audit", "lex", "recheck", "judge_recheck", "fib_blind", "judge_fib", "pairs_blind", "judge_pairs"):
            (d / f"{f}.json").unlink(missing_ok=True)
    print("готово: workflows/audit.js, наборы", ids)


def main():
    if len(sys.argv) < 3:
        sys.exit(__doc__)
    cmd, b, args = sys.argv[1], Batch(sys.argv[2]), sys.argv[3:]
    if cmd == "init":
        init(b, args)
    elif cmd == "plan":
        e = plan_errors(b, args[0])
        print(f"{len(e)} errors")
        print("\n".join(e[:80]))
        sys.exit(bool(e))
    elif cmd == "rate":
        rate(b)
    elif cmd == "compose":
        sys.exit(bool(compose(b, "write" in args)))
    elif cmd == "check":
        total = 0
        for s in args:
            e = text_errors(b, int(s))
            total += len(e)
            print(f"set {s}: {len(e)} problems" + "".join("\n  " + x for x in e))
        sys.exit(bool(total))
    elif cmd == "build":
        build(b, [int(x) for x in args] or b.all)
    elif cmd == "audit":
        audit(b, [int(x) for x in args] or b.all)
    else:
        sys.exit(__doc__)


if __name__ == "__main__":
    main()
