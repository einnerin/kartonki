package com.example.kartonki.data

import com.example.kartonki.data.db.entity.WordEntity
import com.example.kartonki.data.db.entity.WordSetEntity

/**
 * English vocabulary — Политика (level 1, основы / A1).
 *
 * Set 330: «Политика: основы» — базовая лексика про власть, страны, людей,
 * выступления, войну и мир для повседневных разговоров (COMMON / UNCOMMON,
 * преобладает COMMON).
 *
 * Дополняет уже существующие сеты темы «Политика» в en-ru:
 *   - Set 38, 48, 56, 57, 58, 65, 67, 75 (WordDataEnglish.kt) — L2-L4.
 *   - Set 236 (WordDataEnglishExpanded.kt) — L2 базовая лексика.
 *   - Set 237 (WordDataEnglishExpanded.kt) — L3 системы и термины.
 *   - Set 331 (parallel session)            — L5 (создаётся параллельно).
 *
 * Слова из этого сета не пересекаются ни с одним из 10 уже существующих
 * en-ru сетов темы «Политика» (проверено grep по `original = "..."`).
 * Cross-topic дубли с set 11 (geography), 31 (history), 22 (work) и пр. —
 * допустимы по политике проекта: одно слово в разных темах не запрещено.
 *
 * SemanticGroups (5 × 5):
 *   politics_country     — country, capital, flag, nation, border
 *   politics_people      — chief, mayor, queen, public, ambassador
 *   politics_actions     — support, march, speech, meeting, agreement
 *   politics_concepts    — rule, news, unity, kingdom, republic
 *   politics_war_peace   — war, army, soldier, weapon, embassy
 *
 * Word IDs: 33001..33025 (setId × 100 + position).
 */
object WordDataEnglishPoliticsL1 {

    val sets: List<WordSetEntity> = listOf(
        WordSetEntity(
            id = 330, name = "Политика",
            description = "Базовая лексика про власть, выборы и страны для повседневных разговоров",
            languagePair = "en-ru",
            orderIndex = 145,
            topic = "Политика", level = 1),
    )

    val words: List<WordEntity> = listOf(

        // ── politics_country (5) ─────────────────────────────────────────

        WordEntity(id = 33001, setId = 330, languagePair = "en-ru", rarity = "COMMON",
            original = "country", transliteration = "[ˈkəntri]", translation = "страна",
            definition = "A large area of land with its own people, leaders and laws.",
            definitionNative = "Большая земля со своими жителями, правителями и законами.",
            example = "In the fairy tale, the country has ten cities and one king.",
            exampleNative = "В сказке у этой country десять городов и один король.",
            pos = "noun", semanticGroup = "politics_country", fillInBlankExclusions = listOf(33002L, 33003L, 33004L, 33005L, 33019L, 33020L),
            fillInBlankDistractors = listOf("village", "castle", "palace", "street", "market", "bridge", "tower", "school", "house", "garden", "farm", "shop", "kitchen", "park", "hotel", "church", "forest"),
            quizConflicts = listOf(33019L, 33004L, 33020L)),

        WordEntity(id = 33002, setId = 330, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "capital", transliteration = "[ˈkæpɪtəl]", translation = "столица",
            definition = "The main city of a land — where the leaders and parliament sit.",
            definitionNative = "Главный город страны — здесь работают правительство и парламент.",
            example = "The biggest city in the kingdom became its capital.",
            exampleNative = "Самый большой город королевства стал его capital.",
            pos = "noun", semanticGroup = "politics_country", fillInBlankExclusions = listOf(33001L, 33003L, 33004L, 33005L),
            fillInBlankDistractors = listOf("border", "flag", "army", "queen", "king", "soldier", "mayor", "village", "castle", "farm", "garden", "river", "forest", "island", "bridge", "kitchen", "desert", "mountain")),

        WordEntity(id = 33003, setId = 330, languagePair = "en-ru", rarity = "COMMON",
            original = "flag", transliteration = "[flæɡ]", translation = "флаг",
            definition = "A coloured cloth on a pole — the symbol of a land or a team.",
            definitionNative = "Цветная ткань на палке — знак страны или команды.",
            example = "A black flag was flying from the mast of the pirate ship.",
            exampleNative = "На мачте пиратского корабля развевался чёрный flag.",
            pos = "noun", semanticGroup = "politics_country", fillInBlankExclusions = listOf(33001L, 33002L, 33004L, 33005L),
            fillInBlankDistractors = listOf("sword", "cannon", "crown", "weapon", "soldier", "anchor", "boat", "chest", "coin", "horse", "box", "table", "door", "ring", "book", "cup", "boot", "bridge")),

        WordEntity(id = 33004, setId = 330, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "nation", transliteration = "[ˈneɪʃən]", translation = "нация",
            definition = "A whole people who share one land, language and history together.",
            definitionNative = "Все жители одной земли с общим языком и историей.",
            example = "Millions of people who share one language and history often feel like one nation.",
            exampleNative = "Миллионы людей с общим языком и историей часто чувствуют себя одной nation.",
            pos = "noun", semanticGroup = "politics_country", fillInBlankExclusions = listOf(33001L, 33002L, 33003L, 33005L, 33009L, 33022L),
            fillInBlankDistractors = listOf("border", "capital", "embassy", "flag", "mayor", "agreement", "speech", "meeting", "minister", "election", "vote", "law", "tax", "rule", "weapon", "castle", "palace", "bridge"),
            quizConflicts = listOf(33001L, 33009L, 33018L, 33019L, 33020L)),

        WordEntity(id = 33005, setId = 330, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "border", transliteration = "[ˈbɔrdər]", translation = "граница",
            definition = "The line where one land ends and another one starts.",
            definitionNative = "Линия, где кончается одна земля и начинается другая.",
            example = "The river marks the border between the two kingdoms.",
            exampleNative = "Река обозначает border между двумя королевствами.",
            pos = "noun", semanticGroup = "politics_country", fillInBlankExclusions = listOf(33001L, 33002L, 33003L, 33004L),
            fillInBlankDistractors = listOf("embassy", "army", "capital", "soldier", "flag", "queen", "weapon", "speech", "law", "vote", "minister", "castle", "palace", "village", "crown", "market", "ticket", "harbour")),

        // ── politics_people (5) ──────────────────────────────────────────

        WordEntity(id = 33006, setId = 330, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "chief", transliteration = "[ʧif]", translation = "вождь",
            definition = "The head of a tribe — the one everyone there follows and obeys.",
            definitionNative = "Глава племени — тот, кого все слушаются и за кем идут.",
            example = "The tribe chose its bravest and wisest hunter as its new chief.",
            exampleNative = "Своим новым chief племя выбрало самого храброго и мудрого охотника.",
            pos = "noun", semanticGroup = "politics_people", fillInBlankExclusions = listOf(33007L, 33008L, 33009L, 33010L),
            fillInBlankDistractors = listOf("enemy", "prisoner", "stranger", "guest", "army", "border", "capital", "flag", "kingdom", "village", "neighbour", "tourist", "passenger", "customer", "patient", "pupil", "baby", "horse"),
            quizConflicts = listOf(33008L, 33010L, 33007L)),

        WordEntity(id = 33007, setId = 330, languagePair = "en-ru", rarity = "COMMON",
            original = "mayor", transliteration = "[ˈmeɪər]", translation = "мэр",
            definition = "The top person of a city — chosen by the people to run their town.",
            definitionNative = "Главный человек в городе: жители выбирают его, чтобы он решал городские дела.",
            example = "The mayor runs our town from an office in the town hall.",
            exampleNative = "Нашим городом mayor управляет из кабинета в ратуше.",
            pos = "noun", semanticGroup = "politics_people", fillInBlankExclusions = listOf(33006L, 33008L, 33009L, 33010L),
            fillInBlankDistractors = listOf("soldier", "ambassador", "judge", "spy", "guard", "teacher", "baker", "farmer", "driver", "singer", "cook", "student", "nurse", "tourist", "pilot", "waiter", "gardener", "dentist"),
            quizConflicts = listOf(33008L, 33006L)),

        WordEntity(id = 33008, setId = 330, languagePair = "en-ru", rarity = "COMMON",
            original = "queen", transliteration = "[kwin]", translation = "королева",
            definition = "A woman who rules a land, or the wife of a ruling monarch.",
            definitionNative = "Женщина, правящая страной, или жена правящего монарха.",
            example = "She married the king and became the new queen.",
            exampleNative = "Она вышла замуж за короля и стала новой queen.",
            pos = "noun", semanticGroup = "politics_people", fillInBlankExclusions = listOf(33006L, 33007L, 33009L, 33010L),
            fillInBlankDistractors = listOf("mayor", "ambassador", "soldier", "knight", "guard", "judge", "captain", "spy", "maid", "cook", "teacher", "nurse", "doctor", "driver", "singer", "farmer"),
            quizConflicts = listOf(33006L, 33007L)),

        WordEntity(id = 33009, setId = 330, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "public", transliteration = "[ˈpəblɪk]", translation = "общественность, публика",
            definition = "All the ordinary people of a country, taken together as a whole.",
            definitionNative = "Все обычные люди страны, взятые вместе как одно целое.",
            example = "The old palace is now a museum, open to the general public.",
            exampleNative = "Старый дворец — теперь музей, открытый для широкой public.",
            pos = "noun", semanticGroup = "politics_people", fillInBlankExclusions = listOf(33001L, 33004L, 33006L, 33007L, 33008L, 33010L),
            fillInBlankDistractors = listOf("army", "embassy", "capital", "border", "flag", "speech", "war", "weapon", "soldier", "law", "king", "mayor", "minister", "kingdom", "agreement", "crown", "castle", "guard"),
            quizConflicts = listOf(33004L, 33012L)),

        WordEntity(id = 33010, setId = 330, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "ambassador", transliteration = "[æmˈbæsədər]", translation = "посол",
            definition = "A senior person sent abroad to speak for their country's leader.",
            definitionNative = "Важный человек, который живёт за границей и говорит там от имени своей страны.",
            example = "The king sent his best ambassador to speak for him at a foreign court.",
            exampleNative = "Король отправил своего лучшего ambassador говорить от его имени при чужом дворе.",
            pos = "noun", semanticGroup = "politics_people", fillInBlankExclusions = listOf(33006L, 33007L, 33008L, 33009L, 33023L),
            fillInBlankDistractors = listOf("army", "weapon", "archer", "castle", "sword", "horse", "hunter", "blacksmith", "cook", "gardener", "tailor", "baker", "dancer", "painter", "shoemaker", "farmer", "barber", "carpenter"),
            quizConflicts = listOf(33025L, 33006L)),

        // ── politics_actions (5) ─────────────────────────────────────────

        WordEntity(id = 33011, setId = 330, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "support", transliteration = "[səˈpɔrt]", translation = "поддерживать",
            definition = "To stand on someone's side and help them with words, money or work.",
            definitionNative = "Быть на чьей-то стороне и помогать словом, деньгами или работой.",
            example = "Real friends always support you, even when everyone else is against you.",
            exampleNative = "Настоящие друзья всегда support тебя, даже когда все остальные против.",
            pos = "verb", semanticGroup = "politics_actions",
            fillInBlankDistractors = listOf("attack", "punish", "blame", "insult", "arrest", "fight", "threaten", "elect", "ignore", "forget", "rob", "cheat", "sell", "copy", "count", "borrow", "hire")),

        WordEntity(id = 33012, setId = 330, languagePair = "en-ru", rarity = "COMMON",
            original = "march", transliteration = "[mɑrʧ]", translation = "марш, шествие",
            definition = "A large walk through the streets — to show what a crowd thinks.",
            definitionNative = "Движение большой колонны людей по улицам — на празднике или в знак протеста.",
            example = "Thousands of people walked through the streets in a long march.",
            exampleNative = "Тысячи людей прошли по улицам в длинном march.",
            pos = "noun", semanticGroup = "politics_actions", fillInBlankExclusions = listOf(33013L, 33014L, 33015L),
            fillInBlankDistractors = listOf("speech", "meeting", "war", "vote", "law", "rule", "message", "lesson", "letter", "song", "story", "film", "book", "holiday", "test", "dinner", "shower"),
            quizConflicts = listOf(33009L, 33014L)),

        WordEntity(id = 33013, setId = 330, languagePair = "en-ru", rarity = "COMMON",
            original = "speech", transliteration = "[spiʧ]", translation = "речь",
            definition = "A talk given in front of a crowd — usually planned in advance.",
            definitionNative = "То, что человек говорит перед толпой, обычно подготовив слова заранее.",
            example = "The mayor gave a short speech at the wedding, and everyone clapped.",
            exampleNative = "Мэр произнёс на свадьбе короткую speech, и все захлопали.",
            pos = "noun", semanticGroup = "politics_actions", fillInBlankExclusions = listOf(33012L, 33014L, 33015L),
            fillInBlankDistractors = listOf("meeting", "march", "war", "border", "army", "law", "soldier", "kingdom", "newspaper", "queue", "street", "river", "week", "train", "winter", "table", "holiday"),
            quizConflicts = listOf(33014L)),

        WordEntity(id = 33014, setId = 330, languagePair = "en-ru", rarity = "COMMON",
            original = "meeting", transliteration = "[ˈmitɪŋ]", translation = "собрание",
            definition = "An event where several people come together to talk and decide things.",
            definitionNative = "Встреча, на которой несколько человек обсуждают дела и вместе что-то решают.",
            example = "The villagers held a meeting to decide where to build the bridge.",
            exampleNative = "Жители деревни провели meeting, чтобы решить, где строить мост.",
            pos = "noun", semanticGroup = "politics_actions", fillInBlankExclusions = listOf(33012L, 33013L, 33015L),
            quizConflicts = listOf(33012L, 33013L, 33015L),
            fillInBlankDistractors = listOf("parade", "wedding", "festival", "funeral", "concert", "flag", "weapon", "sword", "dance", "candle", "cup", "spoon", "ticket", "lantern", "hammer")),

        WordEntity(id = 33015, setId = 330, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "agreement", transliteration = "[əˈɡrimənt]", translation = "соглашение",
            definition = "A promise two sides make to each other, often written down and signed.",
            definitionNative = "Общее решение двух сторон, которые пообещали что-то друг другу и подписали бумагу.",
            example = "The two kings finally signed their agreement to stop the war.",
            exampleNative = "Два короля наконец подписали своё agreement о прекращении войны.",
            pos = "noun", semanticGroup = "politics_actions",
            fillInBlankDistractors = listOf("army", "border", "soldier", "weapon", "palace", "capital", "embassy", "flag", "kingdom", "country", "ambassador", "crown", "castle", "horse", "sword", "village", "throne"),
            quizConflicts = listOf(33016L, 33018L, 33014L)),

        // ── politics_concepts (5) ────────────────────────────────────────

        WordEntity(id = 33016, setId = 330, languagePair = "en-ru", rarity = "COMMON",
            original = "rule", transliteration = "[rul]", translation = "правило",
            definition = "Something that tells you what you may or may not do — in a game, say.",
            definitionNative = "То, что говорит, как можно и как нельзя поступать, — например, в игре или в школе.",
            example = "The most important rule in this game is not to cheat.",
            exampleNative = "Самое важное rule в этой игре — не жульничать.",
            pos = "noun", semanticGroup = "politics_concepts", fillInBlankExclusions = listOf(33017L, 33018L, 33019L, 33020L),
            fillInBlankDistractors = listOf("score", "round", "prize", "card", "board", "ball", "piece", "number", "minute", "meeting", "speech", "flag", "colour", "picture", "song", "place", "toy", "name"),
            quizConflicts = listOf(33015L)),

        WordEntity(id = 33017, setId = 330, languagePair = "en-ru", rarity = "COMMON",
            original = "news", transliteration = "[nuz]", translation = "новости",
            definition = "Reports about what just happened — on TV, radio or in a paper.",
            definitionNative = "Сообщения о том, что только что случилось — по ТВ, радио или в газете.",
            example = "I have good news: your lost dog is at home!",
            exampleNative = "У меня хорошие news: твой потерявшийся пёс дома!",
            pos = "noun", semanticGroup = "politics_concepts", fillInBlankExclusions = listOf(33016L, 33018L, 33019L, 33020L),
            fillInBlankDistractors = listOf("advice", "rules", "meetings", "manners", "music", "weather", "health", "food", "bread", "coffee", "water", "homework", "cheese", "fruit", "furniture", "tea", "milk", "shoes")),

        WordEntity(id = 33018, setId = 330, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "unity", transliteration = "[ˈjunɪti]", translation = "единство",
            definition = "The state of many different people standing together as one team.",
            definitionNative = "Сплочённость: разные люди помогают друг другу и действуют сообща.",
            example = "There was no unity among the tribes, so each one fought the enemy alone.",
            exampleNative = "Между племенами не было unity, поэтому каждое сражалось с врагом в одиночку.",
            pos = "noun", semanticGroup = "politics_concepts", fillInBlankExclusions = listOf(33011L, 33016L, 33017L, 33019L, 33020L, 33021L),
            fillInBlankDistractors = listOf("war", "crime", "violence", "hatred", "anger", "jealousy", "greed", "poverty", "wealth", "hunger", "tourism", "traffic", "music", "fashion", "art", "boredom", "laughter"),
            quizConflicts = listOf(33004L, 33015L)),

        WordEntity(id = 33019, setId = 330, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "kingdom", transliteration = "[ˈkɪŋdəm]", translation = "королевство",
            definition = "A country where the ruler sits on a throne and passes power to a child.",
            definitionNative = "Страна, где правитель сидит на троне и передаёт власть по наследству.",
            example = "For forty years, a wise king ruled this small mountain kingdom.",
            exampleNative = "Сорок лет этим маленьким горным kingdom правил мудрый король.",
            pos = "noun", semanticGroup = "politics_concepts", fillInBlankExclusions = listOf(33001L, 33004L, 33005L, 33016L, 33017L, 33018L, 33020L),
            fillInBlankDistractors = listOf("border", "flag", "crown", "embassy", "soldier", "weapon", "war", "meeting", "speech", "bridge", "road", "path", "river", "lake", "hut", "hotel", "horse", "goat"),
            quizConflicts = listOf(33001L, 33020L, 33004L)),

        WordEntity(id = 33020, setId = 330, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "republic", transliteration = "[riˈpəblɪk]", translation = "республика",
            definition = "A country with no king — its head is chosen by the people.",
            definitionNative = "Страна без короля — её главу выбирает народ.",
            example = "A republic has no king or queen — it usually has a president.",
            exampleNative = "В republic нет короля или королевы — обычно там есть президент.",
            pos = "noun", semanticGroup = "politics_concepts", fillInBlankExclusions = listOf(33001L, 33004L, 33016L, 33017L, 33019L),
            quizConflicts = listOf(33001L, 33019L, 33004L),
            fillInBlankDistractors = listOf("kingdom", "monarchy", "palace", "castle", "crown", "throne", "soldier", "forest", "desert", "market", "hotel", "hospital", "farm", "restaurant", "garden", "ship")),

        // ── politics_war_peace (5) ───────────────────────────────────────

        WordEntity(id = 33021, setId = 330, languagePair = "en-ru", rarity = "COMMON",
            original = "war", transliteration = "[wɔr]", translation = "война",
            definition = "A long, bloody fight between two countries with armies and guns.",
            definitionNative = "Долгая кровавая борьба двух стран с армиями и оружием.",
            example = "After ten years of war, the two kingdoms made peace.",
            exampleNative = "После десяти лет war два королевства заключили мир.",
            pos = "noun", semanticGroup = "politics_war_peace", fillInBlankExclusions = listOf(33012L, 33022L, 33023L, 33024L, 33025L),
            fillInBlankDistractors = listOf("friendship", "unity", "love", "news", "music", "study", "school", "sleep", "snow", "sunshine", "homework", "housework", "football", "cooking", "fun", "rest", "holiday"),
            quizConflicts = listOf(33022L)),

        WordEntity(id = 33022, setId = 330, languagePair = "en-ru", rarity = "COMMON",
            original = "army", transliteration = "[ˈɑrmi]", translation = "армия",
            definition = "All the soldiers who fight on land for a country in a war.",
            definitionNative = "Все солдаты, которые воюют за свою страну на суше.",
            example = "The king's army has ten thousand soldiers and five hundred horses.",
            exampleNative = "В army короля десять тысяч солдат и пятьсот лошадей.",
            pos = "noun", semanticGroup = "politics_war_peace", fillInBlankExclusions = listOf(33012L, 33021L, 33023L, 33024L, 33025L),
            fillInBlankDistractors = listOf("flag", "weapon", "crown", "sword", "speech", "meeting", "throne", "horse", "boat", "garden", "kitchen", "dinner", "bed", "birthday", "hat", "letter", "ring", "table"),
            quizConflicts = listOf(33021L, 33023L)),

        WordEntity(id = 33023, setId = 330, languagePair = "en-ru", rarity = "COMMON",
            original = "soldier", transliteration = "[ˈsoʊlʤər]", translation = "солдат",
            definition = "A man or woman in uniform who fights for their country.",
            definitionNative = "Человек в военной форме, который воюет за свою страну.",
            example = "Every soldier in the army got new boots and a warm uniform.",
            exampleNative = "Каждый soldier в армии получил новые сапоги и тёплую форму.",
            pos = "noun", semanticGroup = "politics_war_peace", fillInBlankExclusions = listOf(33006L, 33021L, 33022L, 33024L, 33025L),
            quizConflicts = listOf(33022L),
            fillInBlankDistractors = listOf("ambassador", "mayor", "king", "queen", "weapon", "farmer", "tourist", "student", "waiter", "child", "shopkeeper", "grandmother", "customer", "baby", "passenger")),

        WordEntity(id = 33024, setId = 330, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "weapon", transliteration = "[ˈwɛpən]", translation = "оружие",
            definition = "A tool made for hurting people — like a gun, knife or bomb.",
            definitionNative = "То, чем ранят или убивают в бою: меч, пистолет, нож или бомба.",
            example = "The knight lost his sword, his only weapon, in the deep river.",
            exampleNative = "Рыцарь потерял в глубокой реке меч — своё единственное weapon.",
            pos = "noun", semanticGroup = "politics_war_peace", fillInBlankExclusions = listOf(33003L, 33021L, 33022L, 33023L, 33025L),
            fillInBlankDistractors = listOf("helmet", "shield", "soldier", "castle", "horse", "servant", "son", "child", "shirt", "coat", "boot", "meal", "home", "book", "coin", "map", "letter")),

        WordEntity(id = 33025, setId = 330, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "embassy", transliteration = "[ˈɛmbəsi]", translation = "посольство",
            definition = "A building in a foreign capital where a country's diplomats work.",
            definitionNative = "Здание в чужой столице, где работают дипломаты и выдают визы.",
            example = "If you lose your passport abroad, your country's embassy can help you.",
            exampleNative = "Если вы потеряете паспорт за границей, вам сможет помочь embassy вашей страны.",
            pos = "noun", semanticGroup = "politics_war_peace", fillInBlankExclusions = listOf(33005L, 33021L, 33022L, 33023L, 33024L),
            fillInBlankDistractors = listOf("flag", "border", "capital", "war", "history", "language", "anthem", "economy", "climate", "weather", "coast", "museum", "forest", "river", "music", "railway", "harvest"),
            quizConflicts = listOf(33010L)),
    )
}
