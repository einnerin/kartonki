package com.example.kartonki.data

import com.example.kartonki.data.db.entity.WordEntity
import com.example.kartonki.data.db.entity.WordSetEntity

/**
 * English vocabulary — Эмоции и чувства (level 5, носитель языка).
 *
 * Set 364: «Эмоции и чувства» — литературные, философские и экзистенциальные
 * термины для тонких оттенков чувств: непереводимые заимствования (Sehnsucht-
 * подобные слова), экзистенциальная лексика, литературные категории, философские
 * концепты возвышенного и трансцендентного, продвинутая клиническая психология
 * аффекта (C1-C2).
 *
 * Распределение редкости: 13 EPIC + 12 LEGENDARY — два смежных уровня шкалы.
 *
 * Дополняет уже существующие/параллельные сеты темы «Эмоции и чувства»:
 *   - Set 360 (параллельно) — L1 COMMON/UNCOMMON.
 *   - Set 361 (параллельно) — L2 UNCOMMON/RARE.
 *   - Set 362 (параллельно) — L3 RARE/EPIC (или UNCOMMON/RARE).
 *   - Set 363 (параллельно) — L4 RARE/EPIC.
 *
 * Слова setId=364 не пересекаются с темами «Психология» (set 28, 35, 36, 45, 52,
 * 53, 54, 64, 71, 81, 215, 334) и «Философия» (set 87, 258, 83, 78, 82, 341, 342)
 * — проверено grep по `original = "..."`. `liminal` (Философия L5 set 78) сознательно
 * исключён и заменён на `ineffable` (Лингвистика L5 — другая тема, дубль допустим).
 *
 * Cross-topic дубли (одно слово в разных темах допустимо по политике проекта):
 *   - schadenfreude, weltschmerz, ennui, malaise — set 329 «Повседневная жизнь» L5.
 *   - sublime, catharsis — set 359 «Развлечения» L5.
 *   - pathos, bathos, hubris, ennui — set 77/80 «Лингвистика»/«Культура» L5.
 *   - alienation — set 57 «Политика» L3.
 *   - dissociation — set 354 «Здоровье и фитнес» L4.
 *   - ineffable — set 76 «Лингвистика» L5.
 *
 * SemanticGroups (5 × 5):
 *   emotions_loanwords        — schadenfreude, weltschmerz, saudade, hygge, sonder
 *   emotions_existential      — angst, ennui, anomie, alienation, malaise
 *   emotions_literary         — sublime, pathos, bathos, catharsis, hubris
 *   emotions_philosophical    — uncanny, numinous, transcendence, ineffable, apophenia
 *   emotions_dark_advanced    — psychic numbing, derealization, dissociation, anhedonia, languishing
 *
 * Word IDs: 36401..36425 (setId × 100 + position).
 *
 * isFillInBlankSafe = false для всех слов: тема предельно абстрактна, многие
 * концепты — близкие синонимы экзистенциальной/эстетической тоски, любые соседи
 * по семантике легко встают в пропуск (saudade ↔ sehnsucht ↔ weltschmerz и т.д.).
 * Pipeline-exclusions не справится — слишком много пересечений.
 */
object WordDataEnglishEmotionsL5 {

    val sets: List<WordSetEntity> = listOf(
        WordSetEntity(
            id = 364, languagePair = "en-ru", orderIndex = 364,
            name = "Эмоции и чувства",
            description = "Уровень носителя: литературные, философские, экзистенциальные термины",
            topic = "Эмоции и чувства", level = 5,
        ),
    )

    val words: List<WordEntity> = listOf(

        // ── emotions_loanwords (5) ────────────────────────────────────────

        WordEntity(id = 36401, setId = 364, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "schadenfreude", transliteration = "[ˈʃɑdənˌfrɔɪdə]",
            translation = "злорадство",
            definition = "A quiet pleasure felt when someone you dislike runs into trouble.",
            definitionNative = "Тихое удовольствие от того, что у недруга всё пошло не так.",
            example = "He tried to hide his schadenfreude when his arrogant rival slipped and fell into the mud.",
            exampleNative = "Он пытался скрыть своё schadenfreude, когда его заносчивый соперник поскользнулся и упал в грязь.",
            pos = "noun", semanticGroup = "emotions_loanwords", fillInBlankExclusions = listOf(36402L, 36403L, 36404L, 36405L),
            fillInBlankDistractors = listOf("homesickness", "nostalgia", "loneliness", "shyness", "heartbreak", "lovesickness", "claustrophobia", "wanderlust", "stage fright", "vertigo", "insomnia", "fatigue", "hunger", "illiteracy", "baldness", "poverty", "accent")),

        WordEntity(id = 36402, setId = 364, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "weltschmerz", transliteration = "[ˈvɛltʃmɛrts]",
            translation = "мировая скорбь",
            definition = "A deep sadness about how the real world falls short of one's ideals.",
            definitionNative = "Глубокая печаль от того, что действительность так далека от идеала.",
            example = "The poet suffered from weltschmerz: the real world would never match his ideals.",
            exampleNative = "Поэт страдал от weltschmerz: реальный мир никогда не будет соответствовать его идеалам.",
            pos = "noun", semanticGroup = "emotions_loanwords", fillInBlankExclusions = listOf(36401L, 36403L, 36404L, 36405L, 36407L, 36410L, 36420L),
            fillInBlankDistractors = listOf("homesickness", "stage fright", "jealousy", "shyness", "complacency", "overconfidence", "claustrophobia", "insomnia", "amnesia", "vertigo", "jet lag", "hay fever", "seasickness", "asthma", "arthritis", "gout", "colour blindness"),
            quizConflicts = listOf(36425L, 36403L, 36406L, 36407L, 36409L, 36410L)),

        WordEntity(id = 36403, setId = 364, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "saudade", transliteration = "[saʊˈdɑːdə]",
            translation = "светлая тоска по ушедшему",
            definition = "A bittersweet longing for something or someone gone, perhaps forever.",
            definitionNative = "Нежная печаль по любимым людям и временам, которых больше нет.",
            example = "Portuguese fado songs are full of saudade for lost love and distant homes.",
            exampleNative = "Португальские песни фаду полны saudade по потерянной любви и далёкому дому.",
            pos = "noun", semanticGroup = "emotions_loanwords", fillInBlankExclusions = listOf(36401L, 36402L, 36404L, 36405L),
            quizConflicts = listOf(36425L, 36402L, 36407L),
            fillInBlankDistractors = listOf("contempt", "disdain", "hatred", "disgust", "scorn", "loathing", "distaste", "impatience", "intolerance", "advice", "recipes", "instructions", "discounts", "substitutes", "ingredients")),

        WordEntity(id = 36404, setId = 364, languagePair = "en-ru", rarity = "EPIC",
            original = "hygge", transliteration = "[ˈhuːɡə]",
            translation = "хюгге (домашний уют по-датски)",
            definition = "A cosy contentment from candles, warm drinks and quiet evenings indoors.",
            definitionNative = "Тёплое довольство от свечей, пледа, горячего чая и неспешного вечера с близкими.",
            example = "Candles, warm blankets and hot cocoa are all part of Danish hygge.",
            exampleNative = "Свечи, тёплые пледы и горячее какао — всё это часть датского hygge.",
            pos = "noun", semanticGroup = "emotions_loanwords", fillInBlankExclusions = listOf(36401L, 36402L, 36403L, 36405L),
            fillInBlankDistractors = listOf("nightlife", "punctuality", "discipline", "thrift", "melancholy", "hard work", "bureaucracy", "architecture", "shipbuilding", "grammar", "politics", "agriculture", "mythology", "journalism", "diplomacy", "opera", "cycling")),

        WordEntity(id = 36405, setId = 364, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "sonder", transliteration = "[ˈsɒndər]",
            translation = "сондер (осознание чужой внутренней жизни)",
            definition = "The sudden awareness that every passer-by lives an inner life as full as yours.",
            definitionNative = "Внезапное озарение: у каждого прохожего свои мечты, тревоги и заботы — не меньше твоих.",
            example = "On the crowded train, sonder struck her: every stranger had a life as complex as hers.",
            exampleNative = "В переполненном поезде её настиг sonder: у каждого незнакомца жизнь такая же сложная, как у неё.",
            pos = "noun", semanticGroup = "emotions_loanwords", fillInBlankExclusions = listOf(36401L, 36402L, 36403L, 36404L),
            fillInBlankDistractors = listOf("nostalgia", "homesickness", "boredom", "envy", "schadenfreude", "ennui", "grief", "wanderlust", "claustrophobia", "stage fright", "hunger", "nausea", "vertigo", "insomnia", "amnesia", "jet lag", "hay fever")),

        // ── emotions_existential (5) ──────────────────────────────────────

        WordEntity(id = 36406, setId = 364, languagePair = "en-ru", rarity = "EPIC",
            original = "angst", transliteration = "[ɑːŋst]",
            translation = "экзистенциальная тревога, душевные терзания",
            definition = "A deep, shapeless worry about who you are and what your life is for.",
            definitionNative = "Беспокойство без ясной причины: кто я, зачем живу, верно ли выбираю.",
            example = "At fifteen he was full of angst, endlessly asking who he was and why he existed.",
            exampleNative = "В пятнадцать лет его переполняла angst: он без конца спрашивал, кто он и зачем существует.",
            pos = "noun", semanticGroup = "emotions_existential", fillInBlankExclusions = listOf(36407L, 36408L, 36409L, 36410L),
            fillInBlankDistractors = listOf("glee", "contentment", "optimism", "complacency", "euphoria", "serenity", "envy", "homesickness", "smugness", "gratitude", "schadenfreude", "mischief", "mirth", "merriment", "tenderness", "greed", "hospitality", "patriotism"),
            quizConflicts = listOf(36402L, 36407L, 36408L, 36409L, 36410L)),

        WordEntity(id = 36407, setId = 364, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "ennui", transliteration = "[ɒnˈwiː]",
            translation = "гнетущая скука, пресыщенность",
            definition = "A heavy dullness of spirit when nothing in the world seems to interest you.",
            definitionNative = "Вялость души: всё уже видел, всё надоело, и ничто не увлекает.",
            example = "Nothing amused the idle young duke any more, and he yawned with ennui all day.",
            exampleNative = "Праздного молодого герцога больше ничто не забавляло, и он целыми днями зевал от ennui.",
            pos = "noun", semanticGroup = "emotions_existential", fillInBlankExclusions = listOf(36402L, 36406L, 36408L, 36409L, 36410L),
            fillInBlankDistractors = listOf("excitement", "delight", "enthusiasm", "curiosity", "euphoria", "rapture", "awe", "terror", "glee", "fury", "admiration", "horror", "jealousy", "gratitude", "pride", "shame", "anticipation", "panic"),
            quizConflicts = listOf(36424L, 36425L, 36402L, 36403L, 36406L, 36410L)),

        WordEntity(id = 36408, setId = 364, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "anomie", transliteration = "[ˈænəmi]",
            translation = "аномия (распад норм и ценностей)",
            definition = "A state in which society's old rules and shared values stop guiding people.",
            definitionNative = "Состояние общества, где старые правила рухнули, новых нет, и людям не на что опереться.",
            example = "When old rules collapse and nobody believes in shared values, society slides into anomie.",
            exampleNative = "Когда старые правила рушатся и никто не верит в общие ценности, общество скатывается в anomie.",
            pos = "noun", semanticGroup = "emotions_existential", fillInBlankExclusions = listOf(36406L, 36407L, 36409L, 36410L),
            fillInBlankDistractors = listOf("harmony", "stability", "conformity", "solidarity", "unity", "discipline", "prosperity", "affluence", "abundance", "luxury", "piety", "tranquillity", "serenity", "euphoria", "hibernation", "obesity", "insomnia"),
            quizConflicts = listOf(36409L, 36410L, 36406L)),

        WordEntity(id = 36409, setId = 364, languagePair = "en-ru", rarity = "EPIC",
            original = "alienation", transliteration = "[ˌeɪliəˈneɪʃən]",
            translation = "отчуждение",
            definition = "A cold sense of being a stranger to your own life and to people around you.",
            definitionNative = "Холодное ощущение, будто ты посторонний и в собственной жизни, и среди близких.",
            example = "In the huge city, with no friends or family, she felt a painful sense of alienation.",
            exampleNative = "В огромном городе, без друзей и родных, она испытывала мучительное чувство alienation.",
            pos = "noun", semanticGroup = "emotions_existential", fillInBlankExclusions = listOf(36406L, 36407L, 36408L, 36410L),
            fillInBlankDistractors = listOf("belonging", "togetherness", "kinship", "solidarity", "unity", "gratitude", "rivalry", "humour", "triumph", "fun", "direction", "achievement", "ownership", "honour", "victory", "privilege", "hospitality"),
            quizConflicts = listOf(36422L, 36423L, 36402L, 36406L, 36408L)),

        WordEntity(id = 36410, setId = 364, languagePair = "en-ru", rarity = "EPIC",
            original = "malaise", transliteration = "[məˈleɪz]",
            translation = "недомогание, хандра",
            definition = "A vague unease — body and mind out of tune, no clear cause.",
            definitionNative = "Смутное чувство, что тело и душа не в ладу, а причины не назовёшь.",
            example = "For weeks she felt a vague malaise: nothing hurt, yet she had no energy at all.",
            exampleNative = "Неделями она чувствовала смутное malaise: ничего не болело, но сил совсем не было.",
            pos = "noun", semanticGroup = "emotions_existential", fillInBlankExclusions = listOf(36406L, 36407L, 36408L, 36409L),
            fillInBlankDistractors = listOf("hope", "suspicion", "attraction", "hostility", "curiosity", "resentment", "excitement", "contentment", "satisfaction", "admiration", "gratitude", "pride", "sympathy", "affection", "tenderness", "amusement", "envy"),
            quizConflicts = listOf(36424L, 36425L, 36402L, 36406L, 36407L, 36408L)),

        // ── emotions_literary (5) ─────────────────────────────────────────

        WordEntity(id = 36411, setId = 364, languagePair = "en-ru", rarity = "EPIC",
            original = "sublime", transliteration = "[səˈblaɪm]",
            translation = "возвышенное (в эстетике)",
            definition = "Beauty or power so vast that it fills you with awe and even fear.",
            definitionNative = "Величие, от которого захватывает дух и немного страшно: буря, горная вершина, бездна.",
            example = "Mountain storms, vast and terrifying yet beautiful, gave the painter a taste of the sublime.",
            exampleNative = "Горные бури, необъятные и пугающие, но прекрасные, дали художнику почувствовать sublime.",
            pos = "noun", semanticGroup = "emotions_literary", fillInBlankExclusions = listOf(36412L, 36413L, 36414L, 36415L),
            fillInBlankDistractors = listOf("comic", "ridiculous", "banal", "mundane", "ordinary", "trivial", "commonplace", "everyday", "familiar", "practical", "domestic", "obvious", "cute", "cosy", "fashionable", "petty", "artificial"),
            quizConflicts = listOf(36417L, 36418L, 36419L)),

        WordEntity(id = 36412, setId = 364, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "pathos", transliteration = "[ˈpeɪθɒs]",
            translation = "трогательность, способность вызывать сострадание",
            definition = "That quality in art which tugs the heart and brings a tear of pity.",
            definitionNative = "Качество в искусстве, от которого щемит сердце и наворачиваются слёзы.",
            example = "The orphan's farewell to his dog gave the film such pathos that everyone wept.",
            exampleNative = "Прощание сироты с собакой придало фильму столько pathos, что все плакали.",
            pos = "noun", semanticGroup = "emotions_literary", fillInBlankExclusions = listOf(36411L, 36413L, 36414L, 36415L),
            quizConflicts = listOf(36413L, 36414L),
            fillInBlankDistractors = listOf("humour", "suspense", "glamour", "comedy", "absurdity", "frivolity", "silliness", "cheerfulness", "hilarity", "slapstick", "mischief", "monotony", "vulgarity", "elegance", "publicity", "popularity", "luxury")),

        WordEntity(id = 36413, setId = 364, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "bathos", transliteration = "[ˈbeɪθɒs]",
            translation = "батос (комичный срыв высокого стиля)",
            definition = "An abrupt fall from lofty feeling to something silly — pity becomes laughter.",
            definitionNative = "Внезапное падение от торжественного к нелепому, когда вместо слёз раздаётся хохот.",
            example = "The tragic speech ended in bathos when the king's trousers suddenly fell down.",
            exampleNative = "Трагическая речь закончилась bathos, когда у короля вдруг свалились штаны.",
            pos = "noun", semanticGroup = "emotions_literary", fillInBlankExclusions = listOf(36411L, 36412L, 36414L, 36415L),
            fillInBlankDistractors = listOf("triumph", "catharsis", "pathos", "solemnity", "dignity", "glory", "mourning", "reconciliation", "prayer", "victory", "agreement", "compromise", "bloodshed", "divorce", "marriage", "bankruptcy", "famine"),
            quizConflicts = listOf(36412L)),

        WordEntity(id = 36414, setId = 364, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "catharsis", transliteration = "[kəˈθɑːrsɪs]",
            translation = "катарсис (очищение через переживание)",
            definition = "A cleansing release when bottled-up feeling pours out through art or tears.",
            definitionNative = "Облегчение, когда запертые чувства наконец выплёскиваются — в слезах или благодаря искусству.",
            example = "She sobbed through the whole tragedy and left the theatre feeling lighter: pure catharsis.",
            exampleNative = "Она прорыдала всю трагедию и ушла из театра с чувством облегчения: чистый catharsis.",
            pos = "noun", semanticGroup = "emotions_literary", fillInBlankExclusions = listOf(36411L, 36412L, 36413L, 36415L),
            quizConflicts = listOf(36412L),
            fillInBlankDistractors = listOf("boredom", "hatred", "envy", "panic", "ennui", "jealousy", "schadenfreude", "slapstick", "horror", "greed", "coincidence", "arrogance", "laziness", "hypocrisy", "bureaucracy", "vanity", "propaganda")),

        WordEntity(id = 36415, setId = 364, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "hubris", transliteration = "[ˈhjuːbrɪs]",
            translation = "гордыня, роковое самомнение",
            definition = "A blinding pride that pushes a hero past wise limits — and towards downfall.",
            definitionNative = "Слепая вера в себя, которая толкает героя за границы разумного — к падению.",
            example = "In Greek myths, hubris makes mortals think they equal the gods, and punishment follows.",
            exampleNative = "В греческих мифах hubris заставляет смертных считать себя равными богам, и за этим следует наказание.",
            pos = "noun", semanticGroup = "emotions_literary", fillInBlankExclusions = listOf(36411L, 36412L, 36413L, 36414L),
            fillInBlankDistractors = listOf("humility", "modesty", "cowardice", "jealousy", "grief", "fear", "shyness", "piety", "nostalgia", "loneliness", "laziness", "homesickness", "hunger", "poverty", "old age", "boredom", "insomnia", "hospitality")),

        // ── emotions_philosophical (5) ────────────────────────────────────

        WordEntity(id = 36416, setId = 364, languagePair = "en-ru", rarity = "EPIC",
            original = "uncanny", transliteration = "[ʌnˈkæni]",
            translation = "жутковатый, необъяснимо странный",
            definition = "Strange in an eerie way, as if something familiar were slightly wrong.",
            definitionNative = "Пугающий тем, что вроде бы привычен, но что-то в нём не так — как взгляд куклы.",
            example = "The robot's smile was almost human, and that made it uncanny rather than charming.",
            exampleNative = "Улыбка робота была почти человеческой, и это делало её uncanny, а не очаровательной.",
            pos = "adjective", semanticGroup = "emotions_philosophical", fillInBlankExclusions = listOf(36419L),
            fillInBlankDistractors = listOf("adorable", "romantic", "heroic", "modest", "generous", "truthful", "obedient", "hospitable", "patriotic", "punctual", "delicious", "edible", "waterproof", "affordable", "wealthy"),
            quizConflicts = listOf(36417L, 36419L, 36422L)),

        WordEntity(id = 36417, setId = 364, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "numinous", transliteration = "[ˈnuːmɪnəs]",
            translation = "нуминозный, внушающий священный трепет",
            definition = "Filling you with awe, as if something holy and divine were near.",
            definitionNative = "Вызывающий благоговение, словно рядом присутствует что-то божественное.",
            example = "Pilgrims fell silent in the numinous glow of the shrine, sensing a divine presence.",
            exampleNative = "Паломники умолкли в numinous сиянии святилища, ощущая божественное присутствие.",
            pos = "adjective", semanticGroup = "emotions_philosophical",
            fillInBlankDistractors = listOf("profane", "secular", "worldly", "mundane", "blasphemous", "sinful", "trivial", "ordinary", "vulgar", "comical", "ridiculous", "commercial", "sarcastic", "bureaucratic", "greasy", "noisy", "boring"),
            quizConflicts = listOf(36416L, 36419L, 36411L, 36418L)),

        WordEntity(id = 36418, setId = 364, languagePair = "en-ru", rarity = "EPIC",
            original = "transcendence", transliteration = "[trænˈsɛndəns]",
            translation = "трансценденция (выход за пределы обыденного)",
            definition = "A reaching beyond everyday limits — into the spiritual, the boundless, the eternal.",
            definitionNative = "Подъём над повседневностью — к духовному, безграничному и вечному.",
            example = "Through deep prayer the monk sought transcendence, a state beyond the body and ordinary life.",
            exampleNative = "В глубокой молитве монах искал transcendence — состояния за пределами тела и обычной жизни.",
            pos = "noun", semanticGroup = "emotions_philosophical", fillInBlankExclusions = listOf(36420L),
            fillInBlankDistractors = listOf("fame", "wealth", "luxury", "popularity", "approval", "applause", "revenge", "publicity", "entertainment", "profit", "employment", "promotion", "shelter", "compensation", "asylum", "divorce"),
            quizConflicts = listOf(36417L, 36419L, 36411L)),

        WordEntity(id = 36419, setId = 364, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "ineffable", transliteration = "[ɪnˈɛfəbəl]",
            translation = "невыразимый, неизъяснимый",
            definition = "Too vast or holy or strange to fit in any words a tongue can shape.",
            definitionNative = "Такой огромный, святой или странный, что для него не найти слов.",
            example = "Her joy was ineffable; no words in any language could describe it.",
            exampleNative = "Её радость была ineffable: никакими словами ни на одном языке её было не описать.",
            pos = "adjective", semanticGroup = "emotions_philosophical", fillInBlankExclusions = listOf(36416L),
            fillInBlankDistractors = listOf("superficial", "trivial", "banal", "ordinary", "momentary", "insincere", "half-hearted", "lukewarm", "mild", "moderate", "modest", "brief", "short-lived", "fake", "premature", "predictable", "childish", "selfish"),
            quizConflicts = listOf(36411L, 36416L, 36417L, 36418L)),

        WordEntity(id = 36420, setId = 364, languagePair = "en-ru", rarity = "EPIC",
            original = "apophenia", transliteration = "[ˌæpəˈfiːniə]",
            translation = "апофения (поиск мнимых связей)",
            definition = "A spooky pull to find meaning in random patterns — faces in clouds, signs in chance.",
            definitionNative = "Склонность видеть смысл в случайностях — лица в облаках, знаки судьбы.",
            example = "Seeing secret messages in random numbers is a classic case of apophenia.",
            exampleNative = "Видеть тайные послания в случайных числах — классический случай apophenia.",
            pos = "noun", semanticGroup = "emotions_philosophical", fillInBlankExclusions = listOf(36418L),
            fillInBlankDistractors = listOf("amnesia", "insomnia", "claustrophobia", "agoraphobia", "kleptomania", "burnout", "stage fright", "homesickness", "colour blindness", "vertigo", "hay fever", "jet lag", "anorexia", "plagiarism", "food poisoning", "bribery", "asthma")),

        // ── emotions_dark_advanced (5) ────────────────────────────────────

        WordEntity(id = 36421, setId = 364, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "psychic numbing", transliteration = "[ˈsaɪkɪk ˈnʌmɪŋ]",
            translation = "психическое онемение (притупление чувств)",
            definition = "A deadening of feeling when too much horror comes too fast to face.",
            definitionNative = "Защитная реакция: ужаса так много, что внутри всё словно замерзает.",
            example = "The rescuer no longer reacted to horror; doctors called this loss of feeling psychic numbing.",
            exampleNative = "Спасатель больше не реагировал на ужасы; врачи назвали эту эмоциональную глухоту psychic numbing.",
            pos = "noun", semanticGroup = "emotions_dark_advanced", fillInBlankExclusions = listOf(36422L, 36423L, 36425L),
            fillInBlankDistractors = listOf("panic disorder", "survivor's guilt", "mass hysteria", "separation anxiety", "stage fright", "culture shock", "chronic insomnia", "sleep paralysis", "wishful thinking", "road rage", "sibling rivalry", "motion sickness", "food poisoning", "seasonal allergy", "hay fever", "heat stroke"),
            quizConflicts = listOf(36424L, 36425L, 36422L, 36423L)),

        WordEntity(id = 36422, setId = 364, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "derealisation", transliteration = "[diːˌriːəlaɪˈzeɪʃən]",
            translation = "дереализация (ощущение нереальности происходящего)",
            definition = "A strange sense the world has gone fake — like a film set or a dream.",
            definitionNative = "Странное состояние, когда всё вокруг кажется ненастоящим — будто декорация или сон.",
            example = "During bouts of derealisation, the world around him looked fake, like a film set.",
            exampleNative = "Во время приступов derealisation мир вокруг казался ему ненастоящым, как декорации к фильму.",
            pos = "noun", semanticGroup = "emotions_dark_advanced", fillInBlankExclusions = listOf(36421L, 36423L, 36424L, 36425L),
            fillInBlankDistractors = listOf("amnesia", "jealousy", "rage", "homesickness", "boredom", "nausea", "hiccups", "coughing", "laughter", "sneezing", "asthma", "flu", "hay fever", "toothache", "laziness", "generosity", "enthusiasm"),
            quizConflicts = listOf(36416L, 36409L, 36421L, 36423L)),

        WordEntity(id = 36423, setId = 364, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "dissociation", transliteration = "[dɪˌsoʊsiˈeɪʃən]",
            translation = "диссоциация (отрыв от самого себя)",
            definition = "A floaty distance from your own body and feelings, as if watching from outside.",
            definitionNative = "Парящее отстранение от собственного тела и чувств — будто наблюдаешь со стороны.",
            example = "In moments of dissociation, she seemed to watch her own body from the ceiling.",
            exampleNative = "В моменты dissociation ей казалось, что она смотрит на собственное тело с потолка.",
            pos = "noun", semanticGroup = "emotions_dark_advanced", fillInBlankExclusions = listOf(36421L, 36422L, 36424L, 36425L),
            fillInBlankDistractors = listOf("boredom", "nostalgia", "jealousy", "doubt", "homesickness", "envy", "hesitation", "generosity", "triumph", "laughter", "hunger", "greed", "kindness", "pride", "impatience", "optimism", "tenderness"),
            quizConflicts = listOf(36409L, 36421L, 36422L)),

        WordEntity(id = 36424, setId = 364, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "anhedonia", transliteration = "[ˌænhiːˈdoʊniə]",
            translation = "ангедония (неспособность радоваться)",
            definition = "A grey inability to enjoy anything — food, music, friends all flatten out.",
            definitionNative = "Серое состояние, когда еда, музыка и друзья больше не приносят удовольствия.",
            example = "Because of anhedonia, even his favourite music and food gave him no pleasure.",
            exampleNative = "Из-за anhedonia даже любимая музыка и еда не приносили ему удовольствия.",
            pos = "noun", semanticGroup = "emotions_dark_advanced",
            fillInBlankDistractors = listOf("euphoria", "stage fright", "claustrophobia", "schadenfreude", "shyness", "vanity", "optimism", "curiosity", "gluttony", "laziness", "stinginess", "baldness", "colour blindness", "short-sightedness", "illiteracy"),
            quizConflicts = listOf(36425L, 36410L, 36421L, 36407L)),

        WordEntity(id = 36425, setId = 364, languagePair = "en-ru", rarity = "EPIC",
            original = "languishing", transliteration = "[ˈlæŋɡwɪʃɪŋ]",
            translation = "душевный застой, прозябание",
            definition = "A flat in-between state — not depressed, not thriving, just running on empty.",
            definitionNative = "Вялое серединное состояние: не депрессия, но и не радость — просто пусто внутри.",
            example = "He was neither depressed nor thriving: psychologists call this empty middle state languishing.",
            exampleNative = "Он не был в депрессии, но и не радовался жизни: психологи называют это пустое промежуточное состояние languishing.",
            pos = "noun", semanticGroup = "emotions_dark_advanced", fillInBlankExclusions = listOf(36421L, 36422L, 36423L, 36424L),
            fillInBlankDistractors = listOf("mourning", "grieving", "panicking", "rejoicing", "gloating", "daydreaming", "sleepwalking", "hibernation", "celebrating", "bullying", "overeating", "hoarding", "gambling", "blushing", "stammering", "multitasking", "eavesdropping", "flirting"),
            quizConflicts = listOf(36421L, 36424L, 36402L, 36403L, 36407L, 36410L)),
    )
}
