package com.example.kartonki.data

import com.example.kartonki.data.db.entity.WordEntity
import com.example.kartonki.data.db.entity.WordSetEntity

/**
 * English vocabulary — Фразовые глаголы (L5, EPIC+LEGENDARY).
 *
 * Set 414: «Фразовые глаголы» — уровень носителя.
 *          Phrasal verbs уровня C2: архаичные, литературные, юридические,
 *          формальные регистры, эмоционально-возвышенная речь.
 *          Финальная ступень линейки L1 (410) – L2 (411) – L3 (412) – L4 (413).
 *          На этом уровне фразовые глаголы практически не встречаются
 *          в повседневной речи — они живут в поэзии, классической прозе,
 *          юридических документах и высоком стиле: abide by (= соблюдать
 *          закон), hark back (= восходить, отсылать к прошлому),
 *          languish in (= томиться в).
 *
 * Phrasal verbs остаются отдельным классом от:
 *   • обычных verbs (run, eat, sleep — одно слово)
 *   • idioms (kill two birds with one stone — образное выражение)
 *
 * Распределение редкости: 8 EPIC + 17 LEGENDARY.
 * EPIC — фразовые глаголы C1, формальные но всё ещё встречаемые в
 * академических текстах (adhere to, wind down, expound upon, embark upon,
 * elaborate on, marvel at, happen upon, stumble upon). LEGENDARY — C2+:
 * архаичная и литературная лексика (abide by, hark back, hew down,
 * wend along, give over, betake yourself, accede to, abound in,
 * infringe upon, divest of, pine for, mourn over, languish in, exult in,
 * prevail upon, light upon, dwell upon).
 *
 * ⚠️ Коллизии при подготовке (проверено grep'ом по `original = "..."`):
 *   все 25 phrasal verbs L5 свободны — пересечений с L1 (410), L2 (411),
 *   L3 (412), L4 (413) и прочими тематическими наборами не обнаружено.
 *   Близкие синонимы happen upon / stumble upon / light upon оставлены
 *   все три как канонические литературные phrasal verbs (chance upon
 *   уехал в L4); они различаются регистром: happen upon — нейтрально-
 *   литературное, stumble upon — частотный книжный, light upon —
 *   высокая поэзия.
 *
 * SemanticGroups (5 × 5):
 *   phrasal_l5_archaic_literary — abide by, hark back, hew down, wend along, give over
 *   phrasal_l5_formal_register  — adhere to, abound in, infringe upon, accede to, betake yourself
 *   phrasal_l5_legal_business   — wind down, divest of, expound upon, embark upon, elaborate on
 *   phrasal_l5_emotional_high   — pine for, mourn over, languish in, exult in, marvel at
 *   phrasal_l5_obscure          — happen upon, stumble upon, light upon, prevail upon, dwell upon
 *
 * Word IDs: setId × 100 + position (41401..41425).
 *
 * Все слова — pos = "phrase". fillInBlankExclusions пустые — заполнятся
 * через FILL_IN_BLANK pipeline централизованно после wave.
 */
object WordDataEnglishPhrasalVerbsL5 {

    val sets: List<WordSetEntity> = listOf(
        WordSetEntity(
            id = 414,
            languagePair = "en-ru",
            orderIndex = 414,
            name = "Фразовые глаголы",
            description = "Архаичные, литературные, юридические и эмоционально-возвышенные фразовые глаголы для уровня носителя",
            topic = "Фразовые глаголы",
            level = 5,
        ),
    )

    val words: List<WordEntity> = listOf(

        // ╔══════════════════════════════════════════════════════════════════╗
        // ║ Set 414 — Фразовые глаголы: уровень носителя (L5, EPIC+LEGENDARY)   ║
        // ╚══════════════════════════════════════════════════════════════════╝

        // ── phrasal_l5_archaic_literary (5) ────────────────────────────────

        WordEntity(id = 41401, setId = 414, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "abide by", transliteration = "[əˈbaɪd baɪ]", translation = "соблюдать, подчиняться",
            definition = "To accept and act according to a rule, law or decision, even reluctantly.",
            definitionNative = "Принимать правило, закон или решение и действовать в согласии с ним — даже неохотно.",
            example = "All players must abide by the rules or leave the game.",
            exampleNative = "Все игроки должны abide by правила или покинуть игру.",
            pos = "phrase", semanticGroup = "phrasal_l5_archaic_literary", fillInBlankExclusions = listOf(41402L, 41403L, 41404L, 41405L, 41406L),
            fillInBlankDistractors = listOf("tamper with", "clash with", "depart from", "laugh at", "profit from", "run out of", "look after", "take after", "fall for", "long for", "pay for", "grow out of", "break into", "bump into", "hide from", "boast of", "suffer from"),
            quizConflicts = listOf(41409L, 41406L)),

        WordEntity(id = 41402, setId = 414, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "hark back", transliteration = "[hɑrk bæk]", translation = "напоминать о прошлом, отсылать к былому",
            definition = "To remind one of something from the past or to return to an earlier subject.",
            definitionNative = "Быть похожим на что-то из старых времён или снова заводить речь о более ранней теме.",
            example = "The songs on her new album hark back to the jazz of her childhood.",
            exampleNative = "Песни с её нового альбома hark back к джазу её детства.",
            pos = "phrase", semanticGroup = "phrasal_l5_archaic_literary", fillInBlankExclusions = listOf(41401L, 41403L, 41404L, 41405L),
            fillInBlankDistractors = listOf("look forward", "report back", "write back", "ring back", "own up", "talk down", "sign up", "give in", "wake up", "stand up", "hold on", "face up", "settle down", "check in", "listen in", "log on", "calm down"),
            quizConflicts = listOf(41415L, 41425L)),

        WordEntity(id = 41403, setId = 414, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "hew down", transliteration = "[hju daʊn]", translation = "срубить, повергнуть",
            definition = "To make a tree or an enemy fall with heavy blows of an axe or sword.",
            definitionNative = "Свалить дерево или сразить врага сильными ударами топора или меча.",
            example = "It took the men two days to hew down the old oak with axes.",
            exampleNative = "У мужчин ушло два дня на то, чтобы hew down старый дуб топорами.",
            pos = "phrase", semanticGroup = "phrasal_l5_archaic_literary", fillInBlankExclusions = listOf(41401L, 41402L, 41404L, 41405L),
            fillInBlankDistractors = listOf("water down", "turn down", "narrow down", "play down", "calm down", "note down", "write down", "wrap up", "fold up", "sew up", "mop up", "switch off", "call off", "fill in", "hand over", "pass on", "look up to")),

        WordEntity(id = 41404, setId = 414, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "wend your way", transliteration = "[wɛnd jər weɪ]", translation = "неспешно брести, держать путь",
            definition = "To go somewhere slowly, often along a winding path.",
            definitionNative = "Двигаться медленно, никуда не торопясь, часто по извилистой дороге.",
            example = "At sunset you can wend your way down the quiet lanes to the sea.",
            exampleNative = "На закате можно wend your way по тихим улочкам к морю.",
            pos = "phrase", semanticGroup = "phrasal_l5_archaic_literary", fillInBlankExclusions = listOf(41401L, 41402L, 41403L, 41405L),
            quizConflicts = listOf(41410L, 41414L),
            fillInBlankDistractors = listOf("bar your way", "block your way", "pay your way", "change your mind", "hold your breath", "cross your fingers", "miss your train", "pack your bags", "keep your word", "break your promise", "clear your throat", "bite your tongue", "earn your living", "make your bed", "mind your language", "book your ticket")),

        WordEntity(id = 41405, setId = 414, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "give over", transliteration = "[ɡɪv ˈoʊvər]", translation = "перестать, прекратить",
            definition = "To stop doing something annoying — people say it when they have had enough.",
            definitionNative = "Больше не делать того, что раздражает, — так говорят, когда терпение кончилось.",
            example = "Oh, give over moaning, you two — it's only a little rain!",
            exampleNative = "Ой, give over ныть, вы двое, — это всего лишь небольшой дождик!",
            pos = "phrase", semanticGroup = "phrasal_l5_archaic_literary", fillInBlankExclusions = listOf(41401L, 41402L, 41403L, 41404L),
            quizConflicts = listOf(41409L, 41411L, 41412L),
            fillInBlankDistractors = listOf("look forward to", "think about", "insist on", "succeed in", "believe in", "dream of", "approve of", "boast of", "object to", "pay for", "benefit from", "concentrate on", "plan on", "long for", "look into")),

        // ── phrasal_l5_formal_register (5) ─────────────────────────────────

        WordEntity(id = 41406, setId = 414, languagePair = "en-ru", rarity = "EPIC",
            original = "adhere to", transliteration = "[ədˈhɪr tu]", translation = "придерживаться, неуклонно соблюдать",
            definition = "To behave according to a rule, agreement or belief without changing it.",
            definitionNative = "Действовать в строгом соответствии с правилом, соглашением или убеждением.",
            example = "Pilots must adhere to the safety rules on every single flight.",
            exampleNative = "Пилоты обязаны adhere to правил безопасности в каждом полёте.",
            pos = "phrase", semanticGroup = "phrasal_l5_formal_register", fillInBlankExclusions = listOf(41401L, 41407L, 41408L, 41409L, 41410L, 41413L, 41415L, 41425L),
            fillInBlankDistractors = listOf("object to", "contribute to", "amount to", "confess to", "resort to", "allude to", "look forward to", "lay claim to", "depart from", "tamper with", "profit from", "laugh at", "fall for", "run out of", "grow out of", "long for", "apologise for"),
            quizConflicts = listOf(41401L, 41409L)),

        WordEntity(id = 41407, setId = 414, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "abound in", transliteration = "[əˈbaʊnd ɪn]", translation = "изобиловать, быть полным",
            definition = "To have or contain very large numbers or amounts of something.",
            definitionNative = "Содержать что-то в огромном количестве — например, рыбу, если речь об озере.",
            example = "These warm, shallow waters abound in colourful fish.",
            exampleNative = "Эти тёплые мелководья abound in разноцветной рыбой.",
            pos = "phrase", semanticGroup = "phrasal_l5_formal_register", fillInBlankExclusions = listOf(41406L, 41408L, 41409L, 41410L, 41413L, 41415L, 41425L),
            fillInBlankDistractors = listOf("believe in", "invest in", "specialise in", "participate in", "succeed in", "confide in", "dabble in", "engage in", "suffer from", "recover from", "hide from", "compete with", "object to", "disapprove of", "laugh at", "look after", "take after")),

        WordEntity(id = 41408, setId = 414, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "infringe upon", transliteration = "[ɪnˈfrɪnʤ əˈpɑn]", translation = "посягать на, ущемлять",
            definition = "To act in a way that limits or violates someone's right or freedom.",
            definitionNative = "Ограничивать чью-то свободу или отбирать то, что положено человеку по закону.",
            example = "Cameras in the changing rooms would infringe upon the staff's privacy.",
            exampleNative = "Камеры в раздевалках стали бы infringe upon личное пространство сотрудников.",
            pos = "phrase", semanticGroup = "phrasal_l5_formal_register", fillInBlankExclusions = listOf(41406L, 41407L, 41409L, 41410L),
            fillInBlankDistractors = listOf("embark upon", "stumble upon", "dwell upon", "call upon", "insist upon", "rely upon", "frown upon", "look forward to", "apologise for", "long for", "vouch for", "plead for", "boast of", "approve of", "pay for", "believe in")),

        WordEntity(id = 41409, setId = 414, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "accede to", transliteration = "[əkˈsid tu]", translation = "согласиться на, уступить",
            definition = "To formally agree to a request or demand, often after some pressure.",
            definitionNative = "Официально принять чужую просьбу или требование — часто под давлением.",
            example = "The bank refused to accede to the robbers' demands and called the police.",
            exampleNative = "Банк отказался accede to требования грабителей и вызвал полицию.",
            pos = "phrase", semanticGroup = "phrasal_l5_formal_register", fillInBlankExclusions = listOf(41401L, 41406L, 41407L, 41408L, 41410L, 41413L, 41415L, 41420L, 41425L),
            quizConflicts = listOf(41424L, 41401L, 41405L, 41406L),
            fillInBlankDistractors = listOf("contribute to", "amount to", "look forward to", "lead up to", "belong to", "give rise to", "run out of", "profit from", "boast of", "long for", "take after", "make up for", "get over", "apologise for", "depend on", "grow out of")),

        WordEntity(id = 41410, setId = 414, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "betake yourself", transliteration = "[bɪˈteɪk jɔrˈsɛlf]", translation = "отправиться, удалиться",
            definition = "To go to a particular place, especially formally or in old-fashioned literary style.",
            definitionNative = "Пойти в какое-то место — слово книжное, из старинного литературного стиля.",
            example = "The hour is late, my friend — betake yourself to bed.",
            exampleNative = "Час уже поздний, друг мой, — betake yourself в постель.",
            pos = "phrase", semanticGroup = "phrasal_l5_formal_register", fillInBlankExclusions = listOf(41406L, 41407L, 41408L, 41409L),
            fillInBlankDistractors = listOf("introduce yourself", "compare yourself", "devote yourself", "reconcile yourself", "explain yourself", "apply yourself", "adapt yourself", "sell yourself", "prove yourself", "endear yourself", "express yourself", "justify yourself", "liken yourself", "address yourself", "repeat yourself", "forgive yourself", "defend yourself"),
            quizConflicts = listOf(41404L, 41414L)),

        // ── phrasal_l5_legal_business (5) ──────────────────────────────────

        WordEntity(id = 41411, setId = 414, languagePair = "en-ru", rarity = "EPIC",
            original = "wind down", transliteration = "[waɪnd daʊn]", translation = "сворачивать, постепенно закрывать",
            definition = "To gradually reduce the activity of a business or project until it ends.",
            definitionNative = "Шаг за шагом уменьшать работу фирмы или проекта, пока она не прекратится.",
            example = "With so few customers left, they decided to wind down the family business.",
            exampleNative = "Покупателей осталось так мало, что они решили wind down семейный бизнес.",
            pos = "phrase", semanticGroup = "phrasal_l5_legal_business", fillInBlankExclusions = listOf(41405L, 41412L, 41413L, 41414L, 41415L),
            quizConflicts = listOf(41412L, 41405L),
            fillInBlankDistractors = listOf("water down", "note down", "sum up", "print out", "log into", "sign for", "tear up", "switch off", "pick up", "try on", "dig up", "mix up", "fill in", "plug in", "heat up")),

        WordEntity(id = 41412, setId = 414, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "divest yourself of", transliteration = "[daɪˈvɛst jərˈsɛlf əv]", translation = "избавиться от (активов)",
            definition = "To formally sell or give up something you own, such as shares or a business.",
            definitionNative = "Продать или официально передать то, чем владеешь, — долю, акции или целое предприятие.",
            example = "To avoid a conflict of interest, you should divest yourself of your shares in the firm.",
            exampleNative = "Чтобы избежать конфликта интересов, вам следует divest yourself of своих акций этой фирмы.",
            pos = "phrase", semanticGroup = "phrasal_l5_legal_business", fillInBlankExclusions = listOf(41405L, 41411L, 41413L, 41414L, 41415L),
            quizConflicts = listOf(41411L, 41405L),
            fillInBlankDistractors = listOf("convince yourself of", "dedicate yourself to", "devote yourself to", "lend yourself to", "brace yourself for", "compare yourself to", "steel yourself for", "defend yourself against", "express yourself through", "throw yourself into", "lose yourself in", "introduce yourself to", "pride yourself on", "wrap yourself in", "adapt yourself to")),

        WordEntity(id = 41413, setId = 414, languagePair = "en-ru", rarity = "EPIC",
            original = "expound upon", transliteration = "[ɪkˈspaʊnd əˈpɑn]", translation = "подробно излагать, разъяснять",
            definition = "To explain or describe a topic in detail, especially in a formal or scholarly way.",
            definitionNative = "Обстоятельно, шаг за шагом раскрыть тему — обычно в учёной или официальной речи.",
            example = "Professors love to expound upon their theories for hours, even at parties.",
            exampleNative = "Профессора обожают часами expound upon свои теории, даже на вечеринках.",
            pos = "phrase", semanticGroup = "phrasal_l5_legal_business", fillInBlankExclusions = listOf(41401L, 41406L, 41409L, 41411L, 41412L, 41414L, 41415L, 41420L, 41425L),
            quizConflicts = listOf(41425L, 41415L),
            fillInBlankDistractors = listOf("infringe upon", "stumble upon", "happen upon", "chance upon", "embark upon", "impinge upon", "intrude upon", "encroach upon", "run out of", "break into", "recover from", "hide from", "wait for", "fall for", "cut down on", "do without")),

        WordEntity(id = 41414, setId = 414, languagePair = "en-ru", rarity = "EPIC",
            original = "embark upon", transliteration = "[ɪmˈbɑrk əˈpɑn]", translation = "приступить к, пуститься в",
            definition = "To begin a long, important or difficult enterprise, project or journey.",
            definitionNative = "Начать долгое, важное или трудное предприятие, проект или путешествие.",
            example = "Get some rest before you embark upon your long journey across the desert.",
            exampleNative = "Отдохни, прежде чем embark upon своё долгое путешествие через пустыню.",
            pos = "phrase", semanticGroup = "phrasal_l5_legal_business", fillInBlankExclusions = listOf(41406L, 41411L, 41412L, 41413L, 41415L, 41419L, 41420L, 41425L),
            fillInBlankDistractors = listOf("infringe upon", "frown upon", "prevail upon", "stumble upon", "rely upon", "impinge upon", "run into", "do without", "fall for", "sign for", "take after", "make fun of", "comply with", "vouch for", "knock on", "feed on", "break into"),
            quizConflicts = listOf(41410L, 41404L)),

        WordEntity(id = 41415, setId = 414, languagePair = "en-ru", rarity = "EPIC",
            original = "elaborate on", transliteration = "[ɪˈlæbəˌreɪt ɑn]", translation = "рассказать подробнее, развить мысль",
            definition = "To give more details or further information about something already mentioned.",
            definitionNative = "Добавить новые детали или сведения к тому, что уже прозвучало.",
            example = "You said the trip was awful — could you elaborate on that a little?",
            exampleNative = "Вы сказали, что поездка была ужасной, — не могли бы вы немного elaborate on это?",
            pos = "phrase", semanticGroup = "phrasal_l5_legal_business", fillInBlankExclusions = listOf(41401L, 41405L, 41406L, 41409L, 41411L, 41412L, 41413L, 41414L, 41425L),
            fillInBlankDistractors = listOf("count on", "insist on", "step on", "live on", "depend on", "operate on", "spy on", "bet on", "tread on", "rely on", "try on", "switch on", "knock on", "feed on", "pick on", "run into", "look after", "take after"),
            quizConflicts = listOf(41402L, 41413L, 41425L)),

        // ── phrasal_l5_emotional_high (5) ──────────────────────────────────

        WordEntity(id = 41416, setId = 414, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "pine for", transliteration = "[paɪn fɔr]", translation = "тосковать по, томиться без",
            definition = "To miss someone or something deeply and to long for their return or presence.",
            definitionNative = "Глубоко скучать по кому-то или чему-то и страстно желать их возвращения.",
            example = "Some dogs pine for their owners and refuse to eat until they return.",
            exampleNative = "Некоторые собаки pine for своим хозяевам и отказываются есть, пока те не вернутся.",
            pos = "phrase", semanticGroup = "phrasal_l5_emotional_high", fillInBlankExclusions = listOf(41417L, 41418L, 41419L, 41420L, 41425L),
            fillInBlankDistractors = listOf("pay for", "vote for", "shop for", "cook for", "answer for", "stand in for", "apologise for", "speak for", "vouch for", "run into", "bump into", "laugh at", "make fun of", "boast of", "argue with", "compete with"),
            quizConflicts = listOf(41417L, 41418L, 41425L)),

        WordEntity(id = 41417, setId = 414, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "mourn over", transliteration = "[mɔrn ˈoʊvər]", translation = "оплакивать, скорбеть о",
            definition = "To feel and express deep sorrow over a loss, especially of a person or an era.",
            definitionNative = "Испытывать и выражать глубокую печаль из-за утраты — обычно человека или эпохи.",
            example = "The whole village came together to mourn over the sailors lost in the storm.",
            exampleNative = "Вся деревня собралась вместе, чтобы mourn over моряков, погибших в шторм.",
            pos = "phrase", semanticGroup = "phrasal_l5_emotional_high", fillInBlankExclusions = listOf(41416L, 41418L, 41419L, 41420L, 41425L),
            fillInBlankDistractors = listOf("gloat over", "fight over", "trip over", "take over", "look over", "run over", "laugh at", "smile at", "jeer at", "rejoice at", "marvel at", "boast of", "take after", "show off", "compete with", "vote for", "bump into"),
            quizConflicts = listOf(41416L, 41425L, 41418L)),

        WordEntity(id = 41418, setId = 414, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "languish in", transliteration = "[ˈlæŋɡwɪʃ ɪn]", translation = "томиться, чахнуть в",
            definition = "To exist in an unpleasant or weakening state for a long time without hope.",
            definitionNative = "Долго пребывать в тяжёлом или ослабляющем состоянии без надежды.",
            example = "Innocent people sometimes languish in prison for years before the truth comes out.",
            exampleNative = "Невиновные люди порой годами languish in тюрьме, прежде чем правда выйдет наружу.",
            pos = "phrase", semanticGroup = "phrasal_l5_emotional_high", fillInBlankExclusions = listOf(41416L, 41417L, 41419L, 41420L),
            fillInBlankDistractors = listOf("believe in", "confide in", "take part in", "specialise in", "invest in", "succeed in", "delight in", "result in", "abound in", "dabble in", "laugh at", "look after", "apply for", "approve of", "vote for", "run into", "long for", "boast of"),
            quizConflicts = listOf(41416L, 41417L)),

        WordEntity(id = 41419, setId = 414, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "exult in", transliteration = "[ɪɡˈzʌlt ɪn]", translation = "ликовать, торжествовать",
            definition = "To show great joy and triumph over a victory, achievement or another's defeat.",
            definitionNative = "Бурно радоваться победе, успеху или даже чужому поражению.",
            example = "Even the quietest players could not help but exult in their first gold medal.",
            exampleNative = "Даже самые тихие игроки не могли не exult in своей первой золотой медали.",
            pos = "phrase", semanticGroup = "phrasal_l5_emotional_high", fillInBlankExclusions = listOf(41413L, 41415L, 41416L, 41417L, 41418L, 41420L, 41425L),
            fillInBlankDistractors = listOf("languish in", "confide in", "specialise in", "invest in", "dabble in", "mourn over", "grieve over", "brood over", "despair of", "run out of", "grow out of", "look into", "take after", "resort to", "tamper with", "do without", "lag behind"),
            quizConflicts = listOf(41420L)),

        WordEntity(id = 41420, setId = 414, languagePair = "en-ru", rarity = "EPIC",
            original = "marvel at", transliteration = "[ˈmɑrvəl æt]", translation = "восхищаться, дивиться",
            definition = "To feel great surprise and admiration when looking at something extraordinary.",
            definitionNative = "Смотреть на что-то необычное с изумлением и восторгом.",
            example = "Visitors still marvel at the tiny details carved into the cathedral's stone walls.",
            exampleNative = "Посетители до сих пор marvel at крошечным деталям, высеченным в каменных стенах собора.",
            pos = "phrase", semanticGroup = "phrasal_l5_emotional_high", fillInBlankExclusions = listOf(41413L, 41415L, 41416L, 41417L, 41418L, 41419L, 41421L, 41422L, 41423L, 41425L),
            fillInBlankDistractors = listOf("shout at", "wave at", "aim at", "hint at", "jump at", "snap at", "bark at", "wink at", "excel at", "run out of", "suffer from", "compete with", "listen to", "argue with", "apologise to", "grow out of", "wait for"),
            quizConflicts = listOf(41419L)),

        // ── phrasal_l5_obscure (5) ─────────────────────────────────────────

        WordEntity(id = 41421, setId = 414, languagePair = "en-ru", rarity = "EPIC",
            original = "happen upon", transliteration = "[ˈhæpən əˈpɑn]", translation = "случайно встретить, натолкнуться на",
            definition = "To find someone or something by chance, without searching for them.",
            definitionNative = "Увидеть или найти кого-то или что-то ненароком, не ища специально.",
            example = "Walk down any side street and you may happen upon a charming little café.",
            exampleNative = "Пройдитесь по любой боковой улочке — и вы можете happen upon очаровательное маленькое кафе.",
            pos = "phrase", semanticGroup = "phrasal_l5_obscure", fillInBlankExclusions = listOf(41416L, 41417L, 41419L, 41420L, 41422L, 41423L, 41424L, 41425L),
            fillInBlankDistractors = listOf("rely upon", "dwell upon", "infringe upon", "prevail upon", "frown upon", "expound upon", "look like", "dress up as", "run out of", "agree with", "consist of", "take after", "suffer from", "apologise to", "listen to", "fall out with", "break up with"),
            quizConflicts = listOf(41422L, 41423L)),

        WordEntity(id = 41422, setId = 414, languagePair = "en-ru", rarity = "EPIC",
            original = "stumble upon", transliteration = "[ˈstʌmbəl əˈpɑn]", translation = "наткнуться на, неожиданно обнаружить",
            definition = "To discover something unexpectedly while doing or looking for something else.",
            definitionNative = "Вдруг увидеть что-то интересное, когда ищешь совсем другое или просто занят делом.",
            example = "If you dig in the garden, you might stumble upon a box of old coins.",
            exampleNative = "Если копать в саду, можно stumble upon коробку старых монет.",
            pos = "phrase", semanticGroup = "phrasal_l5_obscure", fillInBlankExclusions = listOf(41413L, 41415L, 41416L, 41417L, 41419L, 41420L, 41421L, 41423L, 41424L, 41425L),
            fillInBlankDistractors = listOf("infringe upon", "frown upon", "prevail upon", "embark upon", "dwell upon", "expound upon", "run out of", "look up to", "grow into", "agree with", "suffer from", "belong to", "apologise to", "argue with", "compete with", "recover from", "comply with"),
            quizConflicts = listOf(41421L, 41423L)),

        WordEntity(id = 41423, setId = 414, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "light upon", transliteration = "[laɪt əˈpɑn]", translation = "набрести на (идею, находку)",
            definition = "To suddenly discover or think of something good, as if by chance.",
            definitionNative = "Вдруг, словно случайно, обнаружить что-то или прийти к удачной мысли.",
            example = "Poets may spend days searching before they light upon the perfect rhyme.",
            exampleNative = "Поэты порой ищут целыми днями, прежде чем light upon идеальную рифму.",
            pos = "phrase", semanticGroup = "phrasal_l5_obscure", fillInBlankExclusions = listOf(41401L, 41406L, 41413L, 41415L, 41419L, 41420L, 41421L, 41422L, 41424L, 41425L),
            fillInBlankDistractors = listOf("frown upon", "infringe upon", "embark upon", "intrude upon", "encroach upon", "prevail upon", "run out of", "get rid of", "apologise for", "look down on", "laugh at", "object to", "tamper with", "quarrel with", "hide from", "recover from", "vouch for", "grow out of"),
            quizConflicts = listOf(41421L, 41422L)),

        WordEntity(id = 41424, setId = 414, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "prevail upon", transliteration = "[priˈveɪl əˈpɑn]", translation = "уговорить, склонить",
            definition = "To successfully persuade someone to do something, often after careful argument.",
            definitionNative = "Добиться, чтобы человек согласился что-то сделать, — часто вескими доводами.",
            example = "We managed to prevail upon Grandpa to see a doctor about his knee.",
            exampleNative = "Нам удалось prevail upon дедушку показаться врачу из-за колена.",
            pos = "phrase", semanticGroup = "phrasal_l5_obscure", fillInBlankExclusions = listOf(41421L, 41422L, 41423L, 41425L),
            fillInBlankDistractors = listOf("stumble upon", "happen upon", "frown upon", "infringe upon", "look after", "look up to", "laugh at", "smile at", "take after", "gossip about", "spy on", "bump into", "run into", "compete with", "make fun of", "hide from", "apologise to"),
            quizConflicts = listOf(41409L)),

        WordEntity(id = 41425, setId = 414, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "dwell upon", transliteration = "[dwɛl əˈpɑn]", translation = "зацикливаться на, подолгу размышлять о",
            definition = "To think, speak or write about something for a long time, often in painful detail.",
            definitionNative = "Снова и снова прокручивать в голове одно и то же — часто что-то неприятное.",
            example = "Try not to dwell upon past mistakes; nobody can change them now.",
            exampleNative = "Старайся не dwell upon прошлых ошибках: теперь их уже никто не изменит.",
            pos = "phrase", semanticGroup = "phrasal_l5_obscure", fillInBlankExclusions = listOf(41406L, 41413L, 41415L, 41416L, 41417L, 41418L, 41420L, 41421L, 41422L, 41423L, 41424L),
            fillInBlankDistractors = listOf("embark upon", "happen upon", "prevail upon", "light upon", "look forward to", "run out of", "wait for", "take after", "compete with", "depend on", "vote for", "shop for", "invest in", "specialise in", "fall for", "break into", "look after", "bump into"),
            quizConflicts = listOf(41413L, 41415L, 41416L, 41417L, 41402L)),
    )
}
