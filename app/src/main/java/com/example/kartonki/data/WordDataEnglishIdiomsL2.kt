package com.example.kartonki.data

import com.example.kartonki.data.db.entity.WordEntity
import com.example.kartonki.data.db.entity.WordSetEntity

/**
 * English vocabulary — Идиомы и устойчивые выражения (L2, UNCOMMON+RARE).
 *
 * Set 406: «Идиомы и устойчивые выражения» — продвинутый уровень.
 *          Идиомы про работу/карьеру, отношения, решения, борьбу
 *          и успех/провал. Это второй сет темы (продолжение L1 set 405).
 *          Все 25 фраз — самостоятельные многословные единицы, смысл
 *          которых не складывается из значений отдельных слов.
 *
 * ⚠️ Идиомы по определению редко бывают COMMON по объективному CEFR.
 * На L2 темы COMMON-слов нет: 17 UNCOMMON (B1) + 8 RARE (B2). Это два
 * смежных уровня, правило разброса соблюдено.
 *
 * Дублей с set 405 (L1) и другими английскими сетами нет — проверено
 * grep'ом по `original = "..."` для всех 25 фраз. Базовая лексика
 * (climb, ladder, ropes, towel, viral и т.д.) живёт в других сетах
 * как отдельные слова — наши же фразы — это самостоятельные идиомы.
 *
 * Распределение редкости: 17 UNCOMMON (B1) + 8 RARE (B2).
 *
 * SemanticGroups (5 × 5):
 *   idioms_l2_work_career      — climb the ladder, learn the ropes,
 *                                burn the midnight oil, throw in the
 *                                towel, hit a glass ceiling
 *   idioms_l2_relationships    — see eye to eye, get along, hit it off,
 *                                drift apart, on thin ice
 *   idioms_l2_decisions        — a tough call, a fork in the road,
 *                                sleep on it, weigh the pros and cons,
 *                                in two minds
 *   idioms_l2_struggle         — face the music, take the bull by the
 *                                horns, swim against the tide, in the
 *                                same boat, hit rock bottom
 *   idioms_l2_success_failure  — fall flat, go viral, make ends meet,
 *                                turn the corner, raise the bar
 *
 * Word IDs: setId × 100 + position (40601..40625).
 *
 * Все слова — pos = "phrase". fillInBlankExclusions пустые — заполнятся
 * через FILL_IN_BLANK pipeline централизованно после wave.
 */
object WordDataEnglishIdiomsL2 {

    val sets: List<WordSetEntity> = listOf(
        WordSetEntity(
            id = 406,
            languagePair = "en-ru",
            orderIndex = 406,
            name = "Идиомы и устойчивые выражения",
            description = "Идиомы о работе, отношениях, решениях, борьбе и успехе",
            topic = "Идиомы и устойчивые выражения",
            level = 2,
        ),
    )

    val words: List<WordEntity> = listOf(

        // ╔══════════════════════════════════════════════════════════════════╗
        // ║ Set 406 — Идиомы: продвинутый уровень (L2, UNCOMMON+RARE)        ║
        // ╚══════════════════════════════════════════════════════════════════╝

        // ── idioms_l2_work_career (5) ─────────────────────────────────────

        WordEntity(id = 40601, setId = 406, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "climb the ladder", transliteration = "[klaɪm ðə ˈlædər]", translation = "продвигаться по карьерной лестнице",
            definition = "To move up step by step to better and better jobs.",
            definitionNative = "Постепенно расти по службе: из рядовых сотрудников — в начальники.",
            example = "He wants to climb the ladder at work: first team leader, then manager, then director.",
            exampleNative = "Он хочет climb the ladder на работе: сначала руководитель группы, потом менеджер, потом директор.",
            pos = "phrase", semanticGroup = "idioms_l2_work_career", fillInBlankExclusions = listOf(40602L, 40603L, 40604L, 40605L, 40614L, 40617L, 40624L, 40625L),
            fillInBlankDistractors = listOf("throw in the towel", "call in sick", "hit rock bottom", "fall flat", "turn a blind eye", "waste his time", "drift apart", "break the ice", "lose his temper", "cry wolf", "bury the hatchet", "kill time", "spill the beans", "take a nap", "play the fool", "catch a cold", "make a mess", "jump the queue"),
            quizConflicts = listOf(40624L, 40625L, 40602L, 40605L)),

        WordEntity(id = 40602, setId = 406, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "learn the ropes", transliteration = "[lɜrn ðə roʊps]", translation = "освоиться, войти в курс дела",
            definition = "To find out how to do a new job or activity.",
            definitionNative = "Понять, как всё устроено на новом месте и что от тебя требуется.",
            example = "He's new, so give him a few weeks to learn the ropes before he works alone.",
            exampleNative = "Он новенький: дай ему несколько недель, чтобы learn the ropes, прежде чем он начнёт работать один.",
            pos = "phrase", semanticGroup = "idioms_l2_work_career", fillInBlankExclusions = listOf(40601L, 40603L, 40604L, 40605L, 40606L, 40607L, 40614L, 40617L, 40624L, 40625L),
            fillInBlankDistractors = listOf("face the music", "throw in the towel", "jump the gun", "hit rock bottom", "rock the boat", "fall flat", "miss the boat", "drift apart", "go viral", "spill the beans", "cry wolf", "bury the hatchet", "lose his temper", "turn a blind eye", "let the cat out of the bag", "beat around the bush", "smell a rat", "get cold feet"),
            quizConflicts = listOf(40601L)),

        WordEntity(id = 40603, setId = 406, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "burn the midnight oil", transliteration = "[bɜrn ðə ˈmɪdnaɪt ɔɪl]", translation = "работать допоздна / засиживаться за работой",
            definition = "To work or study until very late, when others are asleep.",
            definitionNative = "Трудиться или учиться, когда все вокруг уже давно спят.",
            example = "My essay is due at 8 a.m., so I'll burn the midnight oil and sleep tomorrow.",
            exampleNative = "Сдавать эссе в восемь утра, так что я буду burn the midnight oil, а посплю завтра.",
            pos = "phrase", semanticGroup = "idioms_l2_work_career", fillInBlankExclusions = listOf(40601L, 40602L, 40604L, 40605L, 40614L, 40617L, 40625L),
            fillInBlankDistractors = listOf("learn the ropes", "climb the ladder", "make ends meet", "raise the bar", "turn the corner", "meet my match", "jump on the bandwagon", "bury the hatchet", "break the ice", "spill the beans", "cry wolf", "fall flat", "drift apart", "go viral", "let the cat out of the bag", "see eye to eye", "hit the roof", "steal the show", "rock the boat", "smell a rat")),

        WordEntity(id = 40604, setId = 406, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "throw in the towel", transliteration = "[θroʊ ɪn ðə ˈtaʊəl]", translation = "сдаться, признать поражение",
            definition = "To give up trying because the task is too difficult.",
            definitionNative = "Бросить дело, потому что оно оказалось слишком трудным или безнадёжным.",
            example = "The puzzle was too hard, so I decided to throw in the towel and stop trying.",
            exampleNative = "Головоломка была слишком сложной, поэтому я решил throw in the towel и больше не пытаться.",
            pos = "phrase", semanticGroup = "idioms_l2_work_career", fillInBlankExclusions = listOf(40601L, 40602L, 40603L, 40605L, 40613L, 40614L, 40616L, 40617L, 40618L, 40623L, 40624L, 40625L),
            fillInBlankDistractors = listOf("raise the bar", "hit the jackpot", "learn the ropes", "climb the ladder", "make ends meet", "steal the show", "see eye to eye", "go viral", "break the ice", "bury the hatchet", "paint the town red", "drift apart", "spill the beans", "tie the knot", "cry wolf", "jump on the bandwagon", "foot the bill", "smell a rat"),
            quizConflicts = listOf(40620L, 40621L, 40605L)),

        WordEntity(id = 40605, setId = 406, languagePair = "en-ru", rarity = "RARE",
            original = "hit a glass ceiling", transliteration = "[hɪt ə ɡlæs ˈsilɪŋ]", translation = "упереться в «стеклянный потолок» (в карьере)",
            definition = "To stop being promoted because of an unfair limit that nobody talks about.",
            definitionNative = "Перестать расти по службе из-за скрытых предрассудков, хотя работаешь не хуже других.",
            example = "Women in that firm often hit a glass ceiling and are never made directors.",
            exampleNative = "Женщины в той фирме часто hit a glass ceiling, и директорами их никогда не назначают.",
            pos = "phrase", semanticGroup = "idioms_l2_work_career", fillInBlankExclusions = listOf(40601L, 40602L, 40603L, 40604L, 40606L, 40607L, 40608L, 40609L, 40614L, 40616L, 40617L, 40618L, 40620L, 40621L, 40623L, 40624L, 40625L),
            fillInBlankDistractors = listOf("hit the jackpot", "get the green light", "steal the show", "make a splash", "have a field day", "turn the corner", "hit the sack", "go viral", "drift apart", "spill the beans", "break the ice", "tie the knot", "paint the town red", "bury the hatchet", "see the sights", "smell a rat", "sleep like a log", "catch a cold", "jump the queue"),
            quizConflicts = listOf(40601L, 40604L)),

        // ── idioms_l2_relationships (5) ───────────────────────────────────

        WordEntity(id = 40606, setId = 406, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "see eye to eye", transliteration = "[si aɪ tu aɪ]", translation = "сходиться во мнениях, понимать друг друга",
            definition = "To agree with someone and share the same view.",
            definitionNative = "Соглашаться с кем-то и иметь общую точку зрения.",
            example = "My brother and I rarely see eye to eye: he loves every idea I hate.",
            exampleNative = "Мы с братом редко see eye to eye: он обожает каждую идею, которую я терпеть не могу.",
            pos = "phrase", semanticGroup = "idioms_l2_relationships", fillInBlankExclusions = listOf(40604L, 40607L, 40608L, 40609L, 40610L, 40614L, 40617L, 40618L),
            fillInBlankDistractors = listOf("tie the knot", "face the music", "break a leg", "fall flat", "call it a day", "sleep on it", "make ends meet", "burn the midnight oil", "go viral", "sleep like a log", "learn the ropes", "eat out", "cut corners", "kill time", "hit the sack", "catch a cold", "miss the boat", "tighten our belts", "foot the bill", "paint the town red"),
            quizConflicts = listOf(40608L, 40607L)),

        WordEntity(id = 40607, setId = 406, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "get along", transliteration = "[ɡɛt əˈlɔŋ]", translation = "ладить (с кем-то)",
            definition = "To have a friendly relationship and not argue.",
            definitionNative = "Жить дружно и не ссориться.",
            example = "Our cat and dog get along: they play together and never fight.",
            exampleNative = "Наши кошка и собака get along: они играют вместе и никогда не дерутся.",
            pos = "phrase", semanticGroup = "idioms_l2_relationships", fillInBlankExclusions = listOf(40606L, 40608L, 40609L, 40610L, 40616L),
            fillInBlankDistractors = listOf("drift apart", "fall out", "split up", "break up", "stay away", "run away", "move out", "show off", "run out", "pass away", "give up", "get lost", "wake up", "fall ill", "fall flat", "speak up", "dress up", "throw in the towel"),
            quizConflicts = listOf(40608L, 40606L)),

        WordEntity(id = 40608, setId = 406, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "hit it off", transliteration = "[hɪt ɪt ɔf]", translation = "сразу поладить, найти общий язык",
            definition = "To like each other and become friends as soon as you meet.",
            definitionNative = "Стать друзьями чуть ли не с первой встречи.",
            example = "We hit it off the moment we met and have been best friends ever since.",
            exampleNative = "Мы hit it off, едва познакомившись, и с тех пор мы лучшие друзья.",
            pos = "phrase", semanticGroup = "idioms_l2_relationships", fillInBlankExclusions = listOf(40606L, 40607L, 40609L, 40610L),
            fillInBlankDistractors = listOf("fell out", "broke up", "lost touch", "drifted apart", "split up", "hit the roof", "lost our tempers", "got lost", "fell asleep", "threw in the towel", "came last", "ran late", "jumped the queue", "cried wolf", "missed the boat", "fell flat", "burned the midnight oil", "cut corners"),
            quizConflicts = listOf(40606L, 40607L)),

        WordEntity(id = 40609, setId = 406, languagePair = "en-ru", rarity = "RARE",
            original = "drift apart", transliteration = "[drɪft əˈpɑrt]", translation = "отдалиться друг от друга",
            definition = "To slowly become less close to someone over time.",
            definitionNative = "Постепенно перестать быть близкими: созваниваться и видеться всё реже.",
            example = "After school, the old friends slowly began to drift apart and stopped calling each other.",
            exampleNative = "После школы старые друзья стали постепенно drift apart и перестали друг другу звонить.",
            pos = "phrase", semanticGroup = "idioms_l2_relationships", fillInBlankExclusions = listOf(40601L, 40602L, 40603L, 40604L, 40606L, 40607L, 40608L, 40610L, 40614L, 40616L, 40617L, 40618L, 40622L, 40623L, 40624L, 40625L),
            fillInBlankDistractors = listOf("see eye to eye", "hit it off", "get along", "tie the knot", "break the ice", "join forces", "bury the hatchet", "raise the bar", "foot the bill", "learn the ropes", "go viral", "make ends meet", "steal the show", "cry wolf", "sleep on it", "catch up", "cut corners", "smell a rat")),

        WordEntity(id = 40610, setId = 406, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "on thin ice", transliteration = "[ɑn θɪn aɪs]", translation = "в шатком положении",
            definition = "In a risky situation where one more mistake means trouble.",
            definitionNative = "Когда ещё одна ошибка — и неприятностей не избежать.",
            example = "After two warnings, he's on thin ice: one more mistake and he'll lose his job.",
            exampleNative = "После двух предупреждений он on thin ice: ещё одна ошибка — и он потеряет работу.",
            pos = "phrase", semanticGroup = "idioms_l2_relationships", fillInBlankExclusions = listOf(40606L, 40607L, 40608L, 40609L, 40615L, 40619L),
            fillInBlankDistractors = listOf("in good hands", "out of the woods", "on the same page", "in two minds", "on a roll", "on the mend", "under the weather", "over the moon", "on cloud nine", "in high spirits", "in full swing", "up to date", "in seventh heaven", "as fit as a fiddle", "on top of the world", "in great demand", "in the pink", "in love"),
            quizConflicts = listOf(40619L, 40620L, 40615L)),

        // ── idioms_l2_decisions (5) ───────────────────────────────────────

        WordEntity(id = 40611, setId = 406, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "a tough call", transliteration = "[ə tʌf kɔl]", translation = "трудное решение",
            definition = "A choice that is hard to make.",
            definitionNative = "Когда нужно выбрать, а варианты почти одинаково хороши или плохи.",
            example = "Both flats were lovely, so choosing one was a tough call.",
            exampleNative = "Обе квартиры были чудесные, так что выбрать одну из них оказалось a tough call.",
            pos = "phrase", semanticGroup = "idioms_l2_decisions", fillInBlankExclusions = listOf(40612L, 40613L, 40614L, 40615L),
            fillInBlankDistractors = listOf("a false alarm", "a wild goose chase", "a white lie", "a soft spot", "a rule of thumb", "a slip of the tongue", "a carbon copy", "a sore loser", "an early bird", "a couch potato", "a cold fish", "a night owl", "a big mouth", "a white elephant", "a cash cow", "a household name", "a black sheep", "a dark horse"),
            quizConflicts = listOf(40612L, 40613L, 40614L, 40615L)),

        WordEntity(id = 40612, setId = 406, languagePair = "en-ru", rarity = "RARE",
            original = "a fork in the road", transliteration = "[ə fɔrk ɪn ðə roʊd]", translation = "перепутье, жизненная развилка",
            definition = "A point where you must choose between two very different futures.",
            definitionNative = "Момент, когда нужно решить, каким из двух направлений идти дальше.",
            example = "Leaving school is a fork in the road: do you study more or find a job?",
            exampleNative = "Окончание школы — это a fork in the road: учиться дальше или искать работу?",
            pos = "phrase", semanticGroup = "idioms_l2_decisions", fillInBlankExclusions = listOf(40611L, 40613L, 40614L, 40615L),
            fillInBlankDistractors = listOf("a slap in the face", "a drop in the ocean", "a wild goose chase", "a storm in a teacup", "a needle in a haystack", "a false alarm", "a red herring", "a slip of the tongue", "a white lie", "a bird in the hand", "a fish out of water", "a thorn in the side", "a skeleton in the cupboard", "a night owl", "a taste of your own medicine", "a household name", "a couch potato"),
            quizConflicts = listOf(40611L, 40614L, 40615L)),

        WordEntity(id = 40613, setId = 406, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "sleep on it", transliteration = "[slip ɑn ɪt]", translation = "переспать с этой мыслью / подумать до утра",
            definition = "To wait until the next day before making a decision.",
            definitionNative = "Не отвечать сразу, а дать себе время до завтра.",
            example = "Don't decide right now: sleep on it and tell me tomorrow.",
            exampleNative = "Не решай прямо сейчас: sleep on it и скажи мне завтра.",
            pos = "phrase", semanticGroup = "idioms_l2_decisions", fillInBlankExclusions = listOf(40603L, 40611L, 40612L, 40614L, 40615L, 40617L),
            fillInBlankDistractors = listOf("jump the gun", "throw in the towel", "miss the boat", "cut corners", "break the ice", "learn the ropes", "see eye to eye", "drift apart", "spill the beans", "cry wolf", "go viral", "foot the bill", "paint the town red", "steal the show", "hit the jackpot", "pull my leg", "tie the knot", "make ends meet"),
            quizConflicts = listOf(40611L, 40614L, 40615L)),

        WordEntity(id = 40614, setId = 406, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "weigh the pros and cons", transliteration = "[weɪ ðə proʊz ənd kɑnz]", translation = "взвесить все «за» и «против»",
            definition = "To think carefully about the good and bad sides before you decide.",
            definitionNative = "Внимательно обдумать хорошие и плохие стороны, прежде чем решать.",
            example = "Before you buy a dog, weigh the pros and cons: it's fun, but also hard work.",
            exampleNative = "Прежде чем покупать собаку, weigh the pros and cons: это весело, но это и большой труд.",
            pos = "phrase", semanticGroup = "idioms_l2_decisions", fillInBlankExclusions = listOf(40611L, 40612L, 40613L, 40615L, 40624L),
            quizConflicts = listOf(40611L, 40612L, 40613L, 40615L),
            fillInBlankDistractors = listOf("beat around the bush", "miss the boat", "raise the bar", "turn the corner", "kill two birds with one stone", "cry over spilt milk", "climb the ladder", "burn the midnight oil", "spill the beans", "hit the jackpot", "bury the hatchet", "hit rock bottom", "paint the town red", "steal the show", "make ends meet", "let the cat out of the bag", "smell a rat", "jump the queue")),

        WordEntity(id = 40615, setId = 406, languagePair = "en-ru", rarity = "RARE",
            original = "in two minds", transliteration = "[ɪn tu maɪndz]", translation = "в нерешительности, в раздумьях",
            definition = "Unable to decide because part of you says yes and part says no.",
            definitionNative = "Когда никак не выберешь: хочется и согласиться, и отказаться.",
            example = "I'm in two minds: should I stay in London or move back home?",
            exampleNative = "Я in two minds: остаться в Лондоне или переехать обратно домой?",
            pos = "phrase", semanticGroup = "idioms_l2_decisions", fillInBlankExclusions = listOf(40611L, 40612L, 40613L, 40614L),
            fillInBlankDistractors = listOf("over the moon", "in good hands", "on a roll", "on the same page", "out of the woods", "under the weather", "on the mend", "up to date", "on cloud nine", "in full swing", "in seventh heaven", "on top of the world", "as fit as a fiddle", "in the pink", "as good as gold", "on time", "in luck", "as busy as a bee"),
            quizConflicts = listOf(40610L, 40611L, 40612L, 40613L, 40614L)),

        // ── idioms_l2_struggle (5) ────────────────────────────────────────

        WordEntity(id = 40616, setId = 406, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "face the music", transliteration = "[feɪs ðə ˈmjuzɪk]", translation = "ответить за свои поступки",
            definition = "To accept criticism or punishment for something you did.",
            definitionNative = "Принять критику или наказание за то, что натворил.",
            example = "He broke the window and ran away, but now he must face the music.",
            exampleNative = "Он разбил окно и убежал, но теперь он должен face the music.",
            pos = "phrase", semanticGroup = "idioms_l2_struggle", fillInBlankExclusions = listOf(40603L, 40604L, 40617L, 40618L, 40619L, 40620L),
            fillInBlankDistractors = listOf("steal the show", "raise the bar", "sleep on it", "break the ice", "learn the ropes", "climb the ladder", "make ends meet", "go viral", "tie the knot", "hit the jackpot", "paint the town red", "see eye to eye", "smell a rat", "drift apart", "jump on the bandwagon", "cry wolf", "hit it off", "kill time"),
            quizConflicts = listOf(40617L)),

        WordEntity(id = 40617, setId = 406, languagePair = "en-ru", rarity = "RARE",
            original = "take the bull by the horns", transliteration = "[teɪk ðə bʊl baɪ ðə hɔrnz]", translation = "взять быка за рога",
            definition = "To deal with a difficult situation directly and bravely.",
            definitionNative = "Смело, без колебаний приступить к трудной задаче.",
            example = "Stop avoiding the problem: take the bull by the horns and talk to your boss today.",
            exampleNative = "Хватит избегать проблемы: take the bull by the horns и поговори с начальником сегодня же.",
            pos = "phrase", semanticGroup = "idioms_l2_struggle", fillInBlankExclusions = listOf(40601L, 40602L, 40603L, 40613L, 40614L, 40616L, 40618L, 40619L, 40620L, 40624L),
            fillInBlankDistractors = listOf("throw in the towel", "beat around the bush", "bury your head in the sand", "turn a blind eye", "cut corners", "miss the boat", "hit rock bottom", "drift apart", "cry wolf", "go viral", "fall flat", "paint the town red", "make ends meet", "steal the show", "hit the sack", "let the grass grow under your feet", "kill time", "see eye to eye"),
            quizConflicts = listOf(40616L, 40618L, 40624L)),

        WordEntity(id = 40618, setId = 406, languagePair = "en-ru", rarity = "RARE",
            original = "swim against the tide", transliteration = "[swɪm əˈɡɛnst ðə taɪd]", translation = "идти против течения",
            definition = "To do something different from what most people are doing.",
            definitionNative = "Поступать не так, как большинство людей вокруг.",
            example = "All her friends chose medicine, but she decided to swim against the tide and study art.",
            exampleNative = "Все её подруги выбрали медицину, а она решила swim against the tide и изучать искусство.",
            pos = "phrase", semanticGroup = "idioms_l2_struggle", fillInBlankExclusions = listOf(40602L, 40603L, 40604L, 40605L, 40616L, 40617L, 40619L, 40620L, 40621L, 40623L),
            quizConflicts = listOf(40617L),
            fillInBlankDistractors = listOf("see eye to eye", "cut corners", "turn a blind eye", "hit rock bottom", "make ends meet", "beat around the bush", "miss the boat", "bury the hatchet", "spill the beans", "break the ice", "drift apart", "foot the bill", "cry wolf", "fall flat", "hit it off", "smell a rat", "let the cat out of the bag", "hit the roof")),

        WordEntity(id = 40619, setId = 406, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "in the same boat", transliteration = "[ɪn ðə seɪm boʊt]", translation = "в одной лодке, в одинаковом положении",
            definition = "Having the problems that the other people around you have too.",
            definitionNative = "Когда у тебя те же трудности, что и у других.",
            example = "We all lost our jobs last week, so we're in the same boat.",
            exampleNative = "На прошлой неделе мы все потеряли работу, так что мы in the same boat.",
            pos = "phrase", semanticGroup = "idioms_l2_struggle", fillInBlankExclusions = listOf(40610L, 40615L, 40616L, 40617L, 40618L, 40620L),
            fillInBlankDistractors = listOf("out of the woods", "in good hands", "on a roll", "on the mend", "in luck", "on top of the world", "over the moon", "on cloud nine", "in full swing", "in seventh heaven", "as fit as a fiddle", "up to date", "as good as gold", "in the pink", "on time", "in high demand", "in full bloom"),
            quizConflicts = listOf(40610L, 40620L, 40623L)),

        WordEntity(id = 40620, setId = 406, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "hit rock bottom", transliteration = "[hɪt rɑk ˈbɑtəm]", translation = "опуститься на самое дно",
            definition = "To reach the lowest, worst point in your life.",
            definitionNative = "Оказаться в худшей точке своей жизни, когда ниже падать некуда.",
            example = "He had lost his job, his home and his friends: he had hit rock bottom.",
            exampleNative = "Он потерял работу, дом и друзей: он hit rock bottom.",
            pos = "phrase", semanticGroup = "idioms_l2_struggle", fillInBlankExclusions = listOf(40605L, 40608L, 40616L, 40617L, 40618L, 40619L),
            fillInBlankDistractors = listOf("hit the jackpot", "turned the corner", "raised the bar", "climbed the ladder", "learned the ropes", "struck gold", "stolen the show", "gone viral", "broken the ice", "hit it off", "tied the knot", "painted the town red", "saved the day", "jumped the queue", "smelled a rat", "come first", "won the lottery", "caught a cold"),
            quizConflicts = listOf(40610L, 40619L, 40621L, 40623L, 40604L)),

        // ── idioms_l2_success_failure (5) ─────────────────────────────────

        WordEntity(id = 40621, setId = 406, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "fall flat", transliteration = "[fɔl flæt]", translation = "провалиться, не иметь успеха",
            definition = "To fail completely, especially when trying to entertain or impress.",
            definitionNative = "Совсем не сработать — особенно когда пытался развлечь или впечатлить.",
            example = "His jokes always fall flat: nobody laughs and everyone looks at the floor.",
            exampleNative = "Его шутки всегда fall flat: никто не смеётся, и все смотрят в пол.",
            pos = "phrase", semanticGroup = "idioms_l2_success_failure", fillInBlankExclusions = listOf(40620L, 40622L, 40623L, 40624L, 40625L),
            fillInBlankDistractors = listOf("steal the show", "go down well", "break the ice", "hit the mark", "raise the bar", "save the day", "do the trick", "go viral", "hit the jackpot", "strike gold", "make ends meet", "learn the ropes", "climb the ladder", "see eye to eye", "burn the midnight oil", "foot the bill", "cheer us up", "make my day"),
            quizConflicts = listOf(40620L, 40604L)),

        WordEntity(id = 40622, setId = 406, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "go viral", transliteration = "[ɡoʊ ˈvaɪrəl]", translation = "стать вирусным (о видео, посте)",
            definition = "To spread very quickly online and be seen by many people.",
            definitionNative = "Очень быстро разлететься по интернету и собрать миллионы просмотров.",
            example = "Funny cat videos often go viral: millions of people share them in one day.",
            exampleNative = "Смешные видео с котами часто go viral: за один день ими делятся миллионы людей.",
            pos = "phrase", semanticGroup = "idioms_l2_success_failure", fillInBlankExclusions = listOf(40621L, 40623L, 40624L, 40625L),
            fillInBlankDistractors = listOf("fall flat", "go missing", "go to waste", "go astray", "go blank", "go bankrupt", "go on strike", "drift apart", "cut corners", "hit rock bottom", "throw in the towel", "face the music", "go rusty", "go stale", "go bald", "learn the ropes", "make ends meet", "sleep like a log", "burn the midnight oil")),

        WordEntity(id = 40623, setId = 406, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "make ends meet", transliteration = "[meɪk ɛndz mit]", translation = "сводить концы с концами",
            definition = "To earn just enough money to pay for the things you need.",
            definitionNative = "Зарабатывать ровно столько, чтобы хватало на самое необходимое.",
            example = "With two children and one small salary, they can hardly make ends meet.",
            exampleNative = "С двумя детьми и одной маленькой зарплатой они едва могут make ends meet.",
            pos = "phrase", semanticGroup = "idioms_l2_success_failure", fillInBlankExclusions = listOf(40607L, 40621L, 40622L, 40624L, 40625L),
            fillInBlankDistractors = listOf("raise the bar", "face the music", "miss the boat", "learn the ropes", "jump on the bandwagon", "fall flat", "sleep on it", "go viral", "cry wolf", "smell a rat", "drift apart", "bury the hatchet", "break the ice", "spill the beans", "steal the show", "hit the roof", "jump the queue", "ring a bell", "beat around the bush"),
            quizConflicts = listOf(40619L, 40620L)),

        WordEntity(id = 40624, setId = 406, languagePair = "en-ru", rarity = "RARE",
            original = "turn the corner", transliteration = "[tɜrn ðə ˈkɔrnər]", translation = "пойти на поправку, преодолеть самое трудное",
            definition = "To pass the worst stage of a problem and start to improve.",
            definitionNative = "Оставить худшее позади: дальше дела становятся лучше.",
            example = "After months of losses, the shop is starting to turn the corner and make a profit.",
            exampleNative = "После месяцев убытков магазин начинает turn the corner и приносить прибыль.",
            pos = "phrase", semanticGroup = "idioms_l2_success_failure", fillInBlankExclusions = listOf(40614L, 40616L, 40617L, 40621L, 40622L, 40623L, 40625L),
            fillInBlankDistractors = listOf("throw in the towel", "hit rock bottom", "fall flat", "lose ground", "fall apart", "miss the boat", "face the music", "cry wolf", "drift apart", "see eye to eye", "bury the hatchet", "spill the beans", "sleep on it", "smell a rat", "jump the queue", "tie the knot", "beat around the bush", "hit the roof"),
            quizConflicts = listOf(40601L, 40617L)),

        WordEntity(id = 40625, setId = 406, languagePair = "en-ru", rarity = "RARE",
            original = "raise the bar", transliteration = "[reɪz ðə bɑr]", translation = "поднять планку",
            definition = "To set a higher standard that others now have to match.",
            definitionNative = "Задать более высокий стандарт, до которого другим теперь надо дотянуться.",
            example = "Last year's show was great, so now we must raise the bar and do even better.",
            exampleNative = "Прошлогоднее шоу было отличным, так что теперь мы должны raise the bar и выступить ещё лучше.",
            pos = "phrase", semanticGroup = "idioms_l2_success_failure", fillInBlankExclusions = listOf(40603L, 40614L, 40621L, 40622L, 40623L, 40624L),
            fillInBlankDistractors = listOf("throw in the towel", "fall flat", "hit rock bottom", "cut corners", "make ends meet", "face the music", "miss the boat", "drift apart", "sleep on it", "cry wolf", "bury the hatchet", "spill the beans", "smell a rat", "kill time", "beat around the bush", "jump the queue", "foot the bill", "turn a blind eye"),
            quizConflicts = listOf(40601L)),
    )
}
