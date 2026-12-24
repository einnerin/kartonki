package com.example.kartonki.data

import com.example.kartonki.data.db.entity.WordEntity
import com.example.kartonki.data.db.entity.WordSetEntity

/**
 * English vocabulary — Психология (level 1, основы / A1).
 *
 * Set 334: «Психология: основы» — базовая лексика про чувства, настроение
 * и мысли для повседневных разговоров (COMMON / UNCOMMON, преобладает COMMON).
 *
 * Дополняет уже существующие сеты темы «Психология» в en-ru:
 *   - Set 28, 35, 36 (WordDataEnglish.kt)         — L2 базовые эмоции/рост/отношения.
 *   - Set 45, 52, 53, 54 (WordDataEnglish.kt)     — L3 поведение/черты/процессы/риски.
 *   - Set 64, 71 (WordDataEnglish.kt)             — L4 опыт и ценности.
 *   - Set 81 (WordDataEnglish.kt)                 — L5 описание ума и характера.
 *   - Set 215 (WordDataEnglishExpanded.kt)        — L2 терминология психологии.
 *
 * Слова из этого сета не пересекаются ни с одним из 11 уже существующих
 * en-ru сетов темы «Психология» (проверено grep по `original = "..."`).
 * Cross-topic дубли с set 2 (verbs), 6 (adjectives), 12 (health), 236 (politics),
 * 266/267 (everyday life), 276 (greetings) — допустимы по политике проекта:
 * одно слово в разных темах не запрещено.
 *
 * SemanticGroups (5 × 5):
 *   psychology_emotions_positive  — happy, joy, hope, peace, calm
 *   psychology_emotions_negative  — sad, fear, hate, tired, cry
 *   psychology_processes          — think, dream, remember, forget, feel
 *   psychology_concepts           — mind, heart, soul, mood, smile
 *   psychology_actions            — laugh, want, need, like, love
 *
 * Word IDs: 33401..33425 (setId × 100 + position).
 */
object WordDataEnglishPsychologyL1 {

    val sets: List<WordSetEntity> = listOf(
        WordSetEntity(
            id = 334, name = "Психология",
            description = "Базовая лексика про чувства, настроение и мысли для повседневных разговоров",
            languagePair = "en-ru",
            topic = "Психология", level = 1),
    )

    val words: List<WordEntity> = listOf(

        // ── psychology_emotions_positive (5) ──────────────────────────────

        WordEntity(id = 33401, setId = 334, languagePair = "en-ru", rarity = "COMMON",
            original = "happy", transliteration = "[ˈhæpi]", translation = "счастливый",
            definition = "Feeling good inside — like when you eat your favourite cake.",
            definitionNative = "Такой, кому тепло и хорошо внутри — как от любимого пирожного.",
            example = "We were so happy to win the game that we danced.",
            exampleNative = "Мы были так happy из-за победы в игре, что танцевали.",
            pos = "adjective", semanticGroup = "psychology_emotions_positive", fillInBlankExclusions = listOf(33405L, 33406L),
            fillInBlankDistractors = listOf("sad", "angry", "sorry", "afraid", "bored", "tired", "lonely", "upset", "scared", "worried", "sick", "hungry", "thirsty", "sleepy", "cold", "weak", "shy", "poor"),
            quizConflicts = listOf(33419L, 33420L, 33421L, 33424L, 33402L, 33405L)),

        WordEntity(id = 33402, setId = 334, languagePair = "en-ru", rarity = "COMMON",
            original = "joy", transliteration = "[ʤɔɪ]", translation = "радость",
            definition = "A bright happy feeling — like jumping up when you win a game.",
            definitionNative = "Светлое весёлое чувство — когда хочется прыгать от победы.",
            example = "My daughter shouted with joy when she saw her birthday cake.",
            exampleNative = "Моя дочь закричала от joy, когда увидела свой торт на день рождения.",
            pos = "noun", semanticGroup = "psychology_emotions_positive", fillInBlankExclusions = listOf(33403L, 33404L, 33407L, 33417L),
            fillInBlankDistractors = listOf("fear", "pain", "anger", "sadness", "hate", "shame", "worry", "stress", "boredom", "horror", "grief", "hunger", "thirst", "cold", "illness", "trouble", "danger"),
            quizConflicts = listOf(33415L, 33419L, 33420L, 33421L, 33425L, 33401L, 33403L, 33404L)),

        WordEntity(id = 33403, setId = 334, languagePair = "en-ru", rarity = "COMMON",
            original = "hope", transliteration = "[hoʊp]", translation = "надежда",
            definition = "The feeling that something good can still happen — even after a bad day.",
            definitionNative = "Чувство, что хорошее ещё впереди — даже после неудачного дня.",
            example = "There is still hope that we will find our lost cat.",
            exampleNative = "Ещё есть hope, что мы найдём нашу пропавшую кошку.",
            pos = "noun", semanticGroup = "psychology_emotions_positive", fillInBlankExclusions = listOf(33402L, 33404L, 33407L),
            fillInBlankDistractors = listOf("fear", "danger", "anger", "sadness", "worry", "joy", "shame", "regret", "risk", "sorrow", "anxiety", "pain", "hate", "boredom", "trouble", "peace", "love", "luck"),
            quizConflicts = listOf(33425L, 33402L, 33412L, 33422L)),

        WordEntity(id = 33404, setId = 334, languagePair = "en-ru", rarity = "COMMON",
            original = "peace", transliteration = "[pis]", translation = "покой / мир (на душе)",
            definition = "A quiet calm feeling — no noise, no fight, no worry inside.",
            definitionNative = "Тихое внутреннее состояние — ни шума, ни ссоры, ни тревоги.",
            example = "The children are asleep, so I can finally read in peace.",
            exampleNative = "Дети спят, и я наконец могу почитать в peace.",
            pos = "noun", semanticGroup = "psychology_emotions_positive", fillInBlankExclusions = listOf(33402L, 33403L, 33407L),
            fillInBlankDistractors = listOf("fear", "pain", "anger", "danger", "trouble", "sadness", "shame", "horror", "panic", "sorrow", "hate", "stress", "tears", "hunger", "debt", "doubt", "love", "surprise"),
            quizConflicts = listOf(33402L, 33419L, 33405L)),

        WordEntity(id = 33405, setId = 334, languagePair = "en-ru", rarity = "COMMON",
            original = "calm", transliteration = "[kɑm]", translation = "спокойный",
            definition = "Not worried or upset — breathing slowly, speaking softly.",
            definitionNative = "Такой, кто не тревожится и не суетится — дышит ровно, говорит мягко.",
            example = "Don't shout, stay calm — it's only a small spider.",
            exampleNative = "Не кричи, оставайся calm — это всего лишь маленький паук.",
            pos = "adjective", semanticGroup = "psychology_emotions_positive", fillInBlankExclusions = listOf(33401L, 33406L),
            fillInBlankDistractors = listOf("angry", "afraid", "sad", "scared", "nervous", "upset", "worried", "unhappy", "lonely", "hungry", "tired", "ill", "rude", "dirty", "wet", "cold", "thirsty", "late"),
            quizConflicts = listOf(33401L, 33419L, 33404L)),

        // ── psychology_emotions_negative (5) ──────────────────────────────

        WordEntity(id = 33406, setId = 334, languagePair = "en-ru", rarity = "COMMON",
            original = "sad", transliteration = "[sæd]", translation = "грустный",
            definition = "Feeling bad inside — like when a friend has to leave for a long time.",
            definitionNative = "Такой, кому плохо внутри — как при долгом расставании с другом.",
            example = "She was very sad when her old cat died.",
            exampleNative = "Она была очень sad, когда умер её старый кот.",
            pos = "adjective", semanticGroup = "psychology_emotions_negative", fillInBlankExclusions = listOf(33401L, 33405L, 33409L),
            fillInBlankDistractors = listOf("happy", "glad", "excited", "cheerful", "pleased", "proud", "bored", "jealous", "lucky", "hungry", "thirsty", "sleepy", "funny", "lazy", "noisy", "rich", "clever", "polite"),
            quizConflicts = listOf(33409L, 33410L, 33419L, 33407L)),

        WordEntity(id = 33407, setId = 334, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "fear", transliteration = "[fɪr]", translation = "страх",
            definition = "The feeling you get when something bad might hurt you — your heart beats fast.",
            definitionNative = "Чувство, которое приходит при опасности, — сердце стучит быстро.",
            example = "He never climbs ladders because of his fear of heights.",
            exampleNative = "Он никогда не лазает по лестницам из-за своего fear высоты.",
            pos = "noun", semanticGroup = "psychology_emotions_negative", fillInBlankExclusions = listOf(33408L),
            fillInBlankDistractors = listOf("love", "hope", "dream", "joy", "need", "taste", "enjoyment", "knowledge", "choice", "habit", "idea", "picture", "view", "lack", "list", "map", "photo", "story"),
            quizConflicts = listOf(33408L, 33406L, 33415L)),

        WordEntity(id = 33408, setId = 334, languagePair = "en-ru", rarity = "COMMON",
            original = "hate", transliteration = "[heɪt]", translation = "ненавидеть",
            definition = "To not like something at all — like rotten food or a cruel joke.",
            definitionNative = "Совсем не любить что-то — как испорченную еду или злую шутку.",
            example = "Please don't cook fish again — I hate it!",
            exampleNative = "Пожалуйста, не готовь больше рыбу — я её hate!",
            pos = "verb", semanticGroup = "psychology_emotions_negative", fillInBlankExclusions = listOf(33410L, 33422L, 33423L, 33424L),
            fillInBlankDistractors = listOf("love", "like", "enjoy", "want", "need", "prefer", "miss", "adore", "admire", "trust", "thank", "teach", "wear", "drive", "read", "hear", "visit"),
            quizConflicts = listOf(33424L, 33407L)),

        WordEntity(id = 33409, setId = 334, languagePair = "en-ru", rarity = "COMMON",
            original = "tired", transliteration = "[taɪərd]", translation = "усталый",
            definition = "Wanting to rest — your body and head feel heavy after a long day.",
            definitionNative = "Такой, кому хочется отдохнуть — тело и голова тяжёлые после долгого дня.",
            example = "You yawn all the time — are you tired?",
            exampleNative = "Ты всё время зеваешь — ты tired?",
            pos = "adjective", semanticGroup = "psychology_emotions_negative", fillInBlankExclusions = listOf(33401L, 33406L),
            quizConflicts = listOf(33406L),
            fillInBlankDistractors = listOf("happy", "angry", "excited", "afraid", "surprised", "jealous", "thirsty", "noisy", "fast", "funny", "loud", "lucky", "polite", "brave", "clean", "young")),

        WordEntity(id = 33410, setId = 334, languagePair = "en-ru", rarity = "COMMON",
            original = "cry", transliteration = "[kraɪ]", translation = "плакать",
            definition = "To let tears fall from your eyes when you feel hurt or very sad.",
            definitionNative = "Ронять слёзы из глаз, когда обидно, больно или очень грустно.",
            example = "The baby began to cry because he was hungry.",
            exampleNative = "Малыш начал cry, потому что был голоден.",
            pos = "verb", semanticGroup = "psychology_emotions_negative", fillInBlankExclusions = listOf(33408L, 33411L, 33420L, 33421L),
            fillInBlankDistractors = listOf("laugh", "smile", "sing", "dance", "clap", "jump", "run", "read", "write", "swim", "draw", "count", "study", "drive", "paint", "shop", "whistle", "ski"),
            quizConflicts = listOf(33406L)),

        // ── psychology_processes (5) ──────────────────────────────────────

        WordEntity(id = 33411, setId = 334, languagePair = "en-ru", rarity = "COMMON",
            original = "think", transliteration = "[θɪŋk]", translation = "думать",
            definition = "To use your head to find an answer, an idea or a plan.",
            definitionNative = "Работать головой — искать ответ, решать задачу или строить план.",
            example = "Stop and think before you answer this difficult question.",
            exampleNative = "Остановись и think, прежде чем отвечать на этот трудный вопрос.",
            pos = "verb", semanticGroup = "psychology_processes", fillInBlankExclusions = listOf(33410L, 33412L, 33413L, 33414L, 33415L, 33420L, 33421L),
            fillInBlankDistractors = listOf("sleep", "cry", "shout", "dance", "sing", "fight", "jump", "run", "eat", "shop", "cook", "swim", "fly", "drive", "paint", "kiss", "travel", "climb"),
            quizConflicts = listOf(33416L, 33412L, 33413L, 33415L)),

        WordEntity(id = 33412, setId = 334, languagePair = "en-ru", rarity = "COMMON",
            original = "dream", transliteration = "[drim]", translation = "мечтать",
            definition = "To picture happy future things in your head — like a big trip or a new home.",
            definitionNative = "Рисовать в голове хорошее будущее — большую поездку или новый дом.",
            example = "Close your eyes and dream about your perfect summer holiday.",
            exampleNative = "Закрой глаза и dream о своём идеальном летнем отпуске.",
            pos = "verb", semanticGroup = "psychology_processes", fillInBlankExclusions = listOf(33411L, 33413L, 33414L, 33415L, 33421L),
            quizConflicts = listOf(33416L, 33403L, 33411L, 33422L),
            fillInBlankDistractors = listOf("worry", "argue", "complain", "cry", "shout", "laugh", "quarrel", "fight", "read", "write", "ask", "learn", "study", "lie", "email")),

        WordEntity(id = 33413, setId = 334, languagePair = "en-ru", rarity = "COMMON",
            original = "remember", transliteration = "[rɪˈmɛmbər]", translation = "помнить",
            definition = "To keep something in your head — a face, a date or an old song.",
            definitionNative = "Хранить в голове — лицо, дату или старую песню.",
            example = "Do you still remember our first day at school, ten years ago?",
            exampleNative = "Ты ещё remember наш первый день в школе десять лет назад?",
            pos = "verb", semanticGroup = "psychology_processes", fillInBlankExclusions = listOf(33408L, 33411L, 33412L, 33414L, 33415L, 33424L, 33425L),
            fillInBlankDistractors = listOf("want", "need", "plan", "choose", "guess", "believe", "learn", "study", "teach", "solve", "promise", "prepare", "visit", "order", "buy", "invite", "follow", "open", "join"),
            quizConflicts = listOf(33416L, 33411L, 33414L)),

        WordEntity(id = 33414, setId = 334, languagePair = "en-ru", rarity = "COMMON",
            original = "forget", transliteration = "[fərˈɡɛt]", translation = "забывать",
            definition = "To lose something from your head — like a name or where you put your keys.",
            definitionNative = "Потерять что-то из головы — имя или место, куда положил ключи.",
            example = "Write it down now, or you will forget it by tomorrow.",
            exampleNative = "Запиши это сейчас, или к завтрашнему дню ты это forget.",
            pos = "verb", semanticGroup = "psychology_processes", fillInBlankExclusions = listOf(33411L, 33412L, 33413L, 33415L, 33423L),
            fillInBlankDistractors = listOf("remember", "learn", "know", "understand", "believe", "love", "like", "need", "want", "find", "buy", "hear", "eat", "sell", "choose", "teach", "win", "enjoy"),
            quizConflicts = listOf(33413L)),

        WordEntity(id = 33415, setId = 334, languagePair = "en-ru", rarity = "COMMON",
            original = "feel", transliteration = "[fil]", translation = "чувствовать",
            definition = "To notice something inside you or on your skin — joy, pain, cold or a soft touch.",
            definitionNative = "Замечать то, что происходит внутри тебя или на коже, — радость, боль, холод.",
            example = "Can you feel the warm wind on your face?",
            exampleNative = "Ты можешь feel тёплый ветер на своём лице?",
            pos = "verb", semanticGroup = "psychology_processes", fillInBlankExclusions = listOf(33411L, 33412L, 33413L, 33414L),
            fillInBlankDistractors = listOf("smell", "taste", "drink", "know", "understand", "believe", "follow", "count", "eat", "wear", "buy", "read", "cook", "cut", "sell", "drive", "wash", "teach"),
            quizConflicts = listOf(33411L, 33417L, 33418L, 33419L, 33402L, 33407L)),

        // ── psychology_concepts (5) ───────────────────────────────────────

        WordEntity(id = 33416, setId = 334, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "mind", transliteration = "[maɪnd]", translation = "разум",
            definition = "The part of you that thinks and remembers — where ideas live.",
            definitionNative = "Часть тебя, которая думает и помнит — там живут идеи.",
            example = "Chess trains the mind, not the body.",
            exampleNative = "Шахматы тренируют mind, а не тело.",
            pos = "noun", semanticGroup = "psychology_concepts", fillInBlankExclusions = listOf(33417L, 33418L, 33419L),
            fillInBlankDistractors = listOf("stomach", "mood", "voice", "skin", "back", "neck", "arm", "leg", "nose", "hand", "shoulder", "knee", "foot", "ear", "throat", "hair", "face", "tongue"),
            quizConflicts = listOf(33411L, 33412L, 33413L, 33417L, 33418L)),

        WordEntity(id = 33417, setId = 334, languagePair = "en-ru", rarity = "COMMON",
            original = "heart", transliteration = "[hɑrt]", translation = "сердце",
            definition = "The part of you that beats in your chest — and where love is said to live.",
            definitionNative = "То, что стучит у тебя в груди — говорят, там живёт и любовь.",
            example = "Your heart pumps blood around your whole body.",
            exampleNative = "Твоё heart качает кровь по всему телу.",
            pos = "noun", semanticGroup = "psychology_concepts", fillInBlankExclusions = listOf(33416L, 33418L, 33419L),
            fillInBlankDistractors = listOf("head", "brain", "soul", "mind", "stomach", "face", "mouth", "hand", "nose", "ear", "leg", "arm", "back", "eye", "knee", "foot", "finger", "neck"),
            quizConflicts = listOf(33416L, 33425L, 33418L, 33415L)),

        WordEntity(id = 33418, setId = 334, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "soul", transliteration = "[soʊl]", translation = "душа",
            definition = "The deepest part of you — what makes you really you, not just your body.",
            definitionNative = "Самое глубокое в тебе — что делает тебя тобой, а не просто телом.",
            example = "Many people believe that the soul lives on after the body dies.",
            exampleNative = "Многие верят, что soul продолжает жить после смерти тела.",
            pos = "noun", semanticGroup = "psychology_concepts", fillInBlankExclusions = listOf(33416L, 33417L, 33419L),
            quizConflicts = listOf(33416L, 33417L, 33415L),
            fillInBlankDistractors = listOf("brain", "head", "face", "blood", "mood", "smile", "hand", "skin", "stomach", "tongue", "eye", "nose", "throat", "back", "leg", "finger", "neck")),

        WordEntity(id = 33419, setId = 334, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "mood", transliteration = "[mud]", translation = "настроение",
            definition = "The way you feel right now — good, bad, angry or just so-so.",
            definitionNative = "То, как ты себя чувствуешь сейчас — весело, грустно, сердито или средне.",
            example = "Good weather always puts me in a good mood.",
            exampleNative = "Хорошая погода всегда приводит меня в хорошее mood.",
            pos = "noun", semanticGroup = "psychology_concepts", fillInBlankExclusions = listOf(33416L, 33417L, 33418L),
            fillInBlankDistractors = listOf("smile", "dream", "thought", "heart", "mind", "soul", "laugh", "idea", "memory", "hope", "voice", "room", "job", "story", "school", "picture", "meal", "song"),
            quizConflicts = listOf(33415L, 33401L, 33402L, 33404L, 33405L, 33406L)),

        WordEntity(id = 33420, setId = 334, languagePair = "en-ru", rarity = "COMMON",
            original = "smile", transliteration = "[smaɪl]", translation = "улыбаться",
            definition = "To turn up the corners of your mouth to show good feelings.",
            definitionNative = "Поднять уголки рта — показать, что тебе хорошо или приятно.",
            example = "Everyone, look at the camera and smile for the photo.",
            exampleNative = "Посмотрите все в камеру и smile для фото.",
            pos = "verb", semanticGroup = "psychology_concepts", fillInBlankExclusions = listOf(33410L, 33421L),
            fillInBlankDistractors = listOf("cry", "shout", "yawn", "sneeze", "cough", "argue", "fight", "sleep", "eat", "read", "cook", "drive", "study", "write", "shop", "climb", "swim", "travel"),
            quizConflicts = listOf(33401L, 33402L, 33421L)),

        // ── psychology_actions (5) ────────────────────────────────────────

        WordEntity(id = 33421, setId = 334, languagePair = "en-ru", rarity = "COMMON",
            original = "laugh", transliteration = "[læf]", translation = "смеяться",
            definition = "To make happy sounds with your voice when something is very funny.",
            definitionNative = "Издавать весёлые звуки голосом, когда что-то очень забавно.",
            example = "Everyone started to laugh when he told a funny joke.",
            exampleNative = "Все начали laugh, когда он рассказал смешную шутку.",
            pos = "verb", semanticGroup = "psychology_actions", fillInBlankExclusions = listOf(33410L, 33411L, 33412L, 33413L, 33420L, 33422L, 33423L, 33424L, 33425L),
            fillInBlankDistractors = listOf("cry", "argue", "fight", "complain", "worry", "yawn", "sneeze", "cough", "sleep", "study", "cook", "write", "read", "drive", "swim", "shop", "pack", "work"),
            quizConflicts = listOf(33401L, 33402L, 33420L)),

        WordEntity(id = 33422, setId = 334, languagePair = "en-ru", rarity = "COMMON",
            original = "want", transliteration = "[wɔnt]", translation = "хотеть",
            definition = "To wish for something — like a toy, a cookie or a hug from your mum.",
            definitionNative = "Стремиться что-то получить — игрушку, печенье или мамины объятия.",
            example = "I'm so thirsty — I want a big glass of water!",
            exampleNative = "Мне так хочется пить — я want большой стакан воды!",
            pos = "verb", semanticGroup = "psychology_actions", fillInBlankExclusions = listOf(33421L, 33423L, 33424L, 33425L),
            fillInBlankDistractors = listOf("hate", "forget", "fear", "remember", "believe", "know", "feel", "miss", "hear", "lose", "sell", "break", "wash", "read", "wear", "teach", "visit", "follow", "win", "cook"),
            quizConflicts = listOf(33412L, 33423L, 33424L, 33425L, 33403L)),

        WordEntity(id = 33423, setId = 334, languagePair = "en-ru", rarity = "COMMON",
            original = "need", transliteration = "[nid]", translation = "нуждаться",
            definition = "To not be able to live well without something — like food, sleep or a friend.",
            definitionNative = "Не мочь нормально жить без чего-то — еды, сна или друга.",
            example = "All plants and animals need water to live.",
            exampleNative = "Все растения и животные need в воде, чтобы жить.",
            pos = "verb", semanticGroup = "psychology_actions", fillInBlankExclusions = listOf(33421L, 33422L, 33424L, 33425L),
            fillInBlankDistractors = listOf("hate", "fear", "forget", "dislike", "refuse", "waste", "lose", "make", "sell", "buy", "cook", "break", "hear", "wash", "teach", "wear", "read", "send", "clean"),
            quizConflicts = listOf(33425L, 33422L)),

        WordEntity(id = 33424, setId = 334, languagePair = "en-ru", rarity = "COMMON",
            original = "like", transliteration = "[laɪk]", translation = "нравиться",
            definition = "To find something nice or pleasant — but not as strong as love.",
            definitionNative = "Находить что-то милым или приятным — но слабее, чем любить.",
            example = "I like my new teacher because she is kind and patient.",
            exampleNative = "Мне like моя новая учительница, потому что она добрая и терпеливая.",
            pos = "verb", semanticGroup = "psychology_actions", fillInBlankExclusions = listOf(33408L, 33421L, 33422L, 33423L),
            fillInBlankDistractors = listOf("hate", "dislike", "fear", "avoid", "doubt", "blame", "ignore", "forget", "punish", "hurt", "lose", "push", "teach", "sell", "fight", "break", "hit"),
            quizConflicts = listOf(33401L, 33425L, 33408L, 33422L)),

        WordEntity(id = 33425, setId = 334, languagePair = "en-ru", rarity = "COMMON",
            original = "love", transliteration = "[lʌv]", translation = "любить",
            definition = "To care a lot about someone or something — your family, your home, your dog.",
            definitionNative = "Очень дорожить кем-то или чем-то — семьёй, домом, собакой.",
            example = "They love each other so much that they are getting married.",
            exampleNative = "Они так сильно love друг друга, что женятся.",
            pos = "verb", semanticGroup = "psychology_actions", fillInBlankExclusions = listOf(33408L, 33413L, 33421L, 33422L, 33423L, 33424L),
            fillInBlankDistractors = listOf("hate", "fear", "dislike", "avoid", "doubt", "ignore", "blame", "annoy", "bore", "scare", "forget", "hurt", "punish", "push", "disturb", "beat", "hit", "lose"),
            quizConflicts = listOf(33417L, 33422L, 33423L, 33424L, 33402L, 33403L)),
    )
}
