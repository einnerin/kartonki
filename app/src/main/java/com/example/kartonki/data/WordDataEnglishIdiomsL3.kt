package com.example.kartonki.data

import com.example.kartonki.data.db.entity.WordEntity
import com.example.kartonki.data.db.entity.WordSetEntity

/**
 * English vocabulary — Идиомы и устойчивые выражения (L3, RARE+UNCOMMON).
 *
 * Set 407: «Идиомы и устойчивые выражения» — углублённый уровень.
 *          Продолжение L1 (set 405) и L2 (set 406). Идиомы более
 *          сложного регистра — деловые, идиомы про проблемы и
 *          конфликты, изменения, правду и ложь, упорство. Эти
 *          выражения уже редко встречаются в учебниках общего курса —
 *          они ближе к нативному словарю и медиа-языку.
 *
 * Распределение редкости: 18 RARE (B2) + 7 UNCOMMON (B1+).
 * Это два смежных уровня — правило разброса соблюдено. COMMON-слов
 * в идиомах не бывает по определению (см. комментарий к L1).
 *
 * Дублей с L1 (set 405) нет — все 25 фраз новые. Также проверено
 * grep'ом по `original = "..."` для всех 25 фраз — в других сетах
 * en-ru эти многословные идиомы отсутствуют.
 *
 * SemanticGroups (5 × 5):
 *   idioms_l3_business    — cut corners, the ball is in your court,
 *                           run a tight ship, get down to brass tacks,
 *                           in the long run
 *   idioms_l3_problems    — open a can of worms, a wild goose chase,
 *                           between a rock and a hard place, smell a rat,
 *                           blow things out of proportion
 *   idioms_l3_change      — turn over a new leaf, jump on the bandwagon,
 *                           fall through the cracks, bury the hatchet,
 *                           light at the end of the tunnel
 *   idioms_l3_truth_lies  — the writing on the wall, take with a pinch
 *                           of salt, see through a ruse, cry wolf,
 *                           throw smoke and mirrors
 *   idioms_l3_persistence — keep your nose to the grindstone, go the
 *                           extra mile, against all odds, dig your heels
 *                           in, weather the storm
 *
 * Word IDs: setId × 100 + position (40701..40725).
 *
 * Все слова — pos = "phrase". fillInBlankExclusions пустые — заполнятся
 * через FILL_IN_BLANK pipeline централизованно после wave.
 */
object WordDataEnglishIdiomsL3 {

    val sets: List<WordSetEntity> = listOf(
        WordSetEntity(
            id = 407,
            languagePair = "en-ru",
            orderIndex = 407,
            name = "Идиомы и устойчивые выражения",
            description = "Идиомы о бизнесе, проблемах, переменах, правде/лжи и упорстве",
            topic = "Идиомы и устойчивые выражения",
            level = 3,
        ),
    )

    val words: List<WordEntity> = listOf(

        // ╔══════════════════════════════════════════════════════════════════╗
        // ║ Set 407 — Идиомы: углублённый уровень (L3, RARE+UNCOMMON)        ║
        // ╚══════════════════════════════════════════════════════════════════╝

        // ── idioms_l3_business (5) ────────────────────────────────────────

        WordEntity(id = 40701, setId = 407, languagePair = "en-ru", rarity = "RARE",
            original = "cut corners", transliteration = "[kʌt ˈkɔrnərz]", translation = "халтурить, экономить на качестве",
            definition = "To do something in the easiest, cheapest or quickest way, often lowering quality.",
            definitionNative = "Делать работу кое-как, лишь бы быстрее и дешевле.",
            example = "If builders cut corners and use cheap bricks, the house may fall down.",
            exampleNative = "Если строители cut corners и используют дешёвый кирпич, дом может рухнуть.",
            pos = "phrase", semanticGroup = "idioms_l3_business", fillInBlankExclusions = listOf(40702L, 40703L, 40704L, 40705L),
            fillInBlankDistractors = listOf("weather the storm", "burn the midnight oil", "learn the ropes", "call it a day", "smell a rat", "raise the bar", "see eye to eye", "bury the hatchet", "cry wolf", "break the ice", "steal the show", "turn over a new leaf", "paint the town red", "go viral", "hit it off", "have a lie-in", "drift apart", "hit the jackpot", "tie the knot")),

        WordEntity(id = 40702, setId = 407, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "the ball is in your court", transliteration = "[ðə bɔl ɪz ɪn jər kɔrt]", translation = "решение за тобой, твой ход",
            definition = "It is now up to you to decide or take the next step.",
            definitionNative = "Так говорят, когда дальше действовать должен ты, а не другие.",
            example = "I've made you a fair offer, so now the ball is in your court.",
            exampleNative = "Я сделал тебе честное предложение, так что теперь the ball is in your court.",
            pos = "phrase", semanticGroup = "idioms_l3_business", fillInBlankExclusions = listOf(40701L, 40703L, 40704L, 40705L),
            fillInBlankDistractors = listOf("the coast is clear", "the game is up", "the cat is out of the bag", "the joke is on you", "the damage is done", "the tide is turning", "the honeymoon is over", "the party is over", "the plot thickens", "the walls have ears", "the early bird catches the worm", "the grass is always greener", "the apple never falls far from the tree", "the pot calls the kettle black", "every cloud has a silver lining", "there's no smoke without fire", "it never rains but it pours"),
            quizConflicts = listOf(40704L)),

        WordEntity(id = 40703, setId = 407, languagePair = "en-ru", rarity = "RARE",
            original = "run a tight ship", transliteration = "[rʌn ə taɪt ʃɪp]", translation = "держать всё в строгом порядке",
            definition = "To manage a team or organisation strictly and very efficiently.",
            definitionNative = "Управлять так, чтобы никто не опаздывал и не бездельничал.",
            example = "Our manager likes to run a tight ship: nobody is late and everyone follows the rules.",
            exampleNative = "Наш менеджер любит run a tight ship: никто не опаздывает, и все соблюдают правила.",
            pos = "phrase", semanticGroup = "idioms_l3_business", fillInBlankExclusions = listOf(40701L, 40702L, 40704L, 40705L),
            fillInBlankDistractors = listOf("pass the buck", "sit on the fence", "cut corners", "go with the flow", "burn the midnight oil", "climb the ladder", "take the day off", "beat around the bush", "tell tall tales", "jump the queue", "cry wolf", "paint the town red", "sleep like a log", "spill the beans", "play practical jokes", "kill time", "skate on thin ice", "stay in bed"),
            quizConflicts = listOf(40721L)),

        WordEntity(id = 40704, setId = 407, languagePair = "en-ru", rarity = "RARE",
            original = "get down to brass tacks", transliteration = "[ɡɛt daʊn tu bræs tæks]", translation = "перейти к сути, перейти к делу",
            definition = "To start talking about the most important practical details.",
            definitionNative = "Оставить пустые разговоры и обсудить главное.",
            example = "Enough small talk: let's get down to brass tacks and discuss the price.",
            exampleNative = "Хватит болтать о пустяках: давайте get down to brass tacks и обсудим цену.",
            pos = "phrase", semanticGroup = "idioms_l3_business", fillInBlankExclusions = listOf(40701L, 40702L, 40703L, 40705L),
            fillInBlankDistractors = listOf("beat around the bush", "throw in the towel", "sleep on it", "cut corners", "jump on the bandwagon", "make ends meet", "burn the midnight oil", "drift apart", "cry wolf", "paint the town red", "hit the sack", "miss the boat", "jump the queue", "go viral", "fall flat", "tie the knot", "kill time", "smell a rat", "let our hair down"),
            quizConflicts = listOf(40702L)),

        WordEntity(id = 40705, setId = 407, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "in the long run", transliteration = "[ɪn ðə lɔŋ rʌn]", translation = "в долгосрочной перспективе, в конечном счёте",
            definition = "After much time has passed, when you can see the final result.",
            definitionNative = "Если смотреть не на сегодняшний день, а на годы вперёд.",
            example = "Good boots cost more today, but they save you money in the long run.",
            exampleNative = "Хорошие ботинки сегодня стоят дороже, но in the long run они экономят вам деньги.",
            pos = "phrase", semanticGroup = "idioms_l3_business", fillInBlankExclusions = listOf(40701L, 40702L, 40703L, 40704L),
            fillInBlankDistractors = listOf("in the nick of time", "on the spur of the moment", "in the heat of the moment", "at the crack of dawn", "in the dead of night", "out of the blue", "in full swing", "in the middle of nowhere", "on thin ice", "by heart", "in broad daylight", "behind closed doors", "in the same boat", "by word of mouth", "under the weather", "at the top of your voice", "on the tip of your tongue", "in cold blood"),
            quizConflicts = listOf(40715L)),

        // ── idioms_l3_problems (5) ────────────────────────────────────────

        WordEntity(id = 40706, setId = 407, languagePair = "en-ru", rarity = "RARE",
            original = "open a can of worms", transliteration = "[ˈoʊpən ə kæn əv wɜrmz]", translation = "открыть ящик Пандоры, создать кучу проблем",
            definition = "To start something that brings many new and unexpected troubles.",
            definitionNative = "Затеять дело, из-за которого посыплются всё новые трудности.",
            example = "Don't ask about the old family quarrel, or you'll open a can of worms.",
            exampleNative = "Не спрашивай о старой семейной ссоре, иначе рискуешь open a can of worms.",
            pos = "phrase", semanticGroup = "idioms_l3_problems", fillInBlankExclusions = listOf(40707L, 40708L, 40709L, 40710L),
            fillInBlankDistractors = listOf("break the ice", "weather the storm", "turn over a new leaf", "save the day", "go the extra mile", "kill two birds with one stone", "cut corners", "hit the jackpot", "run a tight ship", "burn the midnight oil", "learn the ropes", "catch the train", "make ends meet", "steal the show", "jump on the bandwagon", "paint the town red", "foot the bill", "climb the ladder"),
            quizConflicts = listOf(40725L, 40708L, 40716L, 40710L)),

        WordEntity(id = 40707, setId = 407, languagePair = "en-ru", rarity = "RARE",
            original = "a wild goose chase", transliteration = "[ə waɪld ɡus ʧeɪs]", translation = "бесполезная погоня, напрасные поиски",
            definition = "A long, useless search or effort that leads nowhere.",
            definitionNative = "Долгая беготня за тем, чего нет: в итоге остаёшься ни с чем.",
            example = "We spent hours looking for a shop that didn't exist: it was a wild goose chase.",
            exampleNative = "Мы потратили часы на поиски магазина, которого не существовало: это была a wild goose chase.",
            pos = "phrase", semanticGroup = "idioms_l3_problems", fillInBlankExclusions = listOf(40706L, 40708L, 40709L, 40710L),
            fillInBlankDistractors = listOf("a piece of cake", "a close shave", "a turning point", "a tough call", "a narrow escape", "a fork in the road", "a drop in the ocean", "a blessing in disguise", "a dream come true", "a slip of the tongue", "a real bargain", "a household name", "a rule of thumb", "a night owl", "a bolt from the blue", "a cash cow", "a couch potato", "a happy ending", "an open secret")),

        WordEntity(id = 40708, setId = 407, languagePair = "en-ru", rarity = "RARE",
            original = "between a rock and a hard place", transliteration = "[bɪˈtwin ə rɑk ənd ə hɑrd pleɪs]", translation = "меж двух огней, между молотом и наковальней",
            definition = "Forced to choose when every option is equally bad.",
            definitionNative = "Когда приходится выбирать, а оба варианта одинаково плохи.",
            example = "I'm between a rock and a hard place: both choices will cost me my best friend.",
            exampleNative = "Я between a rock and a hard place: при любом выборе я потеряю лучшего друга.",
            pos = "phrase", semanticGroup = "idioms_l3_problems", fillInBlankExclusions = listOf(40706L, 40707L, 40709L, 40710L),
            fillInBlankDistractors = listOf("out of the woods", "in good hands", "on the mend", "on a roll", "under the weather", "up to date", "in full swing", "over the moon", "on cloud nine", "in seventh heaven", "on top of the world", "in the pink", "as fit as a fiddle", "as good as gold", "as busy as a bee", "as free as a bird", "as right as rain", "in high spirits", "all ears"),
            quizConflicts = listOf(40706L, 40725L)),

        WordEntity(id = 40709, setId = 407, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "smell a rat", transliteration = "[smɛl ə ræt]", translation = "почуять неладное, чуять подвох",
            definition = "To suspect that something dishonest or wrong is happening.",
            definitionNative = "Догадываться, что тебя обманывают или что-то скрывают.",
            example = "The ring was too cheap, so I began to smell a rat and didn't buy it.",
            exampleNative = "Кольцо было слишком дешёвым, поэтому я начал smell a rat и не купил его.",
            pos = "phrase", semanticGroup = "idioms_l3_problems", fillInBlankExclusions = listOf(40706L, 40707L, 40708L, 40710L),
            fillInBlankDistractors = listOf("cry wolf", "cut corners", "jump the queue", "raise the bar", "turn the corner", "bury the hatchet", "run a tight ship", "steal the show", "go viral", "weather the storm", "burn the midnight oil", "tie the knot", "hit it off", "learn the ropes", "climb the ladder", "drift apart", "make ends meet", "break the ice", "paint the town red"),
            quizConflicts = listOf(40716L, 40717L, 40718L)),

        WordEntity(id = 40710, setId = 407, languagePair = "en-ru", rarity = "RARE",
            original = "blow things out of proportion", transliteration = "[bloʊ θɪŋz aʊt əv prəˈpɔrʃən]", translation = "делать из мухи слона, раздувать проблему",
            definition = "To make something seem much more serious or important than it really is.",
            definitionNative = "Выставлять мелочь куда более серьёзной, чем она есть.",
            example = "It's only a tiny scratch on the car, so don't blow things out of proportion.",
            exampleNative = "Это всего лишь крошечная царапина на машине, так что не надо blow things out of proportion.",
            pos = "phrase", semanticGroup = "idioms_l3_problems", fillInBlankExclusions = listOf(40706L, 40707L, 40708L, 40709L),
            quizConflicts = listOf(40720L, 40706L, 40719L),
            fillInBlankDistractors = listOf("beat around the bush", "sit on the fence", "jump on the bandwagon", "put all your eggs in one basket", "bury the hatchet", "miss the boat", "burn the midnight oil", "jump the queue", "steal the show", "climb the ladder", "kill two birds with one stone", "learn the ropes", "pull my leg", "break the ice", "hit the sack", "tie the knot", "paint the town red", "go with the flow")),

        // ── idioms_l3_change (5) ──────────────────────────────────────────

        WordEntity(id = 40711, setId = 407, languagePair = "en-ru", rarity = "RARE",
            original = "turn over a new leaf", transliteration = "[tɜrn ˈoʊvər ə nu lif]", translation = "начать с чистого листа",
            definition = "To change your behaviour and start to live in a better way.",
            definitionNative = "Оставить дурные привычки в прошлом и зажить по-другому.",
            example = "After years in prison, he decided to turn over a new leaf and live honestly.",
            exampleNative = "После многих лет в тюрьме он решил turn over a new leaf и жить честно.",
            pos = "phrase", semanticGroup = "idioms_l3_change", fillInBlankExclusions = listOf(40712L, 40713L, 40714L, 40715L),
            fillInBlankDistractors = listOf("cut corners", "jump on the bandwagon", "sit on the fence", "pass the buck", "run a tight ship", "miss the boat", "hit rock bottom", "cry wolf", "beat around the bush", "jump the queue", "fall flat", "smell a rat", "steal the show", "open a can of worms", "hit the roof", "drift apart", "burn the midnight oil", "go viral"),
            quizConflicts = listOf(40714L)),

        WordEntity(id = 40712, setId = 407, languagePair = "en-ru", rarity = "RARE",
            original = "jump on the bandwagon", transliteration = "[ʤʌmp ɑn ðə ˈbændˌwæɡən]", translation = "поддаться общему увлечению, подхватить модную тенденцию",
            definition = "To join a popular activity or trend just because many other people are doing it.",
            definitionNative = "Начать чем-то заниматься только потому, что так делают остальные.",
            example = "Everyone is buying these trainers, so my brother decided to jump on the bandwagon too.",
            exampleNative = "Все покупают эти кроссовки, поэтому мой брат тоже решил jump on the bandwagon.",
            pos = "phrase", semanticGroup = "idioms_l3_change", fillInBlankExclusions = listOf(40711L, 40713L, 40714L, 40715L),
            fillInBlankDistractors = listOf("throw in the towel", "weather the storm", "face the music", "learn the ropes", "climb the ladder", "turn the corner", "open a can of worms", "cry wolf", "cut corners", "bury the hatchet", "see eye to eye", "hit rock bottom", "burn the midnight oil", "spill the beans", "smell a rat", "beat around the bush", "run a tight ship", "fall flat")),

        WordEntity(id = 40713, setId = 407, languagePair = "en-ru", rarity = "RARE",
            original = "fall through the cracks", transliteration = "[fɔl θru ðə kræks]", translation = "остаться без внимания, выпасть из поля зрения",
            definition = "To be missed or forgotten by a system that should have noticed you.",
            definitionNative = "Оказаться забытым теми, кто должен был заметить и помочь.",
            example = "The school is huge, and some quiet pupils fall through the cracks and get no help.",
            exampleNative = "Школа огромная, и некоторые тихие ученики fall through the cracks и не получают помощи.",
            pos = "phrase", semanticGroup = "idioms_l3_change", fillInBlankExclusions = listOf(40711L, 40712L, 40714L, 40715L),
            fillInBlankDistractors = listOf("steal the show", "raise the bar", "take the lead", "climb the ladder", "hit the jackpot", "save the day", "jump the queue", "go viral", "run a tight ship", "see eye to eye", "hit it off", "smell a rat", "break the ice", "bury the hatchet", "paint the town red", "tie the knot", "fall in love", "make ends meet", "foot the bill")),

        WordEntity(id = 40714, setId = 407, languagePair = "en-ru", rarity = "RARE",
            original = "bury the hatchet", transliteration = "[ˈbɛri ðə ˈhæʧɪt]", translation = "зарыть топор войны, помириться",
            definition = "To end a quarrel and become friendly again.",
            definitionNative = "Забыть старую ссору и снова начать общаться по-доброму.",
            example = "After years of arguing, the brothers agreed to bury the hatchet and be friends again.",
            exampleNative = "После многих лет споров братья согласились bury the hatchet и снова стать друзьями.",
            pos = "phrase", semanticGroup = "idioms_l3_change", fillInBlankExclusions = listOf(40711L, 40712L, 40713L, 40715L),
            fillInBlankDistractors = listOf("drift apart", "hit the roof", "pass the buck", "open a can of worms", "beat around the bush", "foot the bill", "raise the bar", "cut corners", "cry wolf", "burn the midnight oil", "jump the queue", "go viral", "fall flat", "smell a rat", "climb the ladder", "miss the boat", "steal the show", "learn the ropes", "hit rock bottom"),
            quizConflicts = listOf(40711L)),

        WordEntity(id = 40715, setId = 407, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "light at the end of the tunnel", transliteration = "[laɪt æt ðə ɛnd əv ðə ˈtʌnəl]", translation = "свет в конце тоннеля",
            definition = "Hope that a long, difficult time will soon be over.",
            definitionNative = "Надежда, что долгие трудности вот-вот останутся позади.",
            example = "He's finally getting better and can see light at the end of the tunnel.",
            exampleNative = "Он наконец идёт на поправку и видит light at the end of the tunnel.",
            pos = "phrase", semanticGroup = "idioms_l3_change", fillInBlankExclusions = listOf(40711L, 40712L, 40713L, 40714L),
            fillInBlankDistractors = listOf("clouds on the horizon", "food for thought", "smoke and mirrors", "pie in the sky", "salt in the wound", "icing on the cake", "red tape", "crocodile tears", "stars in his eyes", "skeletons in the cupboard", "butterflies in his stomach", "flies in the ointment", "ants in his pants", "birds of a feather", "blood out of a stone", "feet of clay", "needles in a haystack", "small fry"),
            quizConflicts = listOf(40705L, 40723L, 40725L)),

        // ── idioms_l3_truth_lies (5) ──────────────────────────────────────

        WordEntity(id = 40716, setId = 407, languagePair = "en-ru", rarity = "RARE",
            original = "the writing on the wall", transliteration = "[ðə ˈraɪtɪŋ ɑn ðə wɔl]", translation = "тревожные признаки, предвестие беды",
            definition = "Clear signs that something bad or a failure is going to happen soon.",
            definitionNative = "Когда по всему видно, что скоро случится провал.",
            example = "Sales fell every month, and we saw the writing on the wall: the shop would close.",
            exampleNative = "Продажи падали каждый месяц, и мы увидели the writing on the wall: магазин закроется.",
            pos = "phrase", semanticGroup = "idioms_l3_truth_lies", fillInBlankExclusions = listOf(40717L, 40718L, 40719L, 40720L),
            fillInBlankDistractors = listOf("the silver lining", "the bright side", "the funny side", "the icing on the cake", "the best of both worlds", "the light at the end of the tunnel", "the lion's share", "the apple of my eye", "the cream of the crop", "the life and soul of the party", "the man in the street", "the salt of the earth", "the pot of gold", "the talk of the town", "the crack of dawn", "the bee's knees", "the black sheep of the family"),
            quizConflicts = listOf(40706L, 40709L, 40719L)),

        WordEntity(id = 40717, setId = 407, languagePair = "en-ru", rarity = "RARE",
            original = "take with a pinch of salt", transliteration = "[teɪk wɪð ə pɪnʧ əv sɔlt]", translation = "относиться скептически",
            definition = "To listen to something but not fully believe it.",
            definitionNative = "Слушать, но не верить каждому слову.",
            example = "He often exaggerates, so his stories are something to take with a pinch of salt.",
            exampleNative = "Он часто преувеличивает, так что его истории — это то, что стоит take with a pinch of salt.",
            pos = "phrase", semanticGroup = "idioms_l3_truth_lies", fillInBlankExclusions = listOf(40716L, 40718L, 40719L, 40720L),
            fillInBlankDistractors = listOf("learn by heart", "shout from the rooftops", "fight tooth and nail for", "set in stone", "wear with pride", "pay through the nose for", "put on the table", "serve with a slice of lemon", "mix with a cup of flour", "sprinkle with sugar", "cook over a low heat", "keep in the fridge", "eat with a spoon", "wash by hand", "hang on the wall", "cut with a knife", "pay for in cash", "drink through a straw"),
            quizConflicts = listOf(40720L, 40709L, 40718L)),

        WordEntity(id = 40718, setId = 407, languagePair = "en-ru", rarity = "RARE",
            original = "pass the buck", transliteration = "[pæs ðə bʌk]", translation = "сваливать ответственность на других",
            definition = "To make someone else deal with a problem that is really yours.",
            definitionNative = "Не решать проблему самому, а спихнуть её на кого-то ещё.",
            example = "It was your mistake, so don't pass the buck and blame your assistant.",
            exampleNative = "Это была твоя ошибка, так что не надо pass the buck и винить помощника.",
            pos = "phrase", semanticGroup = "idioms_l3_truth_lies", fillInBlankExclusions = listOf(40716L, 40717L, 40719L, 40720L),
            quizConflicts = listOf(40720L, 40717L, 40709L),
            fillInBlankDistractors = listOf("weather the storm", "see eye to eye", "make ends meet", "hit the jackpot", "tie the knot", "climb the ladder", "go the extra mile", "learn the ropes", "raise the bar", "bury the hatchet", "burn the midnight oil", "face the music", "break the ice", "turn over a new leaf", "paint the town red", "steal the show")),

        WordEntity(id = 40719, setId = 407, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "cry wolf", transliteration = "[kraɪ wʊlf]", translation = "поднимать ложную тревогу",
            definition = "To ask for help when there is no danger, so people stop believing you.",
            definitionNative = "Звать на помощь без причины, пока тебе не перестанут верить.",
            example = "If you cry wolf too often, nobody will come when you really need help.",
            exampleNative = "Если ты будешь слишком часто cry wolf, никто не придёт, когда тебе действительно понадобится помощь.",
            pos = "phrase", semanticGroup = "idioms_l3_truth_lies", fillInBlankExclusions = listOf(40716L, 40717L, 40718L, 40720L),
            quizConflicts = listOf(40720L, 40716L, 40710L),
            fillInBlankDistractors = listOf("break the ice", "raise the bar", "learn the ropes", "jump on the bandwagon", "sleep on it", "climb the ladder", "catch a cold", "change your hairstyle", "take a nap", "paint the town red", "hit the jackpot", "eat out", "play chess", "water the plants", "wash your hair", "go viral", "tie the knot")),

        WordEntity(id = 40720, setId = 407, languagePair = "en-ru", rarity = "RARE",
            original = "smoke and mirrors", transliteration = "[smoʊk ənd ˈmɪrərz]", translation = "пускание пыли в глаза, показуха",
            definition = "Clever tricks that hide the truth and make something look better than it is.",
            definitionNative = "Ловкий обман, который скрывает правду и приукрашивает дело.",
            example = "The company's great results were just smoke and mirrors: there was no real money.",
            exampleNative = "Отличные результаты компании были просто smoke and mirrors: настоящих денег не было.",
            pos = "noun", semanticGroup = "idioms_l3_truth_lies", fillInBlankExclusions = listOf(40716L, 40717L, 40718L, 40719L),
            quizConflicts = listOf(40710L, 40717L, 40718L, 40719L),
            fillInBlankDistractors = listOf("red tape", "food for thought", "sour grapes", "crocodile tears", "common knowledge", "teething troubles", "small talk", "home truths", "child's play", "birds of a feather", "small fry", "pins and needles", "second nature", "bread and butter", "early birds", "couch potatoes", "flesh and blood", "bricks and mortar")),

        // ── idioms_l3_persistence (5) ─────────────────────────────────────

        WordEntity(id = 40721, setId = 407, languagePair = "en-ru", rarity = "RARE",
            original = "keep your nose to the grindstone", transliteration = "[kip jər noʊz tu ðə ˈɡraɪndˌstoʊn]", translation = "вкалывать без передышки",
            definition = "To work hard for a long time without taking breaks.",
            definitionNative = "Трудиться упорно и подолгу, почти не отдыхая.",
            example = "The exams are in May, so keep your nose to the grindstone and study every day.",
            exampleNative = "Экзамены в мае, так что keep your nose to the grindstone и занимайся каждый день.",
            pos = "phrase", semanticGroup = "idioms_l3_persistence", fillInBlankExclusions = listOf(40722L, 40723L, 40724L, 40725L),
            fillInBlankDistractors = listOf("throw in the towel", "cut corners", "sit on the fence", "kill time", "miss the boat", "keep your distance", "keep it under your hat", "keep the change", "bury the hatchet", "spill the beans", "cry wolf", "beat around the bush", "smell a rat", "paint the town red", "let the cat out of the bag", "jump the queue", "drift apart", "keep your coat on", "break the ice"),
            quizConflicts = listOf(40722L, 40724L, 40725L, 40703L)),

        WordEntity(id = 40722, setId = 407, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "go the extra mile", transliteration = "[ɡoʊ ði ˈɛkstrə maɪl]", translation = "сделать больше, чем требуется",
            definition = "To do more than people expect from you.",
            definitionNative = "Приложить особые усилия там, где хватило бы и обычных.",
            example = "The hotel staff go the extra mile: they even baked my son a birthday cake.",
            exampleNative = "Сотрудники отеля go the extra mile: они даже испекли моему сыну торт на день рождения.",
            pos = "phrase", semanticGroup = "idioms_l3_persistence", fillInBlankExclusions = listOf(40721L, 40723L, 40724L, 40725L),
            fillInBlankDistractors = listOf("cut corners", "pass the buck", "sit on the fence", "turn a blind eye", "throw in the towel", "make ends meet", "learn the ropes", "face the music", "cry wolf", "fall flat", "smell a rat", "drift apart", "jump the queue", "hit the roof", "bury the hatchet", "hit rock bottom", "beat around the bush", "miss the boat", "run late"),
            quizConflicts = listOf(40721L, 40723L)),

        WordEntity(id = 40723, setId = 407, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "against all odds", transliteration = "[əˈɡɛnst ɔl ɑdz]", translation = "вопреки всему",
            definition = "Despite very low chances of success or many serious obstacles.",
            definitionNative = "Несмотря на очень малые шансы на успех или множество серьёзных препятствий.",
            example = "Doctors said he'd never walk again, but against all odds he ran a marathon.",
            exampleNative = "Врачи говорили, что он больше никогда не будет ходить, но against all odds он пробежал марафон.",
            pos = "phrase", semanticGroup = "idioms_l3_persistence", fillInBlankExclusions = listOf(40721L, 40722L, 40724L, 40725L),
            fillInBlankDistractors = listOf("in the nick of time", "to make matters worse", "on second thoughts", "on thin ice", "between a rock and a hard place", "in vain", "for the time being", "in other words", "by word of mouth", "under the weather", "by the book", "in the same boat", "at first sight", "in cold blood", "on the tip of his tongue", "as a rule", "for instance", "over the counter", "out of order"),
            quizConflicts = listOf(40722L, 40715L, 40725L)),

        WordEntity(id = 40724, setId = 407, languagePair = "en-ru", rarity = "RARE",
            original = "dig your heels in", transliteration = "[dɪɡ jər hilz ɪn]", translation = "упереться, стоять на своём",
            definition = "To refuse firmly to change your mind or do what others want.",
            definitionNative = "Наотрез отказаться уступать, как бы тебя ни уговаривали.",
            example = "If they push you to sign, dig your heels in and keep saying no.",
            exampleNative = "Если на тебя давят, чтобы ты подписал, dig your heels in и продолжай говорить «нет».",
            pos = "phrase", semanticGroup = "idioms_l3_persistence", fillInBlankExclusions = listOf(40721L, 40722L, 40723L, 40725L),
            fillInBlankDistractors = listOf("throw in the towel", "jump on the bandwagon", "cut corners", "turn the corner", "foot the bill", "see eye to eye", "learn the ropes", "cry wolf", "go viral", "hit the jackpot", "paint the town red", "break the ice", "make ends meet", "drift apart", "miss the boat", "steal the show", "tie the knot", "hit it off", "climb the ladder", "jump the queue"),
            quizConflicts = listOf(40721L, 40725L)),

        WordEntity(id = 40725, setId = 407, languagePair = "en-ru", rarity = "RARE",
            original = "weather the storm", transliteration = "[ˈwɛðər ðə stɔrm]", translation = "выстоять, пережить бурю",
            definition = "To survive a difficult period without serious damage.",
            definitionNative = "Справиться с трудным периодом и не понести большого урона.",
            example = "Many shops closed in the crisis, but ours managed to weather the storm and stay open.",
            exampleNative = "Во время кризиса многие магазины закрылись, но нашему удалось weather the storm и остаться открытым.",
            pos = "phrase", semanticGroup = "idioms_l3_persistence", fillInBlankExclusions = listOf(40721L, 40722L, 40723L, 40724L),
            fillInBlankDistractors = listOf("throw in the towel", "hit rock bottom", "fall flat", "miss the boat", "face the music", "open a can of worms", "sit on the fence", "cry wolf", "bury the hatchet", "smell a rat", "drift apart", "spill the beans", "jump the queue", "see eye to eye", "beat around the bush", "tie the knot", "kick the bucket", "let the cat out of the bag", "hit the roof"),
            quizConflicts = listOf(40706L, 40708L, 40715L, 40721L, 40723L, 40724L)),
    )
}
