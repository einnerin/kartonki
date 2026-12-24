package com.example.kartonki.data

import com.example.kartonki.data.db.entity.WordEntity
import com.example.kartonki.data.db.entity.WordSetEntity

/**
 * English vocabulary — Идиомы и устойчивые выражения (L4, EPIC+RARE).
 *
 * Set 408: «Идиомы и устойчивые выражения» — профессиональный уровень.
 *          Продолжение L1 (set 405), L2 (set 406) и L3 (set 407).
 *          Идиомы продвинутого регистра — сложные эмоциональные
 *          состояния, стратегическое поведение, социальная динамика,
 *          тонкая коммуникация и оценка последствий. Эти выражения
 *          встречаются в качественной прессе, литературе и речи
 *          образованных носителей.
 *
 * Распределение редкости: 17 EPIC (C1) + 8 RARE (B2). Это два смежных
 * уровня — правило разброса соблюдено.
 *
 * Дублей с L1/L2/L3 нет — все 25 фраз новые. Проверено grep'ом по
 * `original = "..."` для всех ключевых идиом. Заметка: "off the cuff"
 * (вместо "take it with a grain of salt") — последний пересекался с
 * "take with a pinch of salt" из L3 (синоним → нельзя). Заменили на
 * "not mince words" в группе communication_advanced.
 *
 * SemanticGroups (5 × 5):
 *   idioms_l4_complex_emotions      — pour your heart out, wear your
 *                                     heart on your sleeve, beside
 *                                     yourself, head over heels,
 *                                     fish out of water
 *   idioms_l4_strategic             — play your cards right, hedge
 *                                     your bets, burn your bridges,
 *                                     leave no stone unturned, throw
 *                                     caution to the wind
 *   idioms_l4_social_dynamics       — the elephant in the room,
 *                                     preaching to the choir, devil's
 *                                     advocate, sour grapes, ivory
 *                                     tower
 *   idioms_l4_communication_advanced — read between the lines, hit
 *                                     below the belt, on the tip of
 *                                     my tongue, off the cuff, not
 *                                     mince words
 *   idioms_l4_outcomes              — backfire spectacularly, come
 *                                     full circle, blow up in your
 *                                     face, set in stone, water under
 *                                     the bridge
 *
 * Word IDs: setId × 100 + position (40801..40825).
 *
 * Все слова — pos = "phrase". fillInBlankExclusions пустые — заполнятся
 * через FILL_IN_BLANK pipeline централизованно после wave.
 */
object WordDataEnglishIdiomsL4 {

    val sets: List<WordSetEntity> = listOf(
        WordSetEntity(
            id = 408,
            languagePair = "en-ru",
            orderIndex = 408,
            name = "Идиомы и устойчивые выражения",
            description = "Идиомы о сложных эмоциях, стратегии, социальной динамике, тонкой коммуникации и последствиях",
            topic = "Идиомы и устойчивые выражения",
            level = 4,
        ),
    )

    val words: List<WordEntity> = listOf(

        // ╔══════════════════════════════════════════════════════════════════╗
        // ║ Set 408 — Идиомы: профессиональный уровень (L4, EPIC+RARE)       ║
        // ╚══════════════════════════════════════════════════════════════════╝

        // ── idioms_l4_complex_emotions (5) ────────────────────────────────

        WordEntity(id = 40801, setId = 408, languagePair = "en-ru", rarity = "EPIC",
            original = "pour your heart out", transliteration = "[pɔr jər hɑrt aʊt]", translation = "излить душу",
            definition = "To tell someone all your deepest feelings and private worries openly.",
            definitionNative = "Открыто рассказать кому-то о своих глубоких чувствах и тревогах.",
            example = "Ring me tonight and pour your heart out — I'll listen to all your worries.",
            exampleNative = "Позвони мне сегодня вечером, и можешь pour your heart out — я выслушаю все твои тревоги.",
            pos = "phrase", semanticGroup = "idioms_l4_complex_emotions", fillInBlankExclusions = listOf(40802L, 40803L, 40804L, 40805L, 40820L),
            fillInBlankDistractors = listOf("cook the books", "miss the boat", "jump the gun", "steal the show", "cut corners", "move the goalposts", "sit on the fence", "hit the jackpot", "cost the earth", "kill two birds with one stone", "reinvent the wheel", "pass the buck", "turn a blind eye", "toe the line", "tie the knot", "pull some strings", "jump on the bandwagon", "judge a book by its cover"),
            quizConflicts = listOf(40802L, 40820L)),

        WordEntity(id = 40802, setId = 408, languagePair = "en-ru", rarity = "EPIC",
            original = "wear your heart on your sleeve", transliteration = "[wɛr jər hɑrt ɑn jər sliv]", translation = "не скрывать своих чувств",
            definition = "To show your emotions openly so that everyone can easily see them.",
            definitionNative = "Показывать эмоции так открыто, что их замечают все вокруг.",
            example = "You wear your heart on your sleeve, so everyone always knows how you feel.",
            exampleNative = "Ты привык wear your heart on your sleeve, поэтому все всегда знают, что ты чувствуешь.",
            pos = "phrase", semanticGroup = "idioms_l4_complex_emotions", fillInBlankExclusions = listOf(40801L, 40803L, 40804L, 40805L),
            fillInBlankDistractors = listOf("burn the midnight oil", "cook the books", "jump the gun", "cut corners", "pass the buck", "reinvent the wheel", "miss the boat", "sit on the fence", "move the goalposts", "put the cart before the horse", "live from hand to mouth", "have a sweet tooth", "have green fingers", "burn the candle at both ends", "pull some strings", "bark up the wrong tree", "drive a hard bargain", "kill two birds with one stone"),
            quizConflicts = listOf(40804L, 40801L, 40803L, 40820L)),

        WordEntity(id = 40803, setId = 408, languagePair = "en-ru", rarity = "EPIC",
            original = "beside yourself", transliteration = "[bɪˈsaɪd jərˈsɛlf]", translation = "вне себя",
            definition = "Extremely upset, worried or excited, so that you almost lose control.",
            definitionNative = "Настолько расстроенный, встревоженный или взволнованный, что почти теряет контроль.",
            example = "If your child didn't come home at night, you'd be beside yourself with worry.",
            exampleNative = "Если бы твой ребёнок не пришёл ночью домой, ты был бы beside yourself от тревоги.",
            pos = "phrase", semanticGroup = "idioms_l4_complex_emotions", fillInBlankExclusions = listOf(40801L, 40802L, 40804L, 40805L),
            fillInBlankDistractors = listOf("on the fence", "over the moon", "on cloud nine", "in the driving seat", "off the hook", "back to square one", "down to earth", "as cool as a cucumber", "as fit as a fiddle", "in the black", "on the same page", "on the ball", "behind the times", "up in the air", "in hot water", "ahead of the game", "wet behind the ears", "as good as gold"),
            quizConflicts = listOf(40802L, 40804L, 40805L)),

        WordEntity(id = 40804, setId = 408, languagePair = "en-ru", rarity = "RARE",
            original = "head over heels", transliteration = "[hɛd ˈoʊvər hilz]", translation = "по уши (влюблён)",
            definition = "Completely and deeply in love with someone in an excited, almost helpless way.",
            definitionNative = "Так сильно увлечённый человеком, что не может думать ни о ком другом.",
            example = "It was love at first sight: she smiled, and he fell head over heels.",
            exampleNative = "Это была любовь с первого взгляда: она улыбнулась, и он влюбился head over heels.",
            pos = "phrase", semanticGroup = "idioms_l4_complex_emotions", fillInBlankExclusions = listOf(40801L, 40802L, 40803L, 40805L),
            fillInBlankDistractors = listOf("on deaf ears", "by the wayside", "from grace", "through the cracks", "short of the mark", "on hard times", "into the wrong hands", "off the wagon", "at the last hurdle", "behind schedule", "foul of the law", "out of favour", "asleep at the wheel", "prey to thieves", "into disrepair", "into arrears", "off the radar"),
            quizConflicts = listOf(40802L, 40803L)),

        WordEntity(id = 40805, setId = 408, languagePair = "en-ru", rarity = "EPIC",
            original = "fish out of water", transliteration = "[fɪʃ aʊt əv ˈwɔtər]", translation = "человек не в своей тарелке",
            definition = "A person who feels uncomfortable because of being in an unfamiliar situation.",
            definitionNative = "Тот, кому неуютно среди чужих людей или в непривычной обстановке.",
            example = "As the only beginner among experts, I felt like a fish out of water.",
            exampleNative = "Единственный новичок среди знатоков, я чувствовал себя как fish out of water.",
            pos = "phrase", semanticGroup = "idioms_l4_complex_emotions", fillInBlankExclusions = listOf(40801L, 40802L, 40803L, 40804L),
            fillInBlankDistractors = listOf("dog with two tails", "bear with a sore head", "cat that got the cream", "piece of cake", "storm in a teacup", "blessing in disguise", "needle in a haystack", "flash in the pan", "slap in the face", "shot in the dark", "bed of roses", "bolt from the blue", "pot of gold", "household name", "feather in your cap", "safe pair of hands"),
            quizConflicts = listOf(40803L, 40815L)),

        // ── idioms_l4_strategic (5) ───────────────────────────────────────

        WordEntity(id = 40806, setId = 408, languagePair = "en-ru", rarity = "EPIC",
            original = "play your cards right", transliteration = "[pleɪ jər kɑrdz raɪt]", translation = "умело разыграть свои карты",
            definition = "To act in a clever way that gives you the best chance of success.",
            definitionNative = "Действовать расчётливо, чтобы получить как можно больше шансов на успех.",
            example = "You could be a manager by summer if you play your cards right.",
            exampleNative = "К лету ты можешь стать менеджером, если сумеешь play your cards right.",
            pos = "phrase", semanticGroup = "idioms_l4_strategic", fillInBlankExclusions = listOf(40807L, 40808L, 40809L, 40810L),
            fillInBlankDistractors = listOf("miss the boat", "sit on the fence", "kick the bucket", "lose the plot", "pass the buck", "cook the books", "throw in the towel", "spill the beans", "cry over spilt milk", "let the cat out of the bag", "put your foot in it", "fly off the handle", "get cold feet", "add insult to injury", "beat about the bush", "bark up the wrong tree", "jump the gun", "put the cart before the horse", "bite the hand that feeds you"),
            quizConflicts = listOf(40809L, 40807L)),

        WordEntity(id = 40807, setId = 408, languagePair = "en-ru", rarity = "EPIC",
            original = "hedge your bets", transliteration = "[hɛʤ jər bɛts]", translation = "подстраховаться",
            definition = "To reduce risk by supporting more than one possible outcome at the same time.",
            definitionNative = "Уменьшить риск, выбрав сразу несколько вариантов вместо одного.",
            example = "It's safer to hedge your bets and apply to several universities, not just one.",
            exampleNative = "Надёжнее hedge your bets и подать документы в несколько университетов, а не в один.",
            pos = "phrase", semanticGroup = "idioms_l4_strategic", fillInBlankExclusions = listOf(40806L, 40808L, 40809L, 40810L),
            fillInBlankDistractors = listOf("burn the midnight oil", "cook the books", "hit the nail on the head", "let the cat out of the bag", "bury the hatchet", "steal the show", "spill the beans", "turn a blind eye", "beat about the bush", "break the ice", "paint the town red", "cry over spilt milk", "tie the knot", "face the music", "kick the bucket", "move the goalposts", "fly off the handle", "rest on your laurels"),
            quizConflicts = listOf(40809L, 40806L)),

        WordEntity(id = 40808, setId = 408, languagePair = "en-ru", rarity = "RARE",
            original = "burn your bridges", transliteration = "[bɜrn jər ˈbrɪʤəz]", translation = "сжечь мосты",
            definition = "To destroy your relationships or options so that returning becomes impossible.",
            definitionNative = "Испортить отношения или отрезать себе пути так, что вернуться уже нельзя.",
            example = "Don't burn your bridges when you leave — you may want this job back one day.",
            exampleNative = "Не надо burn your bridges при уходе — однажды ты, возможно, захочешь вернуть эту работу.",
            pos = "phrase", semanticGroup = "idioms_l4_strategic", fillInBlankExclusions = listOf(40806L, 40807L, 40809L, 40810L),
            quizConflicts = listOf(40824L, 40810L, 40821L, 40823L),
            fillInBlankDistractors = listOf("pull my leg", "count your chickens", "cry over spilt milk", "judge a book by its cover", "break the ice", "sit on the fence", "reinvent the wheel", "hold your breath", "hold your horses", "kill two birds with one stone", "jump on the bandwagon", "burn the midnight oil", "bite the bullet", "call it a day", "go with the flow", "put the cart before the horse", "play it by ear")),

        WordEntity(id = 40809, setId = 408, languagePair = "en-ru", rarity = "RARE",
            original = "leave no stone unturned", transliteration = "[liv noʊ stoʊn ˌʌnˈtɜrnd]", translation = "испробовать все средства / обыскать всё",
            definition = "To search or try in every possible way to find or achieve something.",
            definitionNative = "Искать или стараться изо всех сил, не упуская ни одной возможности.",
            example = "The police will leave no stone unturned until the missing boy is found.",
            exampleNative = "Полиция намерена leave no stone unturned, пока не найдут пропавшего мальчика.",
            pos = "phrase", semanticGroup = "idioms_l4_strategic", fillInBlankExclusions = listOf(40806L, 40807L, 40808L, 40810L),
            fillInBlankDistractors = listOf("call it a day", "sit on the fence", "cook the books", "miss the boat", "turn a blind eye", "beat about the bush", "pass the buck", "throw in the towel", "let sleeping dogs lie", "bury the hatchet", "break the ice", "jump on the bandwagon", "paint the town red", "spill the beans", "kick the bucket", "tie the knot", "get cold feet", "steal the show"),
            quizConflicts = listOf(40806L, 40807L)),

        WordEntity(id = 40810, setId = 408, languagePair = "en-ru", rarity = "EPIC",
            original = "throw caution to the wind", transliteration = "[θroʊ ˈkɔʃən tu ðə wɪnd]", translation = "забыть об осторожности",
            definition = "To act boldly without worrying about possible danger or bad consequences.",
            definitionNative = "Действовать смело, не думая о возможной опасности или последствиях.",
            example = "Let's throw caution to the wind and spend all our savings on a yacht!",
            exampleNative = "Давай throw caution to the wind и потратим все наши сбережения на яхту!",
            pos = "phrase", semanticGroup = "idioms_l4_strategic", fillInBlankExclusions = listOf(40806L, 40807L, 40808L, 40809L),
            fillInBlankDistractors = listOf("sit on the fence", "let sleeping dogs lie", "beat about the bush", "pass the buck", "turn a blind eye", "call a spade a spade", "break the ice", "bury the hatchet", "agree to disagree", "spill the beans", "cook the books", "mend our ways", "cross that bridge when we come to it", "cry over spilt milk", "get our wires crossed", "face the music", "keep a low profile", "read the small print"),
            quizConflicts = listOf(40808L, 40821L, 40823L)),

        // ── idioms_l4_social_dynamics (5) ─────────────────────────────────

        WordEntity(id = 40811, setId = 408, languagePair = "en-ru", rarity = "EPIC",
            original = "the elephant in the room", transliteration = "[ði ˈɛləfənt ɪn ðə rum]", translation = "очевидное, о чём все молчат",
            definition = "An obvious problem that everyone notices but nobody wants to talk about.",
            definitionNative = "Неудобная проблема: её видит каждый, но заговорить о ней никто не решается.",
            example = "Nobody mentioned his prison past, though it was clearly the elephant in the room.",
            exampleNative = "Никто не упомянул его тюремное прошлое, хотя это явно был the elephant in the room.",
            pos = "phrase", semanticGroup = "idioms_l4_social_dynamics", fillInBlankExclusions = listOf(40812L, 40813L, 40814L, 40815L),
            fillInBlankDistractors = listOf("the icing on the cake", "the best of both worlds", "the apple of his eye", "the lion's share", "the light at the end of the tunnel", "the cream of the crop", "the calm before the storm", "the bee's knees", "the man in the street", "the salt of the earth", "the benefit of the doubt", "the luck of the draw", "the pick of the bunch", "the life and soul of the party", "the jewel in the crown", "the best thing since sliced bread", "the green light", "the early bird"),
            quizConflicts = listOf(40816L)),

        WordEntity(id = 40812, setId = 408, languagePair = "en-ru", rarity = "EPIC",
            original = "preaching to the choir", transliteration = "[ˈpriʧɪŋ tu ðə kwaɪər]", translation = "ломиться в открытую дверь",
            definition = "Arguing for an idea in front of people who already strongly agree with it.",
            definitionNative = "Доказывать что-то тем, кто и так полностью с тобой согласен.",
            example = "Telling keen cyclists to use their bikes more is just preaching to the choir.",
            exampleNative = "Советовать заядлым велосипедистам чаще ездить на велосипеде — это просто preaching to the choir.",
            pos = "phrase", semanticGroup = "idioms_l4_social_dynamics", fillInBlankExclusions = listOf(40811L, 40813L, 40814L, 40815L),
            fillInBlankDistractors = listOf("crying over spilt milk", "sitting on the fence", "cooking the books", "burying the hatchet", "spilling the beans", "breaking the ice", "jumping the gun", "turning a blind eye", "burning the midnight oil", "paying through the nose", "playing it by ear", "throwing in the towel", "letting the cat out of the bag", "keeping a low profile", "passing the buck", "tightening your belt", "biting the bullet", "cutting corners"),
            quizConflicts = listOf(40813L)),

        WordEntity(id = 40813, setId = 408, languagePair = "en-ru", rarity = "RARE",
            original = "devil's advocate", transliteration = "[ˈdɛvəlz ˈædvəkət]", translation = "адвокат дьявола",
            definition = "Someone who argues against an idea only to test how strong the arguments are.",
            definitionNative = "Человек, нарочно возражающий чужой идее ради проверки её прочности.",
            example = "I agree with you, but let me play devil's advocate and argue against your plan.",
            exampleNative = "Я с тобой согласен, но дай мне сыграть роль devil's advocate и поспорить с твоим планом.",
            pos = "phrase", semanticGroup = "idioms_l4_social_dynamics", fillInBlankExclusions = listOf(40811L, 40812L, 40814L, 40815L),
            quizConflicts = listOf(40817L, 40812L),
            fillInBlankDistractors = listOf("second fiddle", "cat and mouse", "hide-and-seek", "truant", "gooseberry", "it by ear", "musical chairs", "happy families", "dead", "Cupid", "noughts and crosses", "into their hands", "the waiting game", "the field", "snakes and ladders", "the lottery")),

        WordEntity(id = 40814, setId = 408, languagePair = "en-ru", rarity = "RARE",
            original = "sour grapes", transliteration = "[ˈsaʊər ɡreɪps]", translation = "зелен виноград",
            definition = "Criticism of something that you make only because you could not get it yourself.",
            definitionNative = "Когда ругают то, что на самом деле хотели, но не смогли получить.",
            example = "He calls the prize worthless, but that's just sour grapes — he wanted it badly.",
            exampleNative = "Он называет приз никчёмным, но это просто sour grapes — он очень хотел его получить.",
            pos = "phrase", semanticGroup = "idioms_l4_social_dynamics", fillInBlankExclusions = listOf(40811L, 40812L, 40813L, 40815L, 40825L),
            fillInBlankDistractors = listOf("small talk", "red tape", "child's play", "plain sailing", "food for thought", "good manners", "second nature", "daylight robbery", "music to my ears", "elbow grease", "beginner's luck", "poetic justice", "puppy love", "double Dutch", "pins and needles", "crocodile tears", "early days")),

        WordEntity(id = 40815, setId = 408, languagePair = "en-ru", rarity = "EPIC",
            original = "ivory tower", transliteration = "[ˈaɪvəri ˈtaʊər]", translation = "башня из слоновой кости",
            definition = "A place or attitude where someone is separated from real, ordinary problems.",
            definitionNative = "Положение, в котором человек далёк от реальных, бытовых проблем и людей.",
            example = "The professor should leave his ivory tower and see how ordinary people live.",
            exampleNative = "Профессору стоит покинуть свою ivory tower и посмотреть, как живут обычные люди.",
            pos = "phrase", semanticGroup = "idioms_l4_social_dynamics",
            quizConflicts = listOf(40805L),
            fillInBlankDistractors = listOf("lucky number", "guinea pig", "poker face", "second wind", "sweet tooth", "green fingers", "claim to fame", "hidden agenda", "swan song", "sixth sense", "Midas touch", "trump card", "cold feet", "white lie", "two left feet", "gut feeling", "party piece", "golden handshake")),

        // ── idioms_l4_communication_advanced (5) ──────────────────────────

        WordEntity(id = 40816, setId = 408, languagePair = "en-ru", rarity = "RARE",
            original = "read between the lines", transliteration = "[rid bɪˈtwin ðə laɪnz]", translation = "читать между строк",
            definition = "To understand the hidden meaning behind what someone actually says or writes.",
            definitionNative = "Понимать скрытый смысл за словами — то, что прямо не сказано, но подразумевается.",
            example = "His letter sounds polite, but if you read between the lines, you'll see he's furious.",
            exampleNative = "Его письмо звучит вежливо, но если read between the lines, видно, что он в ярости.",
            pos = "phrase", semanticGroup = "idioms_l4_communication_advanced", fillInBlankExclusions = listOf(40817L, 40818L, 40819L, 40820L),
            quizConflicts = listOf(40811L),
            fillInBlankDistractors = listOf("burn the midnight oil", "sit on the fence", "miss the boat", "cut corners", "cook the books", "jump the gun", "pull your weight", "paint the town red", "call it a day", "jump on the bandwagon", "bury the hatchet", "pass the buck", "hit the sack", "reinvent the wheel", "bite the bullet", "tie the knot", "tighten your belt")),

        WordEntity(id = 40817, setId = 408, languagePair = "en-ru", rarity = "EPIC",
            original = "hit below the belt", transliteration = "[hɪt bɪˈloʊ ðə bɛlt]", translation = "ударить ниже пояса",
            definition = "To say or do something that is unfair and hurts another person deeply.",
            definitionNative = "Нечестно задеть человека за самое больное — словом или поступком.",
            example = "Criticise my work if you like, but don't hit below the belt and mock my family.",
            exampleNative = "Критикуй мою работу, если хочешь, но не надо hit below the belt и насмехаться над моей семьёй.",
            pos = "phrase", semanticGroup = "idioms_l4_communication_advanced", fillInBlankExclusions = listOf(40816L, 40818L, 40819L, 40820L, 40821L, 40823L),
            fillInBlankDistractors = listOf("call it a day", "sit on the fence", "hold your breath", "burn the midnight oil", "cry over spilt milk", "count your chickens", "reinvent the wheel", "play it by ear", "put the cart before the horse", "hit the road", "save for a rainy day", "miss the boat", "keep your fingers crossed", "tighten your belt", "push the boat out", "kill two birds with one stone", "hit the sack", "tie the knot"),
            quizConflicts = listOf(40820L, 40813L)),

        WordEntity(id = 40818, setId = 408, languagePair = "en-ru", rarity = "EPIC",
            original = "on the tip of my tongue", transliteration = "[ɑn ðə tɪp əv maɪ tʌŋ]", translation = "вертится на языке",
            definition = "Almost remembered but not quite recalled at the moment of speaking.",
            definitionNative = "Вот-вот вспомнится, но прямо сейчас никак не приходит в голову.",
            example = "What's that actor called? His name is on the tip of my tongue!",
            exampleNative = "Как зовут того актёра? Его имя on the tip of my tongue!",
            pos = "phrase", semanticGroup = "idioms_l4_communication_advanced", fillInBlankExclusions = listOf(40816L, 40817L, 40819L, 40820L),
            fillInBlankDistractors = listOf("under the weather", "on cloud nine", "over the moon", "in the same boat", "on the fence", "in the red", "on the rocks", "in full swing", "down in the dumps", "off the beaten track", "up in arms", "on the breadline", "in the driving seat", "back to the drawing board", "out of pocket", "in the doghouse", "on its last legs", "on a shoestring")),

        WordEntity(id = 40819, setId = 408, languagePair = "en-ru", rarity = "EPIC",
            original = "off the cuff", transliteration = "[ɔf ðə kʌf]", translation = "экспромтом / без подготовки",
            definition = "Without any planning or thinking beforehand, especially when speaking.",
            definitionNative = "Когда говоришь сразу то, что пришло на ум, ничего заранее не продумав.",
            example = "She had no notes or plan, so she just spoke off the cuff.",
            exampleNative = "У неё не было ни заметок, ни плана, поэтому она просто говорила off the cuff.",
            pos = "phrase", semanticGroup = "idioms_l4_communication_advanced", fillInBlankExclusions = listOf(40816L, 40817L, 40818L, 40820L, 40824L),
            quizConflicts = listOf(40820L),
            fillInBlankDistractors = listOf("behind closed doors", "under the counter", "on the dot", "to the letter", "out of pocket", "in the nick of time", "by the skin of her teeth", "on a shoestring", "at the eleventh hour", "like clockwork", "in broad daylight", "tooth and nail", "in cold blood", "under lock and key", "from cover to cover", "once in a blue moon")),

        WordEntity(id = 40820, setId = 408, languagePair = "en-ru", rarity = "EPIC",
            original = "not mince words", transliteration = "[nɑt mɪns wɜrdz]", translation = "говорить без обиняков",
            definition = "To say what you think very directly, even when the truth might be harsh.",
            definitionNative = "Высказывать правду в лицо, ничего не смягчая, даже если она неприятна.",
            example = "The coach did not mince words: he said we had played terribly and deserved to lose.",
            exampleNative = "Тренер решил not mince words и сказал, что мы играли ужасно и проиграли заслуженно.",
            pos = "phrase", semanticGroup = "idioms_l4_communication_advanced", fillInBlankExclusions = listOf(40816L, 40817L, 40818L, 40819L),
            quizConflicts = listOf(40801L, 40802L, 40819L, 40817L),
            fillInBlankDistractors = listOf("not see eye to eye", "not lift a finger", "not pull his weight", "not move a muscle", "not sleep a wink", "not ring a bell", "not have a clue", "not hold water", "not make ends meet", "not cut the mustard", "not have a leg to stand on", "not hurt a fly", "not stand a chance", "not get a word in", "not break the bank", "not miss the boat", "not win the lottery")),

        // ── idioms_l4_outcomes (5) ────────────────────────────────────────

        WordEntity(id = 40821, setId = 408, languagePair = "en-ru", rarity = "EPIC",
            original = "backfire spectacularly", transliteration = "[ˈbækˌfaɪər spɛkˈtækjələrli]", translation = "обернуться громким провалом",
            definition = "To have the opposite effect to the one you wanted, in a very dramatic way.",
            definitionNative = "Привести к прямо противоположному результату, да ещё у всех на виду.",
            example = "The rude advert could backfire spectacularly and drive all our customers away.",
            exampleNative = "Грубая реклама может backfire spectacularly и отпугнуть всех наших клиентов.",
            pos = "phrase", semanticGroup = "idioms_l4_outcomes", fillInBlankExclusions = listOf(40822L, 40823L, 40824L, 40825L),
            fillInBlankDistractors = listOf("run smoothly", "sleep soundly", "improve dramatically", "recover fully", "rain heavily", "grow steadily", "stop abruptly", "apologise sincerely", "whisper softly", "smile politely", "melt slowly", "heal quickly", "fade gradually", "arrive punctually", "shine brightly", "apply online", "age gracefully", "breathe deeply"),
            quizConflicts = listOf(40808L, 40810L, 40823L)),

        WordEntity(id = 40822, setId = 408, languagePair = "en-ru", rarity = "EPIC",
            original = "come full circle", transliteration = "[kʌm fʊl ˈsɜrkəl]", translation = "вернуться к исходной точке",
            definition = "To return to the same situation or state where things originally began.",
            definitionNative = "Пройти долгий путь и снова оказаться там, где всё начиналось.",
            example = "She's now teaching at her old school: her life has come full circle.",
            exampleNative = "Теперь она преподаёт в своей старой школе: её жизни было суждено come full circle.",
            pos = "phrase", semanticGroup = "idioms_l4_outcomes", fillInBlankExclusions = listOf(40821L, 40823L, 40824L, 40825L),
            fillInBlankDistractors = listOf("passed the buck", "spilt the beans", "turned a blind eye", "broken the ice", "jumped the gun", "cooked the books", "stolen the show", "tied the knot", "cost the earth", "burnt the midnight oil", "bitten the bullet", "called it a day", "sat on the fence", "thrown in the towel", "kicked the bucket", "hit the roof", "gone viral")),

        WordEntity(id = 40823, setId = 408, languagePair = "en-ru", rarity = "EPIC",
            original = "blow up in your face", transliteration = "[bloʊ ʌp ɪn jər feɪs]", translation = "выйти боком / обернуться против тебя самого",
            definition = "To go wrong suddenly and cause serious trouble for the person who planned it.",
            definitionNative = "Внезапно сорваться и сильно навредить автору затеи.",
            example = "Lying on your CV can easily blow up in your face when they check it.",
            exampleNative = "Ложь в резюме легко может blow up in your face, когда его проверят.",
            pos = "phrase", semanticGroup = "idioms_l4_outcomes", fillInBlankExclusions = listOf(40821L, 40822L, 40824L, 40825L),
            fillInBlankDistractors = listOf("steal the show", "break the bank", "cook the books", "tie the knot", "pass the buck", "save the day", "kick the bucket", "burn the midnight oil", "jump on the bandwagon", "bury the hatchet", "sit on the fence", "clear the air", "hit the sack", "call it a day", "turn a blind eye", "go with the flow", "paint the town red", "push the boat out"),
            quizConflicts = listOf(40808L, 40810L, 40821L)),

        WordEntity(id = 40824, setId = 408, languagePair = "en-ru", rarity = "RARE",
            original = "set in stone", transliteration = "[sɛt ɪn stoʊn]", translation = "раз и навсегда решённый",
            definition = "Fixed, official and impossible to change later under normal circumstances.",
            definitionNative = "Окончательный: изменить это уже нельзя.",
            example = "The date isn't set in stone yet, so we can still move the wedding.",
            exampleNative = "Дата пока не set in stone, так что мы ещё можем перенести свадьбу.",
            pos = "phrase", semanticGroup = "idioms_l4_outcomes", fillInBlankExclusions = listOf(40821L, 40822L, 40823L, 40825L),
            fillInBlankDistractors = listOf("over the moon", "under the weather", "on cloud nine", "on the rocks", "in the red", "down in the dumps", "wet behind the ears", "on the ball", "in hot water", "in the doghouse", "in the same boat", "on its last legs", "down to earth", "second to none", "off the beaten track", "over the hill", "out of breath", "on the mend"),
            quizConflicts = listOf(40808L)),

        WordEntity(id = 40825, setId = 408, languagePair = "en-ru", rarity = "RARE",
            original = "water under the bridge", transliteration = "[ˈwɔtər ˈʌndər ðə brɪʤ]", translation = "дело прошлое",
            definition = "A past unpleasant event that is now over and should not affect the present.",
            definitionNative = "Старая неприятность, которая уже позади и больше никого не волнует.",
            example = "We argued years ago, but it's all water under the bridge, so let's be friends.",
            exampleNative = "Много лет назад мы поссорились, но всё это water under the bridge, так что давай дружить.",
            pos = "phrase", semanticGroup = "idioms_l4_outcomes", fillInBlankExclusions = listOf(40811L, 40821L, 40822L, 40823L, 40824L),
            fillInBlankDistractors = listOf("daylight robbery", "double Dutch", "elbow grease", "food for thought", "pie in the sky", "small talk", "red tape", "bricks and mortar", "beginner's luck", "hard cash", "puppy love", "music to my ears", "second nature", "poetic justice", "crocodile tears", "smoke and mirrors", "pins and needles", "stage fright")),
    )
}
