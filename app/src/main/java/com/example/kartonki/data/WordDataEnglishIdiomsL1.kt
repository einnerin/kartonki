package com.example.kartonki.data

import com.example.kartonki.data.db.entity.WordEntity
import com.example.kartonki.data.db.entity.WordSetEntity

/**
 * English vocabulary — Идиомы и устойчивые выражения (L1, UNCOMMON+RARE).
 *
 * Set 405: «Идиомы и устойчивые выражения» — основы.
 *          Базовые англоязычные идиомы уровня B1-B2: фразы, у которых
 *          смысл не складывается из значений отдельных слов. Это первый
 *          сет совершенно новой темы в репо — идиомы как класс лексики
 *          никогда раньше не выделялись отдельным набором.
 *
 * ⚠️ Идиомы по определению редко бывают COMMON по объективному CEFR —
 * даже самые «детские» piece of cake и break a leg это уже B1+, потому
 * что требуют понимания переносного смысла. Поэтому на L1 этой темы
 * COMMON-слов нет: 17 UNCOMMON (B1) + 8 RARE (B2). Это два смежных
 * уровня, правило разброса соблюдено.
 *
 * Дублей с существующими английскими наборами нет — идиомы как
 * многословные phrase-формы в базе раньше не встречались, проверено
 * grep'ом по `original = "..."` для всех 25 фраз. Базовая лексика типа
 * «leg», «cake», «boat», «road» живёт в других сетах как отдельные
 * существительные — наши же фразы — это самостоятельные единицы.
 *
 * Распределение редкости: 17 UNCOMMON (B1) + 8 RARE (B2).
 *
 * SemanticGroups (5 × 5):
 *   idioms_l1_money         — cost an arm and a leg, break the bank,
 *                             pay through the nose, on a tight budget,
 *                             foot the bill
 *   idioms_l1_emotions      — over the moon, on cloud nine, down in
 *                             the dumps, get cold feet, butterflies
 *                             in the stomach
 *   idioms_l1_communication — beat around the bush, cut to the chase,
 *                             spill the beans, on the same page,
 *                             hit the nail on the head
 *   idioms_l1_situations    — piece of cake, in hot water, kill two
 *                             birds with one stone, miss the boat,
 *                             under the weather
 *   idioms_l1_actions       — call it a day, hit the road, break a leg,
 *                             pull yourself together, bite the bullet
 *
 * Word IDs: setId × 100 + position (40501..40525).
 *
 * Все слова — pos = "phrase". fillInBlankExclusions пустые — заполнятся
 * через FILL_IN_BLANK pipeline централизованно после wave.
 */
object WordDataEnglishIdiomsL1 {

    val sets: List<WordSetEntity> = listOf(
        WordSetEntity(
            id = 405,
            languagePair = "en-ru",
            orderIndex = 405,
            name = "Идиомы и устойчивые выражения",
            description = "Идиомы о деньгах, эмоциях, общении, ситуациях и действиях",
            topic = "Идиомы и устойчивые выражения",
            level = 1,
        ),
    )

    val words: List<WordEntity> = listOf(

        // ╔══════════════════════════════════════════════════════════════════╗
        // ║ Set 405 — Идиомы: основы (L1, UNCOMMON+RARE)                     ║
        // ╚══════════════════════════════════════════════════════════════════╝

        // ── idioms_l1_money (5) ───────────────────────────────────────────

        WordEntity(id = 40501, setId = 405, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "cost an arm and a leg", transliteration = "[kɔst ən ɑrm ənd ə lɛɡ]", translation = "стоить бешеных денег",
            definition = "To be extremely expensive, much more than most people can easily afford.",
            definitionNative = "Быть очень дорогим — таким, что мало кому по карману.",
            example = "Seaside hotels can cost an arm and a leg, more than we can pay.",
            exampleNative = "Отели у моря могут cost an arm and a leg — больше, чем мы можем заплатить.",
            pos = "phrase", semanticGroup = "idioms_l1_money", fillInBlankExclusions = listOf(40502L, 40503L, 40504L, 40505L),
            fillInBlankDistractors = listOf("spill the beans", "hit the road", "get cold feet", "bite the bullet", "beat around the bush", "call it a day", "let the cat out of the bag", "burn the midnight oil", "turn over a new leaf", "cry over spilt milk", "jump for joy", "change their minds", "lose their temper", "keep a secret", "tell a lie", "take a nap", "fall asleep", "learn by heart"),
            quizConflicts = listOf(40505L, 40502L, 40503L)),

        WordEntity(id = 40502, setId = 405, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "break the bank", transliteration = "[breɪk ðə bæŋk]", translation = "разорить, ударить по карману",
            definition = "To use up all your money or cost more than you can afford.",
            definitionNative = "Съесть все сбережения или обойтись дороже, чем можешь себе позволить.",
            example = "It's only two pounds, so one coffee won't break the bank.",
            exampleNative = "Это всего два фунта, так что один кофе не сможет break the bank.",
            pos = "phrase", semanticGroup = "idioms_l1_money", fillInBlankExclusions = listOf(40501L, 40503L, 40504L, 40505L),
            fillInBlankDistractors = listOf("hit the road", "miss the boat", "spill the beans", "get cold feet", "call it a day", "bite the bullet", "beat around the bush", "cut to the chase", "jump the queue", "burn the midnight oil", "turn over a new leaf", "let the cat out of the bag", "tie the knot", "keep a secret", "lose your temper", "tell a lie", "take a nap", "learn to drive"),
            quizConflicts = listOf(40504L, 40505L, 40501L, 40503L)),

        WordEntity(id = 40503, setId = 405, languagePair = "en-ru", rarity = "RARE",
            original = "pay through the nose", transliteration = "[peɪ θru ðə noʊz]", translation = "платить втридорога",
            definition = "To be charged far more money for something than it is really worth.",
            definitionNative = "Отдавать за вещь гораздо больше денег, чем она стоит на самом деле.",
            example = "Shops near the beach make tourists pay through the nose: three times the usual price.",
            exampleNative = "Магазины у пляжа заставляют туристов pay through the nose: цены втрое выше обычных.",
            pos = "phrase", semanticGroup = "idioms_l1_money", fillInBlankExclusions = listOf(40501L, 40502L, 40504L, 40505L),
            quizConflicts = listOf(40505L, 40501L, 40502L),
            fillInBlankDistractors = listOf("hit the road", "spill the beans", "miss the boat", "cut to the chase", "break the ice", "see eye to eye", "turn over a new leaf", "jump for joy", "burn the midnight oil", "hold their breath", "fall asleep", "keep a secret", "tell the truth", "lose weight", "catch a cold")),

        WordEntity(id = 40504, setId = 405, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "on a tight budget", transliteration = "[ɑn ə taɪt ˈbʌʤɪt]", translation = "с ограниченным бюджетом / стеснённый в средствах",
            definition = "Having very little money to spend, so you have to be careful.",
            definitionNative = "Вынужденный считать каждую копейку, потому что денег очень мало.",
            example = "With only ten pounds left for the week, the students were on a tight budget.",
            exampleNative = "У студентов осталось всего десять фунтов на неделю, и они были on a tight budget.",
            pos = "phrase", semanticGroup = "idioms_l1_money", fillInBlankExclusions = listOf(40501L, 40502L, 40503L, 40505L),
            fillInBlankDistractors = listOf("over the moon", "on cloud nine", "on the same page", "under the weather", "on top of the world", "in the spotlight", "out of breath", "out of tune", "out of sight", "on horseback", "in fancy dress", "in good health", "in love", "on the phone", "up to date", "at full speed", "ahead of time", "on the wrong train"),
            quizConflicts = listOf(40517L, 40502L)),

        WordEntity(id = 40505, setId = 405, languagePair = "en-ru", rarity = "RARE",
            original = "foot the bill", transliteration = "[fʊt ðə bɪl]", translation = "оплатить счёт / взять расходы на себя",
            definition = "To pay for something, especially a large or shared cost.",
            definitionNative = "Отдать свои деньги за всех — например, за общий ужин или свадьбу.",
            example = "You don't have to pay anything: the company will foot the bill.",
            exampleNative = "Вам не нужно ничего платить: компания возьмётся foot the bill.",
            pos = "phrase", semanticGroup = "idioms_l1_money", fillInBlankExclusions = listOf(40501L, 40502L, 40503L, 40504L),
            fillInBlankDistractors = listOf("hit the road", "miss the boat", "spill the beans", "get cold feet", "call it a day", "beat around the bush", "cut to the chase", "turn over a new leaf", "burn the midnight oil", "let the cat out of the bag", "learn the ropes", "jump the queue", "lose face", "keep a secret", "change its name", "move house", "take a break", "close its doors"),
            quizConflicts = listOf(40501L, 40502L, 40503L)),

        // ── idioms_l1_emotions (5) ────────────────────────────────────────

        WordEntity(id = 40506, setId = 405, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "over the moon", transliteration = "[ˈoʊvər ðə mun]", translation = "вне себя от счастья",
            definition = "Extremely happy and excited about something.",
            definitionNative = "Такой радостный, что хочется прыгать и всех обнимать.",
            example = "She was over the moon when she won the gold medal, smiling and hugging everyone.",
            exampleNative = "Она была over the moon, когда выиграла золотую медаль: улыбалась и всех обнимала.",
            pos = "phrase", semanticGroup = "idioms_l1_emotions", fillInBlankExclusions = listOf(40504L, 40507L, 40508L, 40509L, 40510L, 40517L, 40520L),
            fillInBlankDistractors = listOf("down in the dumps", "under the weather", "in hot water", "on a tight budget", "on the fence", "in two minds", "in the dark", "at death's door", "in deep trouble", "bored to tears", "sick and tired", "fed up", "in a bad mood", "short of money", "behind schedule", "out of tune", "out of order", "out of petrol"),
            quizConflicts = listOf(40507L)),

        WordEntity(id = 40507, setId = 405, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "on cloud nine", transliteration = "[ɑn klaʊd naɪn]", translation = "на седьмом небе / в полном восторге",
            definition = "Feeling so happy that nothing can spoil your mood.",
            definitionNative = "Настолько радостный, что ничто не может испортить настроение.",
            example = "They've just got married, and they're both on cloud nine, happier than ever.",
            exampleNative = "Они только что поженились, и оба on cloud nine — счастливы как никогда.",
            pos = "phrase", semanticGroup = "idioms_l1_emotions", fillInBlankExclusions = listOf(40504L, 40506L, 40508L, 40509L, 40510L, 40514L, 40517L, 40520L),
            fillInBlankDistractors = listOf("down in the dumps", "under the weather", "in hot water", "on thin ice", "on the rocks", "at death's door", "in deep trouble", "in two minds", "out of sorts", "worlds apart", "bored to tears", "sick and tired", "fed up", "in a bad mood", "short of money", "behind schedule", "out of tune", "out of date"),
            quizConflicts = listOf(40506L)),

        WordEntity(id = 40508, setId = 405, languagePair = "en-ru", rarity = "RARE",
            original = "down in the dumps", transliteration = "[daʊn ɪn ðə dʌmps]", translation = "в подавленном настроении / в унынии",
            definition = "Feeling sad, low and without energy for a while.",
            definitionNative = "Грустный и вялый уже какое-то время — ничего не радует.",
            example = "His cat died, and he felt down in the dumps, too sad to talk.",
            exampleNative = "У него умер кот, и он был down in the dumps: от грусти даже говорить не хотелось.",
            pos = "phrase", semanticGroup = "idioms_l1_emotions", fillInBlankExclusions = listOf(40504L, 40506L, 40507L, 40509L, 40510L, 40514L, 40517L, 40520L),
            fillInBlankDistractors = listOf("over the moon", "on cloud nine", "on top of the world", "in seventh heaven", "in high spirits", "in the pink", "full of beans", "as fit as a fiddle", "as fresh as a daisy", "as happy as Larry", "full of joy", "full of energy", "in a good mood", "in great shape", "proud of himself", "lucky", "ready to party", "in perfect health"),
            quizConflicts = listOf(40520L, 40517L)),

        WordEntity(id = 40509, setId = 405, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "get cold feet", transliteration = "[ɡɛt koʊld fit]", translation = "струсить в последний момент",
            definition = "To suddenly feel afraid to do something you had planned.",
            definitionNative = "Вдруг испугаться того, что сам же задумал, и захотеть отступить.",
            example = "Some grooms get cold feet: they suddenly feel too scared to marry.",
            exampleNative = "Некоторые женихи get cold feet: им вдруг становится слишком страшно жениться.",
            pos = "phrase", semanticGroup = "idioms_l1_emotions", fillInBlankExclusions = listOf(40502L, 40503L, 40505L, 40506L, 40507L, 40508L, 40510L, 40511L, 40512L, 40513L, 40515L, 40518L, 40519L, 40521L, 40522L, 40525L),
            quizConflicts = listOf(40525L, 40510L, 40519L),
            fillInBlankDistractors = listOf("tie the knot", "fall head over heels", "jump for joy", "miss the boat", "spill the beans", "foot the bill", "break the ice", "see eye to eye", "hit the nail on the head", "steal the show", "save the day", "cut to the chase", "burn the midnight oil", "keep their word", "sleep like a log", "win the lottery", "learn by heart")),

        WordEntity(id = 40510, setId = 405, languagePair = "en-ru", rarity = "RARE",
            original = "butterflies in the stomach", transliteration = "[ˈbʌtərˌflaɪz ɪn ðə ˈstʌmək]", translation = "мандраж / сильное волнение",
            definition = "A nervous, fluttery feeling in your belly before something important.",
            definitionNative = "Нервная щекотка внутри перед экзаменом, свиданием или выходом на сцену.",
            example = "I always get butterflies in the stomach before exams: I'm so nervous I can't eat.",
            exampleNative = "Перед экзаменами у меня всегда butterflies in the stomach: я так нервничаю, что не могу есть.",
            pos = "phrase", semanticGroup = "idioms_l1_emotions", fillInBlankExclusions = listOf(40506L, 40507L, 40508L, 40509L, 40514L, 40517L, 40520L),
            fillInBlankDistractors = listOf("food for thought", "a pat on the back", "the green light", "the upper hand", "the last laugh", "the cold shoulder", "a head start", "a slap on the wrist", "a new lease of life", "a round of applause", "a bird's-eye view", "a good night's sleep", "peace and quiet", "plenty of fresh air", "top marks", "good news", "birthday cards", "a day off"),
            quizConflicts = listOf(40509L)),

        // ── idioms_l1_communication (5) ───────────────────────────────────

        WordEntity(id = 40511, setId = 405, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "beat around the bush", transliteration = "[bit əˈraʊnd ðə bʊʃ]", translation = "ходить вокруг да около",
            definition = "To talk for a long time without saying what you really mean.",
            definitionNative = "Долго говорить о постороннем и никак не сказать главного.",
            example = "Don't beat around the bush: just tell me directly what you want.",
            exampleNative = "Не надо beat around the bush: просто скажи мне прямо, чего ты хочешь.",
            pos = "phrase", semanticGroup = "idioms_l1_communication", fillInBlankExclusions = listOf(40509L, 40512L, 40513L, 40514L, 40515L, 40521L, 40522L, 40525L),
            quizConflicts = listOf(40512L, 40513L),
            fillInBlankDistractors = listOf("hit the road", "miss the boat", "foot the bill", "break the bank", "call it a day", "pay through the nose", "burn the midnight oil", "kill two birds with one stone", "judge a book by its cover", "count your chickens", "put all your eggs in one basket", "jump the queue", "hold your breath", "fall asleep", "skip breakfast", "go to bed late", "catch a cold")),

        WordEntity(id = 40512, setId = 405, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "cut to the chase", transliteration = "[kʌt tu ðə ʧeɪs]", translation = "перейти к сути",
            definition = "To skip the unimportant parts and talk about what really matters.",
            definitionNative = "Отбросить неважное и сразу заговорить о главном.",
            example = "I've no time for details, so let's cut to the chase: how much is it?",
            exampleNative = "У меня нет времени на подробности, так что давайте cut to the chase: сколько это стоит?",
            pos = "phrase", semanticGroup = "idioms_l1_communication", fillInBlankExclusions = listOf(40511L, 40513L, 40514L, 40515L, 40525L),
            fillInBlankDistractors = listOf("beat around the bush", "break the ice", "miss the boat", "get cold feet", "pay through the nose", "burn the midnight oil", "turn over a new leaf", "tie the knot", "paint the town red", "split hairs", "play it by ear", "sleep on it", "take our time", "jump for joy", "have a long chat", "tell a story", "keep a secret", "read it slowly"),
            quizConflicts = listOf(40513L, 40515L, 40511L)),

        WordEntity(id = 40513, setId = 405, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "spill the beans", transliteration = "[spɪl ðə binz]", translation = "проболтаться",
            definition = "To tell people something you were asked to keep private, often by accident.",
            definitionNative = "Рассказать то, что просили держать в тайне, — часто случайно.",
            example = "The party is a secret, so please don't spill the beans!",
            exampleNative = "Вечеринка — это секрет, так что, пожалуйста, не надо spill the beans!",
            pos = "phrase", semanticGroup = "idioms_l1_communication", fillInBlankExclusions = listOf(40509L, 40511L, 40512L, 40514L, 40515L),
            fillInBlankDistractors = listOf("hit the road", "foot the bill", "call it a day", "bite the bullet", "break a leg", "pay through the nose", "hit the nail on the head", "kill two birds with one stone", "turn over a new leaf", "burn the midnight oil", "see eye to eye", "learn the ropes", "judge a book by its cover", "jump the queue", "hold your breath", "fall asleep", "lose weight", "catch a cold"),
            quizConflicts = listOf(40512L, 40511L)),

        WordEntity(id = 40514, setId = 405, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "on the same page", transliteration = "[ɑn ðə seɪm peɪʤ]", translation = "понимать друг друга / быть на одной волне",
            definition = "Agreeing with someone or thinking about a situation in a similar way.",
            definitionNative = "Думать о каком-то деле одинаково — без споров и путаницы.",
            example = "We all agree about the plan, so we're on the same page.",
            exampleNative = "Мы все согласны насчёт плана, так что мы on the same page.",
            pos = "phrase", semanticGroup = "idioms_l1_communication", fillInBlankExclusions = listOf(40504L, 40511L, 40512L, 40513L, 40515L),
            fillInBlankDistractors = listOf("worlds apart", "at odds", "in two minds", "on the fence", "at each other's throats", "in the dark", "down in the dumps", "under the weather", "in hot water", "on a tight budget", "on a wild goose chase", "behind the times", "at a loss", "in a tight spot", "lost for words", "out of breath", "out of petrol", "short of money"),
            quizConflicts = listOf(40515L)),

        WordEntity(id = 40515, setId = 405, languagePair = "en-ru", rarity = "RARE",
            original = "hit the nail on the head", transliteration = "[hɪt ðə neɪl ɑn ðə hɛd]", translation = "попасть в точку",
            definition = "To say exactly what is right or true about a situation.",
            definitionNative = "Очень верно назвать саму суть вопроса или причину беды.",
            example = "Critics rarely hit the nail on the head, but this one is exactly right.",
            exampleNative = "Критикам редко удаётся hit the nail on the head, но этот совершенно прав.",
            pos = "phrase", semanticGroup = "idioms_l1_communication", fillInBlankExclusions = listOf(40502L, 40503L, 40505L, 40509L, 40511L, 40512L, 40513L, 40514L, 40519L),
            fillInBlankDistractors = listOf("miss the boat", "hit the road", "foot the bill", "call it a day", "bite the bullet", "spill the beans", "get cold feet", "pay through the nose", "turn over a new leaf", "burn the midnight oil", "kill two birds with one stone", "tie the knot", "jump the queue", "jump for joy", "break a leg", "fall asleep", "catch a cold", "lose weight"),
            quizConflicts = listOf(40512L, 40514L)),

        // ── idioms_l1_situations (5) ──────────────────────────────────────

        WordEntity(id = 40516, setId = 405, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "piece of cake", transliteration = "[pis əv keɪk]", translation = "проще простого / пара пустяков",
            definition = "Something that is very easy to do.",
            definitionNative = "То, что делается очень легко, без всяких усилий.",
            example = "My driving test was a piece of cake: I passed it easily first time.",
            exampleNative = "Экзамен по вождению был для меня piece of cake: я легко сдал его с первого раза.",
            pos = "phrase", semanticGroup = "idioms_l1_situations", fillInBlankExclusions = listOf(40518L, 40519L),
            fillInBlankDistractors = listOf("tough nut to crack", "pain in the neck", "bitter pill to swallow", "recipe for disaster", "wild goose chase", "mountain to climb", "slap in the face", "fish out of water", "bed of nails", "drop in the ocean", "red herring", "white elephant", "night owl", "cup of tea", "slice of bread", "real struggle", "complete disaster", "total nightmare")),

        WordEntity(id = 40517, setId = 405, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "in hot water", transliteration = "[ɪn hɑt ˈwɔtər]", translation = "в неприятном положении / в беде",
            definition = "In trouble, especially because of something you did wrong.",
            definitionNative = "Провинившийся и рискующий получить наказание от начальника, учителя или родителей.",
            example = "His boss knows he lied, so now he's in hot water and may lose his job.",
            exampleNative = "Начальник знает, что он солгал, так что теперь он in hot water и может потерять работу.",
            pos = "phrase", semanticGroup = "idioms_l1_situations", fillInBlankExclusions = listOf(40508L, 40516L, 40518L, 40519L, 40520L),
            fillInBlankDistractors = listOf("on cloud nine", "on top of the world", "in seventh heaven", "on the same page", "as right as rain", "as fit as a fiddle", "in the pink", "in high spirits", "in good hands", "in luck", "in full bloom", "in great demand", "safe and sound", "under the weather", "up to date", "out of tune", "out of print", "in good health"),
            quizConflicts = listOf(40504L, 40508L)),

        WordEntity(id = 40518, setId = 405, languagePair = "en-ru", rarity = "RARE",
            original = "kill two birds with one stone", transliteration = "[kɪl tu bɜrdz wɪð wʌn stoʊn]", translation = "убить двух зайцев одним выстрелом",
            definition = "To get a couple of useful results from a single action.",
            definitionNative = "Сделать что-то такое, что сразу решает пару разных задач.",
            example = "Cycling lets me kill two birds with one stone: I save money and get fit.",
            exampleNative = "Велосипед позволяет мне kill two birds with one stone: я экономлю деньги и набираю форму.",
            pos = "phrase", semanticGroup = "idioms_l1_situations", fillInBlankExclusions = listOf(40516L, 40517L, 40519L, 40520L),
            fillInBlankDistractors = listOf("miss the boat", "spill the beans", "get cold feet", "beat around the bush", "foot the bill", "break the bank", "call it a day", "bite the bullet", "pay through the nose", "hit the nail on the head", "cut to the chase", "burn the candle at both ends", "bark up the wrong tree", "let the cat out of the bag", "judge a book by its cover", "cry over spilt milk", "tie the knot", "turn a blind eye")),

        WordEntity(id = 40519, setId = 405, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "miss the boat", transliteration = "[mɪs ðə boʊt]", translation = "упустить шанс",
            definition = "To lose a chance to do something because you were too slow.",
            definitionNative = "Не успеть вовремя и остаться ни с чем из-за своей медлительности.",
            example = "Buy your tickets now, or you'll miss the boat: only three are left.",
            exampleNative = "Покупай билеты сейчас, а то рискуешь miss the boat: осталось только три.",
            pos = "phrase", semanticGroup = "idioms_l1_situations", fillInBlankExclusions = listOf(40509L, 40516L, 40517L, 40518L, 40520L),
            quizConflicts = listOf(40509L),
            fillInBlankDistractors = listOf("spill the beans", "hit the road", "foot the bill", "call it a day", "bite the bullet", "cut to the chase", "beat around the bush", "hit the nail on the head", "kill two birds with one stone", "break a leg", "tie the knot", "break the ice", "see eye to eye", "turn over a new leaf", "burn the midnight oil", "learn the ropes", "jump for joy")),

        WordEntity(id = 40520, setId = 405, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "under the weather", transliteration = "[ˈʌndər ðə ˈwɛðər]", translation = "нездоров / слегка приболел",
            definition = "Feeling slightly ill or not very well.",
            definitionNative = "Вялый и не в лучшей форме — например, из-за насморка или кашля.",
            example = "She's under the weather today, with a sore throat and a slight fever.",
            exampleNative = "Она сегодня under the weather: у неё болит горло и небольшая температура.",
            pos = "phrase", semanticGroup = "idioms_l1_situations", fillInBlankExclusions = listOf(40508L, 40516L, 40517L, 40518L, 40519L),
            fillInBlankDistractors = listOf("over the moon", "on cloud nine", "on top of the world", "in seventh heaven", "in high spirits", "on the same page", "in hot water", "on a tight budget", "on the fence", "on the ball", "full of beans", "as fit as a fiddle", "as right as rain", "as strong as an ox", "in perfect health", "in great shape", "up to date", "out of petrol"),
            quizConflicts = listOf(40508L)),

        // ── idioms_l1_actions (5) ─────────────────────────────────────────

        WordEntity(id = 40521, setId = 405, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "call it a day", transliteration = "[kɔl ɪt ə deɪ]", translation = "закончить на сегодня",
            definition = "To decide you have done enough work and stop.",
            definitionNative = "Решить, что работы уже хватит, и отложить остальное на завтра.",
            example = "We're too tired to work any more, so let's call it a day and go home.",
            exampleNative = "Мы слишком устали, чтобы работать дальше, так что давай call it a day и пойдём домой.",
            pos = "phrase", semanticGroup = "idioms_l1_actions", fillInBlankExclusions = listOf(40522L, 40523L, 40524L, 40525L),
            quizConflicts = listOf(40522L),
            fillInBlankDistractors = listOf("burn the midnight oil", "miss the boat", "spill the beans", "get cold feet", "beat around the bush", "break the bank", "pay through the nose", "break the ice", "tie the knot", "split hairs", "learn the ropes", "go the extra mile", "turn over a new leaf", "jump the queue", "start from scratch", "work overtime", "go for a run")),

        WordEntity(id = 40522, setId = 405, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "hit the road", transliteration = "[hɪt ðə roʊd]", translation = "отправиться в путь",
            definition = "To leave a place and start a journey.",
            definitionNative = "Попрощаться и выехать — например, в долгую поездку на машине.",
            example = "We have a long drive ahead, so let's hit the road before it gets dark.",
            exampleNative = "Нам ещё долго ехать, так что давай hit the road, пока не стемнело.",
            pos = "phrase", semanticGroup = "idioms_l1_actions", fillInBlankExclusions = listOf(40512L, 40521L, 40523L, 40524L, 40525L),
            fillInBlankDistractors = listOf("spill the beans", "foot the bill", "break the bank", "miss the boat", "get cold feet", "beat around the bush", "pay through the nose", "kill two birds with one stone", "break the ice", "tie the knot", "split hairs", "burn the midnight oil", "bark up the wrong tree", "cry over spilt milk", "jump the queue", "turn a blind eye", "go round in circles", "learn the ropes"),
            quizConflicts = listOf(40521L)),

        WordEntity(id = 40523, setId = 405, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "break a leg", transliteration = "[breɪk ə lɛɡ]", translation = "ни пуха ни пера",
            definition = "A theatre way to wish someone good luck before a performance.",
            definitionNative = "Так желают удачи актёру перед выходом на сцену.",
            example = "You're going on stage now, so break a leg — you'll be great!",
            exampleNative = "Ты сейчас выходишь на сцену, так что break a leg — у тебя всё получится!",
            pos = "phrase", semanticGroup = "idioms_l1_actions", fillInBlankExclusions = listOf(40515L, 40521L, 40522L, 40524L, 40525L),
            fillInBlankDistractors = listOf("hit the road", "call it a day", "spill the beans", "foot the bill", "miss the boat", "get cold feet", "pay through the nose", "beat around the bush", "cut to the chase", "turn over a new leaf", "sleep tight", "get well soon", "rest in peace", "have a safe trip", "keep the change", "mind the gap", "take a nap", "get lost")),

        WordEntity(id = 40524, setId = 405, languagePair = "en-ru", rarity = "RARE",
            original = "pull yourself together", transliteration = "[pʊl jərˈsɛlf təˈɡɛðər]", translation = "взять себя в руки",
            definition = "To control your emotions and start behaving normally again.",
            definitionNative = "Успокоиться, справиться с эмоциями и снова рассуждать здраво.",
            example = "Stop crying and pull yourself together: you have to stay calm now.",
            exampleNative = "Перестань плакать и pull yourself together: сейчас тебе нужно сохранять спокойствие.",
            pos = "phrase", semanticGroup = "idioms_l1_actions", fillInBlankExclusions = listOf(40512L, 40521L, 40522L, 40523L, 40525L),
            fillInBlankDistractors = listOf("hit the road", "spill the beans", "get cold feet", "miss the boat", "foot the bill", "call it a day", "break the bank", "kill two birds with one stone", "pay through the nose", "hit the roof", "go to pieces", "lose your temper", "make a scene", "burst into tears", "jump the queue", "throw a party", "start shouting", "wake the neighbours"),
            quizConflicts = listOf(40525L)),

        WordEntity(id = 40525, setId = 405, languagePair = "en-ru", rarity = "RARE",
            original = "bite the bullet", transliteration = "[baɪt ðə ˈbʊlɪt]", translation = "стиснуть зубы / смириться с неизбежным",
            definition = "To accept something hard or painful that you cannot avoid.",
            definitionNative = "Решиться на трудное или неприятное, от чего никуда не деться.",
            example = "I hate the dentist, but my tooth hurts, so I must bite the bullet and go.",
            exampleNative = "Я терпеть не могу зубного, но зуб болит, так что придётся bite the bullet и пойти.",
            pos = "phrase", semanticGroup = "idioms_l1_actions", fillInBlankExclusions = listOf(40512L, 40513L, 40521L, 40522L, 40523L, 40524L),
            quizConflicts = listOf(40524L, 40509L),
            fillInBlankDistractors = listOf("miss the boat", "spill the beans", "get cold feet", "beat around the bush", "cut to the chase", "kill two birds with one stone", "hit the nail on the head", "let the cat out of the bag", "cry over spilt milk", "burn the midnight oil", "turn a blind eye", "break the ice", "tie the knot", "split hairs", "steal the show", "paint the town red", "jump for joy")),
    )
}
