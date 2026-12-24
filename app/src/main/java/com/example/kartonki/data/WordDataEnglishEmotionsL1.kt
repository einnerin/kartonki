package com.example.kartonki.data

import com.example.kartonki.data.db.entity.WordEntity
import com.example.kartonki.data.db.entity.WordSetEntity

/**
 * English vocabulary — Эмоции и чувства (level 1, основы / A1-A2).
 *
 * Set 360: «Эмоции и чувства» — базовые эмоции, простые состояния и физические
 * проявления для повседневных разговоров (COMMON / UNCOMMON, 13 + 12).
 *
 * Тема «Эмоции и чувства» — отдельная от «Психологии» (бытовая лексика
 * чувств, не научные термины). Чтобы сохранить уникальность относительно
 * существующих psychology-сетов (28, 35, 36, 45, 64, 71, 81), слова из
 * set 28 («Психология: Чувства и эмоции») заменены на бытовые синонимы:
 *   - excited → cheerful         - bored → fine
 *   - proud → pleased            - surprised → amazed
 *   - angry → mad                - nervous → shocked
 *   - scared → afraid            - worried → annoyed
 *
 * Также избегаем пересечений с set 361 (Эмоции и чувства L2):
 * eager, shy, upset уже взяты там — поэтому в L1 заменены на
 * cheerful, fine, annoyed соответственно.
 *
 * Cross-topic дубли допустимы по политике проекта (см. word-sets.md):
 *   - happy/joy/sad/tired/calm/smile/laugh/cry/feel/mood/heart встречаются
 *     в Psychology L1 (set 334), но это другая тема — не запрет.
 *   - tired также в set 12 (Медицина), heart в HealthFitnessL1L2L3 — разные темы.
 *   - afraid в set 266 (Повседневная жизнь) — разные темы.
 *   - fine как существительное «штраф» в set 220 (Право) — другая часть речи и тема.
 *
 * Распределение редкости: 13 COMMON + 12 UNCOMMON — два смежных уровня (A1+A2).
 *
 * SemanticGroups (5 × 5):
 *   emotions_basic_positive  — happy, joy, glad, cheerful, pleased
 *   emotions_basic_negative  — sad, mad, afraid, annoyed, tired
 *   emotions_basic_states    — calm, fine, amazed, confused, shocked
 *   emotions_basic_actions   — smile, laugh, cry, frown, sigh
 *   emotions_basic_express   — feel, mood, heart, tear, hug
 *
 * Все слова имеют isFillInBlankSafe = false по запросу — точечные
 * exclusions подберёт LLM-pipeline после фиксации сета.
 *
 * Word IDs: 36001..36025 (setId × 100 + position).
 */
object WordDataEnglishEmotionsL1 {

    val sets: List<WordSetEntity> = listOf(
        WordSetEntity(
            id = 360, name = "Эмоции и чувства",
            description = "Базовые эмоции: радость, грусть, гнев, страх, простые состояния",
            languagePair = "en-ru",
            orderIndex = 360,
            topic = "Эмоции и чувства", level = 1),
    )

    val words: List<WordEntity> = listOf(

        // ── emotions_basic_positive (5) ───────────────────────────────────

        WordEntity(id = 36001, setId = 360, languagePair = "en-ru", rarity = "COMMON",
            original = "happy", transliteration = "[ˈhæpi]", translation = "счастливый",
            definition = "Feeling good inside — like when you eat your favourite cake.",
            definitionNative = "Такой, кому тепло и хорошо на душе, — как от любимого пирожного.",
            example = "She felt happy on her wedding day and couldn't stop smiling.",
            exampleNative = "В день своей свадьбы она была happy и не могла перестать улыбаться.",
            pos = "adjective", semanticGroup = "emotions_basic_positive", fillInBlankExclusions = listOf(36003L, 36004L, 36005L, 36006L, 36008L, 36010L, 36011L, 36013L, 36014L, 36015L),
            fillInBlankDistractors = listOf("sad", "angry", "upset", "worried", "bored", "lonely", "jealous", "afraid", "scared", "guilty", "tired", "sleepy", "hungry", "thirsty", "sick", "ill", "cold"),
            quizConflicts = listOf(36002L, 36003L, 36004L, 36005L, 36011L, 36012L)),

        WordEntity(id = 36002, setId = 360, languagePair = "en-ru", rarity = "COMMON",
            original = "joy", transliteration = "[ʤɔɪ]", translation = "радость",
            definition = "A bright happy feeling — like jumping up when you win a game.",
            definitionNative = "Светлое весёлое чувство — когда хочется прыгать от победы.",
            example = "The children jumped for joy when they saw the first snow.",
            exampleNative = "Дети запрыгали от joy, когда увидели первый снег.",
            pos = "noun", semanticGroup = "emotions_basic_positive",
            fillInBlankDistractors = listOf("sadness", "anger", "boredom", "shame", "envy", "jealousy", "guilt", "sorrow", "grief", "worry", "hate", "pain", "hunger", "illness", "sleep", "silence", "trouble"),
            quizConflicts = listOf(36001L, 36003L, 36004L, 36005L, 36016L, 36017L, 36022L)),

        WordEntity(id = 36003, setId = 360, languagePair = "en-ru", rarity = "COMMON",
            original = "glad", transliteration = "[glæd]", translation = "рад",
            definition = "Pleased that something good has happened — usually for a moment.",
            definitionNative = "Доволен, что случилось что-то хорошее, — например, пришёл друг.",
            example = "I'm so glad you came — the party is much more fun now!",
            exampleNative = "Я так glad, что ты пришёл, — теперь на вечеринке намного интереснее!",
            pos = "adjective", semanticGroup = "emotions_basic_positive", fillInBlankExclusions = listOf(36001L, 36004L, 36005L, 36006L, 36013L, 36015L),
            fillInBlankDistractors = listOf("sad", "angry", "sorry", "upset", "annoyed", "disappointed", "worried", "afraid", "scared", "frightened", "unhappy", "ashamed", "furious", "embarrassed", "jealous"),
            quizConflicts = listOf(36001L, 36002L, 36004L, 36005L, 36012L)),

        WordEntity(id = 36004, setId = 360, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "cheerful", transliteration = "[ˈʧɪrfəl]", translation = "весёлый",
            definition = "Bright and full of fun — humming a tune, smiling at strangers.",
            definitionNative = "Светлый и улыбчивый — напевает мелодию, шутит с прохожими.",
            example = "Even on rainy Mondays, our cheerful postman whistles and jokes with everyone.",
            exampleNative = "Даже в дождливые понедельники наш cheerful почтальон насвистывает и шутит со всеми.",
            pos = "adjective", semanticGroup = "emotions_basic_positive", fillInBlankExclusions = listOf(36001L, 36003L, 36005L, 36006L, 36007L, 36009L, 36010L, 36011L, 36014L),
            quizConflicts = listOf(36001L, 36002L, 36003L, 36005L),
            fillInBlankDistractors = listOf("gloomy", "miserable", "grumpy", "sad", "angry", "unhappy", "upset", "moody", "bitter", "bored", "depressed", "worried", "jealous", "frightened", "unfriendly", "cruel")),

        WordEntity(id = 36005, setId = 360, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "pleased", transliteration = "[plizd]", translation = "довольный",
            definition = "Quietly happy because something turned out well — like a good mark.",
            definitionNative = "Рад, что всё хорошо сложилось, — например, когда получил пятёрку.",
            example = "My teacher was pleased with my essay and gave me top marks.",
            exampleNative = "Моя учительница была pleased моим сочинением и поставила мне высший балл.",
            pos = "adjective", semanticGroup = "emotions_basic_positive", fillInBlankExclusions = listOf(36001L, 36003L, 36004L, 36006L, 36009L, 36013L, 36014L, 36015L),
            fillInBlankDistractors = listOf("angry", "annoyed", "disappointed", "unhappy", "upset", "bored", "furious", "cross", "frustrated", "disgusted", "irritated", "impatient", "dissatisfied", "unimpressed", "strict"),
            quizConflicts = listOf(36001L, 36002L, 36003L, 36004L, 36012L, 36013L)),

        // ── emotions_basic_negative (5) ───────────────────────────────────

        WordEntity(id = 36006, setId = 360, languagePair = "en-ru", rarity = "COMMON",
            original = "sad", transliteration = "[sæd]", translation = "грустный",
            definition = "Feeling bad inside — like when a friend has to leave for a long time.",
            definitionNative = "Такой, у кого плохо на душе, — например, при долгой разлуке с другом.",
            example = "The children were sad because their snowman had melted.",
            exampleNative = "Дети были sad, потому что их снеговик растаял.",
            pos = "adjective", semanticGroup = "emotions_basic_negative", fillInBlankExclusions = listOf(36001L, 36003L, 36004L, 36005L, 36007L, 36008L, 36009L, 36010L, 36011L, 36013L, 36014L, 36015L),
            quizConflicts = listOf(36007L, 36009L, 36010L, 36012L, 36018L),
            fillInBlankDistractors = listOf("happy", "glad", "proud", "excited", "cheerful", "pleased", "lucky", "brave", "shy", "funny", "lazy", "hungry", "thirsty", "sleepy", "healthy", "rich", "tall")),

        WordEntity(id = 36007, setId = 360, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "mad", transliteration = "[mæd]", translation = "сердитый",
            definition = "Strongly upset at someone — like when a friend breaks a promise.",
            definitionNative = "Сильно недоволен кем-то — например, когда друг нарушил обещание.",
            example = "Dad was so mad about the broken window that he shouted at us.",
            exampleNative = "Папа был так mad из-за разбитого окна, что накричал на нас.",
            pos = "adjective", semanticGroup = "emotions_basic_negative", fillInBlankExclusions = listOf(36006L, 36008L, 36009L, 36010L),
            quizConflicts = listOf(36009L, 36006L, 36015L),
            fillInBlankDistractors = listOf("happy", "pleased", "glad", "calm", "cheerful", "relaxed", "delighted", "thrilled", "hopeful", "optimistic", "shy", "curious", "polite", "patient", "confident", "kind")),

        WordEntity(id = 36008, setId = 360, languagePair = "en-ru", rarity = "COMMON",
            original = "afraid", transliteration = "[əˈfreɪd]", translation = "испуганный / боящийся",
            definition = "Filled with fear — like a child who hears a loud noise at night.",
            definitionNative = "Полон страха — как ребёнок, который слышит громкий звук ночью.",
            example = "My sister is afraid of spiders and screams when she sees one.",
            exampleNative = "Моя сестра afraid пауков и кричит, увидев хотя бы одного.",
            pos = "adjective", semanticGroup = "emotions_basic_negative", fillInBlankExclusions = listOf(36006L, 36007L, 36009L, 36010L),
            fillInBlankDistractors = listOf("proud", "fond", "jealous", "envious", "ashamed", "guilty", "confident", "hopeful", "sure", "certain", "capable", "full", "short", "worthy", "typical", "critical"),
            quizConflicts = listOf(36014L, 36015L)),

        WordEntity(id = 36009, setId = 360, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "annoyed", transliteration = "[əˈnɔɪd]", translation = "раздражённый",
            definition = "Bothered by something small but persistent — a buzzing fly or a noisy neighbour.",
            definitionNative = "Выведен из себя надоедливой мелочью — жужжащей мухой или шумным соседом.",
            example = "Dad gets annoyed when people talk during a film and tells them to be quiet.",
            exampleNative = "Папа становится annoyed, когда люди разговаривают во время фильма, и просит их вести себя тихо.",
            pos = "adjective", semanticGroup = "emotions_basic_negative", fillInBlankExclusions = listOf(36006L, 36007L, 36008L, 36010L, 36014L),
            fillInBlankDistractors = listOf("happy", "pleased", "cheerful", "delighted", "glad", "proud", "relaxed", "grateful", "thankful", "hopeful", "lonely", "jealous", "ashamed", "homesick", "romantic", "lucky", "hungry", "thirsty"),
            quizConflicts = listOf(36019L, 36006L, 36007L)),

        WordEntity(id = 36010, setId = 360, languagePair = "en-ru", rarity = "COMMON",
            original = "tired", transliteration = "[taɪərd]", translation = "усталый",
            definition = "Wanting to rest — your body and head feel heavy after a long day.",
            definitionNative = "Такой, кому хочется отдохнуть: тело и голова тяжёлые после долгого дня.",
            example = "I'm tired after work, so I want to go to sleep.",
            exampleNative = "Я tired после работы, поэтому хочу лечь спать.",
            pos = "adjective", semanticGroup = "emotions_basic_negative", fillInBlankExclusions = listOf(36006L, 36007L, 36008L, 36009L),
            fillInBlankDistractors = listOf("happy", "glad", "excited", "angry", "proud", "cheerful", "afraid", "surprised", "jealous", "hungry", "thirsty", "funny", "lucky", "brave", "polite", "friendly", "busy", "famous", "rich"),
            quizConflicts = listOf(36006L)),

        // ── emotions_basic_states (5) ─────────────────────────────────────

        WordEntity(id = 36011, setId = 360, languagePair = "en-ru", rarity = "COMMON",
            original = "calm", transliteration = "[kɑm]", translation = "спокойный",
            definition = "Not worried or upset — breathing slowly, speaking softly.",
            definitionNative = "Без тревоги — дышит ровно, говорит мягко, не суетится.",
            example = "Stay calm in a fire and walk slowly to the door.",
            exampleNative = "При пожаре оставайся calm и медленно иди к двери.",
            pos = "adjective", semanticGroup = "emotions_basic_states", fillInBlankExclusions = listOf(36012L, 36013L, 36014L, 36015L),
            fillInBlankDistractors = listOf("angry", "afraid", "scared", "nervous", "worried", "upset", "sad", "excited", "lonely", "jealous", "tired", "sleepy", "hungry", "noisy", "lazy", "sick", "busy", "rude"),
            quizConflicts = listOf(36001L, 36012L)),

        WordEntity(id = 36012, setId = 360, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "fine", transliteration = "[faɪn]", translation = "в порядке",
            definition = "Doing alright inside — no big trouble, no big joy, just steady.",
            definitionNative = "Чувствует себя нормально: ничего не болит, ничто не тревожит.",
            example = "She was upset this morning, but she's fine now, so don't worry.",
            exampleNative = "Утром она была расстроена, но сейчас она fine, так что не волнуйся.",
            pos = "adjective", semanticGroup = "emotions_basic_states", fillInBlankExclusions = listOf(36001L, 36005L, 36011L, 36013L, 36014L, 36015L),
            fillInBlankDistractors = listOf("sad", "angry", "scared", "afraid", "unhappy", "furious", "miserable", "lonely", "nervous", "jealous", "annoyed", "depressed", "ill", "sick", "hurt", "weak", "awful", "terrible"),
            quizConflicts = listOf(36001L, 36003L, 36005L, 36006L, 36011L)),

        WordEntity(id = 36013, setId = 360, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "amazed", transliteration = "[əˈmeɪzd]", translation = "поражённый",
            definition = "Filled with wonder by something hard to believe — a magic trick or the view from a mountain top.",
            definitionNative = "Полон удивления от чего-то невероятного — фокуса или вида с высокой горы.",
            example = "We were amazed by the magician's trick and couldn't believe our eyes.",
            exampleNative = "Мы были amazed трюком фокусника и не верили своим глазам.",
            pos = "adjective", semanticGroup = "emotions_basic_states", fillInBlankExclusions = listOf(36005L, 36011L, 36012L, 36014L, 36015L),
            quizConflicts = listOf(36005L, 36014L, 36015L),
            fillInBlankDistractors = listOf("bored", "annoyed", "upset", "disappointed", "offended", "irritated", "embarrassed", "depressed", "saddened", "frustrated", "unimpressed", "insulted", "hurt", "injured", "wounded", "punished", "ignored")),

        WordEntity(id = 36014, setId = 360, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "confused", transliteration = "[kənˈfjuzd]", translation = "растерянный",
            definition = "Not sure what is going on — like reading a map upside down.",
            definitionNative = "Не понимает, что происходит — как при чтении карты вверх ногами.",
            example = "I was confused by the road signs and didn't know which way to go.",
            exampleNative = "Я был confused из-за дорожных знаков и не знал, в какую сторону ехать.",
            pos = "adjective", semanticGroup = "emotions_basic_states", fillInBlankExclusions = listOf(36001L, 36006L, 36009L, 36011L, 36012L, 36013L, 36015L),
            fillInBlankDistractors = listOf("amazed", "impressed", "bored", "delighted", "excited", "amused", "offended", "thrilled", "inspired", "insulted", "charmed", "hurt", "touched", "encouraged", "relaxed", "fascinated", "reassured", "comforted"),
            quizConflicts = listOf(36008L, 36013L, 36015L)),

        WordEntity(id = 36015, setId = 360, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "shocked", transliteration = "[ʃɑkt]", translation = "потрясённый",
            definition = "Hit hard inside by very bad or strange news — speechless for a moment.",
            definitionNative = "Ошарашен очень плохим или странным известием — молчит несколько секунд.",
            example = "We were shocked by the terrible news and couldn't say a word.",
            exampleNative = "Мы были shocked ужасной новостью и не могли сказать ни слова.",
            pos = "adjective", semanticGroup = "emotions_basic_states", fillInBlankExclusions = listOf(36001L, 36003L, 36005L, 36006L, 36011L, 36012L, 36013L, 36014L),
            fillInBlankDistractors = listOf("bored", "amused", "pleased", "delighted", "excited", "thrilled", "relaxed", "impressed", "inspired", "entertained", "charmed", "encouraged", "tempted", "flattered", "satisfied", "reassured", "comforted", "attracted"),
            quizConflicts = listOf(36008L, 36013L, 36014L, 36007L)),

        // ── emotions_basic_actions (5) ────────────────────────────────────

        WordEntity(id = 36016, setId = 360, languagePair = "en-ru", rarity = "COMMON",
            original = "smile", transliteration = "[smaɪl]", translation = "улыбаться",
            definition = "To turn up the corners of your mouth to show good feelings.",
            definitionNative = "Поднять уголки рта — показать, что тебе хорошо или приятно.",
            example = "When you smile, people can see your white teeth.",
            exampleNative = "Когда ты smile, люди видят твои белые зубы.",
            pos = "verb", semanticGroup = "emotions_basic_actions", fillInBlankExclusions = listOf(36017L, 36018L, 36019L, 36020L),
            fillInBlankDistractors = listOf("frown", "sigh", "nod", "blink", "listen", "think", "sleep", "wait", "walk", "read", "write", "run", "sit", "stand", "swim", "dance", "work", "drive"),
            quizConflicts = listOf(36017L, 36002L)),

        WordEntity(id = 36017, setId = 360, languagePair = "en-ru", rarity = "COMMON",
            original = "laugh", transliteration = "[læf]", translation = "смеяться",
            definition = "To make happy sounds with your voice when something is very funny.",
            definitionNative = "Издавать весёлые звуки голосом, когда что-то очень забавно.",
            example = "Tickle the baby's feet and she will laugh loudly.",
            exampleNative = "Пощекочи малышке пятки, и она громко laugh.",
            pos = "verb", semanticGroup = "emotions_basic_actions", fillInBlankExclusions = listOf(36016L, 36018L, 36019L, 36020L),
            quizConflicts = listOf(36016L, 36002L),
            fillInBlankDistractors = listOf("frown", "worry", "argue", "sleep", "work", "write", "study", "drive", "cook", "walk", "swim", "read", "pray", "pay", "think", "cough")),

        WordEntity(id = 36018, setId = 360, languagePair = "en-ru", rarity = "COMMON",
            original = "cry", transliteration = "[kraɪ]", translation = "плакать",
            definition = "To let tears fall from your eyes when you feel hurt or very sad.",
            definitionNative = "Ронять слёзы из глаз, когда обидно, больно или очень грустно.",
            example = "Babies cry when they are hungry or need their mum.",
            exampleNative = "Малыши cry, когда они голодные или когда им нужна мама.",
            pos = "verb", semanticGroup = "emotions_basic_actions", fillInBlankExclusions = listOf(36016L, 36017L, 36019L, 36020L),
            fillInBlankDistractors = listOf("laugh", "smile", "sing", "dance", "clap", "wave", "talk", "play", "read", "write", "draw", "walk", "run", "swim", "cook", "sleep", "sit", "work", "drive"),
            quizConflicts = listOf(36024L, 36019L, 36020L, 36006L)),

        WordEntity(id = 36019, setId = 360, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "frown", transliteration = "[fraʊn]", translation = "хмуриться",
            definition = "To pull your eyebrows down to show you are upset or thinking hard.",
            definitionNative = "Сдвинуть брови — от недовольства или глубокого раздумья.",
            example = "Don't frown like that — you'll get lines between your eyebrows.",
            exampleNative = "Не надо так frown — у тебя появятся морщины между бровями.",
            pos = "verb", semanticGroup = "emotions_basic_actions", fillInBlankExclusions = listOf(36016L, 36017L, 36018L, 36020L),
            quizConflicts = listOf(36009L, 36018L, 36020L),
            fillInBlankDistractors = listOf("smile", "laugh", "sigh", "yawn", "nod", "shout", "whisper", "clap", "wave", "cough", "talk", "sing", "point", "jump", "dance", "run", "eat")),

        WordEntity(id = 36020, setId = 360, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "sigh", transliteration = "[saɪ]", translation = "вздыхать",
            definition = "To let out a long slow breath when you feel tired, sad or relieved.",
            definitionNative = "Протяжно и шумно выпустить воздух из груди — от усталости, грусти или облегчения.",
            example = "I heard him sigh deeply and sit down after a long, hard day.",
            exampleNative = "Я услышал, как он глубоко sigh и сел после долгого трудного дня.",
            pos = "verb", semanticGroup = "emotions_basic_actions", fillInBlankExclusions = listOf(36016L, 36017L, 36018L, 36019L),
            fillInBlankDistractors = listOf("smile", "giggle", "cheer", "scream", "shout", "whisper", "nod", "sing", "whistle", "clap", "wave", "joke", "chat", "argue", "sneeze", "jump", "dance"),
            quizConflicts = listOf(36018L, 36019L)),

        // ── emotions_basic_express (5) ────────────────────────────────────

        WordEntity(id = 36021, setId = 360, languagePair = "en-ru", rarity = "COMMON",
            original = "feel", transliteration = "[fil]", translation = "чувствовать",
            definition = "To notice something in your body or mind — joy, pain, cold or fear.",
            definitionNative = "Замечать что-то в теле или на душе — радость, боль, холод или страх.",
            example = "How do you feel today? Is your headache better?",
            exampleNative = "Как ты себя feel сегодня? Голова болит меньше?",
            pos = "verb", semanticGroup = "emotions_basic_express", fillInBlankExclusions = listOf(36025L),
            fillInBlankDistractors = listOf("think", "laugh", "smile", "listen", "talk", "speak", "learn", "eat", "play", "read", "write", "sing", "dance", "cook", "walk", "swim", "drive", "draw", "pay"),
            quizConflicts = listOf(36022L, 36023L)),

        WordEntity(id = 36022, setId = 360, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "mood", transliteration = "[mud]", translation = "настроение",
            definition = "The state of your feelings right now — happy, sad, angry or just so-so.",
            definitionNative = "Состояние души прямо сейчас — весёлое, грустное, сердитое или так себе.",
            example = "Don't talk to Dad before his morning coffee — he's always in a bad mood.",
            exampleNative = "Не разговаривай с папой до утреннего кофе — он всегда в плохом mood.",
            pos = "noun", semanticGroup = "emotions_basic_express", fillInBlankExclusions = listOf(36023L, 36024L),
            fillInBlankDistractors = listOf("feeling", "emotion", "smile", "thought", "memory", "heart", "tear", "wish", "hope", "idea", "habit", "voice", "joke", "smell", "opinion", "face", "lesson", "secret", "character"),
            quizConflicts = listOf(36002L, 36021L, 36023L)),

        WordEntity(id = 36023, setId = 360, languagePair = "en-ru", rarity = "COMMON",
            original = "heart", transliteration = "[hɑrt]", translation = "сердце",
            definition = "The place inside you where love and warm feelings live.",
            definitionNative = "Место внутри тебя, где живут любовь и тёплые чувства.",
            example = "I love you with all my heart.",
            exampleNative = "Я люблю тебя всем своим heart.",
            pos = "noun", semanticGroup = "emotions_basic_express", fillInBlankExclusions = listOf(36022L, 36024L),
            fillInBlankDistractors = listOf("head", "face", "hand", "stomach", "back", "neck", "shoulder", "nose", "hair", "foot", "finger", "mouth", "knee", "eye", "arm", "tooth", "leg", "ear"),
            quizConflicts = listOf(36021L, 36022L)),

        WordEntity(id = 36024, setId = 360, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "tear", transliteration = "[tɪr]", translation = "слеза",
            definition = "A drop of water from your eye when you are very sad or very moved.",
            definitionNative = "Капля влаги из глаза, когда человеку очень грустно или он сильно растроган.",
            example = "A single tear rolled down her cheek as she read the letter.",
            exampleNative = "Одна-единственная tear скатилась по её щеке, пока она читала письмо.",
            pos = "noun", semanticGroup = "emotions_basic_express", fillInBlankExclusions = listOf(36022L, 36023L),
            fillInBlankDistractors = listOf("smile", "frown", "sigh", "laugh", "hug", "kiss", "feeling", "mood", "wish", "dream", "memory", "thought", "word", "voice", "whisper", "shout", "glance", "heartbeat", "eyebrow"),
            quizConflicts = listOf(36018L)),

        WordEntity(id = 36025, setId = 360, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "hug", transliteration = "[hʌg]", translation = "обнимать",
            definition = "To wrap your arms around someone to show love or comfort.",
            definitionNative = "Обхватить кого-то руками — показать любовь или поддержать.",
            example = "She put her arms round Grandma to hug her goodbye.",
            exampleNative = "Она обвила бабушку руками, чтобы hug её на прощание.",
            pos = "verb", semanticGroup = "emotions_basic_express", fillInBlankExclusions = listOf(36021L),
            fillInBlankDistractors = listOf("punish", "ignore", "blame", "scare", "hurt", "annoy", "miss", "forget", "push", "carry", "lift", "wash", "pay", "feed", "phone", "visit", "copy", "drive")),
    )
}
