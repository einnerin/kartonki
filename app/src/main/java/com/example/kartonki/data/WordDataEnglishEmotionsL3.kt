package com.example.kartonki.data

import com.example.kartonki.data.db.entity.WordEntity
import com.example.kartonki.data.db.entity.WordSetEntity

/**
 * English vocabulary — Эмоции и чувства (level 3, углублённый).
 *
 * Set 362: «Эмоции и чувства: углублённый» — B2/C1-лексика тонких эмоциональных
 * состояний: тревожность, ностальгия, амбивалентные чувства, гордость и стыд,
 * субтильные оттенки переживаний.
 *
 * Распределение редкости: 13 RARE + 12 EPIC — два смежных уровня шкалы (B2→C1).
 *
 * Дополняет уже существующие L1 (set 360) и L2 (set 361) той же темы
 * «Эмоции и чувства» (создаются параллельно). Не пересекается с темой
 * «Психология» (set 28, 35, 36, 45, 53, 64, 70, 71, 81, 215, 334).
 *
 * Слова из этого сета не дублируют ни «Психология», ни L1/L2 «Эмоции и чувства»
 * (проверено grep по `original = "..."`). Кросс-темные пересечения с другими
 * темами (Повседневная жизнь, Философия) допустимы по политике проекта.
 *
 * SemanticGroups (5 × 5):
 *   emotions_anxiety       — trepidation, dread, apprehension, unease, jitters
 *   emotions_nostalgia     — homesickness, yearning, sentimental, wistful, reminisce
 *   emotions_pride_shame   — pride, humiliation, dignity, vanity, mortified
 *   emotions_complex       — bittersweet, ambivalent, conflicted, torn, inner peace
 *   emotions_subtle        — awe, contentment, serenity, restless, fidgety
 *
 * Все слова помечены `isFillInBlankSafe = false` — эмоции легко взаимозаменяемы
 * в произвольных контекстах, FILL_IN_BLANK pipeline покроет позже.
 *
 * Word IDs: 36201..36225 (setId × 100 + position).
 */
object WordDataEnglishEmotionsL3 {

    val sets: List<WordSetEntity> = listOf(
        WordSetEntity(
            id = 362, name = "Эмоции и чувства",
            description = "Углублённый: тонкие нюансы, ностальгия, амбивалентность, тревожность",
            languagePair = "en-ru",
            topic = "Эмоции и чувства", level = 3),
    )

    val words: List<WordEntity> = listOf(

        // ── emotions_anxiety (5) ─────────────────────────────────────────

        WordEntity(id = 36201, setId = 362, languagePair = "en-ru", rarity = "EPIC",
            original = "trepidation", transliteration = "[ˌtrɛpɪˈdeɪʃən]", translation = "трепет, боязливое волнение",
            definition = "A nervous fluttering feeling before something difficult or unknown.",
            definitionNative = "Внутренняя дрожь перед чем-то трудным или незнакомым.",
            example = "Afraid of bad news from the hospital, she opened the letter with trepidation.",
            exampleNative = "Боясь плохих новостей из больницы, она открыла письмо с trepidation.",
            pos = "noun", semanticGroup = "emotions_anxiety", fillInBlankExclusions = listOf(36202L, 36203L, 36204L, 36205L),
            fillInBlankDistractors = listOf("boredom", "nostalgia", "gratitude", "admiration", "amusement", "delight", "pride", "contempt", "envy", "joy", "tenderness", "generosity", "greed", "vanity", "enthusiasm", "jealousy", "satisfaction"),
            quizConflicts = listOf(36224L, 36202L, 36203L, 36204L, 36205L, 36221L)),

        WordEntity(id = 36202, setId = 362, languagePair = "en-ru", rarity = "RARE",
            original = "dread", transliteration = "[drɛd]", translation = "ужас, сильный страх",
            definition = "A heavy fear about something you know is coming — like an exam or surgery.",
            definitionNative = "Тяжёлое предчувствие плохого впереди — например, перед экзаменом или операцией.",
            example = "The thought of another painful operation filled him with dread.",
            exampleNative = "Мысль о ещё одной болезненной операции наполняла его чувством dread.",
            pos = "noun", semanticGroup = "emotions_anxiety", fillInBlankExclusions = listOf(36201L, 36203L, 36204L, 36205L, 36207L),
            fillInBlankDistractors = listOf("gratitude", "nostalgia", "pride", "delight", "joy", "amusement", "contentment", "admiration", "envy", "enthusiasm", "tenderness", "boredom", "jealousy", "vanity", "greed", "laziness", "generosity"),
            quizConflicts = listOf(36201L, 36203L, 36204L, 36205L)),

        WordEntity(id = 36203, setId = 362, languagePair = "en-ru", rarity = "EPIC",
            original = "apprehension", transliteration = "[ˌæprɪˈhɛnʃən]", translation = "опасение, тревожное предчувствие",
            definition = "A worried feeling that something might go wrong soon.",
            definitionNative = "Беспокойное ожидание, что вскоре может случиться что-то неприятное.",
            example = "Fearing another flood, the villagers watched the rising river with apprehension.",
            exampleNative = "Боясь нового наводнения, жители деревни смотрели на поднимающуюся реку с apprehension.",
            pos = "noun", semanticGroup = "emotions_anxiety", fillInBlankExclusions = listOf(36201L, 36202L, 36204L, 36205L),
            fillInBlankDistractors = listOf("gratitude", "nostalgia", "pride", "delight", "amusement", "admiration", "contentment", "enthusiasm", "boredom", "envy", "joy", "tenderness", "jealousy", "satisfaction", "affection", "greed", "generosity"),
            quizConflicts = listOf(36224L, 36201L, 36202L, 36204L, 36205L)),

        WordEntity(id = 36204, setId = 362, languagePair = "en-ru", rarity = "RARE",
            original = "unease", transliteration = "[ʌnˈiːz]", translation = "беспокойство, тревога",
            definition = "A vague feeling that something is wrong, though you can't say what.",
            definitionNative = "Смутное чувство, что что-то не так, хотя непонятно, что именно.",
            example = "A vague feeling of unease told her that someone was following her.",
            exampleNative = "Смутное чувство unease подсказывало ей, что за ней кто-то идёт.",
            pos = "noun", semanticGroup = "emotions_anxiety", fillInBlankExclusions = listOf(36201L, 36202L, 36203L, 36205L),
            fillInBlankDistractors = listOf("gratitude", "pride", "nostalgia", "boredom", "relief", "delight", "satisfaction", "contentment", "belonging", "triumph", "joy", "jealousy", "superiority", "freedom", "generosity", "tenderness", "comfort"),
            quizConflicts = listOf(36224L, 36225L, 36201L, 36202L, 36203L, 36205L)),

        WordEntity(id = 36205, setId = 362, languagePair = "en-ru", rarity = "EPIC",
            original = "jitters", transliteration = "[ˈdʒɪtərz]", translation = "мандраж, нервная дрожь",
            definition = "Shaky nervous feelings before a big moment — like a wedding or a flight.",
            definitionNative = "Тряска внутри перед важным событием — свадьбой, перелётом, выступлением.",
            example = "Drink some water and breathe slowly to calm your jitters before the big show.",
            exampleNative = "Выпей воды и дыши медленно, чтобы унять свои jitters перед большим выступлением.",
            pos = "noun", semanticGroup = "emotions_anxiety", fillInBlankExclusions = listOf(36201L, 36202L, 36203L, 36204L),
            fillInBlankDistractors = listOf("regrets", "memories", "ambitions", "beliefs", "talents", "compliments", "achievements", "habits", "virtues", "promises", "manners", "gestures", "freckles", "wrinkles", "reviews", "costumes", "lyrics", "speeches"),
            quizConflicts = listOf(36224L, 36225L, 36201L, 36202L, 36203L, 36204L)),

        // ── emotions_nostalgia (5) ────────────────────────────────────────

        WordEntity(id = 36206, setId = 362, languagePair = "en-ru", rarity = "RARE",
            original = "homesickness", transliteration = "[ˈhoʊmsɪknəs]", translation = "тоска по дому",
            definition = "A sad longing for the place where you grew up or once lived.",
            definitionNative = "Грустное томление по родному месту, где вырос или жил раньше.",
            example = "Far from his family, the young sailor cried with homesickness every night.",
            exampleNative = "Вдали от семьи молодой моряк каждую ночь плакал от homesickness.",
            pos = "noun", semanticGroup = "emotions_nostalgia", fillInBlankExclusions = listOf(36207L),
            fillInBlankDistractors = listOf("gratitude", "pride", "admiration", "delight", "amusement", "contempt", "curiosity", "enthusiasm", "laziness", "vanity", "greed", "generosity", "politeness", "optimism", "wisdom", "courage", "patience"),
            quizConflicts = listOf(36208L, 36209L, 36207L)),

        WordEntity(id = 36207, setId = 362, languagePair = "en-ru", rarity = "EPIC",
            original = "yearning", transliteration = "[ˈjɜːrnɪŋ]", translation = "томление, страстное желание",
            definition = "A deep aching wish for someone or something you can't easily reach.",
            definitionNative = "Глубокое щемящее влечение к кому-то или чему-то трудно достижимому.",
            example = "Dreaming of freedom, the prisoner gazed at the distant sea with yearning.",
            exampleNative = "Мечтая о свободе, заключённый смотрел на далёкое море с yearning.",
            pos = "noun", semanticGroup = "emotions_nostalgia", fillInBlankExclusions = listOf(36206L),
            fillInBlankDistractors = listOf("contempt", "disgust", "amusement", "boredom", "jealousy", "pity", "embarrassment", "remorse", "vanity", "suspicion", "irritation", "shame", "modesty", "hostility", "mockery", "guilt", "anger"),
            quizConflicts = listOf(36209L, 36206L)),

        WordEntity(id = 36208, setId = 362, languagePair = "en-ru", rarity = "RARE",
            original = "sentimental", transliteration = "[ˌsɛntɪˈmɛntəl]", translation = "сентиментальный",
            definition = "Easily moved by tender memories — old photos, songs, or family stories.",
            definitionNative = "Готовый прослезиться от старых фото, песен или семейных историй.",
            example = "Dad is so sentimental that he cries over old family photos.",
            exampleNative = "Папа такой sentimental, что плачет над старыми семейными фотографиями.",
            pos = "adjective", semanticGroup = "emotions_nostalgia", fillInBlankExclusions = listOf(36209L),
            fillInBlankDistractors = listOf("heartless", "indifferent", "practical", "cynical", "ruthless", "sarcastic", "arrogant", "confident", "punctual", "lazy", "clumsy", "stubborn", "ambitious", "greedy", "polite", "impatient", "strict", "witty"),
            quizConflicts = listOf(36216L, 36209L, 36210L, 36206L)),

        WordEntity(id = 36209, setId = 362, languagePair = "en-ru", rarity = "RARE",
            original = "wistful", transliteration = "[ˈwɪstfəl]", translation = "грустно-задумчивый",
            definition = "Quietly sad while thinking about something gone or out of reach.",
            definitionNative = "Тихо-печальный от мыслей о чём-то ушедшем или недостижимом.",
            example = "She gave a wistful sigh, remembering the happy days of her youth.",
            exampleNative = "Она издала wistful вздох, вспоминая счастливые дни своей молодости.",
            pos = "adjective", semanticGroup = "emotions_nostalgia", fillInBlankExclusions = listOf(36208L),
            fillInBlankDistractors = listOf("furious", "sarcastic", "hostile", "triumphant", "suspicious", "disgusted", "jealous", "nervous", "hungry", "cruel", "playful", "greedy", "bored", "mocking", "polite", "threatening"),
            quizConflicts = listOf(36206L, 36207L, 36208L, 36210L, 36216L)),

        WordEntity(id = 36210, setId = 362, languagePair = "en-ru", rarity = "EPIC",
            original = "reminisce", transliteration = "[ˌrɛmɪˈnɪs]", translation = "предаваться воспоминаниям",
            definition = "To talk or think warmly about happy times from long ago.",
            definitionNative = "С теплом говорить или думать о счастливых днях, которые давно прошли.",
            example = "At class reunions, old friends reminisce about the good times they had together.",
            exampleNative = "На встречах выпускников старые друзья reminisce о хороших временах, которые провели вместе.",
            pos = "verb", semanticGroup = "emotions_nostalgia",
            fillInBlankDistractors = listOf("complain", "worry", "panic", "apologise", "grumble", "moan", "whine", "fret", "protest", "enquire", "bicker", "quarrel", "negotiate", "sulk", "theorise", "hesitate", "dither"),
            quizConflicts = listOf(36208L, 36209L)),

        // ── emotions_pride_shame (5) ──────────────────────────────────────

        WordEntity(id = 36211, setId = 362, languagePair = "en-ru", rarity = "RARE",
            original = "pride", transliteration = "[praɪd]", translation = "гордость",
            definition = "A warm feeling of pleasure when you or your family did something good.",
            definitionNative = "Тёплая радость за свои успехи или за достижения близких.",
            example = "Dad's eyes shone with pride as his daughter received the gold medal.",
            exampleNative = "Глаза папы сияли от pride, когда его дочь получала золотую медаль.",
            pos = "noun", semanticGroup = "emotions_pride_shame", fillInBlankExclusions = listOf(36212L, 36213L, 36214L),
            quizConflicts = listOf(36222L, 36213L, 36214L),
            fillInBlankDistractors = listOf("envy", "shame", "jealousy", "guilt", "regret", "contempt", "embarrassment", "boredom", "fear", "pity", "hunger", "disgust", "anger", "homesickness", "hatred", "cruelty")),

        WordEntity(id = 36212, setId = 362, languagePair = "en-ru", rarity = "EPIC",
            original = "humiliation", transliteration = "[hjuːˌmɪliˈeɪʃən]", translation = "унижение",
            definition = "A burning shame from being made to look small in front of others.",
            definitionNative = "Жгучий стыд от того, что тебя выставили жалким перед другими.",
            example = "He never forgot the humiliation of being laughed at by the whole class.",
            exampleNative = "Он так и не забыл humiliation от того, что над ним смеялся весь класс.",
            pos = "noun", semanticGroup = "emotions_pride_shame", fillInBlankExclusions = listOf(36211L, 36213L, 36214L),
            fillInBlankDistractors = listOf("delight", "pride", "joy", "serenity", "triumph", "glory", "excitement", "boredom", "generosity", "thrill", "honour", "comfort", "luxury", "privilege", "laziness", "charm", "beauty", "freedom"),
            quizConflicts = listOf(36215L)),

        WordEntity(id = 36213, setId = 362, languagePair = "en-ru", rarity = "RARE",
            original = "dignity", transliteration = "[ˈdɪɡnəti]", translation = "достоинство",
            definition = "A calm, self-respecting way of carrying yourself even in hard moments.",
            definitionNative = "Спокойная манера держаться с уважением к себе даже в трудные минуты.",
            example = "Head held high, the defeated king accepted his fate with quiet dignity.",
            exampleNative = "С высоко поднятой головой побеждённый король принял свою судьбу со спокойным dignity.",
            pos = "noun", semanticGroup = "emotions_pride_shame", fillInBlankExclusions = listOf(36211L, 36212L, 36214L),
            quizConflicts = listOf(36211L, 36223L),
            fillInBlankDistractors = listOf("vanity", "jealousy", "embarrassment", "envy", "cowardice", "panic", "nostalgia", "shyness", "greed", "laziness", "cruelty", "hysteria", "boredom", "clumsiness", "gluttony", "enthusiasm")),

        WordEntity(id = 36214, setId = 362, languagePair = "en-ru", rarity = "RARE",
            original = "vanity", transliteration = "[ˈvænəti]", translation = "тщеславие",
            definition = "Too much love for one's looks or success — wanting others to admire you.",
            definitionNative = "Чрезмерная любовь к своей внешности или успеху, желание восхищения.",
            example = "He admired himself in every shop window out of pure vanity.",
            exampleNative = "Он любовался собой в каждой витрине из чистого vanity.",
            pos = "noun", semanticGroup = "emotions_pride_shame", fillInBlankExclusions = listOf(36211L, 36212L, 36213L),
            fillInBlankDistractors = listOf("modesty", "humility", "shyness", "remorse", "pity", "compassion", "gratitude", "sympathy", "kindness", "politeness", "generosity", "loyalty", "respect", "mercy", "duty", "hunger", "homesickness", "obedience"),
            quizConflicts = listOf(36211L)),

        WordEntity(id = 36215, setId = 362, languagePair = "en-ru", rarity = "EPIC",
            original = "mortified", transliteration = "[ˈmɔːrtɪfaɪd]", translation = "сгорающий со стыда",
            definition = "So embarrassed you wish you could disappear into the ground.",
            definitionNative = "Смущённый до того, что хочется провалиться сквозь землю.",
            example = "I was mortified when I accidentally called my teacher Mum in front of everyone.",
            exampleNative = "Я была mortified, когда случайно при всех назвала учительницу мамой.",
            pos = "adjective", semanticGroup = "emotions_pride_shame",
            fillInBlankDistractors = listOf("delighted", "proud", "relieved", "flattered", "thrilled", "overjoyed", "triumphant", "nostalgic", "bored", "jealous", "hungry", "sleepy", "grateful", "confident", "lazy", "optimistic", "sceptical", "impressed"),
            quizConflicts = listOf(36212L)),

        // ── emotions_complex (5) ──────────────────────────────────────────

        WordEntity(id = 36216, setId = 362, languagePair = "en-ru", rarity = "EPIC",
            original = "bittersweet", transliteration = "[ˌbɪtərˈswiːt]", translation = "горько-сладкий",
            definition = "Mixing happiness and sadness at once — like a graduation or a farewell.",
            definitionNative = "Дарящий радость и грусть одновременно, как выпускной или расставание с друзьями.",
            example = "Leaving school was bittersweet: she was happy to finish but sad to lose her friends.",
            exampleNative = "Прощание со школой было bittersweet: она радовалась, что закончила учёбу, но грустила, что теряет друзей.",
            pos = "adjective", semanticGroup = "emotions_complex", fillInBlankExclusions = listOf(36209L, 36217L, 36218L, 36219L),
            fillInBlankDistractors = listOf("hilarious", "terrifying", "humiliating", "shameful", "boring", "relaxing", "disastrous", "disgusting", "meaningless", "spicy", "tasteless", "illegal", "effortless", "pointless", "dull", "harmless", "forbidden", "monotonous"),
            quizConflicts = listOf(36208L, 36209L, 36218L, 36217L)),

        WordEntity(id = 36217, setId = 362, languagePair = "en-ru", rarity = "EPIC",
            original = "ambivalent", transliteration = "[æmˈbɪvələnt]", translation = "испытывающий противоречивые чувства",
            definition = "Pulled both ways at once — wanting and not wanting the same thing.",
            definitionNative = "Настроенный двояко: одного и того же одновременно и хочется, и не хочется.",
            example = "She was ambivalent about fame: she loved the attention but hated the crowds.",
            exampleNative = "Она была ambivalent по отношению к славе: любила внимание, но ненавидела толпы.",
            pos = "adjective", semanticGroup = "emotions_complex", fillInBlankExclusions = listOf(36216L, 36218L, 36219L),
            quizConflicts = listOf(36216L, 36218L, 36219L),
            fillInBlankDistractors = listOf("enthusiastic", "ecstatic", "furious", "overjoyed", "thrilled", "delighted", "indifferent", "apathetic", "certain", "ignorant", "confident", "knowledgeable", "fanatical", "adamant", "hopeful")),

        WordEntity(id = 36218, setId = 362, languagePair = "en-ru", rarity = "RARE",
            original = "conflicted", transliteration = "[kənˈflɪktɪd]", translation = "испытывающий внутренние противоречия",
            definition = "Stuck between two opposite choices that both feel partly right.",
            definitionNative = "Застрявший между двумя решениями, каждое из которых отчасти верно.",
            example = "She felt conflicted: telling the truth would hurt him, but lying seemed wrong too.",
            exampleNative = "Она чувствовала себя conflicted: правда ранила бы его, но и лгать казалось неправильным.",
            pos = "adjective", semanticGroup = "emotions_complex", fillInBlankExclusions = listOf(36216L, 36217L, 36219L),
            fillInBlankDistractors = listOf("relaxed", "proud", "delighted", "relieved", "carefree", "amused", "triumphant", "nostalgic", "bored", "sleepy", "hungry", "flattered", "confident", "grateful", "refreshed", "jealous", "cheerful"),
            quizConflicts = listOf(36216L, 36217L, 36219L)),

        WordEntity(id = 36219, setId = 362, languagePair = "en-ru", rarity = "RARE",
            original = "torn", transliteration = "[tɔːrn]", translation = "разрывающийся между двумя вариантами",
            definition = "Painfully unable to choose — your heart pulls you in two directions.",
            definitionNative = "Мучимый выбором: сердце тянет и туда, и сюда.",
            example = "Unable to choose between his mother and his wife, he felt completely torn.",
            exampleNative = "Не в силах выбрать между матерью и женой, он чувствовал себя совершенно torn.",
            pos = "adjective", semanticGroup = "emotions_complex", fillInBlankExclusions = listOf(36216L, 36217L, 36218L),
            fillInBlankDistractors = listOf("relaxed", "delighted", "carefree", "overjoyed", "relieved", "confident", "satisfied", "bored", "refreshed", "rested", "healthy", "flattered", "secure", "hungry", "safe", "comfortable", "fearless"),
            quizConflicts = listOf(36217L, 36218L)),

        WordEntity(id = 36220, setId = 362, languagePair = "en-ru", rarity = "RARE",
            original = "inner peace", transliteration = "[ˈɪnər piːs]", translation = "внутренний покой",
            definition = "A deep calm inside, holding firm no matter the chaos outside.",
            definitionNative = "Устойчивое равновесие ума, которое не рушится даже в шторм снаружи.",
            example = "Yoga and long quiet walks helped her let go of stress and find inner peace.",
            exampleNative = "Йога и долгие тихие прогулки помогли ей избавиться от стресса и обрести inner peace.",
            pos = "phrase", semanticGroup = "emotions_complex", fillInBlankExclusions = listOf(36223L),
            fillInBlankDistractors = listOf("deep shame", "bitter envy", "blind rage", "endless boredom", "painful regret", "silent contempt", "mutual hatred", "political power", "easy money", "public transport", "cheap accommodation", "instant fame", "hidden treasure", "lost property", "heavy traffic", "bad luck", "material wealth"),
            quizConflicts = listOf(36222L, 36223L)),

        // ── emotions_subtle (5) ───────────────────────────────────────────

        WordEntity(id = 36221, setId = 362, languagePair = "en-ru", rarity = "RARE",
            original = "awe", transliteration = "[ɔː]", translation = "благоговение, восторг",
            definition = "A breath-stopping wonder before something huge — mountains, the sea, a great song.",
            definitionNative = "Чувство, от которого замираешь перед чем-то огромным — горами, морем, звёздным небом.",
            example = "The hikers fell silent in awe as the giant waterfall came into view.",
            exampleNative = "Туристы замолчали в awe, когда показался гигантский водопад.",
            pos = "noun", semanticGroup = "emotions_subtle", fillInBlankExclusions = listOf(36222L, 36223L),
            quizConflicts = listOf(36201L),
            fillInBlankDistractors = listOf("boredom", "shame", "disgust", "embarrassment", "despair", "jealousy", "contempt", "anger", "pity", "grief", "protest", "sorrow", "guilt", "agony", "misery", "regret", "irritation")),

        WordEntity(id = 36222, setId = 362, languagePair = "en-ru", rarity = "RARE",
            original = "contentment", transliteration = "[kənˈtɛntmənt]", translation = "удовлетворённость",
            definition = "A quiet sense that life is enough right now — nothing more is needed.",
            definitionNative = "Тихое ощущение, что жизни сейчас хватает — большего не нужно.",
            example = "After a hearty dinner by the fire, Grandpa smiled with quiet contentment.",
            exampleNative = "После сытного ужина у камина дедушка улыбнулся с тихой contentment.",
            pos = "noun", semanticGroup = "emotions_subtle", fillInBlankExclusions = listOf(36221L, 36223L),
            fillInBlankDistractors = listOf("envy", "shame", "jealousy", "despair", "guilt", "remorse", "anxiety", "embarrassment", "panic", "disgust", "homesickness", "regret", "fury", "hostility", "boredom", "grief", "suspicion"),
            quizConflicts = listOf(36211L, 36220L, 36223L)),

        WordEntity(id = 36223, setId = 362, languagePair = "en-ru", rarity = "EPIC",
            original = "serenity", transliteration = "[səˈrɛnəti]", translation = "безмятежность",
            definition = "Deep stillness in the soul — like a lake on a windless morning.",
            definitionNative = "Глубокая тишина в душе — как озеро в безветренное утро.",
            example = "Far from the noisy city, the monks enjoy the serenity of their mountain monastery.",
            exampleNative = "Вдали от шумного города монахи наслаждаются serenity своего горного монастыря.",
            pos = "noun", semanticGroup = "emotions_subtle", fillInBlankExclusions = listOf(36221L, 36222L),
            fillInBlankDistractors = listOf("anxiety", "tension", "panic", "despair", "humiliation", "misery", "hysteria", "jealousy", "danger", "chaos", "cruelty", "hostility", "greed", "vanity", "rivalry", "bustle", "frenzy", "fury"),
            quizConflicts = listOf(36220L, 36213L, 36222L)),

        WordEntity(id = 36224, setId = 362, languagePair = "en-ru", rarity = "RARE",
            original = "restless", transliteration = "[ˈrɛstləs]", translation = "беспокойный, неугомонный",
            definition = "Unable to sit still or relax — full of nervous energy with no outlet.",
            definitionNative = "Неспособный усидеть на месте, полный нервной энергии без выхода.",
            example = "After a week stuck indoors, the children grew restless and longed to run outside.",
            exampleNative = "После недели взаперти дети стали restless и мечтали побегать на улице.",
            pos = "adjective", semanticGroup = "emotions_subtle", fillInBlankExclusions = listOf(36225L),
            fillInBlankDistractors = listOf("drowsy", "contented", "serene", "relaxed", "indifferent", "patient", "shy", "grateful", "obedient", "polite", "wealthy", "generous", "modest", "arrogant", "punctual", "confident", "thrifty", "humble"),
            quizConflicts = listOf(36225L, 36201L, 36203L, 36204L, 36205L)),

        WordEntity(id = 36225, setId = 362, languagePair = "en-ru", rarity = "EPIC",
            original = "fidgety", transliteration = "[ˈfɪdʒɪti]", translation = "ёрзающий, непоседливый",
            definition = "Making small nervous movements — tapping, shifting, twisting hands.",
            definitionNative = "Делающий мелкие нервные движения: то стучит пальцами, то теребит рукав.",
            example = "He's too fidgety to sit still: he keeps tapping his feet and clicking his pen.",
            exampleNative = "Он слишком fidgety, чтобы сидеть спокойно: всё время притопывает ногой и щёлкает ручкой.",
            pos = "adjective", semanticGroup = "emotions_subtle", fillInBlankExclusions = listOf(36224L),
            fillInBlankDistractors = listOf("calm", "relaxed", "serene", "placid", "patient", "drowsy", "sluggish", "sleepy", "lazy", "obedient", "polite", "wise", "modest", "shy", "motionless", "disciplined", "gentle", "thoughtful"),
            quizConflicts = listOf(36224L, 36204L, 36205L)),
    )
}
