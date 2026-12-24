package com.example.kartonki.data

import com.example.kartonki.data.db.entity.WordEntity
import com.example.kartonki.data.db.entity.WordSetEntity

/**
 * English vocabulary — Фразовые глаголы (L1, UNCOMMON+RARE).
 *
 * Set 410: «Фразовые глаголы» — основы.
 *          Базовые англоязычные phrasal verbs уровня A2-B1: фразовые
 *          лексемы вида «verb + particle», у которых смысл часто не
 *          складывается из значений отдельных слов. Это первый сет
 *          совершенно новой темы в репо — phrasal verbs как класс лексики
 *          никогда раньше не выделялись отдельным набором (в отличие от
 *          идиом в наборе 405-409 и обычных глаголов в Batch).
 *
 * Phrasal verbs — отдельный класс от:
 *   • обычных verbs (run, eat, sleep — одно слово)
 *   • idioms (kill two birds with one stone — образное выражение)
 * У phrasal verbs смысл «verb + particle» может быть как буквальным
 * (sit down, walk in), так и идиоматичным (give up = сдаваться).
 *
 * Распределение редкости: 17 UNCOMMON (A2-B1) + 8 RARE (B1).
 * Самые базовые буквальные движения/действия (sit down, get up,
 * turn on, pick up) — UNCOMMON; чуть менее частотные или с менее
 * очевидным смыслом (run into = случайно встретить, put off =
 * отложить, drop by = заглянуть) — RARE.
 *
 * ⚠️ Коллизии при подготовке (проверено grep'ом по `original = "..."`):
 *   • "wake up" — занят в WordDataEnglishBatch5 (id 25602).
 *     Заменён на "dress up" (нарядиться) — тоже daily routine.
 *   • "get dressed" — занят в WordDataEnglishBatch5 (id 25603) и это
 *     не phrasal verb, а passive participle. Заменён на "tidy up"
 *     (прибраться) — действие из бытовой рутины.
 *   • "get along" — занят в WordDataEnglishIdiomsL2 (id 40805).
 *     Заменён на "get together" (собраться вместе) — про отношения.
 *   • "break up" и "make up" — заняты в WordDataEnglish (id 3623, 3624).
 *     Не использовались, но проверены, чтобы не пытаться их брать.
 *
 * SemanticGroups (5 × 5):
 *   phrasal_l1_movement       — get up, sit down, come back, go away, walk in
 *   phrasal_l1_daily_routines — tidy up, dress up, turn on, turn off, switch off
 *   phrasal_l1_relationships  — get together, hang out, run into, drop by, catch up
 *   phrasal_l1_actions_simple — pick up, put on, put off, give up, look for
 *   phrasal_l1_communication  — call back, write down, find out, point out, fill in
 *
 * Word IDs: setId × 100 + position (41001..41025).
 *
 * Все слова — pos = "phrase". fillInBlankExclusions пустые — заполнятся
 * через FILL_IN_BLANK pipeline централизованно после wave.
 */
object WordDataEnglishPhrasalVerbsL1 {

    val sets: List<WordSetEntity> = listOf(
        WordSetEntity(
            id = 410,
            languagePair = "en-ru",
            orderIndex = 410,
            name = "Фразовые глаголы",
            description = "Базовые фразовые глаголы про движение, рутину, отношения, действия и общение",
            topic = "Фразовые глаголы",
            level = 1,
        ),
    )

    val words: List<WordEntity> = listOf(

        // ╔══════════════════════════════════════════════════════════════════╗
        // ║ Set 410 — Фразовые глаголы: основы (L1, UNCOMMON+RARE)              ║
        // ╚══════════════════════════════════════════════════════════════════╝

        // ── phrasal_l1_movement (5) ───────────────────────────────────────

        WordEntity(id = 41001, setId = 410, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "get up", transliteration = "[ɡɛt ʌp]", translation = "вставать",
            definition = "To rise from a bed, chair or the floor and start standing.",
            definitionNative = "Покинуть кровать или стул и оказаться на ногах.",
            example = "I usually get up at seven in the morning, have a shower and go to work.",
            exampleNative = "Я обычно get up в семь утра, принимаю душ и иду на работу.",
            pos = "phrase", semanticGroup = "phrasal_l1_movement", fillInBlankExclusions = listOf(41002L, 41003L, 41004L, 41005L, 41011L, 41012L, 41014L, 41021L),
            quizConflicts = listOf(41016L, 41002L),
            fillInBlankDistractors = listOf("sit down", "give up", "calm down", "break down", "run away", "grow up", "hang out", "slow down", "fall over", "look around", "move in", "fall down", "turn around", "call back", "lie down")),

        WordEntity(id = 41002, setId = 410, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "sit down", transliteration = "[sɪt daʊn]", translation = "садиться",
            definition = "To lower your body onto a chair, bench or sofa.",
            definitionNative = "Опуститься на стул, скамейку или диван.",
            example = "Please sit down on this chair and rest your legs.",
            exampleNative = "Пожалуйста, sit down на этот стул и дай ногам отдохнуть.",
            pos = "phrase", semanticGroup = "phrasal_l1_movement", fillInBlankExclusions = listOf(41001L, 41003L, 41004L, 41005L, 41014L, 41021L),
            fillInBlankDistractors = listOf("grow up", "wake up", "hurry up", "come back", "go away", "run away", "call back", "give up", "eat out", "show off", "work out", "move out", "break down", "check in", "drop by", "catch up", "log in"),
            quizConflicts = listOf(41001L)),

        WordEntity(id = 41003, setId = 410, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "come back", transliteration = "[kʌm bæk]", translation = "возвращаться",
            definition = "To return to a place where you were before.",
            definitionNative = "Снова оказаться в месте, откуда ушёл или уехал.",
            example = "She left her bag here, so she will come back for it tomorrow.",
            exampleNative = "Она оставила здесь свою сумку, поэтому завтра она come back за ней.",
            pos = "phrase", semanticGroup = "phrasal_l1_movement", fillInBlankExclusions = listOf(41001L, 41002L, 41004L, 41005L, 41021L),
            fillInBlankDistractors = listOf("get up", "sit down", "grow up", "wake up", "calm down", "fall asleep", "give up", "break down", "hang out", "dress up", "slow down", "lie down", "eat out", "tidy up", "cheer up", "get married", "show off"),
            quizConflicts = listOf(41004L, 41021L, 41014L)),

        WordEntity(id = 41004, setId = 410, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "go away", transliteration = "[ɡoʊ əˈweɪ]", translation = "уходить, уезжать",
            definition = "To leave a place or to leave someone alone.",
            definitionNative = "Покинуть место или оставить кого-то в покое.",
            example = "We don't want you here, so please go away!",
            exampleNative = "Мы не хотим тебя здесь видеть, поэтому, пожалуйста, go away!",
            pos = "phrase", semanticGroup = "phrasal_l1_movement", fillInBlankExclusions = listOf(41001L, 41002L, 41003L, 41005L, 41019L),
            fillInBlankDistractors = listOf("come in", "sit down", "come back", "stay here", "join us", "hang out", "move in", "get together", "drop by", "wake up", "lie down", "settle down", "cheer up", "dress up", "check in", "eat out", "tidy up", "fall asleep"),
            quizConflicts = listOf(41003L)),

        WordEntity(id = 41005, setId = 410, languagePair = "en-ru", rarity = "RARE",
            original = "walk in", transliteration = "[wɔk ɪn]", translation = "входить, заходить",
            definition = "To enter a room or building on foot, often without warning.",
            definitionNative = "Попасть в комнату или здание через дверь, часто без предупреждения.",
            example = "The door was open, so I decided to walk in and look around.",
            exampleNative = "Дверь была открыта, поэтому я решил walk in и осмотреться.",
            pos = "phrase", semanticGroup = "phrasal_l1_movement", fillInBlankExclusions = listOf(41001L, 41002L, 41003L, 41004L, 41014L),
            fillInBlankDistractors = listOf("fall asleep", "grow up", "wake up", "give up", "eat out", "call back", "show off", "get dressed", "catch up", "log in", "dress up", "settle down", "calm down", "get married", "cheer up", "work out", "move out", "sleep in"),
            quizConflicts = listOf(41014L)),

        // ── phrasal_l1_daily_routines (5) ─────────────────────────────────

        WordEntity(id = 41006, setId = 410, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "tidy up", transliteration = "[ˈtaɪdi ʌp]", translation = "прибираться",
            definition = "To make a room or place neat by putting things in order.",
            definitionNative = "Привести комнату или место в порядок, разложив вещи по местам.",
            example = "Your toys are all over the floor, so please tidy up your room.",
            exampleNative = "Твои игрушки разбросаны по всему полу, поэтому, пожалуйста, tidy up свою комнату.",
            pos = "phrase", semanticGroup = "phrasal_l1_daily_routines", fillInBlankExclusions = listOf(41007L, 41008L, 41009L, 41010L, 41016L),
            fillInBlankDistractors = listOf("turn on", "switch off", "put on", "look for", "call back", "write down", "take off", "try on", "fill in", "point out", "throw away", "get on", "ask for", "wait for", "turn down", "put off", "hand in"),
            quizConflicts = listOf(41016L)),

        WordEntity(id = 41007, setId = 410, languagePair = "en-ru", rarity = "RARE",
            original = "dress up", transliteration = "[drɛs ʌp]", translation = "наряжаться",
            definition = "To wear smart or special clothes for a party or other event.",
            definitionNative = "Одеться красиво — например, для праздника, театра или свадьбы.",
            example = "People usually dress up for weddings and wear their most elegant clothes.",
            exampleNative = "Люди обычно dress up на свадьбы и надевают свою самую элегантную одежду.",
            pos = "phrase", semanticGroup = "phrasal_l1_daily_routines", fillInBlankExclusions = listOf(41002L, 41003L, 41006L, 41008L, 41009L, 41010L, 41011L, 41014L),
            fillInBlankDistractors = listOf("calm down", "give up", "wake up", "call back", "break down", "fall over", "hang out", "grow up", "eat out", "run away", "fall asleep", "slow down", "sit down", "lie down", "log in", "hurry up", "get lost"),
            quizConflicts = listOf(41017L)),

        WordEntity(id = 41008, setId = 410, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "turn on", transliteration = "[tɜrn ɑn]", translation = "включать",
            definition = "To make a machine or light start working, often by pressing a button.",
            definitionNative = "Сделать так, чтобы прибор заработал или лампа загорелась.",
            example = "It's dark in here — please turn on the light.",
            exampleNative = "Здесь темно — пожалуйста, turn on свет.",
            pos = "phrase", semanticGroup = "phrasal_l1_daily_routines", fillInBlankExclusions = listOf(41006L, 41007L, 41009L, 41010L, 41017L),
            fillInBlankDistractors = listOf("turn off", "switch off", "turn down", "put off", "pick up", "fill in", "write down", "call back", "try on", "take off", "tidy up", "give up", "hand in", "run into", "throw away", "put away", "look after"),
            quizConflicts = listOf(41017L)),

        WordEntity(id = 41009, setId = 410, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "turn off", transliteration = "[tɜrn ɔf]", translation = "выключать",
            definition = "To make a machine or light stop working, often by pressing a button.",
            definitionNative = "Сделать так, чтобы прибор перестал работать или лампа погасла.",
            example = "Please turn off the TV — it's too loud and I can't sleep.",
            exampleNative = "Пожалуйста, turn off телевизор — он слишком громкий, и я не могу уснуть.",
            pos = "phrase", semanticGroup = "phrasal_l1_daily_routines", fillInBlankExclusions = listOf(41006L, 41007L, 41008L, 41010L),
            fillInBlankDistractors = listOf("turn on", "switch on", "turn up", "tidy up", "fill in", "look for", "write down", "call back", "hand in", "try on", "pick up", "run into", "put on", "give up", "look after", "wait for", "eat up", "hand out"),
            quizConflicts = listOf(41010L)),

        WordEntity(id = 41010, setId = 410, languagePair = "en-ru", rarity = "RARE",
            original = "switch off", transliteration = "[swɪʧ ɔf]", translation = "выключать, отключать",
            definition = "To make a device stop using power, for example by pressing a button.",
            definitionNative = "Сделать так, чтобы прибор перестал потреблять ток.",
            example = "Please switch off your phone — the film is about to start.",
            exampleNative = "Пожалуйста, switch off свой телефон — фильм вот-вот начнётся.",
            pos = "phrase", semanticGroup = "phrasal_l1_daily_routines", fillInBlankExclusions = listOf(41006L, 41007L, 41008L, 41009L),
            fillInBlankDistractors = listOf("turn on", "turn up", "switch on", "fill in", "write down", "tidy up", "try on", "put on", "run into", "eat up", "cut up", "pay for", "get on", "warm up", "wait for", "look up"),
            quizConflicts = listOf(41009L)),

        // ── phrasal_l1_relationships (5) ──────────────────────────────────

        WordEntity(id = 41011, setId = 410, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "get together", transliteration = "[ɡɛt təˈɡɛðər]", translation = "собраться вместе",
            definition = "To meet with friends or relatives and spend time with them.",
            definitionNative = "Встретиться с друзьями или семьёй, чтобы дружески провести время.",
            example = "Our whole family will get together at Grandma's house for New Year.",
            exampleNative = "Вся наша семья get together в доме бабушки на Новый год.",
            pos = "phrase", semanticGroup = "phrasal_l1_relationships", fillInBlankExclusions = listOf(41002L, 41007L, 41012L, 41013L, 41014L, 41015L),
            fillInBlankDistractors = listOf("break down", "run out", "grow up", "give up", "sign up", "fall over", "turn back", "get lost", "calm down", "slow down", "call back", "log in", "speak up", "drop out", "run away", "work out", "go away", "stand up"),
            quizConflicts = listOf(41012L, 41013L, 41015L)),

        WordEntity(id = 41012, setId = 410, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "hang out", transliteration = "[hæŋ aʊt]", translation = "тусоваться",
            definition = "To spend free time together in a relaxed way.",
            definitionNative = "Проводить свободное время вместе в расслабленной обстановке.",
            example = "After school we usually hang out in the park and listen to music.",
            exampleNative = "После школы мы обычно hang out в парке и слушаем музыку.",
            pos = "phrase", semanticGroup = "phrasal_l1_relationships", fillInBlankExclusions = listOf(41011L, 41013L, 41014L, 41015L),
            fillInBlankDistractors = listOf("get up", "wake up", "break down", "give up", "grow up", "call back", "sign up", "fall out", "drop out", "fall over", "get dressed", "log in", "move in", "take off", "get married", "check in", "get lost", "give in"),
            quizConflicts = listOf(41011L, 41014L, 41015L)),

        WordEntity(id = 41013, setId = 410, languagePair = "en-ru", rarity = "RARE",
            original = "run into", transliteration = "[rʌn ˈɪntu]", translation = "случайно встретить",
            definition = "To meet someone by chance, without planning it.",
            definitionNative = "Неожиданно увидеть знакомого на улице или в магазине.",
            example = "I often run into old friends at the supermarket — it's always a nice surprise.",
            exampleNative = "Я часто run into старых друзей в супермаркете — это всегда приятный сюрприз.",
            pos = "phrase", semanticGroup = "phrasal_l1_relationships", fillInBlankExclusions = listOf(41011L, 41012L, 41014L, 41015L, 41016L, 41020L, 41024L),
            fillInBlankDistractors = listOf("look for", "wait for", "call back", "look after", "give up", "turn into", "put off", "break into", "pay for", "sort out", "turn off", "throw away", "try on", "put on", "write down", "hand in", "depend on"),
            quizConflicts = listOf(41016L, 41011L, 41014L)),

        WordEntity(id = 41014, setId = 410, languagePair = "en-ru", rarity = "RARE",
            original = "drop by", transliteration = "[drɑp baɪ]", translation = "заглянуть в гости, заскочить",
            definition = "To visit someone for a short time, usually without calling first.",
            definitionNative = "Зайти к кому-то ненадолго, обычно без предварительного звонка.",
            example = "We live nearby, so please drop by for a cup of tea anytime.",
            exampleNative = "Мы живём рядом, поэтому, пожалуйста, drop by на чашку чая в любое время.",
            pos = "phrase", semanticGroup = "phrasal_l1_relationships", fillInBlankExclusions = listOf(41003L, 41005L, 41011L, 41012L, 41013L, 41015L, 41021L),
            fillInBlankDistractors = listOf("give up", "grow up", "calm down", "break down", "wake up", "log in", "fall over", "lie down", "drop out", "hurry up", "slow down", "get up", "go away", "speak up", "show off", "tidy up", "get lost", "move out"),
            quizConflicts = listOf(41003L, 41005L, 41012L, 41013L, 41015L)),

        WordEntity(id = 41015, setId = 410, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "catch up", transliteration = "[kæʧ ʌp]", translation = "поболтать, обменяться новостями",
            definition = "To talk with someone you haven't seen for a while about recent news.",
            definitionNative = "Расспросить давнего друга о его жизни и рассказать о своей.",
            example = "We haven't seen each other for years, so let's catch up over lunch.",
            exampleNative = "Мы не виделись много лет, так что давай catch up за обедом.",
            pos = "phrase", semanticGroup = "phrasal_l1_relationships", fillInBlankExclusions = listOf(41011L, 41012L, 41013L, 41014L, 41016L, 41019L),
            fillInBlankDistractors = listOf("calm down", "wake up", "grow up", "give up", "fall asleep", "log in", "drop out", "break down", "run away", "slow down", "tidy up", "lie down", "get lost", "hurry up", "show off", "speak up", "fall over", "queue up"),
            quizConflicts = listOf(41011L, 41012L, 41014L)),

        // ── phrasal_l1_actions_simple (5) ─────────────────────────────────

        WordEntity(id = 41016, setId = 410, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "pick up", transliteration = "[pɪk ʌp]", translation = "поднимать, забирать",
            definition = "To lift something with your hand or to collect a person from a place.",
            definitionNative = "Взять что-то рукой с пола или заехать за человеком в условленное место.",
            example = "I have to pick up the children from school at three o'clock.",
            exampleNative = "Мне нужно pick up детей из школы в три часа.",
            pos = "phrase", semanticGroup = "phrasal_l1_actions_simple", fillInBlankExclusions = listOf(41007L, 41017L, 41018L, 41019L, 41020L),
            quizConflicts = listOf(41001L, 41013L, 41006L),
            fillInBlankDistractors = listOf("give up", "put on", "turn off", "turn on", "try on", "fill in", "write down", "put off", "look up", "throw away", "hand in", "switch off", "take off", "set up", "take up", "tidy up")),

        WordEntity(id = 41017, setId = 410, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "put on", transliteration = "[pʊt ɑn]", translation = "надевать",
            definition = "To cover part of your body with clothes, shoes or a hat.",
            definitionNative = "Закрыть тело курткой, голову — шапкой, а ноги — обувью.",
            example = "It's freezing outside, so please put on your warm coat.",
            exampleNative = "На улице мороз, поэтому, пожалуйста, put on своё тёплое пальто.",
            pos = "phrase", semanticGroup = "phrasal_l1_actions_simple", fillInBlankExclusions = listOf(41016L, 41018L, 41019L, 41020L),
            fillInBlankDistractors = listOf("take off", "turn on", "hang up", "throw away", "turn off", "put off", "give up", "fill in", "tidy up", "write down", "hand in", "look after", "call back", "put away", "wait for", "pay for", "switch off"),
            quizConflicts = listOf(41008L, 41007L)),

        WordEntity(id = 41018, setId = 410, languagePair = "en-ru", rarity = "RARE",
            original = "put off", transliteration = "[pʊt ɔf]", translation = "откладывать на потом",
            definition = "To move a planned action to a later time.",
            definitionNative = "Перенести запланированное действие на более поздний срок.",
            example = "It's raining hard, so we have to put off the picnic until Sunday.",
            exampleNative = "Идёт сильный дождь, поэтому нам придётся put off пикник до воскресенья.",
            pos = "phrase", semanticGroup = "phrasal_l1_actions_simple", fillInBlankExclusions = listOf(41016L, 41017L, 41019L, 41020L),
            quizConflicts = listOf(41019L),
            fillInBlankDistractors = listOf("look for", "put on", "turn off", "pick up", "run into", "fill in", "tidy up", "write down", "look after", "turn on", "take off", "try on", "throw away", "hand in", "get on", "switch off", "look up")),

        WordEntity(id = 41019, setId = 410, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "give up", translation = "сдаваться, бросать",
            transliteration = "[ɡɪv ʌp]",
            definition = "To stop trying to do something because it feels too hard.",
            definitionNative = "Прекратить попытки что-то делать, потому что это кажется слишком трудным.",
            example = "The test is hard, but don't give up — just try again.",
            exampleNative = "Тест трудный, но не надо give up — просто попробуй ещё раз.",
            pos = "phrase", semanticGroup = "phrasal_l1_actions_simple", fillInBlankExclusions = listOf(41002L, 41016L, 41017L, 41018L, 41020L),
            fillInBlankDistractors = listOf("wake up", "sit down", "get up", "tidy up", "call back", "hang out", "drop by", "log in", "dress up", "lie down", "move in", "eat out", "check in", "come in", "stand up", "get married", "set off", "turn around"),
            quizConflicts = listOf(41018L)),

        WordEntity(id = 41020, setId = 410, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "look for", transliteration = "[lʊk fɔr]", translation = "искать",
            definition = "To try to discover where a lost or needed person or thing is.",
            definitionNative = "Стараться найти нужного человека или нужный предмет.",
            example = "I need to look for my keys because I can't find them anywhere.",
            exampleNative = "Мне нужно look for свои ключи, потому что я нигде не могу их найти.",
            pos = "phrase", semanticGroup = "phrasal_l1_actions_simple", fillInBlankExclusions = listOf(41016L, 41017L, 41018L, 41019L),
            fillInBlankDistractors = listOf("put on", "turn off", "turn on", "fill in", "write down", "give up", "put off", "call back", "run into", "look after", "hand in", "pay for", "tidy up", "try on", "throw away", "listen to", "eat up"),
            quizConflicts = listOf(41023L)),

        // ── phrasal_l1_communication (5) ──────────────────────────────────

        WordEntity(id = 41021, setId = 410, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "call back", transliteration = "[kɔl bæk]", translation = "перезвонить",
            definition = "To phone someone again, for example because you missed them earlier.",
            definitionNative = "Снова набрать номер человека — например, после пропущенного вызова.",
            example = "I can't talk on the phone now — I'll call back in ten minutes.",
            exampleNative = "Я сейчас не могу говорить по телефону — я call back через десять минут.",
            pos = "phrase", semanticGroup = "phrasal_l1_communication", fillInBlankExclusions = listOf(41001L, 41002L, 41003L, 41005L, 41006L, 41007L, 41012L, 41014L, 41015L, 41019L, 41022L, 41023L, 41024L, 41025L),
            quizConflicts = listOf(41003L),
            fillInBlankDistractors = listOf("grow up", "fall over", "give up", "break down", "sign up", "wake up", "cheer up", "get lost", "drop out", "speak up", "show off", "fall out", "move out", "stand up", "tidy up", "lie down")),

        WordEntity(id = 41022, setId = 410, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "write down", transliteration = "[raɪt daʊn]", translation = "записывать",
            definition = "To put words or numbers on paper so you can remember them.",
            definitionNative = "Зафиксировать слова или числа на бумаге, чтобы запомнить.",
            example = "Please write down my phone number so that you don't forget it.",
            exampleNative = "Пожалуйста, write down мой номер телефона, чтобы не забыть его.",
            pos = "phrase", semanticGroup = "phrasal_l1_communication", fillInBlankExclusions = listOf(41014L, 41016L, 41020L, 41021L, 41023L, 41024L, 41025L),
            fillInBlankDistractors = listOf("put on", "turn off", "turn on", "give up", "throw away", "put off", "run into", "tidy up", "hand in", "try on", "switch off", "look after", "wait for", "take off", "get on", "pick up", "eat up", "turn down"),
            quizConflicts = listOf(41025L)),

        WordEntity(id = 41023, setId = 410, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "find out", transliteration = "[faɪnd aʊt]", translation = "узнавать, выяснять",
            definition = "To learn information that you didn't know before.",
            definitionNative = "Получить информацию, которая раньше была неизвестна.",
            example = "The police want to find out the truth about the accident.",
            exampleNative = "Полиция хочет find out правду об аварии.",
            pos = "phrase", semanticGroup = "phrasal_l1_communication", fillInBlankExclusions = listOf(41020L, 41021L, 41022L, 41024L, 41025L),
            fillInBlankDistractors = listOf("put off", "turn off", "look after", "give up", "put on", "hand in", "tidy up", "turn down", "pick up", "fill in", "run into", "try on", "throw away", "get on", "call off", "switch off", "take off", "eat up"),
            quizConflicts = listOf(41024L, 41020L)),

        WordEntity(id = 41024, setId = 410, languagePair = "en-ru", rarity = "RARE",
            original = "point out", transliteration = "[pɔɪnt aʊt]", translation = "указывать на что-то, обращать внимание",
            definition = "To tell someone about something they hadn't noticed.",
            definitionNative = "Сообщить кому-то о том, чего он не заметил.",
            example = "My teacher is always kind when she has to point out my mistakes.",
            exampleNative = "Моя учительница всегда добра, когда ей приходится point out мои ошибки.",
            pos = "phrase", semanticGroup = "phrasal_l1_communication", fillInBlankExclusions = listOf(41016L, 41021L, 41022L, 41023L, 41025L),
            fillInBlankDistractors = listOf("hand in", "put on", "turn off", "turn on", "put off", "fill in", "run into", "call back", "give up", "try on", "look after", "switch off", "wait for", "throw away", "take off", "get on", "set up", "ask for"),
            quizConflicts = listOf(41023L)),

        WordEntity(id = 41025, setId = 410, languagePair = "en-ru", rarity = "RARE",
            original = "fill in", transliteration = "[fɪl ɪn]", translation = "заполнять",
            definition = "To complete a form by writing the needed information.",
            definitionNative = "Вписать нужные данные в пустые места анкеты или бланка.",
            example = "Please fill in this form: we need your name, address and phone number.",
            exampleNative = "Пожалуйста, fill in этот бланк: нам нужны ваше имя, адрес и номер телефона.",
            pos = "phrase", semanticGroup = "phrasal_l1_communication", fillInBlankExclusions = listOf(41016L, 41021L, 41022L, 41023L, 41024L),
            fillInBlankDistractors = listOf("put on", "turn off", "give up", "run into", "call back", "put off", "throw away", "tidy up", "try on", "look after", "wait for", "switch off", "turn on", "get on", "take off", "eat up", "turn down"),
            quizConflicts = listOf(41022L)),
    )
}
