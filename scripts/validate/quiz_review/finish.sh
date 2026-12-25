#!/usr/bin/env bash
# finish.sh "<setId ...>" "<тема коммита>" — отметка → проверки → сборка и тесты → коммит → push.
# Останавливается на первой ошибке. Новые файлы и WordRegistry.kt добавить в git заранее.
set -eo pipefail
export PYTHONUTF8=1 PYTHONIOENCODING=utf-8 JAVA_HOME="${JAVA_HOME:-C:/Program Files/Android/Android Studio/jbr}"
cd "$(git rev-parse --show-toplevel)"
D=app/src/main/java/com/example/kartonki/data
if grep -nE '",,' $D/WordDataEnglish*.kt; then echo "двойная запятая"; exit 1; fi
if git diff --quiet HEAD -- $D/WordDataVersion.kt; then echo "WordDataVersion не поднят"; exit 1; fi
if NEW=$(git ls-files --others --exclude-standard -- $D | grep .); then echo "не добавлены в git: $NEW"; exit 1; fi
(cd scripts/validate/quiz_review
 L=$(python lures.py $1); echo "$L"; echo "$L" | grep -q "^0 finding" || { echo "сначала исправить"; exit 1; }
 python record.py $1)
python scripts/validate/validate_fast.py $1
python scripts/validate/validate_preset_decks.py | tail -1
python scripts/validate/check_whole_base.py
# расхождения редкости видны только по staged-файлам; лучше узнать до сборки
git diff --name-only HEAD -- $D | xargs git add
python scripts/validate/find_real_dupes.py > scripts/validate/quiz_review/_work/dupes.log 2>&1 || { grep -A30 '=== 10' scripts/validate/quiz_review/_work/dupes.log; exit 1; }
LOG=scripts/validate/quiz_review/_work/build.log
./gradlew assembleDebug testDebugUnitTest --console=plain > $LOG 2>&1 || { grep -E '^e:|FAILED|BUILD' $LOG; exit 1; }
echo "сборка и тесты OK"
git diff --name-only HEAD -- $D | xargs git add
git add scripts/validate/pos scripts/validate/ipa/exceptions.tsv scripts/validate/pipeline_hashes.json scripts/validate/rarity/registry.tsv scripts/validate/rarity/legacy_sets.txt
git diff --cached --name-only
git commit -qm "$2

Co-Authored-By: Claude Opus 5.6 <noreply@anthropic.com>"
git push origin main 2>&1 | tail -1
git log --oneline -1
