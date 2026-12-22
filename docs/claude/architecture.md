# Архитектура и план разработки

## Структура проекта
```
app/src/main/java/com/example/kartonki/
├── data/
│   ├── db/  (AppDatabase, dao/, entity/)
│   └── repository/  (Word, Deck, Progress, Collection)
├── domain/
│   ├── model/  (Word, Card, Deck, Rarity, QuizType)
│   └── usecase/
└── ui/
    ├── navigation/  (Route.kt, AppNavGraph.kt)
    ├── screen/  (home, pve, pvp, collection, deckbuilder, stats)
    ├── component/  (CardView, RarityBadge, ProgressBar, QuizInput)
    └── theme/
```

## Доменные модели

**Rarity:** COMMON(1очко) · UNCOMMON · RARE(2) · EPIC(3) · LEGENDARY(5)

**Deck:** MAX_SIZE=20, лимиты: LEGENDARY≤2, EPIC≤4, RARE≤6

**Word ID:** `setId × 100 + position`. Блоки: `en-ru` → 1..999, `he-ru` → 1001..1999.

## Механика

**PvE (урок по набору):** все 25 слов набора, по одному заданию на слово. `ProgressEntity.level` 0–5: правильно +1, ошибка −1 (не ниже 0). `nextReviewAt` считается по `StudyConstants.LEVEL_INTERVALS_DAYS`, но **ни один экран его не использует** — режима «повторить сегодня» нет и не планируется (решение 2026-12-22: пользователь сам повторяет по темам + «Работа над ошибками»). «Изучено X/25» в наборе = слова с level > 0.

**Сложность заданий по уровню слова** (`QuizBuilder.typesForLevel`, с 2026-12-23): level 0 — только перевод в обе стороны (`TRANSLATION`, `REVERSE_TRANSLATION`); level 1 — + определения на родном языке; level 2+ — всё, включая определения на изучаемом языке и FILL_IN_BLANK (вес ×2). Типы, выключенные в настройках, не выпадают; если ступень пуста — берутся все разрешённые. **В «Работе над ошибками» ступени не применяются** (мастеринг = 3 разных типа, ступень могла бы его заблокировать).

**PvP:** Оба выбирают колоды → Игрок 1 играет карту → передаёт устройство → Игрок 2 отвечает → очки по `Rarity.points` → чередование до конца колод.

**StudyQuizType** (`domain/model/StudyStep.kt`), все с 4 вариантами: TRANSLATION (слово → перевод), REVERSE_TRANSLATION (перевод → слово), DEFINITION / DEFINITION_NATIVE (слово → определение), WORD_FROM_DEF / WORD_FROM_DEF_NATIVE (определение → слово), FILL_IN_BLANK (пропуск в `example`).

## Конвенции кода
- PascalCase классы/composables, camelCase функции/переменные
- Один файл = один экран + подкомпоненты
- UiState: sealed/data class в каждом ViewModel
- Все строки в `strings.xml`
