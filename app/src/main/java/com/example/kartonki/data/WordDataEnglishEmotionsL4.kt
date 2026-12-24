package com.example.kartonki.data

import com.example.kartonki.data.db.entity.WordEntity
import com.example.kartonki.data.db.entity.WordSetEntity

/**
 * English vocabulary — Эмоции и чувства (level 4, профессиональный).
 *
 * Set 363: «Эмоции и чувства» — профессиональный (L4, EPIC + LEGENDARY):
 *          эмпатия, регуляция эмоций, эмоциональный интеллект,
 *          сложные/когнитивные эмоции, теория привязанности.
 *
 * Слова не повторяются с Emotions L1L2L3 (360, 361, 362) и с Psychology
 * (28, 35, 36, 45, 64, 71, 81). Уже занятые в Psychology:
 *   empathy → cognitive empathy
 *   compassion → compassion fatigue
 *   humility → mindfulness
 *   equanimity → перенесено в L5
 *
 * Распределение редкости: 13 EPIC + 12 LEGENDARY (спред 1, на границе L4-L5).
 *
 * SemanticGroups (5 × 5):
 *   emotions_empathy           — cognitive empathy, compassion fatigue, mirror neuron,
 *                                perspective taking, attunement
 *   emotions_regulation        — emotion regulation, suppression, reappraisal,
 *                                mindfulness, self-soothing
 *   emotions_intelligence      — emotional intelligence, self-awareness, social cue,
 *                                interpersonal radar, emotional bandwidth
 *   emotions_complex_concepts  — ambivalence, cognitive dissonance, existential dread,
 *                                euphoria, melancholy
 *   emotions_attachment        — attachment style, secure attachment, anxious attachment,
 *                                avoidant attachment, codependence
 *
 * Word IDs: setId × 100 + position (36301..36325).
 *
 * isFillInBlankSafe = false — большинство слов многословные термины
 * (cognitive empathy, compassion fatigue, attachment style и т.д.). В FILL_IN_BLANK
 * пропуск создаётся механической заменой и для таких терминов протекает
 * либо неоднозначен. Для одиночных слов (suppression, reappraisal, mindfulness,
 * ambivalence, euphoria, melancholy, codependence) флаг тоже сохранён false для
 * единообразия — pipeline позже подберёт exclusions и при необходимости
 * флипнет флаг в Phase 3.
 */
object WordDataEnglishEmotionsL4 {

    val sets: List<WordSetEntity> = listOf(
        WordSetEntity(
            id = 363, languagePair = "en-ru", orderIndex = 363,
            name = "Эмоции и чувства",
            description = "Профессиональный: эмпатия, когнитивные эмоции, эмоц. интеллект, регуляция",
            topic = "Эмоции и чувства", level = 4),
    )

    val words: List<WordEntity> = listOf(

        // ╔══════════════════════════════════════════════════════════════════╗
        // ║ Set 363 — Эмоции и чувства: профессиональный (L4, EPIC+LEG)     ║
        // ╚══════════════════════════════════════════════════════════════════╝

        // ── emotions_empathy (5) ──────────────────────────────────────────

        WordEntity(id = 36301, setId = 363, languagePair = "en-ru", rarity = "EPIC",
            original = "cognitive empathy", transliteration = "[ˈkɑɡnətɪv ˈɛmpəθi]",
            translation = "когнитивная эмпатия",
            definition = "The ability to mentally grasp what another person feels without sharing it.",
            definitionNative = "Способность умом понять, что чувствует другой, не переживая то же самое.",
            example = "Through cognitive empathy, the detective understood the widow's grief without feeling it himself.",
            exampleNative = "Благодаря cognitive empathy детектив понял горе вдовы, не испытывая его сам.",
            pos = "noun", semanticGroup = "emotions_empathy", fillInBlankExclusions = listOf(36302L, 36303L, 36304L, 36305L),
            fillInBlankDistractors = listOf("wishful thinking", "emotional blackmail", "social anxiety", "passive aggression", "positive reinforcement", "low self-esteem", "mass hysteria", "muscle memory", "peer pressure", "selective hearing", "blind obedience", "sibling rivalry", "sleep deprivation", "stage fright", "physical strength", "muscle tension", "false modesty"),
            quizConflicts = listOf(36303L, 36304L, 36305L, 36311L, 36314L)),

        WordEntity(id = 36302, setId = 363, languagePair = "en-ru", rarity = "EPIC",
            original = "compassion fatigue", transliteration = "[kəmˈpæʃən fəˈtiɡ]",
            translation = "усталость от сострадания",
            definition = "Emotional exhaustion that builds up in people who care for the suffering daily.",
            definitionNative = "Эмоциональное истощение у тех, кто изо дня в день заботится о больных и несчастных.",
            example = "After years with dying patients, the nurse felt numb: it was compassion fatigue.",
            exampleNative = "После многих лет с умирающими пациентами медсестра словно онемела внутри: это была compassion fatigue.",
            pos = "noun", semanticGroup = "emotions_empathy", fillInBlankExclusions = listOf(36301L, 36303L, 36304L, 36305L),
            fillInBlankDistractors = listOf("stage fright", "sibling rivalry", "culture shock", "peer pressure", "mass hysteria", "wishful thinking", "childish jealousy", "false modesty", "puppy love", "jet lag", "food poisoning", "hay fever", "motion sickness", "buyer's remorse", "writer's block", "natural talent", "beginner's luck", "road rage"),
            quizConflicts = listOf(36315L)),

        WordEntity(id = 36303, setId = 363, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "mirror neuron", transliteration = "[ˈmɪrər ˈnʊrɑn]",
            translation = "зеркальный нейрон",
            definition = "A brain cell that fires when you do something and when you watch others do it.",
            definitionNative = "Клетка мозга, которая реагирует и на твоё действие, и на такое же действие другого.",
            example = "When a monkey watches another monkey eat, a mirror neuron fires in its brain.",
            exampleNative = "Когда обезьяна смотрит, как ест другая обезьяна, в её мозге срабатывает mirror neuron.",
            pos = "noun", semanticGroup = "emotions_empathy", fillInBlankExclusions = listOf(36301L, 36302L, 36304L, 36305L),
            fillInBlankDistractors = listOf("blood vessel", "brain tumour", "spinal cord", "stem cell", "blood cell", "skin cell", "tear gland", "heart valve", "taste bud", "hair follicle", "tear duct", "sweat gland", "vocal cord", "rib cage", "kidney stone", "knee joint"),
            quizConflicts = listOf(36305L, 36301L)),

        WordEntity(id = 36304, setId = 363, languagePair = "en-ru", rarity = "EPIC",
            original = "perspective taking", transliteration = "[pərˈspɛktɪv ˈteɪkɪŋ]",
            translation = "принятие чужой точки зрения",
            definition = "The act of imagining a situation through someone else's eyes and feelings.",
            definitionNative = "Умение посмотреть на ситуацию глазами другого и представить, что он чувствует.",
            example = "To see the quarrel through his wife's eyes, he had to practise perspective taking.",
            exampleNative = "Чтобы увидеть ссору глазами жены, ему пришлось поупражняться в perspective taking.",
            pos = "noun", semanticGroup = "emotions_empathy", fillInBlankExclusions = listOf(36301L, 36302L, 36303L, 36305L),
            fillInBlankDistractors = listOf("people pleasing", "wishful thinking", "risk taking", "decision making", "public speaking", "fault finding", "name calling", "stress eating", "speed reading", "note taking", "touch typing", "bird watching", "bargain hunting", "mental arithmetic", "fortune telling", "weight lifting", "ballroom dancing", "stamp collecting"),
            quizConflicts = listOf(36301L, 36305L, 36308L, 36311L, 36314L)),

        WordEntity(id = 36305, setId = 363, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "attunement", transliteration = "[əˈtunmənt]",
            translation = "эмоциональная сонастройка",
            definition = "The quiet skill of sensing another person's feelings and matching them gently.",
            definitionNative = "Тонкое умение улавливать состояние другого и мягко отзываться на него.",
            example = "Thanks to her attunement to the baby, she always knew why he was crying.",
            exampleNative = "Благодаря своей attunement к малышу она всегда знала, почему он плачет.",
            pos = "noun", semanticGroup = "emotions_empathy", fillInBlankExclusions = listOf(36301L, 36302L, 36303L, 36304L),
            fillInBlankDistractors = listOf("indifference", "hostility", "coldness", "aversion", "inattention", "antagonism", "intolerance", "resistance", "cruelty", "rudeness", "allergy", "resemblance", "obedience", "harshness", "opposition", "submission", "disloyalty"),
            quizConflicts = listOf(36322L, 36301L, 36303L, 36304L, 36311L, 36314L)),

        // ── emotions_regulation (5) ───────────────────────────────────────

        WordEntity(id = 36306, setId = 363, languagePair = "en-ru", rarity = "EPIC",
            original = "emotion regulation", transliteration = "[ɪˈmoʊʃən ˌrɛɡjəˈleɪʃən]",
            translation = "регуляция эмоций",
            definition = "The skill of guiding what you feel so it fits the moment and your goals.",
            definitionNative = "Умение управлять тем, что чувствуешь, чтобы это отвечало моменту и твоим целям.",
            example = "Counting to ten when you are furious is a simple trick for emotion regulation.",
            exampleNative = "Считать до десяти, когда ты в ярости, — простой приём для emotion regulation.",
            pos = "noun", semanticGroup = "emotions_regulation", fillInBlankExclusions = listOf(36307L, 36308L, 36309L, 36310L),
            fillInBlankDistractors = listOf("memory training", "dream interpretation", "mind reading", "time management", "speed reading", "language learning", "fact checking", "weight loss", "birth control", "pest control", "crowd control", "skin care", "muscle growth", "tooth whitening", "money laundering", "population growth", "climate control"),
            quizConflicts = listOf(36307L, 36308L, 36309L, 36310L, 36311L)),

        WordEntity(id = 36307, setId = 363, languagePair = "en-ru", rarity = "EPIC",
            original = "suppression", transliteration = "[səˈprɛʃən]",
            translation = "подавление эмоций",
            definition = "Deliberately holding back a feeling so that nobody around you sees it.",
            definitionNative = "Намеренное сдерживание чувства, чтобы окружающие его не заметили.",
            example = "Smiling politely while boiling with rage inside is a classic case of suppression.",
            exampleNative = "Вежливо улыбаться, кипя внутри от ярости, — классический случай suppression.",
            pos = "noun", semanticGroup = "emotions_regulation", fillInBlankExclusions = listOf(36306L, 36308L, 36309L, 36310L),
            fillInBlankDistractors = listOf("nostalgia", "optimism", "gratitude", "homesickness", "claustrophobia", "perfectionism", "amnesia", "hypochondria", "boredom", "honesty", "generosity", "insomnia", "plagiarism", "burglary", "laziness", "greed", "favouritism", "vandalism"),
            quizConflicts = listOf(36306L, 36308L, 36310L)),

        WordEntity(id = 36308, setId = 363, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "reappraisal", transliteration = "[ˌriəˈpreɪzəl]",
            translation = "когнитивная переоценка",
            definition = "Looking at a tough situation again and finding a calmer way to read it.",
            definitionNative = "Умение заново взглянуть на трудную ситуацию и увидеть её в более спокойном свете.",
            example = "Through reappraisal, he came to see his failure as a useful lesson, not a disaster.",
            exampleNative = "Благодаря reappraisal он стал видеть в своей неудаче полезный урок, а не катастрофу.",
            pos = "noun", semanticGroup = "emotions_regulation", fillInBlankExclusions = listOf(36306L, 36307L, 36309L, 36310L),
            fillInBlankDistractors = listOf("self-pity", "perfectionism", "procrastination", "jealousy", "envy", "hostility", "boredom", "vanity", "revenge", "sabotage", "blackmail", "laziness", "insomnia", "gossip", "bribery", "starvation", "greed", "eavesdropping"),
            quizConflicts = listOf(36304L, 36306L, 36307L, 36309L, 36310L, 36312L)),

        WordEntity(id = 36309, setId = 363, languagePair = "en-ru", rarity = "EPIC",
            original = "mindfulness", transliteration = "[ˈmaɪndfəlnəs]",
            translation = "осознанность",
            definition = "Paying gentle attention to the present moment without judging what shows up.",
            definitionNative = "Мягкое внимание к настоящему моменту без оценки того, что в нём появляется.",
            example = "She practises mindfulness by noticing each breath and letting thoughts pass without judgement.",
            exampleNative = "Она практикует mindfulness: замечает каждый вдох и отпускает мысли, не оценивая их.",
            pos = "noun", semanticGroup = "emotions_regulation", fillInBlankExclusions = listOf(36306L, 36307L, 36308L, 36310L),
            quizConflicts = listOf(36312L, 36306L, 36308L, 36310L),
            fillInBlankDistractors = listOf("persuasion", "multitasking", "manipulation", "deception", "flattery", "assertiveness", "self-defence", "law", "dentistry", "witchcraft", "acupuncture", "fencing", "gymnastics", "boxing", "ventriloquism")),

        WordEntity(id = 36310, setId = 363, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "self-soothing", transliteration = "[sɛlf ˈsuðɪŋ]",
            translation = "самоуспокоение",
            definition = "Easing your own upset feelings through small, kind acts, like taking a warm bath.",
            definitionNative = "Умение унять своё волнение: тёплым чаем, пледом, медленным дыханием.",
            example = "A baby sucking its thumb to fall asleep is an early form of self-soothing.",
            exampleNative = "Когда младенец сосёт палец, чтобы уснуть, — это ранняя форма self-soothing.",
            pos = "noun", semanticGroup = "emotions_regulation", fillInBlankExclusions = listOf(36306L, 36307L, 36308L, 36309L),
            fillInBlankDistractors = listOf("self-harm", "self-pity", "self-criticism", "self-sacrifice", "self-promotion", "self-defence", "perfectionism", "jealousy", "rebellion", "revenge", "bribery", "blackmail", "bullying", "vanity", "sabotage", "eavesdropping", "procrastination", "rivalry"),
            quizConflicts = listOf(36306L, 36307L, 36308L, 36309L)),

        // ── emotions_intelligence (5) ─────────────────────────────────────

        WordEntity(id = 36311, setId = 363, languagePair = "en-ru", rarity = "EPIC",
            original = "emotional intelligence", transliteration = "[ɪˈmoʊʃənəl ɪnˈtɛlədʒəns]",
            translation = "эмоциональный интеллект",
            definition = "The skill of reading feelings — your own and others' — and acting wisely.",
            definitionNative = "Умение читать чувства — свои и чужие — и мудро поступать.",
            example = "Reading people's moods and responding wisely takes emotional intelligence, not just a high IQ.",
            exampleNative = "Чтобы понимать настроение людей и мудро отвечать на него, нужен emotional intelligence, а не только высокий IQ.",
            pos = "noun", semanticGroup = "emotions_intelligence", fillInBlankExclusions = listOf(36312L, 36313L, 36314L, 36315L),
            fillInBlankDistractors = listOf("wishful thinking", "cold indifference", "blind obedience", "selfish ambition", "emotional blackmail", "short-term memory", "fierce rivalry", "mathematical ability", "physical strength", "perfect pitch", "legal training", "good eyesight", "inherited wealth", "musical talent", "social status", "muscle power", "natural beauty", "expensive equipment"),
            quizConflicts = listOf(36301L, 36304L, 36305L, 36306L, 36312L, 36313L, 36314L)),

        WordEntity(id = 36312, setId = 363, languagePair = "en-ru", rarity = "EPIC",
            original = "self-awareness", transliteration = "[sɛlf əˈwɛrnəs]",
            translation = "самосознание, понимание себя",
            definition = "Knowing what you feel, why you feel it, and how it shapes your choices.",
            definitionNative = "Когда ясно видишь, что чувствуешь, почему и как это влияет на твой выбор.",
            example = "Keeping a diary improved her self-awareness: she began to notice what made her angry.",
            exampleNative = "Ведение дневника улучшило её self-awareness: она начала замечать, что её злит.",
            pos = "noun", semanticGroup = "emotions_intelligence", fillInBlankExclusions = listOf(36311L, 36313L, 36314L, 36315L),
            fillInBlankDistractors = listOf("popularity", "reputation", "charisma", "politeness", "generosity", "competitiveness", "obedience", "attractiveness", "punctuality", "stamina", "posture", "eyesight", "hearing", "digestion", "agility", "appetite", "complexion"),
            quizConflicts = listOf(36308L, 36309L, 36311L)),

        WordEntity(id = 36313, setId = 363, languagePair = "en-ru", rarity = "EPIC",
            original = "social cue", transliteration = "[ˈsoʊʃəl kju]",
            translation = "социальный сигнал",
            definition = "A small hint in a face, voice or gesture that tells you how to respond.",
            definitionNative = "Маленькая подсказка на лице, в голосе или жесте, как реагировать.",
            example = "Her yawn was a social cue that it was time for the guests to leave.",
            exampleNative = "Её зевок был social cue, что гостям пора уходить.",
            pos = "noun", semanticGroup = "emotions_intelligence", fillInBlankExclusions = listOf(36311L, 36312L, 36314L, 36315L),
            fillInBlankDistractors = listOf("personality trait", "coping mechanism", "moral dilemma", "guilty conscience", "personal insult", "social class", "social network", "bad habit", "job interview", "bank holiday", "practical joke", "marriage proposal", "birth certificate", "death threat", "legal document", "blind date", "secret ballot", "vicious circle"),
            quizConflicts = listOf(36314L, 36311L)),

        WordEntity(id = 36314, setId = 363, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "interpersonal radar", transliteration = "[ˌɪntərˈpɜrsənəl ˈreɪdɑr]",
            translation = "межличностный радар, чутьё на людей",
            definition = "An almost intuitive sense for shifts in mood across a room of people.",
            definitionNative = "Почти интуитивная способность уловить, как в комнате меняется общее настроение.",
            example = "Her interpersonal radar told her the couple had quarrelled before either said a word.",
            exampleNative = "Её interpersonal radar подсказал ей, что пара поссорилась, ещё до того, как кто-то из них сказал хоть слово.",
            pos = "noun", semanticGroup = "emotions_intelligence", fillInBlankExclusions = listOf(36311L, 36312L, 36313L, 36315L),
            fillInBlankDistractors = listOf("inferiority complex", "muscle memory", "comfort zone", "attention span", "stage fright", "fear of heights", "wishful thinking", "sense of balance", "body clock", "sense of direction", "sweet tooth", "alarm clock", "savings account", "dress code", "job title", "colour blindness", "shoe size", "driving licence"),
            quizConflicts = listOf(36301L, 36304L, 36305L, 36311L, 36313L)),

        WordEntity(id = 36315, setId = 363, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "emotional bandwidth", transliteration = "[ɪˈmoʊʃənəl ˈbændwɪdθ]",
            translation = "эмоциональный ресурс, душевные силы",
            definition = "The amount of feeling and care a person can give before getting overwhelmed.",
            definitionNative = "Запас чувств и заботы, который человек может отдать, прежде чем выдохнется.",
            example = "Caring for two sick parents, she had no emotional bandwidth for her friend's problems.",
            exampleNative = "Она ухаживала за двумя больными родителями, и у неё не было emotional bandwidth на проблемы подруги.",
            pos = "noun", semanticGroup = "emotions_intelligence", fillInBlankExclusions = listOf(36311L, 36312L, 36313L, 36314L),
            fillInBlankDistractors = listOf("stage fright", "peer pressure", "sibling rivalry", "body language", "eye contact", "job security", "sex appeal", "fashion sense", "travel insurance", "floor space", "musical talent", "return ticket", "dress code", "muscle strength", "pocket money", "blood pressure", "natural light", "background music"),
            quizConflicts = listOf(36302L)),

        // ── emotions_complex_concepts (5) ─────────────────────────────────

        WordEntity(id = 36316, setId = 363, languagePair = "en-ru", rarity = "EPIC",
            original = "equivocation", transliteration = "[ɪˌkwɪvəˈkeɪʃən]",
            translation = "уклончивость, увиливание",
            definition = "Using vague words with a double meaning to hide the truth or avoid a clear answer.",
            definitionNative = "Туманные слова с двойным смыслом вместо прямого ответа, чтобы скрыть правду.",
            example = "Tired of his equivocation, she demanded a clear yes or no.",
            exampleNative = "Устав от его equivocation, она потребовала чёткого «да» или «нет».",
            pos = "noun", semanticGroup = "emotions_complex_concepts", fillInBlankExclusions = listOf(36317L, 36318L, 36319L, 36320L),
            fillInBlankDistractors = listOf("honesty", "frankness", "bluntness", "directness", "openness", "sincerity", "modesty", "cheerfulness", "punctuality", "snoring", "generosity", "loyalty", "vanity", "greed", "nostalgia", "optimism", "stinginess")),

        WordEntity(id = 36317, setId = 363, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "cognitive dissonance", transliteration = "[ˈkɑɡnətɪv ˈdɪsənəns]",
            translation = "когнитивный диссонанс",
            definition = "The uneasy feeling when your actions clash with what you say you believe.",
            definitionNative = "Неприятное ощущение, когда поступки расходятся с тем, во что вроде бы веришь.",
            example = "Loving animals but wearing fur filled her with cognitive dissonance.",
            exampleNative = "Она любила животных, но носила мех, и это вызывало у неё cognitive dissonance.",
            pos = "noun", semanticGroup = "emotions_complex_concepts", fillInBlankExclusions = listOf(36316L, 36318L, 36319L, 36320L),
            fillInBlankDistractors = listOf("quiet contentment", "childish delight", "sweet nostalgia", "boundless joy", "professional pride", "romantic passion", "burning curiosity", "wishful thinking", "stage fright", "team spirit", "sibling rivalry", "boundless energy", "holiday spirit", "religious zeal", "maternal love", "artistic inspiration", "seasonal cheer", "competitive spirit")),

        WordEntity(id = 36318, setId = 363, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "existential dread", transliteration = "[ˌɛɡzɪˈstɛnʃəl drɛd]",
            translation = "экзистенциальный ужас",
            definition = "A heavy fear about meaning, mortality and the size of the world around you.",
            definitionNative = "Тяжёлый страх перед смертью, бессмысленностью жизни и огромностью мира.",
            example = "The question of why we live if we all die gives him existential dread.",
            exampleNative = "Вопрос, зачем мы живём, если все умрём, вызывает у него existential dread.",
            pos = "noun", semanticGroup = "emotions_complex_concepts", fillInBlankExclusions = listOf(36316L, 36317L, 36319L, 36320L),
            fillInBlankDistractors = listOf("quiet contentment", "childish delight", "job satisfaction", "romantic passion", "professional pride", "team spirit", "stage fright", "sibling rivalry", "holiday spirit", "financial security", "food poisoning", "hay fever", "parental approval", "social status", "travel sickness", "road rage", "seasonal cheer", "pocket money"),
            quizConflicts = listOf(36320L)),

        WordEntity(id = 36319, setId = 363, languagePair = "en-ru", rarity = "EPIC",
            original = "euphoria", transliteration = "[juˈfɔriə]",
            translation = "эйфория",
            definition = "A wave of intense happiness that lifts you almost off the ground.",
            definitionNative = "Волна сильнейшего счастья, которая почти отрывает от земли.",
            example = "When the final whistle blew and our team had won, the fans went wild with euphoria.",
            exampleNative = "Когда прозвучал финальный свисток и наша команда победила, болельщики обезумели от euphoria.",
            pos = "noun", semanticGroup = "emotions_complex_concepts", fillInBlankExclusions = listOf(36316L, 36317L, 36318L, 36320L),
            fillInBlankDistractors = listOf("melancholy", "nostalgia", "sorrow", "remorse", "guilt", "despair", "serenity", "apathy", "boredom", "shame", "homesickness", "embarrassment", "pity", "politeness", "modesty", "shyness", "sadness", "disappointment")),

        WordEntity(id = 36320, setId = 363, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "melancholy", transliteration = "[ˈmɛlənkɑli]",
            translation = "меланхолия, тихая печаль",
            definition = "A soft, lingering sadness that has no clear cause but stays for a while.",
            definitionNative = "Мягкая, тягучая грусть без ясной причины, которая долго не проходит.",
            example = "Grey skies and falling leaves always filled the lonely poet with melancholy.",
            exampleNative = "Серое небо и падающие листья всегда наполняли одинокого поэта чувством melancholy.",
            pos = "noun", semanticGroup = "emotions_complex_concepts", fillInBlankExclusions = listOf(36316L, 36317L, 36318L, 36319L),
            fillInBlankDistractors = listOf("euphoria", "triumph", "hilarity", "contempt", "hatred", "jealousy", "hysteria", "suspicion", "greed", "panic", "fury", "rage", "arrogance", "vanity", "hunger", "cruelty", "mischief"),
            quizConflicts = listOf(36318L)),

        // ── emotions_attachment (5) ───────────────────────────────────────

        WordEntity(id = 36321, setId = 363, languagePair = "en-ru", rarity = "EPIC",
            original = "attachment style", transliteration = "[əˈtætʃmənt staɪl]",
            translation = "тип привязанности",
            definition = "The pattern of how a person seeks closeness and reacts to distance in love.",
            definitionNative = "То, как человек привычно ищет близости и реагирует на дистанцию в отношениях.",
            example = "Whether you cling to a partner or keep your distance depends on your attachment style.",
            exampleNative = "Цепляешься ли ты за партнёра или держишь дистанцию, зависит от твоего attachment style.",
            pos = "noun", semanticGroup = "emotions_attachment", fillInBlankExclusions = listOf(36322L, 36323L, 36324L, 36325L),
            fillInBlankDistractors = listOf("learning style", "writing style", "cooking style", "reading speed", "sleeping pattern", "musical taste", "dress sense", "shoe size", "job title", "blood group", "hair colour", "phone number", "credit score", "driving licence", "bank balance", "postal address", "body weight"),
            quizConflicts = listOf(36322L, 36323L, 36324L, 36325L)),

        WordEntity(id = 36322, setId = 363, languagePair = "en-ru", rarity = "EPIC",
            original = "secure attachment", transliteration = "[sɪˈkjʊr əˈtætʃmənt]",
            translation = "надёжная привязанность",
            definition = "A calm bond where closeness feels safe and short separations don't scare you.",
            definitionNative = "Спокойные отношения, где близость безопасна, а короткие разлуки не пугают.",
            example = "Loving, reliable parents give a child secure attachment and the courage to explore.",
            exampleNative = "Любящие, надёжные родители дают ребёнку secure attachment и смелость исследовать мир.",
            pos = "noun", semanticGroup = "emotions_attachment", fillInBlankExclusions = listOf(36321L, 36323L, 36324L, 36325L),
            fillInBlankDistractors = listOf("avoidant attachment", "anxious attachment", "separation anxiety", "low self-esteem", "chronic anxiety", "deep distrust", "social phobia", "learned helplessness", "stage fright", "lasting trauma", "constant insecurity", "sibling rivalry", "bitter loneliness", "tunnel vision", "food poisoning", "chronic fatigue", "motion sickness", "irrational guilt"),
            quizConflicts = listOf(36305L, 36323L, 36324L, 36321L)),

        WordEntity(id = 36323, setId = 363, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "anxious attachment", transliteration = "[ˈæŋkʃəs əˈtætʃmənt]",
            translation = "тревожная привязанность",
            definition = "A bond marked by constant worry that the loved one will pull away.",
            definitionNative = "Отношения, в которых человек постоянно боится, что близкий отдалится.",
            example = "Because of his anxious attachment, he panicked whenever his girlfriend was slow to reply.",
            exampleNative = "Из-за своей anxious attachment он паниковал всякий раз, когда девушка долго не отвечала.",
            pos = "noun", semanticGroup = "emotions_attachment", fillInBlankExclusions = listOf(36321L, 36322L, 36324L, 36325L),
            fillInBlankDistractors = listOf("secure attachment", "avoidant attachment", "calm temperament", "cheerful indifference", "quiet confidence", "healthy independence", "inner peace", "sweet tooth", "musical talent", "colour blindness", "hay fever", "poor eyesight", "dry humour", "technical expertise", "healthy appetite", "strong accent", "fashion sense"),
            quizConflicts = listOf(36321L, 36322L, 36324L, 36325L)),

        WordEntity(id = 36324, setId = 363, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "avoidant attachment", transliteration = "[əˈvɔɪdənt əˈtætʃmənt]",
            translation = "избегающая привязанность",
            definition = "A pattern where closeness feels suffocating and distance feels safer.",
            definitionNative = "Склонность держать партнёра на расстоянии: близость душит, а дистанция спокойнее.",
            example = "With his avoidant attachment, he pulls away as soon as a relationship gets close.",
            exampleNative = "Из-за своей avoidant attachment он отдаляется, как только отношения становятся близкими.",
            pos = "noun", semanticGroup = "emotions_attachment", fillInBlankExclusions = listOf(36321L, 36322L, 36323L, 36325L),
            fillInBlankDistractors = listOf("secure attachment", "emotional openness", "warm affection", "romantic passion", "childlike trust", "burning devotion", "outgoing personality", "sweet tooth", "team spirit", "photographic memory", "technical expertise", "perfect pitch", "good eyesight", "boundless generosity", "strong accent", "infectious laughter", "musical talent"),
            quizConflicts = listOf(36321L, 36322L, 36323L)),

        WordEntity(id = 36325, setId = 363, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "codependence", transliteration = "[ˌkoʊdɪˈpɛndəns]",
            translation = "созависимость",
            definition = "A bond where one person feels worthy only when rescuing or pleasing the other.",
            definitionNative = "Связь, где один чувствует себя нужным, только когда спасает другого или угождает ему.",
            example = "Covering up her husband's drinking for years was a sign of codependence.",
            exampleNative = "То, что она годами скрывала пьянство мужа, было признаком codependence.",
            pos = "noun", semanticGroup = "emotions_attachment", fillInBlankExclusions = listOf(36321L, 36322L, 36323L, 36324L),
            fillInBlankDistractors = listOf("independence", "self-respect", "self-confidence", "maturity", "gratitude", "hostility", "selfishness", "nostalgia", "laziness", "optimism", "boredom", "vanity", "wisdom", "greed", "ambition", "punctuality", "curiosity", "professionalism"),
            quizConflicts = listOf(36321L, 36323L)),
    )
}
