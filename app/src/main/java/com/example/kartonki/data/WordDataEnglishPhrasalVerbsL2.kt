package com.example.kartonki.data

import com.example.kartonki.data.db.entity.WordEntity
import com.example.kartonki.data.db.entity.WordSetEntity

/**
 * English vocabulary — Фразовые глаголы (L2, UNCOMMON+RARE).
 *
 * Set 411: «Фразовые глаголы» — продолжение L1 (set 410). Уровень B1:
 *          phrasal verbs про учёбу/работу, проблемы и неудачи, изменения
 *          и новые занятия, отношения с людьми, а также действия с
 *          деньгами и вещами. По сравнению с L1 здесь смыслы реже
 *          буквальные («break down» — не только «сломаться о вещи», но
 *          и «расклеиться эмоционально»; «end up» — «оказаться в итоге»;
 *          «take after» — «пойти в кого-то из родителей»), поэтому
 *          уровень CEFR — B1.
 *
 * Распределение редкости: 17 UNCOMMON (B1) + 8 RARE (B1, чуть менее
 * частотные или с менее очевидным значением).
 *
 * ⚠️ Коллизии при подготовке (проверено grep'ом по `original = "..."`):
 *   • "make up" — занят в WordDataEnglish (id 3624, «мириться»).
 *     Заменён на "patch up" (помириться, уладить ссору) в группе
 *     phrasal_l2_social — близкое значение, но без коллизии.
 *   • "give up" — уже использован в L1 (id 41019). В TODO к этому сету
 *     стояло «give up» в phrasal_l2_problems — это дубль с L1. Сначала
 *     рассматривался "let down" (⛔ занят в WordDataEnglishEmotionsL2,
 *     id 40913) и "back out" (⛔ занят в WordDataEnglishPhrasalVerbsL3,
 *     id 41216). Итог — взято "give in" (уступить, сдаться) — близкое
 *     по смыслу к «give up», но это отдельный phrasal verb.
 *   • "look up" в этом сете — про поиск в словаре/справочнике
 *     (work_study), а "look up to" — про восхищение (social). Это
 *     разные phrasal verbs, оба свободны.
 *
 * SemanticGroups (5 × 5):
 *   phrasal_l2_work_study     — go over, look up, hand in, drop out, sign up
 *   phrasal_l2_problems       — break down, give in, run out, mess up, slip away
 *   phrasal_l2_changes        — turn into, end up, come up with, take up, calm down
 *   phrasal_l2_social         — patch up, fall out, look up to, take after, get on
 *   phrasal_l2_money_things   — pay back, save up, throw away, sort out, set up
 *
 * Word IDs: setId × 100 + position (41101..41125).
 *
 * Все слова — pos = "phrase". fillInBlankExclusions пустые — заполнятся
 * через FILL_IN_BLANK pipeline централизованно после wave.
 */
object WordDataEnglishPhrasalVerbsL2 {

    val sets: List<WordSetEntity> = listOf(
        WordSetEntity(
            id = 411,
            languagePair = "en-ru",
            orderIndex = 411,
            name = "Фразовые глаголы",
            description = "Фразовые глаголы про учёбу, проблемы, изменения, отношения и деньги",
            topic = "Фразовые глаголы",
            level = 2,
        ),
    )

    val words: List<WordEntity> = listOf(

        // ╔══════════════════════════════════════════════════════════════════╗
        // ║ Set 411 — Фразовые глаголы: продолжение (L2, UNCOMMON+RARE)         ║
        // ╚══════════════════════════════════════════════════════════════════╝

        // ── phrasal_l2_work_study (5) ─────────────────────────────────────

        WordEntity(id = 41101, setId = 411, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "go over", transliteration = "[ɡoʊ ˈoʊvər]", translation = "просматривать, повторять",
            definition = "To examine or review something carefully, often step by step.",
            definitionNative = "Внимательно изучить или проверить что-то, часто по шагам.",
            example = "The exam is tomorrow, so let's go over our notes once more.",
            exampleNative = "Экзамен завтра, так что давай ещё раз go over наши конспекты.",
            pos = "phrase", semanticGroup = "phrasal_l2_work_study", fillInBlankExclusions = listOf(41102L, 41103L, 41104L, 41105L, 41124L),
            fillInBlankDistractors = listOf("throw away", "give up", "put on", "turn off", "save up", "run into", "try on", "get on", "take off", "break into", "pay back", "put off", "turn into", "call off", "set up", "switch on", "look after", "eat up"),
            quizConflicts = listOf(41124L, 41102L)),

        WordEntity(id = 41102, setId = 411, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "look up", transliteration = "[lʊk ʌp]", translation = "посмотреть, найти (в справочнике)",
            definition = "To search for information in a dictionary, book or online.",
            definitionNative = "Открыть словарь, книгу или сайт, чтобы узнать нужное.",
            example = "Use a dictionary to look up the meaning of this word.",
            exampleNative = "Воспользуйся словарём, чтобы look up значение этого слова.",
            pos = "phrase", semanticGroup = "phrasal_l2_work_study", fillInBlankExclusions = listOf(41101L, 41103L, 41104L, 41105L, 41124L),
            fillInBlankDistractors = listOf("hand in", "turn off", "give up", "throw away", "save up", "put on", "pay back", "take off", "set up", "turn on", "call off", "put off", "try on", "take after", "eat up", "clean up", "turn down", "look after"),
            quizConflicts = listOf(41113L, 41101L)),

        WordEntity(id = 41103, setId = 411, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "hand in", transliteration = "[hænd ɪn]", translation = "сдавать (задание, работу)",
            definition = "To give finished work to a teacher, boss or official person.",
            definitionNative = "Принести готовое сочинение или отчёт учителю или начальнику.",
            example = "The teacher asked us to hand in our homework on Friday morning.",
            exampleNative = "Учитель попросил нас hand in домашнее задание в пятницу утром.",
            pos = "phrase", semanticGroup = "phrasal_l2_work_study", fillInBlankExclusions = listOf(41101L, 41102L, 41104L, 41105L, 41124L),
            fillInBlankDistractors = listOf("look after", "turn off", "put on", "take after", "save up", "turn into", "give up", "run into", "get on", "look up to", "turn on", "try on", "switch off", "pay back", "break into", "call off", "take off", "eat up"),
            quizConflicts = listOf(41121L, 41105L, 41107L)),

        WordEntity(id = 41104, setId = 411, languagePair = "en-ru", rarity = "RARE",
            original = "drop out", transliteration = "[drɑp aʊt]", translation = "бросить учёбу",
            definition = "To leave a school, course or programme before finishing it.",
            definitionNative = "Уйти из школы или университета, не получив диплом.",
            example = "After a year at university, he decided to drop out and never got his degree.",
            exampleNative = "Проучившись год в университете, он решил drop out и так и не получил диплом.",
            pos = "phrase", semanticGroup = "phrasal_l2_work_study", fillInBlankExclusions = listOf(41101L, 41102L, 41103L, 41105L),
            fillInBlankDistractors = listOf("cheer up", "wake up", "lie down", "sit down", "fall asleep", "calm down", "eat out", "get dressed", "turn around", "dress up", "warm up", "hurry up", "queue up", "tidy up", "look around", "stand up", "log in"),
            quizConflicts = listOf(41108L, 41123L, 41107L, 41110L)),

        WordEntity(id = 41105, setId = 411, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "sign up", transliteration = "[saɪn ʌp]", translation = "записаться, зарегистрироваться",
            definition = "To put your name on a list to join a course, club or service.",
            definitionNative = "Внести своё имя в список, чтобы попасть на курс, в клуб или сервис.",
            example = "I want to sign up for a yoga class at the new gym.",
            exampleNative = "Я хочу sign up на занятия йогой в новом спортзале.",
            pos = "phrase", semanticGroup = "phrasal_l2_work_study", fillInBlankExclusions = listOf(41101L, 41102L, 41103L, 41104L, 41122L),
            fillInBlankDistractors = listOf("calm down", "break down", "grow up", "slow down", "fall out", "turn back", "give in", "lie down", "run away", "drop out", "tidy up", "fall over", "get lost", "fall asleep", "get married", "cheer up", "sit down", "hang up"),
            quizConflicts = listOf(41103L, 41114L, 41125L)),

        // ── phrasal_l2_problems (5) ───────────────────────────────────────

        WordEntity(id = 41106, setId = 411, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "break down", transliteration = "[breɪk daʊn]", translation = "сломаться, выйти из строя",
            definition = "To stop working because of a fault, as a car or machine does.",
            definitionNative = "Перестать работать из-за неисправности — как машина или лифт.",
            example = "Old cars often break down and need a mechanic to fix them.",
            exampleNative = "Старые машины часто break down, и для ремонта им нужен механик.",
            pos = "phrase", semanticGroup = "phrasal_l2_problems", fillInBlankExclusions = listOf(41107L, 41108L, 41109L, 41110L),
            fillInBlankDistractors = listOf("calm down", "grow up", "give in", "fall out", "sign up", "get on", "wake up", "sit down", "show off", "catch up", "hang out", "drop out", "cheer up", "make up", "speak up", "move in", "get married", "log in"),
            quizConflicts = listOf(41108L, 41109L)),

        WordEntity(id = 41107, setId = 411, languagePair = "en-ru", rarity = "RARE",
            original = "give in", transliteration = "[ɡɪv ɪn]", translation = "уступить, сдаться",
            definition = "To finally agree to do something after refusing or resisting.",
            definitionNative = "В итоге согласиться сделать что-то после отказа или сопротивления.",
            example = "The children kept asking for sweets until their mum had to give in and buy some.",
            exampleNative = "Дети просили конфеты до тех пор, пока маме не пришлось give in и купить их.",
            pos = "phrase", semanticGroup = "phrasal_l2_problems", fillInBlankExclusions = listOf(41106L, 41108L, 41109L, 41110L),
            quizConflicts = listOf(41104L, 41115L, 41116L, 41103L),
            fillInBlankDistractors = listOf("sit down", "lie down", "grow up", "fall out", "slow down", "move in", "show off", "drop out", "sign up", "work out", "get married", "fall asleep", "warm up", "tidy up", "fall over")),

        WordEntity(id = 41108, setId = 411, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "run out", transliteration = "[rʌn aʊt]", translation = "закончиться, иссякнуть",
            definition = "To be completely used, so that nothing is left.",
            definitionNative = "Исчезнуть полностью, потому что всё съели или потратили.",
            example = "Our food will run out in two days, so we must go shopping.",
            exampleNative = "Наша еда run out через два дня, поэтому нам нужно сходить в магазин.",
            pos = "phrase", semanticGroup = "phrasal_l2_problems", fillInBlankExclusions = listOf(41106L, 41107L, 41109L, 41110L),
            quizConflicts = listOf(41104L, 41106L),
            fillInBlankDistractors = listOf("grow up", "calm down", "wake up", "break down", "catch up", "sign up", "fall asleep", "sit down", "get on", "move in", "drop out", "give in", "fall over", "hang out", "speak up", "cheer up", "log in")),

        WordEntity(id = 41109, setId = 411, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "mess up", transliteration = "[mɛs ʌp]", translation = "напортачить, испортить",
            definition = "To do something badly or to spoil a plan, task or situation.",
            definitionNative = "Сделать что-то плохо — например, провалить экзамен или сорвать план.",
            example = "I'm very nervous and don't want to mess up my job interview.",
            exampleNative = "Я очень волнуюсь и не хочу mess up своё собеседование.",
            pos = "phrase", semanticGroup = "phrasal_l2_problems", fillInBlankExclusions = listOf(41101L, 41106L, 41107L, 41108L, 41110L, 41113L, 41116L, 41124L, 41125L),
            fillInBlankDistractors = listOf("turn into", "look after", "pay back", "hand in", "save up", "put on", "turn on", "take after", "look up to", "eat up", "try on", "pick up", "switch off", "tidy up", "hand out", "take off", "get on", "fill in"),
            quizConflicts = listOf(41106L, 41124L, 41117L)),

        WordEntity(id = 41110, setId = 411, languagePair = "en-ru", rarity = "RARE",
            original = "slip away", transliteration = "[slɪp əˈweɪ]", translation = "ускользнуть, незаметно уйти",
            definition = "To leave a place quietly, hoping that no one will notice.",
            definitionNative = "Тихо покинуть комнату или вечеринку, пока никто не смотрит.",
            example = "The party was boring, so she tried to slip away without saying goodbye.",
            exampleNative = "Вечеринка была скучной, поэтому она попыталась slip away, не попрощавшись.",
            pos = "phrase", semanticGroup = "phrasal_l2_problems", fillInBlankExclusions = listOf(41106L, 41107L, 41108L, 41109L),
            fillInBlankDistractors = listOf("sign up", "calm down", "grow up", "break down", "wake up", "give in", "cheer up", "sit down", "save up", "catch up", "join in", "tidy up", "dress up", "show off", "settle down", "lie down", "slow down", "warm up"),
            quizConflicts = listOf(41104L)),

        // ── phrasal_l2_changes (5) ────────────────────────────────────────

        WordEntity(id = 41111, setId = 411, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "turn into", transliteration = "[tɜrn ˈɪntu]", translation = "превратиться в",
            definition = "To change and become something different in form or character.",
            definitionNative = "Измениться и стать чем-то другим по форме или сути.",
            example = "Water will turn into ice if you leave it in the freezer.",
            exampleNative = "Вода turn into лёд, если оставить её в морозилке.",
            pos = "phrase", semanticGroup = "phrasal_l2_changes", fillInBlankExclusions = listOf(41112L, 41113L, 41114L, 41115L),
            fillInBlankDistractors = listOf("look after", "hand in", "wait for", "look for", "put on", "pay back", "throw away", "take after", "turn down", "try on", "give up", "fill in", "ask for", "pick up", "take off", "look up to", "sort out", "put off"),
            quizConflicts = listOf(41112L)),

        WordEntity(id = 41112, setId = 411, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "end up", transliteration = "[ɛnd ʌp]", translation = "в итоге оказаться",
            definition = "To finally be in a place or situation, often unexpectedly.",
            definitionNative = "Попасть в место или ситуацию, часто совсем неожиданно.",
            example = "Drive carefully, or you will end up in hospital.",
            exampleNative = "Веди машину осторожно, иначе ты end up в больнице.",
            pos = "phrase", semanticGroup = "phrasal_l2_changes", fillInBlankExclusions = listOf(41111L, 41113L, 41114L, 41115L),
            fillInBlankDistractors = listOf("sign up", "calm down", "grow up", "save up", "give in", "fall out", "catch up", "dress up", "hang out", "tidy up", "cheer up", "log in", "speak up", "settle down", "show off", "get married", "drop out", "warm up"),
            quizConflicts = listOf(41111L)),

        WordEntity(id = 41113, setId = 411, languagePair = "en-ru", rarity = "RARE",
            original = "come up with", transliteration = "[kʌm ʌp wɪð]", translation = "придумать, предложить",
            definition = "To think of an idea, plan or solution and suggest it.",
            definitionNative = "Изобрести план, решение или название и рассказать о нём другим.",
            example = "We need a name for our cat — can you come up with a good one?",
            exampleNative = "Нам нужно имя для кота — можешь come up with что-нибудь хорошее?",
            pos = "phrase", semanticGroup = "phrasal_l2_changes", fillInBlankExclusions = listOf(41101L, 41111L, 41112L, 41114L, 41115L, 41124L),
            fillInBlankDistractors = listOf("look up to", "get on with", "put up with", "look forward to", "run out of", "catch up with", "get rid of", "take care of", "keep up with", "make fun of", "fall out with", "look down on", "get away with", "get tired of", "stay away from", "break up with", "say goodbye to", "give up on"),
            quizConflicts = listOf(41124L, 41125L, 41102L)),

        WordEntity(id = 41114, setId = 411, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "take up", transliteration = "[teɪk ʌp]", translation = "начать заниматься, увлечься",
            definition = "To start a new hobby, sport or activity on a regular basis.",
            definitionNative = "Сделать новый спорт или хобби частью своей жизни.",
            example = "I want to take up tennis, so I've bought a racket.",
            exampleNative = "Я хочу take up теннис, поэтому купил ракетку.",
            pos = "phrase", semanticGroup = "phrasal_l2_changes", fillInBlankExclusions = listOf(41111L, 41112L, 41113L, 41115L),
            fillInBlankDistractors = listOf("give up", "hand in", "turn off", "look after", "pay back", "throw away", "look up to", "sort out", "call back", "turn into", "save up", "take after", "fill in", "run into", "try on", "tidy up", "turn down", "call off"),
            quizConflicts = listOf(41105L, 41125L)),

        WordEntity(id = 41115, setId = 411, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "calm down", transliteration = "[kɑm daʊn]", translation = "успокоиться",
            definition = "To stop feeling angry, upset or excited and become quiet.",
            definitionNative = "Перестать злиться, плакать или волноваться.",
            example = "Take a deep breath and try to calm down — everything will be fine.",
            exampleNative = "Сделай глубокий вдох и постарайся calm down — всё будет хорошо.",
            pos = "phrase", semanticGroup = "phrasal_l2_changes", fillInBlankExclusions = listOf(41111L, 41112L, 41113L, 41114L),
            quizConflicts = listOf(41107L, 41116L),
            fillInBlankDistractors = listOf("break down", "grow up", "dress up", "save up", "sign up", "drop out", "eat out", "show off", "fall out", "hang out", "move out", "run out", "tidy up", "fall over", "get married")),

        // ── phrasal_l2_social (5) ─────────────────────────────────────────

        WordEntity(id = 41116, setId = 411, languagePair = "en-ru", rarity = "RARE",
            original = "patch up", transliteration = "[pæʧ ʌp]", translation = "наладить (отношения), помириться",
            definition = "To repair a friendship or relationship after a quarrel.",
            definitionNative = "Снова стать друзьями после ссоры.",
            example = "They had a big quarrel, but now they want to patch up their friendship.",
            exampleNative = "Они сильно поссорились, но теперь хотят patch up свою дружбу.",
            pos = "phrase", semanticGroup = "phrasal_l2_social", fillInBlankExclusions = listOf(41101L, 41109L, 41117L, 41118L, 41119L, 41120L, 41123L, 41124L),
            quizConflicts = listOf(41120L, 41124L, 41125L, 41107L, 41115L, 41117L),
            fillInBlankDistractors = listOf("hand in", "turn off", "put on", "save up", "try on", "look up", "run into", "tidy up", "fill in", "eat up", "take after", "pay back", "take off", "wait for", "hand out", "call back")),

        WordEntity(id = 41117, setId = 411, languagePair = "en-ru", rarity = "RARE",
            original = "fall out", transliteration = "[fɔl aʊt]", translation = "поссориться, рассориться",
            definition = "To have a serious argument with a friend or family member.",
            definitionNative = "Серьёзно повздорить с близким другом или членом семьи.",
            example = "My sisters often fall out over silly things and don't speak for days.",
            exampleNative = "Мои сёстры часто fall out из-за пустяков и не разговаривают по несколько дней.",
            pos = "phrase", semanticGroup = "phrasal_l2_social", fillInBlankExclusions = listOf(41106L, 41107L, 41115L, 41116L, 41118L, 41119L, 41120L),
            fillInBlankDistractors = listOf("grow up", "sign up", "get on", "save up", "dress up", "hang out", "set off", "drop out", "catch up", "run out", "wake up", "take off", "log in", "work out", "eat out", "move in", "tidy up", "settle down"),
            quizConflicts = listOf(41116L, 41109L)),

        WordEntity(id = 41118, setId = 411, languagePair = "en-ru", rarity = "RARE",
            original = "look up to", transliteration = "[lʊk ʌp tu]", translation = "уважать, восхищаться",
            definition = "To admire and respect someone, often an older person.",
            definitionNative = "Считать кого-то примером для себя — часто старшего по возрасту.",
            example = "Many children look up to their older brothers and want to be like them.",
            exampleNative = "Многие дети look up to своих старших братьев и хотят быть похожими на них.",
            pos = "phrase", semanticGroup = "phrasal_l2_social", fillInBlankExclusions = listOf(41102L, 41116L, 41117L, 41119L, 41120L, 41121L),
            quizConflicts = listOf(41120L, 41119L),
            fillInBlankDistractors = listOf("look down on", "get rid of", "run out of", "get away from", "stay away from", "get tired of", "keep away from", "come up with", "make fun of", "run away from", "get away with", "look forward to", "give up on", "say goodbye to", "laugh at")),

        WordEntity(id = 41119, setId = 411, languagePair = "en-ru", rarity = "RARE",
            original = "take after", transliteration = "[teɪk ˈæftər]", translation = "быть похожим на, пойти в (отца, мать)",
            definition = "To look or behave like an older relative, usually a parent.",
            definitionNative = "Унаследовать внешность или характер от старших в семье.",
            example = "My daughters take after me: they have the same eyes and the same smile.",
            exampleNative = "Мои дочери take after меня: у них такие же глаза и такая же улыбка.",
            pos = "phrase", semanticGroup = "phrasal_l2_social", fillInBlankExclusions = listOf(41116L, 41117L, 41118L, 41120L),
            fillInBlankDistractors = listOf("look after", "wait for", "look for", "laugh at", "listen to", "run into", "depend on", "shout at", "care for", "talk to", "count on", "deal with", "argue with", "play with", "pick on", "turn to", "hear from"),
            quizConflicts = listOf(41118L)),

        WordEntity(id = 41120, setId = 411, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "get on", transliteration = "[ɡɛt ɑn]", translation = "ладить",
            definition = "To have a friendly relationship with someone.",
            definitionNative = "Быть с кем-то в хороших, дружеских отношениях.",
            example = "I get on really well with my flatmates — we never argue.",
            exampleNative = "Я очень хорошо get on со своими соседями по квартире — мы никогда не спорим.",
            pos = "phrase", semanticGroup = "phrasal_l2_social", fillInBlankExclusions = listOf(41116L, 41117L, 41118L, 41119L),
            fillInBlankDistractors = listOf("wake up", "grow up", "give in", "run out", "break down", "sign up", "save up", "dress up", "drop out", "fall out", "set off", "sit down", "log in", "lie down", "turn back", "calm down", "fall over", "slow down"),
            quizConflicts = listOf(41116L, 41118L)),

        // ── phrasal_l2_money_things (5) ───────────────────────────────────

        WordEntity(id = 41121, setId = 411, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "pay back", transliteration = "[peɪ bæk]", translation = "вернуть долг",
            definition = "To return money that you borrowed from someone earlier.",
            definitionNative = "Отдать деньги, которые раньше занял у кого-то.",
            example = "Can you lend me ten pounds? I'll pay back the money tomorrow.",
            exampleNative = "Можешь одолжить мне десять фунтов? Я pay back деньги завтра.",
            pos = "phrase", semanticGroup = "phrasal_l2_money_things", fillInBlankExclusions = listOf(41103L, 41122L, 41123L, 41124L, 41125L),
            quizConflicts = listOf(41122L, 41103L),
            fillInBlankDistractors = listOf("throw away", "run out of", "turn off", "put on", "take after", "run into", "look up to", "try on", "set up", "turn into", "tidy up", "mess up", "fill in", "take up", "call off", "switch off")),

        WordEntity(id = 41122, setId = 411, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "save up", transliteration = "[seɪv ʌp]", translation = "копить",
            definition = "To keep money over time so that you can buy something later.",
            definitionNative = "Понемногу откладывать деньги, чтобы потом что-то купить.",
            example = "I want to save up for a new bike, so I buy fewer sweets.",
            exampleNative = "Я хочу save up на новый велосипед, поэтому покупаю меньше сладостей.",
            pos = "phrase", semanticGroup = "phrasal_l2_money_things", fillInBlankExclusions = listOf(41105L, 41121L, 41123L, 41124L, 41125L),
            fillInBlankDistractors = listOf("calm down", "break down", "grow up", "fall out", "wake up", "lie down", "give in", "run away", "drop out", "slow down", "tidy up", "turn back", "fall over", "get lost", "fall asleep", "sit down", "log in", "cheer up"),
            quizConflicts = listOf(41121L)),

        WordEntity(id = 41123, setId = 411, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "throw away", transliteration = "[θroʊ əˈweɪ]", translation = "выбрасывать",
            definition = "To put something in the rubbish because you don't need it.",
            definitionNative = "Положить что-то в мусор, потому что это больше не нужно.",
            example = "This milk smells bad, so I'm going to throw away the whole bottle.",
            exampleNative = "Это молоко плохо пахнет, поэтому я собираюсь throw away всю бутылку.",
            pos = "phrase", semanticGroup = "phrasal_l2_money_things", fillInBlankExclusions = listOf(41109L, 41121L, 41122L, 41124L, 41125L),
            fillInBlankDistractors = listOf("save up", "look after", "hand in", "pay back", "turn on", "try on", "put on", "look up to", "set up", "take up", "write down", "wait for", "turn off", "fill in", "take after", "look for", "sort out", "ask for"),
            quizConflicts = listOf(41104L)),

        WordEntity(id = 41124, setId = 411, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "sort out", transliteration = "[sɔrt aʊt]", translation = "разобраться, уладить",
            definition = "To deal with a problem or organise things successfully.",
            definitionNative = "Решить проблему или навести порядок в запутанных делах.",
            example = "The hotel lost our booking, but the manager helped us sort out the problem.",
            exampleNative = "Отель потерял нашу бронь, но менеджер помог нам sort out проблему.",
            pos = "phrase", semanticGroup = "phrasal_l2_money_things", fillInBlankExclusions = listOf(41101L, 41102L, 41103L, 41116L, 41121L, 41122L, 41123L, 41125L),
            quizConflicts = listOf(41125L, 41101L, 41109L, 41113L, 41116L),
            fillInBlankDistractors = listOf("look after", "hand in", "turn into", "take after", "put on", "save up", "pay back", "look up to", "turn on", "pick up", "try on", "throw away", "wait for", "get on", "eat up", "fill in", "take off")),

        WordEntity(id = 41125, setId = 411, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "set up", transliteration = "[sɛt ʌp]", translation = "настроить, организовать",
            definition = "To prepare equipment or start a business, account or system.",
            definitionNative = "Подготовить оборудование к работе или открыть фирму либо аккаунт.",
            example = "It takes only five minutes to set up a new email account.",
            exampleNative = "Нужно всего пять минут, чтобы set up новый почтовый аккаунт.",
            pos = "phrase", semanticGroup = "phrasal_l2_money_things", fillInBlankExclusions = listOf(41121L, 41122L, 41123L, 41124L),
            fillInBlankDistractors = listOf("pay back", "look after", "hand in", "take after", "throw away", "put on", "turn into", "look up to", "save up", "try on", "run into", "eat up", "take off", "patch up", "get on", "wait for", "tidy up"),
            quizConflicts = listOf(41105L, 41113L, 41114L, 41116L, 41124L)),
    )
}
