"""Механические правки WordData*.kt при доведении наборов до стандарта.

  edit_words.py americanize <setId>...   британские формы → американские во всех английских полях
  edit_words.py move <plan.json>         перестановка слов между наборами
     plan: {"<новый id>": {"from": <старый id>, "group": "<semanticGroup>"}} — цикл/перестановка: каждый
     освобождённый id должен быть кем-то занят. quizConflicts переезжают только для пар в одном наборе.
  edit_words.py rarity <setId>...        проставить редкость из единого списка (потом проверить разброс!)
  edit_words.py ipa <setId>...           единый стиль транскрипции (без ː, ʌ/ɜr под ударением)
После правок: recheck.py make → судья → merge; аудит; record.py."""
import json
import re
import sys
from pathlib import Path

sys.path[:0] = [str(Path(__file__).resolve().parent.parent), str(Path(__file__).resolve().parent.parent / "rarity")]
from common import load_set  # noqa: E402
from _parser import ROOT  # noqa: E402

STR = r'"(?:[^"\\]|\\.)*"'


def close(s, i):
    d, q = 0, False
    while True:
        c = s[i]
        if q:
            if c == "\\":
                i += 1
            elif c == '"':
                q = False
        elif c == '"':
            q = True
        elif c == "(":
            d += 1
        elif c == ")":
            d -= 1
            if d == 0:
                return i + 1
        i += 1


class Data:
    def __init__(self):
        self.text = {p: open(p, encoding="utf-8", newline="").read() for p in sorted(ROOT.glob("WordDataEnglish*.kt"))}
        self.orig = dict(self.text)

    def blocks(self):
        for p, s in self.text.items():
            for m in re.finditer(r"\bWordEntity\(\s*id = (\d+),", s):
                e = close(s, m.start() + 10)
                yield int(m[1]), p, m.start(), e, s[m.start():e]

    def replace(self, new):
        """new: {id: block}"""
        todo = sorted(((p, a, e, i) for i, p, a, e, _ in self.blocks() if i in new), key=lambda x: -x[1])
        assert {t[3] for t in todo} == set(new), "id не найден"
        for p, a, e, i in todo:
            nl = "\r\n" if "\r\n" in self.orig[p] else "\n"
            self.text[p] = self.text[p][:a] + new[i].replace("\r\n", "\n").replace("\n", nl) + self.text[p][e:]

    def save(self):
        for p, s in self.text.items():
            if s != self.orig[p]:
                open(p, "w", encoding="utf-8", newline="").write(s)
                print("записан", p.name)


def main(mode, args):
    data = Data()
    cur = {i: b for i, *_, b in data.blocks()}
    new = {}
    if mode == "americanize":
        from validate_american_english import american, scan
        phrases = lambda t: [(k, v) for k, v in scan(t) if " " in k]

        def fix(t):
            for k, v in phrases(t):
                t = re.sub(rf"\b{k}", v, t)

            def one(m):
                a = american(m[0])
                return m[0] if not a else a.split("/")[0].capitalize() if m[0][0].isupper() else a.split("/")[0]
            return re.sub(r"[A-Za-z]+", one, t)
        for sid in map(int, args):
            for w in load_set(sid):
                b = o = cur[w["id"]]
                b = re.sub(rf"\b(original|definition|example) = ({STR})", lambda m: f"{m[1]} = {fix(m[2])}", b)
                b = re.sub(rf"\bexampleNative = ({STR})", lambda m: m[0].replace(w["original"], fix(w["original"])), b)
                b = re.sub(rf"\bfillInBlankDistractors = listOf\(((?:{STR}|[^()\"])*)\)",
                           lambda m: "fillInBlankDistractors = listOf(" + ", ".join(dict.fromkeys(fix(x) for x in re.findall(STR, m[1]))) + ")", b)
                if b != o:
                    new[w["id"]] = b
                    for f in ("original", "definition", "example"):
                        for k, v in scan(w[f]):
                            print(f'{w["id"]} {w["original"]} {f}: {k} → {v}')
    elif mode == "rarity":
        import registry as G
        rows = G.load()
        for sid in map(int, args):
            for w in load_set(sid):
                r = G.find(rows, w["original"], w["translation"])
                if r and r["rarity"] != w["rarity"]:
                    new[w["id"]] = re.sub(r'\brarity = "\w+"', f'rarity = "{r["rarity"]}"', cur[w["id"]], count=1)
                    print(w["id"], w["original"], w["rarity"], "→", r["rarity"])
    elif mode == "ipa":
        sys.path.insert(0, str(Path(__file__).resolve().parent.parent / "ipa"))
        import cmu
        for i, b in cur.items():
            if str(i // 100) in args:
                b2 = re.sub(r'\btransliteration = "([^"]*)"', lambda m: f'transliteration = "{cmu.clean(m[1])}"', b, count=1)
                if b2 != b:
                    new[i] = b2
    elif mode == "move":
        plan = {int(k): v for k, v in json.load(open(args[0], encoding="utf-8")).items()}
        nid = {v["from"]: k for k, v in plan.items()}
        assert set(nid) == set(plan), f"не перестановка: {set(nid) ^ set(plan)}"
        where = lambda i: nid.get(i, i)
        touched = {i // 100 for i in plan}
        for i, b in cur.items():
            if i // 100 not in touched:
                continue
            j = where(i)

            def remap(m):
                ids = [where(int(x)) for x in re.findall(r"(\d+)L", m[3])]
                keep = [x for x in ids if x // 100 == j // 100]
                return f"{m[1]}{m[2]} = listOf({', '.join(f'{x}L' for x in keep)})" if keep else ""
            b2 = re.sub(r"(,\s*)(quizConflicts|fillInBlankExclusions) = listOf\(([^)]*)\)", remap, b)
            if i in nid:
                b2 = re.sub(r"\bid = \d+", f"id = {j}", b2, count=1)
                b2 = re.sub(r"\bsetId = \d+", f"setId = {j // 100}", b2, count=1)
                b2 = re.sub(r'\bsemanticGroup = "[^"]*"', f'semanticGroup = "{plan[j]["group"]}"', b2, count=1)
            if b2 != cur[j]:
                new[j] = b2
    else:
        sys.exit(__doc__)
    data.replace(new)
    data.save()
    print(f"изменено слов: {len(new)}")


if __name__ == "__main__":
    main(sys.argv[1], sys.argv[2:])
