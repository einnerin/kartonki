#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""legacy_sets.txt может только сокращаться: вернуть набор в «старые», чтобы обойти строгие проверки, нельзя."""
import re
import subprocess
import sys

sys.stdout.reconfigure(encoding="utf-8")
P = "scripts/validate/rarity/legacy_sets.txt"


def ids(ref):
    r = subprocess.run(["git", "show", f"{ref}:{P}"], capture_output=True)
    return None if r.returncode else set(re.findall(r"^\d+", r.stdout.decode("utf-8"), re.M))


old, new = ids("HEAD"), ids("")
if old is not None and (new is None or new - old):
    print(f"❌ в {P} добавлены наборы {sorted(new - old, key=int) if new else '(файл удалён)'} — список только сокращается")
    sys.exit(1)
