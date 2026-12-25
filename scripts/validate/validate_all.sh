#!/usr/bin/env bash
# Все проверки одного набора с полным выводом. Список проверок — CHECKS в validate_fast.py.
cd "$(git rev-parse --show-toplevel)" || exit 1
[ $# -ge 1 ] || { echo "Usage: validate_all.sh <setId>…" >&2; exit 2; }
exec python scripts/validate/validate_fast.py --full "$@"
