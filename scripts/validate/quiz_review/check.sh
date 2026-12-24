#!/usr/bin/env bash
# check.sh <setId>... — все механические проверки наборов одной командой (ничего не меняет)
export PYTHONIOENCODING=utf-8 PYTHONUTF8=1
cd "$(git rev-parse --show-toplevel)" || exit 1
FAIL=0
for v in rarity_registry simple_definitions american_english; do
  for s in "$@"; do python scripts/validate/validate_$v.py "$s" | grep -v '^✅'; done
done
(cd scripts/validate/quiz_review; python lures.py "$@"; python template_dupes.py "$@")
python scripts/validate/validate_fast.py "$@" || FAIL=1
python scripts/validate/find_real_dupes.py > /tmp/kartonki-dupes.log 2>&1 || { tail -30 /tmp/kartonki-dupes.log; FAIL=1; }
python scripts/validate/validate_preset_decks.py | tail -5
exit $FAIL
