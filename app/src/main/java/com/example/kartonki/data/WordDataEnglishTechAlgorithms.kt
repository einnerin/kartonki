package com.example.kartonki.data

import com.example.kartonki.data.db.entity.WordEntity
import com.example.kartonki.data.db.entity.WordSetEntity

/**
 * English vocabulary — set 464.
 * Технологии: базовые структуры данных и алгоритмы — то, что изучают на первом
 * курсе CS (L3 / RARE + EPIC).
 *
 * Расширение темы «Технологии». Дополняет:
 *   - 18         (L1) — базовые гаджеты.
 *   - 234        (L2) — повседневная IT-лексика.
 *   - 235        (L3) — программирование и кибербезопасность RARE+EPIC.
 *   - 247        (L4) — продвинутая разработка.
 *   - 249        (L2) — геймерская лексика.
 *   - 340        (L5) — теоретические термины (monad, lambda, NP-complete, big-O).
 *
 * Подтема — CS fundamentals: структуры данных, алгоритмы сортировки и поиска,
 * базовые концепции сложности и низкоуровневые понятия времени выполнения.
 * Пять семантических групп:
 *   tech_algo_structures_linear     — array, linked list, stack, heap, deque
 *   tech_algo_structures_nonlinear  — node, graph, hash table, pointer, tuple
 *   tech_algo_sorting_search        — sorting, binary search, traversal, lookup, quicksort
 *   tech_algo_concepts              — complexity, runtime, dynamic programming,
 *                                     greedy algorithm, brute force, encapsulation
 *   tech_algo_lowlevel              — race condition, syscall, stack frame, abstract class
 *
 * Исключены дубли:
 *   - cache, debug, compiler, recursion, polymorphism, kernel, latency,
 *     binary, throughput, jitter — setId 235.
 *   - memoization, mutex, deadlock, big-O, monad, functor, currying, closure,
 *     lambda, NP-complete, halting, idempotent, handshake, payload,
 *     deprecation, reentrant, thread-safe, instrumentation, observability,
 *     telemetry, lock-free, orchestration, kubernetes, hypervisor,
 *     semaphore — setId 340.
 *   - algorithm, interface — setId 39.
 *   - tree, leaf — setId 208 (gardening).
 *   - dictionary — setId 15 (school).
 *   - queue — setId 25 (verb «стоять в очереди») и shopping L1 (noun «очередь»).
 *   - fork — setId Batch10 («вилка»).
 *   - thread — setId Batch5 («тред цепочки сообщений»).
 *   - abstraction — setId Batch5.
 *   - reference — setId Batch4 («рекомендация»).
 *   - inheritance — setId Batch13 («наследство имущества»).
 *   - iteration — setId 303 (boardgame design).
 *   - indexing — setId InternetL3.
 *   - hashing — setId InternetL4.
 *   - garbage collection — setId CityLifeL3 («вывоз мусора»).
 *
 * Word IDs: 46401..46425 (setId × 100 + position).
 */
object WordDataEnglishTechAlgorithms {

    val sets = listOf(
        WordSetEntity(
            id = 464,
            name = "Технологии",
            description = "Структуры данных и алгоритмы",
            languagePair = "en-ru",
            orderIndex = 464,
            topic = "Технологии",
            level = 3,
        ),
    )

    val words = listOf(

        // ── tech_algo_structures_linear (линейные структуры данных) ───────────
        WordEntity(
            id = 46401, original = "array", transliteration = "[əˈreɪ]", translation = "массив",
            definition = "An ordered container that stores items of the same type in fixed numbered slots, accessed by index.",
            definitionNative = "Упорядоченный контейнер: хранит элементы одного типа в фиксированных пронумерованных ячейках, доступ по индексу.",
            example = "To get the fifth element of the array, just use its index.",
            exampleNative = "Чтобы получить пятый элемент array, просто укажите его индекс.",
            rarity = "RARE", setId = 464, languagePair = "en-ru", pos = "noun",
            semanticGroup = "tech_algo_structures_linear", fillInBlankExclusions = listOf(46402L, 46403L, 46404L, 46405L),
            fillInBlankDistractors = listOf("pointer", "loop", "function", "variable", "compiler", "constant", "operator", "boolean", "comment", "thread", "bug", "condition", "password", "server", "browser", "keyboard", "folder"),
            quizConflicts = listOf(46408L, 46402L, 46404L, 46410L)),
        WordEntity(
            id = 46402, original = "linked list", transliteration = "[lɪŋkt lɪst]", translation = "связный список",
            definition = "A chain of nodes, each holding a value and a pointer to the next one in the sequence.",
            definitionNative = "Цепочка узлов: каждый хранит значение и указатель на следующий узел в последовательности.",
            example = "In a linked list, each element points to the next one, like carriages in a train.",
            exampleNative = "В linked list каждый элемент указывает на следующий, как вагоны в поезде.",
            rarity = "EPIC", setId = 464, languagePair = "en-ru", pos = "noun",
            semanticGroup = "tech_algo_structures_linear", fillInBlankExclusions = listOf(46401L, 46403L, 46404L, 46405L),
            fillInBlankDistractors = listOf("stack frame", "binary search", "race condition", "greedy algorithm", "while loop", "function call", "boolean value", "data type", "source file", "variable", "compiler", "command line", "password", "firewall", "search engine", "text editor", "web browser"),
            quizConflicts = listOf(46401L, 46403L, 46405L, 46406L, 46407L)),
        WordEntity(
            id = 46403, original = "stack", transliteration = "[stæk]", translation = "стек",
            definition = "A last-in, first-out container where you push items on top and pop the most recent one off first.",
            definitionNative = "Контейнер LIFO: элементы кладутся сверху, и первым достаётся самый последний положенный.",
            example = "A stack works like a pile of plates: the last item added comes off first.",
            exampleNative = "По принципу стопки тарелок работает stack: последний добавленный элемент снимают первым.",
            rarity = "RARE", setId = 464, languagePair = "en-ru", pos = "noun",
            semanticGroup = "tech_algo_structures_linear", fillInBlankExclusions = listOf(46401L, 46402L, 46404L, 46405L),
            fillInBlankDistractors = listOf("queue", "graph", "hash table", "pointer", "loop", "binary search", "variable", "function", "compiler", "constant", "boolean", "database", "password", "server", "network", "class", "browser"),
            quizConflicts = listOf(46424L, 46402L, 46404L, 46405L)),
        WordEntity(
            id = 46404, original = "heap", transliteration = "[hiːp]", translation = "куча",
            definition = "A tree-shaped structure that always keeps the smallest or largest item at the top, ready to come out first.",
            definitionNative = "Древовидный контейнер: всегда держит наверху минимум или максимум — нужен для быстрой выборки по приоритету.",
            example = "A heap always keeps its largest or smallest element at the top, ready to be removed.",
            exampleNative = "В любой момент heap держит наверху самый большой или самый маленький элемент, готовый к извлечению.",
            rarity = "EPIC", setId = 464, languagePair = "en-ru", pos = "noun",
            semanticGroup = "tech_algo_structures_linear", fillInBlankExclusions = listOf(46401L, 46402L, 46403L, 46405L),
            quizConflicts = listOf(46401L, 46403L, 46405L),
            fillInBlankDistractors = listOf("graph", "linked list", "tuple", "hash table", "pointer", "string", "loop", "function", "variable", "compiler", "constant", "class", "thread", "database", "boolean")),
        WordEntity(
            id = 46405, original = "deque", transliteration = "[dek]", translation = "двусторонняя очередь",
            definition = "A container that lets you add or remove items at the front and the back.",
            definitionNative = "Контейнер, в котором элементы добавляют и убирают как в начале, так и в конце.",
            example = "Unlike an ordinary queue, a deque lets you add and remove items at both ends.",
            exampleNative = "В отличие от обычной очереди, deque позволяет добавлять и убирать элементы с обоих концов.",
            rarity = "EPIC", setId = 464, languagePair = "en-ru", pos = "noun",
            semanticGroup = "tech_algo_structures_linear", fillInBlankExclusions = listOf(46401L, 46402L, 46403L, 46404L),
            fillInBlankDistractors = listOf("stack", "hash table", "tuple", "graph", "heap", "pointer", "binary search", "constant", "loop", "function", "boolean", "compiler", "class", "variable", "thread", "lookup", "syscall"),
            quizConflicts = listOf(46402L, 46403L, 46404L)),

        // ── tech_algo_structures_nonlinear (нелинейные структуры) ─────────────
        WordEntity(
            id = 46406, original = "node", transliteration = "[noʊd]", translation = "узел",
            definition = "A single unit inside a tree, graph or linked list that stores one value plus links to its neighbours.",
            definitionNative = "Одна ячейка дерева, графа или связного списка: хранит значение плюс ссылки на соседей.",
            example = "The top node of a tree is called the root, and the others lie below it.",
            exampleNative = "Верхний node дерева называют корнем, а остальные лежат ниже.",
            rarity = "RARE", setId = 464, languagePair = "en-ru", pos = "noun",
            semanticGroup = "tech_algo_structures_nonlinear", fillInBlankExclusions = listOf(46407L, 46408L, 46409L, 46410L),
            fillInBlankDistractors = listOf("graph", "stack", "array", "pointer", "queue", "loop", "variable", "function", "algorithm", "thread", "string", "constant", "compiler", "password", "server", "boolean", "lookup"),
            quizConflicts = listOf(46409L, 46402L, 46407L)),
        WordEntity(
            id = 46407, original = "graph", transliteration = "[ɡræf]", translation = "граф",
            definition = "A network of nodes connected by edges, used to model anything from road maps to social-media friendships.",
            definitionNative = "Сеть узлов, соединённых рёбрами: моделирует что угодно от дорожной карты до дружбы в соцсетях.",
            example = "In this graph, cities are nodes and the roads between them are edges.",
            exampleNative = "В этом graph города — узлы, а дороги между ними — рёбра.",
            rarity = "RARE", setId = 464, languagePair = "en-ru", pos = "noun",
            semanticGroup = "tech_algo_structures_nonlinear", fillInBlankExclusions = listOf(46406L, 46408L, 46409L, 46410L),
            fillInBlankDistractors = listOf("array", "stack", "queue", "tuple", "string", "hash table", "pointer", "loop", "variable", "function", "constant", "boolean", "lookup", "thread", "compiler", "class", "password"),
            quizConflicts = listOf(46402L, 46406L)),
        WordEntity(
            id = 46408, original = "hash table", transliteration = "[hæʃ ˈteɪbəl]", translation = "хеш-таблица",
            definition = "A store of key–value pairs that calculates where each one is kept, giving near-instant access.",
            definitionNative = "Хранилище пар «ключ — значение»: место каждой пары вычисляют по ключу, и доступ почти мгновенный.",
            example = "A hash table stores key–value pairs and finds a value by its key almost instantly.",
            exampleNative = "Пары «ключ — значение» хранит hash table, и значение по ключу она находит почти мгновенно.",
            rarity = "RARE", setId = 464, languagePair = "en-ru", pos = "noun",
            semanticGroup = "tech_algo_structures_nonlinear", fillInBlankExclusions = listOf(46406L, 46407L, 46409L, 46410L),
            fillInBlankDistractors = listOf("linked list", "stack frame", "binary search", "greedy algorithm", "race condition", "pointer", "stack", "graph", "syscall", "while loop", "for loop", "data type", "function call", "compiler", "boolean", "text editor", "syntax error"),
            quizConflicts = listOf(46401L, 46414L)),
        WordEntity(
            id = 46409, original = "pointer", transliteration = "[ˈpɔɪntər]", translation = "указатель",
            definition = "A variable that stores the memory address of another value rather than the value itself.",
            definitionNative = "Переменная, хранящая адрес другого значения в памяти, а не само значение.",
            example = "The pointer holds the memory address of a variable, not the variable itself.",
            exampleNative = "Адрес переменной в памяти, а не саму переменную, хранит pointer.",
            rarity = "RARE", setId = 464, languagePair = "en-ru", pos = "noun",
            semanticGroup = "tech_algo_structures_nonlinear", fillInBlankExclusions = listOf(46406L, 46407L, 46408L, 46410L),
            fillInBlankDistractors = listOf("loop", "function", "algorithm", "compiler", "boolean", "recursion", "traversal", "operator", "class", "runtime", "comment", "keyword", "condition", "statement", "browser", "password", "bug"),
            quizConflicts = listOf(46406L)),
        WordEntity(
            id = 46410, original = "tuple", transliteration = "[ˈtuːpəl]", translation = "кортеж",
            definition = "A small fixed-size group of values, often of different types, treated as a single immutable record.",
            definitionNative = "Маленькая группа значений фиксированной длины, часто разных типов: воспринимается как одна неизменяемая запись.",
            example = "A point is stored as a tuple of two numbers, x and y, that never change.",
            exampleNative = "Точка хранится как tuple из двух чисел, x и y, который нельзя изменить.",
            rarity = "EPIC", setId = 464, languagePair = "en-ru", pos = "noun",
            semanticGroup = "tech_algo_structures_nonlinear", fillInBlankExclusions = listOf(46406L, 46407L, 46408L, 46409L),
            fillInBlankDistractors = listOf("loop", "pointer", "compiler", "thread", "syscall", "boolean", "runtime", "traversal", "bug", "keyword", "debugger", "server", "browser", "breakpoint", "framework", "race condition"),
            quizConflicts = listOf(46401L)),

        // ── tech_algo_sorting_search (сортировка и поиск) ─────────────────────
        WordEntity(
            id = 46411, original = "sorting", transliteration = "[ˈsɔːrtɪŋ]", translation = "сортировка",
            definition = "The act of arranging items in a chosen order — ascending, alphabetical or by any custom rule.",
            definitionNative = "Расстановка элементов в выбранном порядке: по возрастанию, алфавиту или любому собственному правилу.",
            example = "Thanks to sorting, the names in the list now run alphabetically from A to Z.",
            exampleNative = "Благодаря sorting имена в списке теперь идут по алфавиту от А до Я.",
            rarity = "RARE", setId = 464, languagePair = "en-ru", pos = "noun",
            semanticGroup = "tech_algo_sorting_search", fillInBlankExclusions = listOf(46412L, 46413L, 46414L, 46415L),
            fillInBlankDistractors = listOf("hashing", "traversal", "compression", "encryption", "encapsulation", "caching", "compiling", "multithreading", "deletion", "copying", "printing", "downloading", "scanning", "rebooting", "logging", "typing", "streaming"),
            quizConflicts = listOf(46412L, 46415L)),
        WordEntity(
            id = 46412, original = "binary search", transliteration = "[ˈbaɪnəri sɜːrtʃ]", translation = "двоичный поиск",
            definition = "A way to find an item in sorted data by repeatedly cutting the range in half.",
            definitionNative = "Способ найти элемент в упорядоченном списке: на каждом шаге половину вариантов отбрасывают.",
            example = "A binary search cuts the sorted list in half at each step to find the number.",
            exampleNative = "На каждом шаге binary search делит отсортированный список пополам, чтобы найти число.",
            rarity = "RARE", setId = 464, languagePair = "en-ru", pos = "noun",
            semanticGroup = "tech_algo_sorting_search", fillInBlankExclusions = listOf(46411L, 46413L, 46414L, 46415L),
            fillInBlankDistractors = listOf("linear search", "hash table", "linked list", "stack frame", "race condition", "bubble sort", "full traversal", "function call", "data type", "syntax error", "memory leak", "system call", "command line", "text editor", "hard drive", "web page", "spell checker"),
            quizConflicts = listOf(46411L, 46413L, 46414L, 46415L, 46420L)),
        WordEntity(
            id = 46413, original = "traversal", transliteration = "[trəˈvɜːrsəl]", translation = "обход",
            definition = "The act of visiting every element of a tree, graph or list in some defined order.",
            definitionNative = "Посещение каждого элемента дерева, графа или списка в каком-то заданном порядке.",
            example = "One traversal of the tree visits every node exactly once and prints its value.",
            exampleNative = "За один traversal дерева каждый узел посещают ровно один раз и выводят его значение.",
            rarity = "RARE", setId = 464, languagePair = "en-ru", pos = "noun",
            semanticGroup = "tech_algo_sorting_search", fillInBlankExclusions = listOf(46411L, 46412L, 46414L, 46415L),
            fillInBlankDistractors = listOf("pointer", "stack", "array", "lookup", "queue", "tuple", "string", "class", "branch", "edge", "leaf", "root", "rotation", "diagram", "sketch", "constant", "picture"),
            quizConflicts = listOf(46412L, 46414L, 46420L)),
        WordEntity(
            id = 46414, original = "lookup", transliteration = "[ˈlʊkˌʌp]", translation = "поиск по ключу",
            definition = "The single operation of finding a value by its key inside a table or map.",
            definitionNative = "Одна операция: достать нужное значение из таблицы по его имени или номеру.",
            example = "A single lookup by key in the hash table returns the phone number at once.",
            exampleNative = "Один-единственный lookup по ключу в хеш-таблице сразу возвращает номер телефона.",
            rarity = "RARE", setId = 464, languagePair = "en-ru", pos = "noun",
            semanticGroup = "tech_algo_sorting_search", fillInBlankExclusions = listOf(46411L, 46412L, 46413L, 46415L),
            fillInBlankDistractors = listOf("node", "pointer", "loop", "tuple", "stack", "graph", "array", "variable", "compiler", "bug", "class", "comment", "keyword", "breakpoint", "backup", "reboot", "password"),
            quizConflicts = listOf(46408L, 46412L, 46413L)),
        WordEntity(
            id = 46415, original = "quicksort", transliteration = "[ˈkwɪkˌsɔːrt]", translation = "быстрая сортировка",
            definition = "Ordering data by splitting it around a pivot and repeating this on each part.",
            definitionNative = "Метод упорядочивания: данные делят вокруг опорного элемента и так же поступают с каждой частью.",
            example = "First, quicksort picks a pivot, then splits the numbers into smaller and larger ones.",
            exampleNative = "Сначала quicksort выбирает опорный элемент, а затем делит числа на меньшие и большие.",
            rarity = "EPIC", setId = 464, languagePair = "en-ru", pos = "noun",
            semanticGroup = "tech_algo_sorting_search", fillInBlankExclusions = listOf(46411L, 46412L, 46413L, 46414L),
            quizConflicts = listOf(46418L, 46411L, 46412L),
            fillInBlankDistractors = listOf("bubble sort", "merge sort", "insertion sort", "linear search", "brute force", "dynamic programming", "hashing", "recursion", "encapsulation", "inheritance", "encryption", "compression", "caching", "multithreading", "debugging", "garbage collection")),

        // ── tech_algo_concepts (концепции и парадигмы) ────────────────────────
        WordEntity(
            id = 46416, original = "complexity", transliteration = "[kəmˈpleksəti]", translation = "сложность",
            definition = "A measure of how the time or memory needed by an algorithm grows with the input size.",
            definitionNative = "Оценка того, как растут время или память, нужные алгоритму, с увеличением размера входа.",
            example = "This algorithm has linear complexity: twice as much data takes twice as much time.",
            exampleNative = "У этого алгоритма линейная complexity: на вдвое больший объём данных уходит вдвое больше времени.",
            rarity = "RARE", setId = 464, languagePair = "en-ru", pos = "noun",
            semanticGroup = "tech_algo_concepts", fillInBlankExclusions = listOf(46417L, 46418L, 46419L, 46420L, 46421L),
            fillInBlankDistractors = listOf("encapsulation", "inheritance", "encryption", "sorting", "syntax", "abstraction", "compression", "concurrency", "security", "storage", "software", "hardware", "debugging", "accuracy", "reliability", "spelling", "popularity"),
            quizConflicts = listOf(46417L)),
        WordEntity(
            id = 46417, original = "runtime", transliteration = "[ˈrʌnˌtaɪm]", translation = "время выполнения",
            definition = "The number of seconds, minutes or hours a program needs to finish its job.",
            definitionNative = "Сколько секунд, минут или часов программа работает от запуска до завершения.",
            example = "Caching cut the program's runtime from forty seconds to just six.",
            exampleNative = "Кеширование сократило runtime программы с сорока секунд всего до шести.",
            rarity = "RARE", setId = 464, languagePair = "en-ru", pos = "noun",
            semanticGroup = "tech_algo_concepts", fillInBlankExclusions = listOf(46416L, 46418L, 46419L, 46420L, 46421L),
            fillInBlankDistractors = listOf("complexity", "source code", "memory", "syntax", "encapsulation", "compiler", "interface", "storage", "encryption", "version", "documentation", "security", "database", "installer", "password", "icon", "menu"),
            quizConflicts = listOf(46416L)),
        WordEntity(
            id = 46418, original = "dynamic programming", transliteration = "[daɪˈnæmɪk ˈproʊɡræmɪŋ]", translation = "динамическое программирование",
            definition = "An approach that solves complex problems by storing answers to smaller overlapping sub-problems and reusing them.",
            definitionNative = "Подход к решению сложных задач: ответы на меньшие пересекающиеся подзадачи запоминаются и переиспользуются.",
            example = "With dynamic programming, you solve each small subproblem once, save the answer and reuse it.",
            exampleNative = "При dynamic programming каждую маленькую подзадачу решают один раз, сохраняют ответ и используют его снова.",
            rarity = "EPIC", setId = 464, languagePair = "en-ru", pos = "noun",
            semanticGroup = "tech_algo_concepts", fillInBlankExclusions = listOf(46416L, 46417L, 46419L, 46420L, 46421L),
            fillInBlankDistractors = listOf("brute force", "binary search", "linear search", "bubble sort", "pair programming", "encapsulation", "inheritance", "garbage collection", "data encryption", "data compression", "random guessing", "version control", "load balancing", "manual testing", "touch typing", "screen sharing", "web design"),
            quizConflicts = listOf(46419L, 46420L, 46415L)),
        WordEntity(
            id = 46419, original = "greedy algorithm", transliteration = "[ˈɡriːdi ˈælɡəˌrɪðəm]", translation = "жадный алгоритм",
            definition = "A method that makes the locally best choice at each step in the hope of reaching a good global answer.",
            definitionNative = "Метод, который на каждом шаге берёт локально лучший вариант в надежде получить хороший общий ответ.",
            example = "At every step, a greedy algorithm takes the best option available and never looks back.",
            exampleNative = "На каждом шаге greedy algorithm берёт лучший из доступных вариантов и никогда не возвращается назад.",
            rarity = "EPIC", setId = 464, languagePair = "en-ru", pos = "noun",
            semanticGroup = "tech_algo_concepts", fillInBlankExclusions = listOf(46416L, 46417L, 46418L, 46420L, 46421L),
            fillInBlankDistractors = listOf("binary search", "linear search", "random search", "bubble sort", "linked list", "hash table", "stack frame", "race condition", "syntax error", "data type", "lookup table", "full traversal", "compiler", "text editor", "database query", "file system", "boolean value"),
            quizConflicts = listOf(46418L, 46420L)),
        WordEntity(
            id = 46420, original = "brute force", transliteration = "[bruːt fɔːrs]", translation = "полный перебор",
            definition = "A straightforward approach that tries every possible option until the correct one shows up.",
            definitionNative = "Прямолинейный подход: пробуем все возможные варианты по очереди, пока не найдётся правильный.",
            example = "The program cracked the code by brute force, trying every combination from 0000 to 9999.",
            exampleNative = "Программа взломала код с помощью brute force, пробуя каждую комбинацию от 0000 до 9999.",
            rarity = "EPIC", setId = 464, languagePair = "en-ru", pos = "noun",
            semanticGroup = "tech_algo_concepts", fillInBlankExclusions = listOf(46416L, 46417L, 46418L, 46419L, 46421L),
            fillInBlankDistractors = listOf("dynamic programming", "quicksort", "bubble sort", "sorting", "encapsulation", "inheritance", "abstraction", "compression", "encryption", "indentation", "garbage collection", "version control", "load balancing", "autocorrect", "translation", "spell check", "web design"),
            quizConflicts = listOf(46418L, 46419L, 46412L, 46413L)),
        WordEntity(
            id = 46421, original = "encapsulation", transliteration = "[ɪnˌkæpsjəˈleɪʃən]", translation = "инкапсуляция",
            definition = "The OOP practice of hiding an object's internal data behind a clean public interface.",
            definitionNative = "Практика ООП: внутренние данные объекта скрыты за чистым внешним интерфейсом.",
            example = "Thanks to encapsulation, other classes cannot touch the object's private data directly.",
            exampleNative = "Благодаря encapsulation другие классы не могут напрямую трогать закрытые данные объекта.",
            rarity = "EPIC", setId = 464, languagePair = "en-ru", pos = "noun",
            semanticGroup = "tech_algo_concepts", fillInBlankExclusions = listOf(46416L, 46417L, 46418L, 46419L, 46420L),
            fillInBlankDistractors = listOf("inheritance", "polymorphism", "recursion", "iteration", "overloading", "concurrency", "dynamic programming", "garbage collection", "sorting", "compression", "compilation", "debugging", "caching", "hashing", "brute force", "indentation", "multitasking"),
            quizConflicts = listOf(46425L)),

        // ── tech_algo_lowlevel (низкоуровневые понятия времени выполнения) ────
        WordEntity(
            id = 46422, original = "race condition", transliteration = "[reɪs kənˈdɪʃən]", translation = "состояние гонки",
            definition = "A bug where the result depends on the unpredictable order in which threads happen to run.",
            definitionNative = "Баг, при котором результат зависит от непредсказуемого порядка выполнения потоков.",
            example = "Two threads updated the counter at once, and this race condition spoiled the result.",
            exampleNative = "Два потока одновременно обновили счётчик, и это race condition испортило результат.",
            rarity = "EPIC", setId = 464, languagePair = "en-ru", pos = "noun",
            semanticGroup = "tech_algo_lowlevel", fillInBlankExclusions = listOf(46423L, 46424L, 46425L),
            fillInBlankDistractors = listOf("stack frame", "hash table", "abstract class", "linked list", "binary search", "greedy algorithm", "data type", "lookup table", "compiler", "tuple", "file name", "source file", "text editor", "search engine", "web page", "password", "user manual")),
        WordEntity(
            id = 46423, original = "syscall", transliteration = "[ˈsɪsˌkɔːl]", translation = "системный вызов",
            definition = "A program's request to the kernel, for example to read a file or open a socket.",
            definitionNative = "Запрос программы к ядру ОС: например, прочитать файл или открыть сокет.",
            example = "The program makes a syscall to ask the kernel to open a file.",
            exampleNative = "Программа делает syscall, чтобы попросить ядро открыть файл.",
            rarity = "EPIC", setId = 464, languagePair = "en-ru", pos = "noun",
            semanticGroup = "tech_algo_lowlevel", fillInBlankExclusions = listOf(46422L, 46424L, 46425L),
            fillInBlankDistractors = listOf("loop", "pointer", "stack", "queue", "tuple", "hash table", "graph", "stack frame", "class", "variable", "node", "breakpoint", "backup", "database", "bug", "password", "screenshot")),
        WordEntity(
            id = 46424, original = "stack frame", transliteration = "[stæk freɪm]", translation = "кадр стека",
            definition = "A chunk of memory holding one function's local variables and return address while it runs.",
            definitionNative = "Участок памяти, где лежат локальные переменные одной функции и адрес возврата.",
            example = "Each function call gets its own stack frame with its local variables and return address.",
            exampleNative = "Каждый вызов функции получает собственный stack frame с локальными переменными и адресом возврата.",
            rarity = "EPIC", setId = 464, languagePair = "en-ru", pos = "noun",
            semanticGroup = "tech_algo_lowlevel", fillInBlankExclusions = listOf(46422L, 46423L, 46425L),
            fillInBlankDistractors = listOf("hash table", "linked list", "abstract class", "binary search", "race condition", "greedy algorithm", "syscall", "data type", "compiler", "database", "web page", "user account", "text editor", "file name", "operating system", "search engine", "web server"),
            quizConflicts = listOf(46403L)),
        WordEntity(
            id = 46425, original = "abstract class", transliteration = "[ˈæbstrækt klæs]", translation = "абстрактный класс",
            definition = "A template in code that cannot make objects itself; other types have to inherit from it.",
            definitionNative = "Шаблон в коде, по которому нельзя создать объект напрямую — только через наследников.",
            example = "You cannot create objects of the abstract class Shape, only of its children Circle and Square.",
            exampleNative = "Нельзя создать объекты самого abstract class Shape — только его потомков Circle и Square.",
            rarity = "EPIC", setId = 464, languagePair = "en-ru", pos = "noun",
            semanticGroup = "tech_algo_lowlevel", fillInBlankExclusions = listOf(46422L, 46423L, 46424L),
            fillInBlankDistractors = listOf("hash table", "linked list", "stack frame", "binary search", "greedy algorithm", "race condition", "function", "method", "variable", "pointer", "array", "constant", "loop", "string", "operator", "source file", "folder"),
            quizConflicts = listOf(46421L)),
    )
}
