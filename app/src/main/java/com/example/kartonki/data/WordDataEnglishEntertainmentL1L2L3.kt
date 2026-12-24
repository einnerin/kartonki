package com.example.kartonki.data

import com.example.kartonki.data.db.entity.WordEntity
import com.example.kartonki.data.db.entity.WordSetEntity

/**
 * English vocabulary — Развлечения и досуг (levels 1-3).
 *
 * Set 351: «Развлечения и досуг» — основы (L1, COMMON+UNCOMMON):
 *          игры, шоу, вечеринки, детские забавы.
 * Set 352: «Развлечения и досуг» — продвинутые (L2, UNCOMMON+RARE):
 *          жанры экрана, события, гейминг, стриминг, фан-культура.
 * Set 353: «Развлечения и досуг» — углублённые (L3, RARE+EPIC):
 *          индустрия, продакшн, киноязык, гейм-дизайн, фандом.
 *
 * Слова не пересекаются с темами «Культура и искусство» (en-ru: 23, 60, 80,
 * 202, 205, 206, 224, 225, 238, 239, 242, 245, 259, 321) и «Спорт» (17, 210,
 * 253). Все cross-topic совпадения лежат вне Культуры/Спорта (Транспорт,
 * Технологии, Лингвистика, Семья, Город) — допустимо.
 *
 * Распределение редкости:
 *   Set 351: 20 COMMON + 5 UNCOMMON.
 *   Set 352: 16 UNCOMMON + 9 RARE.
 *   Set 353: 22 RARE + 3 EPIC.
 *
 * SemanticGroups (5 × 5 в каждом сете):
 *   Set 351:
 *     entertainment_party_social   — party, picnic, sleepover, club, friend
 *     entertainment_humor_fun      — fun, joke, laugh, magic, trick
 *     entertainment_kids_outdoor   — swing, slide, kite, hopscotch, bowling
 *     entertainment_games_indoor   — game, toy, puzzle, riddle, quiz
 *     entertainment_show_event     — video, show, prize, ticket, ride
 *   Set 352:
 *     entertainment_screen_genres  — drama, thriller, anime, sitcom, prequel
 *     entertainment_offline_events — festival, escape-room, karaoke, paintball, cosplay
 *     entertainment_gaming_gear    — gamer, console, controller, mod, multiplayer
 *     entertainment_streaming      — stream, podcast, playlist, unboxing, binge-watch
 *     entertainment_fan_meta       — spoiler, leaderboard, achievement, glitch, fanfic
 *   Set 353:
 *     entertainment_storytelling   — antihero, plot-twist, denouement, mockumentary, trope
 *     entertainment_film_craft     — easter-egg, soundtrack, tracking-shot, jump-scare, blooper
 *     entertainment_game_design    — sandbox, indie-game, roguelike, RPG, MMO
 *     entertainment_production     — worldbuilding, lore, canon, showrunner, finale
 *     entertainment_fan_culture    — speedrun, fandom, esports, grind, leveling
 *
 * Word IDs: setId × 100 + position (35101..35125, 35201..35225, 35301..35325).
 */
object WordDataEnglishEntertainmentL1L2L3 {

    val sets: List<WordSetEntity> = listOf(
        WordSetEntity(
            id = 351, name = "Развлечения и досуг",
            description = "Базовая лексика про игры, кино и хобби для повседневных разговоров",
            languagePair = "en-ru",
            orderIndex = 302,
            topic = "Развлечения и досуг", level = 1),
        WordSetEntity(
            id = 352, name = "Развлечения и досуг",
            description = "Продвинутая лексика развлечений: жанры, события, гейминг, стриминг",
            languagePair = "en-ru",
            orderIndex = 303,
            topic = "Развлечения и досуг", level = 2),
        WordSetEntity(
            id = 353, name = "Развлечения и досуг",
            description = "Углублённая лексика индустрии: продакшн, киноязык, гейм-дизайн, ивенты",
            languagePair = "en-ru",
            orderIndex = 304,
            topic = "Развлечения и досуг", level = 3),
    )

    val words: List<WordEntity> = listOf(

        // ╔══════════════════════════════════════════════════════════════════╗
        // ║ Set 351 — Развлечения и досуг: основы (L1, COMMON+UNCOMMON)      ║
        // ╚══════════════════════════════════════════════════════════════════╝

        // ── entertainment_party_social (5) ────────────────────────────────

        WordEntity(id = 35101, setId = 351, languagePair = "en-ru", rarity = "COMMON",
            original = "party", transliteration = "[ˈpɑrti]", translation = "вечеринка",
            definition = "A happy meeting where people eat, talk, dance and have fun.",
            definitionNative = "Весёлая встреча, где люди едят, болтают, танцуют и развлекаются.",
            example = "We danced and ate cake at her birthday party.",
            exampleNative = "Мы танцевали и ели торт на party в честь её дня рождения.",
            pos = "noun", semanticGroup = "entertainment_party_social", fillInBlankExclusions = listOf(35102L, 35103L, 35104L, 35105L, 35116L),
            fillInBlankDistractors = listOf("card", "present", "candle", "balloon", "wish", "song", "hat", "letter", "ticket", "toy", "prize", "photo", "message", "riddle", "puzzle", "calendar"),
            quizConflicts = listOf(35104L, 35106L, 35122L, 35102L, 35103L)),

        WordEntity(id = 35102, setId = 351, languagePair = "en-ru", rarity = "COMMON",
            original = "picnic", transliteration = "[ˈpɪknɪk]", translation = "пикник",
            definition = "A meal eaten outside on the grass, often with sandwiches and fruit.",
            definitionNative = "Обед на траве под открытым небом — часто с бутербродами и фруктами.",
            example = "We took sandwiches and a blanket to the park for a picnic.",
            exampleNative = "Мы взяли в парк бутерброды и плед для picnic.",
            pos = "noun", semanticGroup = "entertainment_party_social", fillInBlankExclusions = listOf(35101L, 35103L, 35104L, 35105L),
            quizConflicts = listOf(35101L, 35103L),
            fillInBlankDistractors = listOf("quiz", "prize", "ticket", "riddle", "toy", "joke", "puzzle", "haircut", "shower", "bath", "test", "passport", "job", "doctor", "taxi")),

        WordEntity(id = 35103, setId = 351, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "sleepover", transliteration = "[ˈslipˌoʊvər]", translation = "ночёвка у друзей",
            definition = "A night when kids stay at a friend's house to play, eat and chat.",
            definitionNative = "Детские посиделки в гостях до самого утра: игры, болтовня и сон в спальниках.",
            example = "At the sleepover, the girls put on pyjamas and slept side by side on the floor.",
            exampleNative = "На sleepover девочки надели пижамы и спали рядышком на полу.",
            pos = "noun", semanticGroup = "entertainment_party_social", fillInBlankExclusions = listOf(35101L, 35102L, 35104L, 35116L, 35120L, 35122L),
            fillInBlankDistractors = listOf("picnic", "concert", "quiz", "match", "lunch", "barbecue", "parade", "lesson", "exam", "breakfast", "wedding", "meeting", "interview", "race", "haircut", "auction", "rehearsal"),
            quizConflicts = listOf(35101L, 35102L)),

        WordEntity(id = 35104, setId = 351, languagePair = "en-ru", rarity = "COMMON",
            original = "club", transliteration = "[kləb]", translation = "клуб (по интересам)",
            definition = "A group of people who meet often to share a hobby or activity.",
            definitionNative = "Группа людей, регулярно встречающихся ради общего хобби или занятия.",
            example = "We meet every Tuesday at the school chess club.",
            exampleNative = "Мы встречаемся каждый вторник в школьном шахматном club.",
            pos = "noun", semanticGroup = "entertainment_party_social", fillInBlankExclusions = listOf(35101L, 35102L, 35103L, 35105L, 35116L),
            fillInBlankDistractors = listOf("board", "piece", "clock", "prize", "puzzle", "trophy", "book", "video", "photo", "bag", "box", "ticket", "joke", "rule", "letter", "king"),
            quizConflicts = listOf(35101L)),

        WordEntity(id = 35105, setId = 351, languagePair = "en-ru", rarity = "COMMON",
            original = "friend", transliteration = "[frɛnd]", translation = "друг / подруга",
            definition = "A person you like a lot and spend free time with for fun.",
            definitionNative = "Человек, с которым тебе хорошо и которому можно доверять.",
            example = "I tell my best friend all my secrets.",
            exampleNative = "Я рассказываю своему лучшему friend все свои секреты.",
            pos = "noun", semanticGroup = "entertainment_party_social", fillInBlankExclusions = listOf(35102L, 35103L, 35104L),
            fillInBlankDistractors = listOf("toy", "game", "joke", "prize", "kite", "puzzle", "trick", "picture", "shirt", "idea", "ticket", "score", "dress", "photo", "video", "result", "jacket")),

        // ── entertainment_humor_fun (5) ───────────────────────────────────

        WordEntity(id = 35106, setId = 351, languagePair = "en-ru", rarity = "COMMON",
            original = "fun", transliteration = "[fən]", translation = "веселье",
            definition = "A pleasant feeling you get from doing something that you enjoy.",
            definitionNative = "Радостное настроение, когда смеёшься, играешь и совсем не скучаешь.",
            example = "We had so much fun at the water park last summer.",
            exampleNative = "У нас было столько fun в аквапарке прошлым летом.",
            pos = "noun", semanticGroup = "entertainment_humor_fun", fillInBlankExclusions = listOf(35107L, 35109L, 35110L),
            quizConflicts = listOf(35107L, 35108L, 35101L, 35116L),
            fillInBlankDistractors = listOf("magic", "art", "homework", "silence", "sadness", "snow", "furniture", "traffic", "advice", "paper", "electricity", "medicine", "grammar", "glue", "maths", "petrol")),

        WordEntity(id = 35107, setId = 351, languagePair = "en-ru", rarity = "COMMON",
            original = "joke", transliteration = "[ʤoʊk]", translation = "шутка",
            definition = "A short funny story or remark that makes people smile or giggle.",
            definitionNative = "Короткая смешная история или фраза, от которой улыбаются или хихикают.",
            example = "Grandpa told a silly joke and everyone at the table giggled.",
            exampleNative = "Дедушка рассказал глупую joke, и все за столом захихикали.",
            pos = "noun", semanticGroup = "entertainment_humor_fun", fillInBlankExclusions = listOf(35106L, 35109L, 35110L, 35119L),
            fillInBlankDistractors = listOf("game", "toy", "trick", "puzzle", "video", "quiz", "cartoon", "song", "hat", "dance", "picture", "prize", "face", "kite", "book", "ticket", "rule"),
            quizConflicts = listOf(35106L, 35108L, 35110L, 35119L)),

        WordEntity(id = 35108, setId = 351, languagePair = "en-ru", rarity = "COMMON",
            original = "laugh", transliteration = "[læf]", translation = "смеяться",
            definition = "To make happy sounds when something is funny or makes you smile.",
            definitionNative = "Издавать радостные звуки «ха-ха», когда тебя что-то развеселило.",
            example = "The clown's big red nose made the children laugh.",
            exampleNative = "Большой красный нос клоуна заставил детей laugh.",
            pos = "verb", semanticGroup = "entertainment_humor_fun",
            quizConflicts = listOf(35106L, 35107L),
            fillInBlankDistractors = listOf("sneeze", "cough", "yawn", "snore", "sleep", "read", "cook", "swim", "write", "drive", "wash", "fly", "study", "count", "build", "ski", "knit")),

        WordEntity(id = 35109, setId = 351, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "magic", transliteration = "[ˈmæʤɪk]", translation = "магия / волшебство",
            definition = "Tricks or wonderful events that look like they break the usual rules.",
            definitionNative = "Фокусы или чудеса, которые выглядят так, будто нарушают обычные правила.",
            example = "The wizard used magic to turn the frog into a prince.",
            exampleNative = "Волшебник с помощью magic превратил лягушку в принца.",
            pos = "noun", semanticGroup = "entertainment_humor_fun", fillInBlankExclusions = listOf(35106L, 35107L, 35110L),
            quizConflicts = listOf(35122L, 35110L),
            fillInBlankDistractors = listOf("humour", "maths", "paint", "glue", "chalk", "grammar", "electricity", "cheese", "money", "paper", "petrol", "snow", "sport", "geography", "homework", "housework")),

        WordEntity(id = 35110, setId = 351, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "trick", transliteration = "[trɪk]", translation = "трюк / фокус",
            definition = "A clever action that surprises people because they cannot see how it works.",
            definitionNative = "Ловкое действие, которое удивляет людей или создаёт впечатление чуда.",
            example = "The magician's best trick is pulling a rabbit out of an empty hat.",
            exampleNative = "Лучший trick фокусника — достать кролика из пустой шляпы.",
            pos = "noun", semanticGroup = "entertainment_humor_fun", fillInBlankExclusions = listOf(35106L, 35107L, 35109L, 35116L),
            quizConflicts = listOf(35107L, 35109L, 35118L, 35119L, 35122L),
            fillInBlankDistractors = listOf("toy", "ticket", "prize", "costume", "riddle", "suit", "party", "holiday", "video", "song", "book", "school", "meal", "kite", "garden", "letter")),

        // ── entertainment_kids_outdoor (5) ────────────────────────────────

        WordEntity(id = 35111, setId = 351, languagePair = "en-ru", rarity = "COMMON",
            original = "swing", transliteration = "[swɪŋ]", translation = "качели",
            definition = "A seat hung by ropes that kids ride to move back and forth in the air.",
            definitionNative = "Сиденье на верёвках, на котором дети катаются вперёд и назад.",
            example = "Push me higher on the swing, Dad!",
            exampleNative = "Папа, раскачай меня на swing ещё выше!",
            pos = "noun", semanticGroup = "entertainment_kids_outdoor", fillInBlankExclusions = listOf(35112L, 35113L, 35114L, 35115L, 35117L, 35118L),
            quizConflicts = listOf(35112L, 35125L),
            fillInBlankDistractors = listOf("kite", "bench", "bike", "grass", "horse", "bus", "sofa", "chair", "train", "carpet", "boat", "roof", "beach", "stairs", "table")),

        WordEntity(id = 35112, setId = 351, languagePair = "en-ru", rarity = "COMMON",
            original = "slide", transliteration = "[slaɪd]", translation = "горка (детская)",
            definition = "A long smooth ramp at a park that kids climb up and zip down.",
            definitionNative = "Длинный гладкий скат в парке: залезаешь наверх и съезжаешь вниз.",
            example = "First climb the steps, then sit and go down the slide.",
            exampleNative = "Сначала поднимись по ступенькам, потом сядь и скатись вниз по slide.",
            pos = "noun", semanticGroup = "entertainment_kids_outdoor", fillInBlankExclusions = listOf(35111L, 35113L, 35114L, 35115L),
            fillInBlankDistractors = listOf("swing", "kite", "bench", "sandpit", "toy", "ball", "tree", "table", "lamp", "gate", "fountain", "chair", "bridge", "flower", "window", "clock", "fence"),
            quizConflicts = listOf(35125L, 35111L)),

        WordEntity(id = 35113, setId = 351, languagePair = "en-ru", rarity = "COMMON",
            original = "kite", transliteration = "[kaɪt]", translation = "воздушный змей",
            definition = "A toy made of cloth and sticks that flies high on a long string.",
            definitionNative = "Игрушка из ткани и палочек, летящая высоко на длинной верёвке.",
            example = "The wind is strong, so let's fly a kite.",
            exampleNative = "Ветер сильный, давай запустим kite.",
            pos = "noun", semanticGroup = "entertainment_kids_outdoor", fillInBlankExclusions = listOf(35111L, 35112L, 35114L, 35115L),
            fillInBlankDistractors = listOf("ball", "bike", "doll", "puzzle", "swing", "slide", "game", "boat", "car", "book", "hat", "horse", "ticket", "chair", "tent", "spoon", "lamp"),
            quizConflicts = listOf(35117L)),

        WordEntity(id = 35114, setId = 351, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "hopscotch", transliteration = "[ˈhɑpˌskɑʧ]", translation = "классики (детская игра)",
            definition = "A kids' game with squares drawn on the ground that you jump through.",
            definitionNative = "Забава во дворе: прыгают на одной ноге по квадратам, нарисованным мелом.",
            example = "The girls drew squares on the pavement with chalk to play hopscotch.",
            exampleNative = "Девочки нарисовали мелом квадраты на асфальте, чтобы поиграть в hopscotch.",
            pos = "noun", semanticGroup = "entertainment_kids_outdoor", fillInBlankExclusions = listOf(35111L, 35112L, 35113L, 35115L),
            fillInBlankDistractors = listOf("hide-and-seek", "tag", "leapfrog", "bowling", "cards", "dominoes", "darts", "tennis", "football", "golf", "hockey", "volleyball", "basketball", "badminton", "snooker", "billiards", "poker"),
            quizConflicts = listOf(35116L)),

        WordEntity(id = 35115, setId = 351, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "bowling", transliteration = "[ˈboʊlɪŋ]", translation = "боулинг",
            definition = "A game in which you roll a heavy ball to knock down ten tall pins.",
            definitionNative = "Игра, в которой катят тяжёлый шар, чтобы сбить десять высоких кеглей.",
            example = "At bowling last night, I knocked down all ten pins with one ball.",
            exampleNative = "Вчера вечером в bowling я сбил все десять кеглей одним шаром.",
            pos = "noun", semanticGroup = "entertainment_kids_outdoor", fillInBlankExclusions = listOf(35111L, 35112L, 35113L, 35114L),
            fillInBlankDistractors = listOf("tennis", "golf", "snooker", "basketball", "hockey", "cricket", "volleyball", "football", "chess", "swimming", "badminton", "skating", "boxing", "rugby", "karate", "fencing", "cycling"),
            quizConflicts = listOf(35116L)),

        // ── entertainment_games_indoor (5) ────────────────────────────────

        WordEntity(id = 35116, setId = 351, languagePair = "en-ru", rarity = "COMMON",
            original = "game", transliteration = "[ɡeɪm]", translation = "игра (любая)",
            definition = "An activity with rules that people do for fun, alone or together.",
            definitionNative = "Развлечение с правилами для одного или для компании — например, шашки или прятки.",
            example = "Chess is a quiet game for two players.",
            exampleNative = "Шахматы — это тихая game для двух игроков.",
            pos = "noun", semanticGroup = "entertainment_games_indoor", fillInBlankExclusions = listOf(35110L, 35117L, 35118L, 35119L, 35120L, 35121L),
            fillInBlankDistractors = listOf("toy", "party", "joke", "prize", "picnic", "video", "club", "song", "dance", "room", "lesson", "ticket", "book", "film", "street", "school", "place"),
            quizConflicts = listOf(35106L, 35114L, 35115L, 35117L, 35118L, 35119L, 35120L)),

        WordEntity(id = 35117, setId = 351, languagePair = "en-ru", rarity = "COMMON",
            original = "toy", transliteration = "[tɔɪ]", translation = "игрушка",
            definition = "A small object made for children to play with at home.",
            definitionNative = "Машинка, кукла, мишка или другая вещь для детских забав.",
            example = "The baby sleeps with her favourite toy, a soft brown bear.",
            exampleNative = "Малышка спит со своей любимой toy — мягким коричневым мишкой.",
            pos = "noun", semanticGroup = "entertainment_games_indoor", fillInBlankExclusions = listOf(35116L, 35118L, 35119L, 35120L),
            quizConflicts = listOf(35113L, 35116L, 35118L),
            fillInBlankDistractors = listOf("game", "ball", "kite", "puzzle", "book", "story", "song", "food", "colour", "film", "dress", "drink", "shoe", "sport", "cup")),

        WordEntity(id = 35118, setId = 351, languagePair = "en-ru", rarity = "COMMON",
            original = "puzzle", transliteration = "[ˈpəzəl]", translation = "пазл / головоломка",
            definition = "A set of small pieces you fit together to make a picture or shape.",
            definitionNative = "Набор маленьких кусочков, которые соединяют, чтобы получить картинку или фигуру.",
            example = "There are 500 pieces in this puzzle, and one is missing.",
            exampleNative = "В этом puzzle 500 деталей, и одной не хватает.",
            pos = "noun", semanticGroup = "entertainment_games_indoor", fillInBlankExclusions = listOf(35116L, 35117L, 35119L, 35120L),
            quizConflicts = listOf(35110L, 35116L, 35117L, 35119L, 35120L),
            fillInBlankDistractors = listOf("riddle", "quiz", "joke", "kite", "swing", "prize", "video", "ticket", "film", "song", "party", "lesson", "race", "picnic", "letter", "photo")),

        WordEntity(id = 35119, setId = 351, languagePair = "en-ru", rarity = "COMMON",
            original = "riddle", transliteration = "[ˈrɪdəl]", translation = "загадка (с подвохом)",
            definition = "A short tricky question that makes you think and is fun to solve.",
            definitionNative = "Короткий хитрый вопрос: надо подумать, чтобы найти ответ.",
            example = "Here is a riddle: what gets wet while it dries you?",
            exampleNative = "Вот riddle: что становится мокрым, пока вытирает тебя?",
            pos = "noun", semanticGroup = "entertainment_games_indoor", fillInBlankExclusions = listOf(35116L, 35117L, 35118L, 35120L),
            fillInBlankDistractors = listOf("toy", "kite", "prize", "video", "party", "picnic", "swing", "ticket", "present", "map", "song", "sandwich", "key", "friend", "photo", "letter", "book"),
            quizConflicts = listOf(35107L, 35110L, 35116L, 35118L, 35120L)),

        WordEntity(id = 35120, setId = 351, languagePair = "en-ru", rarity = "COMMON",
            original = "quiz", transliteration = "[kwɪz]", translation = "викторина",
            definition = "A short test of questions, often played for fun in teams.",
            definitionNative = "Короткий набор вопросов, в который часто играют командами для развлечения.",
            example = "Our team answered every question in the quiz and won.",
            exampleNative = "Наша команда ответила на все вопросы quiz и победила.",
            pos = "noun", semanticGroup = "entertainment_games_indoor", fillInBlankExclusions = listOf(35116L, 35117L, 35118L, 35119L, 35122L),
            fillInBlankDistractors = listOf("race", "match", "lottery", "marathon", "picnic", "party", "joke", "song", "kite", "dance", "concert", "toy", "garden", "parade", "kitchen", "ticket"),
            quizConflicts = listOf(35122L, 35116L, 35118L, 35119L)),

        // ── entertainment_show_event (5) ──────────────────────────────────

        WordEntity(id = 35121, setId = 351, languagePair = "en-ru", rarity = "COMMON",
            original = "video", transliteration = "[ˈvɪdioʊ]", translation = "видео",
            definition = "A short clip with moving pictures and sound that you watch on a screen.",
            definitionNative = "Короткий ролик с движущимися картинками и звуком, который смотрят на экране.",
            example = "I filmed a short video of my cat on my phone.",
            exampleNative = "Я снял на телефон короткое video со своей кошкой.",
            pos = "noun", semanticGroup = "entertainment_show_event", fillInBlankExclusions = listOf(35122L, 35123L, 35124L, 35125L),
            fillInBlankDistractors = listOf("song", "game", "joke", "riddle", "puzzle", "poem", "party", "ticket", "letter", "toy", "book", "kite", "prize", "map", "recipe", "swing", "test"),
            quizConflicts = listOf(35122L)),

        WordEntity(id = 35122, setId = 351, languagePair = "en-ru", rarity = "COMMON",
            original = "show", transliteration = "[ʃoʊ]", translation = "представление / шоу",
            definition = "A live or recorded performance that an audience watches for fun.",
            definitionNative = "Живая или записанная постановка, которую зрители смотрят ради удовольствия.",
            example = "We have theatre tickets for a funny puppet show.",
            exampleNative = "У нас есть билеты в театр на смешное кукольное show.",
            pos = "noun", semanticGroup = "entertainment_show_event", fillInBlankExclusions = listOf(35121L, 35123L, 35124L, 35125L),
            fillInBlankDistractors = listOf("toy", "doll", "costume", "prize", "riddle", "puzzle", "box", "face", "hat", "head", "hand", "shop", "book", "kite", "string", "nose", "dress", "factory"),
            quizConflicts = listOf(35109L, 35110L, 35120L, 35121L, 35101L)),

        WordEntity(id = 35123, setId = 351, languagePair = "en-ru", rarity = "COMMON",
            original = "prize", transliteration = "[praɪz]", translation = "приз",
            definition = "Something nice you get for winning a game or contest.",
            definitionNative = "Что-то приятное, что получают за победу в игре или конкурсе.",
            example = "The first prize in the race was a new bike.",
            exampleNative = "Первым prize в гонке был новый велосипед.",
            pos = "noun", semanticGroup = "entertainment_show_event", fillInBlankExclusions = listOf(35121L, 35122L, 35124L, 35125L),
            fillInBlankDistractors = listOf("winner", "runner", "team", "lap", "judge", "rule", "ticket", "day", "question", "person", "lesson", "mistake", "hour", "minute", "word", "name", "joke", "song")),

        WordEntity(id = 35124, setId = 351, languagePair = "en-ru", rarity = "COMMON",
            original = "ticket", transliteration = "[ˈtɪkɪt]", translation = "билет (на мероприятие)",
            definition = "A small piece of paper that lets you enter a show, ride or event.",
            definitionNative = "Бумажка или код на телефоне, с которыми пускают в кино, цирк или на концерт.",
            example = "You cannot go into the cinema without a ticket.",
            exampleNative = "В кинотеатр нельзя войти без ticket.",
            pos = "noun", semanticGroup = "entertainment_show_event", fillInBlankExclusions = listOf(35121L, 35123L, 35125L),
            fillInBlankDistractors = listOf("prize", "video", "quiz", "game", "party", "toy", "puzzle", "kite", "riddle", "joke", "swing", "song", "picnic", "ball", "lamp", "spoon", "dance", "bicycle")),

        WordEntity(id = 35125, setId = 351, languagePair = "en-ru", rarity = "COMMON",
            original = "ride", transliteration = "[raɪd]", translation = "аттракцион (катание)",
            definition = "A big machine at a fair that spins you round or carries you up and down.",
            definitionNative = "Большая машина в парке развлечений, которая кружит, качает или мчит пассажиров.",
            example = "The roller coaster was the fastest ride in the park.",
            exampleNative = "Американские горки были самым быстрым ride в парке.",
            pos = "noun", semanticGroup = "entertainment_show_event", fillInBlankExclusions = listOf(35121L, 35122L, 35123L, 35124L),
            fillInBlankDistractors = listOf("toy", "game", "show", "kite", "race", "bike", "bus", "car", "horse", "runner", "dog", "boat", "bird", "swimmer", "path", "walk", "lift"),
            quizConflicts = listOf(35112L, 35111L)),

        // ╔══════════════════════════════════════════════════════════════════╗
        // ║ Set 352 — Развлечения и досуг: продвинутые (L2, UNCOMMON+RARE)   ║
        // ╚══════════════════════════════════════════════════════════════════╝

        // ── entertainment_screen_genres (5) ───────────────────────────────

        WordEntity(id = 35201, setId = 352, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "drama", transliteration = "[ˈdrɑmə]", translation = "драма (жанр)",
            definition = "A serious film or show about strong feelings and difficult situations.",
            definitionNative = "Серьёзный фильм или сериал о сильных чувствах и трудных ситуациях.",
            example = "The film is a serious drama about a mother who loses her job and her home.",
            exampleNative = "Этот фильм — серьёзная drama о матери, которая теряет работу и дом.",
            pos = "noun", semanticGroup = "entertainment_screen_genres", fillInBlankExclusions = listOf(35202L, 35203L, 35204L, 35205L),
            fillInBlankDistractors = listOf("comedy", "sitcom", "parody", "trailer", "podcast", "concert", "festival", "playlist", "cinema", "studio", "ticket", "poster", "quiz", "novel", "newspaper", "spotlight", "stadium"),
            quizConflicts = listOf(35202L, 35203L, 35204L, 35205L)),

        WordEntity(id = 35202, setId = 352, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "thriller", transliteration = "[ˈθrɪlər]", translation = "триллер",
            definition = "An exciting film or book full of danger, suspense and sudden twists.",
            definitionNative = "Захватывающий фильм или книга с опасностью, напряжением и резкими поворотами.",
            example = "This tense thriller about a killer kept us scared until the last minute.",
            exampleNative = "Этот напряжённый thriller об убийце держал нас в страхе до последней минуты.",
            pos = "noun", semanticGroup = "entertainment_screen_genres", fillInBlankExclusions = listOf(35201L, 35203L, 35204L, 35205L, 35217L),
            quizConflicts = listOf(35201L, 35205L),
            fillInBlankDistractors = listOf("comedy", "sitcom", "concert", "playlist", "lullaby", "dance", "song", "recipe", "postcard", "menu", "picnic", "parade", "sculpture", "leaflet", "cookbook", "sticker", "logo")),

        WordEntity(id = 35203, setId = 352, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "anime", transliteration = "[ˈænəˌmeɪ]", translation = "аниме",
            definition = "A Japanese style of cartoon popular with teenagers and adults worldwide.",
            definitionNative = "Японский стиль мультфильмов, популярный у подростков и взрослых во всём мире.",
            example = "The heroes of Japanese anime are often drawn with huge eyes.",
            exampleNative = "Героев японского anime часто рисуют с огромными глазами.",
            pos = "noun", semanticGroup = "entertainment_screen_genres", fillInBlankExclusions = listOf(35201L, 35202L, 35204L, 35205L, 35217L, 35225L),
            fillInBlankDistractors = listOf("theatre", "poetry", "calligraphy", "origami", "ballet", "karaoke", "jazz", "radio", "pottery", "karate", "judo", "sushi", "cuisine", "football", "baseball", "gardening", "chess"),
            quizConflicts = listOf(35201L, 35204L)),

        WordEntity(id = 35204, setId = 352, languagePair = "en-ru", rarity = "RARE",
            original = "sitcom", transliteration = "[ˈsɪtˌkɑm]", translation = "ситком (комедийный сериал)",
            definition = "A funny TV show about the same group of friends or family in everyday life.",
            definitionNative = "Смешное телешоу, где одна и та же компания каждую неделю попадает в бытовые передряги.",
            example = "This funny sitcom about two brothers in a tiny flat has twenty short episodes.",
            exampleNative = "В этом смешном sitcom о двух братьях в крохотной квартире двадцать коротких серий.",
            pos = "noun", semanticGroup = "entertainment_screen_genres", fillInBlankExclusions = listOf(35201L, 35202L, 35203L, 35205L, 35207L, 35217L, 35225L),
            fillInBlankDistractors = listOf("tragedy", "trailer", "soundtrack", "concert", "opera", "ballet", "quiz", "playlist", "festival", "poem", "photo", "postcard", "statue", "match", "joke", "lottery", "channel"),
            quizConflicts = listOf(35201L, 35203L, 35205L)),

        WordEntity(id = 35205, setId = 352, languagePair = "en-ru", rarity = "RARE",
            original = "prequel", transliteration = "[ˈprikwəl]", translation = "приквел (фильм-предыстория)",
            definition = "A film or book that tells the story of events before the original one.",
            definitionNative = "Новая часть, в которой показано, что было с героями ещё до первой.",
            example = "The prequel shows the hero as a child, twenty years before the first film.",
            exampleNative = "В prequel герой показан ребёнком, за двадцать лет до первого фильма.",
            pos = "noun", semanticGroup = "entertainment_screen_genres", fillInBlankExclusions = listOf(35201L, 35202L, 35203L, 35204L, 35216L, 35217L, 35221L, 35225L),
            fillInBlankDistractors = listOf("sequel", "soundtrack", "audience", "playlist", "podcast", "leaderboard", "orchestra", "ticket", "stadium", "microphone", "curtain", "choir", "joystick", "trophy", "applause", "encore", "menu"),
            quizConflicts = listOf(35201L, 35202L, 35204L, 35225L)),

        // ── entertainment_offline_events (5) ──────────────────────────────

        WordEntity(id = 35206, setId = 352, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "festival", transliteration = "[ˈfɛstɪvəl]", translation = "фестиваль",
            definition = "A big public event with music, food and shows over several days.",
            definitionNative = "Крупное публичное мероприятие с музыкой, едой и шоу, идущее несколько дней.",
            example = "Thousands of people camped in tents for three days at the music festival.",
            exampleNative = "Тысячи людей три дня жили в палатках на музыкальном festival.",
            pos = "noun", semanticGroup = "entertainment_offline_events", fillInBlankExclusions = listOf(35207L, 35208L, 35209L, 35210L),
            fillInBlankDistractors = listOf("lesson", "studio", "class", "school", "academy", "shop", "exam", "library", "room", "test", "department", "teacher", "stand", "college", "museum", "magazine"),
            quizConflicts = listOf(35208L, 35210L)),

        WordEntity(id = 35207, setId = 352, languagePair = "en-ru", rarity = "RARE",
            original = "escape room", transliteration = "[ɪˈskeɪp rum]", translation = "квест-комната",
            definition = "A game where a locked-in team solves puzzles to get out before time runs out.",
            definitionNative = "Игра, где команду запирают и надо успеть выбраться, разгадывая головоломки.",
            example = "The escape room was so hard that we found only two clues and never opened the door.",
            exampleNative = "Эта escape room оказалась такой сложной, что мы нашли всего две подсказки и так и не открыли дверь.",
            pos = "noun", semanticGroup = "entertainment_offline_events", fillInBlankExclusions = listOf(35206L, 35208L, 35209L, 35210L),
            fillInBlankDistractors = listOf("concert", "karaoke", "paintball", "marathon", "disco", "cinema", "podcast", "sitcom", "playlist", "picnic", "swimming pool", "restaurant", "leaderboard", "ballet", "stadium", "buffet", "lecture"),
            quizConflicts = listOf(35209L)),

        WordEntity(id = 35208, setId = 352, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "karaoke", transliteration = "[ˌkɛriˈoʊki]", translation = "караоке",
            definition = "Singing along to music tracks with the lyrics shown on a screen.",
            definitionNative = "Пение под фонограмму, когда слова песни показываются на экране.",
            example = "At karaoke, he read the words off the screen and sang every song badly.",
            exampleNative = "На karaoke он читал слова с экрана и плохо пел каждую песню.",
            pos = "noun", semanticGroup = "entertainment_offline_events", fillInBlankExclusions = listOf(35206L, 35207L, 35209L, 35210L),
            fillInBlankDistractors = listOf("paintball", "ballet", "bowling", "chess", "poker", "boxing", "judo", "football", "tennis", "basketball", "hockey", "swimming", "golf", "rugby", "cricket", "fencing"),
            quizConflicts = listOf(35206L)),

        WordEntity(id = 35209, setId = 352, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "paintball", transliteration = "[ˈpeɪntˌbɔl]", translation = "пейнтбол",
            definition = "A team sport where players shoot small capsules of bright colour at each other.",
            definitionNative = "Командная игра, в которой стреляют друг в друга капсулами с краской.",
            example = "In paintball, you wear a mask and shoot coloured balls at the other team.",
            exampleNative = "В paintball ты надеваешь маску и стреляешь цветными шариками в другую команду.",
            pos = "noun", semanticGroup = "entertainment_offline_events", fillInBlankExclusions = listOf(35206L, 35207L, 35208L, 35210L),
            fillInBlankDistractors = listOf("football", "volleyball", "basketball", "hockey", "rugby", "tennis", "badminton", "golf", "bowling", "darts", "archery", "boxing", "chess", "karaoke", "swimming", "rowing", "poker", "gymnastics"),
            quizConflicts = listOf(35207L)),

        WordEntity(id = 35210, setId = 352, languagePair = "en-ru", rarity = "RARE",
            original = "cosplay", transliteration = "[ˈkɑzˌpleɪ]", translation = "косплей",
            definition = "Dressing up as a character from a film, game or anime at fan events.",
            definitionNative = "Переодевание в персонажа фильма, игры или аниме на фанатских встречах.",
            example = "Her cosplay of a witch from a video game took months of sewing.",
            exampleNative = "Её cosplay ведьмы из видеоигры потребовал нескольких месяцев шитья.",
            pos = "noun", semanticGroup = "entertainment_offline_events", fillInBlankExclusions = listOf(35206L, 35207L, 35208L, 35209L),
            fillInBlankDistractors = listOf("fanfic", "photo", "video", "stream", "review", "trailer", "poster", "painting", "podcast", "playlist", "biography", "song", "recording", "description", "speech", "essay", "translation"),
            quizConflicts = listOf(35206L)),

        // ── entertainment_gaming_gear (5) ─────────────────────────────────

        WordEntity(id = 35211, setId = 352, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "gamer", transliteration = "[ˈɡeɪmər]", translation = "геймер (заядлый игрок)",
            definition = "A person who spends a lot of free time playing on a computer or phone.",
            definitionNative = "Человек, который всё свободное время проводит в виртуальных мирах и сражениях.",
            example = "My brother is a keen gamer who fights online monsters until midnight.",
            exampleNative = "Мой брат — заядлый gamer, который до полуночи сражается в сети с монстрами.",
            pos = "noun", semanticGroup = "entertainment_gaming_gear", fillInBlankExclusions = listOf(35212L, 35213L, 35214L, 35215L),
            fillInBlankDistractors = listOf("reader", "photographer", "dancer", "singer", "golfer", "tennis player", "painter", "cook", "gardener", "cyclist", "fisherman", "swimmer", "runner", "birdwatcher", "skier", "climber", "baker", "sailor"),
            quizConflicts = listOf(35215L)),

        WordEntity(id = 35212, setId = 352, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "console", transliteration = "[ˈkɑnˌsoʊl]", translation = "игровая приставка",
            definition = "A small machine you connect to a TV to play video games.",
            definitionNative = "Устройство, которое подключают к телевизору, чтобы проходить уровни и сражаться с боссами.",
            example = "With the new console, we raced cars on the TV all evening.",
            exampleNative = "С новой console мы весь вечер устраивали гонки на экране телевизора.",
            pos = "noun", semanticGroup = "entertainment_gaming_gear", fillInBlankExclusions = listOf(35211L, 35213L, 35214L, 35215L),
            fillInBlankDistractors = listOf("microphone", "camera", "printer", "scanner", "radio", "calculator", "typewriter", "telescope", "kettle", "toaster", "fridge", "lamp", "hairdryer", "washing machine", "doorbell", "radiator", "torch"),
            quizConflicts = listOf(35213L)),

        WordEntity(id = 35213, setId = 352, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "controller", transliteration = "[kənˈtroʊlər]", translation = "геймпад / контроллер",
            definition = "A small handheld device with buttons and sticks for moving characters in video games.",
            definitionNative = "Устройство с кнопками, которое держат в руках, чтобы двигать героя на экране.",
            example = "My thumbs hurt from pressing the buttons on the controller during the game.",
            exampleNative = "Во время игры я жал на кнопки controller, и теперь у меня болят большие пальцы.",
            pos = "noun", semanticGroup = "entertainment_gaming_gear", fillInBlankExclusions = listOf(35211L, 35212L, 35214L, 35215L),
            fillInBlankDistractors = listOf("leaderboard", "scoreboard", "playlist", "trophy", "dartboard", "racket", "helmet", "whistle", "map", "poster", "ticket", "football", "guitar", "goalpost", "sofa", "medal", "stadium"),
            quizConflicts = listOf(35212L)),

        WordEntity(id = 35214, setId = 352, languagePair = "en-ru", rarity = "RARE",
            original = "mod", transliteration = "[mɑd]", translation = "мод (фанатская модификация)",
            definition = "An unofficial change to a game made by fans to add new content.",
            definitionNative = "Неофициальная доработка от самих игроков — например, новые карты, герои или оружие.",
            example = "A fan made a free mod that adds dragons to the old game.",
            exampleNative = "Один фанат сделал бесплатный mod, который добавляет драконов в старую игру.",
            pos = "noun", semanticGroup = "entertainment_gaming_gear", fillInBlankExclusions = listOf(35211L, 35212L, 35213L, 35215L),
            fillInBlankDistractors = listOf("trailer", "soundtrack", "stream", "podcast", "review", "playlist", "poster", "quiz", "headset", "costume", "song", "concert", "ticket", "recipe", "badge", "magazine", "newsletter", "sticker", "postcard"),
            quizConflicts = listOf(35224L, 35225L)),

        WordEntity(id = 35215, setId = 352, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "multiplayer", transliteration = "[ˈməltiˌpleɪər]", translation = "мультиплеер (совместная игра)",
            definition = "A mode where many people join the same game online at the same time.",
            definitionNative = "Режим, в котором по сети сражаются друг с другом или в одной команде.",
            example = "The game has no multiplayer, so you can't join your friends online.",
            exampleNative = "В этой игре нет multiplayer, поэтому присоединиться к друзьям онлайн нельзя.",
            pos = "noun", semanticGroup = "entertainment_gaming_gear", fillInBlankExclusions = listOf(35211L, 35212L, 35213L, 35214L),
            fillInBlankDistractors = listOf("soundtrack", "tutorial", "plot", "score", "dialogue", "timer", "map", "music", "sound", "ending", "violence", "subtitles", "advertising", "colour", "humour", "puzzles", "weapons", "magic"),
            quizConflicts = listOf(35216L, 35211L)),

        // ── entertainment_streaming (5) ───────────────────────────────────

        WordEntity(id = 35216, setId = 352, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "stream", transliteration = "[strim]", translation = "стрим (прямая трансляция в интернете)",
            definition = "A live broadcast on the internet where viewers watch a host in real time.",
            definitionNative = "Видео в сети, которое снимают и показывают в ту же секунду, без монтажа.",
            example = "Two hundred viewers joined his stream and sent questions in the live chat.",
            exampleNative = "Двести зрителей подключились к его stream и писали вопросы в чат по ходу эфира.",
            pos = "noun", semanticGroup = "entertainment_streaming", fillInBlankExclusions = listOf(35217L, 35218L, 35219L),
            fillInBlankDistractors = listOf("playlist", "trailer", "sitcom", "soundtrack", "cartoon", "leaderboard", "fanfic", "prequel", "album", "novel", "photo", "poem", "controller", "ballet", "diary", "postcard", "headset", "poster"),
            quizConflicts = listOf(35217L, 35219L, 35215L)),

        WordEntity(id = 35217, setId = 352, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "podcast", transliteration = "[ˈpɔdˌkæst]", translation = "подкаст",
            definition = "An audio show in episodes that you listen to on your phone or laptop.",
            definitionNative = "Аудиошоу, которое скачивают или слушают через интернет на телефоне или ноутбуке.",
            example = "She listens to a history podcast on her headphones while she runs.",
            exampleNative = "Она слушает исторический podcast в наушниках во время пробежки.",
            pos = "noun", semanticGroup = "entertainment_streaming", fillInBlankExclusions = listOf(35201L, 35202L, 35216L, 35218L, 35219L),
            quizConflicts = listOf(35216L, 35218L),
            fillInBlankDistractors = listOf("magazine", "leaflet", "notebook", "poster", "museum", "exam", "test", "library", "map", "degree", "project", "department", "club", "classroom", "trip", "prize")),

        WordEntity(id = 35218, setId = 352, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "playlist", transliteration = "[ˈpleɪˌlɪst]", translation = "плейлист (подборка треков)",
            definition = "A set of songs or videos put in order so they start one after another.",
            definitionNative = "Список песен или роликов, которые идут один за другим в нужном порядке.",
            example = "I added twenty dance songs to my playlist for the party.",
            exampleNative = "Я добавил двадцать танцевальных песен в свой playlist для вечеринки.",
            pos = "noun", semanticGroup = "entertainment_streaming", fillInBlankExclusions = listOf(35216L, 35217L, 35219L),
            fillInBlankDistractors = listOf("leaderboard", "headphones", "controller", "photo album", "invitation", "costume", "outfit", "menu", "shopping list", "diary", "cake", "timetable", "calendar", "recipe", "passport", "toolbox", "suitcase"),
            quizConflicts = listOf(35217L)),

        WordEntity(id = 35219, setId = 352, languagePair = "en-ru", rarity = "RARE",
            original = "unboxing", transliteration = "[ʌnˈbɑksɪŋ]", translation = "анбоксинг (распаковка на видео)",
            definition = "A video where someone opens a new product and shows what's inside.",
            definitionNative = "Ролик, в котором блогер впервые открывает новую покупку и показывает, что внутри.",
            example = "Her unboxing of the new phone shows every cable in the package.",
            exampleNative = "В её unboxing нового телефона виден каждый кабель в упаковке.",
            pos = "noun", semanticGroup = "entertainment_streaming", fillInBlankExclusions = listOf(35216L, 35217L, 35218L, 35224L),
            fillInBlankDistractors = listOf("purchase", "delivery", "repair", "charging", "buying", "fixing", "cleaning", "sale", "loss", "theft", "invention", "choice", "stealing", "ignoring", "colouring", "borrowing"),
            quizConflicts = listOf(35216L)),

        WordEntity(id = 35220, setId = 352, languagePair = "en-ru", rarity = "RARE",
            original = "binge-watch", transliteration = "[ˈbɪnʤ wɑʧ]", translation = "смотреть запоем (несколько серий подряд)",
            definition = "To see many episodes of a show one after another in a single sitting.",
            definitionNative = "Включать эпизод за эпизодом до глубокой ночи, не в силах остановиться.",
            example = "It's raining, so let's binge-watch all ten episodes of the series today.",
            exampleNative = "На улице дождь, поэтому давай сегодня binge-watch все десять серий сериала.",
            pos = "verb", semanticGroup = "entertainment_streaming",
            fillInBlankDistractors = listOf("sing", "hum", "whistle", "dance", "paint", "applaud", "photograph", "cook", "bake", "wash", "sew", "climb", "plant", "knit", "iron", "fry", "decorate", "sweep")),

        // ── entertainment_fan_meta (5) ────────────────────────────────────

        WordEntity(id = 35221, setId = 352, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "spoiler", transliteration = "[ˈspɔɪlər]", translation = "спойлер (раскрытие сюжета)",
            definition = "A piece of news that reveals an important plot detail before someone sees it.",
            definitionNative = "Сообщение, которое заранее выдаёт, чем всё кончится, и портит удовольствие от фильма.",
            example = "The review contains a huge spoiler: it tells you who dies at the end.",
            exampleNative = "В рецензии есть огромный spoiler: она рассказывает, кто умирает в конце.",
            pos = "noun", semanticGroup = "entertainment_fan_meta", fillInBlankExclusions = listOf(35222L, 35224L, 35225L),
            fillInBlankDistractors = listOf("poster", "cartoon", "glitch", "playlist", "leaderboard", "photo", "advert", "typo", "logo", "recipe", "map", "price tag", "crossword", "apology", "discount", "signature", "barcode", "menu")),

        WordEntity(id = 35222, setId = 352, languagePair = "en-ru", rarity = "RARE",
            original = "leaderboard", transliteration = "[ˈliːdərˌbɔrd]", translation = "таблица лидеров",
            definition = "A public list ranking the top players or scores in a contest.",
            definitionNative = "Открытый список с местами лучших игроков или результатов в соревновании.",
            example = "With 900 points, she's now in first place on the leaderboard.",
            exampleNative = "С 900 очками она теперь на первом месте в leaderboard.",
            pos = "noun", semanticGroup = "entertainment_fan_meta", fillInBlankExclusions = listOf(35221L, 35223L, 35224L, 35225L),
            fillInBlankDistractors = listOf("controller", "console", "trophy", "medal", "stadium", "playlist", "headset", "keyboard", "map", "ticket", "calendar", "menu", "racket", "staircase", "poster", "podcast", "timetable"),
            quizConflicts = listOf(35223L)),

        WordEntity(id = 35223, setId = 352, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "achievement", transliteration = "[əˈʧivmənt]", translation = "достижение, ачивка (награда в игре)",
            definition = "A reward you earn in a game for doing something hard or unusual.",
            definitionNative = "Значок или медаль, которые открываются, когда проходишь особенно трудное испытание.",
            example = "I unlocked a new achievement for winning ten matches without losing once.",
            exampleNative = "Я открыл новое achievement за десять побед в матчах без единого поражения.",
            pos = "noun", semanticGroup = "entertainment_fan_meta", fillInBlankExclusions = listOf(35214L, 35221L, 35222L, 35224L, 35225L),
            quizConflicts = listOf(35222L),
            fillInBlankDistractors = listOf("glitch", "spoiler", "stream", "penalty", "referee", "deadline", "podcast", "audience", "sitcom", "refund", "defeat", "foul", "injury", "complaint", "mistake", "rumour")),

        WordEntity(id = 35224, setId = 352, languagePair = "en-ru", rarity = "RARE",
            original = "glitch", transliteration = "[ɡlɪʧ]", translation = "глюк, небольшой сбой",
            definition = "A small bug in a game or video that makes things look or behave wrong.",
            definitionNative = "Мелкая ошибка в игре или ролике, из-за которой что-то выглядит или работает неправильно.",
            example = "Because of a glitch in the game, my car drove straight through the wall.",
            exampleNative = "Из-за glitch в игре моя машина проехала прямо сквозь стену.",
            pos = "noun", semanticGroup = "entertainment_fan_meta", fillInBlankExclusions = listOf(35214L, 35221L, 35222L, 35223L, 35225L),
            fillInBlankDistractors = listOf("leaderboard", "soundtrack", "trailer", "timer", "tutorial", "scoreboard", "trophy", "goal", "penalty", "whistle", "medal", "referee", "prize", "password", "playlist", "spectator", "coin", "logo"),
            quizConflicts = listOf(35214L)),

        WordEntity(id = 35225, setId = 352, languagePair = "en-ru", rarity = "RARE",
            original = "fanfic", transliteration = "[ˈfænˌfɪk]", translation = "фанфик (любительский рассказ)",
            definition = "A story readers write themselves about characters from a film, book or game they love.",
            definitionNative = "История, которую сами читатели пишут о чужих героях — например, о Гарри Поттере.",
            example = "She wrote a fanfic in which Sherlock Holmes falls in love with a robot.",
            exampleNative = "Она написала fanfic, в котором Шерлок Холмс влюбляется в робота.",
            pos = "noun", semanticGroup = "entertainment_fan_meta", fillInBlankExclusions = listOf(35202L, 35205L, 35221L, 35222L, 35223L, 35224L),
            fillInBlankDistractors = listOf("textbook", "dictionary", "guidebook", "cookbook", "leaflet", "melody", "recipe", "cheque", "shopping list", "receipt", "password", "prescription", "timetable", "phone book", "contract", "postcode", "menu"),
            quizConflicts = listOf(35205L, 35214L)),

        // ╔══════════════════════════════════════════════════════════════════╗
        // ║ Set 353 — Развлечения и досуг: углублённые (L3, RARE+EPIC)       ║
        // ╚══════════════════════════════════════════════════════════════════╝

        // ── entertainment_storytelling (5) ────────────────────────────────

        WordEntity(id = 35301, setId = 353, languagePair = "en-ru", rarity = "RARE",
            original = "antihero", transliteration = "[ˈæntiˌhɪroʊ]", translation = "антигерой",
            definition = "A main character who is selfish, rude or dishonest, yet we still follow their story.",
            definitionNative = "Главный персонаж, который лжёт, грубит или ворует, но зрители всё равно за него болеют.",
            example = "He's the main character, but he lies and steals — a classic antihero.",
            exampleNative = "Он главный персонаж, но врёт и ворует — классический antihero.",
            pos = "noun", semanticGroup = "entertainment_storytelling", fillInBlankExclusions = listOf(35302L, 35303L, 35304L, 35305L),
            fillInBlankDistractors = listOf("superhero", "sidekick", "narrator", "stuntman", "role model", "knight", "saint", "mentor", "extra", "gentleman", "peacemaker", "guardian angel", "prince", "bystander", "director", "referee", "spectator")),

        WordEntity(id = 35302, setId = 353, languagePair = "en-ru", rarity = "RARE",
            original = "plot twist", transliteration = "[plɑt twɪst]", translation = "неожиданный сюжетный поворот",
            definition = "A sudden change in the story that surprises and reframes earlier scenes.",
            definitionNative = "Момент, когда история резко меняется и всё прежнее предстаёт в новом свете.",
            example = "Nobody saw the plot twist coming: the kind doctor was the killer all along.",
            exampleNative = "Этот plot twist никто не предвидел: добрый доктор с самого начала был убийцей.",
            pos = "noun", semanticGroup = "entertainment_storytelling", fillInBlankExclusions = listOf(35301L, 35303L, 35304L, 35305L),
            fillInBlankDistractors = listOf("soundtrack", "trailer", "prologue", "dialogue", "blooper", "stunt", "close-up", "subtitle", "ticket", "poster", "interval", "applause", "spotlight", "popcorn", "theme tune", "rehearsal", "costume"),
            quizConflicts = listOf(35305L, 35306L, 35309L, 35303L)),

        WordEntity(id = 35303, setId = 353, languagePair = "en-ru", rarity = "EPIC",
            original = "denouement", transliteration = "[ˌdeɪnuˈmɑ̃]", translation = "развязка (сюжета)",
            definition = "The final stage of a story where loose ends are tied up and conflicts end.",
            definitionNative = "Последние сцены, где всё распутывается и становится ясно, что стало с героями.",
            example = "At the very end comes the denouement: the secrets come out and the brothers make peace.",
            exampleNative = "В самом конце наступает denouement: тайны раскрываются, и братья мирятся.",
            pos = "noun", semanticGroup = "entertainment_storytelling", fillInBlankExclusions = listOf(35301L, 35302L, 35304L, 35305L, 35320L),
            fillInBlankDistractors = listOf("prologue", "exposition", "foreword", "preface", "overture", "screenplay", "trailer", "soundtrack", "audition", "rehearsal", "casting", "interval", "blurb", "premiere", "dedication", "subtitle", "close-up"),
            quizConflicts = listOf(35320L, 35302L)),

        WordEntity(id = 35304, setId = 353, languagePair = "en-ru", rarity = "EPIC",
            original = "mockumentary", transliteration = "[ˌmɑkjəˈmɛntəri]", translation = "псевдодокументальный фильм, мокьюментари",
            definition = "A comic film that looks like serious factual reporting, though everyone in it is acting.",
            definitionNative = "Комедия, снятая так, будто это настоящий репортаж, хотя все герои вымышлены.",
            example = "The mockumentary used shaky cameras and fake interviews with a family of vampires.",
            exampleNative = "В mockumentary использовали трясущиеся камеры и фальшивые интервью с семьёй вампиров.",
            pos = "noun", semanticGroup = "entertainment_storytelling", fillInBlankExclusions = listOf(35301L, 35302L, 35303L, 35305L),
            fillInBlankDistractors = listOf("radio play", "audiobook", "opera", "ballet", "novel", "comic strip", "biography", "soundtrack", "lullaby", "symphony", "crossword", "encyclopedia", "textbook", "poem", "sculpture", "board game", "postcard"),
            quizConflicts = listOf(35310L)),

        WordEntity(id = 35305, setId = 353, languagePair = "en-ru", rarity = "RARE",
            original = "trope", transliteration = "[troʊp]", translation = "троп (знакомый сюжетный приём)",
            definition = "A familiar pattern in stories that audiences recognise from many works.",
            definitionNative = "Шаблон, который кочует из истории в историю, — например, злодей с тайным планом.",
            example = "The wicked stepmother is a familiar trope in fairy tales.",
            exampleNative = "Злая мачеха — знакомый trope в сказках.",
            pos = "noun", semanticGroup = "entertainment_storytelling", fillInBlankExclusions = listOf(35301L, 35302L, 35303L, 35304L),
            fillInBlankDistractors = listOf("plot hole", "prologue", "chapter", "sequel", "illustration", "rhyme", "riddle", "castle", "spell", "melody", "publisher", "costume", "weapon", "spaceship", "kingdom", "translator", "forest"),
            quizConflicts = listOf(35309L, 35302L)),

        // ── entertainment_film_craft (5) ──────────────────────────────────

        WordEntity(id = 35306, setId = 353, languagePair = "en-ru", rarity = "RARE",
            original = "plot hole", transliteration = "[ˈplɑt hoʊl]", translation = "сюжетная дыра (нестыковка)",
            definition = "A mistake in a story that makes events impossible or illogical.",
            definitionNative = "Ошибка в истории, из-за которой события не сходятся друг с другом.",
            example = "If he was in prison that night, who drove the car? That's a huge plot hole!",
            exampleNative = "Если в ту ночь он сидел в тюрьме, кто вёл машину? Это огромная plot hole!",
            pos = "noun", semanticGroup = "entertainment_film_craft",
            fillInBlankDistractors = listOf("stunt", "soundtrack", "jump scare", "cast", "premiere", "trailer", "role", "budget", "screen", "audience", "compliment", "achievement", "bargain", "honour", "discount", "studio", "costume"),
            quizConflicts = listOf(35310L, 35302L)),

        WordEntity(id = 35307, setId = 353, languagePair = "en-ru", rarity = "RARE",
            original = "soundtrack", transliteration = "[ˈsaʊndˌtræk]", translation = "саундтрек (музыкальное сопровождение)",
            definition = "All the music played during a film, show or game from start to end.",
            definitionNative = "Мелодии и песни, звучащие в фильме или игре от первой сцены до титров.",
            example = "I love the film's soundtrack so much that I listen to it in the car.",
            exampleNative = "Мне так нравится soundtrack этого фильма, что я слушаю его в машине.",
            pos = "noun", semanticGroup = "entertainment_film_craft", fillInBlankExclusions = listOf(35306L, 35308L, 35309L, 35310L),
            fillInBlankDistractors = listOf("plot", "script", "camerawork", "lighting", "scenery", "ending", "cast", "poster", "budget", "title", "genre", "premiere", "rating", "setting", "logo", "editing", "animation")),

        WordEntity(id = 35308, setId = 353, languagePair = "en-ru", rarity = "EPIC",
            original = "tracking shot", transliteration = "[ˈtrækɪŋ ʃɑt]", translation = "проезд камеры (съёмка в движении)",
            definition = "A long camera move that follows characters smoothly through a scene.",
            definitionNative = "Длинный кадр, в котором оператор плавно следует за героем — например, по коридору.",
            example = "A camera on rails glides beside the actor, filming him in one smooth tracking shot.",
            exampleNative = "Камера на рельсах скользит рядом с актёром и снимает его одним плавным tracking shot.",
            pos = "noun", semanticGroup = "entertainment_film_craft", fillInBlankExclusions = listOf(35306L, 35307L, 35309L, 35310L),
            fillInBlankDistractors = listOf("freeze-frame", "voice-over", "cameo", "dialogue", "trailer", "photograph", "soundtrack", "subtitle", "rehearsal", "song", "interval", "blackout", "caption", "poster", "audiobook", "costume")),

        WordEntity(id = 35309, setId = 353, languagePair = "en-ru", rarity = "RARE",
            original = "jump scare", transliteration = "[ʤəmp skɛr]", translation = "скример (внезапный пугающий момент)",
            definition = "A sudden loud or shocking moment used to frighten the audience.",
            definitionNative = "Приём ужастиков: тишина, и вдруг громкий звук и страшное лицо во весь экран.",
            example = "The film's loudest jump scare made everyone in the cinema scream with fear.",
            exampleNative = "От самого громкого jump scare в фильме все в кинотеатре закричали от страха.",
            pos = "noun", semanticGroup = "entertainment_film_craft", fillInBlankExclusions = listOf(35302L, 35305L, 35306L, 35307L, 35308L, 35310L),
            fillInBlankDistractors = listOf("joke", "love song", "monologue", "dialogue", "punchline", "blooper", "theme tune", "lullaby", "kiss", "romance", "advert", "melody", "applause", "compliment", "wedding", "dance", "conversation", "toast"),
            quizConflicts = listOf(35305L, 35302L)),

        WordEntity(id = 35310, setId = 353, languagePair = "en-ru", rarity = "RARE",
            original = "blooper", transliteration = "[ˈblupər]", translation = "ляп (смешной неудачный дубль)",
            definition = "A funny mistake recorded during filming and shown later to fans.",
            definitionNative = "Оговорка или падение актёра на съёмках, над которыми потом хохочут зрители.",
            example = "The funniest blooper shows the actor forgetting his lines and giggling.",
            exampleNative = "В самом смешном blooper актёр забывает слова и хихикает.",
            pos = "noun", semanticGroup = "entertainment_film_craft", fillInBlankExclusions = listOf(35306L, 35307L, 35308L, 35309L),
            fillInBlankDistractors = listOf("soundtrack", "subtitle", "screenplay", "script", "voice-over", "plot hole", "costume", "ticket", "microphone", "lyric", "anthem", "crossword", "leaderboard", "logo", "audiobook", "stadium", "melody"),
            quizConflicts = listOf(35304L, 35306L)),

        // ── entertainment_game_design (5) ─────────────────────────────────

        WordEntity(id = 35311, setId = 353, languagePair = "en-ru", rarity = "RARE",
            original = "sandbox", transliteration = "[ˈsændˌbɑks]", translation = "песочница (игра с открытым миром)",
            definition = "A game type that lets the player roam and create with no fixed path.",
            definitionNative = "Жанр, где можно бродить где угодно и строить что хочешь — без чёткого задания.",
            example = "The game is a sandbox: there are no missions, and you build whatever you like.",
            exampleNative = "Эта игра — sandbox: заданий нет, и ты строишь что хочешь.",
            pos = "noun", semanticGroup = "entertainment_game_design", fillInBlankExclusions = listOf(35312L, 35313L, 35314L, 35315L),
            fillInBlankDistractors = listOf("shooter", "platformer", "puzzle", "quiz", "race", "maze", "brawler", "speedrun", "duel", "crossword", "marathon", "tournament", "whodunnit", "memory test", "chase", "riddle"),
            quizConflicts = listOf(35312L, 35313L, 35314L, 35315L, 35316L)),

        WordEntity(id = 35312, setId = 353, languagePair = "en-ru", rarity = "RARE",
            original = "indie game", transliteration = "[ˈɪndi ɡeɪm]", translation = "инди-игра (от небольшой студии)",
            definition = "Something to play on a screen, made by a few people without a big publisher.",
            definitionNative = "Компьютерное развлечение, сделанное парой энтузиастов без крупного издателя.",
            example = "Two students wrote the code and drew the art for this indie game in their bedroom.",
            exampleNative = "Два студента у себя в спальне написали код и нарисовали графику для этой indie game.",
            pos = "noun", semanticGroup = "entertainment_game_design", fillInBlankExclusions = listOf(35304L, 35311L, 35313L, 35314L, 35315L),
            fillInBlankDistractors = listOf("board game", "documentary", "sitcom", "musical", "radio play", "soundtrack", "jigsaw", "novel", "statue", "concert", "ballet", "oil painting", "cookbook", "sculpture", "marathon", "poem", "postcard"),
            quizConflicts = listOf(35313L, 35314L, 35315L, 35311L)),

        WordEntity(id = 35313, setId = 353, languagePair = "en-ru", rarity = "RARE",
            original = "roguelike", transliteration = "[ˈroʊɡˌlaɪk]", translation = "рогалик (жанр видеоигр)",
            definition = "A game style where you start over from scratch each time you die.",
            definitionNative = "Приключение в подземельях, где после гибели героя всё начинается с нуля.",
            example = "In this roguelike, one mistake means death, and you start again in a new dungeon.",
            exampleNative = "В этом roguelike одна ошибка означает смерть, и ты начинаешь заново в новом подземелье.",
            pos = "noun", semanticGroup = "entertainment_game_design", fillInBlankExclusions = listOf(35311L, 35312L, 35314L, 35315L),
            fillInBlankDistractors = listOf("racing game", "dance game", "quiz", "jigsaw", "crossword", "chess match", "football match", "sitcom", "soundtrack", "cookbook", "documentary", "playlist", "podcast", "talk show", "colouring book"),
            quizConflicts = listOf(35312L, 35314L, 35315L, 35311L)),

        WordEntity(id = 35314, setId = 353, languagePair = "en-ru", rarity = "RARE",
            original = "RPG", transliteration = "[ˌɑr piː ˈʤi]", translation = "РПГ (ролевая игра)",
            definition = "An adventure where you control a character, win battles and learn new skills.",
            definitionNative = "Приключение, где герой растёт: получает опыт, новые умения и оружие.",
            example = "In this RPG, you choose to be a wizard or a thief and gain new skills.",
            exampleNative = "В этой RPG ты выбираешь, быть волшебником или вором, и осваиваешь новые умения.",
            pos = "noun", semanticGroup = "entertainment_game_design", fillInBlankExclusions = listOf(35311L, 35312L, 35313L, 35315L),
            fillInBlankDistractors = listOf("NPC", "GPU", "CPU", "DVD", "CD", "USB", "MP3", "GPS", "ATM", "PIN", "PDF", "VIP", "CV", "SMS", "FAQ", "LED", "SUV"),
            quizConflicts = listOf(35311L, 35312L, 35313L, 35315L, 35324L, 35325L)),

        WordEntity(id = 35315, setId = 353, languagePair = "en-ru", rarity = "RARE",
            original = "MMO", transliteration = "[ˌɛm ɛm ˈoʊ]", translation = "ММО (многопользовательская онлайн-игра)",
            definition = "A huge internet game world that thousands of people share at the same time.",
            definitionNative = "Огромный виртуальный мир в сети, где тысячи людей сражаются бок о бок.",
            example = "Thousands of players from all over the world meet in this MMO every evening.",
            exampleNative = "Тысячи игроков со всего мира каждый вечер встречаются в этой MMO.",
            pos = "noun", semanticGroup = "entertainment_game_design", fillInBlankExclusions = listOf(35311L, 35312L, 35313L, 35314L),
            fillInBlankDistractors = listOf("NPC", "GPU", "CPU", "DVD", "CD", "USB", "MP3", "GPS", "ATM", "PIN", "PDF", "CV", "SMS", "FAQ", "LED", "SUV", "MRI"),
            quizConflicts = listOf(35312L, 35313L, 35314L, 35311L)),

        // ── entertainment_production (5) ──────────────────────────────────

        WordEntity(id = 35316, setId = 353, languagePair = "en-ru", rarity = "RARE",
            original = "worldbuilding", transliteration = "[ˈwɜːrldˌbɪldɪŋ]", translation = "построение вымышленного мира",
            definition = "The work of inventing the geography, history and culture of a fictional setting.",
            definitionNative = "Придумывание карт, истории, языков и обычаев для страны, которой нет.",
            example = "Tolkien's worldbuilding was so detailed that he invented whole languages and maps.",
            exampleNative = "У Толкина worldbuilding было таким подробным, что он придумал целые языки и карты.",
            pos = "noun", semanticGroup = "entertainment_production", fillInBlankExclusions = listOf(35317L, 35318L, 35319L, 35320L),
            quizConflicts = listOf(35317L, 35318L, 35311L),
            fillInBlankDistractors = listOf("handwriting", "humour", "spelling", "punctuation", "proofreading", "painting", "biography", "acting", "camerawork", "typing", "singing", "cooking", "gardening", "pipe", "bookkeeping", "marriage")),

        WordEntity(id = 35317, setId = 353, languagePair = "en-ru", rarity = "RARE",
            original = "lore", transliteration = "[lɔr]", translation = "лор (история и легенды вымышленного мира)",
            definition = "The deep background facts and legends of a fictional setting.",
            definitionNative = "Всё, что было до начала игры или книги: древние войны, боги, королевства.",
            example = "He knows the game's lore by heart — every ancient war, god and lost kingdom.",
            exampleNative = "Он знает lore этой игры наизусть — все древние войны, всех богов и исчезнувшие королевства.",
            pos = "noun", semanticGroup = "entertainment_production", fillInBlankExclusions = listOf(35303L, 35316L, 35318L, 35319L, 35320L),
            fillInBlankDistractors = listOf("soundtrack", "graphics", "controls", "trailer", "leaderboard", "difficulty", "physics", "menu", "price", "budget", "logo", "password", "cover", "subtitles", "publisher", "packaging", "lighting"),
            quizConflicts = listOf(35316L, 35318L)),

        WordEntity(id = 35318, setId = 353, languagePair = "en-ru", rarity = "RARE",
            original = "canon", transliteration = "[ˈkænən]", translation = "канон (официальная часть вселенной)",
            definition = "The set of works officially accepted as part of a fictional universe.",
            definitionNative = "Всё, что авторы признали «настоящим» в истории, — в отличие от выдумок фанатов.",
            example = "The author never wrote that scene, so fans don't accept it as canon.",
            exampleNative = "Автор никогда не писал этой сцены, поэтому фанаты не считают её canon.",
            pos = "noun", semanticGroup = "entertainment_production", fillInBlankExclusions = listOf(35316L, 35317L, 35319L, 35320L),
            fillInBlankDistractors = listOf("comedy", "poetry", "journalism", "music", "animation", "choreography", "homework", "payment", "luggage", "medicine", "currency", "advice", "science", "furniture", "weather", "food", "sport", "housework"),
            quizConflicts = listOf(35322L, 35316L, 35317L)),

        WordEntity(id = 35319, setId = 353, languagePair = "en-ru", rarity = "RARE",
            original = "showrunner", transliteration = "[ˈʃoʊˌrənər]", translation = "шоураннер (главный продюсер сериала)",
            definition = "The lead producer who guides every creative choice of a TV series.",
            definitionNative = "Начальник съёмочной команды на ТВ: решает всё — от сценария до выбора актёров.",
            example = "As showrunner, she leads the writers and approves every episode of the series.",
            exampleNative = "Она как showrunner руководит сценаристами и утверждает каждую серию сериала.",
            pos = "noun", semanticGroup = "entertainment_production", fillInBlankExclusions = listOf(35302L, 35303L, 35307L, 35316L, 35317L, 35318L, 35320L),
            fillInBlankDistractors = listOf("costume designer", "make-up artist", "sound engineer", "stuntwoman", "usher", "translator", "conductor", "drummer", "receptionist", "goalkeeper", "treasurer", "headteacher", "lifeguard", "hairdresser", "referee", "chef", "cashier")),

        WordEntity(id = 35320, setId = 353, languagePair = "en-ru", rarity = "RARE",
            original = "finale", transliteration = "[fəˈnæli]", translation = "финал (последний эпизод)",
            definition = "The very last episode of a series that closes the main story.",
            definitionNative = "Серия, которой заканчивается весь сериал, — все тайны раскрыты.",
            example = "After eight seasons, the whole country watched the finale to see how the story ended.",
            exampleNative = "После восьми сезонов вся страна смотрела finale, чтобы узнать, чем закончилась история.",
            pos = "noun", semanticGroup = "entertainment_production", fillInBlankExclusions = listOf(35303L, 35316L, 35317L, 35318L, 35319L),
            fillInBlankDistractors = listOf("premiere", "pilot", "trailer", "prequel", "rehearsal", "audition", "blooper", "interval", "advert", "quiz", "weather forecast", "match", "parade", "lottery draw", "cartoon", "news", "karaoke"),
            quizConflicts = listOf(35303L)),

        // ── entertainment_fan_culture (5) ─────────────────────────────────

        WordEntity(id = 35321, setId = 353, languagePair = "en-ru", rarity = "RARE",
            original = "speedrun", transliteration = "[ˈspidˌrən]", translation = "спидран (прохождение игры на скорость)",
            definition = "Finishing a game in the shortest time you possibly can.",
            definitionNative = "Попытка добраться от старта до последнего босса за рекордно короткое время.",
            example = "In her fastest speedrun, she finished the whole game in nineteen minutes.",
            exampleNative = "В своём самом быстром speedrun она прошла всю игру за девятнадцать минут.",
            pos = "noun", semanticGroup = "entertainment_fan_culture", fillInBlankExclusions = listOf(35322L, 35323L, 35324L, 35325L),
            fillInBlankDistractors = listOf("lap", "sprint", "marathon", "relay", "swim", "serve", "dive", "typing test", "goal", "sketch", "delivery", "haircut", "heartbeat", "dance", "commute", "taxi ride"),
            quizConflicts = listOf(35323L, 35324L)),

        WordEntity(id = 35322, setId = 353, languagePair = "en-ru", rarity = "RARE",
            original = "fandom", transliteration = "[ˈfænˌdəm]", translation = "фандом (сообщество поклонников)",
            definition = "All the people who love the same show, book series or game, as one community.",
            definitionNative = "Все, кто обожает одну и ту же книгу, игру или сериал и объединён этой любовью.",
            example = "The Harry Potter fandom is huge: people write stories and dress up as wizards.",
            exampleNative = "У Гарри Поттера огромный fandom: люди пишут истории и наряжаются волшебниками.",
            pos = "noun", semanticGroup = "entertainment_fan_culture", fillInBlankExclusions = listOf(35321L, 35323L, 35324L, 35325L),
            fillInBlankDistractors = listOf("publisher", "translator", "soundtrack", "trailer", "audiobook", "paperback", "poster", "book cover", "logo", "scarf", "map", "mug", "stamp", "sticker", "jigsaw", "bookmark", "calendar"),
            quizConflicts = listOf(35318L)),

        WordEntity(id = 35323, setId = 353, languagePair = "en-ru", rarity = "RARE",
            original = "esports", transliteration = "[ˈiːˌspɔrts]", translation = "киберспорт (соревновательные видеоигры)",
            definition = "Professional video game competitions with teams, prizes and big crowds.",
            definitionNative = "Турниры, где профессионалы сражаются за экранами компьютеров, а не на поле.",
            example = "In esports, professional teams compete on computers in front of huge crowds.",
            exampleNative = "В esports профессиональные команды соревнуются на компьютерах перед огромной публикой.",
            pos = "noun", semanticGroup = "entertainment_fan_culture", fillInBlankExclusions = listOf(35321L, 35322L, 35324L, 35325L),
            fillInBlankDistractors = listOf("football", "basketball", "hockey", "volleyball", "rugby", "handball", "baseball", "athletics", "gymnastics", "wrestling", "boxing", "cricket", "cycling", "water polo", "rowing", "darts", "motor racing", "skiing"),
            quizConflicts = listOf(35321L)),

        WordEntity(id = 35324, setId = 353, languagePair = "en-ru", rarity = "RARE",
            original = "grind", transliteration = "[ɡraɪnd]", translation = "гринд (однообразная добыча очков и предметов)",
            definition = "Long repeating play needed to gather points or items in a game.",
            definitionNative = "Сотня одинаковых боёв подряд ради опыта, золота или редкого меча.",
            example = "Killing the same monsters a hundred times for gold is a boring grind.",
            exampleNative = "Сто раз убивать одних и тех же монстров ради золота — это скучный grind.",
            pos = "noun", semanticGroup = "entertainment_fan_culture", fillInBlankExclusions = listOf(35321L, 35322L, 35323L, 35325L),
            fillInBlankDistractors = listOf("cutscene", "tutorial", "dialogue", "character", "soundtrack", "leaderboard", "trailer", "prologue", "speech", "lecture", "sitcom", "novel", "landscape", "uniform", "castle", "museum", "concert", "photo"),
            quizConflicts = listOf(35321L, 35314L, 35325L)),

        WordEntity(id = 35325, setId = 353, languagePair = "en-ru", rarity = "RARE",
            original = "levelling", transliteration = "[ˈlɛvəlɪŋ]", translation = "прокачка (повышение уровня персонажа)",
            definition = "The slow rise of a character's stats and skills as they gain experience.",
            definitionNative = "Постепенный рост силы и умений героя: больше опыта — крепче удар.",
            example = "Thanks to fast levelling, my weak hero became a strong knight in one evening.",
            exampleNative = "Благодаря быстрой levelling мой слабый герой за один вечер стал сильным рыцарем.",
            pos = "noun", semanticGroup = "entertainment_fan_culture", fillInBlankExclusions = listOf(35321L, 35322L, 35323L, 35324L),
            fillInBlankDistractors = listOf("typing", "reading", "driving", "delivery", "printing", "dancing", "service", "music", "singing", "walking", "cooking", "parking", "swimming", "cycling", "shopping"),
            quizConflicts = listOf(35314L, 35324L)),
    )
}
