package com.example.kartonki.data

import com.example.kartonki.data.db.entity.WordEntity
import com.example.kartonki.data.db.entity.WordSetEntity

/**
 * English vocabulary — Наука (level 1).
 *
 * Set 324: «Наука» — основы для повседневных разговоров о школьных
 * предметах, простых опытах и устройстве мира (L1 / COMMON+UNCOMMON).
 *
 * Дополняет уже существующие сеты темы «Наука»:
 *   - Set 37  (WordDataEnglish.kt)         — L2 (базовая научная лексика).
 *   - Set 55  (WordDataEnglish.kt)         — L3 (продвинутая лексика).
 *   - Set 70, 72, 73, 74 (WordDataEnglish.kt) — L4 (управление, процессы, термины).
 *   - Set 216 (WordDataEnglishExpanded.kt) — L3 (космос и небесные тела).
 *   - Set 218 (WordDataEnglishExpanded.kt) — L3 (числа и фигуры).
 *   - Set 219 (WordDataEnglishExpanded.kt) — L2 (химия — базовые понятия).
 *   - Set 248 (WordDataEnglishExpanded.kt) — L4 (химия — углублённая).
 *
 * Слова setId=324 не пересекаются ни с одним из этих наборов (проверено grep
 * по setId=37/55/70/72/73/74/216/218/219/248).
 *
 * Распределение редкости: 20 COMMON + 5 UNCOMMON — два смежных уровня шкалы (A1+A2).
 *
 * SemanticGroups (5 × 5):
 *   science_lab        — lab, microscope, magnet, beaker, tube
 *   science_world      — world, space, earth, nature, universe
 *   science_action     — measure, discover, mix, check, compare
 *   science_concept    — fact, idea, problem, model, force
 *   science_thing      — shape, machine, robot, scientist, chart
 *
 * Word IDs: 32401..32425 (setId × 100 + position).
 */
object WordDataEnglishScienceL1 {

    val sets: List<WordSetEntity> = listOf(
        WordSetEntity(
            id = 324, name = "Наука",
            description = "Базовая лексика про науку, школьные предметы и простые опыты для повседневных разговоров",
            languagePair = "en-ru",
            orderIndex = 145,
            topic = "Наука", level = 1),
    )

    val words: List<WordEntity> = listOf(

        // ── science_lab (5) ───────────────────────────────────────────────

        WordEntity(id = 32401, setId = 324, languagePair = "en-ru", rarity = "COMMON",
            original = "lab", transliteration = "[læb]", translation = "лаборатория",
            definition = "A room with tools where people do science experiments.",
            definitionNative = "Комната с приборами — там делают научные опыты.",
            example = "Our chemistry lesson is in the lab, with microscopes and test tubes.",
            exampleNative = "Урок химии у нас проходит в lab, с микроскопами и пробирками.",
            pos = "noun", semanticGroup = "science_lab",
            fillInBlankExclusions = listOf(32402L, 32403L, 32404L, 32405L),
            fillInBlankDistractors = listOf("gym", "library", "canteen", "playground", "museum", "corridor", "cinema", "theatre", "church", "bank", "bakery", "restaurant", "supermarket", "airport", "hotel", "stadium")),

        WordEntity(id = 32402, setId = 324, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "microscope", transliteration = "[ˈmaɪkrəˌskoʊp]", translation = "микроскоп",
            definition = "A tool that makes very small things look big enough to see.",
            definitionNative = "Прибор, в котором крошечные предметы выглядят большими.",
            example = "Bacteria are so small that you need a microscope to see them.",
            exampleNative = "Бактерии такие маленькие, что без microscope их не увидеть.",
            pos = "noun", semanticGroup = "science_lab",
            fillInBlankExclusions = listOf(32401L, 32403L, 32404L, 32405L),
            fillInBlankDistractors = listOf("telescope", "magnet", "beaker", "thermometer", "calculator", "flask", "syringe", "battery", "ruler", "compass", "mirror", "torch", "candle", "keyboard", "radio", "robot", "stopwatch")),

        WordEntity(id = 32403, setId = 324, languagePair = "en-ru", rarity = "COMMON",
            original = "magnet", transliteration = "[ˈmæɡnət]", translation = "магнит",
            definition = "A piece of metal that pulls iron things to itself.",
            definitionNative = "Кусочек металла, который притягивает к себе железные предметы.",
            example = "The magnet pulled all the iron pins towards it.",
            exampleNative = "Этот magnet притянул к себе все железные булавки.",
            pos = "noun", semanticGroup = "science_lab",
            fillInBlankExclusions = listOf(32401L, 32402L, 32404L, 32405L),
            fillInBlankDistractors = listOf("battery", "ruler", "thermometer", "microscope", "beaker", "calculator", "camera", "candle", "lamp", "mirror", "pencil", "window", "clock", "bottle", "sponge", "balloon", "pillow")),

        WordEntity(id = 32404, setId = 324, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "beaker", transliteration = "[ˈbikər]", translation = "химический стакан",
            definition = "A tall glass cup used in a lab to hold and mix liquids.",
            definitionNative = "Высокая посуда с носиком — в ней держат и смешивают жидкости во время опытов.",
            example = "The chemist poured fifty millilitres of acid into a glass beaker.",
            exampleNative = "Химик налил пятьдесят миллилитров кислоты в стеклянный beaker.",
            pos = "noun", semanticGroup = "science_lab",
            fillInBlankExclusions = listOf(32401L, 32402L, 32403L, 32405L),
            fillInBlankDistractors = listOf("lens", "thermometer", "microscope", "magnet", "slide", "prism", "battery", "mirror", "ruler", "lamp", "window", "marble", "screen", "shelf", "button", "bead", "table"),
            quizConflicts = listOf(32405L)),

        WordEntity(id = 32405, setId = 324, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "tube", transliteration = "[tub]", translation = "пробирка, трубка",
            definition = "A long thin glass container used in a lab to hold a small amount of liquid.",
            definitionNative = "Длинный тонкий стеклянный сосуд — в него наливают немного жидкости для опыта.",
            example = "The nurse filled a thin glass tube with blood for a test.",
            exampleNative = "Медсестра наполнила тонкую стеклянную tube кровью для анализа.",
            pos = "noun", semanticGroup = "science_lab",
            fillInBlankExclusions = listOf(32401L, 32402L, 32403L, 32404L),
            fillInBlankDistractors = listOf("lens", "thermometer", "magnet", "microscope", "prism", "battery", "ruler", "mirror", "window", "marble", "screen", "shelf", "lamp", "button", "bead", "door", "clock"),
            quizConflicts = listOf(32404L)),

        // ── science_world (5) ─────────────────────────────────────────────

        WordEntity(id = 32406, setId = 324, languagePair = "en-ru", rarity = "COMMON",
            original = "world", transliteration = "[wərld]", translation = "мир",
            definition = "Our whole planet — all the lands, seas and people on it.",
            definitionNative = "Вся наша планета — со всеми землями, морями и людьми.",
            example = "The Pacific is the biggest ocean in the world.",
            exampleNative = "Тихий океан — самый большой океан в world.",
            pos = "noun", semanticGroup = "science_world",
            fillInBlankExclusions = listOf(32407L, 32408L, 32409L, 32410L),
            fillInBlankDistractors = listOf("country", "continent", "desert", "forest", "sky", "sun", "island", "town", "village", "city", "garden", "river", "house", "school", "street", "farm", "park"),
            quizConflicts = listOf(32408L, 32409L, 32410L, 32407L)),

        WordEntity(id = 32407, setId = 324, languagePair = "en-ru", rarity = "COMMON",
            original = "space", transliteration = "[speɪs]", translation = "космос",
            definition = "The huge dark place above the sky where planets float.",
            definitionNative = "Огромное тёмное пространство над небом — там парят планеты.",
            example = "The rocket flew into space and sent back photos of Mars.",
            exampleNative = "Ракета улетела в space и прислала фотографии Марса.",
            pos = "noun", semanticGroup = "science_world",
            fillInBlankExclusions = listOf(32406L, 32408L, 32409L, 32410L),
            fillInBlankDistractors = listOf("nature", "gravity", "energy", "wind", "fire", "ice", "rain", "snow", "fog", "smoke", "water", "sand", "grass", "mud", "glass", "traffic"),
            quizConflicts = listOf(32408L, 32409L, 32410L, 32406L)),

        WordEntity(id = 32408, setId = 324, languagePair = "en-ru", rarity = "COMMON",
            original = "earth", transliteration = "[ərθ]", translation = "земля / планета Земля",
            definition = "The round planet where we all live — it has water and trees.",
            definitionNative = "Большой круглый шар, на котором мы живём, — с водой и деревьями.",
            example = "The moon goes around the earth about once a month.",
            exampleNative = "Луна делает оборот вокруг earth примерно раз в месяц.",
            pos = "noun", semanticGroup = "science_world",
            fillInBlankExclusions = listOf(32406L, 32407L, 32409L, 32410L),
            quizConflicts = listOf(32409L, 32410L, 32406L, 32407L),
            fillInBlankDistractors = listOf("galaxy", "universe", "comet", "ocean", "star", "desert", "island", "forest", "city", "rocket", "cloud", "mountain", "lake", "rainbow", "river", "street")),

        WordEntity(id = 32409, setId = 324, languagePair = "en-ru", rarity = "COMMON",
            original = "nature", transliteration = "[ˈneɪʧər]", translation = "природа",
            definition = "All the trees, animals, rivers and weather around us.",
            definitionNative = "Всё вокруг нас — деревья, звери, реки и погода.",
            example = "In spring, nature wakes up: flowers open and birds sing.",
            exampleNative = "Весной nature просыпается: раскрываются цветы и поют птицы.",
            pos = "noun", semanticGroup = "science_world",
            fillInBlankExclusions = listOf(32406L, 32407L, 32408L, 32410L),
            fillInBlankDistractors = listOf("space", "science", "gravity", "energy", "technology", "chemistry", "air", "music", "history", "money", "traffic", "furniture", "football", "fashion", "medicine", "homework", "oil"),
            quizConflicts = listOf(32408L, 32410L, 32406L, 32407L)),

        WordEntity(id = 32410, setId = 324, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "universe", transliteration = "[ˈjunəˌvərs]", translation = "вселенная",
            definition = "Everything that exists — all stars, planets and empty space.",
            definitionNative = "Всё, что существует, — все звёзды, планеты и пустое пространство.",
            example = "There are billions of galaxies in the universe.",
            exampleNative = "В universe миллиарды галактик.",
            pos = "noun", semanticGroup = "science_world",
            fillInBlankExclusions = listOf(32406L, 32407L, 32408L, 32409L),
            fillInBlankDistractors = listOf("atmosphere", "earth", "moon", "sun", "ocean", "continent", "desert", "forest", "country", "jungle", "city", "museum", "laboratory", "cloud", "island", "river", "village"),
            quizConflicts = listOf(32408L, 32409L, 32406L, 32407L)),

        // ── science_action (5) ────────────────────────────────────────────

        WordEntity(id = 32411, setId = 324, languagePair = "en-ru", rarity = "COMMON",
            original = "measure", transliteration = "[ˈmɛʒər]", translation = "измерять",
            definition = "To find out how big, long or heavy something is.",
            definitionNative = "Узнавать точную длину, высоту или вес предмета.",
            example = "Use a ruler to measure the length of the table.",
            exampleNative = "Возьми линейку, чтобы measure длину стола.",
            pos = "verb", semanticGroup = "science_action",
            fillInBlankExclusions = listOf(32412L, 32413L, 32414L, 32415L),
            fillInBlankDistractors = listOf("weigh", "mix", "pour", "solve", "invent", "heat", "shake", "boil", "clean", "wash", "push", "burn", "throw", "teach", "sing", "melt", "feed", "borrow"),
            quizConflicts = listOf(32414L, 32415L)),

        WordEntity(id = 32412, setId = 324, languagePair = "en-ru", rarity = "COMMON",
            original = "discover", transliteration = "[dɪˈskəvər]", translation = "обнаруживать, открывать",
            definition = "To find something new that nobody knew about before.",
            definitionNative = "Находить что-то новое, о чём раньше никто не знал.",
            example = "Scientists sometimes discover new kinds of animals in the deep sea.",
            exampleNative = "Учёные иногда discover новые виды животных в морских глубинах.",
            pos = "verb", semanticGroup = "science_action",
            fillInBlankExclusions = listOf(32411L, 32413L, 32414L, 32415L),
            fillInBlankDistractors = listOf("invent", "mix", "solve", "calculate", "build", "repair", "boil", "cook", "sell", "borrow", "wash", "forget", "print", "teach", "translate", "celebrate", "paint"),
            quizConflicts = listOf(32414L)),

        WordEntity(id = 32413, setId = 324, languagePair = "en-ru", rarity = "COMMON",
            original = "mix", transliteration = "[mɪks]", translation = "смешивать",
            definition = "To put two or more things together so they become one.",
            definitionNative = "Соединять краски, жидкости или продукты так, чтобы получилось что-то одно.",
            example = "If you mix blue and yellow paint, you get green.",
            exampleNative = "Если mix синюю и жёлтую краску, получится зелёная.",
            pos = "verb", semanticGroup = "science_action",
            fillInBlankExclusions = listOf(32411L, 32412L, 32414L, 32415L),
            fillInBlankDistractors = listOf("measure", "compare", "check", "discover", "freeze", "boil", "sell", "drink", "hide", "burn", "wash", "buy", "smell", "touch", "open", "carry", "throw")),

        WordEntity(id = 32414, setId = 324, languagePair = "en-ru", rarity = "COMMON",
            original = "check", transliteration = "[ʧɛk]", translation = "проверять",
            definition = "To look at something carefully to make sure it is right.",
            definitionNative = "Внимательно смотреть на что-то, чтобы убедиться, что нет ошибок.",
            example = "Always check your answers before you hand in the test.",
            exampleNative = "Всегда нужно check свои ответы, прежде чем сдавать контрольную.",
            pos = "verb", semanticGroup = "science_action",
            fillInBlankExclusions = listOf(32411L, 32412L, 32413L, 32415L),
            quizConflicts = listOf(32411L, 32412L, 32415L),
            fillInBlankDistractors = listOf("measure", "mix", "weigh", "discover", "invent", "lose", "forget", "burn", "break", "wash", "cook", "sing", "drink", "paint", "throw", "sell")),

        WordEntity(id = 32415, setId = 324, languagePair = "en-ru", rarity = "COMMON",
            original = "compare", transliteration = "[kəmˈpɛr]", translation = "сравнивать",
            definition = "To look at two things and see how they are alike or different.",
            definitionNative = "Смотреть на два предмета и видеть, чем они похожи или различны.",
            example = "When you compare the two photos, you'll see five differences.",
            exampleNative = "Если compare эти две фотографии, увидишь пять отличий.",
            pos = "verb", semanticGroup = "science_action",
            fillInBlankExclusions = listOf(32411L, 32412L, 32413L, 32414L),
            fillInBlankDistractors = listOf("mix", "weigh", "solve", "invent", "pour", "boil", "tear", "burn", "hide", "lose", "sell", "close", "forget", "wash", "fold", "throw", "borrow"),
            quizConflicts = listOf(32411L, 32414L)),

        // ── science_concept (5) ───────────────────────────────────────────

        WordEntity(id = 32416, setId = 324, languagePair = "en-ru", rarity = "COMMON",
            original = "fact", transliteration = "[fækt]", translation = "факт",
            definition = "Something that is really true — not a guess or a story.",
            definitionNative = "То, что есть на самом деле, — не догадка и не выдумка.",
            example = "It's a fact, not an opinion: water freezes at zero degrees.",
            exampleNative = "Это fact, а не мнение: вода замерзает при нуле градусов.",
            pos = "noun", semanticGroup = "science_concept",
            fillInBlankExclusions = listOf(32417L, 32418L, 32419L, 32420L),
            fillInBlankDistractors = listOf("problem", "question", "guess", "lie", "model", "test", "joke", "story", "dream", "secret", "game", "mistake", "wish", "song", "plan", "poem", "letter"),
            quizConflicts = listOf(32417L)),

        WordEntity(id = 32417, setId = 324, languagePair = "en-ru", rarity = "COMMON",
            original = "idea", transliteration = "[aɪˈdiə]", translation = "идея",
            definition = "A thought in your head — like a plan for an experiment.",
            definitionNative = "Мысль в голове — например, план будущего опыта.",
            example = "That's a great idea — let's have a picnic by the lake!",
            exampleNative = "Это отличная idea — давай устроим пикник у озера!",
            pos = "noun", semanticGroup = "science_concept",
            fillInBlankExclusions = listOf(32416L, 32418L, 32419L, 32420L),
            quizConflicts = listOf(32416L),
            fillInBlankDistractors = listOf("fact", "problem", "question", "answer", "model", "chart", "shape", "machine", "mistake", "word", "number", "name", "colour", "sentence", "language", "key")),

        WordEntity(id = 32418, setId = 324, languagePair = "en-ru", rarity = "COMMON",
            original = "problem", transliteration = "[ˈprɑbləm]", translation = "задача, проблема",
            definition = "A question in a book that you must work out an answer for.",
            definitionNative = "Вопрос в учебнике, на который нужно найти ответ.",
            example = "I worked on this maths problem for an hour before solving it.",
            exampleNative = "Я час бился над этой problem по математике, прежде чем решил её.",
            pos = "noun", semanticGroup = "science_concept",
            fillInBlankExclusions = listOf(32416L, 32417L, 32419L, 32420L),
            fillInBlankDistractors = listOf("fact", "idea", "result", "answer", "rule", "chart", "lesson", "book", "teacher", "number", "class", "shape", "word", "student", "classroom", "calculator")),

        WordEntity(id = 32419, setId = 324, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "model", transliteration = "[ˈmɑdəl]", translation = "модель",
            definition = "A small copy of a real thing — used to study or show how it works.",
            definitionNative = "Маленькая копия настоящего предмета — для изучения или показа.",
            example = "He spent weeks building a model of the Titanic out of matches.",
            exampleNative = "Он неделями строил из спичек model «Титаника».",
            pos = "noun", semanticGroup = "science_concept",
            fillInBlankExclusions = listOf(32416L, 32417L, 32418L, 32420L),
            quizConflicts = listOf(32425L, 32421L, 32422L, 32423L),
            fillInBlankDistractors = listOf("map", "photo", "chart", "painting", "poster", "story", "list", "problem", "fact", "film", "song", "recipe", "ticket", "captain", "diary", "poem", "menu")),

        WordEntity(id = 32420, setId = 324, languagePair = "en-ru", rarity = "COMMON",
            original = "force", transliteration = "[fɔrs]", translation = "сила",
            definition = "A push or a pull that moves something — like wind on a leaf.",
            definitionNative = "Толчок или тяга, которые двигают предмет — как ветер двигает листок.",
            example = "The force of the wind pushed our boat across the lake.",
            exampleNative = "Под действием force ветра нашу лодку понесло через озеро.",
            pos = "noun", semanticGroup = "science_concept",
            fillInBlankExclusions = listOf(32416L, 32417L, 32418L, 32419L),
            fillInBlankDistractors = listOf("shape", "temperature", "size", "sound", "light", "colour", "smell", "idea", "picture", "name", "song", "fact", "price", "taste", "story", "photo")),

        // ── science_thing (5) ─────────────────────────────────────────────

        WordEntity(id = 32421, setId = 324, languagePair = "en-ru", rarity = "COMMON",
            original = "shape", transliteration = "[ʃeɪp]", translation = "форма",
            definition = "The outline of a thing — like a circle, square or star.",
            definitionNative = "Очертания предмета — например, круг, квадрат или звёздочка.",
            example = "The biscuits are in the shape of stars and hearts.",
            exampleNative = "Это печенье сделано в shape звёздочек и сердечек.",
            pos = "noun", semanticGroup = "science_thing",
            fillInBlankExclusions = listOf(32422L, 32423L, 32424L, 32425L),
            fillInBlankDistractors = listOf("colour", "size", "weight", "number", "side", "force", "price", "taste", "smell", "name", "sound", "story", "fact", "list", "age", "speed", "problem"),
            quizConflicts = listOf(32425L, 32419L)),

        WordEntity(id = 32422, setId = 324, languagePair = "en-ru", rarity = "COMMON",
            original = "machine", transliteration = "[məˈʃin]", translation = "машина (устройство)",
            definition = "A thing with moving parts that does work for people.",
            definitionNative = "Вещь из движущихся частей, которая выполняет работу за людей.",
            example = "This machine washes the dishes for us every evening.",
            exampleNative = "Эта machine каждый вечер моет за нас посуду.",
            pos = "noun", semanticGroup = "science_thing",
            fillInBlankExclusions = listOf(32421L, 32423L, 32424L, 32425L),
            fillInBlankDistractors = listOf("clock", "radio", "phone", "camera", "fridge", "microscope", "magnet", "lamp", "chair", "table", "book", "picture", "plate", "chart", "window", "bottle", "garden"),
            quizConflicts = listOf(32419L, 32423L)),

        WordEntity(id = 32423, setId = 324, languagePair = "en-ru", rarity = "COMMON",
            original = "robot", transliteration = "[ˈroʊbət]", translation = "робот",
            definition = "A machine made to look or act like a person — does jobs by itself.",
            definitionNative = "Машина, которая похожа на человека или ведёт себя как он и сама выполняет работу.",
            example = "Our robot has a battery, two metal arms and a computer brain.",
            exampleNative = "У нашего robot есть батарея, две металлические руки и компьютерный мозг.",
            pos = "noun", semanticGroup = "science_thing",
            fillInBlankExclusions = listOf(32421L, 32422L, 32424L, 32425L),
            quizConflicts = listOf(32419L, 32422L),
            fillInBlankDistractors = listOf("scientist", "teacher", "phone", "camera", "fridge", "dog", "baby", "cat", "house", "bike", "garden", "boat", "clock", "lamp", "uncle", "horse")),

        WordEntity(id = 32424, setId = 324, languagePair = "en-ru", rarity = "COMMON",
            original = "scientist", transliteration = "[ˈsaɪəntəst]", translation = "учёный",
            definition = "A person whose job is to study how things work and find answers.",
            definitionNative = "Человек, который ставит опыты и ищет ответы на вопросы, как всё устроено.",
            example = "Einstein was a great scientist who changed physics forever.",
            exampleNative = "Эйнштейн был великим scientist, который навсегда изменил физику.",
            pos = "noun", semanticGroup = "science_thing",
            fillInBlankExclusions = listOf(32421L, 32422L, 32423L, 32425L),
            fillInBlankDistractors = listOf("doctor", "pilot", "painter", "poet", "judge", "farmer", "singer", "actor", "footballer", "king", "dancer", "soldier", "sailor", "baker", "driver", "cook")),

        WordEntity(id = 32425, setId = 324, languagePair = "en-ru", rarity = "COMMON",
            original = "chart", transliteration = "[ʧɑrt]", translation = "диаграмма, график",
            definition = "A drawing with lines or numbers that shows facts in a clear way.",
            definitionNative = "Рисунок с линиями или числами, который наглядно показывает факты.",
            example = "The blue line on the chart shows the temperature for each month.",
            exampleNative = "Синяя линия на chart показывает температуру в каждом месяце.",
            pos = "noun", semanticGroup = "science_thing",
            fillInBlankExclusions = listOf(32421L, 32422L, 32423L, 32424L),
            fillInBlankDistractors = listOf("magnet", "microscope", "beaker", "robot", "battery", "telescope", "lamp", "bottle", "door", "shoe", "spoon", "chair", "bed", "cake", "tree", "hat", "cup", "sock"),
            quizConflicts = listOf(32419L, 32421L)),
    )
}
