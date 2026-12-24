package com.example.kartonki.data

import com.example.kartonki.data.db.entity.WordEntity
import com.example.kartonki.data.db.entity.WordSetEntity

/**
 * English vocabulary — Эмоции и чувства (level 2, продвинутый / A2-B1).
 *
 * Set 361: «Эмоции и чувства» — социальные и средние состояния:
 * смущение, благодарность, надежда, разочарование, поддержка близких.
 * Распределение редкости: 13 UNCOMMON + 12 RARE (спред 2, как требует level 2).
 *
 * Параллельный сет того же топика — set 360 «Эмоции и чувства» (level 1, основы).
 * Темы «Психология» (set 28, 35, 36, 45, 52, 53, 54, 64, 71, 81, 215, 334) —
 * другие темы en-ru, слова не пересекаются (проверено grep'ом по `original`).
 *
 * SemanticGroups (5 × 5):
 *   emotions_social      — awkward, shy, envy, insecure, isolated
 *   emotions_gratitude   — thankful, kindness, considerate, generosity, appreciative
 *   emotions_hope        — eager, wish, expectation, anticipation, longing
 *   emotions_disappoint  — upset, regret, disheartened, let down, remorse
 *   emotions_relations   — care, sympathy, soothe, reassure, uplift
 *
 * Word IDs: 36101..36125 (setId × 100 + position).
 *
 * Все слова помечены `isFillInBlankSafe = false` — exclusions добавит pipeline
 * после фиксации сета (см. `docs/claude/fill-in-blank-pipeline.md`).
 */
object WordDataEnglishEmotionsL2 {

    val sets: List<WordSetEntity> = listOf(
        WordSetEntity(
            id = 361, languagePair = "en-ru", orderIndex = 361,
            name = "Эмоции и чувства",
            description = "Социальные и средние состояния: смущение, благодарность, надежда, разочарование",
            topic = "Эмоции и чувства", level = 2),
    )

    val words: List<WordEntity> = listOf(

        // ── emotions_social (5) ───────────────────────────────────────────

        WordEntity(id = 36101, setId = 361, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "awkward", transliteration = "[ˈɔːkwərd]", translation = "неловкий",
            definition = "Making people feel uneasy — like the moment you spill coffee on a stranger.",
            definitionNative = "Смущающий и неуютный — как минута, когда пролил кофе на незнакомца.",
            example = "Nobody knew what to say, and the silence became awkward.",
            exampleNative = "Никто не знал, что сказать, и тишина стала awkward.",
            pos = "adjective", semanticGroup = "emotions_social", fillInBlankExclusions = listOf(36104L, 36105L, 36110L, 36111L, 36116L),
            quizConflicts = listOf(36104L, 36102L),
            fillInBlankDistractors = listOf("comfortable", "pleasant", "friendly", "cheerful", "happy", "joyful", "hopeful", "grateful", "relaxing", "romantic", "exciting", "generous", "cosy", "lively", "polite", "enjoyable", "amusing", "noisy")),

        WordEntity(id = 36102, setId = 361, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "shy", transliteration = "[ʃaɪ]", translation = "застенчивый",
            definition = "Quiet around new people — afraid to speak up or stand out in a group.",
            definitionNative = "Тихий с новыми людьми — боится заговорить или выделиться.",
            example = "My shy cousin always hides behind his mum when guests arrive.",
            exampleNative = "Мой shy двоюродный брат всегда прячется за маму, когда приходят гости.",
            pos = "adjective", semanticGroup = "emotions_social", fillInBlankExclusions = listOf(36101L, 36104L, 36105L, 36116L, 36118L),
            quizConflicts = listOf(36104L, 36105L, 36101L),
            fillInBlankDistractors = listOf("brave", "confident", "proud", "cheerful", "sociable", "outgoing", "talkative", "bold", "chatty", "friendly", "noisy", "bossy", "fearless", "lively", "self-confident", "daring", "adventurous")),

        WordEntity(id = 36103, setId = 361, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "envy", transliteration = "[ˈɛnvi]", translation = "зависть",
            definition = "A sour feeling when someone else has what you wish you had.",
            definitionNative = "Неприятное чувство, когда у другого есть то, чего хочется тебе.",
            example = "She looked at her sister's new car with envy and wanted one too.",
            exampleNative = "Она смотрела на новую машину сестры с envy и тоже хотела такую.",
            pos = "noun", semanticGroup = "emotions_social", fillInBlankExclusions = listOf(36117L, 36120L, 36122L),
            fillInBlankDistractors = listOf("pity", "guilt", "shame", "regret", "sympathy", "sorrow", "anger", "fear", "boredom", "disgust", "relief", "horror", "gratitude", "kindness", "patience", "grief", "remorse", "hatred"),
            quizConflicts = listOf(36112L, 36115L)),

        WordEntity(id = 36104, setId = 361, languagePair = "en-ru", rarity = "RARE",
            original = "insecure", transliteration = "[ˌɪnsɪˈkjʊr]", translation = "неуверенный в себе",
            definition = "Doubting yourself — afraid you are not good or smart enough.",
            definitionNative = "Сомневающийся в своих силах — боится, что недостаточно хорош или умён.",
            example = "He feels insecure about his looks and hides from every camera.",
            exampleNative = "Он чувствует себя insecure из-за своей внешности и прячется от каждой камеры.",
            pos = "adjective", semanticGroup = "emotions_social", fillInBlankExclusions = listOf(36101L, 36102L, 36105L, 36116L, 36118L),
            fillInBlankDistractors = listOf("confident", "proud", "happy", "relaxed", "calm", "pleased", "optimistic", "certain", "sure", "excited", "cheerful", "hopeful", "glad", "enthusiastic", "positive", "thrilled", "delighted"),
            quizConflicts = listOf(36101L, 36102L, 36105L, 36116L, 36118L)),

        WordEntity(id = 36105, setId = 361, languagePair = "en-ru", rarity = "RARE",
            original = "isolated", transliteration = "[ˈaɪsəleɪtɪd]", translation = "изолированный",
            definition = "Cut off from others — no friends nearby, no one to share the day with.",
            definitionNative = "Отрезанный от других — рядом нет друзей, не с кем даже поговорить.",
            example = "With no phone, no internet and no neighbours, she felt isolated.",
            exampleNative = "Без телефона, интернета и соседей она чувствовала себя isolated.",
            pos = "adjective", semanticGroup = "emotions_social", fillInBlankExclusions = listOf(36101L, 36102L, 36104L, 36116L, 36118L),
            quizConflicts = listOf(36102L, 36104L, 36115L, 36116L, 36118L),
            fillInBlankDistractors = listOf("popular", "sociable", "welcome", "included", "connected", "supported", "surrounded", "crowded", "guilty", "thankful", "flattered", "amused", "generous", "considerate", "famous")),

        // ── emotions_gratitude (5) ────────────────────────────────────────

        WordEntity(id = 36106, setId = 361, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "thankful", transliteration = "[ˈθæŋkfəl]", translation = "благодарный",
            definition = "Glad and warm inside because someone helped you or treated you well.",
            definitionNative = "Тронутый тем, что кто-то помог или был к нему добр.",
            example = "I'm thankful that nobody was hurt in the accident.",
            exampleNative = "Я thankful за то, что в аварии никто не пострадал.",
            pos = "adjective", semanticGroup = "emotions_gratitude", fillInBlankExclusions = listOf(36108L, 36110L),
            fillInBlankDistractors = listOf("angry", "sad", "sorry", "disappointed", "annoyed", "upset", "worried", "afraid", "scared", "frightened", "terrified", "jealous", "ashamed", "embarrassed", "furious", "unhappy", "irritated", "frustrated"),
            quizConflicts = listOf(36108L, 36110L)),

        WordEntity(id = 36107, setId = 361, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "kindness", transliteration = "[ˈkaɪndnəs]", translation = "доброта",
            definition = "Being warm and helpful to others — small acts that make someone's day better.",
            definitionNative = "Тепло и помощь другим — мелочи, которые делают чей-то день лучше.",
            example = "Thank you for your kindness — you helped me when nobody else did.",
            exampleNative = "Спасибо за твою kindness: ты помог мне, когда больше никто не помог.",
            pos = "noun", semanticGroup = "emotions_gratitude", fillInBlankExclusions = listOf(36109L),
            fillInBlankDistractors = listOf("cruelty", "selfishness", "rudeness", "greed", "jealousy", "envy", "anger", "laziness", "pride", "anxiety", "doubt", "sadness", "boredom", "ignorance", "hatred", "regret", "fear", "loneliness"),
            quizConflicts = listOf(36121L, 36122L, 36108L, 36109L)),

        WordEntity(id = 36108, setId = 361, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "considerate", transliteration = "[kənˈsɪdərət]", translation = "внимательный к другим",
            definition = "Thinking about other people's feelings before you speak or act.",
            definitionNative = "Думающий о чувствах окружающих, прежде чем что-то сказать или сделать.",
            example = "A considerate neighbour turns the music down when others are sleeping.",
            exampleNative = "Любой considerate сосед делает музыку тише, когда другие спят.",
            pos = "adjective", semanticGroup = "emotions_gratitude", fillInBlankExclusions = listOf(36106L, 36110L),
            quizConflicts = listOf(36106L, 36107L, 36109L, 36110L, 36121L, 36122L),
            fillInBlankDistractors = listOf("selfish", "rude", "thoughtless", "careless", "cruel", "mean", "nasty", "noisy", "greedy", "lazy", "jealous", "moody", "bossy", "stubborn", "grumpy", "nosy")),

        WordEntity(id = 36109, setId = 361, languagePair = "en-ru", rarity = "RARE",
            original = "generosity", transliteration = "[ˌʤɛnəˈrɑsəti]", translation = "щедрость",
            definition = "Willingness to give — time, money or help — without expecting anything back.",
            definitionNative = "Готовность отдавать — время, деньги, помощь — ничего не ожидая взамен.",
            example = "Thanks to her generosity, the poor family got food and clothes for free.",
            exampleNative = "Благодаря её generosity бедная семья бесплатно получила еду и одежду.",
            pos = "noun", semanticGroup = "emotions_gratitude", fillInBlankExclusions = listOf(36107L),
            quizConflicts = listOf(36107L, 36108L),
            fillInBlankDistractors = listOf("greed", "selfishness", "cruelty", "jealousy", "envy", "anger", "rudeness", "laziness", "pride", "boredom", "ignorance", "shyness", "hatred", "impatience", "sadness", "anxiety", "fear")),

        WordEntity(id = 36110, setId = 361, languagePair = "en-ru", rarity = "RARE",
            original = "appreciative", transliteration = "[əˈpriʃətɪv]", translation = "признательный",
            definition = "Showing that you value what someone did — through words, smiles or a thank you note.",
            definitionNative = "Умеющий показать, что ценит сделанное для него, — словами, улыбкой или запиской.",
            example = "The appreciative audience clapped for ten minutes after the concert.",
            exampleNative = "После концерта appreciative публика аплодировала десять минут.",
            pos = "adjective", semanticGroup = "emotions_gratitude", fillInBlankExclusions = listOf(36106L, 36108L),
            fillInBlankDistractors = listOf("bored", "disappointed", "indifferent", "hostile", "unhappy", "annoyed", "angry", "furious", "upset", "impatient", "silent", "sleepy", "empty", "jealous", "rude", "lonely", "shy", "nervous", "unfriendly"),
            quizConflicts = listOf(36106L, 36108L)),

        // ── emotions_hope (5) ─────────────────────────────────────────────

        WordEntity(id = 36111, setId = 361, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "eager", transliteration = "[ˈigər]", translation = "горящий желанием",
            definition = "Excited and ready — can hardly wait for something good to happen.",
            definitionNative = "Полный нетерпения — ждёт не дождётся чего-то хорошего.",
            example = "The new student is eager to learn and asks questions all the time.",
            exampleNative = "Новый ученик eager учиться и всё время задаёт вопросы.",
            pos = "adjective", semanticGroup = "emotions_hope",
            quizConflicts = listOf(36112L, 36114L, 36115L),
            fillInBlankDistractors = listOf("reluctant", "unwilling", "hesitant", "afraid", "ashamed", "embarrassed", "scared", "frightened", "terrified", "unlikely", "sad", "sorry", "upset", "shocked", "disappointed", "surprised")),

        WordEntity(id = 36112, setId = 361, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "wish", transliteration = "[wɪʃ]", translation = "желать / загадывать желание",
            definition = "To want something to come true — even if it seems unlikely right now.",
            definitionNative = "Хотеть, чтобы что-то сбылось — даже если это кажется маловероятным.",
            example = "Close your eyes and wish for something special before you blow out the candles.",
            exampleNative = "Закрой глаза и wish чего-то особенного, прежде чем задуть свечи.",
            pos = "verb", semanticGroup = "emotions_hope",
            fillInBlankDistractors = listOf("apologise", "argue", "fight", "shout", "compete", "vote", "pay", "shop", "work", "run", "apply", "queue", "train", "study", "campaign", "qualify"),
            quizConflicts = listOf(36103L, 36111L, 36113L, 36114L, 36115L)),

        WordEntity(id = 36113, setId = 361, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "expectation", transliteration = "[ˌɛkspɛkˈteɪʃən]", translation = "ожидание",
            definition = "A picture in your head of how something will turn out later.",
            definitionNative = "Представление о том, как всё сложится, — о работе, поездке или встрече.",
            example = "The reality was very different from my expectation, so I was disappointed.",
            exampleNative = "Реальность сильно отличалась от моего expectation, поэтому я был разочарован.",
            pos = "noun", semanticGroup = "emotions_hope", fillInBlankExclusions = listOf(36114L, 36115L),
            fillInBlankDistractors = listOf("regret", "gratitude", "envy", "remorse", "sympathy", "jealousy", "loneliness", "kindness", "generosity", "shyness", "apology", "habit", "advice", "punishment", "patience", "honesty", "weakness", "laziness", "silence"),
            quizConflicts = listOf(36112L, 36114L, 36115L)),

        WordEntity(id = 36114, setId = 361, languagePair = "en-ru", rarity = "RARE",
            original = "anticipation", transliteration = "[ænˌtɪsəˈpeɪʃən]", translation = "предвкушение",
            definition = "A pleasant tingle of waiting — counting the hours until something fun arrives.",
            definitionNative = "Приятное волнение, когда считаешь часы до чего-то весёлого.",
            example = "The children counted the days until the holiday with growing anticipation.",
            exampleNative = "Дети считали дни до каникул с растущим anticipation.",
            pos = "noun", semanticGroup = "emotions_hope", fillInBlankExclusions = listOf(36113L, 36115L),
            fillInBlankDistractors = listOf("regret", "disappointment", "envy", "gratitude", "remorse", "sympathy", "shame", "guilt", "pity", "indifference", "grief", "disgust", "hatred", "generosity", "sorrow", "confusion", "jealousy", "kindness"),
            quizConflicts = listOf(36112L, 36113L, 36115L, 36111L)),

        WordEntity(id = 36115, setId = 361, languagePair = "en-ru", rarity = "RARE",
            original = "longing", transliteration = "[ˈlɔŋɪŋ]", translation = "тоска / страстное желание",
            definition = "A deep soft ache for someone or somewhere far away — home, a person, the sea.",
            definitionNative = "Тихая глубокая боль от разлуки — с домом, человеком или морем.",
            example = "She missed home so much that she looked at old photos with longing.",
            exampleNative = "Она так скучала по дому, что смотрела на старые фотографии с longing.",
            pos = "noun", semanticGroup = "emotions_hope",
            fillInBlankDistractors = listOf("boredom", "indifference", "disgust", "envy", "anger", "fear", "hatred", "jealousy", "horror", "confusion", "greed", "suspicion", "contempt", "terror", "relief", "embarrassment", "shyness", "generosity"),
            quizConflicts = listOf(36103L, 36105L, 36111L, 36112L, 36113L, 36114L, 36117L)),

        // ── emotions_disappoint (5) ───────────────────────────────────────

        WordEntity(id = 36116, setId = 361, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "upset", transliteration = "[ʌpˈsɛt]", translation = "расстроенный",
            definition = "Feeling bad after something wrong happened — your voice may even shake a little.",
            definitionNative = "Огорчённый чем-то плохим — голос может даже дрогнуть.",
            example = "She was so upset about losing her ring that she cried all evening.",
            exampleNative = "Она была так upset из-за потери кольца, что плакала весь вечер.",
            pos = "adjective", semanticGroup = "emotions_disappoint", fillInBlankExclusions = listOf(36101L, 36104L, 36118L),
            fillInBlankDistractors = listOf("happy", "pleased", "glad", "cheerful", "calm", "relaxed", "relieved", "excited", "thrilled", "delighted", "hopeful", "proud", "optimistic", "enthusiastic", "confident", "curious", "positive", "indifferent"),
            quizConflicts = listOf(36104L, 36105L, 36117L, 36118L, 36119L, 36120L)),

        WordEntity(id = 36117, setId = 361, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "regret", transliteration = "[rɪˈɡrɛt]", translation = "сожаление",
            definition = "A heavy feeling about a past choice you wish you had made differently.",
            definitionNative = "Тяжёлое чувство из-за прошлого выбора, который хотелось бы изменить.",
            example = "He has only one regret — he never learned to play the piano.",
            exampleNative = "У него только одно regret: он так и не научился играть на пианино.",
            pos = "noun", semanticGroup = "emotions_disappoint", fillInBlankExclusions = listOf(36120L, 36122L),
            fillInBlankDistractors = listOf("hope", "joy", "pleasure", "passion", "expectation", "goal", "talent", "hobby", "habit", "plan", "promise", "joke", "victory", "success", "achievement", "duty", "strength", "advantage"),
            quizConflicts = listOf(36115L, 36116L, 36118L, 36120L, 36122L)),

        WordEntity(id = 36118, setId = 361, languagePair = "en-ru", rarity = "RARE",
            original = "disheartened", transliteration = "[dɪsˈhɑrtənd]", translation = "упавший духом",
            definition = "Losing your inner spark after a setback — energy gone, hope dimmed.",
            definitionNative = "Потерявший силы и надежду после неудачи — руки опускаются.",
            example = "After losing ten games in a row, the team felt disheartened and nearly gave up.",
            exampleNative = "После десяти поражений подряд команда была disheartened и чуть не сдалась.",
            pos = "adjective", semanticGroup = "emotions_disappoint", fillInBlankExclusions = listOf(36101L, 36104L, 36116L),
            fillInBlankDistractors = listOf("confident", "proud", "cheerful", "optimistic", "hopeful", "encouraged", "eager", "delighted", "grateful", "excited", "thrilled", "satisfied", "enthusiastic", "pleased", "lucky", "relaxed", "amused", "thankful", "generous"),
            quizConflicts = listOf(36104L, 36105L, 36116L, 36117L, 36119L)),

        WordEntity(id = 36119, setId = 361, languagePair = "en-ru", rarity = "RARE",
            original = "let down", transliteration = "[lɛt daʊn]", translation = "подвести / разочаровать",
            definition = "To break a promise or hope — leaving someone sad because you did not show up.",
            definitionNative = "Не сдержать обещание или не оправдать надежду — и огорчить того, кто на тебя рассчитывал.",
            example = "I promised to help, and I won't let down my friends.",
            exampleNative = "Я обещал помочь и не let down своих друзей.",
            pos = "phrase", semanticGroup = "emotions_disappoint",
            quizConflicts = listOf(36116L, 36118L),
            fillInBlankDistractors = listOf("look like", "find out", "take after", "run into", "break into", "give back", "throw away", "switch off", "put on", "write down", "fill in", "take off", "cut down", "look up", "try on", "clean up")),

        WordEntity(id = 36120, setId = 361, languagePair = "en-ru", rarity = "RARE",
            original = "remorse", transliteration = "[rɪˈmɔrs]", translation = "раскаяние",
            definition = "A sharp painful sorrow for something bad you did — and a wish to fix it.",
            definitionNative = "Острая боль из-за своего плохого поступка — и желание всё исправить.",
            example = "The thief felt deep remorse and returned everything he had stolen.",
            exampleNative = "Вор почувствовал глубокое remorse и вернул всё, что украл.",
            pos = "noun", semanticGroup = "emotions_disappoint", fillInBlankExclusions = listOf(36117L),
            quizConflicts = listOf(36122L, 36116L, 36117L),
            fillInBlankDistractors = listOf("joy", "pride", "envy", "satisfaction", "hatred", "greed", "anger", "jealousy", "relief", "boredom", "excitement", "amusement", "happiness", "hope", "contempt", "confidence", "anticipation")),

        // ── emotions_relations (5) ────────────────────────────────────────

        WordEntity(id = 36121, setId = 361, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "care", transliteration = "[kɛr]", translation = "заботиться",
            definition = "To watch over someone with warmth — make sure they are safe, fed, well.",
            definitionNative = "С теплом следить за кем-то — чтобы был в безопасности, сыт, здоров.",
            example = "Nurses care for sick people day and night.",
            exampleNative = "Медсёстры днём и ночью care о больных.",
            pos = "verb", semanticGroup = "emotions_relations", fillInBlankExclusions = listOf(36123L, 36124L, 36125L),
            quizConflicts = listOf(36107L, 36108L, 36122L, 36123L, 36124L),
            fillInBlankDistractors = listOf("wish", "apologise", "argue", "compete", "shout", "vote", "pay", "apply", "hunt", "queue", "settle", "reach", "fall", "qualify", "aim", "advertise")),

        WordEntity(id = 36122, setId = 361, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "sympathy", transliteration = "[ˈsɪmpəθi]", translation = "сочувствие",
            definition = "A soft feeling for another person's pain — sharing it from a distance.",
            definitionNative = "Отклик на чужую боль или беду — хочется поддержать и утешить.",
            example = "We sent her a card to show our sympathy after her husband died.",
            exampleNative = "Мы послали ей открытку, чтобы выразить своё sympathy, когда у неё умер муж.",
            pos = "noun", semanticGroup = "emotions_relations", fillInBlankExclusions = listOf(36103L, 36117L, 36120L),
            fillInBlankDistractors = listOf("envy", "joy", "pride", "anger", "jealousy", "relief", "delight", "excitement", "happiness", "satisfaction", "amusement", "boredom", "greed", "hatred", "anticipation", "impatience", "disgust", "hope", "curiosity"),
            quizConflicts = listOf(36107L, 36108L, 36117L, 36120L, 36121L, 36123L, 36124L)),

        WordEntity(id = 36123, setId = 361, languagePair = "en-ru", rarity = "RARE",
            original = "soothe", transliteration = "[suð]", translation = "успокаивать",
            definition = "To make pain or fear softer — with a calm voice or a gentle touch.",
            definitionNative = "Смягчить боль или страх — тихим голосом, чаем или нежной рукой.",
            example = "She sang softly to soothe the crying baby.",
            exampleNative = "Она тихо пела, чтобы soothe плачущего малыша.",
            pos = "verb", semanticGroup = "emotions_relations", fillInBlankExclusions = listOf(36121L, 36124L, 36125L),
            fillInBlankDistractors = listOf("scare", "frighten", "annoy", "upset", "irritate", "embarrass", "disappoint", "punish", "ignore", "tease", "confuse", "blame", "bore", "shock", "insult", "offend", "anger", "wake"),
            quizConflicts = listOf(36121L, 36122L, 36124L, 36125L)),

        WordEntity(id = 36124, setId = 361, languagePair = "en-ru", rarity = "RARE",
            original = "reassure", transliteration = "[ˌriəˈʃʊr]", translation = "успокаивать / ободрять",
            definition = "To tell someone things will be okay — taking their worry away with calm words.",
            definitionNative = "Сказать, что всё будет хорошо, и добрыми словами снять тревогу.",
            example = "The pilot spoke calmly to reassure the frightened passengers during the storm.",
            exampleNative = "Во время бури пилот говорил спокойно, чтобы reassure испуганных пассажиров.",
            pos = "verb", semanticGroup = "emotions_relations", fillInBlankExclusions = listOf(36121L, 36123L, 36125L),
            fillInBlankDistractors = listOf("scare", "alarm", "terrify", "upset", "annoy", "irritate", "confuse", "shock", "embarrass", "insult", "offend", "ignore", "punish", "bore", "blame", "tease", "disappoint", "criticise"),
            quizConflicts = listOf(36121L, 36122L, 36123L, 36125L)),

        WordEntity(id = 36125, setId = 361, languagePair = "en-ru", rarity = "RARE",
            original = "uplift", transliteration = "[ˌʌpˈlɪft]", translation = "поднимать дух / воодушевлять",
            definition = "To make someone feel happier and more hopeful — like kind words on a dark day.",
            definitionNative = "Улучшить настроение — внести немного света в трудный день.",
            example = "Happy songs uplift me whenever I feel sad, so I play them often.",
            exampleNative = "Радостные песни uplift меня всякий раз, когда мне грустно, поэтому я часто их включаю.",
            pos = "verb", semanticGroup = "emotions_relations", fillInBlankExclusions = listOf(36121L, 36123L, 36124L),
            fillInBlankDistractors = listOf("depress", "discourage", "upset", "disappoint", "worry", "scare", "frighten", "annoy", "irritate", "embarrass", "bore", "insult", "punish", "confuse", "offend", "shock", "exhaust", "hurt"),
            quizConflicts = listOf(36123L, 36124L)),
    )
}
