package com.example.kartonki.data

import com.example.kartonki.data.db.entity.WordEntity
import com.example.kartonki.data.db.entity.WordSetEntity

/**
 * English vocabulary — Философия (level 2, продвинутый).
 *
 * Set 342: «Философия» — продвинутая лексика философских разговоров:
 * этика и мораль, концепты сознания, базовые течения мысли, моральные дилеммы.
 *
 * Распределение редкости: 20 UNCOMMON + 5 RARE — два смежных уровня шкалы;
 * UNCOMMON преобладает (level 2 = продвинутый, A2-B1).
 *
 * Дополняет уже существующие сеты темы «Философия»:
 *   - Set 87  (WordDataEnglish.kt + WordDataEnglishExpanded.kt) — L3 UNCOMMON/RARE,
 *     логика и аргументация (fallacy, syllogism, ad hominem, ...).
 *   - Set 258 (WordDataEnglishBatch5.kt)                       — L4 RARE/EPIC,
 *     профессиональная философия (ontology, deontology, hermeneutics, ...).
 *   - Set 83  (WordDataEnglish.kt)                             — L5 EPIC/LEGENDARY,
 *     "Влияние, рост и изменения" (burgeon, proliferate, ramify, ...).
 *
 * Параллельный сет уровня 1 — set 341 — берёт на себя A1: truth, lie, life,
 * death, mind, heart, soul, dream — поэтому в L2 эти слова не использованы.
 *
 * SemanticGroups (5 × 5):
 *   philosophy_ethics          — morality, justice, duty, dignity, conscience
 *   philosophy_consciousness   — logic, wisdom, awareness, identity, purpose
 *   philosophy_directions      — religion, faith, freedom, equality, belief
 *   philosophy_reasoning       — reflect, interpret, ponder, debate, analyze
 *   philosophy_concepts        — meaning, value, ignorance, integrity, honesty
 *
 * Word IDs: 34201..34225 (setId × 100 + position).
 */
object WordDataEnglishPhilosophyL2 {

    val sets: List<WordSetEntity> = listOf(
        WordSetEntity(
            id = 342, name = "Философия",
            description = "Продвинутая лексика философских разговоров: этические вопросы, базовые направления мысли, моральные дилеммы",
            languagePair = "en-ru",
            topic = "Философия", level = 2),
    )

    val words: List<WordEntity> = listOf(

        // ── philosophy_ethics (5) ─────────────────────────────────────────

        WordEntity(id = 34201, setId = 342, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "morality", transliteration = "[məˈræləti]", translation = "мораль / нравственность",
            definition = "A set of ideas about what is right or wrong in how people behave.",
            definitionNative = "Совокупность представлений о правильном и неправильном в поведении людей.",
            example = "Whether it is wrong to steal for a hungry child is a question of morality.",
            exampleNative = "Плохо ли красть ради голодного ребёнка — это вопрос morality.",
            pos = "noun", semanticGroup = "philosophy_ethics", fillInBlankExclusions = listOf(34202L, 34203L, 34204L, 34205L, 34206L, 34207L, 34208L, 34209L, 34210L, 34211L, 34212L, 34213L, 34214L, 34215L, 34219L, 34221L, 34222L, 34223L, 34224L, 34225L),
            fillInBlankDistractors = listOf("beauty", "luck", "patience", "curiosity", "talent", "creativity", "memory", "weather", "geography", "speed", "grammar", "fashion", "punctuation", "architecture", "gravity", "arithmetic", "chemistry"),
            quizConflicts = listOf(34211L, 34215L, 34222L, 34224L, 34225L, 34202L, 34203L, 34205L)),

        WordEntity(id = 34202, setId = 342, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "justice", transliteration = "[ˈʤʌstɪs]", translation = "правосудие / справедливость",
            definition = "Fair treatment based on laws and the idea of giving each person their due.",
            definitionNative = "Порядок, при котором каждый по закону получает то, что заслужил.",
            example = "The victim's family wanted the killer punished — they demanded justice.",
            exampleNative = "Семья жертвы хотела, чтобы убийцу наказали, — она требовала justice.",
            pos = "noun", semanticGroup = "philosophy_ethics", fillInBlankExclusions = listOf(34201L, 34203L, 34204L, 34205L, 34208L, 34209L, 34211L, 34213L, 34214L),
            quizConflicts = listOf(34224L, 34201L, 34225L, 34214L),
            fillInBlankDistractors = listOf("logic", "wisdom", "ignorance", "beauty", "curiosity", "friendship", "laziness", "boredom", "happiness", "romance", "comfort", "luck", "creativity", "applause", "entertainment", "talent", "loneliness")),

        WordEntity(id = 34203, setId = 342, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "duty", transliteration = "[ˈdjuːti]", translation = "долг / обязанность",
            definition = "Something you feel you must do because of your role or moral rules.",
            definitionNative = "То, что нужно сделать, даже если не хочется: этого требует твоя роль или работа.",
            example = "It is a lifeguard's duty to save anyone who is drowning.",
            exampleNative = "Спасать любого, кто тонет, — это duty спасателя.",
            pos = "noun", semanticGroup = "philosophy_ethics", fillInBlankExclusions = listOf(34201L, 34202L, 34204L, 34205L, 34210L),
            fillInBlankDistractors = listOf("opinion", "excuse", "punishment", "weakness", "reward", "fault", "mistake", "secret", "crime", "salary", "joke", "luxury", "failure", "trick", "discovery", "adventure", "illness"),
            quizConflicts = listOf(34201L, 34210L, 34205L, 34222L)),

        WordEntity(id = 34204, setId = 342, languagePair = "en-ru", rarity = "RARE",
            original = "dignity", transliteration = "[ˈdɪɡnəti]", translation = "достоинство",
            definition = "The quality of being worthy of respect — by yourself and by others.",
            definitionNative = "Спокойное уважение к себе, которое чувствуют и окружающие.",
            example = "When the crowd insulted him, he did not shout back but left with dignity.",
            exampleNative = "Когда толпа оскорбляла его, он не стал кричать в ответ, а ушёл с dignity.",
            pos = "noun", semanticGroup = "philosophy_ethics", fillInBlankExclusions = listOf(34201L, 34202L, 34203L, 34205L, 34206L, 34207L, 34208L, 34210L, 34212L, 34215L, 34224L, 34225L),
            fillInBlankDistractors = listOf("greed", "ignorance", "vanity", "cruelty", "rudeness", "justice", "equality", "laziness", "panic", "hunger", "clumsiness", "logic", "hysteria", "poverty", "chaos", "luxury", "popularity", "religion"),
            quizConflicts = listOf(34224L, 34225L, 34209L, 34222L)),

        WordEntity(id = 34205, setId = 342, languagePair = "en-ru", rarity = "RARE",
            original = "conscience", transliteration = "[ˈkɒnʃəns]", translation = "совесть",
            definition = "The inner voice that tells you whether your actions are right or wrong.",
            definitionNative = "Внутренний голос, подсказывающий, хорошо или плохо то, что ты делаешь.",
            example = "He returned the stolen money because his conscience would not let him sleep.",
            exampleNative = "Он вернул украденные деньги, потому что conscience не давала ему спать.",
            pos = "noun", semanticGroup = "philosophy_ethics", fillInBlankExclusions = listOf(34201L, 34202L, 34203L, 34204L, 34212L, 34215L, 34224L, 34225L),
            quizConflicts = listOf(34208L, 34224L, 34225L, 34201L, 34203L),
            fillInBlankDistractors = listOf("logic", "wisdom", "freedom", "ignorance", "courage", "equality", "appetite", "laziness", "beauty", "talent", "luck", "humour", "vocabulary", "fame", "intelligence", "elegance", "handwriting", "politeness")),

        // ── philosophy_consciousness (5) ──────────────────────────────────

        WordEntity(id = 34206, setId = 342, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "logic", transliteration = "[ˈlɒʤɪk]", translation = "логика",
            definition = "An orderly way of thinking where each step follows from the last.",
            definitionNative = "Стройный способ мыслить, где каждый шаг вытекает из предыдущего.",
            example = "Sherlock Holmes solves crimes with cold logic, not with lucky guesses.",
            exampleNative = "Шерлок Холмс раскрывает преступления с помощью холодной logic, а не удачных догадок.",
            pos = "noun", semanticGroup = "philosophy_consciousness", fillInBlankExclusions = listOf(34207L, 34208L, 34209L, 34210L),
            fillInBlankDistractors = listOf("faith", "ignorance", "superstition", "sympathy", "kindness", "generosity", "magic", "music", "beauty", "romance", "prayer", "humour", "laziness", "poetry", "gossip", "hospitality", "gratitude", "sadness", "friendship"),
            quizConflicts = listOf(34207L)),

        WordEntity(id = 34207, setId = 342, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "wisdom", transliteration = "[ˈwɪzdəm]", translation = "мудрость",
            definition = "Deep understanding of life that comes from experience and clear thinking.",
            definitionNative = "Глубокое понимание жизни, добытое опытом и ясным размышлением.",
            example = "People came to the old man for advice and respected his wisdom.",
            exampleNative = "Люди приходили к старику за советом и уважали его wisdom.",
            pos = "noun", semanticGroup = "philosophy_consciousness", fillInBlankExclusions = listOf(34206L, 34208L, 34209L, 34210L, 34212L, 34215L),
            fillInBlankDistractors = listOf("ignorance", "greed", "cruelty", "stupidity", "cowardice", "vanity", "jealousy", "poverty", "laziness", "beauty", "appetite", "loneliness", "handwriting", "hunger", "rudeness", "clumsiness", "absence", "anger", "boredom"),
            quizConflicts = listOf(34208L, 34206L)),

        WordEntity(id = 34208, setId = 342, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "awareness", transliteration = "[əˈweənəs]", translation = "осведомлённость / осознание",
            definition = "The state of noticing something and understanding what it means for you.",
            definitionNative = "Состояние, когда ты замечаешь, что происходит, и понимаешь, чем это для тебя важно.",
            example = "Posters in schools raise awareness of the dangers of smoking.",
            exampleNative = "Плакаты в школах повышают awareness об опасностях курения.",
            pos = "noun", semanticGroup = "philosophy_consciousness", fillInBlankExclusions = listOf(34206L, 34207L, 34209L, 34210L, 34223L),
            fillInBlankDistractors = listOf("ignorance", "wisdom", "honesty", "identity", "justice", "dignity", "freedom", "silence", "equality", "politeness", "laziness", "boredom", "memory", "friendship", "patience", "courage", "enjoyment", "imagination", "happiness"),
            quizConflicts = listOf(34209L, 34221L, 34205L, 34207L)),

        WordEntity(id = 34209, setId = 342, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "identity", transliteration = "[aɪˈdɛntəti]", translation = "личность",
            definition = "Who a person really is — their name, roots, character and habits.",
            definitionNative = "Всё, что делает человека именно собой: имя, корни, характер и привычки.",
            example = "The spy used a false name to hide his identity.",
            exampleNative = "Шпион пользовался чужим именем, чтобы скрыть свою identity.",
            pos = "noun", semanticGroup = "philosophy_consciousness", fillInBlankExclusions = listOf(34201L, 34206L, 34207L, 34208L, 34210L, 34215L, 34222L),
            quizConflicts = listOf(34208L, 34204L),
            fillInBlankDistractors = listOf("anger", "sadness", "courage", "jealousy", "curiosity", "loneliness", "boredom", "appetite", "hunger", "laziness", "headache", "furniture", "cough", "happiness", "garden", "bicycle", "tattoo")),

        WordEntity(id = 34210, setId = 342, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "purpose", transliteration = "[ˈpɜːpəs]", translation = "цель / смысл (жизни, дела)",
            definition = "The reason why you do something or why something exists at all.",
            definitionNative = "То, ради чего ты что-то предпринимаешь или ради чего нечто существует.",
            example = "The main purpose of a smoke alarm is to warn people about fire.",
            exampleNative = "Главная purpose пожарной сигнализации — предупреждать людей о пожаре.",
            pos = "noun", semanticGroup = "philosophy_consciousness", fillInBlankExclusions = listOf(34201L, 34203L, 34206L, 34207L, 34208L, 34209L, 34211L, 34212L, 34213L, 34215L, 34221L, 34222L),
            fillInBlankDistractors = listOf("cause", "origin", "belief", "wisdom", "freedom", "identity", "mistake", "colour", "owner", "inventor", "shape", "price", "enemy", "temperature", "size", "buyer", "weight"),
            quizConflicts = listOf(34203L, 34221L, 34222L)),

        // ── philosophy_directions (5) ─────────────────────────────────────

        WordEntity(id = 34211, setId = 342, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "religion", transliteration = "[rɪˈlɪʤən]", translation = "религия",
            definition = "A system of beliefs and rituals built around a god or sacred power.",
            definitionNative = "Система верований и обрядов, выстроенная вокруг бога или священной силы.",
            example = "The religion of ancient Egypt had many gods, such as Ra and Osiris.",
            exampleNative = "В religion Древнего Египта было много богов, например Ра и Осирис.",
            pos = "noun", semanticGroup = "philosophy_directions", fillInBlankExclusions = listOf(34201L, 34202L, 34203L, 34204L, 34205L, 34206L, 34207L, 34208L, 34209L, 34210L, 34212L, 34213L, 34214L, 34215L, 34219L, 34221L, 34222L, 34223L, 34224L, 34225L),
            fillInBlankDistractors = listOf("justice", "wisdom", "freedom", "logic", "language", "medicine", "climate", "cuisine", "army", "geography", "economy", "weather", "agriculture", "capital", "coast", "soil", "trade", "desert"),
            quizConflicts = listOf(34201L, 34212L, 34215L)),

        WordEntity(id = 34212, setId = 342, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "faith", transliteration = "[feɪθ]", translation = "вера (в людей, в идею)",
            definition = "Strong trust in someone or something, even when there is no proof.",
            definitionNative = "Готовность полагаться на кого-то или что-то, даже когда доказательств нет.",
            example = "Her coach never lost faith in her, even after five defeats.",
            exampleNative = "Её тренер никогда не терял faith в неё, даже после пяти поражений.",
            pos = "noun", semanticGroup = "philosophy_directions", fillInBlankExclusions = listOf(34211L, 34213L, 34214L, 34215L),
            fillInBlankDistractors = listOf("wisdom", "justice", "freedom", "honesty", "dignity", "courage", "equality", "money", "weight", "logic", "sleep", "memory", "beauty", "fear", "hunger", "luck", "silence", "ignorance", "humour"),
            quizConflicts = listOf(34211L, 34222L, 34215L)),

        WordEntity(id = 34213, setId = 342, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "freedom", transliteration = "[ˈfriːdəm]", translation = "свобода",
            definition = "The state of being able to choose and act without being held back.",
            definitionNative = "Возможность самому решать, что делать, без запретов и принуждения.",
            example = "After twenty years in prison, he enjoyed his first day of freedom.",
            exampleNative = "После двадцати лет в тюрьме он наслаждался своим первым днём freedom.",
            pos = "noun", semanticGroup = "philosophy_directions", fillInBlankExclusions = listOf(34201L, 34202L, 34203L, 34204L, 34205L, 34209L, 34211L, 34212L, 34214L, 34215L),
            fillInBlankDistractors = listOf("slavery", "obedience", "equality", "duty", "wisdom", "honesty", "morality", "ignorance", "logic", "poverty", "boredom", "punishment", "hunger", "loneliness", "danger", "illness", "homework", "grief"),
            quizConflicts = listOf(34214L)),

        WordEntity(id = 34214, setId = 342, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "equality", transliteration = "[ɪˈkwɒləti]", translation = "равенство",
            definition = "The state where every person has the same rights and chances in life.",
            definitionNative = "Положение, при котором у всех людей одинаковые права и возможности.",
            example = "They split all the housework fifty-fifty because they believe in equality.",
            exampleNative = "Они делят всю работу по дому пополам, потому что верят в equality.",
            pos = "noun", semanticGroup = "philosophy_directions", fillInBlankExclusions = listOf(34202L, 34204L, 34208L, 34211L, 34212L, 34213L, 34215L),
            fillInBlankDistractors = listOf("ignorance", "slavery", "cruelty", "jealousy", "greed", "fate", "vanity", "magic", "luck", "laziness", "beauty", "astrology", "violence", "luxury", "revenge", "privacy", "punctuality"),
            quizConflicts = listOf(34202L, 34213L)),

        WordEntity(id = 34215, setId = 342, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "belief", transliteration = "[bɪˈliːf]", translation = "убеждение / мнение",
            definition = "A firm view that something is true, even without final proof.",
            definitionNative = "Мысль, в которой человек твёрдо уверен, даже если не может её доказать.",
            example = "It was Grandma's firm belief that onions cure every cold.",
            exampleNative = "У бабушки было твёрдое belief, что лук лечит любую простуду.",
            pos = "noun", semanticGroup = "philosophy_directions", fillInBlankExclusions = listOf(34211L, 34212L, 34213L, 34214L, 34222L),
            quizConflicts = listOf(34201L, 34211L, 34212L, 34222L),
            fillInBlankDistractors = listOf("regret", "doubt", "decision", "demand", "agreement", "excuse", "order", "threat", "request", "confession", "apology", "achievement", "command", "recipe", "joke")),

        // ── philosophy_reasoning (5) ──────────────────────────────────────

        WordEntity(id = 34216, setId = 342, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "reflect", transliteration = "[rɪˈflɛkt]", translation = "размышлять (над вопросом)",
            definition = "To think calmly and deeply about something for a long time.",
            definitionNative = "Спокойно и глубоко думать о чём-то на протяжении долгого времени.",
            example = "On New Year's Eve she likes to sit quietly and reflect on the past year.",
            exampleNative = "В канун Нового года она любит тихо посидеть и reflect о прошедшем годе.",
            pos = "verb", semanticGroup = "philosophy_reasoning", fillInBlankExclusions = listOf(34217L, 34218L, 34219L, 34220L),
            fillInBlankDistractors = listOf("insist", "depend", "rely", "agree", "vote", "call", "spy", "jump", "knock", "step", "sleep", "lean", "climb", "dance", "smile", "stand", "bet", "gamble"),
            quizConflicts = listOf(34218L, 34219L, 34220L)),

        WordEntity(id = 34217, setId = 342, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "interpret", transliteration = "[ɪnˈtɜːprət]", translation = "толковать / истолковывать",
            definition = "To explain the deeper meaning of a text, sign or another person's actions.",
            definitionNative = "Объяснять скрытый смысл текста, знака или чужих поступков.",
            example = "Some people try to interpret their dreams to learn what they mean.",
            exampleNative = "Некоторые люди пытаются interpret свои сны, чтобы узнать, что они значат.",
            pos = "verb", semanticGroup = "philosophy_reasoning", fillInBlankExclusions = listOf(34216L, 34218L, 34219L, 34220L),
            quizConflicts = listOf(34220L),
            fillInBlankDistractors = listOf("ignore", "forget", "invent", "avoid", "refuse", "imitate", "hide", "sell", "borrow", "steal", "lose", "cancel", "destroy", "escape", "delay", "punish", "decorate", "shorten")),

        WordEntity(id = 34218, setId = 342, languagePair = "en-ru", rarity = "RARE",
            original = "ponder", transliteration = "[ˈpɒndə]", translation = "обдумывать / взвешивать (мысль)",
            definition = "To weigh an idea slowly in your mind, turning it from side to side.",
            definitionNative = "Долго и медленно крутить идею в уме, рассматривая её со всех сторон.",
            example = "The chess player took ten minutes to ponder his next move.",
            exampleNative = "Шахматисту понадобилось десять минут, чтобы ponder свой следующий ход.",
            pos = "verb", semanticGroup = "philosophy_reasoning", fillInBlankExclusions = listOf(34216L, 34217L, 34219L, 34220L),
            fillInBlankDistractors = listOf("regret", "forget", "ignore", "forgive", "deny", "obey", "refuse", "celebrate", "repeat", "borrow", "steal", "punish", "repair", "decorate", "greet", "lend", "interrupt"),
            quizConflicts = listOf(34216L, 34220L)),

        WordEntity(id = 34219, setId = 342, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "debate", transliteration = "[dɪˈbeɪt]", translation = "дискутировать / спорить публично",
            definition = "To discuss a topic in public where two or more people give opposing views.",
            definitionNative = "Открыто разбирать тему, когда несколько людей высказывают противоположные взгляды.",
            example = "In the school club, two teams debate a new topic and judges pick the winner.",
            exampleNative = "В школьном клубе две команды debate на новую тему, а судьи выбирают победителя.",
            pos = "verb", semanticGroup = "philosophy_reasoning", fillInBlankExclusions = listOf(34216L, 34217L, 34218L, 34220L),
            fillInBlankDistractors = listOf("ignore", "forget", "avoid", "deny", "obey", "forgive", "trust", "celebrate", "punish", "borrow", "inherit", "repair", "cook", "decorate", "rescue", "steal", "greet", "worship"),
            quizConflicts = listOf(34216L, 34220L)),

        WordEntity(id = 34220, setId = 342, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "analyse", transliteration = "[ˈænəlaɪz]", translation = "анализировать (мысль, текст)",
            definition = "To break an idea into parts so you can study how each one works.",
            definitionNative = "Раскладывать идею на части, чтобы изучить, как устроена каждая из них.",
            example = "In class we analyse each poem line by line to understand it better.",
            exampleNative = "На уроке мы analyse каждое стихотворение строку за строкой, чтобы лучше его понять.",
            pos = "verb", semanticGroup = "philosophy_reasoning", fillInBlankExclusions = listOf(34216L, 34217L, 34218L, 34219L),
            fillInBlankDistractors = listOf("ignore", "forget", "avoid", "deny", "refuse", "erase", "invent", "destroy", "hide", "burn", "borrow", "steal", "decorate", "celebrate", "punish", "forgive", "sell", "worship", "cancel"),
            quizConflicts = listOf(34216L, 34217L, 34218L, 34219L)),

        // ── philosophy_concepts (5) ───────────────────────────────────────

        WordEntity(id = 34221, setId = 342, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "meaning", transliteration = "[ˈmiːnɪŋ]", translation = "смысл / значение",
            definition = "The idea or message that a word, sign or story carries.",
            definitionNative = "То, что сообщает нам слово, знак или история.",
            example = "If you do not know a word, look up its meaning in a dictionary.",
            exampleNative = "Если не знаешь слова, посмотри его meaning в словаре.",
            pos = "noun", semanticGroup = "philosophy_concepts", fillInBlankExclusions = listOf(34201L, 34202L, 34204L, 34206L, 34207L, 34208L, 34210L, 34222L, 34223L, 34224L, 34225L),
            quizConflicts = listOf(34208L, 34210L, 34222L),
            fillInBlankDistractors = listOf("wisdom", "dignity", "duty", "conscience", "beauty", "freedom", "colour", "weight", "price", "owner", "taste", "smell", "temperature", "speed", "height", "salary", "neighbour", "mood")),

        WordEntity(id = 34222, setId = 342, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "value", transliteration = "[ˈvæljuː]", translation = "ценность (моральная)",
            definition = "An important principle a person or group considers worthy and lasting.",
            definitionNative = "Важный принцип, которым человек или семья дорожит и руководствуется в жизни.",
            example = "Respect for older people is an important value in our family.",
            exampleNative = "Уважение к старшим — важная value в нашей семье.",
            pos = "noun", semanticGroup = "philosophy_concepts", fillInBlankExclusions = listOf(34203L, 34215L, 34221L, 34223L, 34224L),
            quizConflicts = listOf(34210L, 34212L, 34215L, 34221L, 34224L, 34225L, 34201L, 34203L, 34204L),
            fillInBlankDistractors = listOf("mistake", "debt", "punishment", "danger", "doubt", "weakness", "meal", "price", "holiday", "game", "toy", "journey", "hobby", "coin", "sport", "building", "invention", "accident", "disease")),

        WordEntity(id = 34223, setId = 342, languagePair = "en-ru", rarity = "RARE",
            original = "ignorance", transliteration = "[ˈɪɡnərəns]", translation = "невежество / незнание",
            definition = "A lack of knowledge about something you really should know.",
            definitionNative = "Нехватка образования или сведений о чём-то важном.",
            example = "He thought whales were fish, and the class laughed at his ignorance.",
            exampleNative = "Он думал, что киты — это рыбы, и класс смеялся над его ignorance.",
            pos = "noun", semanticGroup = "philosophy_concepts", fillInBlankExclusions = listOf(34207L, 34221L, 34222L, 34224L, 34225L),
            fillInBlankDistractors = listOf("wisdom", "dignity", "freedom", "conscience", "justice", "courage", "equality", "beauty", "generosity", "talent", "fame", "patience", "politeness", "wealth", "health", "loyalty", "strength")),

        WordEntity(id = 34224, setId = 342, languagePair = "en-ru", rarity = "RARE",
            original = "integrity", transliteration = "[ɪnˈtɛɡrəti]", translation = "порядочность / неподкупность",
            definition = "A firm habit of acting by your principles even when it costs you a lot.",
            definitionNative = "Твёрдая привычка поступать по своим принципам, даже если это дорого тебе обходится.",
            example = "The judge refused every secret gift, so people trusted his integrity.",
            exampleNative = "Судья отказывался от любых тайных подарков, поэтому люди доверяли его integrity.",
            pos = "noun", semanticGroup = "philosophy_concepts", fillInBlankExclusions = listOf(34201L, 34204L, 34206L, 34207L, 34221L, 34222L, 34223L, 34225L),
            fillInBlankDistractors = listOf("ignorance", "greed", "cruelty", "vanity", "cowardice", "selfishness", "arrogance", "laziness", "jealousy", "poverty", "clumsiness", "loneliness", "rudeness", "boredom", "hunger", "corruption", "curiosity", "foolishness"),
            quizConflicts = listOf(34222L, 34225L, 34201L, 34202L, 34204L, 34205L)),

        WordEntity(id = 34225, setId = 342, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "honesty", transliteration = "[ˈɒnəsti]", translation = "честность",
            definition = "The habit of telling the truth and never trying to trick the other person.",
            definitionNative = "Привычка говорить правду и никогда не пытаться обмануть собеседника.",
            example = "I told Mum that I broke the vase, and she thanked me for my honesty.",
            exampleNative = "Я рассказал маме, что разбил вазу, и она поблагодарила меня за honesty.",
            pos = "noun", semanticGroup = "philosophy_concepts", fillInBlankExclusions = listOf(34201L, 34206L, 34212L, 34215L, 34221L, 34222L, 34223L, 34224L),
            fillInBlankDistractors = listOf("greed", "cruelty", "ignorance", "selfishness", "cowardice", "vanity", "freedom", "laziness", "rudeness", "clumsiness", "jealousy", "beauty", "appetite", "poverty", "anger", "logic", "curiosity", "equality"),
            quizConflicts = listOf(34222L, 34224L, 34201L, 34202L, 34204L, 34205L)),
    )
}
