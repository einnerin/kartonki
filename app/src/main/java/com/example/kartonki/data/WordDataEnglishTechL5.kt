package com.example.kartonki.data

import com.example.kartonki.data.db.entity.WordEntity
import com.example.kartonki.data.db.entity.WordSetEntity

/**
 * English vocabulary — Технологии (level 5, носитель языка).
 *
 * Set 340: «Технологии: носитель языка» — высокая техническая лексика
 * (компиляторы, протоколы, криптография, специальные термины разработки) C2+.
 *
 * Распределение редкости: 5 EPIC + 20 LEGENDARY — два смежных уровня.
 *
 * Дополняет уже существующие сеты темы «Технологии» (en-ru):
 *   - Set 18  (WordDataEnglish.kt)         — L1 COMMON.
 *   - Set 234 (WordDataEnglishExpanded.kt) — L2 COMMON/UNCOMMON.
 *   - Set 235 (WordDataEnglishExpanded.kt) — L3 RARE/EPIC.
 *   - Set 247 (WordDataEnglishExpanded.kt) — L4 RARE/EPIC.
 *   - Set 249 (WordDataEnglishExpanded.kt) — L2 UNCOMMON/RARE (геймерская лексика).
 *
 * Слова setId=340 не пересекаются ни с одним из этих наборов (проверено grep).
 *
 * SemanticGroups (5 × 5):
 *   tech_paradigms      — monad, functor, currying, memoization, closure
 *   tech_theory         — halting, lambda, idempotent, NP-complete, big-O
 *   tech_protocols      — handshake, payload, deprecation, reentrant, thread-safe
 *   tech_observability  — instrumentation, observability, telemetry, lock-free, mutex
 *   tech_infrastructure — orchestration, kubernetes, hypervisor, semaphore, deadlock
 *
 * Word IDs: 34001..34025 (setId × 100 + position).
 */
object WordDataEnglishTechL5 {

    val sets: List<WordSetEntity> = listOf(
        WordSetEntity(
            id = 340, name = "Технологии",
            description = "Высокая техническая лексика: компиляторы, протоколы, криптография, специальные термины разработки",
            languagePair = "en-ru",
            topic = "Технологии", level = 5),
    )

    val words: List<WordEntity> = listOf(

        // ── tech_paradigms (5) ────────────────────────────────────────────

        WordEntity(id = 34001, setId = 340, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "monad", transliteration = "[ˈmɑnæd]", translation = "монада (контейнер вычисления)",
            definition = "An abstract structure that wraps a value and rules for chaining computations on it.",
            definitionNative = "Обёртка над значением с правилами, как соединять действия в цепочку.",
            example = "In Haskell, the IO monad wraps actions that read files or print text.",
            exampleNative = "В Haskell IO monad оборачивает действия, которые читают файлы или печатают текст.",
            pos = "noun", semanticGroup = "tech_paradigms", fillInBlankExclusions = listOf(34002L, 34003L, 34004L, 34005L, 34007L),
            fillInBlankDistractors = listOf("compiler", "mutex", "debugger", "semaphore", "hypervisor", "deadlock", "checksum", "packet", "firewall", "cursor", "browser", "router", "pixel", "keyboard", "database", "spreadsheet", "password", "handshake"),
            quizConflicts = listOf(34002L, 34003L, 34005L, 34007L)),

        WordEntity(id = 34002, setId = 340, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "functor", transliteration = "[ˈfʌŋktər]", translation = "функтор (отображение, сохраняющее структуру)",
            definition = "A container type whose contents can be transformed while its shape stays the same.",
            definitionNative = "Тип-обёртка: содержимое можно менять поэлементно, а форма останется прежней.",
            example = "A list is a functor: you can apply functions to its items and keep its shape.",
            exampleNative = "Список — это functor: к его элементам можно применять функции, сохранив форму.",
            pos = "noun", semanticGroup = "tech_paradigms", fillInBlankExclusions = listOf(34001L, 34003L, 34004L, 34005L),
            fillInBlankDistractors = listOf("closure", "lambda", "mutex", "semaphore", "pointer", "compiler", "deadlock", "protocol", "thread", "loop", "hypervisor", "debugger", "handshake", "router", "password", "packet", "browser", "checksum", "firewall"),
            quizConflicts = listOf(34001L, 34003L, 34005L, 34007L)),

        WordEntity(id = 34003, setId = 340, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "currying", transliteration = "[ˈkɜːriɪŋ]", translation = "каррирование (преобразование функции в цепочку одноместных)",
            definition = "Turning a function of many arguments into a chain of single-argument functions.",
            definitionNative = "Приём, при котором код получает входные значения не все сразу, а друг за другом.",
            example = "Thanks to currying, the call add(2, 3) can be written as add(2)(3).",
            exampleNative = "Благодаря currying вызов add(2, 3) можно записать как add(2)(3).",
            pos = "noun", semanticGroup = "tech_paradigms", fillInBlankExclusions = listOf(34001L, 34002L, 34004L, 34005L),
            fillInBlankDistractors = listOf("caching", "recursion", "memoization", "inheritance", "hashing", "encryption", "compression", "parsing", "indexing", "sorting", "logging", "debugging", "polling", "multithreading", "buffering", "encoding", "rounding", "testing"),
            quizConflicts = listOf(34001L, 34002L, 34004L, 34005L, 34007L)),

        WordEntity(id = 34004, setId = 340, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "memoization", transliteration = "[ˌmɛməwaɪˈzeɪʃən]", translation = "мемоизация (кэширование результатов функции)",
            definition = "An optimisation that stores results of pure function calls to skip recomputing them.",
            definitionNative = "Приём: запомнить уже найденные ответы кода, чтобы не считать их заново.",
            example = "With memoization, the function stores each Fibonacci number instead of computing it again.",
            exampleNative = "С memoization функция сохраняет каждое число Фибоначчи, а не вычисляет его снова.",
            pos = "noun", semanticGroup = "tech_paradigms", fillInBlankExclusions = listOf(34001L, 34002L, 34003L, 34005L),
            fillInBlankDistractors = listOf("recursion", "currying", "encryption", "compression", "multithreading", "parsing", "inheritance", "encapsulation", "compilation", "instrumentation", "deprecation", "debugging", "sorting", "polling", "rounding", "authentication", "formatting", "virtualisation"),
            quizConflicts = listOf(34008L, 34003L)),

        WordEntity(id = 34005, setId = 340, languagePair = "en-ru", rarity = "EPIC",
            original = "closure", transliteration = "[ˈkloʊʒər]", translation = "замыкание (функция со связанным окружением)",
            definition = "A function bundled with the variables from the scope where it was defined.",
            definitionNative = "Код, который помнит переменные из того места, где его создали.",
            example = "The inner function is a closure: it still remembers count after outer() has returned.",
            exampleNative = "Внутренняя функция — это closure: она всё ещё помнит count после возврата из outer().",
            pos = "noun", semanticGroup = "tech_paradigms", fillInBlankExclusions = listOf(34001L, 34002L, 34003L, 34004L, 34007L),
            fillInBlankDistractors = listOf("compiler", "mutex", "thread", "pointer", "loop", "semaphore", "deadlock", "constant", "comment", "hypervisor", "packet", "handshake", "server", "database", "library", "browser", "protocol", "router"),
            quizConflicts = listOf(34001L, 34002L, 34003L, 34007L)),

        // ── tech_theory (5) ───────────────────────────────────────────────

        WordEntity(id = 34006, setId = 340, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "halting problem", transliteration = "[ˈhɔltɪŋ ˈprɑbləm]", translation = "проблема остановки",
            definition = "The question of whether we can always tell if a program will finish or run forever.",
            definitionNative = "Вопрос теории: можно ли для любой программы заранее узнать, завершится она или будет работать вечно.",
            example = "The halting problem asks whether a program will ever stop running.",
            exampleNative = "В halting problem спрашивается, завершит ли программа когда-нибудь свою работу.",
            pos = "noun", semanticGroup = "tech_theory", fillInBlankExclusions = listOf(34007L, 34010L),
            quizConflicts = listOf(34025L, 34009L, 34013L),
            fillInBlankDistractors = listOf("knapsack problem", "travelling salesman problem", "four-colour theorem", "Pythagorean theorem", "birthday paradox", "Monty Hall problem", "prisoner's dilemma", "trolley problem", "binary search", "linear equation", "shortest path problem", "law of gravity", "binomial theorem", "butterfly effect", "multiplication table", "liar paradox")),

        WordEntity(id = 34007, setId = 340, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "lambda", transliteration = "[ˈlæmdə]", translation = "лямбда (анонимная функция)",
            definition = "A small unnamed function defined inline and often passed to other functions.",
            definitionNative = "Маленький кусок кода без имени, который пишут прямо там, где он нужен.",
            example = "The short lambda x => x * 2 doubles a number and needs no name.",
            exampleNative = "Короткая lambda x => x * 2 удваивает число и не нуждается в имени.",
            pos = "noun", semanticGroup = "tech_theory", fillInBlankExclusions = listOf(34005L, 34006L, 34010L),
            fillInBlankDistractors = listOf("mutex", "semaphore", "deadlock", "thread", "loop", "checksum", "compiler", "handshake", "hypervisor", "firewall", "router", "database", "browser", "server", "kernel", "folder", "cursor", "keyboard"),
            quizConflicts = listOf(34001L, 34002L, 34003L, 34005L)),

        WordEntity(id = 34008, setId = 340, languagePair = "en-ru", rarity = "EPIC",
            original = "idempotent", transliteration = "[ˌaɪdɛmˈpoʊtənt]", translation = "идемпотентный (повторный вызов даёт тот же результат)",
            definition = "Producing the same result no matter how many times the operation is repeated.",
            definitionNative = "Такой, что второй и десятый запуск ничего не меняют по сравнению с первым.",
            example = "Setting a variable to zero is idempotent: doing it again changes nothing.",
            exampleNative = "Операция обнуления переменной idempotent: если сделать это ещё раз, ничего не изменится.",
            pos = "adjective", semanticGroup = "tech_theory", fillInBlankExclusions = listOf(34009L),
            fillInBlankDistractors = listOf("recursive", "asynchronous", "polymorphic", "concurrent", "encrypted", "compressed", "random", "deprecated", "anonymous", "abstract", "nested", "invalid", "virtual", "wireless", "scalable", "portable", "corrupt", "unstable"),
            quizConflicts = listOf(34004L, 34014L, 34015L)),

        WordEntity(id = 34009, setId = 340, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "NP-complete", transliteration = "[ˌɛn piː kəmˈpliːt]", translation = "NP-полный (класс сложности задач)",
            definition = "Belonging to the hardest set of problems whose solutions can be quickly checked.",
            definitionNative = "Относящийся к самым трудным проблемам, где готовый ответ легко проверить.",
            example = "This problem is NP-complete: a solution is easy to check but hard to find.",
            exampleNative = "Эта задача NP-complete: решение легко проверить, но трудно найти.",
            pos = "adjective", semanticGroup = "tech_theory", fillInBlankExclusions = listOf(34008L),
            fillInBlankDistractors = listOf("thread-safe", "lock-free", "idempotent", "reentrant", "object-oriented", "deprecated", "encrypted", "read-only", "open-source", "backward-compatible", "case-sensitive", "cloud-based", "user-friendly", "password-protected", "wireless", "self-hosted", "hard-coded"),
            quizConflicts = listOf(34010L, 34006L)),

        WordEntity(id = 34010, setId = 340, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "big-O", transliteration = "[ˌbɪɡ ˈoʊ]", translation = "О-большое (асимптотическая оценка сложности)",
            definition = "The standard way to describe how an algorithm scales as input size grows.",
            definitionNative = "Стандартная запись роста времени или памяти алгоритма с увеличением входа.",
            example = "Programmers use big-O notation to show how an algorithm slows down on larger inputs.",
            exampleNative = "Программисты используют нотацию big-O, чтобы показать, как алгоритм замедляется на больших данных.",
            pos = "noun", semanticGroup = "tech_theory", fillInBlankExclusions = listOf(34006L, 34007L),
            fillInBlankDistractors = listOf("hexadecimal", "decimal", "octal", "scientific", "infix", "prefix", "postfix", "matrix", "vector", "bracket", "dot", "arrow", "musical", "chess", "phonetic", "fraction"),
            quizConflicts = listOf(34009L)),

        // ── tech_protocols (5) ────────────────────────────────────────────

        WordEntity(id = 34011, setId = 340, languagePair = "en-ru", rarity = "EPIC",
            original = "handshake", transliteration = "[ˈhændˌʃeɪk]", translation = "рукопожатие (протокола)",
            definition = "An opening exchange of messages where two systems agree on rules of a session.",
            definitionNative = "Начальный обмен сообщениями, где две системы договариваются о правилах сеанса.",
            example = "During the TLS handshake, the browser and server agree on encryption keys.",
            exampleNative = "Во время TLS handshake браузер и сервер согласуют ключи шифрования.",
            pos = "noun", semanticGroup = "tech_protocols", fillInBlankExclusions = listOf(34012L, 34013L),
            fillInBlankDistractors = listOf("timeout", "payload", "deadlock", "logout", "rollback", "reboot", "outage", "backup", "crash", "shutdown", "overflow", "breakpoint", "loop", "screenshot", "keystroke", "printout")),

        WordEntity(id = 34012, setId = 340, languagePair = "en-ru", rarity = "EPIC",
            original = "payload", transliteration = "[ˈpeɪˌloʊd]", translation = "полезная нагрузка (данные сообщения)",
            definition = "The actual data carried inside a network packet or message, minus the headers.",
            definitionNative = "Содержимое сетевого пакета — то, ради чего его шлют, без служебных заголовков.",
            example = "The headers say where the packet goes, and the payload carries the actual data.",
            exampleNative = "Заголовки говорят, куда идёт пакет, а payload несёт сами данные.",
            pos = "noun", semanticGroup = "tech_protocols", fillInBlankExclusions = listOf(34011L, 34013L),
            fillInBlankDistractors = listOf("checksum", "timestamp", "firewall", "handshake", "timeout", "password", "compiler", "hypervisor", "semaphore", "mutex", "lambda", "closure", "cursor", "keyboard", "screen", "kernel", "debugger", "breakpoint"),
            quizConflicts = listOf(34018L)),

        WordEntity(id = 34013, setId = 340, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "deprecation", transliteration = "[ˌdɛprɪˈkeɪʃən]", translation = "вывод из употребления (объявление устаревшим)",
            definition = "An official notice that a feature still works but should no longer be used.",
            definitionNative = "Официальное уведомление, что возможность работает, но использовать её не стоит.",
            example = "The official deprecation of the old function gives developers time to move to the new one.",
            exampleNative = "Официальный deprecation старой функции даёт разработчикам время перейти на новую.",
            pos = "noun", semanticGroup = "tech_protocols", fillInBlankExclusions = listOf(34011L, 34012L),
            fillInBlankDistractors = listOf("compilation", "execution", "recursion", "declaration", "duplication", "optimisation", "inheritance", "indentation", "encryption", "compression", "syntax", "spelling", "popularity", "readability", "translation", "performance", "rotation"),
            quizConflicts = listOf(34006L)),

        WordEntity(id = 34014, setId = 340, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "reentrant", transliteration = "[riˈɛntrənt]", translation = "реентерабельный (безопасный для повторного входа)",
            definition = "Safe to interrupt mid-execution and call again without corrupting its own state.",
            definitionNative = "Допускающий новый запуск, пока не закончен прежний, без порчи данных.",
            example = "An interrupt may call the handler again mid-run, so its code must be reentrant.",
            exampleNative = "Прерывание может снова вызвать обработчик на полпути, поэтому его код должен быть reentrant.",
            pos = "adjective", semanticGroup = "tech_protocols", fillInBlankExclusions = listOf(34008L, 34015L, 34019L),
            fillInBlankDistractors = listOf("deprecated", "encrypted", "compressed", "obsolete", "proprietary", "verbose", "object-oriented", "buggy", "outdated", "nameless", "graphical", "visible", "random", "printable", "decorative", "multilingual", "incomplete", "experimental", "wireless"),
            quizConflicts = listOf(34008L, 34019L, 34015L)),

        WordEntity(id = 34015, setId = 340, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "thread-safe", transliteration = "[ˈθrɛd ˌseɪf]", translation = "потокобезопасный (корректный при параллельном доступе)",
            definition = "Behaving correctly even when several tasks use the same code or data at once.",
            definitionNative = "Работающий верно, даже если к данным обращаются сразу несколько задач.",
            example = "This counter is not thread-safe: two tasks updating it at once may spoil the total.",
            exampleNative = "Этот счётчик не thread-safe: две задачи, обновляя его одновременно, могут испортить итог.",
            pos = "adjective", semanticGroup = "tech_protocols", fillInBlankExclusions = listOf(34008L, 34014L, 34019L),
            fillInBlankDistractors = listOf("deprecated", "recursive", "encrypted", "NP-complete", "case-sensitive", "open-source", "object-oriented", "backward-compatible", "password-protected", "user-friendly", "wireless", "cloud-based", "self-explanatory", "battery-powered", "colour-coded", "waterproof", "browser-based", "hard-coded"),
            quizConflicts = listOf(34019L, 34020L, 34024L, 34008L, 34014L)),

        // ── tech_observability (5) ────────────────────────────────────────

        WordEntity(id = 34016, setId = 340, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "instrumentation", transliteration = "[ˌɪnstrəmɛnˈteɪʃən]", translation = "инструментирование (внедрение метрик в код)",
            definition = "Adding measuring points to a program so that it reports how it runs.",
            definitionNative = "Вставка в программу датчиков, которые сообщают, как она работает.",
            example = "We added instrumentation to the code to measure how long each request takes.",
            exampleNative = "Мы добавили в код instrumentation, чтобы измерять, сколько длится каждый запрос.",
            pos = "noun", semanticGroup = "tech_observability", fillInBlankExclusions = listOf(34017L, 34018L, 34020L),
            fillInBlankDistractors = listOf("encryption", "authentication", "recursion", "compression", "inheritance", "encapsulation", "documentation", "indentation", "validation", "localisation", "formatting", "pagination", "whitespace", "punctuation", "translation", "moderation", "typography", "decoration"),
            quizConflicts = listOf(34017L, 34018L)),

        WordEntity(id = 34017, setId = 340, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "observability", transliteration = "[əbˌzɜrvəˈbɪləti]", translation = "наблюдаемость (видимость состояния системы извне)",
            definition = "How well the inner state of a system can be inferred from its outside signals.",
            definitionNative = "Насколько легко по метрикам и логам понять, что творится внутри сервиса.",
            example = "Logs, metrics and traces give a system observability, so engineers can see why it fails.",
            exampleNative = "Логи, метрики и трассировки дают системе observability, поэтому инженеры видят, почему она сбоит.",
            pos = "noun", semanticGroup = "tech_observability", fillInBlankExclusions = listOf(34016L, 34018L, 34020L),
            fillInBlankDistractors = listOf("encryption", "compatibility", "portability", "redundancy", "latency", "bandwidth", "scalability", "concurrency", "immutability", "authentication", "compression", "inheritance", "virtualisation", "confidentiality", "anonymity", "popularity", "elegance", "randomness"),
            quizConflicts = listOf(34016L, 34018L)),

        WordEntity(id = 34018, setId = 340, languagePair = "en-ru", rarity = "EPIC",
            original = "telemetry", transliteration = "[təˈlɛmətri]", translation = "телеметрия (данные о работе системы)",
            definition = "Measurements about a system, collected automatically and sent to a distant receiver.",
            definitionNative = "Показания приборов, которые автоматически собираются и передаются на расстояние.",
            example = "The rocket sends telemetry to Earth: its speed, temperature and fuel level.",
            exampleNative = "Ракета передаёт на Землю telemetry: свою скорость, температуру и уровень топлива.",
            pos = "noun", semanticGroup = "tech_observability", fillInBlankExclusions = listOf(34016L, 34017L, 34020L),
            fillInBlankDistractors = listOf("software", "firmware", "malware", "bandwidth", "encryption", "hardware", "spam", "electricity", "cargo", "oxygen", "debris", "radiation", "gravity", "lightning", "moonlight", "astronomy", "propaganda", "music"),
            quizConflicts = listOf(34016L, 34017L, 34012L)),

        WordEntity(id = 34019, setId = 340, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "lock-free", transliteration = "[ˈlɑk ˌfri]", translation = "без блокировок (об алгоритме, структуре данных)",
            definition = "Designed so that some thread always makes progress, even if others stall.",
            definitionNative = "Такой, где хотя бы один поток всегда идёт вперёд, даже если другие застыли.",
            example = "No thread ever waits for a mutex, because this queue is lock-free.",
            exampleNative = "Ни один поток никогда не ждёт мьютекса, потому что эта очередь lock-free.",
            pos = "adjective", semanticGroup = "tech_observability", fillInBlankExclusions = listOf(34014L, 34015L),
            fillInBlankDistractors = listOf("encrypted", "compressed", "recursive", "NP-complete", "double-ended", "case-sensitive", "object-oriented", "open-source", "password-protected", "cloud-based", "user-friendly", "alphabetical", "hard-coded", "browser-based", "self-hosted", "proprietary", "colour-coded"),
            quizConflicts = listOf(34020L, 34024L, 34025L, 34014L, 34015L)),

        WordEntity(id = 34020, setId = 340, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "mutex", transliteration = "[ˈmjuːtɛks]", translation = "мьютекс (объект взаимного исключения)",
            definition = "A lock that lets only one thread enter a protected section at a time.",
            definitionNative = "Замок, пускающий в защищённый участок только один поток за раз.",
            example = "Only the thread holding the mutex may write; the others have to wait.",
            exampleNative = "Писать может только поток, который держит mutex, а остальным приходится ждать.",
            pos = "noun", semanticGroup = "tech_observability", fillInBlankExclusions = listOf(34018L, 34024L),
            fillInBlankDistractors = listOf("payload", "lambda", "closure", "compiler", "checksum", "handshake", "kernel", "deadlock", "hypervisor", "breakpoint", "debugger", "timestamp", "cursor", "router", "header", "comment", "server", "firewall"),
            quizConflicts = listOf(34024L, 34025L, 34019L, 34015L)),

        // ── tech_infrastructure (5) ───────────────────────────────────────

        WordEntity(id = 34021, setId = 340, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "orchestration", transliteration = "[ˌɔrkəˈstreɪʃən]", translation = "оркестрация (координация работы сервисов)",
            definition = "Coordinated automation that schedules, scales and connects many running services.",
            definitionNative = "Автоматическое управление контейнерами: запуск, масштабирование и связь между ними.",
            example = "In a cluster, container orchestration restarts failed services and balances the load.",
            exampleNative = "В кластере orchestration контейнеров перезапускает упавшие сервисы и распределяет нагрузку.",
            pos = "noun", semanticGroup = "tech_infrastructure", fillInBlankExclusions = listOf(34022L, 34023L, 34024L, 34025L),
            fillInBlankDistractors = listOf("encryption", "compression", "serialisation", "deprecation", "indexing", "debugging", "compilation", "encoding", "hashing", "parsing", "inheritance", "encapsulation", "sorting", "labelling", "recycling", "painting", "packaging", "rental"),
            quizConflicts = listOf(34022L, 34023L)),

        WordEntity(id = 34022, setId = 340, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "Kubernetes", transliteration = "[ˌkuːbərˈnɛtəs]", translation = "Кубернетес (платформа оркестрации контейнеров)",
            definition = "An open-source platform that runs and manages containerised workloads at scale.",
            definitionNative = "Открытая система, которая сама запускает, масштабирует и чинит сервисы на кластере.",
            example = "If a container crashes, Kubernetes automatically starts a new one on a healthy server.",
            exampleNative = "Если контейнер падает, Kubernetes автоматически запускает новый на исправном сервере.",
            pos = "noun", semanticGroup = "tech_infrastructure", fillInBlankExclusions = listOf(34021L, 34023L, 34024L, 34025L),
            fillInBlankDistractors = listOf("JavaScript", "Python", "MySQL", "Git", "Android", "Java", "HTML", "Photoshop", "Excel", "PowerPoint", "Bluetooth", "Firefox", "Chrome", "Safari", "Skype", "WhatsApp", "Wikipedia", "Gmail"),
            quizConflicts = listOf(34021L, 34023L)),

        WordEntity(id = 34023, setId = 340, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "hypervisor", transliteration = "[ˈhaɪpərˌvaɪzər]", translation = "гипервизор (управляющий виртуальными машинами)",
            definition = "A control layer that runs many isolated virtual machines on one physical host.",
            definitionNative = "Программа, благодаря которой на одном сервере живут несколько гостевых систем.",
            example = "One hypervisor can run both Windows and Linux virtual machines on the same server.",
            exampleNative = "Один hypervisor может запускать виртуальные машины и с Windows, и с Linux на одном сервере.",
            pos = "noun", semanticGroup = "tech_infrastructure", fillInBlankExclusions = listOf(34021L, 34022L, 34024L, 34025L),
            quizConflicts = listOf(34021L, 34022L),
            fillInBlankDistractors = listOf("compiler", "mutex", "semaphore", "debugger", "firewall", "protocol", "database", "closure", "payload", "checksum", "packet", "browser", "spreadsheet", "password", "printer", "keyboard", "antivirus")),

        WordEntity(id = 34024, setId = 340, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "semaphore", transliteration = "[ˈsɛməˌfɔr]", translation = "семафор (счётный примитив синхронизации)",
            definition = "A counter primitive that limits how many threads may enter a shared resource.",
            definitionNative = "Средство, которое ограничивает число потоков, одновременно занимающих общий ресурс.",
            example = "Our semaphore lets five threads use the resource at once; the sixth must wait.",
            exampleNative = "Наш semaphore пускает к ресурсу сразу пять потоков, а шестой должен ждать.",
            pos = "noun", semanticGroup = "tech_infrastructure", fillInBlankExclusions = listOf(34022L, 34023L, 34025L),
            fillInBlankDistractors = listOf("compiler", "payload", "lambda", "debugger", "checksum", "closure", "deadlock", "handshake", "breakpoint", "timestamp", "hypervisor", "packet", "variable", "cursor", "password", "comment", "keyboard", "header"),
            quizConflicts = listOf(34025L, 34019L, 34020L, 34015L)),

        WordEntity(id = 34025, setId = 340, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "deadlock", transliteration = "[ˈdɛdˌlɑk]", translation = "взаимная блокировка (потоков, ждущих друг друга)",
            definition = "A frozen state where threads wait forever, each needing a resource held by another.",
            definitionNative = "Зависание, при котором две задачи держат нужное соседу и ни одна не уступает.",
            example = "Each thread is waiting for the other, so the program is stuck in a deadlock.",
            exampleNative = "Каждый поток ждёт другого, поэтому программа застряла в deadlock.",
            pos = "noun", semanticGroup = "tech_infrastructure", fillInBlankExclusions = listOf(34021L, 34022L, 34023L, 34024L),
            fillInBlankDistractors = listOf("payload", "lambda", "closure", "checksum", "protocol", "compiler", "packet", "firewall", "header", "debugger", "database", "browser", "folder", "password", "spreadsheet", "comment", "pixel", "keyboard", "router", "cookie"),
            quizConflicts = listOf(34024L, 34019L, 34020L, 34006L)),
    )
}
