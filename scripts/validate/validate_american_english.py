#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""Ориентир — американский английский (решение 2026-12-24): colour → color, lorry → truck.

Проверяет original, definition, example, fillInBlankDistractors. Строгие наборы — блок, старые пропускаются.
"""
import io
import re
import sys
from pathlib import Path

sys.stdout = io.TextIOWrapper(sys.stdout.buffer, encoding="utf-8", errors="replace")
sys.path[:0] = [str(Path(__file__).parent), str(Path(__file__).parent / "rarity")]
from _parser import words_for_set_id  # noqa: E402
import registry as G  # noqa: E402

OUR = "arbour ardour armour behaviour candour clamour colour endeavour favour fervour flavour glamour harbour honour humour labour neighbour odour parlour rancour rigour rumour saviour savour splendour tumour valour vapour vigour".split()
SPELL = {
    "centre": "center", "theatre": "theater", "metre": "meter", "litre": "liter", "fibre": "fiber", "calibre": "caliber",
    "sombre": "somber", "spectre": "specter", "lustre": "luster", "meagre": "meager", "manoeuvre": "maneuver", "sabre": "saber",
    "grey": "gray", "programme": "program", "cheque": "check", "tyre": "tire", "kerb": "curb", "plough": "plow", "draught": "draft",
    "downdraught": "downdraft", "updraught": "updraft", "pyjamas": "pajamas", "pyjama": "pajama", "cosy": "cozy", "mould": "mold",
    "moult": "molt", "smoulder": "smolder", "sceptic": "skeptic", "sceptical": "skeptical", "scepticism": "skepticism",
    "defence": "defense", "offence": "offense", "licence": "license", "pretence": "pretense", "catalogue": "catalog",
    "aluminium": "aluminum", "aeroplane": "airplane", "moustache": "mustache", "jewellery": "jewelry", "storey": "story",
    "fulfil": "fulfill", "enrol": "enroll", "skilful": "skillful", "wilful": "willful", "instalment": "installment", "tonne": "ton",
    "encyclopaedia": "encyclopedia", "anaemia": "anemia", "anaesthetic": "anesthetic", "foetus": "fetus", "oestrogen": "estrogen",
    "paediatric": "pediatric", "paediatrician": "pediatrician", "haemorrhage": "hemorrhage", "diarrhoea": "diarrhea",
    "orthopaedic": "orthopedic", "archaeology": "archeology/archaeology", "mum": "mom", "mummy": "mommy", "maths": "math",
    "practise": "practice", "practises": "practices", "practised": "practiced", "practising": "practicing", "centred": "centered", "storeys": "stories", "moustached": "mustached", "tranquilliser": "tranquilizer", "licences": "licenses", "tonnes": "tons", "analyse": "analyze", "paralyse": "paralyze", "catalyse": "catalyze", "whilst": "while",
    "lorry": "truck", "petrol": "gas", "queue": "line", "nappy": "diaper", "dustbin": "trash can", "motorway": "highway",
    "flatmate": "roommate", "postcode": "zip code", "aubergine": "eggplant", "courgette": "zucchini", "grandad": "grandpa",
    "windscreen": "windshield", "holdall": "duffel bag", "plaster cast": "cast", "car park": "parking lot", "washing-up": "dishes",
    "zebra crossing": "crosswalk", "chemist's": "drugstore", "jacket potato": "baked potato",
    "jumper": "sweater", "pavement": "sidewalk", "on holiday": "on vacation", "cotton wool": "cotton", "snowplough": "snowplow",
    "underground station": "subway station", "candyfloss": "cotton candy", "spanner": "wrench", "tea towel": "dish towel", "fire brigade": "fire department",
}
# допустимо в американском, хотя похоже на британское
OK = {"archaeology", "glamour", "mummy", "queue", "central", "spectral", "programming", "programmer", "programmers", "programmed",
      "analyses", "chemise", "earthrise", "disenfranchise", "unsupervised", "mummies", "queues"}
LL = re.compile(r"^(travel|cancel|model|label|level|signal|fuel|jewel|marvel|quarrel|counsel|channel|tunnel|dial|total|unravel|shovel|swivel|panel|duel|equal|bevel|funnel|snivel|pedal|rival|spiral|initial)l(ed|ing|er|ers|or|ors|ous)$")
ISE_OK = re.compile(r"^(.*(?:[aeou]ise|wise)|rise|arise|sunrise|moonrise|promise|compromise|exercise|surprise|precise|concise|advise|revise|devise|supervise|improvise|televise|advertise|franchise|merchandise|premise|expertise|paradise|disguise|treatise|demise|despise|enterprise|excise|incise|circumcise|comprise|reprise|apprise|surmise|chastise|exorcise|vise|anise|marquise|valise|mortise|imprecise|high-rise|uprise)$")


def american(word):
    """Американская форма или None, если слово и так годится."""
    t = word.lower()
    if t in OK:
        return None
    if t in SPELL:
        return SPELL[t]
    for a in ("s", "d", "ed", "ing", "r", "al"):
        if t.endswith(a) and len(t) > 4:
            for base in (t[:-len(a)], t[:-len(a)] + "e"):
                if base in SPELL and base not in OK and base not in ("licence", "practise", "tonne"):
                    return SPELL[base].rstrip("e") + a if a in ("ed", "ing") else SPELL[base] + a
    for b in OUR:
        if t.startswith(b) and b not in OK or t in ("dis" + b, "mis" + b) or t.startswith(("multi" + b, "un" + b, "dis" + b)) and b not in OK:
            return t.replace("our", "or", 1) if not t.startswith("glam") else None
    if LL.match(t):
        return re.sub(r"ll(?=[eio])", "l", t)
    m = re.match(r"^([a-z]{3,}is)(e|ed|es|er|ers|ing|ation|ations|ational|able)$", t)
    if m and not ISE_OK.match(m[1] + "e"):
        if m[2] in ("er", "ers", "ed", "es", "ing", "e", "able") or m[2].startswith("ation"):
            stem = m[1][:-1]
            if stem in ("improvi", "surmi") or t in ("poiser",):
                return None
            return stem + "z" + m[2]
    return None


def scan(text):
    text = text or ""
    out = [(k, v) for k, v in SPELL.items() if " " in k and re.search(rf"\b{k}s?\b", text.lower())]
    for t in re.findall(r"[A-Za-z]+(?:-[A-Za-z]+)*", text):
        for part in {t, *t.split("-")}:
            a = american(part)
            if a:
                out.append((part, a))
    return out


def validate(set_id, force=False):
    if not force and not G.is_strict(set_id):
        print(f"✅ setId={set_id}: не проверяется (иврит или ещё не доведённый набор)")
        return 0
    bad = []
    for w in words_for_set_id(set_id):
        for f in ("original", "definition", "example"):
            bad += [f'{w["id"]} {w["original"]} {f}: {a} → {b}' for a, b in scan(w[f])]
        bad += [f'{w["id"]} {w["original"]} вариант: {a} → {b}' for d in w["fillInBlankDistractors"] for a, b in scan(d)]
    if bad:
        print(f"❌ setId={set_id}: британские формы ({len(bad)})")
        print("\n".join("    " + b for b in dict.fromkeys(bad)))
        return 1
    print(f"✅ setId={set_id}: американский английский")
    return 0


if __name__ == "__main__":
    sys.exit(validate(int(sys.argv[1]), force="--force" in sys.argv))
