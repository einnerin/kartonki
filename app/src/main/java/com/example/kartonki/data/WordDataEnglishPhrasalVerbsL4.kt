package com.example.kartonki.data

import com.example.kartonki.data.db.entity.WordEntity
import com.example.kartonki.data.db.entity.WordSetEntity

/**
 * English vocabulary — Фразовые глаголы (L4, RARE+EPIC).
 *
 * Set 413: «Фразовые глаголы» — профессиональный уровень.
 *          Phrasal verbs уровня C1: продвинутый бизнес-регистр,
 *          сложные эмоциональные оттенки, тонкие действия в социальном
 *          контексте, преодоление препятствий и более книжные/высокие
 *          по регистру лексемы (touch upon, brood over, pore over).
 *          Продолжение L1 (set 410, A2-B1), L2 (set 411, B1-B2)
 *          и L3 (set 412, B2). На этом уровне у фразовых глаголов
 *          смысл не выводится из частей вообще: pencil in (= вписать
 *          предварительно), churn out (= штамповать массово),
 *          chance upon (= наткнуться случайно), set forth (= изложить).
 *
 * Phrasal verbs остаются отдельным классом от:
 *   • обычных verbs (run, eat, sleep — одно слово)
 *   • idioms (kill two birds with one stone — образное выражение)
 *
 * Распределение редкости: 8 RARE + 17 EPIC.
 * RARE — phrasal verbs C1, которые ещё встречаются в продвинутой
 * деловой и разговорной речи (chip in, pitch in, back down, drop off,
 * pull off, weigh in, square up, simmer down). EPIC — лексемы с узким
 * специализированным смыслом или высоким письменным регистром.
 *
 * ⚠️ Коллизии при подготовке (проверено grep'ом по `original = "..."`):
 *   все 25 phrasal verbs L4 свободны — пересечений с L1 (410), L2 (411),
 *   L3 (412), Batch'ами и прочими тематическими наборами не обнаружено.
 *
 * SemanticGroups (5 × 5):
 *   phrasal_l4_advanced_business   — pencil in, drum up, hash out, churn out, pull off
 *   phrasal_l4_complex_emotions    — well up, choke up, swing back, simmer down, pin away
 *   phrasal_l4_subtle_actions      — chip in, pitch in, weigh in, gloss over, square up
 *   phrasal_l4_obstacles           — back down, bow out, drop off, drift off, pass over
 *   phrasal_l4_high_register       — touch upon, brood over, pore over, chance upon, set forth
 *
 * Word IDs: setId × 100 + position (41301..41325).
 *
 * Все слова — pos = "phrase". fillInBlankExclusions пустые — заполнятся
 * через FILL_IN_BLANK pipeline централизованно после wave.
 */
object WordDataEnglishPhrasalVerbsL4 {

    val sets: List<WordSetEntity> = listOf(
        WordSetEntity(
            id = 413,
            languagePair = "en-ru",
            orderIndex = 413,
            name = "Фразовые глаголы",
            description = "Фразовые глаголы для продвинутого бизнеса, тонких эмоций, незаметных действий, преодоления препятствий и высокого регистра",
            topic = "Фразовые глаголы",
            level = 4,
        ),
    )

    val words: List<WordEntity> = listOf(

        // ╔══════════════════════════════════════════════════════════════════╗
        // ║ Set 413 — Фразовые глаголы: профессиональный (L4, RARE+EPIC)        ║
        // ╚══════════════════════════════════════════════════════════════════╝

        // ── phrasal_l4_advanced_business (5) ───────────────────────────────

        WordEntity(id = 41301, setId = 413, languagePair = "en-ru", rarity = "EPIC",
            original = "pencil in", transliteration = "[ˈpɛnsəl ɪn]", translation = "предварительно назначить, наметить",
            definition = "To arrange a meeting or event tentatively, knowing it might still change.",
            definitionNative = "Договориться о встрече или событии, понимая, что всё ещё может измениться.",
            example = "Let's pencil in the meeting for Friday — we can confirm it later.",
            exampleNative = "Давай pencil in встречу на пятницу — подтвердить её можно позже.",
            pos = "phrase", semanticGroup = "phrasal_l4_advanced_business", fillInBlankExclusions = listOf(41302L, 41303L, 41304L, 41305L, 41314L, 41320L, 41321L, 41322L, 41323L, 41324L),
            fillInBlankDistractors = listOf("hand in", "plug in", "run into", "turn on", "wake up", "try on", "throw away", "pick up", "pour out", "eat up", "wipe off", "zip up", "fill up", "tidy up", "switch off")),

        WordEntity(id = 41302, setId = 413, languagePair = "en-ru", rarity = "EPIC",
            original = "drum up", transliteration = "[drʌm ʌp]", translation = "привлечь (клиентов, поддержку)",
            definition = "To get support, interest or business through active effort.",
            definitionNative = "Вызвать интерес к своему делу — рекламой, звонками или уговорами.",
            example = "The café gave out free coffee to drum up new business.",
            exampleNative = "Кафе раздавало бесплатный кофе, чтобы drum up новых клиентов.",
            pos = "phrase", semanticGroup = "phrasal_l4_advanced_business", fillInBlankExclusions = listOf(41301L, 41303L, 41304L, 41305L, 41320L, 41324L),
            fillInBlankDistractors = listOf("call off", "pay back", "hand in", "turn off", "lock up", "cross out", "put on", "wipe up", "throw away", "plug in", "try on", "sweep up", "zip up", "chop up", "knock over"),
            quizConflicts = listOf(41311L)),

        WordEntity(id = 41303, setId = 413, languagePair = "en-ru", rarity = "EPIC",
            original = "hash out", transliteration = "[hæʃ aʊt]", translation = "детально обсудить, проработать",
            definition = "To discuss something thoroughly until you reach an agreement on the details.",
            definitionNative = "Долго спорить и говорить о мелочах, пока все не придут к общему решению.",
            example = "Both sides met again to hash out the details of the contract.",
            exampleNative = "Обе стороны снова встретились, чтобы hash out детали контракта.",
            pos = "phrase", semanticGroup = "phrasal_l4_advanced_business", fillInBlankExclusions = listOf(41301L, 41302L, 41304L, 41305L, 41314L, 41320L, 41321L, 41323L, 41325L),
            quizConflicts = listOf(41313L, 41323L, 41325L, 41321L),
            fillInBlankDistractors = listOf("cheer up", "switch off", "warm up", "pour out", "wake up", "plug in", "dress up", "zip up", "turn on", "eat up", "knock over", "queue for", "grow out of", "chop up", "hang up")),

        WordEntity(id = 41304, setId = 413, languagePair = "en-ru", rarity = "EPIC",
            original = "churn out", transliteration = "[tʃɜrn aʊt]", translation = "штамповать, выпускать потоком",
            definition = "To produce something in large amounts quickly, often without much care.",
            definitionNative = "Быстро производить что-то в большом количестве, часто без особой тщательности.",
            example = "The factory can churn out thousands of cheap T-shirts every day.",
            exampleNative = "Фабрика может churn out тысячи дешёвых футболок каждый день.",
            pos = "phrase", semanticGroup = "phrasal_l4_advanced_business", fillInBlankExclusions = listOf(41301L, 41302L, 41303L, 41305L, 41323L),
            fillInBlankDistractors = listOf("bring about", "call off", "switch off", "carry on", "play down", "get over", "run into", "log into", "look up to", "call back", "cheer up", "hand in", "ring up", "live up to", "sit through")),

        WordEntity(id = 41305, setId = 413, languagePair = "en-ru", rarity = "RARE",
            original = "pull off", transliteration = "[pʊl ɔf]", translation = "провернуть, успешно осуществить",
            definition = "To succeed at doing something difficult or unexpected.",
            definitionNative = "Справиться с тем, что казалось слишком трудным или почти невозможным.",
            example = "Nobody thought our tiny team could pull off such a big win.",
            exampleNative = "Никто не думал, что наша крошечная команда сможет pull off такую крупную победу.",
            pos = "phrase", semanticGroup = "phrasal_l4_advanced_business", fillInBlankExclusions = listOf(41301L, 41302L, 41303L, 41304L, 41314L, 41320L, 41323L, 41325L),
            fillInBlankDistractors = listOf("call off", "sign up for", "put out", "turn off", "hand in", "wipe off", "put on", "try on", "look after", "tidy up", "plug in", "log into", "switch on", "fill up", "take after")),

        // ── phrasal_l4_complex_emotions (5) ────────────────────────────────

        WordEntity(id = 41306, setId = 413, languagePair = "en-ru", rarity = "EPIC",
            original = "well up", transliteration = "[wɛl ʌp]", translation = "наворачиваться (о слезах), подкатывать",
            definition = "To start to rise inside you, as tears or strong feelings do.",
            definitionNative = "Подступать против воли, когда человек сильно растроган или расстроен.",
            example = "I felt tears well up in my eyes as she said goodbye.",
            exampleNative = "Я почувствовал, как слёзы well up у меня на глазах, когда она прощалась.",
            pos = "phrase", semanticGroup = "phrasal_l4_complex_emotions", fillInBlankExclusions = listOf(41307L, 41308L, 41309L, 41310L),
            fillInBlankDistractors = listOf("calm down", "speak up", "give in", "break in", "get up", "grow up", "sit down", "check in", "log in", "wake up", "show off", "stand up", "set off", "move in", "line up"),
            quizConflicts = listOf(41307L)),

        WordEntity(id = 41307, setId = 413, languagePair = "en-ru", rarity = "EPIC",
            original = "choke up", transliteration = "[tʃoʊk ʌp]", translation = "запинаться от подступивших слёз",
            definition = "To become unable to speak clearly because of strong emotion.",
            definitionNative = "Не суметь говорить внятно, когда переполняют сильные чувства.",
            example = "I always choke up and can't speak when I hear that sad song.",
            exampleNative = "Я всегда choke up и не могу говорить, когда слышу эту грустную песню.",
            pos = "phrase", semanticGroup = "phrasal_l4_complex_emotions", fillInBlankExclusions = listOf(41306L, 41308L, 41309L, 41310L, 41317L, 41319L),
            fillInBlankDistractors = listOf("catch up", "show up", "speed up", "turn back", "move in", "stay up", "grow up", "log out", "line up", "set off", "eat out", "wash up", "work out", "sign up", "drop by"),
            quizConflicts = listOf(41306L)),

        WordEntity(id = 41308, setId = 413, languagePair = "en-ru", rarity = "EPIC",
            original = "swing back", transliteration = "[swɪŋ bæk]", translation = "качнуться обратно, вернуться к прежнему",
            definition = "To return to an earlier state after a change, as opinions or moods do.",
            definitionNative = "Снова стать таким, как раньше, — о мнении, моде или настроении.",
            example = "Fashion may swing back to wide jeans after years of skinny ones.",
            exampleNative = "Мода может swing back к широким джинсам после многих лет узких.",
            pos = "phrase", semanticGroup = "phrasal_l4_complex_emotions", fillInBlankExclusions = listOf(41306L, 41307L, 41309L, 41310L),
            fillInBlankDistractors = listOf("call back", "write back", "sit back", "pay back", "talk back", "report back", "ring back", "hold back", "look up", "own up", "sign up", "stand up", "listen in", "get married", "kneel down"),
            quizConflicts = listOf(41309L)),

        WordEntity(id = 41309, setId = 413, languagePair = "en-ru", rarity = "RARE",
            original = "simmer down", transliteration = "[ˈsɪmər daʊn]", translation = "остыть, успокоиться",
            definition = "To gradually become calm again after being angry or excited.",
            definitionNative = "Перестать злиться или шуметь — не сразу, а понемногу.",
            example = "Give them a day, and their anger will simmer down.",
            exampleNative = "Дай им день, и их гнев simmer down.",
            pos = "phrase", semanticGroup = "phrasal_l4_complex_emotions", fillInBlankExclusions = listOf(41306L, 41307L, 41308L, 41310L, 41316L),
            fillInBlankDistractors = listOf("speak up", "show off", "lie down", "sit down", "fall asleep", "grow up", "log in", "check in", "get dressed", "move in", "set off", "line up", "stand up", "eat out", "sign up"),
            quizConflicts = listOf(41316L, 41308L, 41318L)),

        WordEntity(id = 41310, setId = 413, languagePair = "en-ru", rarity = "EPIC",
            original = "pine away", transliteration = "[paɪn əˈweɪ]", translation = "чахнуть от тоски, томиться",
            definition = "To slowly grow weak and sad because you miss someone very much.",
            definitionNative = "Медленно слабеть и терять интерес к жизни из-за горя или разлуки.",
            example = "The dog missed its owner so much that it began to pine away.",
            exampleNative = "Собака так скучала по хозяину, что начала pine away.",
            pos = "phrase", semanticGroup = "phrasal_l4_complex_emotions", fillInBlankExclusions = listOf(41306L, 41307L, 41308L, 41309L),
            quizConflicts = listOf(41322L, 41318L),
            fillInBlankDistractors = listOf("chat away", "speak up", "show off", "catch up", "join in", "turn up", "grow up", "check in", "log out", "move in", "wash up", "line up", "sign up", "tidy up", "drop by")),

        // ── phrasal_l4_subtle_actions (5) ──────────────────────────────────

        WordEntity(id = 41311, setId = 413, languagePair = "en-ru", rarity = "RARE",
            original = "chip in", transliteration = "[tʃɪp ɪn]", translation = "скинуться, внести лепту",
            definition = "To contribute money or effort along with others to a shared cause.",
            definitionNative = "Вместе с другими дать немного денег или помочь общему делу.",
            example = "If we all chip in ten pounds, we can afford the present.",
            exampleNative = "Если мы все chip in по десять фунтов, мы сможем позволить себе этот подарок.",
            pos = "phrase", semanticGroup = "phrasal_l4_subtle_actions", fillInBlankExclusions = listOf(41312L, 41313L, 41314L, 41315L),
            fillInBlankDistractors = listOf("call off", "look up to", "log into", "turn off", "lock up", "look after", "plug in", "tidy up", "wipe off", "switch on", "zip up", "chop up", "blow out", "cheer up", "ring up"),
            quizConflicts = listOf(41312L, 41313L, 41315L, 41302L)),

        WordEntity(id = 41312, setId = 413, languagePair = "en-ru", rarity = "RARE",
            original = "pitch in", transliteration = "[pɪtʃ ɪn]", translation = "подключиться (к общему делу)",
            definition = "To start helping with a task that other people are already doing.",
            definitionNative = "Начать помогать с работой, которую уже делают другие.",
            example = "If we all pitch in, the kitchen will be clean in no time.",
            exampleNative = "Если мы все pitch in, кухня в два счёта станет чистой.",
            pos = "phrase", semanticGroup = "phrasal_l4_subtle_actions", fillInBlankExclusions = listOf(41311L, 41313L, 41314L, 41315L),
            quizConflicts = listOf(41313L, 41311L),
            fillInBlankDistractors = listOf("give in", "sleep in", "check in", "log in", "fall asleep", "show off", "drop out", "get lost", "run away", "lie down", "fall out", "pass out", "doze off", "log out", "throw up")),

        WordEntity(id = 41313, setId = 413, languagePair = "en-ru", rarity = "RARE",
            original = "weigh in", transliteration = "[weɪ ɪn]", translation = "высказаться, вступить в разговор",
            definition = "To join a discussion by giving your opinion, especially with authority.",
            definitionNative = "Присоединиться к спору или обсуждению и сообщить, что думаешь.",
            example = "The director asked two experts to weigh in on the design.",
            exampleNative = "Директор попросил двух экспертов weigh in по поводу дизайна.",
            pos = "phrase", semanticGroup = "phrasal_l4_subtle_actions", fillInBlankExclusions = listOf(41311L, 41312L, 41314L, 41315L, 41316L),
            fillInBlankDistractors = listOf("move in", "log in", "sleep in", "break in", "show up", "drop out", "dress up", "eat out", "fall in", "check out", "run away", "lie down", "get dressed", "stand up", "doze off"),
            quizConflicts = listOf(41312L, 41321L, 41325L, 41303L, 41311L)),

        WordEntity(id = 41314, setId = 413, languagePair = "en-ru", rarity = "EPIC",
            original = "gloss over", transliteration = "[ɡlɔs ˈoʊvər]", translation = "замять, сгладить (неудобные факты)",
            definition = "To avoid talking about something unpleasant by mentioning it only briefly.",
            definitionNative = "Избежать обсуждения неприятной темы, упомянув её лишь мельком.",
            example = "Don't gloss over your mistakes — explain honestly what went wrong.",
            exampleNative = "Не gloss over свои ошибки — честно объясни, что пошло не так.",
            pos = "phrase", semanticGroup = "phrasal_l4_subtle_actions", fillInBlankExclusions = listOf(41303L, 41311L, 41312L, 41313L, 41315L, 41320L, 41321L, 41322L, 41323L, 41325L),
            fillInBlankDistractors = listOf("hand out", "look after", "call off", "turn off", "lock up", "warm up", "put on", "try on", "switch on", "eat up", "queue for", "zip up", "fill up", "tidy up", "log into"),
            quizConflicts = listOf(41320L, 41321L)),

        WordEntity(id = 41315, setId = 413, languagePair = "en-ru", rarity = "RARE",
            original = "square up", transliteration = "[skwɛr ʌp]", translation = "рассчитаться, расплатиться",
            definition = "To pay someone the money you owe them.",
            definitionNative = "Вернуть кому-то деньги — например, свою часть за общий ужин.",
            example = "I owe you for dinner, so I'll square up with you tomorrow.",
            exampleNative = "Я должен тебе за ужин, так что завтра я square up с тобой.",
            pos = "phrase", semanticGroup = "phrasal_l4_subtle_actions", fillInBlankExclusions = listOf(41311L, 41312L, 41313L, 41314L),
            fillInBlankDistractors = listOf("give up", "slow down", "speak up", "break down", "calm down", "grow up", "hang up", "log out", "fall over", "pass out", "lie down", "doze off", "dress up", "dry off", "show off"),
            quizConflicts = listOf(41311L)),

        // ── phrasal_l4_obstacles (5) ───────────────────────────────────────

        WordEntity(id = 41316, setId = 413, languagePair = "en-ru", rarity = "RARE",
            original = "back down", transliteration = "[bæk daʊn]", translation = "отступить, уступить",
            definition = "To stop demanding or insisting on something during an argument or conflict.",
            definitionNative = "Перестать настаивать на чём-то в споре или конфликте.",
            example = "Neither side will back down, so the argument may last for weeks.",
            exampleNative = "Ни одна сторона не back down, так что спор может длиться неделями.",
            pos = "phrase", semanticGroup = "phrasal_l4_obstacles", fillInBlankExclusions = listOf(41309L, 41311L, 41312L, 41313L, 41315L, 41317L, 41318L, 41319L, 41320L),
            quizConflicts = listOf(41317L, 41309L),
            fillInBlankDistractors = listOf("set off", "move in", "pass out", "check in", "log in", "dress up", "eat out", "wash up", "drop by", "get dressed", "stay up", "fall asleep", "doze off", "line up", "log out")),

        WordEntity(id = 41317, setId = 413, languagePair = "en-ru", rarity = "EPIC",
            original = "bow out", transliteration = "[baʊ aʊt]", translation = "откланяться, достойно уйти",
            definition = "To stop taking part in something, often gracefully or with dignity.",
            definitionNative = "Перестать участвовать в чём-то — без обид и скандала, в подходящий момент.",
            example = "After thirty years on stage, the singer will bow out with one last concert.",
            exampleNative = "После тридцати лет на сцене певец bow out, дав один последний концерт.",
            pos = "phrase", semanticGroup = "phrasal_l4_obstacles", fillInBlankExclusions = listOf(41316L, 41318L, 41319L, 41320L),
            quizConflicts = listOf(41316L),
            fillInBlankDistractors = listOf("log out", "eat out", "turn up", "line up", "pull over", "check in", "grow up", "fall over", "hang up", "doze off", "wash up", "throw up", "dry off", "sleep in", "wake up")),

        WordEntity(id = 41318, setId = 413, languagePair = "en-ru", rarity = "RARE",
            original = "drop off", transliteration = "[drɑp ɔf]", translation = "снижаться, ослабевать",
            definition = "To become less in number, level or intensity over a period of time.",
            definitionNative = "Уменьшаться по количеству, уровню или силе со временем.",
            example = "Ice cream sales usually drop off sharply when winter comes.",
            exampleNative = "Продажи мороженого обычно резко drop off, когда приходит зима.",
            pos = "phrase", semanticGroup = "phrasal_l4_obstacles", fillInBlankExclusions = listOf(41308L, 41309L, 41316L, 41317L, 41319L, 41320L),
            fillInBlankDistractors = listOf("doze off", "set off", "show off", "break in", "lie down", "run away", "sit down", "log out", "check in", "stand up", "speak up", "get dressed", "line up", "eat out", "dress up"),
            quizConflicts = listOf(41309L, 41310L, 41319L)),

        WordEntity(id = 41319, setId = 413, languagePair = "en-ru", rarity = "EPIC",
            original = "drift off", transliteration = "[drɪft ɔf]", translation = "задремать",
            definition = "To gradually fall asleep, especially without intending to.",
            definitionNative = "Незаметно для себя погрузиться в сон — например, под скучную лекцию.",
            example = "The film was so dull that I began to drift off.",
            exampleNative = "Фильм был таким скучным, что я начал drift off.",
            pos = "phrase", semanticGroup = "phrasal_l4_obstacles", fillInBlankExclusions = listOf(41316L, 41317L, 41318L, 41320L),
            fillInBlankDistractors = listOf("show off", "speed up", "stand out", "turn up", "warm up", "catch up", "line up", "wash up", "log in", "sign up", "eat out", "move in", "hurry up", "join in", "own up"),
            quizConflicts = listOf(41318L)),

        WordEntity(id = 41320, setId = 413, languagePair = "en-ru", rarity = "EPIC",
            original = "pass over", transliteration = "[pæs ˈoʊvər]", translation = "обойти (при повышении)",
            definition = "To ignore someone for a promotion or chance and choose another person instead.",
            definitionNative = "Не дать человеку заслуженную должность и выбрать другого.",
            example = "It's unfair to pass over your best worker and promote a beginner instead.",
            exampleNative = "Несправедливо pass over лучшего работника и вместо него повысить новичка.",
            pos = "phrase", semanticGroup = "phrasal_l4_obstacles", fillInBlankExclusions = listOf(41301L, 41316L, 41317L, 41318L, 41319L),
            fillInBlankDistractors = listOf("look up to", "catch up with", "turn into", "cheer up", "run out of", "dress up", "plug in", "hang up", "put on", "log into", "fill up", "switch on", "ring up", "wake up", "tidy up"),
            quizConflicts = listOf(41314L)),

        // ── phrasal_l4_high_register (5) ───────────────────────────────────

        WordEntity(id = 41321, setId = 413, languagePair = "en-ru", rarity = "EPIC",
            original = "touch upon", transliteration = "[tʌtʃ əˈpɑn]", translation = "затронуть, коснуться",
            definition = "To briefly mention or refer to a subject in writing or in speech.",
            definitionNative = "Сказать о чём-то пару слов, не вдаваясь в подробности.",
            example = "We only have time to touch upon this topic, not discuss it fully.",
            exampleNative = "У нас есть время лишь touch upon эту тему, а не обсудить её полностью.",
            pos = "phrase", semanticGroup = "phrasal_l4_high_register", fillInBlankExclusions = listOf(41303L, 41314L, 41320L, 41322L, 41323L, 41324L, 41325L),
            fillInBlankDistractors = listOf("depend upon", "look upon", "call upon", "rely upon", "stumble upon", "run into", "switch off", "put on", "wait for", "wake up", "hang up", "queue for", "get off", "look after", "tidy up"),
            quizConflicts = listOf(41313L, 41314L, 41325L, 41303L)),

        WordEntity(id = 41322, setId = 413, languagePair = "en-ru", rarity = "EPIC",
            original = "brood over", transliteration = "[brud ˈoʊvər]", translation = "мрачно размышлять, терзаться",
            definition = "To think anxiously or unhappily about something for a long time.",
            definitionNative = "Долго прокручивать в голове плохое — обиду, неудачу или ошибку.",
            example = "Don't brood over one bad exam — you'll pass next time.",
            exampleNative = "Не brood over одним плохим экзаменом — в следующий раз сдашь.",
            pos = "phrase", semanticGroup = "phrasal_l4_high_register", fillInBlankExclusions = listOf(41303L, 41314L, 41320L, 41321L, 41323L, 41324L, 41325L),
            fillInBlankDistractors = listOf("hand over", "run over", "knock over", "lean over", "jump over", "climb over", "paint over", "fly over", "hang up", "queue for", "try on", "wake up", "tidy up", "turn on", "zip up"),
            quizConflicts = listOf(41323L, 41310L)),

        WordEntity(id = 41323, setId = 413, languagePair = "en-ru", rarity = "EPIC",
            original = "pore over", transliteration = "[pɔr ˈoʊvər]", translation = "корпеть над, штудировать",
            definition = "To study a text or document with great care and attention.",
            definitionNative = "Изучать текст или документ с большим вниманием и тщательностью.",
            example = "Historians often pore over old letters to learn how people lived.",
            exampleNative = "Историки часто pore over старыми письмами, чтобы узнать, как жили люди.",
            pos = "phrase", semanticGroup = "phrasal_l4_high_register", fillInBlankExclusions = listOf(41303L, 41314L, 41320L, 41321L, 41322L, 41324L, 41325L),
            quizConflicts = listOf(41322L, 41303L),
            fillInBlankDistractors = listOf("hand over", "trip over", "knock over", "jump over", "climb over", "hang up", "dress up", "queue for", "wipe off", "zip up", "blow out", "eat up", "shout over", "paint over", "fly over")),

        WordEntity(id = 41324, setId = 413, languagePair = "en-ru", rarity = "EPIC",
            original = "chance upon", transliteration = "[tʃæns əˈpɑn]", translation = "случайно наткнуться",
            definition = "To find or meet someone or something without planning to.",
            definitionNative = "Найти или встретить кого-то или что-то, совсем этого не ожидая.",
            example = "While cleaning the attic, you might chance upon a hidden treasure.",
            exampleNative = "Убираясь на чердаке, вы можете chance upon спрятанное сокровище.",
            pos = "phrase", semanticGroup = "phrasal_l4_high_register", fillInBlankExclusions = listOf(41314L, 41320L, 41321L, 41322L, 41323L, 41325L),
            fillInBlankDistractors = listOf("depend upon", "rely upon", "act upon", "call upon", "insist upon", "agree upon", "run out of", "look after", "try on", "hang up", "switch off", "log into", "queue for", "call off", "argue with")),

        WordEntity(id = 41325, setId = 413, languagePair = "en-ru", rarity = "EPIC",
            original = "set forth", transliteration = "[sɛt fɔrθ]", translation = "изложить, сформулировать",
            definition = "To present, explain or describe ideas formally, especially in writing.",
            definitionNative = "Ясно и по порядку описать идеи или правила — обычно в официальном тексте.",
            example = "In this essay, I will set forth my main arguments step by step.",
            exampleNative = "В этом эссе я шаг за шагом set forth свои главные аргументы.",
            pos = "phrase", semanticGroup = "phrasal_l4_high_register", fillInBlankExclusions = listOf(41303L, 41304L, 41314L, 41320L, 41321L, 41322L, 41323L, 41324L),
            fillInBlankDistractors = listOf("look after", "call off", "pay back", "turn off", "run into", "drop off", "plug in", "try on", "queue for", "put on", "zip up", "wash up", "eat up", "warm up", "lock up"),
            quizConflicts = listOf(41313L, 41321L, 41303L)),
    )
}
