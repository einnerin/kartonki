package com.example.kartonki.data

import com.example.kartonki.data.db.entity.WordEntity
import com.example.kartonki.data.db.entity.WordSetEntity

/**
 * English vocabulary — Внешность и тело (L4, профессиональный / C1).
 *
 * Set 383: «Внешность и тело» — медицинский / анатомический регистр.
 *          Лексика, которую используют врачи, антропологи, художники-
 *          портретисты и судебные эксперты: соматотипы, тонкая анатомия
 *          лица и черепа, кожные состояния и опорно-двигательная ось.
 *
 * Параллельные сеты того же топика:
 *   - set 380 (L1): cheek, chin, forehead, eyebrow, eyelash, blonde,
 *     curly, bald, beard, ponytail, freckle, wrinkle, mole, dimple,
 *     sunburn, slim, plump, skinny, muscular, slender, lips, teeth,
 *     palm, ankle, toe.
 *   - set 381 (L2): bun, braid, fringe, sideburns, stubble, grin,
 *     smirk, scowl, glare, wink, burly, stocky, chubby, scrawny, brawny,
 *     whisker, nape, blush, cleft, gap, tattoo, piercing, crease,
 *     birthmark, wart.
 *   - set 382 (L3): hairline, lobe, eyelid, nostril, brow, collarbone,
 *     knuckle, temple, jaw, biceps, hourglass, athletic, petite, wiry,
 *     curvaceous, freckled, acne, tanned, olive, ruddy, groomed,
 *     dishevelled, polished, scruffy, dapper.
 *
 * L4-фокус (профессиональный, медико-анатомический):
 *   соматотипы (mesomorph/ectomorph/endomorph/hirsute/cherubic),
 *   тонкая анатомия лица (philtrum/columella/vermilion/nasolabial/
 *   periorbital), скелет черепа и зубочелюстная система (prognathism/
 *   malocclusion/supraorbital/cleft palate/ptosis), кожно-волосяные
 *   состояния и слёзный аппарат (melanocyte/alopecia/vitiligo/
 *   dermatoglyphic/lacrimal), опорно-двигательная ось (contralateral/
 *   scapular/deltoid/clavicular/gluteal).
 *
 * Cross-topic совпадений нет — grep по WordData*.kt чистый
 * (включая `cleft palate` — отдельная фраза, set 381 содержит
 * только `cleft` как ямочка на подбородке).
 *
 * Распределение редкости: 8 RARE + 17 EPIC — два смежных уровня B2/C1.
 *   RARE — широко известные медицинские прилагательные, попадающиеся
 *   в популярной анатомии (nasolabial, periorbital, supraorbital,
 *   lacrimal, scapular, deltoid, clavicular, gluteal).
 *   EPIC — узкоспециальная терминология врачебного / научного регистра.
 *
 * SemanticGroups (5 × 5):
 *   appearance_anthropometry        — mesomorph, ectomorph, endomorph,
 *                                     hirsute, cherubic
 *   appearance_face_anatomy_med     — philtrum, columella, vermilion,
 *                                     nasolabial, periorbital
 *   appearance_skull_jaw            — prognathism, malocclusion,
 *                                     supraorbital, cleft palate, ptosis
 *   appearance_skin_conditions      — melanocyte, alopecia, vitiligo,
 *                                     dermatoglyphic, lacrimal
 *   appearance_musculoskeletal      — contralateral, scapular, deltoid,
 *                                     clavicular, gluteal
 *
 * Word IDs: setId × 100 + position (38301..38325).
 *
 * isFillInBlankSafe / fillInBlankExclusions — не задаём; FILL_IN_BLANK
 * pipeline (см. `docs/claude/fill-in-blank-pipeline.md`) заполнит
 * exclusion-списки автоматически после прохода LLM.
 */
object WordDataEnglishAppearanceL4 {

    val sets: List<WordSetEntity> = listOf(
        WordSetEntity(
            id = 383,
            languagePair = "en-ru",
            orderIndex = 383,
            name = "Внешность и тело",
            description = "Телосложение и общий вид: коренастый, жилистый, щеголеватый, растрёпанный",
            topic = "Внешность и тело",
            level = 4,
        ),
    )

    val words: List<WordEntity> = listOf(

        // ╔══════════════════════════════════════════════════════════════════╗
        // ║ Set 383 — Внешность и тело: профессиональный (L4, RARE+EPIC)    ║
        // ╚══════════════════════════════════════════════════════════════════╝

        // ── appearance_anthropometry (5) ──────────────────────────────────

        WordEntity(id = 38301, setId = 383, languagePair = "en-ru", rarity = "EPIC",
            original = "burly", transliteration = "[ˈbɜrli]", translation = "здоровенный, дюжий",
            definition = "Big, heavy and very strong, like a bouncer or a lumberjack.",
            definitionNative = "Огромный, плечистый, с ручищами — таких берут в вышибалы и грузчики.",
            example = "My cousin is so burly that his shoulders barely fit through the door.",
            exampleNative = "Мой двоюродный брат такой burly, что его плечи едва пролезают в дверь.",
            pos = "adjective", semanticGroup = "looks_build",
            quizConflicts = listOf(38302L, 38313L, 38320L, 38323L),
            fillInBlankDistractors = listOf("petite", "scrawny", "emaciated", "gaunt", "freckled", "eloquent", "frugal", "slender", "thrifty", "lanky", "meticulous", "skinny", "bald", "bony", "tactful")),

        WordEntity(id = 38302, setId = 383, languagePair = "en-ru", rarity = "EPIC",
            original = "stocky", transliteration = "[ˈstɑki]", translation = "коренастый",
            definition = "Short but broad and solid, with thick legs and wide shoulders.",
            definitionNative = "Роста небольшого, зато плотный и широкий в плечах — с ног не собьёшь.",
            example = "The bulldog is a short, stocky dog with a wide chest and thick legs.",
            exampleNative = "Бульдог — невысокая stocky собака с широкой грудью и толстыми лапами.",
            pos = "adjective", semanticGroup = "looks_build",
            quizConflicts = listOf(38301L, 38307L, 38309L, 38313L, 38314L, 38320L, 38323L, 38325L),
            fillInBlankDistractors = listOf("lanky", "slender", "towering", "graceful", "gaunt", "lifeless", "scrawny", "bony", "skinny", "hollow", "tattered", "lean", "statuesque", "delicate", "barefoot")),

        WordEntity(id = 38303, setId = 383, languagePair = "en-ru", rarity = "EPIC",
            original = "wiry", transliteration = "[ˈwaɪri]", translation = "жилистый",
            definition = "Lean and not big, but all tight muscle and surprisingly strong.",
            definitionNative = "Худой, с виду не силач, а хватка железная: ни грамма жира, одни мышцы.",
            example = "His arms are thin but wiry, and he easily lifts heavy boxes.",
            exampleNative = "Руки у него тонкие, но wiry, и он легко поднимает тяжёлые ящики.",
            pos = "adjective", semanticGroup = "looks_build",
            quizConflicts = listOf(38304L, 38307L, 38308L, 38311L, 38312L, 38317L, 38320L, 38321L, 38324L),
            fillInBlankDistractors = listOf("flabby", "burly", "portly", "rotund", "plump", "limp", "lifeless", "frail", "corpulent", "lethargic", "sluggish", "puny", "obese", "hefty", "feeble")),

        WordEntity(id = 38304, setId = 383, languagePair = "en-ru", rarity = "EPIC",
            original = "gangly", transliteration = "[ˈgæŋgli]", translation = "долговязый, нескладный",
            definition = "Tall, thin and awkward, with arms and legs that seem too long.",
            definitionNative = "Вытянулся за лето, а руки и ноги девать некуда: всё задевает и роняет.",
            example = "The gangly teenager was all arms and legs and kept knocking things over.",
            exampleNative = "Этот gangly подросток будто состоял из одних рук и ног и вечно всё опрокидывал.",
            pos = "adjective", semanticGroup = "looks_build",
            quizConflicts = listOf(38303L, 38307L, 38311L, 38312L, 38314L, 38321L, 38324L),
            fillInBlankDistractors = listOf("squat", "stocky", "petite", "graceful", "agile", "portly", "rotund", "plump", "pudgy", "lifeless", "elegant", "paralyzed", "immobile", "chubby", "nimble")),

        WordEntity(id = 38305, setId = 383, languagePair = "en-ru", rarity = "EPIC",
            original = "haggard", transliteration = "[ˈhægərd]", translation = "измученный, осунувшийся",
            definition = "Looking exhausted and worried, with a hollow face and dark circles.",
            definitionNative = "Щёки впали, под глазами тени — сразу видно бессонные ночи и тревогу.",
            example = "After three nights beside her sick child, she looked pale and haggard.",
            exampleNative = "После трёх ночей у постели больного ребёнка она выглядела бледной и haggard.",
            pos = "adjective", semanticGroup = "looks_face",
            quizConflicts = listOf(38307L, 38311L, 38314L, 38315L, 38316L, 38317L, 38322L, 38325L),
            fillInBlankDistractors = listOf("refreshed", "radiant", "jaunty", "glowing", "carefree", "rosy", "glamorous", "perky", "tanned", "toned", "dazzling", "polished", "robust", "exuberant", "vigorous")),

        // ── appearance_face_anatomy_med (5) ───────────────────────────────

        WordEntity(id = 38306, setId = 383, languagePair = "en-ru", rarity = "EPIC",
            original = "ruddy", transliteration = "[ˈrʌdi]", translation = "румяный",
            definition = "With a healthy red or pink color in the face.",
            definitionNative = "Щёки как яблочки: такое лицо бывает, когда весь день гулял на морозе.",
            example = "The cold wind and brisk walk gave the old farmer ruddy cheeks.",
            exampleNative = "От холодного ветра и быстрой ходьбы щёки у старого фермера стали ruddy.",
            pos = "adjective", semanticGroup = "looks_face",
            quizConflicts = listOf(38317L, 38318L, 38322L, 38324L),
            fillInBlankDistractors = listOf("pallid", "freckled", "ashen", "hollow", "sunken", "chiseled", "angular", "gaunt", "sallow", "scarred", "tattooed", "hairy", "bearded", "bony", "wan")),

        WordEntity(id = 38307, setId = 383, languagePair = "en-ru", rarity = "EPIC",
            original = "scruffy", transliteration = "[ˈskrʌfi]", translation = "неряшливый, неопрятный",
            definition = "Dirty and badly dressed, as if you never look after your clothes.",
            definitionNative = "Джинсы в пятнах, свитер в дырах, и самого его это ничуть не волнует.",
            example = "In torn jeans and a dirty sweater, he looked too scruffy for the wedding.",
            exampleNative = "В рваных джинсах и грязном свитере он выглядел слишком scruffy для свадьбы.",
            pos = "adjective", semanticGroup = "looks_neatness",
            quizConflicts = listOf(38302L, 38303L, 38304L, 38305L, 38314L, 38317L, 38320L, 38325L),
            fillInBlankDistractors = listOf("elegant", "polished", "dapper", "spotless", "glamorous", "chic", "immaculate", "sleek", "pristine", "dignified", "flawless", "stylish", "dashing", "neat", "manicured")),

        WordEntity(id = 38308, setId = 383, languagePair = "en-ru", rarity = "EPIC",
            original = "dapper", transliteration = "[ˈdæpər]", translation = "щеголеватый",
            definition = "Neat and stylish in dress, said of a man.",
            definitionNative = "Костюм с иголочки, платочек в кармане, туфли блестят — мужчина хоть куда.",
            example = "Grandpa looked dapper in his bow tie, new hat and shiny shoes.",
            exampleNative = "Дедушка выглядел dapper в галстуке-бабочке, новой шляпе и блестящих ботинках.",
            pos = "adjective", semanticGroup = "looks_neatness",
            quizConflicts = listOf(38303L, 38310L, 38318L, 38319L, 38321L, 38324L),
            fillInBlankDistractors = listOf("scruffy", "shabby", "disheveled", "sloppy", "tattered", "unkempt", "ragged", "untidy", "filthy", "barefoot", "grubby", "threadbare", "muddy", "frayed", "lifeless")),

        WordEntity(id = 38309, setId = 383, languagePair = "en-ru", rarity = "EPIC",
            original = "curvaceous", transliteration = "[kərˈveɪʃəs]", translation = "фигуристая",
            definition = "Having full hips and bust and a narrow waist, said of a woman.",
            definitionNative = "О женщине: пышные бёдра и грудь, узкая талия — силуэт как гитара.",
            example = "The marble goddess is curvaceous, with wide hips and a narrow waist.",
            exampleNative = "Мраморная богиня curvaceous: широкие бёдра и узкая талия.",
            pos = "adjective", semanticGroup = "looks_build",
            quizConflicts = listOf(38302L, 38310L, 38312L, 38313L, 38318L, 38324L),
            fillInBlankDistractors = listOf("lanky", "scrawny", "bony", "gaunt", "gangly", "emaciated", "skinny", "lean", "wizened", "angular", "wiry", "bearded", "boyish", "shapeless", "skeletal")),

        WordEntity(id = 38310, setId = 383, languagePair = "en-ru", rarity = "EPIC",
            original = "ravishing", transliteration = "[ˈrævɪʃɪŋ]", translation = "сногсшибательный",
            definition = "So beautiful that people stop and stare.",
            definitionNative = "Красота такая, что все вокруг замолкают и забывают, о чём говорили.",
            example = "She looked so ravishing in her evening gown that guests gasped in admiration.",
            exampleNative = "В вечернем платье она выглядела такой ravishing, что гости ахнули от восхищения.",
            pos = "adjective", semanticGroup = "looks_beauty",
            quizConflicts = listOf(38308L, 38309L, 38312L, 38318L, 38319L, 38324L),
            fillInBlankDistractors = listOf("haggard", "hideous", "gaunt", "shabby", "sloppy", "wan", "weary", "unkempt", "homely", "plain", "clumsy", "sallow", "sickly", "dowdy", "drab")),

        // ── appearance_skull_jaw (5) ──────────────────────────────────────

        WordEntity(id = 38311, setId = 383, languagePair = "en-ru", rarity = "RARE",
            original = "scrawny", transliteration = "[ˈskrɔni]", translation = "тощий, костлявый",
            definition = "Too thin in an ugly, unhealthy way, with bones showing.",
            definitionNative = "Рёбра торчат, ключицы выпирают — так и хочется накормить.",
            example = "The stray cat was so scrawny that we could count its ribs.",
            exampleNative = "Бездомный кот был такой scrawny, что мы могли пересчитать у него рёбра.",
            pos = "adjective", semanticGroup = "looks_build",
            quizConflicts = listOf(38303L, 38304L, 38305L, 38312L, 38315L),
            fillInBlankDistractors = listOf("plump", "chubby", "fluffy", "shaggy", "hefty", "stout", "muscular", "obese", "playful", "greedy", "clever", "timid", "stubborn", "burly", "sturdy")),

        WordEntity(id = 38312, setId = 383, languagePair = "en-ru", rarity = "RARE",
            original = "slender", transliteration = "[ˈslɛndər]", translation = "тонкий, стройный",
            definition = "Thin in a graceful and attractive way.",
            definitionNative = "Худощавый, но смотреть приятно: линии плавные, ничего лишнего.",
            example = "Only her slender fingers could fit into the narrow jar.",
            exampleNative = "Только её slender пальцы могли пролезть в узкую банку.",
            pos = "adjective", semanticGroup = "looks_build",
            quizConflicts = listOf(38303L, 38304L, 38309L, 38310L, 38311L, 38315L),
            fillInBlankDistractors = listOf("plump", "swollen", "chubby", "thick", "muscular", "stout", "hefty", "bulky", "broad", "gigantic", "enormous", "puffy", "stubby", "flabby", "massive")),

        WordEntity(id = 38313, setId = 383, languagePair = "en-ru", rarity = "RARE",
            original = "plump", transliteration = "[plʌmp]", translation = "пухлый",
            definition = "Pleasantly round and soft, with a little extra weight.",
            definitionNative = "Мягкий, кругленький, с ямочками на локтях — как сытый младенец.",
            example = "The baby has plump little arms with soft folds at the wrists.",
            exampleNative = "У малыша plump ручки с мягкими складочками на запястьях.",
            pos = "adjective", semanticGroup = "looks_build",
            quizConflicts = listOf(38301L, 38302L, 38309L, 38315L, 38323L, 38324L),
            fillInBlankDistractors = listOf("skinny", "bony", "muscular", "sinewy", "slim", "slender", "scrawny", "emaciated", "tattooed", "athletic", "hollow", "angular", "brawny", "withered", "gaunt")),

        WordEntity(id = 38314, setId = 383, languagePair = "en-ru", rarity = "EPIC",
            original = "disheveled", transliteration = "[dɪˈʃɛvəld]", translation = "растрёпанный, взлохмаченный",
            definition = "With hair and clothes in a mess, as if you just got out of bed.",
            definitionNative = "Волосы торчат во все стороны, рубашка сбилась — будто только что вскочил с постели.",
            example = "He ran in disheveled, with his hair sticking up and his shirt untucked.",
            exampleNative = "Он вбежал disheveled: волосы торчали, рубашка была не заправлена.",
            pos = "adjective", semanticGroup = "looks_neatness",
            quizConflicts = listOf(38302L, 38304L, 38305L, 38307L, 38325L),
            fillInBlankDistractors = listOf("immaculate", "dapper", "polished", "elegant", "sleek", "spotless", "manicured", "glamorous", "chic", "stylish", "bald", "hairless", "pristine", "dignified", "flawless")),

        WordEntity(id = 38315, setId = 383, languagePair = "en-ru", rarity = "RARE",
            original = "frail", transliteration = "[freɪl]", translation = "немощный, хрупкий",
            definition = "Thin, weak and easily hurt, often because of old age or illness.",
            definitionNative = "Сил почти нет, ветром качает — так говорят об ослабевшем старике.",
            example = "My great-grandmother is too frail to climb the stairs without help.",
            exampleNative = "Моя прабабушка слишком frail, чтобы подниматься по лестнице без помощи.",
            pos = "adjective", semanticGroup = "looks_build",
            quizConflicts = listOf(38305L, 38311L, 38312L, 38313L, 38316L, 38323L),
            fillInBlankDistractors = listOf("sturdy", "robust", "energetic", "athletic", "agile", "muscular", "vigorous", "brawny", "elegant", "witty", "punctual", "generous", "stylish", "nimble", "tactful")),

        // ── appearance_skin_conditions (5) ────────────────────────────────

        WordEntity(id = 38316, setId = 383, languagePair = "en-ru", rarity = "EPIC",
            original = "stooped", transliteration = "[stupt]", translation = "сутулый",
            definition = "With the head and shoulders always bent forward.",
            definitionNative = "Спина колесом, плечи вперёд — будто всю жизнь просидел над книгами.",
            example = "The old watchmaker bent over his table for years and became stooped.",
            exampleNative = "Старый часовщик годами гнулся над столом и стал stooped.",
            pos = "adjective", semanticGroup = "looks_build",
            quizConflicts = listOf(38305L, 38315L, 38317L, 38323L),
            fillInBlankDistractors = listOf("erect", "upright", "statuesque", "lanky", "muscular", "brawny", "petite", "freckled", "glamorous", "toned", "agile", "robust", "tanned", "towering", "gigantic")),

        WordEntity(id = 38317, setId = 383, languagePair = "en-ru", rarity = "EPIC",
            original = "weathered", transliteration = "[ˈwɛðərd]", translation = "обветренный",
            definition = "Rough, lined and brown from years of sun and wind.",
            definitionNative = "О коже, которую годами дубили солнце и морская соль.",
            example = "The old fisherman's weathered face showed forty years of sun and salt.",
            exampleNative = "На weathered лице старого рыбака отпечатались сорок лет солнца и соли.",
            pos = "adjective", semanticGroup = "looks_face",
            quizConflicts = listOf(38303L, 38305L, 38306L, 38307L, 38316L, 38320L, 38325L),
            fillInBlankDistractors = listOf("flawless", "silky", "pristine", "babyish", "polished", "dainty", "powdered", "manicured", "childish", "creamy", "glamorous", "spotless", "cherubic", "exquisite", "pallid")),

        WordEntity(id = 38318, setId = 383, languagePair = "en-ru", rarity = "RARE",
            original = "radiant", transliteration = "[ˈreɪdiənt]", translation = "сияющий",
            definition = "Looking so happy and healthy that your face seems to glow.",
            definitionNative = "Лицо светится от счастья: улыбка до ушей, глаза горят.",
            example = "The bride was radiant with joy as she walked down the aisle.",
            exampleNative = "Невеста шла к алтарю, radiant от радости.",
            pos = "adjective", semanticGroup = "looks_beauty",
            quizConflicts = listOf(38306L, 38308L, 38309L, 38310L, 38324L),
            fillInBlankDistractors = listOf("gloomy", "miserable", "weary", "sullen", "bitter", "exhausted", "hostile", "shabby", "furious", "jealous", "bored", "grim", "frail", "lifeless", "drowsy")),

        WordEntity(id = 38319, setId = 383, languagePair = "en-ru", rarity = "EPIC",
            original = "immaculate", transliteration = "[ɪˈmækjələt]", translation = "безукоризненно опрятный",
            definition = "Perfectly clean and neat, without a single spot or crease.",
            definitionNative = "Ни пятнышка, ни складочки: воротничок белоснежный, ботинки сверкают.",
            example = "The butler was always immaculate, with not a crease or spot on his uniform.",
            exampleNative = "Дворецкий был всегда immaculate: ни складки, ни пятнышка на форме.",
            pos = "adjective", semanticGroup = "looks_neatness",
            quizConflicts = listOf(38308L, 38310L, 38321L),
            fillInBlankDistractors = listOf("stained", "rumpled", "muddy", "shabby", "tattered", "sloppy", "ragged", "unkempt", "frayed", "scruffy", "disheveled", "filthy", "greasy", "dusty", "threadbare")),

        WordEntity(id = 38320, setId = 383, languagePair = "en-ru", rarity = "EPIC",
            original = "rugged", transliteration = "[ˈrʌgəd]", translation = "мужественный, суровый (о внешности)",
            definition = "Strong and handsome in a rough way, said of a man or his face.",
            definitionNative = "Лицо будто вырублено топором, но красивое: таким рисуют ковбоя.",
            example = "His square jaw and scar gave him the rugged look of a cowboy.",
            exampleNative = "Квадратная челюсть и шрам придавали ему rugged вид ковбоя.",
            pos = "adjective", semanticGroup = "looks_face",
            quizConflicts = listOf(38301L, 38302L, 38303L, 38307L, 38317L),
            fillInBlankDistractors = listOf("childish", "timid", "polished", "glamorous", "frail", "elegant", "chic", "manicured", "exquisite", "plump", "graceful", "babyish", "angelic", "dainty", "feminine")),

        // ── appearance_musculoskeletal (5) ────────────────────────────────

        WordEntity(id = 38321, setId = 383, languagePair = "en-ru", rarity = "RARE",
            original = "clean-shaven", transliteration = "[ˌklinˈʃeɪvən]", translation = "гладко выбритый",
            definition = "Said of a man with no beard or mustache because he uses a razor daily.",
            definitionNative = "Ни бороды, ни усов, ни щетины — щёки как у мальчишки.",
            example = "He hates beards and mustaches, so he is always clean-shaven.",
            exampleNative = "Он терпеть не может бороды и усы, поэтому всегда clean-shaven.",
            pos = "adjective", semanticGroup = "looks_face",
            quizConflicts = listOf(38303L, 38304L, 38308L, 38319L, 38324L),
            fillInBlankDistractors = listOf("hairy", "shaggy", "bearded", "unshaven", "stubbly", "bushy", "bristly", "eloquent", "punctual", "nearsighted", "bilingual", "thrifty", "left-handed", "colorblind", "barefoot")),

        WordEntity(id = 38322, setId = 383, languagePair = "en-ru", rarity = "EPIC",
            original = "bloodshot", transliteration = "[ˈblʌdˌʃɑt]", translation = "налитый кровью (о глазах)",
            definition = "Said of eyes: red from tiredness, smoke or crying.",
            definitionNative = "Красные прожилки на белках: так бывает от дыма или бессонной ночи.",
            example = "His eyes were bloodshot after a sleepless night at the computer.",
            exampleNative = "Его глаза были bloodshot после бессонной ночи за компьютером.",
            pos = "adjective", semanticGroup = "looks_face",
            quizConflicts = listOf(38305L, 38306L),
            fillInBlankDistractors = listOf("twinkling", "sparkling", "radiant", "refreshed", "enchanting", "flawless", "exquisite", "freckled", "muscular", "glowing", "jaunty", "stunning", "hazel", "dazzling")),

        WordEntity(id = 38323, setId = 383, languagePair = "en-ru", rarity = "EPIC",
            original = "flabby", transliteration = "[ˈflæbi]", translation = "дряблый",
            definition = "Soft and loose, with fat instead of firm muscle.",
            definitionNative = "Вместо мышц — что-то мягкое и рыхлое: про спорт давно забыли.",
            example = "He stopped working out, and his strong arms became soft and flabby.",
            exampleNative = "Он перестал тренироваться, и его сильные руки стали мягкими и flabby.",
            pos = "adjective", semanticGroup = "looks_build",
            quizConflicts = listOf(38301L, 38302L, 38313L, 38315L, 38316L),
            fillInBlankDistractors = listOf("muscular", "toned", "brawny", "taut", "sturdy", "robust", "chiseled", "wiry", "lean", "stiff", "agile", "bony", "athletic", "firm", "rigid")),

        WordEntity(id = 38324, setId = 383, languagePair = "en-ru", rarity = "RARE",
            original = "youthful", transliteration = "[ˈjuθfəl]", translation = "моложавый",
            definition = "Looking much younger than you really are.",
            definitionNative = "По паспорту шестьдесят, а на вид сорок — никто не верит.",
            example = "My aunt is sixty, but her youthful face makes everyone guess forty.",
            exampleNative = "Моей тёте шестьдесят, но из-за её youthful лица все дают ей сорок.",
            pos = "adjective", semanticGroup = "looks_beauty",
            quizConflicts = listOf(38303L, 38304L, 38306L, 38308L, 38309L, 38310L, 38313L, 38318L, 38321L),
            fillInBlankDistractors = listOf("wrinkled", "haggard", "withered", "weary", "elderly", "aging", "exhausted", "gaunt", "sickly", "sunken", "gloomy", "swollen", "scarred", "toothless", "hideous")),

        WordEntity(id = 38325, setId = 383, languagePair = "en-ru", rarity = "RARE",
            original = "hideous", transliteration = "[ˈhɪdiəs]", translation = "безобразный",
            definition = "So ugly that you want to look away.",
            definitionNative = "Настолько страшный на вид, что хочется зажмуриться или отвернуться.",
            example = "The monster's face was so hideous that the children screamed and hid.",
            exampleNative = "Лицо чудовища было таким hideous, что дети закричали и спрятались.",
            pos = "adjective", semanticGroup = "looks_beauty",
            quizConflicts = listOf(38302L, 38305L, 38307L, 38314L, 38317L),
            fillInBlankDistractors = listOf("gorgeous", "charming", "adorable", "elegant", "graceful", "angelic", "pleasant", "handsome", "delightful", "cute", "attractive", "cheerful", "stylish", "gentle", "youthful")),
    )
}
