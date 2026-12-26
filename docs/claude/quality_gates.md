# Система гарантий качества — 7 уровней защиты

## Зачем

Наборы слов — **ядро продукта**, и качество данных напрямую определяет пользовательский опыт. Ручные проверки не масштабируются (набор из 25 слов имеет ~150 полей, 37 сетов = 5550 полей). Дисциплина не помогает: коммит `f353472` захватил 60+ мусорных файлов из параллельных сессий через `git add -A` и потребовал revert. Система гарантий — про то, чтобы ни одна подобная проблема не могла тихо попасть в main.

## Семь уровней защиты

Каждый уровень — самостоятельный фильтр. Ошибка проскакивает до main только если её пропустят все семь.

| # | Уровень | Что делает | Где живёт | Когда срабатывает |
|---|---------|------------|-----------|-------------------|
| 1 | **Стандарты качества** | Фиксируют правила: живой стиль, лимиты длин, опасные близнецы | `docs/claude/quality_standards_*.md` | Читаются людьми и агентами перед работой |
| 2 | **Skills читают стандарты** | `/add-words` шаг 0: чтение 3 стандартов обязательно | `.claude/skills/add-words/SKILL.md` | При запуске skill'а |
| 3 | **Валидационные скрипты** | Проверки из списка `CHECKS` в `validate_fast.py` (`validate_all.sh` — он же с полным выводом) (2 advisory: group_sizes, no_cognates), из них 6 строгих — см. ниже + scan-only audit | `scripts/validate/` | По запросу (ручной/CI/hook) |
| 4 | **Skill+агенты обязаны валидацию** | Блокирующее правило: `validate_all.sh` до возврата 0 | SKILL.md шаг 7, text-author/metadata-filler | Перед возвратом отчёта агентом |
| 5 | **Pre-commit hook** | Локальная защита: `.py` в корне, worktrees, submodule, WordData-валидация, bump `WordDataVersion.CURRENT` при любом изменении данных | `.githooks/pre-commit` | Перед каждым `git commit` |
| 6 | **CI — blocking PR workflow** | Валидация только изменённых setIds. Красный = блокирует мерж | `.github/workflows/validate-words-pr.yml` | На push/PR к main при изменении WordData |
| 7 | **CI — health weekly workflow** | Полный аудит всей базы. Красный = техсбой, не блокирует PR | `.github/workflows/validate-words-health.yml` | Еженедельно + ручной запуск |

## Установка (для новых контрибьюторов)

```bash
bash scripts/install-hooks.sh
```

Устанавливает `git config core.hooksPath .githooks` + `chmod +x` всем hook'ам. Однократно после `git clone`.

## Ручная валидация

**Один setId:**
```bash
bash scripts/validate/validate_all.sh 262
```
Прогоняет все валидаторы. Exit 0 = всё хорошо, exit 1 = есть блокирующие нарушения.

**Вся база:**
```bash
bash scripts/validate/audit_all_files.sh
```
Проходит по всем setIds во всех файлах. ~10 мин. Показывает нарушения по наборам. Целостность английской базы за секунды — `check_whole_base.py` (он же в pre-commit).

**Только один валидатор:**
```bash
python scripts/validate/validate_fields_filled.py 262
python scripts/validate/validate_group_sizes.py 262
# ... и т.п.
```

**Регрессия на фикстурах:**
```bash
bash scripts/validate/tests/run_tests.sh
```
38 проверок: 19 hard-блок-валидаторов × 2 фикстуры (good_set должен пройти, bad_set должен упасть). 2 advisory-валидатора (group_sizes, no_cognates) исключены — они всегда exit 0 и не могут провалиться на bad-фикстуре. Фикстуры: 9991 (good en-ru), 9992 (bad en-ru), 9993 (bad he-ru), 9994 (monotone examples).

## Что делать при провале каждого уровня

| Уровень провалился | Действие |
|--------------------|----------|
| 1 (стандарт устарел) | Обновить `docs/claude/quality_standards_*.md`, сверить с валидаторами |
| 2 (агент не знает стандарта) | Дополнить SKILL.md/agent-spec, добавить явное чтение стандарта |
| 3 (валидатор сам сломан) | Прогнать `scripts/validate/tests/run_tests.sh`, починить |
| 4 (агент не прогнал валидацию) | Посмотреть его последний отчёт, прогнать вручную, исправить |
| 5 (pre-commit блокирует) | **Не использовать `--no-verify`.** Прочитать отчёт хука, исправить, повторить |
| 6 (CI PR упал) | Прогнать локально `validate_all.sh <setId>` на изменённых, исправить, force-push-free push |
| 7 (health пестрит техдолгом) | Ожидаемо: старые наборы доводятся партиями, см. `scripts/validate/batch/README.md` |

## Как расширить систему — новая проверка за 2 шага

1. **Python-модуль:** `scripts/validate/validate_<check>.py` — читает `from _parser import ...`, функция `validate(set_id)` возвращает 0/1.
2. **Строка в `CHECKS`** в `validate_fast.py` — единственный список; хук, CI и `validate_all.sh` берут его.

Дополнительно: добавить проверку в `bad_fixture.kt` (нарушение) и в `run_tests.sh` (ожидание что validator вернёт 1). **Все контуры** (SKILL.md шаг 7, агенты, pre-commit, CI) автоматически начнут прогонять новую проверку — изменения в них не нужны, потому что все они вызывают `validate_all.sh` как чёрный ящик.

## Обход защиты

**Единственный легитимный обход** — `LARGE_COMMIT_OK=1 git commit -m "..."` для коммитов 20+ файлов, когда это сознательно (например, перенос директории или массовая нормализация). Обход **только** для warning о размере, **не** для блокирующих ошибок валидации данных.

**`git commit --no-verify` не использовать никогда.** Если хук блокирует по ошибке — исправить правило или валидатор, а не обходить. Запрещённые обходы оставляют системы с дырами.

## Инциденты, ставшие причиной системы

- **f353472** (2026-04-22) — `git add -A` захватил 60+ untracked Python-скриптов + `.claude/worktrees/agent-a054b794` как embedded git repo (submodule mode 160000). Revert, повторный чистый коммит. Уроки: запрет на `git add -A`, правила cleanliness в pre-commit hook.
- **Batch7-13 пустые** (2026-04-21) — 650 слов с `definition=null`/`example=null` несколько сессий лежали в main. text-author добавлен как инструмент, `validate_fields_filled` — как страховка.
- **adj vs adjective** (2026-04-22) — 39 слов с короткой формой `pos` ломали `QuizBuilder.pickDistractors` tier1 strict-equality. Нормализация + `validate_pos_values` + стандарт метаданных с явным запретом коротких форм.
- **WordDataVersion не поднимался** (2026-04-21) — ~78 коммитов после `69b99c4` правили `WordData*.kt` без bump `CURRENT = 233`. Существующие установки приложения не видели ни text-author текстов (~3700 полей), ни metadata-filler группировок, ни полировки Batch3/Batch4. Один bump `233 → 234` подтягивает весь накопленный контент (WordLoader делает полный upsert при любом изменении номера). Pre-commit hook расширен проверкой 2c: если в staging `WordData*.kt` — `WordDataVersion.kt` тоже должен быть, и `CURRENT` должен строго расти. CLAUDE.md дополнен явным шагом bump в разделе «Git — после каждой задачи».

## Ссылки

- [Стандарт определений](quality_standards_definitions.md)
- [Стандарт примеров](quality_standards_examples.md)
- [Стандарт метаданных](quality_standards_metadata.md)
- [Skill /add-words](../../.claude/skills/add-words/SKILL.md)

## Строгие проверки новых наборов (2026-12-25)

Действуют для всех английских наборов, которых **нет** в `scripts/validate/rarity/legacy_sets.txt`, то есть для любого нового набора автоматически.

| Проверка | Что не пропускает |
|---|---|
| `validate_rarity_registry` | редкость не из единого списка; неоценённое слово или значение; пара редкостей не для этого `level` |
| `validate_simple_definitions` | у простого слова трудное определение или трудный пример |
| `validate_american_english` | британские формы в словах, определениях, примерах и вариантах |
| `validate_ipa` | транскрипция не нашего стиля, без ударения или с неамериканским произношением (словарь CMU; исключения — `ipa/exceptions.tsv`) |
| `validate_option_difficulty` | у EPIC/LEGENDARY меньше 2/3 вариантов для вставки сопоставимы по трудности: ответ угадывается методом исключения |
| `validate_option_pos` | среди вариантов для вставки есть слово другой части речи (список — `pos/words.tsv`, исключения — `pos/exceptions.tsv`; «нет в списке» → `validate_option_pos.py fetch <id>`) |
| `validate_option_person` | у слова-человека (boss, tourist) меньше трети вариантов для вставки — люди: ответ виден по смыслу (незнакомых ему людей дописать в `pos/people.txt`) |
| `validate_quiz_reviewed` | набор без аудитора и слепого судьи или изменённый после них |

Список старых наборов только сокращается (`check_legacy_shrinks.py` в pre-commit); убранный из него набор обязан пройти строгие проверки в том же коммите. Тесты: `python scripts/validate/tests/test_strict_gate.py`.
