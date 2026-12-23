"""Shared helpers for the per-set quiz review pipeline (see docs/claude/quiz-review-pipeline.md)."""
import hashlib
import json
import os
import random
import re
import sys
from pathlib import Path

HERE = Path(__file__).resolve().parent
REPO = HERE.parent.parent.parent
os.environ.setdefault("KARTONKI_DATA_DIR", str(REPO / "app/src/main/java/com/example/kartonki/data"))
sys.path.insert(0, str(HERE.parent))
from _parser import words_for_set_id, find_file_for_set_id, parse_blocks, extract_field  # noqa: E402,F401

# Work files (agent inputs/outputs) — outside the repo by default.
WORK = Path(os.environ.get("KARTONKI_QR_WORK", str(HERE / "_work")))
FIELDS = ["original", "translation", "definition", "definitionNative", "example", "exampleNative"]


def set_dir(set_id: int) -> Path:
    d = WORK / str(set_id)
    d.mkdir(parents=True, exist_ok=True)
    return d


def unescape(s):
    return None if s is None else s.replace('\\"', '"').replace("\\$", "$").replace("\\\\", "\\")


def load_set(set_id: int):
    words = words_for_set_id(set_id)
    for w in words:
        for f in FIELDS:
            w[f] = unescape(w.get(f))
    return words


def review_hash(words) -> str:
    """Everything a quiz can show or depends on. Any change after review → stale."""
    rows = sorted(
        (w["id"], w["original"], w["translation"], w.get("definition") or "",
         w.get("definitionNative") or "", w.get("example") or "",
         "|".join(w.get("fillInBlankDistractors") or []),
         ",".join(str(x) for x in sorted(w.get("quizConflicts") or [])))
        for w in words)
    return hashlib.sha256(json.dumps(rows, ensure_ascii=False).encode("utf-8")).hexdigest()


def blank(sentence: str, original: str):
    pat = re.compile(r"(?<![^\W\d_])" + re.escape(original) + r"(?![^\W\d_])", re.I)
    ms = list(pat.finditer(sentence))
    if len(ms) != 1:
        return None
    if len(original.strip()) >= 4 and len(re.findall(re.escape(original.strip()), sentence, re.I)) > 1:
        return None
    m = ms[0]
    return sentence[:m.start()] + "_____" + sentence[m.end():]


def dump(path: Path, obj):
    path.write_text(json.dumps(obj, ensure_ascii=False, indent=1), encoding="utf-8")


def load(path: Path):
    return json.loads(path.read_text(encoding="utf-8"))


def shuffled(xs, seed):
    xs = list(xs)
    random.Random(seed).shuffle(xs)
    return xs
