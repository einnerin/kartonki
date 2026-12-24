package com.example.kartonki.data

import com.example.kartonki.data.db.entity.WordEntity
import com.example.kartonki.data.db.entity.WordSetEntity

/**
 * English vocabulary — Фразовые глаголы (L3, UNCOMMON+RARE).
 *
 * Set 412: «Фразовые глаголы» — углублённый уровень.
 *          Phrasal verbs уровня B2: бизнес-лексика, сложные действия,
 *          социальная динамика, принятие решений и описание исходов.
 *          Продолжение L1 (set 410, A2-B1) и L2 (set 411, B1-B2).
 *          На этом уровне у фразовых лексем смысл почти всегда
 *          идиоматичен и не выводится из значения частей: bring about
 *          (= вызвать перемену), pan out (= обернуться, сложиться),
 *          stick up for (= вступиться за).
 *
 * Phrasal verbs остаются отдельным классом от:
 *   • обычных verbs (run, eat, sleep — одно слово)
 *   • idioms (kill two birds with one stone — образное выражение)
 *
 * Распределение редкости: 7 UNCOMMON + 18 RARE.
 * UNCOMMON — фразовые глаголы, которые встречаются в речи B1-B2
 * почти ежедневно (work out, get over, go ahead, turn out, stick with,
 * go through, carry out). RARE — менее частотные или с более узким
 * деловым/абстрактным смыслом.
 *
 * ⚠️ Коллизии при подготовке (проверено grep'ом по `original = "..."`):
 *   все 25 phrasal verbs L3 свободны — пересечений с L1 (set 410),
 *   с Batch и с прочими тематическими наборами не обнаружено.
 *
 * SemanticGroups (5 × 5):
 *   phrasal_l3_business         — bring about, carry out, follow up, factor in, weigh up
 *   phrasal_l3_complex_actions  — bring up, work out, go through, brush off, knock out
 *   phrasal_l3_social_dynamics  — fall apart, get over, lash out, walk out on, stick up for
 *   phrasal_l3_decisions        — back out, settle for, talk into, go ahead, stick with
 *   phrasal_l3_outcomes         — turn out, come about, pan out, fall through, come around
 *
 * Word IDs: setId × 100 + position (41201..41225).
 *
 * Все слова — pos = "phrase". fillInBlankExclusions пустые — заполнятся
 * через FILL_IN_BLANK pipeline централизованно после wave.
 */
object WordDataEnglishPhrasalVerbsL3 {

    val sets: List<WordSetEntity> = listOf(
        WordSetEntity(
            id = 412,
            languagePair = "en-ru",
            orderIndex = 412,
            name = "Фразовые глаголы",
            description = "Фразовые глаголы для бизнеса, сложных действий, социальных конфликтов, решений и исходов",
            topic = "Фразовые глаголы",
            level = 3,
        ),
    )

    val words: List<WordEntity> = listOf(

        // ╔══════════════════════════════════════════════════════════════════╗
        // ║ Set 412 — Фразовые глаголы: углублённый (L3, UNCOMMON+RARE)         ║
        // ╚══════════════════════════════════════════════════════════════════╝

        // ── phrasal_l3_business (5) ────────────────────────────────────────

        WordEntity(id = 41201, setId = 412, languagePair = "en-ru", rarity = "RARE",
            original = "bring about", transliteration = "[brɪŋ əˈbaʊt]", translation = "вызвать, повлечь за собой",
            definition = "To make something happen, especially a change or a result.",
            definitionNative = "Сделать так, чтобы что-то произошло — обычно перемена или результат.",
            example = "The internet helped bring about huge changes in the way we live.",
            exampleNative = "Интернет помог bring about огромные перемены в том, как мы живём.",
            pos = "phrase", semanticGroup = "phrasal_l3_business", fillInBlankExclusions = listOf(41202L, 41203L, 41204L, 41205L),
            fillInBlankDistractors = listOf("call off", "hand in", "turn off", "pay back", "sign up for", "throw away", "log into", "fill in", "take off", "wake up", "write down", "tidy up", "sit through", "queue for", "pick up"),
            quizConflicts = listOf(41202L, 41221L, 41222L)),

        WordEntity(id = 41202, setId = 412, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "carry out", transliteration = "[ˈkæri aʊt]", translation = "выполнять, проводить",
            definition = "To do or complete a task, plan or order that has been given.",
            definitionNative = "Сделать то, что поручено или задумано, — например, опыт, ремонт или приказ.",
            example = "Scientists use this laboratory to carry out experiments.",
            exampleNative = "Учёные используют эту лабораторию, чтобы carry out эксперименты.",
            pos = "phrase", semanticGroup = "phrasal_l3_business", fillInBlankExclusions = listOf(41201L, 41203L, 41204L, 41205L, 41208L),
            fillInBlankDistractors = listOf("calm down", "fill up", "pour out", "knock over", "try on", "wake up", "pay back", "eat up", "grow out of", "chop up", "sweep up", "wipe off", "zip up", "ring up", "drop off"),
            quizConflicts = listOf(41201L, 41219L, 41203L)),

        WordEntity(id = 41203, setId = 412, languagePair = "en-ru", rarity = "RARE",
            original = "follow up", transliteration = "[ˈfɑloʊ ʌp]", translation = "связаться повторно, вернуться к вопросу",
            definition = "To contact someone again or take another step to check on something.",
            definitionNative = "Через некоторое время снова написать или позвонить, чтобы узнать, как идут дела.",
            example = "If they don't reply to my email, I'll follow up with a phone call.",
            exampleNative = "Если они не ответят на моё письмо, я follow up телефонным звонком.",
            pos = "phrase", semanticGroup = "phrasal_l3_business", fillInBlankExclusions = listOf(41201L, 41202L, 41204L, 41205L, 41219L, 41220L),
            fillInBlankDistractors = listOf("drop out", "turn up", "move in", "break down", "log out", "slow down", "fall asleep", "calm down", "line up", "get lost", "run away", "stay up", "fall over", "pass out", "dry up"),
            quizConflicts = listOf(41202L, 41206L)),

        WordEntity(id = 41204, setId = 412, languagePair = "en-ru", rarity = "RARE",
            original = "factor in", transliteration = "[ˈfæktər ɪn]", translation = "учитывать, брать в расчёт",
            definition = "To include a particular thing when making a decision or calculation.",
            definitionNative = "Помнить о каком-то условии или расходе, когда строишь планы или что-то решаешь.",
            example = "When you plan the trip, factor in the cost of petrol and parking.",
            exampleNative = "Когда планируешь поездку, factor in стоимость бензина и парковки.",
            pos = "phrase", semanticGroup = "phrasal_l3_business", fillInBlankExclusions = listOf(41201L, 41202L, 41203L, 41205L, 41206L, 41207L),
            fillInBlankDistractors = listOf("hand in", "plug in", "drop off", "switch off", "lock up", "dress up", "show off", "try on", "put away", "throw away", "knock over", "wipe off", "tidy up", "chase after", "zip up"),
            quizConflicts = listOf(41205L, 41207L)),

        WordEntity(id = 41205, setId = 412, languagePair = "en-ru", rarity = "RARE",
            original = "weigh up", transliteration = "[weɪ ʌp]", translation = "взвешивать (все «за» и «против»)",
            definition = "To carefully consider the good and bad points of something before deciding.",
            definitionNative = "Тщательно обдумать плюсы и минусы чего-то перед принятием решения.",
            example = "Before you accept the job, weigh up the pros and cons carefully.",
            exampleNative = "Прежде чем согласиться на работу, тщательно weigh up плюсы и минусы.",
            pos = "phrase", semanticGroup = "phrasal_l3_business", fillInBlankExclusions = listOf(41201L, 41202L, 41203L, 41204L, 41206L, 41207L, 41208L),
            fillInBlankDistractors = listOf("look after", "pick up", "cut down", "warm up", "lock up", "put on", "plug in", "pour out", "ring up", "fill up", "chop up", "take off", "wipe off", "clean up", "dry off"),
            quizConflicts = listOf(41204L, 41207L)),

        // ── phrasal_l3_complex_actions (5) ─────────────────────────────────

        WordEntity(id = 41206, setId = 412, languagePair = "en-ru", rarity = "RARE",
            original = "bring up", transliteration = "[brɪŋ ʌp]", translation = "поднять тему, упомянуть",
            definition = "To start talking about a subject in a discussion.",
            definitionNative = "Заговорить о чём-то, чего в разговоре ещё не касались.",
            example = "Please don't bring up his divorce at dinner — he hates talking about it.",
            exampleNative = "Пожалуйста, не bring up его развод за ужином — он терпеть не может об этом говорить.",
            pos = "phrase", semanticGroup = "phrasal_l3_complex_actions", fillInBlankExclusions = listOf(41204L, 41207L, 41208L, 41209L, 41210L),
            fillInBlankDistractors = listOf("hand out", "look after", "wait for", "pick up", "run into", "pay back", "put on", "turn off", "hand in", "switch on", "throw away", "fill up", "clean up", "warm up", "knock over"),
            quizConflicts = listOf(41203L)),

        WordEntity(id = 41207, setId = 412, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "work out", transliteration = "[wɜrk aʊt]", translation = "вычислить, разобраться",
            definition = "To find the answer to something by thinking about it carefully.",
            definitionNative = "Хорошо подумать и в итоге найти ответ — например, в трудной задаче.",
            example = "This puzzle is hard, but I'll work out the answer soon.",
            exampleNative = "Эта головоломка трудная, но я скоро work out ответ.",
            pos = "phrase", semanticGroup = "phrasal_l3_complex_actions", fillInBlankExclusions = listOf(41206L, 41208L, 41209L, 41210L),
            quizConflicts = listOf(41221L, 41204L, 41205L, 41223L),
            fillInBlankDistractors = listOf("run out of", "turn off", "get off", "take off", "put on", "wake up", "try on", "plug in", "switch on", "cheer up", "eat up", "knock over", "fill up", "queue for", "tidy up")),

        WordEntity(id = 41208, setId = 412, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "go through", transliteration = "[ɡoʊ θru]", translation = "пройти через, перенести",
            definition = "To experience a difficult or unpleasant situation.",
            definitionNative = "Испытать на себе тяжёлый или неприятный период — например, болезнь или развод.",
            example = "The family had to go through some very hard times after the fire.",
            exampleNative = "После пожара семье пришлось go through очень тяжёлые времена.",
            pos = "phrase", semanticGroup = "phrasal_l3_complex_actions", fillInBlankExclusions = listOf(41206L, 41207L, 41209L, 41210L),
            fillInBlankDistractors = listOf("turn off", "put away", "hand in", "pay back", "take off", "put on", "throw away", "pick up", "wake up", "plug in", "switch on", "tidy up", "queue for", "eat up", "lock up"),
            quizConflicts = listOf(41212L)),

        WordEntity(id = 41209, setId = 412, languagePair = "en-ru", rarity = "RARE",
            original = "brush off", transliteration = "[brʌʃ ɔf]", translation = "отмахнуться, пропустить мимо ушей",
            definition = "To refuse to listen to someone or to ignore criticism easily.",
            definitionNative = "Легко отнестись к критике или просьбе и не обратить на неё внимания.",
            example = "He tends to brush off criticism and never listens to advice.",
            exampleNative = "Он склонен brush off критику и никогда не слушает советов.",
            pos = "phrase", semanticGroup = "phrasal_l3_complex_actions", fillInBlankExclusions = listOf(41206L, 41207L, 41208L, 41210L),
            fillInBlankDistractors = listOf("look after", "pay back", "wash up", "switch on", "log into", "ring up", "put on", "tidy up", "hang up", "eat up", "chop up", "zip up", "fill up", "lock up", "queue for")),

        WordEntity(id = 41210, setId = 412, languagePair = "en-ru", rarity = "RARE",
            original = "knock out", transliteration = "[nɑk aʊt]", translation = "нокаутировать, вырубить",
            definition = "To hit someone so hard that they lose consciousness.",
            definitionNative = "Ударить кого-то так сильно, что он теряет сознание.",
            example = "One heavy punch was enough to knock out the boxer.",
            exampleNative = "Одного тяжёлого удара хватило, чтобы knock out боксёра.",
            pos = "phrase", semanticGroup = "phrasal_l3_complex_actions", fillInBlankExclusions = listOf(41206L, 41207L, 41208L, 41209L),
            quizConflicts = listOf(41213L),
            fillInBlankDistractors = listOf("look up to", "catch up with", "wait for", "look after", "ask out", "call back", "ring up", "look for", "invite over", "show around", "let in", "sign up", "care for", "listen to", "queue for")),

        // ── phrasal_l3_social_dynamics (5) ─────────────────────────────────

        WordEntity(id = 41211, setId = 412, languagePair = "en-ru", rarity = "RARE",
            original = "fall apart", transliteration = "[fɔl əˈpɑrt]", translation = "разваливаться, распадаться",
            definition = "To break into pieces or to stop working as a whole.",
            definitionNative = "Перестать держаться вместе — как старая книга, дом без ремонта или семья после ссор.",
            example = "These old shoes will fall apart if you wear them once more.",
            exampleNative = "Эти старые туфли fall apart, если ты наденешь их ещё раз.",
            pos = "phrase", semanticGroup = "phrasal_l3_social_dynamics", fillInBlankExclusions = listOf(41212L, 41213L, 41214L, 41215L),
            fillInBlankDistractors = listOf("fall asleep", "pass out", "drop out", "calm down", "run away", "grow up", "speak up", "show off", "move in", "log out", "hang up", "sit down", "cheer up", "set off", "get married"),
            quizConflicts = listOf(41224L)),

        WordEntity(id = 41212, setId = 412, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "get over", transliteration = "[ɡɛt ˈoʊvər]", translation = "пережить, оправиться",
            definition = "To stop feeling upset or unwell after a problem or illness.",
            definitionNative = "Снова почувствовать себя хорошо — после болезни, ссоры или расставания.",
            example = "It took him two weeks to get over the flu.",
            exampleNative = "Ему понадобилось две недели, чтобы get over грипп.",
            pos = "phrase", semanticGroup = "phrasal_l3_social_dynamics", fillInBlankExclusions = listOf(41208L, 41211L, 41213L, 41214L, 41215L),
            fillInBlankDistractors = listOf("look after", "turn off", "run out of", "call off", "give back", "throw away", "try on", "hand in", "tidy up", "plug in", "switch on", "pay back", "lock up", "fill up", "sign up for"),
            quizConflicts = listOf(41208L)),

        WordEntity(id = 41213, setId = 412, languagePair = "en-ru", rarity = "RARE",
            original = "lash out", transliteration = "[læʃ aʊt]", translation = "наброситься, сорваться (на кого-то)",
            definition = "To suddenly attack someone with blows or angry words.",
            definitionNative = "Внезапно напасть с кулаками или с грубыми словами.",
            example = "Frightened animals may suddenly lash out and bite you.",
            exampleNative = "Испуганные животные могут внезапно lash out и укусить вас.",
            pos = "phrase", semanticGroup = "phrasal_l3_social_dynamics", fillInBlankExclusions = listOf(41211L, 41212L, 41214L, 41215L),
            quizConflicts = listOf(41210L),
            fillInBlankDistractors = listOf("own up", "drop out", "fall behind", "pay up", "grow up", "check in", "log out", "get married", "sign up", "wash up", "stay in", "tidy up", "slim down", "dress up", "hang up")),

        WordEntity(id = 41214, setId = 412, languagePair = "en-ru", rarity = "RARE",
            original = "walk out on", transliteration = "[wɔk aʊt ɑn]", translation = "бросить (партнёра, семью)",
            definition = "To suddenly leave a partner, family or commitment, refusing to come back.",
            definitionNative = "Внезапно уйти от жены, мужа или детей и больше не вернуться.",
            example = "He chose to walk out on his marriage after twenty years together.",
            exampleNative = "Он решил walk out on семью после двадцати лет совместной жизни.",
            pos = "phrase", semanticGroup = "phrasal_l3_social_dynamics", fillInBlankExclusions = listOf(41211L, 41212L, 41213L, 41215L),
            fillInBlankDistractors = listOf("catch up with", "keep up with", "look up to", "cut down on", "come up with", "check in to", "sign up for", "log into", "drop in on", "queue up for", "dress up as", "fill up on", "stock up on", "line up for", "hand over"),
            quizConflicts = listOf(41216L)),

        WordEntity(id = 41215, setId = 412, languagePair = "en-ru", rarity = "RARE",
            original = "stick up for", transliteration = "[stɪk ʌp fɔr]", translation = "вступиться за, защитить",
            definition = "To defend someone who is being criticised or attacked unfairly.",
            definitionNative = "Встать на сторону того, кого несправедливо ругают или обижают.",
            example = "True friends always stick up for you when others say bad things.",
            exampleNative = "Настоящие друзья всегда stick up for тебя, когда другие говорят гадости.",
            pos = "phrase", semanticGroup = "phrasal_l3_social_dynamics", fillInBlankExclusions = listOf(41211L, 41212L, 41213L, 41214L, 41220L),
            fillInBlankDistractors = listOf("walk out on", "give up on", "look down on", "break up with", "fall out with", "run away from", "catch up with", "keep up with", "dress up as", "sign up for", "cut down on", "sneak up on", "stock up on", "queue up for", "come up with")),

        // ── phrasal_l3_decisions (5) ───────────────────────────────────────

        WordEntity(id = 41216, setId = 412, languagePair = "en-ru", rarity = "RARE",
            original = "back out", transliteration = "[bæk aʊt]", translation = "пойти на попятную, отказаться",
            definition = "To decide not to do something that you had agreed to do.",
            definitionNative = "Решить не делать того, на что раньше согласился.",
            example = "You signed the contract, so you can't back out of the deal.",
            exampleNative = "Вы подписали контракт, поэтому не можете back out от сделки.",
            pos = "phrase", semanticGroup = "phrasal_l3_decisions", fillInBlankExclusions = listOf(41217L, 41218L, 41219L, 41220L),
            fillInBlankDistractors = listOf("run out", "speak out", "stand out", "look out", "log out", "grow out", "hang out", "spill out", "peek out", "leak out", "peer out", "burst out", "lean out", "cry out", "pass out"),
            quizConflicts = listOf(41214L, 41224L, 41225L)),

        WordEntity(id = 41217, setId = 412, languagePair = "en-ru", rarity = "RARE",
            original = "settle for", transliteration = "[ˈsɛtl fɔr]", translation = "довольствоваться, согласиться на меньшее",
            definition = "To accept something that is not exactly what you wanted but is enough.",
            definitionNative = "Принять вариант похуже, потому что получить желаемое не вышло.",
            example = "We wanted to win, but we had to settle for second place.",
            exampleNative = "Мы хотели победить, но пришлось settle for вторым местом.",
            pos = "phrase", semanticGroup = "phrasal_l3_decisions", fillInBlankExclusions = listOf(41216L, 41218L, 41219L, 41220L),
            quizConflicts = listOf(41225L),
            fillInBlankDistractors = listOf("vote for", "care for", "apply for", "look after", "try on", "dress up", "put on", "turn off", "hand in", "queue for", "wake up", "plug in", "cook for", "run out of", "throw away")),

        WordEntity(id = 41218, setId = 412, languagePair = "en-ru", rarity = "RARE",
            original = "talk into", transliteration = "[tɔk ˈɪntu]", translation = "уговорить, склонить (к чему-то)",
            definition = "To persuade someone to do something they were unsure about.",
            definitionNative = "Добиться, чтобы человек согласился на то, чего делать не собирался.",
            example = "My brother is easy to talk into a game of chess — he always says yes.",
            exampleNative = "Моего брата легко talk into партию в шахматы — он всегда говорит «да».",
            pos = "phrase", semanticGroup = "phrasal_l3_decisions", fillInBlankExclusions = listOf(41216L, 41217L, 41219L, 41220L),
            fillInBlankDistractors = listOf("turn into", "run into", "bump into", "look into", "change into", "break into", "translate into", "divide into", "cut into", "fold into", "pour into", "pack into", "plug into", "load into", "build into", "crash into"),
            quizConflicts = listOf(41225L)),

        WordEntity(id = 41219, setId = 412, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "go ahead", transliteration = "[ɡoʊ əˈhɛd]", translation = "приступить, действовать",
            definition = "To start doing something, especially after getting permission.",
            definitionNative = "Взяться за дело, когда тебе разрешили или всё готово.",
            example = "The boss said yes, so we can go ahead with the project.",
            exampleNative = "Начальник сказал «да», так что мы можем go ahead с проектом.",
            pos = "phrase", semanticGroup = "phrasal_l3_decisions", fillInBlankExclusions = listOf(41203L, 41216L, 41217L, 41218L, 41220L),
            fillInBlankDistractors = listOf("drop off", "break down", "line up", "check in", "log in", "calm down", "grow up", "dress up", "fall asleep", "get lost", "lie down", "eat out", "dry up", "cool down", "cheer up"),
            quizConflicts = listOf(41202L, 41220L)),

        WordEntity(id = 41220, setId = 412, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "stick with", transliteration = "[stɪk wɪð]", translation = "придерживаться (выбора, плана)",
            definition = "To continue with a choice, plan or method instead of changing it.",
            definitionNative = "Не менять того, на чём остановился, а продолжать так же, как раньше.",
            example = "Let's stick with the original plan — it has always worked before.",
            exampleNative = "Давайте stick with первоначального плана — раньше он всегда срабатывал.",
            pos = "phrase", semanticGroup = "phrasal_l3_decisions", fillInBlankExclusions = listOf(41202L, 41203L, 41207L, 41216L, 41217L, 41218L, 41219L),
            fillInBlankDistractors = listOf("argue with", "catch up with", "break up with", "chat with", "run out of", "laugh at", "dance with", "flirt with", "meet up with", "dress up", "wake up", "queue for", "try on", "pour out", "eat up"),
            quizConflicts = listOf(41219L)),

        // ── phrasal_l3_outcomes (5) ────────────────────────────────────────

        WordEntity(id = 41221, setId = 412, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "turn out", transliteration = "[tɜrn aʊt]", translation = "оказаться, обернуться",
            definition = "To happen in a particular way or have a particular result in the end.",
            definitionNative = "Закончиться именно так, а не иначе, — иногда вопреки ожиданиям.",
            example = "Don't worry — everything will turn out fine in the end.",
            exampleNative = "Не волнуйся — в конце концов всё turn out хорошо.",
            pos = "phrase", semanticGroup = "phrasal_l3_outcomes", fillInBlankExclusions = listOf(41222L, 41223L, 41224L, 41225L),
            quizConflicts = listOf(41201L, 41207L, 41222L, 41223L),
            fillInBlankDistractors = listOf("set off", "move in", "run away", "switch off", "speak up", "grow up", "check in", "log in", "sit down", "dress up", "lie down", "stay up", "get married", "eat out", "hang up")),

        WordEntity(id = 41222, setId = 412, languagePair = "en-ru", rarity = "RARE",
            original = "come about", transliteration = "[kʌm əˈbaʊt]", translation = "случиться, произойти",
            definition = "To happen, often by chance or for a reason that is not clear.",
            definitionNative = "Стать реальностью — часто неожиданно или неясно почему.",
            example = "How did this misunderstanding come about in the first place?",
            exampleNative = "Как вообще come about это недоразумение?",
            pos = "phrase", semanticGroup = "phrasal_l3_outcomes", fillInBlankExclusions = listOf(41221L, 41223L, 41224L, 41225L),
            fillInBlankDistractors = listOf("set off", "move in", "drop by", "speak up", "show off", "run away", "grow up", "sit down", "hang up", "log in", "get dressed", "eat out", "check in", "stand up", "lie down"),
            quizConflicts = listOf(41201L, 41221L, 41223L)),

        WordEntity(id = 41223, setId = 412, languagePair = "en-ru", rarity = "RARE",
            original = "pan out", transliteration = "[pæn aʊt]", translation = "сложиться, получиться",
            definition = "To develop in a successful or expected way over time.",
            definitionNative = "Дать со временем хороший результат — такой, на который надеялись.",
            example = "If the new job doesn't pan out, I'll go back to teaching.",
            exampleNative = "Если новая работа не pan out, я вернусь к преподаванию.",
            pos = "phrase", semanticGroup = "phrasal_l3_outcomes", fillInBlankExclusions = listOf(41207L, 41221L, 41222L, 41224L, 41225L),
            fillInBlankDistractors = listOf("speak up", "set off", "show off", "hurry up", "grow up", "hang up", "sit down", "get dressed", "log in", "cheer up", "stand up", "lie down", "eat out", "calm down", "check in"),
            quizConflicts = listOf(41221L, 41222L, 41207L)),

        WordEntity(id = 41224, setId = 412, languagePair = "en-ru", rarity = "RARE",
            original = "fall through", transliteration = "[fɔl θru]", translation = "сорваться, провалиться (о плане)",
            definition = "To fail to happen or to be completed as planned.",
            definitionNative = "Не состояться или не завершиться так, как было задумано.",
            example = "Our holiday plans may fall through if Dad can't get time off.",
            exampleNative = "Наши планы на отпуск могут fall through, если папа не сможет взять выходные.",
            pos = "phrase", semanticGroup = "phrasal_l3_outcomes", fillInBlankExclusions = listOf(41221L, 41222L, 41223L, 41225L),
            fillInBlankDistractors = listOf("fall asleep", "fall over", "fall in love", "run away", "set off", "hang up", "get dressed", "log out", "show off", "sit down", "lie down", "stand up", "eat out", "cheer up", "speak up"),
            quizConflicts = listOf(41216L, 41211L)),

        WordEntity(id = 41225, setId = 412, languagePair = "en-ru", rarity = "RARE",
            original = "come around", transliteration = "[kʌm əˈraʊnd]", translation = "передумать и согласиться",
            definition = "To change your opinion and start agreeing with someone after thinking about it.",
            definitionNative = "Сначала быть против, а потом постепенно принять чужую точку зрения.",
            example = "She hates our idea now, but I'm sure she'll come around in the end.",
            exampleNative = "Сейчас ей не нравится наша идея, но я уверен, что в конце концов она come around.",
            pos = "phrase", semanticGroup = "phrasal_l3_outcomes", fillInBlankExclusions = listOf(41221L, 41222L, 41223L, 41224L),
            fillInBlankDistractors = listOf("pass out", "stand up", "fall over", "sign out", "hang up", "dress up", "log out", "lie down", "get dressed", "check in", "line up", "stay up", "eat out", "sit down", "wash up"),
            quizConflicts = listOf(41216L, 41217L, 41218L)),
    )
}
