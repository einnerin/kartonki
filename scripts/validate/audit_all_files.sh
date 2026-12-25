#!/usr/bin/env bash
# Аудит всей базы: все проверки по всем наборам (старые наборы могут не проходить).
cd "$(git rev-parse --show-toplevel)" || exit 1
exec python scripts/validate/validate_fast.py --all
