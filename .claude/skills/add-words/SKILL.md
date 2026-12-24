---
name: add-words
description: Добавить новый тематический набор из 25 слов в Kartonki. Использовать всегда, когда пользователь просит создать новый сет, добавить слова по теме, пополнить базу слов, заменить слова в наборе или довести старый набор до стандарта. Полный цикл — выбор слов, слепая оценка редкости по единому списку, тексты, аудитор, слепой судья, проверки, сборка, коммит.
---

# Добавление набора слов

Порядок ниже обеспечен проверками: пропущенный шаг не даст закоммитить набор. **Обходить их нельзя** (`--no-verify`, возврат набора в `legacy_sets.txt`, правка редкости в списке под нужды набора).

Иврит на паузе; его отличия — [`docs/claude/add-words-hebrew.md`](../../../docs/claude/add-words-hebrew.md). Дальше — только en-ru.

## 0. Прочитай

- `docs/claude/word-sets.md` — структура, поля, дубли, однокоренные
- `docs/claude/quality_standards_definitions.md`, `quality_standards_examples.md`, `quality_standards_metadata.md`
- `docs/claude/quiz-review-pipeline.md` — как устроены задания и требования к вариантам
- `scripts/validate/rarity/README.md` — как оценивается редкость

## 1. Тема, уровень, номер

- Спроси только то, чего не хватает: тему и уровень (1–5).
- **Тема — из существующих**, если подходит. Список: `grep -hoE 'topic = "[^"]+"' app/src/main/java/com/example/kartonki/data/WordDataEnglish*.kt | sort | uniq -c`. Не плодить близкие темы («Хай-тек»/«Хайтек», «Религия»/«Религия и праздники»). Имя темы — по-русски.
- Просмотри **все наборы темы и родственных тем**: нужное слово часто уже есть и лежит не на своём месте.
- `setId` — следующий свободный (en-ru: 1..999), `id = setId × 100 + (1..25)`.

## 2. Слова — с запасом, около 35

- Начни с нужного ученику: `python scripts/validate/rarity/gaps.py` покажет слова A1–B2, которых нет в базе.
- Проверь дубли: слово не должно повторяться внутри темы; в другой теме можно, только если значение то же и редкость та же.
- **Не брать:** имена, бренды, названия произведений (проверяют эрудицию, а не английский); однокоренные пары в одном наборе; слова с одинаковым переводом; слова из `AchievementCards.ALL_EXCLUSIVE`.
- **Американский английский**: color, truck, apartment, sidewalk.

## 3. Редкость — до текстов

Редкость не придумывается, а берётся из `scripts/validate/rarity/registry.tsv`:

```bash
python scripts/validate/rarity/registry.py look word1 word2     # уже оценённые
python scripts/validate/rarity/rate.py make words.tsv set<ID>   # остальные: word<TAB>pos<TAB>перевод
# три независимых агента (методы A, B, C; промпт — в rate.py) → a.txt, b.txt, c.txt
python scripts/validate/rarity/rate.py merge set<ID>            # → записано в registry.tsv
```

Прочитай результат глазами: простое слово не может быть EPIC/LEGENDARY, фраза = самое трудное слово в ней. Явную ошибку исправь в списке и впиши причину в последний столбец.

Затем отбери 25 слов **двух соседних редкостей**, подходящих уровню:

| level | Допустимые пары |
|---|---|
| 1 | COMMON+UNCOMMON |
| 2 | COMMON+UNCOMMON или UNCOMMON+RARE |
| 3 | UNCOMMON+RARE или RARE+EPIC |
| 4 | RARE+EPIC или EPIC+LEGENDARY |
| 5 | EPIC+LEGENDARY |

Слово не подошло по редкости → **заменить или отдать в другой набор**, метку не менять.

## 4. Тексты

Образец — `WordDataEnglishEverydayBasics.kt` (набор 473). Все поля обязательны: `original`, `transliteration` (IPA в скобках), `translation`, `definition`, `definitionNative`, `example`, `exampleNative`, `pos` (полная форма), `semanticGroup` (3–8 групп на набор), `rarity`.

- `name = topic`; `description` — по-русски, конкретно, уникально в теме, без уровня и CEFR.
- **Простое слово объясняется простыми словами** (COMMON: в определении ни одного слова труднее A1–B1; UNCOMMON: не больше одного). «mouse» — не через «rodent».
- В определении нет самого слова, его корня и перевода; оно не подходит другому слову набора.
- `example`: слово ровно один раз, в словарной форме; только оно подходит по смыслу. Факты — только общеизвестные.
- `exampleNative` переводит `example` точно, ничего не добавляя; род и число — по русскому переводу слова.
- `fillInBlankDistractors`: 15 вариантов (минимум 12), та же форма и тот же артикль, по смыслу невозможны.
- `quizConflicts`: все пары набора, где верны были бы оба ответа (синонимы, общее/частное). Щедро.

Зарегистрируй файл в `WordRegistry.kt` (`allSets` и `allWords`), подними `WordDataVersion.CURRENT`.

## 5. Механические проверки

```bash
bash scripts/validate/quiz_review/check.sh <setId>
```

Исправить всё, кроме `validate_quiz_reviewed` (он закроется на шаге 8).

## 6. Аудитор

```bash
cd scripts/validate/quiz_review
python audit_dump.py --applied <setId>     # → _work/<setId>/audit_in.jsonl
```

Независимый агент: «Работай в `scripts/validate/quiz_review`. Прочитай `prompts/auditor.md` и выполни для набора `<setId>` (папка `_work/<setId>`). Других файлов не открывай». Автор текстов себя не проверяет. Прочитай замечания, потом:

```bash
python apply_audit.py <setId> [--reject <id>:<номер>="причина"]
```

Замечаний high+medium больше 3 → после правок **повторить аудит** (новый агент). Находка повторяющегося вида → добавить её в проверку или в промпт, чтобы не ловить руками снова.

## 7. Слепой судья

```bash
python recheck.py make <setId>             # только то, чего судья ещё не видел
# другой агент: prompts/judge.md, папка _work/<setId> → judge_recheck.json
python recheck.py merge <setId>            # печатает, что исправить
```

Исправил — снова `make` → судья → `merge`, пока список не пуст.

## 8. Готово

```bash
python record.py <setId>                   # откажет, если судья или аудитор видели не текущую версию
cd ../../..
bash scripts/validate/quiz_review/finish.sh "<setId>" "<тема коммита по-русски>"
```

`finish.sh` прогоняет проверки, preset-колоды, сборку и тесты, коммитит и пушит. Новый `.kt`-файл и `WordRegistry.kt` сначала добавь сам: `git add <путь>`. Затем открой набор на эмуляторе.

## Старый набор → стандарт

Старые наборы перечислены в `scripts/validate/rarity/legacy_sets.txt`; список только сокращается.

1. `registry.py check <setId>...` — какие слова не подходят по редкости. Брать **тему целиком** вместе с родственными наборами: обычно слова просто меняются местами.
2. `edit_words.py move plan.json` — перестановка; недостающие слова — шаги 2–4 (в первую очередь из `gaps.py`).
3. `edit_words.py rarity <setId>...`, `edit_words.py americanize <setId>...`.
4. Удалить номера из `legacy_sets.txt` — включатся строгие проверки; дальше шаги 5–8.
5. Preset-колоды ссылаются на слово и редкость: при ошибке `validate_preset_decks.py` поправить `DeckSeed` и поднять `PresetDecksVersion`.
