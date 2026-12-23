"""
Record that a set's FILL_IN_BLANK WHITELIST (fillInBlankDistractors) was verified
for its current examples — clears validate_fillinblank_exclusions_fresh for the set.

Run ONLY after the whitelist pipeline for the set (generator + blind judge + review,
see docs/claude/fill-in-blank-pipeline.md). If an example changes later, the hash no
longer matches and the pre-commit hook blocks until the whitelist is re-verified.

Usage: python scripts/validate/record_fib_whitelist.py <setId> [<setId> ...]
"""
import json
import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).parent))
from _parser import words_for_set_id  # noqa: E402
from generate_fill_in_blank_exclusions import compute_set_hash, load_pipeline_hashes, HASH_FILE  # noqa: E402


def main(ids):
    hashes = load_pipeline_hashes()
    for sid in ids:
        words = words_for_set_id(sid)
        if not words:
            sys.exit(f"setId={sid}: no words")
        hashes[str(sid)] = compute_set_hash(words)
        print(f"setId={sid}: recorded {hashes[str(sid)][:12]}…")
    HASH_FILE.write_text(json.dumps(hashes, indent=2, sort_keys=True) + "\n", encoding="utf-8")


if __name__ == "__main__":
    if len(sys.argv) < 2:
        sys.exit(__doc__)
    main([int(a) for a in sys.argv[1:]])
