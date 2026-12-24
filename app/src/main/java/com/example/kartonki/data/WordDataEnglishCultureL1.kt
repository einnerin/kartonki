package com.example.kartonki.data

import com.example.kartonki.data.db.entity.WordEntity
import com.example.kartonki.data.db.entity.WordSetEntity

/**
 * English vocabulary — Культура и искусство (level 1).
 *
 * Set 321: «Культура и искусство» — основы для повседневных разговоров о музыке,
 * кино, театре, музеях и хобби (L1 / COMMON+UNCOMMON).
 *
 * Дополняет уже существующие сеты темы «Культура и искусство»:
 *   - Set 23  (WordDataEnglish.kt)         — L2 (museum, gallery, concert, novel...).
 *   - Set 60  (WordDataEnglish.kt)         — L4 (нарратив).
 *   - Set 80  (WordDataEnglish.kt)         — L5 (литературные термины).
 *   - Set 202 (WordDataEnglishExpanded.kt) — L2 (праздники).
 *   - Set 205 (WordDataEnglishExpanded.kt) — L3 (музыка и инструменты).
 *   - Set 206 (WordDataEnglishExpanded.kt) — L2 (кино и театр).
 *   - Set 224 (WordDataEnglishExpanded.kt) — L2 (литературные термины).
 *   - Set 225 (WordDataEnglishExpanded.kt) — L3 (приёмы и жанры).
 *   - Set 238 (WordDataEnglishExpanded.kt) — L2 (искусство: основы).
 *   - Set 239 (WordDataEnglishExpanded.kt) — L3 (искусство: углублённо).
 *   - Set 242 (WordDataEnglishExpanded.kt) — L4 (торжества).
 *   - Set 245 (WordDataEnglishExpanded.kt) — L4 (киноязык).
 *   - Set 259 (WordDataEnglishBatch6.kt)   — L2 (фотосъёмка).
 *
 * Слова setId=321 не пересекаются ни с одним из этих наборов (проверено grep).
 *
 * Распределение редкости: 20 COMMON + 5 UNCOMMON — два смежных уровня шкалы (A1+A2).
 *
 * SemanticGroups (5 × 5):
 *   culture_visual_art          — painting, drawing, sketch, pottery, clay
 *   culture_music_instruments   — guitar, piano, violin, drum, flute
 *   culture_show_entertainment  — movie, cartoon, circus, clown, puppet
 *   culture_dance_stage         — ballet, dancer, chorus, spotlight, applause
 *   culture_hobby_media         — hobby, poster, album, fairytale, vinyl
 *
 * Word IDs: 32101..32125 (setId × 100 + position).
 */
object WordDataEnglishCultureL1 {

    val sets: List<WordSetEntity> = listOf(
        WordSetEntity(
            id = 321, name = "Культура и искусство",
            description = "Базовая лексика про музыку, кино, театр, музеи и хобби для повседневных разговоров",
            languagePair = "en-ru",
            orderIndex = 141,
            topic = "Культура и искусство", level = 1),
    )

    val words: List<WordEntity> = listOf(

        // ── culture_visual_art (5) ────────────────────────────────────────

        WordEntity(id = 32101, setId = 321, languagePair = "en-ru", rarity = "COMMON",
            original = "painting", transliteration = "[ˈpeɪntɪŋ]", translation = "картина",
            definition = "A picture an artist makes with a brush and colours — on canvas or a wall.",
            definitionNative = "Изображение, сделанное красками на бумаге, холсте или стене.",
            example = "The Mona Lisa is a famous painting by Leonardo da Vinci.",
            exampleNative = "«Мона Лиза» — знаменитая painting Леонардо да Винчи.",
            pos = "noun", semanticGroup = "culture_visual_art", fillInBlankExclusions = listOf(32102L, 32103L, 32104L, 32105L, 32122L),
            fillInBlankDistractors = listOf("statue", "sculpture", "ballet", "cartoon", "song", "poem", "novel", "film", "opera", "dance", "play", "symphony", "building", "bridge", "castle", "puppet", "museum", "concert"),
            quizConflicts = listOf(32112L, 32122L, 32102L, 32103L)),

        WordEntity(id = 32102, setId = 321, languagePair = "en-ru", rarity = "COMMON",
            original = "drawing", transliteration = "[ˈdrɔɪŋ]", translation = "рисунок",
            definition = "A picture made with a pencil, pen or crayon — usually without colour.",
            definitionNative = "Изображение, сделанное карандашом, ручкой или мелком — обычно без красок.",
            example = "The child took a pencil and made a drawing of her cat.",
            exampleNative = "Девочка взяла карандаш и сделала drawing своей кошки.",
            pos = "noun", semanticGroup = "culture_visual_art", fillInBlankExclusions = listOf(32101L, 32103L, 32104L, 32105L, 32112L, 32122L),
            quizConflicts = listOf(32112L, 32122L, 32101L, 32103L),
            fillInBlankDistractors = listOf("photo", "video", "statue", "puppet", "sculpture", "film", "doll", "vase", "cake", "recording", "costume", "snowman", "jacket", "bowl", "cushion", "pie", "robot")),

        WordEntity(id = 32103, setId = 321, languagePair = "en-ru", rarity = "COMMON",
            original = "sketch", transliteration = "[skɛʧ]", translation = "набросок",
            definition = "A quick, rough picture an artist makes in a few minutes before the real one.",
            definitionNative = "Быстрое черновое изображение: художник делает его за пару минут, до настоящей работы.",
            example = "Before painting the portrait, the artist made a quick sketch in pencil.",
            exampleNative = "Прежде чем писать портрет, художник сделал карандашом быстрый sketch.",
            pos = "noun", semanticGroup = "culture_visual_art", fillInBlankExclusions = listOf(32101L, 32102L, 32104L, 32105L),
            fillInBlankDistractors = listOf("photo", "video", "statue", "sculpture", "puppet", "film", "mask", "vase", "sandwich", "salad", "snack", "soup", "phone call", "speech", "jump", "trip", "cake", "coffee"),
            quizConflicts = listOf(32112L, 32122L, 32101L, 32102L)),

        WordEntity(id = 32104, setId = 321, languagePair = "en-ru", rarity = "COMMON",
            original = "pottery", transliteration = "[ˈpɑtəri]", translation = "керамика",
            definition = "Cups, bowls and plates made from soft wet earth that is baked hard.",
            definitionNative = "Чашки, миски и горшки из мягкой земли, которую обжигают до твёрдости.",
            example = "The museum shows old Greek pottery: clay cups, bowls and jugs.",
            exampleNative = "В музее выставлена старинная греческая pottery: глиняные чашки, миски и кувшины.",
            pos = "noun", semanticGroup = "culture_visual_art", fillInBlankExclusions = listOf(32101L, 32102L, 32103L, 32105L, 32106L, 32115L, 32122L, 32125L),
            fillInBlankDistractors = listOf("jewellery", "furniture", "clothing", "armour", "poetry", "music", "cloth", "silk", "leather", "paper", "money", "silver", "gold", "food", "bread", "wine", "cheese"),
            quizConflicts = listOf(32105L)),

        WordEntity(id = 32105, setId = 321, languagePair = "en-ru", rarity = "COMMON",
            original = "clay", transliteration = "[kleɪ]", translation = "глина",
            definition = "Soft sticky earth that artists shape into pots and figures.",
            definitionNative = "Мягкая липкая земля, из которой лепят горшки и фигурки.",
            example = "Soft wet clay turns hard when you bake it in an oven.",
            exampleNative = "Мягкая мокрая clay становится твёрдой, если обжечь её в печи.",
            pos = "noun", semanticGroup = "culture_visual_art", fillInBlankExclusions = listOf(32101L, 32102L, 32103L, 32104L),
            fillInBlankDistractors = listOf("sand", "paint", "paper", "wool", "cloth", "rubber", "snow", "ice", "butter", "chocolate", "water", "jam", "honey", "grass", "milk", "cream", "cheese"),
            quizConflicts = listOf(32104L)),

        // ── culture_music_instruments (5) ─────────────────────────────────

        WordEntity(id = 32106, setId = 321, languagePair = "en-ru", rarity = "COMMON",
            original = "guitar", transliteration = "[ɡɪˈtɑr]", translation = "гитара",
            definition = "A wooden instrument with six strings that you play with your fingers.",
            definitionNative = "Деревянный инструмент с шестью струнами — играют пальцами.",
            example = "He changed all six strings on his old guitar.",
            exampleNative = "Он поменял все шесть струн на своей старой guitar.",
            pos = "noun", semanticGroup = "culture_music_instruments", fillInBlankExclusions = listOf(32107L, 32108L, 32109L, 32110L),
            fillInBlankDistractors = listOf("drum", "flute", "trumpet", "saxophone", "clarinet", "harmonica", "tambourine", "whistle", "horn", "bell", "keyboard", "microphone", "radio", "camera", "bike", "phone", "lamp", "coat"),
            quizConflicts = listOf(32108L)),

        WordEntity(id = 32107, setId = 321, languagePair = "en-ru", rarity = "COMMON",
            original = "piano", transliteration = "[piˈænoʊ]", translation = "пианино, рояль",
            definition = "A large instrument with black and white keys that you press to play.",
            definitionNative = "Крупный инструмент с чёрными и белыми клавишами — играют, нажимая их.",
            example = "Our piano has black and white keys, but two are broken.",
            exampleNative = "У нашего piano чёрные и белые клавиши, но две сломаны.",
            pos = "noun", semanticGroup = "culture_music_instruments", fillInBlankExclusions = listOf(32106L, 32108L, 32109L, 32110L),
            fillInBlankDistractors = listOf("guitar", "violin", "drum", "flute", "trumpet", "harp", "cello", "tambourine", "triangle", "whistle", "bell", "microphone", "radio", "camera", "clock", "lamp", "banjo")),

        WordEntity(id = 32108, setId = 321, languagePair = "en-ru", rarity = "COMMON",
            original = "violin", transliteration = "[ˌvaɪəˈlɪn]", translation = "скрипка",
            definition = "A small wooden instrument with four strings — you hold it under your chin and play it with a bow.",
            definitionNative = "Маленький деревянный инструмент с четырьмя струнами — его держат у подбородка и играют смычком.",
            example = "She put the violin under her chin and lifted the bow.",
            exampleNative = "Она положила violin под подбородок и подняла смычок.",
            pos = "noun", semanticGroup = "culture_music_instruments", fillInBlankExclusions = listOf(32106L, 32107L, 32109L, 32110L),
            fillInBlankDistractors = listOf("guitar", "piano", "drum", "flute", "trumpet", "harp", "cello", "saxophone", "clarinet", "tambourine", "triangle", "keyboard", "harmonica", "horn", "whistle", "bell", "microphone", "puppet"),
            quizConflicts = listOf(32106L)),

        WordEntity(id = 32109, setId = 321, languagePair = "en-ru", rarity = "COMMON",
            original = "drum", transliteration = "[drʌm]", translation = "барабан",
            definition = "A round instrument that you hit with sticks or hands to make sound.",
            definitionNative = "Круглый инструмент, по которому бьют палочками или руками.",
            example = "He plays the drum with two wooden sticks in our band.",
            exampleNative = "В нашей группе он играет на drum двумя деревянными палочками.",
            pos = "noun", semanticGroup = "culture_music_instruments", fillInBlankExclusions = listOf(32106L, 32107L, 32108L, 32110L),
            fillInBlankDistractors = listOf("guitar", "violin", "flute", "piano", "trumpet", "harp", "cello", "saxophone", "clarinet", "harmonica", "accordion", "organ", "tuba", "trombone", "horn", "banjo", "whistle")),

        WordEntity(id = 32110, setId = 321, languagePair = "en-ru", rarity = "COMMON",
            original = "flute", transliteration = "[flut]", translation = "флейта",
            definition = "A long thin instrument — you blow into it to make soft sounds.",
            definitionNative = "Длинный тонкий инструмент — в него дуют, чтобы получить мягкий звук.",
            example = "She blows softly into her flute and moves her fingers quickly.",
            exampleNative = "Она тихонько дует в свою flute и быстро перебирает пальцами.",
            pos = "noun", semanticGroup = "culture_music_instruments", fillInBlankExclusions = listOf(32106L, 32107L, 32108L, 32109L),
            fillInBlankDistractors = listOf("guitar", "piano", "violin", "drum", "harp", "cello", "banjo", "triangle", "tambourine", "keyboard", "xylophone", "ukulele", "bell", "puppet", "camera", "lamp", "book")),

        // ── culture_show_entertainment (5) ────────────────────────────────

        WordEntity(id = 32111, setId = 321, languagePair = "en-ru", rarity = "COMMON",
            original = "movie", transliteration = "[ˈmuvi]", translation = "фильм, кино",
            definition = "A story told with pictures and sound — you watch it on a big screen.",
            definitionNative = "История, рассказанная картинками и звуком — её смотрят на большом экране.",
            example = "We bought popcorn and watched a movie at the cinema.",
            exampleNative = "Мы купили попкорн и посмотрели movie в кинотеатре.",
            pos = "noun", semanticGroup = "culture_show_entertainment", fillInBlankExclusions = listOf(32112L, 32113L, 32114L, 32115L, 32124L),
            fillInBlankDistractors = listOf("song", "book", "painting", "poster", "sketch", "photo", "guitar", "piano", "newspaper", "magazine", "poem", "letter", "menu", "ticket", "dictionary", "lamp", "sandwich"),
            quizConflicts = listOf(32112L, 32124L)),

        WordEntity(id = 32112, setId = 321, languagePair = "en-ru", rarity = "COMMON",
            original = "cartoon", transliteration = "[kɑrˈtun]", translation = "мультфильм",
            definition = "A short film with drawn characters — usually for children.",
            definitionNative = "История на экране, где всех героев нарисовали, — её особенно любят дети.",
            example = "Tom and Jerry is a cartoon about a cat and a mouse.",
            exampleNative = "«Том и Джерри» — это cartoon про кота и мышь.",
            pos = "noun", semanticGroup = "culture_show_entertainment", fillInBlankExclusions = listOf(32111L, 32113L, 32114L, 32115L, 32116L, 32118L),
            fillInBlankDistractors = listOf("song", "poem", "ballet", "concert", "painting", "circus", "dance", "magazine", "newspaper", "museum", "statue", "hobby", "restaurant", "city", "language", "sport", "guitar", "shop"),
            quizConflicts = listOf(32101L, 32102L, 32103L, 32111L, 32124L)),

        WordEntity(id = 32113, setId = 321, languagePair = "en-ru", rarity = "COMMON",
            original = "circus", transliteration = "[ˈsɜrkəs]", translation = "цирк",
            definition = "A big tent show with funny people, jumping animals and tricks.",
            definitionNative = "Шоу в большом шатре — с весёлыми людьми, прыгающими животными и трюками.",
            example = "At the circus we saw clowns, acrobats and a dancing bear.",
            exampleNative = "В circus мы видели клоунов, акробатов и танцующего медведя.",
            pos = "noun", semanticGroup = "culture_show_entertainment", fillInBlankExclusions = listOf(32111L, 32112L, 32114L, 32115L, 32116L),
            fillInBlankDistractors = listOf("museum", "library", "gym", "swimming pool", "farm", "lake", "football match", "hospital", "bank", "airport", "station", "bakery", "post office", "church", "pharmacy", "supermarket", "office", "hotel"),
            quizConflicts = listOf(32114L, 32116L)),

        WordEntity(id = 32114, setId = 321, languagePair = "en-ru", rarity = "COMMON",
            original = "clown", transliteration = "[klaʊn]", translation = "клоун",
            definition = "A funny man with a red nose and big shoes — makes people laugh.",
            definitionNative = "Весёлый человек с красным носом и большими ботинками — смешит людей.",
            example = "The clown wore a red nose and huge shoes at the circus.",
            exampleNative = "В цирке clown был с красным носом и в огромных ботинках.",
            pos = "noun", semanticGroup = "culture_show_entertainment", fillInBlankExclusions = listOf(32111L, 32112L, 32113L, 32115L, 32117L, 32124L),
            fillInBlankDistractors = listOf("dancer", "singer", "pianist", "king", "doctor", "teacher", "nurse", "policeman", "pilot", "soldier", "waiter", "judge", "farmer", "driver", "dentist", "lawyer", "baker", "postman"),
            quizConflicts = listOf(32113L, 32115L)),

        WordEntity(id = 32115, setId = 321, languagePair = "en-ru", rarity = "COMMON",
            original = "puppet", transliteration = "[ˈpʌpɪt]", translation = "кукла (марионетка)",
            definition = "A small toy figure that a person moves with hands or strings.",
            definitionNative = "Маленькая игрушечная фигурка — человек двигает её руками или нитками.",
            example = "He pulled the strings and the wooden puppet began to dance.",
            exampleNative = "Он потянул за нитки, и деревянная puppet начала танцевать.",
            pos = "noun", semanticGroup = "culture_show_entertainment", fillInBlankExclusions = listOf(32109L, 32110L, 32111L, 32112L, 32113L, 32114L),
            fillInBlankDistractors = listOf("flute", "violin", "drum", "piano", "bowl", "spoon", "box", "chair", "table", "door", "bridge", "boat", "ladder", "bench", "house", "shelf", "floor", "fence"),
            quizConflicts = listOf(32114L)),

        // ── culture_dance_stage (5) ───────────────────────────────────────

        WordEntity(id = 32116, setId = 321, languagePair = "en-ru", rarity = "COMMON",
            original = "ballet", transliteration = "[bæˈleɪ]", translation = "балет",
            definition = "A graceful dance show — performers stand on the tips of their toes.",
            definitionNative = "Изящное танцевальное представление — исполнители стоят на кончиках пальцев ног.",
            example = "Swan Lake is a beautiful ballet with music by Tchaikovsky.",
            exampleNative = "«Лебединое озеро» — прекрасный ballet с музыкой Чайковского.",
            pos = "noun", semanticGroup = "culture_dance_stage", fillInBlankExclusions = listOf(32111L, 32113L, 32117L, 32118L, 32119L, 32120L),
            fillInBlankDistractors = listOf("painting", "statue", "sculpture", "novel", "poem", "circus", "poster", "photo", "museum", "church", "building", "garden", "book", "magazine", "clown", "puppet", "hobby"),
            quizConflicts = listOf(32113L, 32117L, 32118L)),

        WordEntity(id = 32117, setId = 321, languagePair = "en-ru", rarity = "COMMON",
            original = "dancer", transliteration = "[ˈdænsər]", translation = "танцор, танцовщица",
            definition = "A person who moves to music — at a show or for a job.",
            definitionNative = "Человек, который красиво двигается под музыку, — для удовольствия или на представлении.",
            example = "Anna is a dancer and needs new ballet shoes every month.",
            exampleNative = "Анна — dancer, и каждый месяц ей нужны новые балетные туфли.",
            pos = "noun", semanticGroup = "culture_dance_stage", fillInBlankExclusions = listOf(32114L, 32115L, 32116L, 32118L, 32119L, 32120L),
            fillInBlankDistractors = listOf("singer", "pianist", "violinist", "clown", "writer", "painter", "doctor", "lawyer", "nurse", "driver", "pilot", "cook", "baker", "farmer", "waiter", "dentist", "scientist", "judge"),
            quizConflicts = listOf(32116L, 32118L)),

        WordEntity(id = 32118, setId = 321, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "chorus", transliteration = "[ˈkɔrəs]", translation = "хор",
            definition = "A big group of people who sing or dance together on stage.",
            definitionNative = "Большая группа людей, которые вместе поют на сцене.",
            example = "The opera chorus has thirty singers but needs more men's voices.",
            exampleNative = "В оперном chorus тридцать певцов, но нужно больше мужских голосов.",
            pos = "noun", semanticGroup = "culture_dance_stage", fillInBlankExclusions = listOf(32116L, 32117L, 32119L, 32120L),
            fillInBlankDistractors = listOf("library", "gym", "football team", "newspaper", "playground", "museum", "canteen", "laboratory", "bus", "kitchen", "garden", "uniform", "office", "timetable", "nurse", "holiday", "website", "bell"),
            quizConflicts = listOf(32116L, 32117L)),

        WordEntity(id = 32119, setId = 321, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "spotlight", transliteration = "[ˈspɑtˌlaɪt]", translation = "прожектор",
            definition = "A strong lamp that throws a bright circle on one person on stage.",
            definitionNative = "Мощная лампа, которая ярким кругом выделяет одного человека на сцене.",
            example = "The stage went dark, and a single spotlight shone on the singer.",
            exampleNative = "Сцена погрузилась в темноту, и один-единственный spotlight осветил певицу.",
            pos = "noun", semanticGroup = "culture_dance_stage", fillInBlankExclusions = listOf(32116L, 32117L, 32118L, 32120L),
            fillInBlankDistractors = listOf("curtain", "microphone", "costume", "mask", "poster", "drum", "piano", "guitar", "violin", "flute", "trumpet", "ticket", "chair", "dancer", "clown", "painting", "balloon", "ladder")),

        WordEntity(id = 32120, setId = 321, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "applause", transliteration = "[əˈplɔz]", translation = "аплодисменты",
            definition = "The loud sound of many people clapping their hands together.",
            definitionNative = "Громкий звук, когда много людей вместе хлопают в ладоши.",
            example = "When the concert ended, the audience gave the pianist loud applause.",
            exampleNative = "Когда концерт закончился, зрители наградили пианиста громкими applause.",
            pos = "noun", semanticGroup = "culture_dance_stage", fillInBlankExclusions = listOf(32116L, 32117L, 32118L, 32119L),
            fillInBlankDistractors = listOf("music", "thunder", "silence", "traffic", "rain", "weather", "advice", "help", "money", "food", "homework", "furniture", "luggage", "jewellery", "paint", "clay", "information")),

        // ── culture_hobby_media (5) ───────────────────────────────────────

        WordEntity(id = 32121, setId = 321, languagePair = "en-ru", rarity = "COMMON",
            original = "hobby", transliteration = "[ˈhɑbi]", translation = "хобби",
            definition = "Something you love to do in free time — just for fun.",
            definitionNative = "То, чем нравится заниматься в свободное время — просто для удовольствия.",
            example = "Her hobby is collecting old stamps — she does it for fun.",
            exampleNative = "Её hobby — собирать старые марки: она делает это ради удовольствия.",
            pos = "noun", semanticGroup = "culture_hobby_media", fillInBlankExclusions = listOf(32122L, 32123L, 32124L, 32125L),
            fillInBlankDistractors = listOf("guitar", "piano", "painting", "poster", "album", "garden", "meal", "breakfast", "lunch", "address", "name", "birthday", "bedroom", "dress", "hair", "voice", "house", "kitchen")),

        WordEntity(id = 32122, setId = 321, languagePair = "en-ru", rarity = "COMMON",
            original = "poster", transliteration = "[ˈpoʊstər]", translation = "плакат, постер",
            definition = "A big colourful paper sheet you stick on a wall — often shows a star.",
            definitionNative = "Большой яркий бумажный лист, который вешают на стену, — часто с фото любимого певца.",
            example = "He stuck a big poster of his favourite band on the wall.",
            exampleNative = "Он приклеил на стену большой poster любимой группы.",
            pos = "noun", semanticGroup = "culture_hobby_media", fillInBlankExclusions = listOf(32101L, 32102L, 32103L, 32121L, 32123L, 32124L, 32125L),
            fillInBlankDistractors = listOf("album", "song", "concert", "video", "recording", "film", "show", "singer", "drum", "guitar", "piano", "statue", "puppet", "cake", "member", "fan", "microphone"),
            quizConflicts = listOf(32101L, 32102L, 32103L)),

        WordEntity(id = 32123, setId = 321, languagePair = "en-ru", rarity = "COMMON",
            original = "album", transliteration = "[ˈælbəm]", translation = "альбом",
            definition = "A collection of songs by one singer — or a book where you keep photos.",
            definitionNative = "Сборник песен одного певца — или книжка, где хранят фотографии.",
            example = "The band's new album has twelve songs on it.",
            exampleNative = "В новом album этой группы двенадцать песен.",
            pos = "noun", semanticGroup = "culture_hobby_media", fillInBlankExclusions = listOf(32118L, 32121L, 32122L, 32124L, 32125L),
            fillInBlankDistractors = listOf("guitar", "drum", "piano", "violin", "poster", "singer", "drummer", "microphone", "stage", "spotlight", "costume", "ticket", "manager", "painting", "photo", "bus", "office", "hobby"),
            quizConflicts = listOf(32125L)),

        WordEntity(id = 32124, setId = 321, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "fairytale", transliteration = "[ˈfɛriˌteɪl]", translation = "сказка",
            definition = "A short story for kids — with kings, witches and magic.",
            definitionNative = "Короткая история для детей — с королями, ведьмами и волшебством.",
            example = "Cinderella is an old fairytale about a poor girl and a prince.",
            exampleNative = "«Золушка» — старая fairytale о бедной девушке и принце.",
            pos = "noun", semanticGroup = "culture_hobby_media", fillInBlankExclusions = listOf(32121L, 32122L, 32125L),
            fillInBlankDistractors = listOf("newspaper", "magazine", "dictionary", "textbook", "letter", "poster", "photo", "album", "recipe", "menu", "map", "report", "ticket", "museum", "castle", "hospital", "train", "bridge"),
            quizConflicts = listOf(32112L, 32111L)),

        WordEntity(id = 32125, setId = 321, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "vinyl", transliteration = "[ˈvaɪnəl]", translation = "винил, виниловая пластинка",
            definition = "A round black disc with music — played on an old record player.",
            definitionNative = "Круглый чёрный диск с музыкой — крутят на старом проигрывателе.",
            example = "Grandad plays his old vinyl on a record player, not a phone.",
            exampleNative = "Дедушка слушает свой старый vinyl на проигрывателе, а не на телефоне.",
            pos = "noun", semanticGroup = "culture_hobby_media", fillInBlankExclusions = listOf(32101L, 32102L, 32103L, 32106L, 32108L, 32110L, 32115L, 32121L, 32122L, 32123L, 32124L),
            fillInBlankDistractors = listOf("guitar", "piano", "violin", "drum", "flute", "trumpet", "accordion", "banjo", "harmonica", "saxophone", "harp", "cello", "painting", "poster", "puppet", "newspaper", "camera"),
            quizConflicts = listOf(32123L)),
    )
}
