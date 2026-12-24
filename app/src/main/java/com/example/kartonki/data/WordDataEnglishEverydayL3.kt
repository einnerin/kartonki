package com.example.kartonki.data

import com.example.kartonki.data.db.entity.WordEntity
import com.example.kartonki.data.db.entity.WordSetEntity

/**
 * English vocabulary — Повседневная жизнь (level 3, углублённый).
 *
 * Set 327: «Повседневная жизнь: углублённый» — B2-лексика быта:
 * бытовые глаголы с эмоциональным оттенком, тонкие описания состояний,
 * носительские concept'ы и разговорные дескрипторы.
 *
 * Распределение редкости: 7 UNCOMMON + 18 RARE — два смежных уровня шкалы (B1→B2).
 *
 * Дополняет уже существующие сеты темы «Повседневная жизнь»:
 *   - Set 25  (WordDataEnglish.kt)         — L2 UNCOMMON (привычки, расписание).
 *   - Set 256 (WordDataEnglishBatch5.kt)   — L2 COMMON/UNCOMMON (распорядок дня).
 *   - Set 265 (WordDataEnglishBatch8.kt)   — L1 COMMON/UNCOMMON (месяцы, сезоны, погода).
 *
 * Слова setId=327 не пересекаются ни с одним из этих наборов (проверено grep).
 *
 * SemanticGroups (5 × 5):
 *   everyday_actions       — linger, dawdle, fidget, slouch, fumble
 *   everyday_emotions      — grumpy, nostalgic, restless, sheepish, smug
 *   everyday_descriptions  — tedious, dreary, mundane, sluggish, cosy
 *   everyday_concepts      — leftover, knack, hassle, quirk, hunch
 *   everyday_movement      — mingle, hover, browse, stroll, tinker
 *
 * Word IDs: 32701..32725 (setId × 100 + position).
 */
object WordDataEnglishEverydayL3 {

    val sets: List<WordSetEntity> = listOf(
        WordSetEntity(
            id = 327, name = "Повседневная жизнь",
            description = "Углублённая лексика быта: тонкие действия, эмоциональные оттенки, разговорные обороты",
            languagePair = "en-ru",
            topic = "Повседневная жизнь", level = 3),
    )

    val words: List<WordEntity> = listOf(

        // ── everyday_actions (5) ─────────────────────────────────────────

        WordEntity(id = 32701, setId = 327, languagePair = "en-ru", rarity = "RARE",
            original = "linger", transliteration = "[ˈlɪŋɡər]", translation = "задерживаться, медлить",
            definition = "To stay somewhere a little longer than needed — out of pleasure or hesitation.",
            definitionNative = "Остаться где-то чуть дольше нужного — из удовольствия или сомнения.",
            example = "The party was over, but a few guests chose to linger and chat.",
            exampleNative = "Вечеринка закончилась, но несколько гостей решили linger и поболтать.",
            pos = "verb", semanticGroup = "everyday_actions", fillInBlankExclusions = listOf(32702L, 32703L, 32704L, 32705L, 32721L),
            quizConflicts = listOf(32722L, 32723L, 32724L, 32702L),
            fillInBlankDistractors = listOf("rush", "hurry", "vanish", "flee", "depart", "sprint", "race", "evaporate", "drown", "hibernate", "melt", "sneeze", "starve", "faint", "panic", "snore")),

        WordEntity(id = 32702, setId = 327, languagePair = "en-ru", rarity = "RARE",
            original = "dawdle", transliteration = "[ˈdɔːdəl]", translation = "копаться, мешкать",
            definition = "To move or do something slowly, wasting time on the way.",
            definitionNative = "Двигаться или делать что-то лениво и медленно, теряя время впустую.",
            example = "If you dawdle over breakfast like this, we'll miss the train.",
            exampleNative = "Если будешь так dawdle за завтраком, мы опоздаем на поезд.",
            pos = "verb", semanticGroup = "everyday_actions", fillInBlankExclusions = listOf(32701L, 32703L, 32704L, 32705L, 32724L),
            fillInBlankDistractors = listOf("rush", "hurry", "sprint", "race", "gallop", "hustle", "dash", "yawn", "whisper", "smile", "whistle", "nod", "frown", "wink", "hum", "grin"),
            quizConflicts = listOf(32705L, 32714L, 32722L, 32724L, 32725L, 32701L)),

        WordEntity(id = 32703, setId = 327, languagePair = "en-ru", rarity = "RARE",
            original = "fidget", transliteration = "[ˈfɪdʒɪt]", translation = "ёрзать, теребить",
            definition = "To make small restless movements with hands or body when bored.",
            definitionNative = "Совершать мелкие беспокойные движения руками или телом от скуки.",
            example = "Small children often fidget in their seats because they can't sit still.",
            exampleNative = "Маленькие дети часто fidget на своих местах, потому что не могут сидеть спокойно.",
            pos = "verb", semanticGroup = "everyday_actions", fillInBlankExclusions = listOf(32701L, 32702L, 32704L, 32705L, 32725L),
            quizConflicts = listOf(32705L, 32722L, 32708L, 32725L),
            fillInBlankDistractors = listOf("freeze", "relax", "rest", "doze", "pose", "meditate", "concentrate", "snore", "nap", "snooze", "hibernate", "melt", "listen", "faint", "dream", "drown")),

        WordEntity(id = 32704, setId = 327, languagePair = "en-ru", rarity = "RARE",
            original = "slouch", transliteration = "[slaʊtʃ]", translation = "сутулиться, горбиться",
            definition = "To stand or sit with rounded shoulders and a curved back.",
            definitionNative = "Стоять или сидеть с округлёнными плечами и согнутой спиной.",
            example = "If you slouch over your desk all day, your back will start to hurt.",
            exampleNative = "Если весь день slouch над столом, начнёт болеть спина.",
            pos = "verb", semanticGroup = "everyday_actions", fillInBlankExclusions = listOf(32701L, 32702L, 32703L, 32705L),
            fillInBlankDistractors = listOf("yawn", "frown", "blink", "nod", "shrug", "stare", "smile", "whisper", "giggle", "mumble", "shout", "whistle", "wink", "clap", "sing")),

        WordEntity(id = 32705, setId = 327, languagePair = "en-ru", rarity = "RARE",
            original = "fumble", transliteration = "[ˈfʌmbəl]", translation = "неловко возиться, шарить",
            definition = "To handle something clumsily — usually because hands are cold or nervous.",
            definitionNative = "Неуклюже что-то перебирать руками — от холода или волнения.",
            example = "With frozen fingers, I had to fumble in my pocket for the keys.",
            exampleNative = "Замёрзшими пальцами мне пришлось fumble в кармане в поисках ключей.",
            pos = "verb", semanticGroup = "everyday_actions", fillInBlankExclusions = listOf(32701L, 32702L, 32703L, 32704L, 32723L),
            fillInBlankDistractors = listOf("kneel", "limp", "shiver", "blink", "nod", "wander", "hop", "whistle", "stroll", "yawn", "sneeze", "shout", "bargain", "apologise", "doze", "giggle", "march"),
            quizConflicts = listOf(32723L, 32725L, 32702L, 32703L)),

        // ── everyday_emotions (5) ────────────────────────────────────────

        WordEntity(id = 32706, setId = 327, languagePair = "en-ru", rarity = "RARE",
            original = "grumpy", transliteration = "[ˈɡrʌmpi]", translation = "ворчливый, угрюмый",
            definition = "Easily annoyed and short-tempered — usually for no clear reason.",
            definitionNative = "Легко раздражающийся и резкий — обычно без видимой причины.",
            example = "Grandpa is grumpy in the morning and snaps at everyone until he's had coffee.",
            exampleNative = "Дедушка по утрам grumpy и огрызается на всех, пока не выпьет кофе.",
            pos = "adjective", semanticGroup = "everyday_emotions", fillInBlankExclusions = listOf(32707L, 32708L, 32709L, 32710L, 32714L),
            fillInBlankDistractors = listOf("cheerful", "friendly", "patient", "gentle", "calm", "affectionate", "amused", "polite", "generous", "delighted", "charming", "grateful", "sociable", "playful", "hopeful", "humorous", "courteous"),
            quizConflicts = listOf(32712L, 32708L)),

        WordEntity(id = 32707, setId = 327, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "nostalgic", transliteration = "[nɒˈstældʒɪk]", translation = "ностальгирующий, ностальгический",
            definition = "Filled with a soft, sad longing for happy moments from the past.",
            definitionNative = "Полный мягкой грустной тоски по счастливым мгновениям из прошлого.",
            example = "This old song makes me nostalgic for the summers of my childhood.",
            exampleNative = "От этой старой песни я становлюсь nostalgic по летним дням своего детства.",
            pos = "adjective", semanticGroup = "everyday_emotions", fillInBlankExclusions = listOf(32706L, 32708L, 32709L, 32710L),
            fillInBlankDistractors = listOf("fearful", "concerned", "apologetic", "embarrassed", "greedy", "hopeful", "unprepared", "responsible", "late", "suitable", "eligible", "famous", "ready", "ripe", "qualified", "overdressed", "unsuitable"),
            quizConflicts = listOf(32712L)),

        WordEntity(id = 32708, setId = 327, languagePair = "en-ru", rarity = "RARE",
            original = "restless", transliteration = "[ˈrestləs]", translation = "беспокойный, неугомонный",
            definition = "Unable to relax or stay still — full of nervous energy you can't release.",
            definitionNative = "Не способный расслабиться или сидеть на месте — полный нервной энергии.",
            example = "After six hours in the car, the children grew restless and started kicking the seats.",
            exampleNative = "После шести часов в машине дети стали restless и начали пинать сиденья.",
            pos = "adjective", semanticGroup = "everyday_emotions", fillInBlankExclusions = listOf(32706L, 32707L, 32709L, 32710L, 32714L),
            fillInBlankDistractors = listOf("calm", "relaxed", "peaceful", "drowsy", "patient", "dreamy", "sleepy", "obedient", "quiet", "motionless", "silent", "polite", "lazy", "still", "shy", "modest", "grateful"),
            quizConflicts = listOf(32706L, 32703L)),

        WordEntity(id = 32709, setId = 327, languagePair = "en-ru", rarity = "RARE",
            original = "sheepish", transliteration = "[ˈʃiːpɪʃ]", translation = "сконфуженный, смущённый",
            definition = "Looking embarrassed because you have done something silly or wrong.",
            definitionNative = "Виноватый и неловкий с виду — после глупого или нелепого поступка.",
            example = "He went red and looked sheepish after calling his teacher Mum by mistake.",
            exampleNative = "Он покраснел и выглядел sheepish после того, как по ошибке назвал учительницу мамой.",
            pos = "adjective", semanticGroup = "everyday_emotions", fillInBlankExclusions = listOf(32706L, 32707L, 32708L, 32710L),
            fillInBlankDistractors = listOf("proud", "confident", "relaxed", "smug", "triumphant", "carefree", "indifferent", "fierce", "heroic", "bored", "elegant", "majestic", "fearless", "jealous", "generous", "glamorous", "hungry")),

        WordEntity(id = 32710, setId = 327, languagePair = "en-ru", rarity = "RARE",
            original = "smug", transliteration = "[smʌɡ]", translation = "самодовольный",
            definition = "Too pleased with yourself in a way that annoys other people.",
            definitionNative = "Настолько гордый своими успехами, что это раздражает окружающих.",
            example = "She looked smug after winning the bet, as if to say: I told you so.",
            exampleNative = "Выиграв спор, она выглядела smug, словно хотела сказать: я же говорила.",
            pos = "adjective", semanticGroup = "everyday_emotions", fillInBlankExclusions = listOf(32706L, 32707L, 32708L, 32709L),
            fillInBlankDistractors = listOf("modest", "humble", "ashamed", "shy", "guilty", "embarrassed", "apologetic", "frightened", "lonely", "grateful", "homesick", "miserable", "nervous", "sympathetic", "heartbroken", "disappointed", "sorry")),

        // ── everyday_descriptions (5) ────────────────────────────────────

        WordEntity(id = 32711, setId = 327, languagePair = "en-ru", rarity = "RARE",
            original = "tedious", transliteration = "[ˈtiːdiəs]", translation = "нудный, утомительный",
            definition = "Boring and slow because it goes on too long without any change.",
            definitionNative = "Скучный и тягучий — слишком долгий и однообразный, без перемен.",
            example = "Copying hundreds of names by hand is slow, tedious work.",
            exampleNative = "Переписывать сотни имён от руки — медленная и tedious работа.",
            pos = "adjective", semanticGroup = "everyday_descriptions", fillInBlankExclusions = listOf(32712L, 32713L, 32714L, 32715L),
            fillInBlankDistractors = listOf("thrilling", "exciting", "entertaining", "amusing", "lively", "effortless", "hilarious", "glamorous", "instant", "breathtaking", "adventurous", "suspenseful", "explosive", "spontaneous", "automatic", "magical", "romantic"),
            quizConflicts = listOf(32712L, 32713L, 32714L)),

        WordEntity(id = 32712, setId = 327, languagePair = "en-ru", rarity = "RARE",
            original = "dreary", transliteration = "[ˈdrɪəri]", translation = "унылый, безрадостный",
            definition = "Dull, grey and a little sad — like a rainy day with no sunlight.",
            definitionNative = "Тоскливый, серый и немного печальный — как дождливый день без солнца.",
            example = "It was a dreary November day, with grey skies and endless drizzle.",
            exampleNative = "Был dreary ноябрьский день с серым небом и бесконечной моросью.",
            pos = "adjective", semanticGroup = "everyday_descriptions", fillInBlankExclusions = listOf(32711L, 32713L, 32714L, 32715L),
            fillInBlankDistractors = listOf("sunny", "bright", "cheerful", "glorious", "cloudless", "dry", "joyful", "dazzling", "blazing", "sweltering", "colourful", "scorching", "sparkling", "tropical", "radiant", "balmy", "vibrant"),
            quizConflicts = listOf(32706L, 32707L, 32711L, 32713L, 32714L)),

        WordEntity(id = 32713, setId = 327, languagePair = "en-ru", rarity = "RARE",
            original = "mundane", transliteration = "[mʌnˈdeɪn]", translation = "будничный, прозаичный",
            definition = "Ordinary and dull — about everyday things, not exciting or special.",
            definitionNative = "Обыкновенный и пресный — о повседневных делах, в которых нет ничего особенного.",
            example = "Life is mostly mundane things, like washing dishes and buying bread.",
            exampleNative = "Жизнь — это в основном mundane дела вроде мытья посуды и покупки хлеба.",
            pos = "adjective", semanticGroup = "everyday_descriptions", fillInBlankExclusions = listOf(32711L, 32712L, 32714L, 32715L),
            fillInBlankDistractors = listOf("extraordinary", "thrilling", "exotic", "glamorous", "spectacular", "mysterious", "rare", "heroic", "magical", "luxurious", "miraculous", "dangerous", "supernatural", "romantic", "historic", "forbidden", "scandalous"),
            quizConflicts = listOf(32712L, 32711L)),

        WordEntity(id = 32714, setId = 327, languagePair = "en-ru", rarity = "RARE",
            original = "sluggish", transliteration = "[ˈslʌɡɪʃ]", translation = "вялый, заторможенный",
            definition = "Moving or thinking slowly — without the usual energy or speed.",
            definitionNative = "Двигающийся или соображающий медленно — без обычной энергии и темпа.",
            example = "After that huge lunch, I felt too sluggish to go for a run.",
            exampleNative = "После такого огромного обеда я был слишком sluggish, чтобы идти на пробежку.",
            pos = "adjective", semanticGroup = "everyday_descriptions", fillInBlankExclusions = listOf(32706L, 32708L, 32711L, 32712L, 32713L, 32715L),
            fillInBlankDistractors = listOf("energetic", "lively", "alert", "refreshed", "nimble", "active", "eager", "athletic", "enthusiastic", "speedy", "motivated", "hungry", "youthful", "agile", "healthy", "swift", "famous"),
            quizConflicts = listOf(32712L, 32702L, 32711L)),

        WordEntity(id = 32715, setId = 327, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "cosy", transliteration = "[ˈkəʊzi]", translation = "уютный",
            definition = "Warm, soft and pleasant — like a small room with blankets and candles.",
            definitionNative = "Тёплый, мягкий и приятный — как маленькая комната с пледом и свечами.",
            example = "On snowy evenings, our little cabin feels cosy with its fire and thick blankets.",
            exampleNative = "Снежными вечерами наш маленький домик кажется cosy благодаря огню в камине и толстым пледам.",
            pos = "adjective", semanticGroup = "everyday_descriptions", fillInBlankExclusions = listOf(32711L, 32712L, 32713L, 32714L),
            fillInBlankDistractors = listOf("freezing", "draughty", "gloomy", "chilly", "bleak", "bare", "damp", "dreary", "hostile", "dangerous", "abandoned", "icy", "filthy", "uncomfortable", "deserted", "unwelcoming", "miserable")),

        // ── everyday_concepts (5) ────────────────────────────────────────

        WordEntity(id = 32716, setId = 327, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "leftover", transliteration = "[ˈleftˌəʊvər]", translation = "остаток еды, недоеденное",
            definition = "Food not eaten at a meal that you keep for the next day.",
            definitionNative = "Порция, которую не осилили за ужином и убрали в холодильник на завтра.",
            example = "Is that pizza in the fridge a leftover from last night's party?",
            exampleNative = "Эта пицца в холодильнике — leftover со вчерашней вечеринки?",
            pos = "noun", semanticGroup = "everyday_concepts", fillInBlankExclusions = listOf(32717L, 32718L, 32719L, 32720L),
            fillInBlankDistractors = listOf("recipe", "menu", "breakfast", "cocktail", "milkshake", "diet", "cookbook", "microwave", "tablecloth", "napkin", "corkscrew", "saucepan", "waiter", "teapot", "freezer", "toothpick")),

        WordEntity(id = 32717, setId = 327, languagePair = "en-ru", rarity = "RARE",
            original = "knack", transliteration = "[næk]", translation = "сноровка, особое умение",
            definition = "A natural talent for doing something well — without much training.",
            definitionNative = "Природный талант делать что-то легко и ловко, без долгой подготовки.",
            example = "She has a knack for fixing things and never needs the instructions.",
            exampleNative = "У неё knack чинить вещи, и инструкция ей никогда не нужна.",
            pos = "noun", semanticGroup = "everyday_concepts", fillInBlankExclusions = listOf(32716L, 32718L, 32719L, 32720L),
            fillInBlankDistractors = listOf("hunch", "quirk", "hassle", "whim", "distaste", "grudge", "blunder", "ticket", "passport", "receipt", "queue", "recipe", "cure", "punishment", "diagnosis", "prescription", "nickname")),

        WordEntity(id = 32718, setId = 327, languagePair = "en-ru", rarity = "RARE",
            original = "hassle", transliteration = "[ˈhæsəl]", translation = "морока, хлопоты",
            definition = "An annoying task that takes much more effort than it should.",
            definitionNative = "Раздражающее дело, требующее куда больше усилий, чем должно бы.",
            example = "Changing all my passwords was such a hassle that I gave up halfway.",
            exampleNative = "Менять все пароли оказалось такой hassle, что я бросил на полпути.",
            pos = "noun", semanticGroup = "everyday_concepts", fillInBlankExclusions = listOf(32716L, 32717L, 32719L, 32720L),
            fillInBlankDistractors = listOf("delight", "treat", "pleasure", "relief", "comfort", "breeze", "joy", "bargain", "compliment", "thrill", "luxury", "privilege", "blessing", "triumph", "miracle", "coincidence", "masterpiece")),

        WordEntity(id = 32719, setId = 327, languagePair = "en-ru", rarity = "RARE",
            original = "quirk", transliteration = "[kwɜːrk]", translation = "причуда, странность",
            definition = "An odd little habit or feature that makes someone unique.",
            definitionNative = "Маленькая забавная привычка или черта, делающая человека особенным.",
            example = "My grandfather has one funny quirk: he always puts salt in his coffee.",
            exampleNative = "У моего дедушки есть одна забавная quirk: он всегда кладёт соль в кофе.",
            pos = "noun", semanticGroup = "everyday_concepts", fillInBlankExclusions = listOf(32716L, 32717L, 32718L, 32720L),
            fillInBlankDistractors = listOf("nickname", "laugh", "moustache", "accent", "hunch", "hassle", "hat", "photo", "cartoon", "costume", "rumour", "mask", "wig", "tattoo", "poster", "riddle")),

        WordEntity(id = 32720, setId = 327, languagePair = "en-ru", rarity = "RARE",
            original = "hunch", transliteration = "[hʌntʃ]", translation = "предчувствие, догадка",
            definition = "A feeling that something is true even without clear proof.",
            definitionNative = "Ощущение, будто дело обстоит именно так, хотя ясных доказательств нет.",
            example = "I can't prove it, but I have a hunch that he is lying.",
            exampleNative = "Я не могу это доказать, но у меня hunch, что он лжёт.",
            pos = "noun", semanticGroup = "everyday_concepts", fillInBlankExclusions = listOf(32716L, 32717L, 32718L, 32719L),
            fillInBlankDistractors = listOf("quirk", "knack", "talent", "habit", "hobby", "tradition", "hassle", "receipt", "diploma", "recipe", "nickname", "contract", "licence", "prescription", "headache", "ticket", "passport")),

        // ── everyday_movement (5) ────────────────────────────────────────

        WordEntity(id = 32721, setId = 327, languagePair = "en-ru", rarity = "RARE",
            original = "mingle", transliteration = "[ˈmɪŋɡəl]", translation = "общаться (на вечеринке), смешиваться",
            definition = "To move around at a party and chat briefly with many people.",
            definitionNative = "Переходить от одного гостя к другому и коротко болтать с каждым.",
            example = "Don't stand alone in the corner, go and mingle with the other guests!",
            exampleNative = "Не стой один в углу, иди и mingle с другими гостями!",
            pos = "verb", semanticGroup = "everyday_movement", fillInBlankExclusions = listOf(32701L, 32722L, 32723L, 32724L, 32725L),
            fillInBlankDistractors = listOf("quarrel", "argue", "disagree", "fight", "clash", "wrestle", "bargain", "collide", "interfere", "struggle", "cope", "tamper", "sympathise", "coincide", "haggle", "tinker", "elope")),

        WordEntity(id = 32722, setId = 327, languagePair = "en-ru", rarity = "RARE",
            original = "hover", transliteration = "[ˈhɒvər]", translation = "топтаться рядом, нависать",
            definition = "To stay close to someone in a way that feels watchful or anxious.",
            definitionNative = "Держаться возле кого-то — настороженно или беспокойно следя.",
            example = "Waiters shouldn't hover by your table and watch every bite you take.",
            exampleNative = "Официантам не стоит hover у вашего столика и следить за каждым вашим куском.",
            pos = "verb", semanticGroup = "everyday_movement", fillInBlankExclusions = listOf(32701L, 32721L, 32723L, 32724L, 32725L),
            fillInBlankDistractors = listOf("sprint", "gallop", "hurry", "dash", "rush", "race", "flee", "vanish", "drown", "hibernate", "snore", "doze", "faint", "melt", "evaporate", "snooze", "collapse"),
            quizConflicts = listOf(32701L, 32702L, 32703L)),

        WordEntity(id = 32723, setId = 327, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "browse", transliteration = "[braʊz]", translation = "просматривать, разглядывать товары (без цели)",
            definition = "To look around a shop or website without planning to buy anything.",
            definitionNative = "Бродить по магазину или сайту без намерения что-то купить.",
            example = "I love to browse in bookshops for hours, even when I don't buy anything.",
            exampleNative = "Я люблю часами browse в книжных магазинах, даже когда ничего не покупаю.",
            pos = "verb", semanticGroup = "everyday_movement", fillInBlankExclusions = listOf(32721L, 32722L, 32724L, 32725L),
            fillInBlankDistractors = listOf("queue", "pay", "overpay", "overspend", "hurry", "invest", "jog", "sunbathe", "swim", "hibernate", "gallop", "ski", "sail", "sprint", "sneeze", "drown", "skate"),
            quizConflicts = listOf(32705L, 32724L, 32701L)),

        WordEntity(id = 32724, setId = 327, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "stroll", transliteration = "[strəʊl]", translation = "прогуливаться неспешно",
            definition = "To walk slowly and calmly for pleasure, not in a hurry.",
            definitionNative = "Идти медленно и спокойно ради удовольствия, никуда не торопясь.",
            example = "After dinner they stroll slowly through the park, stopping to feed the ducks.",
            exampleNative = "После ужина они медленно stroll по парку и останавливаются покормить уток.",
            pos = "verb", semanticGroup = "everyday_movement", fillInBlankExclusions = listOf(32701L, 32702L, 32721L, 32722L, 32723L, 32725L),
            quizConflicts = listOf(32723L, 32701L, 32702L),
            fillInBlankDistractors = listOf("sprint", "race", "gallop", "dive", "drown", "snore", "tumble", "hibernate", "parachute", "ski", "dash", "rush", "fly", "hurry", "sleepwalk")),

        WordEntity(id = 32725, setId = 327, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "tinker", transliteration = "[ˈtɪŋkər]", translation = "возиться (чинить, налаживать)",
            definition = "To make small adjustments to a machine or object — often for fun.",
            definitionNative = "Понемногу подкручивать и подправлять механизм — часто просто ради удовольствия.",
            example = "Dad loves to tinker with old radios in the garage until they work again.",
            exampleNative = "Папа обожает tinker со старыми радиоприёмниками в гараже, пока они снова не заработают.",
            pos = "verb", semanticGroup = "everyday_movement", fillInBlankExclusions = listOf(32703L, 32705L, 32721L, 32722L, 32723L, 32724L),
            fillInBlankDistractors = listOf("juggle", "compete", "collide", "argue", "dance", "flirt", "quarrel", "negotiate", "chat", "sympathise", "disagree", "gossip", "correspond", "elope", "mingle"),
            quizConflicts = listOf(32705L, 32702L, 32703L)),
    )
}
