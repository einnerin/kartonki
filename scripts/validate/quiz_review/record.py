"""Step 7: after merge_apply + validators + manual review — record the set as REVIEWED.
Writes `review:<setId>` (hash of everything a quiz shows) and the legacy example hash into
scripts/validate/pipeline_hashes.json. Any later change to the set's words, translations,
definitions, examples, whitelist or conflicts → pre-commit blocks until re-review.
Strict sets (new or brought up to standard) are refused without evidence: blind judge + auditor
must have seen exactly the current data (evidence.py). They also get `audit:<setId>`.
Usage: record.py <setId>..."""
import json
import sys
from common import review_hash, load_set, HERE

from evidence import problems

sys.path[:0] = [str(HERE.parent), str(HERE.parent / "rarity")]
from registry import is_strict  # noqa: E402
from generate_fill_in_blank_exclusions import compute_set_hash, load_pipeline_hashes, HASH_FILE  # noqa: E402
from _parser import words_for_set_id  # noqa: E402

hashes = load_pipeline_hashes()
for sid in map(int, sys.argv[1:]):
    words = load_set(sid)
    if is_strict(sid):
        bad = problems(sid)
        if bad:
            sys.exit("\n".join([f"❌ setId={sid}: проверка не завершена, отметка не поставлена"] + ["    " + b for b in bad]))
        hashes[f"audit:{sid}"] = review_hash(words)
    hashes[f"review:{sid}"] = review_hash(words)
    hashes[str(sid)] = compute_set_hash(words_for_set_id(sid))
    print(f"setId={sid}: reviewed {hashes[f'review:{sid}'][:12]}…")
HASH_FILE.write_text(json.dumps(hashes, indent=2, sort_keys=True) + "\n", encoding="utf-8")
