package com.example.kartonki.data

import com.example.kartonki.data.db.entity.WordEntity
import com.example.kartonki.data.db.entity.WordSetEntity

/**
 * English vocabulary — Философия (level 1, основы / A1).
 *
 * Set 341: «Философия» — базовая лексика про мысли, истину и жизнь
 * для простых разговоров о философских понятиях (COMMON / UNCOMMON,
 * преобладает COMMON).
 *
 * Дополняет уже существующие сеты темы «Философия» в en-ru:
 *   - Set 87  (WordDataEnglish.kt + WordDataEnglishExpanded.kt) — L3 базовые понятия логики.
 *   - Set 258 (WordDataEnglishBatch5.kt)                        — L4 философские понятия и этика.
 *   - Set 83  (WordDataEnglish.kt)                              — L5 рост, влияние, перемены.
 *   - Set 342 (WordDataEnglishPhilosophyL2.kt)                  — L2 (создаётся параллельно).
 *
 * Слова setId=341 не пересекаются ни с одним из этих наборов (проверено grep
 * по `original = "..."`). Также не дублируются со свежим L1-набором темы
 * «Психология» (set 334): из задачи запрещены happy, sad, fear, hope, mind,
 * heart, soul, mood, smile — не использованы.
 *
 * Cross-topic дубли (одно слово в разных темах допустимо): `know` (set 2),
 * `ask` (set 7), `learn` (set 15), `choose` (set 16), `good`/`bad` (set 6),
 * `right` (set 236), `wrong` (set 219), `luck` (set 301).
 *
 * Распределение редкости: 21 COMMON + 4 UNCOMMON — два смежных уровня шкалы (A1+A2).
 *
 * SemanticGroups (5 × 5):
 *   philosophy_truth_lies     — truth, lie, real, fake, false
 *   philosophy_life_death     — life, death, live, fate, end
 *   philosophy_thought_actions — know, understand, guess, ask, wonder
 *   philosophy_concepts       — chance, luck, choose, decide, learn
 *   philosophy_judgments      — good, bad, right, wrong, fair
 *
 * Word IDs: 34101..34125 (setId × 100 + position).
 */
object WordDataEnglishPhilosophyL1 {

    val sets: List<WordSetEntity> = listOf(
        WordSetEntity(
            id = 341, name = "Философия",
            description = "Базовая лексика про мысли, истину и жизнь — простые философские понятия для разговоров",
            languagePair = "en-ru",
            topic = "Философия", level = 1),
    )

    val words: List<WordEntity> = listOf(

        // ── philosophy_truth_lies (5) ─────────────────────────────────────

        WordEntity(id = 34101, setId = 341, languagePair = "en-ru", rarity = "COMMON",
            original = "truth", transliteration = "[truθ]", translation = "правда",
            definition = "What really happened — not a story made up to hide the facts.",
            definitionNative = "То, что было на самом деле — не выдумка, чтобы скрыть факты.",
            example = "Stop lying and tell me the truth.",
            exampleNative = "Перестань врать и скажи мне truth.",
            pos = "noun", semanticGroup = "philosophy_truth_lies", fillInBlankExclusions = listOf(34102L),
            fillInBlankDistractors = listOf("life", "death", "luck", "chance", "world", "game", "door", "school", "money", "rain", "garden", "music", "bread", "light", "window", "city", "table", "house", "winter"),
            quizConflicts = listOf(34105L, 34123L, 34103L)),

        WordEntity(id = 34102, setId = 341, languagePair = "en-ru", rarity = "COMMON",
            original = "lie", transliteration = "[laɪ]", translation = "ложь",
            definition = "Something that is not true — said to fool another person.",
            definitionNative = "Неправда, которую говорят, чтобы обмануть другого человека.",
            example = "He said he was at school, but that was a lie.",
            exampleNative = "Он сказал, что был в школе, но это была lie.",
            pos = "noun", semanticGroup = "philosophy_truth_lies", fillInBlankExclusions = listOf(34101L, 34113L),
            fillInBlankDistractors = listOf("letter", "word", "book", "question", "song", "picture", "lunch", "cake", "window", "chair", "fish", "road", "door", "city", "doctor"),
            quizConflicts = listOf(34104L, 34105L, 34124L)),

        WordEntity(id = 34103, setId = 341, languagePair = "en-ru", rarity = "COMMON",
            original = "real", transliteration = "[ril]", translation = "настоящий",
            definition = "True and not made up — like a live dog, not a toy one.",
            definitionNative = "Подлинный, не выдуманный — как живая собака, а не игрушка.",
            example = "Are unicorns real, or do they live only in fairy tales?",
            exampleNative = "Единороги real или живут только в сказках?",
            pos = "adjective", semanticGroup = "philosophy_truth_lies", fillInBlankExclusions = listOf(34104L, 34105L, 34121L, 34122L, 34124L),
            fillInBlankDistractors = listOf("right", "wrong", "ready", "late", "open", "easy", "fresh", "cheap", "busy", "empty", "clean", "wet", "full", "dirty", "tired", "loud", "sunny", "rainy"),
            quizConflicts = listOf(34121L, 34123L, 34101L)),

        WordEntity(id = 34104, setId = 341, languagePair = "en-ru", rarity = "COMMON",
            original = "fake", transliteration = "[feɪk]", translation = "поддельный",
            definition = "Made to look real when it is not — like plastic flowers in a vase.",
            definitionNative = "Только похожий на настоящий — как пластиковые цветы в вазе.",
            example = "The gold ring was fake — it was only painted plastic.",
            exampleNative = "Золотое кольцо было fake — просто крашеный пластик.",
            pos = "adjective", semanticGroup = "philosophy_truth_lies", fillInBlankExclusions = listOf(34105L),
            fillInBlankDistractors = listOf("true", "right", "fair", "ready", "easy", "open", "late", "hungry", "sorry", "angry", "tired", "quiet", "loud", "sunny", "married", "asleep", "busy", "sad"),
            quizConflicts = listOf(34105L, 34122L, 34124L, 34102L)),

        WordEntity(id = 34105, setId = 341, languagePair = "en-ru", rarity = "COMMON",
            original = "false", transliteration = "[fɔls]", translation = "ложный",
            definition = "Not true — like news that someone just made up.",
            definitionNative = "Не такой, как на самом деле, — например, придуманная кем-то новость.",
            example = "True or false: the Sun is a star.",
            exampleNative = "Верно или false: Солнце — это звезда.",
            pos = "adjective", semanticGroup = "philosophy_truth_lies", fillInBlankExclusions = listOf(34103L, 34104L, 34124L),
            fillInBlankDistractors = listOf("bad", "sad", "hard", "dark", "cold", "late", "old", "cheap", "small", "empty", "short", "wet", "closed", "slow", "dirty", "young"),
            quizConflicts = listOf(34122L, 34124L, 34101L, 34102L, 34104L)),

        // ── philosophy_life_death (5) ─────────────────────────────────────

        WordEntity(id = 34106, setId = 341, languagePair = "en-ru", rarity = "COMMON",
            original = "life", transliteration = "[laɪf]", translation = "жизнь",
            definition = "All the days from when a person is born until the end.",
            definitionNative = "Все дни от рождения человека до самого конца.",
            example = "My grandmother lived a long and happy life.",
            exampleNative = "Моя бабушка прожила долгую и счастливую life.",
            pos = "noun", semanticGroup = "philosophy_life_death", fillInBlankExclusions = listOf(34107L, 34109L, 34110L),
            fillInBlankDistractors = listOf("death", "end", "story", "song", "road", "walk", "game", "film", "book", "holiday", "party", "trip", "letter", "lesson", "family", "house", "name", "dog"),
            quizConflicts = listOf(34107L, 34108L, 34109L, 34110L)),

        WordEntity(id = 34107, setId = 341, languagePair = "en-ru", rarity = "COMMON",
            original = "death", transliteration = "[dɛθ]", translation = "смерть",
            definition = "The end of a life — when a person or animal stops being alive.",
            definitionNative = "Конец жизни — когда человек или животное перестаёт жить.",
            example = "For a fish, a day without water means death.",
            exampleNative = "Для рыбы день без воды означает death.",
            pos = "noun", semanticGroup = "philosophy_life_death", fillInBlankExclusions = listOf(34106L, 34109L, 34110L),
            fillInBlankDistractors = listOf("luck", "sleep", "love", "time", "money", "music", "lunch", "breakfast", "school", "homework", "work", "bread", "milk", "summer", "winter", "sport", "snow", "sugar"),
            quizConflicts = listOf(34106L, 34110L)),

        WordEntity(id = 34108, setId = 341, languagePair = "en-ru", rarity = "COMMON",
            original = "live", transliteration = "[lɪv]", translation = "жить",
            definition = "To breathe, eat, sleep and grow — the way people and animals do.",
            definitionNative = "Дышать, есть, спать и расти — как это делают люди и звери.",
            example = "Some trees live for more than a thousand years.",
            exampleNative = "Некоторые деревья live больше тысячи лет.",
            pos = "verb", semanticGroup = "philosophy_life_death",
            fillInBlankDistractors = listOf("sleep", "walk", "run", "learn", "play", "read", "sing", "wait", "talk", "swim", "dance", "cry", "fly", "drive", "cook", "write", "ask", "smile", "choose", "decide"),
            quizConflicts = listOf(34106L)),

        WordEntity(id = 34109, setId = 341, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "fate", transliteration = "[feɪt]", translation = "судьба",
            definition = "What will happen to a person — as if it is already chosen for them.",
            definitionNative = "То, что случится с человеком — как будто уже выбрано за него.",
            example = "They met three times by accident and believed it was fate.",
            exampleNative = "Они трижды случайно встретились и поверили, что это fate.",
            pos = "noun", semanticGroup = "philosophy_life_death", fillInBlankExclusions = listOf(34101L, 34102L, 34106L, 34107L, 34110L),
            fillInBlankDistractors = listOf("death", "health", "history", "danger", "silence", "weather", "money", "music", "homework", "lunch", "sugar", "sport", "winter", "school", "traffic", "bread", "paper", "furniture"),
            quizConflicts = listOf(34106L, 34116L, 34117L, 34110L)),

        WordEntity(id = 34110, setId = 341, languagePair = "en-ru", rarity = "COMMON",
            original = "end", transliteration = "[ɛnd]", translation = "конец",
            definition = "The last part — when something stops, like a long road or a life.",
            definitionNative = "Последняя часть — когда что-то прекращается, как дорога или жизнь.",
            example = "December comes at the end of the year.",
            exampleNative = "Декабрь приходит в end года.",
            pos = "noun", semanticGroup = "philosophy_life_death", fillInBlankExclusions = listOf(34106L, 34107L, 34109L),
            fillInBlankDistractors = listOf("name", "price", "size", "weight", "height", "truth", "colour", "speed", "corner", "door", "key", "owner", "window", "address", "taste", "picture", "sound", "kitchen", "luck"),
            quizConflicts = listOf(34106L, 34107L, 34109L)),

        // ── philosophy_thought_actions (5) ────────────────────────────────

        WordEntity(id = 34111, setId = 341, languagePair = "en-ru", rarity = "COMMON",
            original = "know", transliteration = "[noʊ]", translation = "знать",
            definition = "To have the right answer in your head — like the name of a friend.",
            definitionNative = "Иметь верный ответ в голове — например, имя друга.",
            example = "I know all the words to this song by heart.",
            exampleNative = "Я know наизусть все слова этой песни.",
            pos = "verb", semanticGroup = "philosophy_thought_actions", fillInBlankExclusions = listOf(34112L, 34113L, 34114L, 34115L),
            fillInBlankDistractors = listOf("ask", "guess", "choose", "decide", "answer", "eat", "drink", "wear", "cook", "open", "visit", "cut", "wash", "sell", "buy", "break", "drive", "close"),
            quizConflicts = listOf(34112L, 34113L, 34120L)),

        WordEntity(id = 34112, setId = 341, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "understand", transliteration = "[ˌʌndərˈstænd]", translation = "понимать",
            definition = "To get the sense of something — to see why or how it is so.",
            definitionNative = "Уловить смысл — увидеть, почему или как это устроено.",
            example = "I read the text twice but still could not understand its meaning.",
            exampleNative = "Я дважды прочитал текст, но так и не смог understand его смысл.",
            pos = "verb", semanticGroup = "philosophy_thought_actions", fillInBlankExclusions = listOf(34111L, 34113L, 34114L, 34115L),
            fillInBlankDistractors = listOf("ask", "choose", "answer", "count", "invite", "visit", "borrow", "wash", "cook", "sell", "drive", "drink", "paint", "wear", "close"),
            quizConflicts = listOf(34120L, 34113L, 34115L, 34111L)),

        WordEntity(id = 34113, setId = 341, languagePair = "en-ru", rarity = "COMMON",
            original = "guess", transliteration = "[ɡɛs]", translation = "угадывать / догадываться",
            definition = "To say what you think is true without being sure — like for a riddle.",
            definitionNative = "Отвечать, не зная точно, — просто сказать то, что кажется верным.",
            example = "I don't know your age, so I must guess: are you ten?",
            exampleNative = "Я не знаю твой возраст, поэтому должен guess: тебе десять?",
            pos = "verb", semanticGroup = "philosophy_thought_actions", fillInBlankExclusions = listOf(34111L, 34112L, 34114L, 34115L, 34119L, 34120L),
            fillInBlankDistractors = listOf("choose", "wait", "listen", "stop", "leave", "pay", "sleep", "live", "cook", "sing", "dance", "swim", "run", "drive", "cry", "eat", "fly"),
            quizConflicts = listOf(34112L, 34114L, 34115L, 34119L, 34111L)),

        WordEntity(id = 34114, setId = 341, languagePair = "en-ru", rarity = "COMMON",
            original = "ask", transliteration = "[æsk]", translation = "спрашивать",
            definition = "To put a question to someone because you want an answer.",
            definitionNative = "Обратиться к кому-то за ответом или подсказкой.",
            example = "If you don't understand, ask the teacher.",
            exampleNative = "Если не понимаешь, ask учителя.",
            pos = "verb", semanticGroup = "philosophy_thought_actions", fillInBlankExclusions = listOf(34112L, 34113L, 34115L),
            quizConflicts = listOf(34120L, 34113L, 34115L),
            fillInBlankDistractors = listOf("hit", "wash", "cook", "wear", "sell", "paint", "cut", "close", "drink", "eat", "buy", "open", "throw", "drive", "lose", "cry")),

        WordEntity(id = 34115, setId = 341, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "wonder", transliteration = "[ˈwʌndər]", translation = "задаваться вопросом / размышлять",
            definition = "To turn a question over in your head and try to find the answer.",
            definitionNative = "Крутить загадку в голове и пытаться найти ответ.",
            example = "Sometimes I look at the stars and wonder if anyone lives there.",
            exampleNative = "Иногда я смотрю на звёзды и wonder, живёт ли там кто-нибудь.",
            pos = "verb", semanticGroup = "philosophy_thought_actions", fillInBlankExclusions = listOf(34111L, 34112L, 34113L, 34114L),
            fillInBlankDistractors = listOf("believe", "understand", "promise", "agree", "choose", "smile", "laugh", "sleep", "sing", "dance", "eat", "run", "cook", "swim", "wave", "draw"),
            quizConflicts = listOf(34112L, 34113L, 34114L, 34119L)),

        // ── philosophy_concepts (5) ───────────────────────────────────────

        WordEntity(id = 34116, setId = 341, languagePair = "en-ru", rarity = "COMMON",
            original = "chance", transliteration = "[ʧæns]", translation = "случай / случайность",
            definition = "Something that happens with no plan — just by accident.",
            definitionNative = "То, что происходит без плана — просто так, нечаянно.",
            example = "I met my teacher by chance in the supermarket.",
            exampleNative = "Я по chance встретил своего учителя в супермаркете.",
            pos = "noun", semanticGroup = "philosophy_concepts", fillInBlankExclusions = listOf(34109L, 34117L),
            fillInBlankDistractors = listOf("truth", "death", "heart", "hand", "name", "foot", "bus", "train", "plane", "bike", "boat", "taxi", "sea", "air", "post"),
            quizConflicts = listOf(34117L, 34109L)),

        WordEntity(id = 34117, setId = 341, languagePair = "en-ru", rarity = "COMMON",
            original = "luck", transliteration = "[lʌk]", translation = "удача",
            definition = "Good things that happen to you by accident, not because you worked for them.",
            definitionNative = "Хорошее, что приходит к тебе само, без твоих усилий.",
            example = "We all wish you luck in your exam tomorrow.",
            exampleNative = "Мы все желаем тебе luck на завтрашнем экзамене.",
            pos = "noun", semanticGroup = "philosophy_concepts", fillInBlankExclusions = listOf(34106L, 34116L),
            fillInBlankDistractors = listOf("truth", "death", "weather", "homework", "music", "money", "food", "bread", "milk", "water", "coffee", "furniture", "sugar", "snow", "soup", "light", "air", "sport", "paper", "meat"),
            quizConflicts = listOf(34116L, 34109L)),

        WordEntity(id = 34118, setId = 341, languagePair = "en-ru", rarity = "COMMON",
            original = "choose", transliteration = "[ʧuz]", translation = "выбирать",
            definition = "To pick one thing from many — like one cake from a long shelf.",
            definitionNative = "Взять то, что больше нравится, из нескольких вещей — например, одно пирожное из десяти.",
            example = "I can't choose between the red dress and the blue one.",
            exampleNative = "Я не могу choose между красным платьем и синим.",
            pos = "verb", semanticGroup = "philosophy_concepts", fillInBlankExclusions = listOf(34113L, 34119L, 34120L),
            fillInBlankDistractors = listOf("know", "learn", "ask", "understand", "sell", "live", "sleep", "open", "cook", "sing", "wait", "drink", "wash", "swim", "drive", "pay", "read"),
            quizConflicts = listOf(34119L)),

        WordEntity(id = 34119, setId = 341, languagePair = "en-ru", rarity = "COMMON",
            original = "decide", transliteration = "[dɪˈsaɪd]", translation = "решать",
            definition = "To make up your mind — to say what you will do or not do.",
            definitionNative = "Подумать и определиться, что будешь делать, а что нет.",
            example = "We must decide now: go to the sea or stay at home?",
            exampleNative = "Мы должны decide сейчас: ехать к морю или остаться дома?",
            pos = "verb", semanticGroup = "philosophy_concepts", fillInBlankExclusions = listOf(34111L, 34112L, 34113L, 34114L, 34118L, 34120L),
            fillInBlankDistractors = listOf("learn", "understand", "wait", "live", "read", "write", "sleep", "sing", "cook", "eat", "cry", "dance", "swim", "drive", "smile", "wash", "jump"),
            quizConflicts = listOf(34113L, 34115L, 34118L)),

        WordEntity(id = 34120, setId = 341, languagePair = "en-ru", rarity = "COMMON",
            original = "learn", transliteration = "[lərn]", translation = "учить / узнавать",
            definition = "To get new ideas in your head — from a book, a person or life.",
            definitionNative = "Запоминать новое и осваивать то, чего раньше не умел, — из книг, от людей, из жизни.",
            example = "We learn ten new English words in every lesson.",
            exampleNative = "Мы learn десять новых английских слов на каждом уроке.",
            pos = "verb", semanticGroup = "philosophy_concepts", fillInBlankExclusions = listOf(34111L, 34112L, 34118L, 34119L),
            fillInBlankDistractors = listOf("ask", "answer", "decide", "call", "open", "close", "eat", "drink", "wash", "cook", "wear", "buy", "sell", "visit", "cut", "drive", "break", "catch", "paint"),
            quizConflicts = listOf(34112L, 34114L, 34111L)),

        // ── philosophy_judgments (5) ──────────────────────────────────────

        WordEntity(id = 34121, setId = 341, languagePair = "en-ru", rarity = "COMMON",
            original = "good", transliteration = "[gʊd]", translation = "хороший",
            definition = "Pleasant or right — like a kind person or warm bread.",
            definitionNative = "Приятный или правильный — как добрый человек или тёплый хлеб.",
            example = "Mum's soup is so good that I always ask for more.",
            exampleNative = "Мамин суп такой good, что я всегда прошу добавки.",
            pos = "adjective", semanticGroup = "philosophy_judgments", fillInBlankExclusions = listOf(34122L, 34123L, 34124L, 34125L),
            quizConflicts = listOf(34123L, 34125L, 34103L),
            fillInBlankDistractors = listOf("fair", "open", "tired", "wet", "empty", "busy", "round", "angry", "thirsty", "sorry", "sunny", "sleepy", "cloudy", "married", "late", "shy", "young")),

        WordEntity(id = 34122, setId = 341, languagePair = "en-ru", rarity = "COMMON",
            original = "bad", transliteration = "[bæd]", translation = "плохой",
            definition = "Not pleasant or not right — like a mean act or rotten fruit.",
            definitionNative = "Неприятный или неправильный — как злой поступок или гнилой плод.",
            example = "Too many sweets are bad for your teeth.",
            exampleNative = "Слишком много сладкого — это bad для зубов.",
            pos = "adjective", semanticGroup = "philosophy_judgments", fillInBlankExclusions = listOf(34103L, 34105L, 34121L, 34123L, 34124L, 34125L),
            quizConflicts = listOf(34104L, 34105L, 34124L),
            fillInBlankDistractors = listOf("false", "angry", "tired", "busy", "empty", "round", "sorry", "married", "ready", "thirsty", "sleepy", "young", "polite", "open", "hungry", "shy", "lucky")),

        WordEntity(id = 34123, setId = 341, languagePair = "en-ru", rarity = "COMMON",
            original = "right", transliteration = "[raɪt]", translation = "правильный",
            definition = "Correct — the answer or action that fits the rule.",
            definitionNative = "Верный — ответ или поступок, в котором нет ошибки.",
            example = "Two plus two is four — that is the right answer.",
            exampleNative = "Два плюс два — четыре, это right ответ.",
            pos = "adjective", semanticGroup = "philosophy_judgments", fillInBlankExclusions = listOf(34103L, 34104L, 34105L, 34121L, 34122L, 34124L, 34125L),
            fillInBlankDistractors = listOf("late", "cheap", "loud", "fresh", "empty", "busy", "cold", "hungry", "sweet", "sleepy", "wet", "round", "dirty", "thick", "rainy", "angry", "sick"),
            quizConflicts = listOf(34121L, 34125L, 34101L, 34103L)),

        WordEntity(id = 34124, setId = 341, languagePair = "en-ru", rarity = "COMMON",
            original = "wrong", transliteration = "[rɔŋ]", translation = "неправильный",
            definition = "Not correct — like a bad answer or an action that hurts a friend.",
            definitionNative = "Неверный — как ошибочный ответ или поступок, ранящий друга.",
            example = "We took the wrong bus and came to another town.",
            exampleNative = "Мы сели в wrong автобус и приехали в другой город.",
            pos = "adjective", semanticGroup = "philosophy_judgments", fillInBlankExclusions = listOf(34105L, 34121L, 34122L, 34123L, 34125L),
            fillInBlankDistractors = listOf("fair", "true", "sorry", "easy", "angry", "kind", "hungry", "sunny", "sleepy", "sweet", "polite", "thirsty", "married", "tired", "thin", "clever", "tasty", "lazy", "deep"),
            quizConflicts = listOf(34122L, 34125L, 34102L, 34104L, 34105L)),

        WordEntity(id = 34125, setId = 341, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "fair", transliteration = "[fɛr]", translation = "справедливый",
            definition = "Treating everyone the same — giving each person what they should get.",
            definitionNative = "Без любимчиков — такой, что каждый получает то, что ему положено.",
            example = "It isn't fair that he got two sweets and I got none!",
            exampleNative = "Это не fair, что он получил две конфеты, а я ни одной!",
            pos = "adjective", semanticGroup = "philosophy_judgments", fillInBlankExclusions = listOf(34121L, 34122L, 34123L, 34124L),
            fillInBlankDistractors = listOf("easy", "ready", "late", "cheap", "busy", "clean", "sunny", "empty", "fresh", "married", "loud", "tired", "round", "quick", "warm", "deep", "heavy", "hungry", "dry"),
            quizConflicts = listOf(34121L, 34123L, 34124L)),
    )
}
