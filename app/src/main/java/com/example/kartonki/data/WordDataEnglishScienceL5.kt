package com.example.kartonki.data

import com.example.kartonki.data.db.entity.WordEntity
import com.example.kartonki.data.db.entity.WordSetEntity

/**
 * English vocabulary — Наука (level 5, носитель языка).
 *
 * Set 325: «Наука: носитель языка» — высокая академическая лексика на стыке
 * методологии, философии науки и формальных дисциплин (C2+).
 *
 * Распределение редкости: 17 LEGENDARY + 8 EPIC — два смежных уровня шкалы,
 * LEGENDARY преобладает (узкоспециальная мета-научная терминология).
 *
 * Дополняет уже существующие сеты темы «Наука» (en-ru):
 *   - Set 37  (WordDataEnglish.kt)         — L2 UNCOMMON, базовая научная лексика.
 *   - Set 55  (WordDataEnglish.kt)         — L3 RARE, продвинутая научная лексика.
 *   - Set 70  (WordDataEnglish.kt)         — L4 EPIC, закономерности и тенденции.
 *   - Set 72  (WordDataEnglish.kt)         — L4 EPIC, процессы и управление.
 *   - Set 73  (WordDataEnglish.kt)         — L4 EPIC, организационные процессы.
 *   - Set 74  (WordDataEnglish.kt)         — L4 EPIC, продвинутые научные термины.
 *   - Set 216 (WordDataEnglishExpanded.kt) — L3 RARE, космос и небесные тела.
 *   - Set 218 (WordDataEnglishExpanded.kt) — L3 RARE, математика.
 *   - Set 219 (WordDataEnglishExpanded.kt) — L2 UNCOMMON, химия — базовые.
 *   - Set 248 (WordDataEnglishExpanded.kt) — L4 EPIC, химия — углублённая.
 *   - Set 324 (WordDataEnglishScienceL1.kt) — L1 COMMON, школьная наука (создаётся параллельно).
 *
 * Слова setId=325 не пересекаются ни с одним из перечисленных сетов
 * (проверено grep по теме «Наука»).
 *
 * SemanticGroups (5 × 5):
 *   science_epistemology  — heuristic, axiomatic, parsimony, falsifiability, positivism
 *   science_methodology   — stochastic, deterministic, asymptotic, orthogonal, monotonic
 *   science_concepts      — emergent, holistic, ontological, isomorphism, eigenvalue
 *   science_rhetoric      — extrapolate, postulate, infer, refute, corroborate
 *   science_philosophy    — reductionism, rationalism, paradigmatic, epistemic, nomothetic
 *
 * Word IDs: 32501..32525 (setId × 100 + position).
 */
object WordDataEnglishScienceL5 {

    val sets: List<WordSetEntity> = listOf(
        WordSetEntity(
            id = 325, name = "Наука",
            description = "Высокая научная лексика: эпистемология, методология, философия науки, редкие концепции",
            languagePair = "en-ru",
            topic = "Наука", level = 5),
    )

    val words: List<WordEntity> = listOf(

        // ── science_epistemology (5) ──────────────────────────────────────

        WordEntity(id = 32501, setId = 325, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "heuristic", transliteration = "[hjʊˈrɪstɪk]", translation = "эвристический (упрощающий поиск решения)",
            definition = "Of a rough rule that finds a workable answer when the perfect one is too costly.",
            definitionNative = "Основанный на приближённом правиле: ответ выходит быстро, хотя и не всегда идеальный.",
            example = "Chess programs use heuristic rules to find good moves without checking every possibility.",
            exampleNative = "Шахматные программы используют heuristic правила, чтобы находить хорошие ходы, не перебирая все варианты.",
            pos = "adjective", semanticGroup = "science_epistemology", fillInBlankExclusions = listOf(32507L, 32512L),
            fillInBlankDistractors = listOf("ontological", "nomothetic", "orthogonal", "genetic", "seismic", "grammatical", "thermal", "botanical", "magnetic", "optical", "chemical", "geological", "acoustic", "medical", "nuclear", "dietary", "anatomical"),
            quizConflicts = listOf(32516L, 32503L)),

        WordEntity(id = 32502, setId = 325, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "axiomatic", transliteration = "[ˌæksiəˈmætɪk]", translation = "аксиоматический (принимаемый без доказательства)",
            definition = "Treated as a basic truth from which other claims are then derived.",
            definitionNative = "Считающийся исходной истиной, на которой строят все остальные утверждения.",
            example = "In Euclid's geometry, it is axiomatic that a straight line can join any two points.",
            exampleNative = "В геометрии Евклида axiomatic то, что любые две точки можно соединить прямой.",
            pos = "adjective", semanticGroup = "science_epistemology", fillInBlankExclusions = listOf(32501L, 32507L, 32523L),
            fillInBlankDistractors = listOf("doubtful", "false", "impossible", "improbable", "debatable", "disputed", "uncertain", "unlikely", "ironic", "tragic", "regrettable", "controversial", "coincidental", "shameful", "unfair", "disappointing"),
            quizConflicts = listOf(32525L, 32523L, 32517L, 32518L)),

        WordEntity(id = 32503, setId = 325, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "parsimony", transliteration = "[ˈpɑrsəˌmoʊni]", translation = "принцип экономии (бритва Оккама)",
            definition = "The scholarly preference for the simplest explanation that still fits the facts.",
            definitionNative = "Правило: из объяснений, одинаково согласных с фактами, выбирать самое простое.",
            example = "When two theories explain the facts equally well, parsimony favours the simpler one.",
            exampleNative = "Когда две теории одинаково хорошо объясняют факты, parsimony говорит в пользу более простой.",
            pos = "noun", semanticGroup = "science_epistemology", fillInBlankExclusions = listOf(32504L, 32505L, 32521L, 32522L),
            quizConflicts = listOf(32521L, 32501L),
            fillInBlankDistractors = listOf("holism", "causality", "relativism", "ontology", "randomness", "idealism", "entropy", "curiosity", "gravity", "plagiarism", "photosynthesis", "magnetism", "punctuation", "friction", "biodiversity")),

        WordEntity(id = 32504, setId = 325, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "falsifiability", transliteration = "[ˌfɔlsəˌfaɪəˈbɪlɪti]", translation = "фальсифицируемость (опровержимость теории)",
            definition = "The mark of a scientific claim — some possible observation could prove it wrong.",
            definitionNative = "Свойство научной гипотезы: можно представить опыт, который показал бы её ошибочность.",
            example = "A claim that no possible test could ever prove wrong lacks falsifiability.",
            exampleNative = "Утверждению, которое никакая проверка не могла бы опровергнуть, не хватает falsifiability.",
            pos = "noun", semanticGroup = "science_epistemology", fillInBlankExclusions = listOf(32503L, 32505L),
            fillInBlankDistractors = listOf("parsimony", "causality", "symmetry", "permeability", "solubility", "conductivity", "elasticity", "durability", "visibility", "portability", "profitability", "punctuality", "hospitality", "mobility", "fertility", "toxicity"),
            quizConflicts = listOf(32505L, 32519L)),

        WordEntity(id = 32505, setId = 325, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "positivism", transliteration = "[ˈpɑzəˌtɪvɪzəm]", translation = "позитивизм (опора только на наблюдаемое)",
            definition = "The doctrine that real knowledge comes only from observable facts and logic.",
            definitionNative = "Учение о том, что подлинное знание дают лишь факты опыта и логика, а не метафизика.",
            example = "Auguste Comte founded positivism, which accepts only what can be observed and tested.",
            exampleNative = "Огюст Конт основал positivism, который признаёт лишь то, что можно наблюдать и проверить.",
            pos = "noun", semanticGroup = "science_epistemology", fillInBlankExclusions = listOf(32503L, 32504L, 32521L, 32522L),
            fillInBlankDistractors = listOf("idealism", "rationalism", "holism", "mysticism", "existentialism", "relativism", "dualism", "romanticism", "nihilism", "spiritualism", "surrealism", "fatalism", "stoicism", "altruism", "pacifism", "vegetarianism"),
            quizConflicts = listOf(32504L, 32521L, 32522L, 32524L)),

        // ── science_methodology (5) ───────────────────────────────────────

        WordEntity(id = 32506, setId = 325, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "stochastic", transliteration = "[stəˈkæstɪk]", translation = "стохастический (со случайной составляющей)",
            definition = "Driven partly by chance, so each outcome can only be given a probability.",
            definitionNative = "Такой, чей исход нельзя знать заранее — можно назвать лишь его вероятность.",
            example = "Radioactive decay is stochastic: nobody can say when a given atom will break down.",
            exampleNative = "Радиоактивный распад stochastic: никто не может сказать, когда распадётся конкретный атом.",
            pos = "adjective", semanticGroup = "science_methodology", fillInBlankExclusions = listOf(32501L, 32507L, 32510L, 32512L, 32523L, 32525L),
            fillInBlankDistractors = listOf("deterministic", "predictable", "orthogonal", "holistic", "axiomatic", "ontological", "nomothetic", "periodic", "linear", "reversible", "magnetic", "acoustic", "visible", "artificial", "symmetrical", "optical", "edible")),

        WordEntity(id = 32507, setId = 325, languagePair = "en-ru", rarity = "EPIC",
            original = "deterministic", transliteration = "[dɪˌtərmɪˈnɪstɪk]", translation = "детерминированный (полностью предопределённый)",
            definition = "Producing the same outcome every run when the starting state is identical.",
            definitionNative = "Выдающий одинаковый итог при одинаковом стартовом состоянии — без места случаю.",
            example = "If the same input always gives the same output, the system is deterministic.",
            exampleNative = "Если одни и те же входные данные всегда дают один и тот же результат, система deterministic.",
            pos = "adjective", semanticGroup = "science_methodology", fillInBlankExclusions = listOf(32501L, 32506L, 32510L),
            fillInBlankDistractors = listOf("stochastic", "random", "probabilistic", "unpredictable", "holistic", "ontological", "epistemic", "nomothetic", "orthogonal", "unstable", "inconsistent", "arbitrary", "erratic", "spontaneous", "capricious", "volatile", "nocturnal")),

        WordEntity(id = 32508, setId = 325, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "asymptotic", transliteration = "[ˌæsɪmpˈtɑtɪk]", translation = "асимптотический (приближающийся к пределу)",
            definition = "Drawing ever closer to a fixed line or value the further out you go.",
            definitionNative = "Подходящий к линии или значению так, что при уходе в бесконечность зазор стремится к нулю.",
            example = "The curve is asymptotic to the x-axis: it keeps getting closer but never touches it.",
            exampleNative = "Кривая asymptotic по отношению к оси X: она подходит всё ближе, но никогда её не касается.",
            pos = "adjective", semanticGroup = "science_methodology", fillInBlankExclusions = listOf(32509L, 32511L),
            fillInBlankDistractors = listOf("perpendicular", "parallel", "orthogonal", "identical", "equal", "tangential", "indifferent", "immune", "irrelevant", "allergic", "hostile", "vulnerable", "superior", "inferior", "sensitive", "accustomed", "loyal"),
            quizConflicts = listOf(32510L)),

        WordEntity(id = 32509, setId = 325, languagePair = "en-ru", rarity = "EPIC",
            original = "orthogonal", transliteration = "[ɔrˈθɑɡənəl]", translation = "ортогональный (независимый, под прямым углом)",
            definition = "Independent of another factor — varying one leaves the other untouched.",
            definitionNative = "Не связанный с другим фактором: меняешь одно, а второе остаётся прежним.",
            example = "The two settings are orthogonal: changing one has no effect on the other.",
            exampleNative = "Эти две настройки orthogonal: изменение одной никак не влияет на другую.",
            pos = "adjective", semanticGroup = "science_methodology", fillInBlankExclusions = listOf(32506L, 32507L, 32508L, 32510L),
            fillInBlankDistractors = listOf("interdependent", "correlated", "proportional", "equivalent", "asymptotic", "monotonic", "stochastic", "identical", "inseparable", "interconnected", "synonymous", "epistemic", "paradigmatic", "heuristic", "holistic", "nomothetic", "ontological"),
            quizConflicts = listOf(32514L)),

        WordEntity(id = 32510, setId = 325, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "monotonic", transliteration = "[ˌmɑnəˈtɑnɪk]", translation = "монотонный (только возрастающий или только убывающий)",
            definition = "Moving in one direction only — either always rising or always falling.",
            definitionNative = "Меняющийся в одну сторону: значения идут либо вверх, либо вниз, без разворотов.",
            example = "The function is monotonic: as x grows, its value rises and never falls.",
            exampleNative = "Функция monotonic: с ростом x её значение увеличивается и никогда не падает.",
            pos = "adjective", semanticGroup = "science_methodology", fillInBlankExclusions = listOf(32506L, 32507L, 32508L, 32509L),
            fillInBlankDistractors = listOf("periodic", "constant", "cyclical", "stochastic", "decreasing", "oscillating", "symmetrical", "random", "erratic", "orthogonal", "epistemic", "ontological", "circular", "volatile", "chaotic", "holistic", "seasonal", "unpredictable"),
            quizConflicts = listOf(32508L)),

        // ── science_concepts (5) ──────────────────────────────────────────

        WordEntity(id = 32511, setId = 325, languagePair = "en-ru", rarity = "EPIC",
            original = "emergent", transliteration = "[ɪˈmərʤənt]", translation = "эмерджентный (возникающий на уровне системы)",
            definition = "Arising from the system as a whole, not present in any one component alone.",
            definitionNative = "Присущий целому, но отсутствующий у любой из его частей по отдельности.",
            example = "The flock's shape is emergent: no single bird plans it, yet together they create it.",
            exampleNative = "Форма стаи emergent: ни одна птица её не планирует, но вместе они её создают.",
            pos = "adjective", semanticGroup = "science_concepts", fillInBlankExclusions = listOf(32502L, 32508L, 32509L, 32513L, 32524L),
            fillInBlankDistractors = listOf("predetermined", "deliberate", "centralised", "imposed", "orthogonal", "axiomatic", "ontological", "epistemic", "nomothetic", "orchestrated", "choreographed", "static", "artificial", "imaginary", "rehearsed", "heuristic", "mandatory"),
            quizConflicts = listOf(32512L, 32521L)),

        WordEntity(id = 32512, setId = 325, languagePair = "en-ru", rarity = "EPIC",
            original = "holistic", transliteration = "[hoʊˈlɪstɪk]", translation = "холистический, целостный (рассматривающий целое)",
            definition = "Treating a thing as one whole whose parts cannot be fully understood alone.",
            definitionNative = "Изучающий объект сразу весь, потому что его части в отрыве друг от друга не понять.",
            example = "The clinic takes a holistic approach, looking at diet, sleep and stress, not just symptoms.",
            exampleNative = "Клиника придерживается holistic подхода: учитывает питание, сон и стресс, а не только симптомы.",
            pos = "adjective", semanticGroup = "science_concepts", fillInBlankExclusions = listOf(32501L, 32507L, 32523L, 32525L),
            fillInBlankDistractors = listOf("reductionist", "narrow", "piecemeal", "fragmented", "deterministic", "stochastic", "nomothetic", "monotonic", "random", "superficial", "partial", "careless", "punitive", "bureaucratic", "secretive", "mechanical", "military"),
            quizConflicts = listOf(32521L, 32511L)),

        WordEntity(id = 32513, setId = 325, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "ontological", transliteration = "[ˌɑntəˈlɑʤɪkəl]", translation = "онтологический (относящийся к самой природе бытия)",
            definition = "Concerning what kinds of things actually exist in the world being studied.",
            definitionNative = "Касающийся того, какие именно сущности существуют в изучаемом мире.",
            example = "Philosophers ask ontological questions, such as whether numbers really exist.",
            exampleNative = "Философы задают ontological вопросы — например, существуют ли числа на самом деле.",
            pos = "adjective", semanticGroup = "science_concepts", fillInBlankExclusions = listOf(32502L, 32511L, 32524L),
            quizConflicts = listOf(32524L),
            fillInBlankDistractors = listOf("ethical", "moral", "aesthetic", "grammatical", "historical", "legal", "geographical", "geological", "medical", "culinary", "dietary", "botanical", "logistical", "anatomical", "financial", "stochastic")),

        WordEntity(id = 32514, setId = 325, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "isomorphism", transliteration = "[ˌaɪsəˈmɔrfɪzəm]", translation = "изоморфизм (структурное соответствие)",
            definition = "A one-to-one match between two systems that keeps their whole structure intact.",
            definitionNative = "Взаимно однозначная связь двух систем, при которой сохраняется всё их устройство.",
            example = "Thanks to the isomorphism between the two puzzles, solving one solves the other.",
            exampleNative = "Благодаря isomorphism между двумя головоломками решение одной даёт решение другой.",
            pos = "noun", semanticGroup = "science_concepts", fillInBlankExclusions = listOf(32515L),
            fillInBlankDistractors = listOf("contrast", "difference", "discrepancy", "gap", "asymmetry", "mismatch", "contradiction", "conflict", "distance", "rivalry", "hostility", "border", "boundary", "interval", "quarrel", "incompatibility", "delay", "dispute"),
            quizConflicts = listOf(32509L)),

        WordEntity(id = 32515, setId = 325, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "eigenvalue", transliteration = "[ˈaɪɡənˌvælju]", translation = "собственное значение (матрицы или оператора)",
            definition = "The number by which a special vector is scaled when a linear operator acts on it.",
            definitionNative = "Число, на которое умножается особый вектор при линейном преобразовании.",
            example = "The matrix simply triples this vector, so the eigenvalue is three.",
            exampleNative = "Матрица просто утраивает этот вектор, поэтому eigenvalue равно трём.",
            pos = "noun", semanticGroup = "science_concepts", fillInBlankExclusions = listOf(32514L),
            fillInBlankDistractors = listOf("dimension", "exponent", "angle", "remainder", "denominator", "variance", "radius", "average", "median", "probability", "temperature", "frequency", "wavelength", "diameter", "percentage", "perimeter", "price")),

        // ── science_rhetoric (5) ──────────────────────────────────────────

        WordEntity(id = 32516, setId = 325, languagePair = "en-ru", rarity = "EPIC",
            original = "extrapolate", transliteration = "[ɪkˈstræpəˌleɪt]", translation = "экстраполировать (распространять данные за пределы выборки)",
            definition = "To stretch a known trend out beyond the measured range to guess unseen values.",
            definitionNative = "Продлить известную тенденцию дальше измеренного, чтобы оценить неизвестные значения.",
            example = "The data stop at 2020, so we must extrapolate to estimate the years after.",
            exampleNative = "Данные обрываются на 2020 году, поэтому, чтобы оценить следующие годы, нам придётся extrapolate.",
            pos = "verb", semanticGroup = "science_rhetoric", fillInBlankExclusions = listOf(32517L, 32518L, 32519L, 32520L),
            quizConflicts = listOf(32501L, 32517L, 32518L),
            fillInBlankDistractors = listOf("exaggerate", "digress", "plagiarise", "disagree", "abstain", "meditate", "hibernate", "apologise", "celebrate", "retreat", "hesitate", "surrender", "procrastinate", "evaporate", "emigrate", "retire")),

        WordEntity(id = 32517, setId = 325, languagePair = "en-ru", rarity = "EPIC",
            original = "postulate", transliteration = "[ˈpɑsʧəˌleɪt]", translation = "постулировать (вводить как исходное допущение)",
            definition = "To put forward a starting claim, taken as true so that further reasoning can begin.",
            definitionNative = "Заранее счесть утверждение истинным, чтобы строить на нём дальнейшие рассуждения.",
            example = "Einstein chose to postulate that the speed of light is the same for every observer.",
            exampleNative = "Эйнштейн решил postulate, что скорость света одинакова для любого наблюдателя.",
            pos = "verb", semanticGroup = "science_rhetoric", fillInBlankExclusions = listOf(32516L, 32518L, 32519L, 32520L),
            quizConflicts = listOf(32516L, 32502L, 32518L),
            fillInBlankDistractors = listOf("forget", "regret", "lament", "complain", "boast", "joke", "confess", "promise", "fear", "worry", "gossip", "warn", "whisper", "pray", "weep", "hallucinate")),

        WordEntity(id = 32518, setId = 325, languagePair = "en-ru", rarity = "EPIC",
            original = "infer", transliteration = "[ɪnˈfər]", translation = "делать вывод (на основе данных)",
            definition = "To draw a conclusion from the given evidence by following the lines of logic.",
            definitionNative = "Прийти к заключению, рассуждая от того, что уже известно или замечено.",
            example = "From the wet umbrellas, she could infer that it was raining outside.",
            exampleNative = "По мокрым зонтам она могла infer, что на улице идёт дождь.",
            pos = "verb", semanticGroup = "science_rhetoric", fillInBlankExclusions = listOf(32516L, 32517L, 32519L, 32520L),
            fillInBlankDistractors = listOf("refute", "disprove", "deny", "doubt", "dispute", "forget", "regret", "complain", "boast", "pretend", "promise", "joke", "confess", "lament", "hope", "dream", "worry"),
            quizConflicts = listOf(32520L, 32516L, 32517L, 32502L)),

        WordEntity(id = 32519, setId = 325, languagePair = "en-ru", rarity = "EPIC",
            original = "refute", transliteration = "[rɪˈfjut]", translation = "опровергать (доказательно)",
            definition = "To prove an idea wrong with evidence or sound argument.",
            definitionNative = "Показать, что мысль неверна, — фактами или строгим рассуждением.",
            example = "One black swan is enough to refute the claim that all swans are white.",
            exampleNative = "Достаточно одного чёрного лебедя, чтобы refute утверждение, будто все лебеди белые.",
            pos = "verb", semanticGroup = "science_rhetoric", fillInBlankExclusions = listOf(32516L, 32517L, 32518L, 32520L),
            fillInBlankDistractors = listOf("corroborate", "confirm", "verify", "postulate", "support", "prove", "justify", "strengthen", "reinforce", "illustrate", "repeat", "quote", "publish", "summarise", "translate", "accept", "memorise", "endorse"),
            quizConflicts = listOf(32504L)),

        WordEntity(id = 32520, setId = 325, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "corroborate", transliteration = "[kəˈrɑbəˌreɪt]", translation = "подтверждать, подкреплять (доказательствами)",
            definition = "To back up a claim with extra evidence that points the same way.",
            definitionNative = "Прибавить к выводу новые независимые свидетельства, которые говорят в его пользу.",
            example = "A second witness can corroborate his story, so the police now believe him.",
            exampleNative = "Второй свидетель может corroborate его рассказ, поэтому полиция теперь ему верит.",
            pos = "verb", semanticGroup = "science_rhetoric", fillInBlankExclusions = listOf(32516L, 32517L, 32518L, 32519L),
            fillInBlankDistractors = listOf("refute", "contradict", "disprove", "undermine", "discredit", "challenge", "deny", "doubt", "distort", "forget", "misunderstand", "dismiss", "weaken", "interrupt", "misquote", "ignore", "ridicule"),
            quizConflicts = listOf(32518L)),

        // ── science_philosophy (5) ────────────────────────────────────────

        WordEntity(id = 32521, setId = 325, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "reductionism", transliteration = "[rɪˈdəkʃəˌnɪzəm]", translation = "редукционизм (сведение целого к частям)",
            definition = "The view that any whole is fully explained by the behaviour of its smaller parts.",
            definitionNative = "Взгляд, по которому сложное полностью объясняется устройством его простых элементов.",
            example = "Critics of reductionism say a living cell is more than the sum of its molecules.",
            exampleNative = "Критики reductionism говорят, что живая клетка — это больше, чем сумма её молекул.",
            pos = "noun", semanticGroup = "science_philosophy", fillInBlankExclusions = listOf(32503L, 32504L, 32505L, 32522L),
            fillInBlankDistractors = listOf("holism", "idealism", "relativism", "existentialism", "nihilism", "parsimony", "mysticism", "romanticism", "spiritualism", "pacifism", "vegetarianism", "tourism", "plagiarism", "optimism", "altruism", "surrealism", "perfectionism", "impressionism"),
            quizConflicts = listOf(32512L, 32522L, 32503L, 32505L, 32511L)),

        WordEntity(id = 32522, setId = 325, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "rationalism", transliteration = "[ˈræʃənəˌlɪzəm]", translation = "рационализм (разум как главный источник знания)",
            definition = "The view that reason, more than the senses, gives the surest path to truth.",
            definitionNative = "Воззрение, что надёжный путь к истине даёт мышление, а не зрение, слух или осязание.",
            example = "Descartes championed rationalism, trusting reason more than the evidence of the senses.",
            exampleNative = "Декарт отстаивал rationalism: он доверял разуму больше, чем свидетельствам чувств.",
            pos = "noun", semanticGroup = "science_philosophy", fillInBlankExclusions = listOf(32503L, 32504L, 32505L, 32521L),
            fillInBlankDistractors = listOf("empiricism", "positivism", "mysticism", "relativism", "existentialism", "holism", "nihilism", "hedonism", "romanticism", "surrealism", "fatalism", "pacifism", "altruism", "spiritualism", "vegetarianism", "impressionism", "sentimentalism"),
            quizConflicts = listOf(32505L, 32524L, 32521L)),

        WordEntity(id = 32523, setId = 325, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "paradigmatic", transliteration = "[ˌpærədɪɡˈmætɪk]", translation = "парадигмальный (задающий образец мышления)",
            definition = "Setting the very framework of thought that a field uses for a whole era.",
            definitionNative = "Служащий целой науке эталоном того, как ставить вопросы и искать на них ответы.",
            example = "Newton's mechanics became paradigmatic: for generations, other scientists modelled their work on it.",
            exampleNative = "Механика Ньютона стала paradigmatic: многие поколения учёных строили свои работы по её образцу.",
            pos = "adjective", semanticGroup = "science_philosophy", fillInBlankExclusions = listOf(32501L, 32506L, 32507L, 32510L, 32512L, 32525L),
            fillInBlankDistractors = listOf("stochastic", "orthogonal", "epistemic", "monotonic", "obsolete", "marginal", "obscure", "irrelevant", "forgotten", "forbidden", "unpopular", "unintelligible", "trivial", "worthless", "taboo", "discredited", "insignificant", "neglected"),
            quizConflicts = listOf(32525L, 32502L)),

        WordEntity(id = 32524, setId = 325, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "epistemic", transliteration = "[ˌɛpɪˈstimɪk]", translation = "эпистемический (относящийся к знанию и его обоснованию)",
            definition = "Concerning knowledge itself — how it is grounded and how sure we may be of it.",
            definitionNative = "Касающийся того, откуда нам что-то известно и насколько мы вправе быть в этом уверены.",
            example = "Asking how we can be sure of anything raises epistemic questions, not moral ones.",
            exampleNative = "Когда спрашивают, как можно быть в чём-то уверенным, встают epistemic вопросы, а не моральные.",
            pos = "adjective", semanticGroup = "science_philosophy", fillInBlankExclusions = listOf(32502L, 32508L, 32509L, 32511L, 32513L),
            fillInBlankDistractors = listOf("ethical", "aesthetic", "grammatical", "heuristic", "nomothetic", "stylistic", "orthogonal", "legal", "medical", "financial", "dietary", "geographical", "culinary", "botanical", "logistical", "anatomical", "meteorological", "architectural"),
            quizConflicts = listOf(32513L, 32522L, 32505L)),

        WordEntity(id = 32525, setId = 325, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "nomothetic", transliteration = "[ˌnɑməˈθɛtɪk]", translation = "номотетический (стремящийся к общим законам)",
            definition = "Aimed at finding general laws that hold across many separate cases.",
            definitionNative = "Ищущий правила, верные для множества случаев, а не описывающий один уникальный.",
            example = "Physics is nomothetic: it looks for general laws, while history studies unique events.",
            exampleNative = "Физика nomothetic: она ищет общие законы, а история изучает уникальные события.",
            pos = "adjective", semanticGroup = "science_philosophy", fillInBlankExclusions = listOf(32501L, 32506L, 32507L, 32510L, 32512L, 32523L),
            fillInBlankDistractors = listOf("ontological", "epistemic", "orthogonal", "stochastic", "asymptotic", "emergent", "anecdotal", "monotonic", "biographical", "aesthetic", "musical", "theatrical", "fictional", "nostalgic", "poetic", "superstitious", "decorative", "mythical"),
            quizConflicts = listOf(32523L, 32502L)),
    )
}
