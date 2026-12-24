package com.example.kartonki.data

import com.example.kartonki.data.db.entity.WordEntity
import com.example.kartonki.data.db.entity.WordSetEntity

/**
 * English vocabulary — Внешность и тело (L5, носитель / литературный).
 *
 * Set 384: «Внешность и тело» — литературные эпитеты и поэтика.
 *          Архаичные и возвышенные слова, какие встречаются в худ.прозе,
 *          поэзии и старых описаниях персонажей: мина и облик, оттенки
 *          кожи поэтической манерой, силуэты, осанки и «состояния».
 *
 * Чем L5 отличается от L1-L4:
 *   - L1 (380): базовые части лица/тела, причёска, телосложение (A1-A2).
 *   - L2 (381): мимика, типы причёсок, отметины (A2-B1).
 *   - L3 (382): тонкая анатомия, типы фигуры, стиль, кожа (B2-C1).
 *   - L4 (383): зарезервирован — продвинутая лексика B2-C1 без архаики.
 *   - L5 (384): литературные эпитеты — mien, countenance, alabaster,
 *               saturnine, willowy, debonair, hoary, comely и т.п. C2+.
 *
 * Cross-set анти-дубли (проверено grep'ом):
 *   - L1: cheek, chin, forehead, eyebrow, eyelash, blonde, curly, bald,
 *         beard, ponytail, freckle, wrinkle, mole, dimple, sunburn, slim,
 *         plump, skinny, muscular, slender, lips, teeth, palm, ankle, toe.
 *   - L2: bun, braid, fringe, sideburns, stubble, grin, smirk, scowl,
 *         glare, wink, burly, stocky, chubby, scrawny, brawny, whisker,
 *         nape, blush, cleft, gap, tattoo, piercing, crease, birthmark, wart.
 *   - L3: hairline, lobe, eyelid, nostril, brow, collarbone, knuckle,
 *         temple, jaw, biceps, hourglass, athletic, petite, wiry,
 *         curvaceous, freckled, acne, tanned, olive, ruddy, groomed,
 *         dishevelled, polished, scruffy, dapper.
 *   - В L5 повтора нет (grep по `original` чистый по всем 25).
 *   - ALL_EXCLUSIVE (achievement words) — пересечений нет.
 *
 * Распределение редкости: 18 LEGENDARY + 7 EPIC — два смежных уровня C1/C2+.
 *
 * SemanticGroups (5 × 5):
 *   appearance_literary_face       — mien, countenance, visage, aquiline, hawk-nosed
 *   appearance_literary_skin       — alabaster, sallow, hoary, wan, swarthy
 *   appearance_literary_figure     — statuesque, willowy, lissome, voluptuous, gangly
 *   appearance_literary_demeanour  — saturnine, jaunty, demure, debonair, raffish
 *   appearance_literary_state      — comely, ravishing, gaunt, haggard, callow
 *
 * Word IDs: setId × 100 + position (38401..38425).
 *
 * isFillInBlankSafe / fillInBlankExclusions — не задаём, defaults
 * сработают, FILL_IN_BLANK pipeline зальёт сам.
 */
object WordDataEnglishAppearanceL5 {

    val sets: List<WordSetEntity> = listOf(
        WordSetEntity(
            id = 384,
            languagePair = "en-ru",
            orderIndex = 384,
            name = "Внешность и тело",
            description = "Литературные эпитеты и поэтика внешности",
            topic = "Внешность и тело",
            level = 5,
        ),
    )

    val words: List<WordEntity> = listOf(

        // ╔══════════════════════════════════════════════════════════════════╗
        // ║ Set 384 — Внешность и тело: литературное (L5, EPIC+LEGENDARY)   ║
        // ╚══════════════════════════════════════════════════════════════════╝

        // ── appearance_literary_face (5) ──────────────────────────────────

        WordEntity(id = 38401, setId = 384, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "mien",
            transliteration = "[miːn]",
            translation = "облик, манера держаться",
            definition = "The way a person looks and carries themselves, which hints at their character.",
            definitionNative = "То, как человек выглядит и ведёт себя, — по этому угадывают его нрав.",
            example = "With her head held high and her calm, stately mien, she looked like a queen.",
            exampleNative = "С высоко поднятой головой и спокойным, величавым mien она походила на королеву.",
            pos = "noun", semanticGroup = "appearance_literary_face", fillInBlankExclusions = listOf(38402L, 38403L),
            fillInBlankDistractors = listOf("freckle", "dimple", "eyelash", "wrinkle", "nostril", "eyelid", "earlobe", "scar", "elbow", "ankle", "thumb", "wig", "haircut", "earring", "sneeze", "pimple", "ponytail"),
            quizConflicts = listOf(38402L, 38403L)),

        WordEntity(id = 38402, setId = 384, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "countenance",
            transliteration = "[ˈkaʊntənəns]",
            translation = "лик, выражение лица",
            definition = "A person's face — especially as it shows feeling or character.",
            definitionNative = "Всё, что видно от лба до подбородка, особенно когда там отражаются чувства.",
            example = "Her countenance brightened, and her eyes shone, when she saw her son at the door.",
            exampleNative = "Её countenance просветлело, а глаза засияли, когда она увидела в дверях сына.",
            pos = "noun", semanticGroup = "appearance_literary_face", fillInBlankExclusions = listOf(38401L, 38403L),
            fillInBlankDistractors = listOf("gait", "stature", "wrinkle", "chin", "freckle", "stride", "scar", "elbow", "shoulder", "wrist", "ponytail", "backbone", "ankle", "neck", "height", "waist", "knee"),
            quizConflicts = listOf(38401L, 38403L)),

        WordEntity(id = 38403, setId = 384, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "visage",
            transliteration = "[ˈvɪzɪdʒ]",
            translation = "лик (поэт.)",
            definition = "A person's face, in the language of poems and old novels.",
            definitionNative = "Глаза, нос, рот и всё остальное вместе — если говорить торжественно, как в балладе.",
            example = "A gloomy portrait shows the king's stern visage, with cold eyes and a grey beard.",
            exampleNative = "На мрачном портрете — суровый visage короля с холодными глазами и седой бородой.",
            pos = "noun", semanticGroup = "appearance_literary_face", fillInBlankExclusions = listOf(38401L, 38402L),
            fillInBlankDistractors = listOf("gait", "shoulder", "elbow", "fist", "wrist", "spine", "waist", "footstep", "voice", "knee", "thumb", "ankle", "palace", "throne", "crown", "sword", "armour", "castle"),
            quizConflicts = listOf(38401L, 38402L)),

        WordEntity(id = 38404, setId = 384, languagePair = "en-ru", rarity = "EPIC",
            original = "aquiline",
            transliteration = "[ˈækwəˌlaɪn]",
            translation = "орлиный (о носе)",
            definition = "Curved like an eagle's beak — said about a sharp noble nose.",
            definitionNative = "С заметной горбинкой, изогнутый, как клюв крупной хищной птицы.",
            example = "The emperor's aquiline nose, curved like a beak, stands out on every old coin.",
            exampleNative = "На каждой старой монете выделяется aquiline нос императора, изогнутый, как клюв.",
            pos = "adjective", semanticGroup = "appearance_literary_face", fillInBlankExclusions = listOf(38405L, 38409L, 38411L, 38412L, 38413L, 38414L, 38415L, 38416L, 38417L, 38418L, 38419L, 38420L, 38421L, 38422L, 38423L, 38424L, 38425L),
            fillInBlankDistractors = listOf("flat", "snub", "stubby", "turned-up", "squashed", "straight", "tiny", "blond", "bearded", "barefoot", "curly", "bald", "toothless", "left-handed", "short-sighted", "broad-shouldered", "clean-shaven"),
            quizConflicts = listOf(38405L)),

        WordEntity(id = 38405, setId = 384, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "hawk-nosed",
            transliteration = "[ˈhɔːkˌnoʊzd]",
            translation = "с ястребиным носом",
            definition = "With a profile like a bird of prey — sharp and curved, almost a beak.",
            definitionNative = "С профилем хищной птицы — будто посреди лица крупный загнутый клюв.",
            example = "In profile, the hawk-nosed old man looked just like a bird of prey.",
            exampleNative = "В профиль hawk-nosed старик был точь-в-точь похож на хищную птицу.",
            pos = "adjective", semanticGroup = "appearance_literary_face", fillInBlankExclusions = listOf(38404L, 38407L, 38408L, 38409L, 38410L, 38411L, 38412L, 38413L, 38415L, 38416L, 38417L, 38419L, 38420L, 38421L, 38423L, 38424L, 38425L),
            fillInBlankDistractors = listOf("snub-nosed", "round-faced", "baby-faced", "moon-faced", "chubby", "plump", "dimpled", "freckled", "rosy", "curly-haired", "red-cheeked", "double-chinned", "pot-bellied", "stout", "stocky"),
            quizConflicts = listOf(38404L)),

        // ── appearance_literary_skin (5) ──────────────────────────────────

        WordEntity(id = 38406, setId = 384, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "alabaster",
            transliteration = "[ˈæləˌbæstər]",
            translation = "алебастровый (о коже)",
            definition = "Smooth and very pale — like fine white stone polished to shine.",
            definitionNative = "Гладкий и очень бледный — как отполированный белый камень.",
            example = "The pianist's alabaster hands looked like white marble against the black keys.",
            exampleNative = "На фоне чёрных клавиш alabaster руки пианиста выглядели как белый мрамор.",
            pos = "adjective", semanticGroup = "appearance_literary_skin", fillInBlankExclusions = listOf(38407L, 38408L, 38409L, 38410L, 38411L, 38412L, 38414L, 38421L, 38422L, 38423L),
            fillInBlankDistractors = listOf("swarthy", "tanned", "sunburnt", "ruddy", "bronzed", "olive", "rosy", "dark", "blotchy", "hairy", "reddish", "golden", "crimson", "scarlet", "tattooed", "grubby", "muddy", "dirty"),
            quizConflicts = listOf(38408L, 38409L, 38407L)),

        WordEntity(id = 38407, setId = 384, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "sallow",
            transliteration = "[ˈsæloʊ]",
            translation = "землистый, желтоватый",
            definition = "Of skin — having an unhealthy dull tone with a tinge of yellow.",
            definitionNative = "О коже — с нездоровым тусклым оттенком, отдающим в охру.",
            example = "Months of illness had left his skin sallow, with a dull yellow tinge.",
            exampleNative = "После нескольких месяцев болезни его кожа стала sallow, с тусклым жёлтым оттенком.",
            pos = "adjective", semanticGroup = "appearance_literary_skin", fillInBlankExclusions = listOf(38406L, 38408L, 38409L, 38410L, 38423L, 38424L),
            fillInBlankDistractors = listOf("ruddy", "rosy", "tanned", "sunburnt", "glowing", "alabaster", "bronzed", "radiant", "flushed", "sun-kissed", "pink", "milky", "snow-white", "peachy", "bluish", "purple", "crimson", "scarlet", "jet-black"),
            quizConflicts = listOf(38424L, 38409L, 38406L, 38423L)),

        WordEntity(id = 38408, setId = 384, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "hoary",
            transliteration = "[ˈhɔːri]",
            translation = "седой, убелённый сединами",
            definition = "Grey or white from age — said of hair, beard or an old person.",
            definitionNative = "Посеребрённый прожитыми годами — о волосах, бороде или старце.",
            example = "With his hoary beard, white as snow, my grandfather looked like Father Christmas.",
            exampleNative = "Со своей hoary бородой, белой как снег, мой дедушка был похож на Деда Мороза.",
            pos = "adjective", semanticGroup = "appearance_literary_skin", fillInBlankExclusions = listOf(38405L, 38407L, 38409L, 38410L, 38411L, 38412L, 38413L, 38415L, 38416L, 38417L, 38419L, 38420L, 38421L, 38423L, 38424L, 38425L),
            fillInBlankDistractors = listOf("ginger", "auburn", "jet-black", "chestnut", "blond", "reddish", "brown", "golden", "coal-black", "sandy", "copper", "fiery", "dark", "youthful", "crimson", "swarthy"),
            quizConflicts = listOf(38409L, 38406L)),

        WordEntity(id = 38409, setId = 384, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "wan",
            transliteration = "[wɒn]",
            translation = "бледный, изнурённый",
            definition = "Pale and tired-looking — as if from illness or long sorrow.",
            definitionNative = "Без кровинки в лице и усталый — будто после болезни или горя.",
            example = "Still weak after the operation, she managed only a wan smile.",
            exampleNative = "Ещё слабая после операции, она сумела выдавить лишь wan улыбку.",
            pos = "adjective", semanticGroup = "appearance_literary_skin", fillInBlankExclusions = listOf(38407L, 38408L, 38410L, 38416L, 38417L, 38418L, 38419L, 38420L, 38421L, 38422L, 38423L, 38424L, 38425L),
            fillInBlankDistractors = listOf("broad", "beaming", "radiant", "dazzling", "jaunty", "mischievous", "cheeky", "triumphant", "hearty", "jubilant", "joyful", "gleeful", "playful", "sunny", "smug", "cocky", "wicked", "ravishing"),
            quizConflicts = listOf(38406L, 38407L, 38408L, 38423L, 38424L)),

        WordEntity(id = 38410, setId = 384, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "swarthy",
            transliteration = "[ˈswɔːrði]",
            translation = "смуглый",
            definition = "Having a naturally dark complexion, such as brown or olive.",
            definitionNative = "С тёмным от природы тоном кожи — коричневым или оливковым.",
            example = "In the film, the swarthy hero has dark eyes, olive skin and black curls.",
            exampleNative = "В фильме у swarthy героя тёмные глаза, оливковая кожа и чёрные кудри.",
            pos = "adjective", semanticGroup = "appearance_literary_skin", fillInBlankExclusions = listOf(38405L, 38407L, 38408L, 38409L, 38411L, 38412L, 38413L, 38415L, 38416L, 38417L, 38419L, 38420L, 38421L, 38423L, 38424L, 38425L),
            fillInBlankDistractors = listOf("pale", "fair", "pallid", "ashen", "alabaster", "pasty", "fair-skinned", "light-skinned", "blond", "fair-haired", "red-haired", "white-haired", "ginger", "bald", "hairless", "blue-eyed", "milky")),

        // ── appearance_literary_figure (5) ────────────────────────────────

        WordEntity(id = 38411, setId = 384, languagePair = "en-ru", rarity = "EPIC",
            original = "statuesque",
            transliteration = "[ˌstætʃuˈɛsk]",
            translation = "статный, величественный",
            definition = "Tall and strikingly graceful — like a fine sculpture come alive.",
            definitionNative = "Высокий и поразительно изящный — будто ожившая скульптура.",
            example = "Tall and statuesque, the actress stood out like a marble goddess among the crowd.",
            exampleNative = "Высокая и statuesque, актриса выделялась в толпе, словно мраморная богиня.",
            pos = "adjective", semanticGroup = "appearance_literary_figure", fillInBlankExclusions = listOf(38407L, 38408L, 38409L, 38410L, 38412L, 38413L, 38414L, 38415L, 38416L, 38417L, 38418L, 38419L, 38420L, 38421L, 38422L, 38423L, 38424L, 38425L),
            fillInBlankDistractors = listOf("gangly", "petite", "stocky", "stooped", "hunched", "dumpy", "squat", "scrawny", "clumsy", "awkward", "puny", "short", "tiny", "round-shouldered", "shabby", "scruffy", "dishevelled"),
            quizConflicts = listOf(38412L, 38413L, 38414L, 38415L, 38419L, 38421L, 38422L)),

        WordEntity(id = 38412, setId = 384, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "willowy",
            transliteration = "[ˈwɪloʊi]",
            translation = "тонкий и гибкий, как ива",
            definition = "Tall, slim and gracefully bending — like a young tree in the wind.",
            definitionNative = "Высокий, стройный и плавный — словно молодое деревце на ветру.",
            example = "On stage, the willowy dancer swayed like a slender young tree in the wind.",
            exampleNative = "На сцене willowy танцовщица покачивалась, словно стройное молодое деревце на ветру.",
            pos = "adjective", semanticGroup = "appearance_literary_figure", fillInBlankExclusions = listOf(38407L, 38408L, 38409L, 38410L, 38411L, 38413L, 38414L, 38415L, 38416L, 38417L, 38418L, 38419L, 38420L, 38421L, 38422L, 38423L, 38424L, 38425L),
            fillInBlankDistractors = listOf("stocky", "burly", "stout", "plump", "squat", "dumpy", "thickset", "brawny", "hefty", "chubby", "muscular", "beefy", "bulky", "portly", "stubby", "stiff", "clumsy", "broad-shouldered"),
            quizConflicts = listOf(38411L, 38423L, 38413L, 38415L)),

        WordEntity(id = 38413, setId = 384, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "lissome",
            transliteration = "[ˈlɪsəm]",
            translation = "гибкий, грациозный",
            definition = "Moving in a soft easy way — light on the feet, supple and smooth.",
            definitionNative = "Двигающийся мягко и плавно, без всякой угловатости.",
            example = "The gymnast, lissome as a cat, bent backwards until her hands touched the floor.",
            exampleNative = "Гимнастка, lissome, как кошка, прогибалась назад, пока её руки не коснулись пола.",
            pos = "adjective", semanticGroup = "appearance_literary_figure", fillInBlankExclusions = listOf(38407L, 38408L, 38409L, 38410L, 38411L, 38412L, 38414L, 38415L, 38416L, 38417L, 38418L, 38419L, 38420L, 38421L, 38422L, 38423L, 38424L, 38425L),
            quizConflicts = listOf(38417L, 38411L, 38412L),
            fillInBlankDistractors = listOf("stiff", "clumsy", "rigid", "awkward", "ungainly", "lumbering", "stocky", "burly", "bulky", "portly", "stout", "heavyset", "hulking", "wooden", "creaky", "inflexible")),

        WordEntity(id = 38414, setId = 384, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "voluptuous",
            transliteration = "[vəˈlʌptʃuəs]",
            translation = "пышный, пышнотелый",
            definition = "With soft, full, rounded curves — like women in old oil paintings.",
            definitionNative = "Полный и мягкий в очертаниях — как красавицы на старинных полотнах.",
            example = "Rubens painted voluptuous women with soft, full, rounded figures.",
            exampleNative = "Рубенс писал voluptuous женщин с мягкими, полными, округлыми фигурами.",
            pos = "adjective", semanticGroup = "appearance_literary_figure", fillInBlankExclusions = listOf(38406L, 38407L, 38408L, 38409L, 38410L, 38411L, 38412L, 38413L, 38415L, 38416L, 38417L, 38418L, 38420L, 38421L, 38422L, 38423L, 38424L),
            fillInBlankDistractors = listOf("skinny", "gaunt", "bony", "scrawny", "gangly", "slender", "lean", "skeletal", "slim", "lanky", "wiry", "haggard", "emaciated", "underweight", "angular", "spindly", "withered"),
            quizConflicts = listOf(38411L, 38421L, 38422L)),

        WordEntity(id = 38415, setId = 384, languagePair = "en-ru", rarity = "EPIC",
            original = "gangly",
            transliteration = "[ˈɡæŋɡli]",
            translation = "долговязый, нескладный",
            definition = "Tall and thin in an awkward way — as if the limbs are too long.",
            definitionNative = "Высокий, худой и неуклюжий — будто руки и ноги ему слишком длинны.",
            example = "At thirteen he was a gangly boy, all long arms and legs.",
            exampleNative = "В тринадцать лет он был gangly мальчиком — сплошные длинные руки и ноги.",
            pos = "adjective", semanticGroup = "appearance_literary_figure", fillInBlankExclusions = listOf(38405L, 38407L, 38408L, 38409L, 38410L, 38411L, 38412L, 38413L, 38414L, 38416L, 38417L, 38419L, 38420L, 38421L, 38423L, 38424L, 38425L),
            fillInBlankDistractors = listOf("stocky", "chubby", "plump", "stout", "squat", "burly", "thickset", "dumpy", "tubby", "podgy", "pudgy", "beefy", "stubby", "short", "hefty", "portly", "muscular"),
            quizConflicts = listOf(38411L, 38412L, 38423L)),

        // ── appearance_literary_demeanour (5) ─────────────────────────────

        WordEntity(id = 38416, setId = 384, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "saturnine",
            transliteration = "[ˈsætərˌnaɪn]",
            translation = "мрачный, угрюмый",
            definition = "Looking gloomy and dark in mood — as if shadowed from within.",
            definitionNative = "С тяжёлым сумеречным видом — будто тень лежит на душе.",
            example = "Our saturnine caretaker never smiled and scowled at every child who passed.",
            exampleNative = "Наш saturnine сторож никогда не улыбался и хмурился при виде каждого ребёнка, проходившего мимо.",
            pos = "adjective", semanticGroup = "appearance_literary_demeanour", fillInBlankExclusions = listOf(38405L, 38407L, 38408L, 38409L, 38410L, 38411L, 38412L, 38413L, 38415L, 38417L, 38418L, 38419L, 38420L, 38421L, 38423L, 38424L, 38425L),
            fillInBlankDistractors = listOf("cheerful", "jolly", "jovial", "merry", "jaunty", "sunny", "good-natured", "bubbly", "friendly", "beaming", "kindly", "upbeat", "smiley", "easygoing", "warm-hearted", "giggling", "hospitable", "radiant")),

        WordEntity(id = 38417, setId = 384, languagePair = "en-ru", rarity = "EPIC",
            original = "jaunty",
            transliteration = "[ˈdʒɔːnti]",
            translation = "бойкий, лихой",
            definition = "Looking cheerful and self-assured — moving with a light playful step.",
            definitionNative = "С весёлым и уверенным видом — как у того, кто идёт и насвистывает.",
            example = "In high spirits after the good news, he strolled along with a jaunty step, whistling.",
            exampleNative = "В приподнятом настроении после хороших новостей он прогуливался jaunty шагом, насвистывая.",
            pos = "adjective", semanticGroup = "appearance_literary_demeanour", fillInBlankExclusions = listOf(38416L, 38418L, 38419L, 38420L),
            fillInBlankDistractors = listOf("weary", "sluggish", "gloomy", "mournful", "solemn", "sombre", "saturnine", "heavy", "limping", "shaky", "feeble", "dragging", "timid", "hesitant", "painful", "stiff", "leaden", "faltering"),
            quizConflicts = listOf(38419L, 38420L, 38413L)),

        WordEntity(id = 38418, setId = 384, languagePair = "en-ru", rarity = "EPIC",
            original = "demure",
            transliteration = "[dɪˈmjʊər]",
            translation = "скромный, сдержанный",
            definition = "Quiet and modest in manner — said about a young woman in old books.",
            definitionNative = "Тихий и застенчивый, без вызова и кокетства — чаще о девушках из старых романов.",
            example = "In the novel, the demure heroine speaks softly, lowers her eyes and never boasts.",
            exampleNative = "В романе demure героиня говорит тихо, опускает глаза и никогда не хвастается.",
            pos = "adjective", semanticGroup = "appearance_literary_demeanour", fillInBlankExclusions = listOf(38416L, 38417L, 38419L, 38420L, 38425L),
            fillInBlankDistractors = listOf("boastful", "brash", "cheeky", "bold", "raffish", "flamboyant", "outspoken", "loud", "rowdy", "rude", "boisterous", "arrogant", "bossy", "noisy", "aggressive", "conceited", "insolent", "defiant"),
            quizConflicts = listOf(38421L)),

        WordEntity(id = 38419, setId = 384, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "debonair",
            transliteration = "[ˌdɛbəˈnɛər]",
            translation = "галантный, обходительный",
            definition = "Polished and charming in a confident, well-bred way — said of men.",
            definitionNative = "Элегантный, обаятельный и уверенный в себе — как герой старого кино.",
            example = "In his dinner jacket the hero looked debonair: elegant, charming and sure of himself.",
            exampleNative = "В смокинге герой выглядел debonair: элегантным, обаятельным и уверенным в себе.",
            pos = "adjective", semanticGroup = "appearance_literary_demeanour", fillInBlankExclusions = listOf(38405L, 38407L, 38408L, 38409L, 38410L, 38411L, 38412L, 38413L, 38415L, 38416L, 38417L, 38418L, 38420L, 38421L, 38423L, 38424L, 38425L),
            fillInBlankDistractors = listOf("scruffy", "uncouth", "boorish", "gruff", "saturnine", "callow", "haggard", "clumsy", "rude", "shabby", "awkward", "sullen", "grumpy", "dishevelled", "unkempt", "bad-tempered", "ill-mannered", "surly"),
            quizConflicts = listOf(38417L, 38411L, 38420L, 38421L)),

        WordEntity(id = 38420, setId = 384, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "raffish",
            transliteration = "[ˈræfɪʃ]",
            translation = "бесшабашный, с небрежным шармом",
            definition = "Looking a bit rough yet charming — slightly wild but stylish.",
            definitionNative = "Слегка потрёпанный, но обаятельный — немного дикий, но стильный.",
            example = "With his unshaven chin and loud silk scarf, he had the raffish charm of a gambler.",
            exampleNative = "С небритым подбородком и кричащим шёлковым шарфом он обладал raffish обаянием азартного игрока.",
            pos = "adjective", semanticGroup = "appearance_literary_demeanour", fillInBlankExclusions = listOf(38409L, 38416L, 38417L, 38418L, 38419L, 38423L, 38424L, 38425L),
            fillInBlankDistractors = listOf("demure", "prim", "prudish", "saintly", "bashful", "stately", "solemn", "childlike", "modest", "innocent", "angelic", "motherly", "priestly", "scholarly", "timid", "wholesome", "regal", "shy"),
            quizConflicts = listOf(38417L, 38419L)),

        // ── appearance_literary_state (5) ─────────────────────────────────

        WordEntity(id = 38421, setId = 384, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "comely",
            transliteration = "[ˈkʌmli]",
            translation = "пригожий, миловидный",
            definition = "Pleasant to look at in a calm, wholesome way — used in old prose.",
            definitionNative = "Приятной наружности, без броской красоты — так говорят в старых сказках.",
            example = "Everyone admired the comely young bride for her sweet face and gentle eyes.",
            exampleNative = "Все любовались comely юной невестой, её приятным лицом и ласковыми глазами.",
            pos = "adjective", semanticGroup = "appearance_literary_state", fillInBlankExclusions = listOf(38405L, 38407L, 38408L, 38409L, 38410L, 38411L, 38412L, 38413L, 38414L, 38415L, 38416L, 38417L, 38418L, 38419L, 38420L, 38422L, 38423L, 38424L, 38425L),
            quizConflicts = listOf(38411L, 38414L, 38418L, 38419L, 38422L),
            fillInBlankDistractors = listOf("hideous", "saturnine", "wrinkled", "scowling", "ghastly", "grotesque", "monstrous", "repulsive", "sinister", "grim", "surly", "menacing", "bearded", "ghostly", "frightful")),

        WordEntity(id = 38422, setId = 384, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "ravishing",
            transliteration = "[ˈrævɪʃɪŋ]",
            translation = "сногсшибательный",
            definition = "So lovely in looks that it almost takes the breath away.",
            definitionNative = "Настолько прекрасный внешне, что от вида захватывает дух.",
            example = "In her emerald gown she looked so ravishing that the whole room gasped in admiration.",
            exampleNative = "В изумрудном платье она выглядела такой ravishing, что весь зал ахнул от восхищения.",
            pos = "adjective", semanticGroup = "appearance_literary_state", fillInBlankExclusions = listOf(38407L, 38408L, 38409L, 38410L, 38411L, 38412L, 38413L, 38414L, 38415L, 38416L, 38417L, 38418L, 38420L, 38421L, 38423L, 38424L, 38425L),
            fillInBlankDistractors = listOf("plain", "haggard", "wan", "gaunt", "dowdy", "frumpy", "scruffy", "hideous", "shabby", "dull", "drab", "ordinary", "sickly", "unkempt", "pale", "tired", "weary", "messy"),
            quizConflicts = listOf(38411L, 38421L, 38414L)),

        WordEntity(id = 38423, setId = 384, languagePair = "en-ru", rarity = "EPIC",
            original = "gaunt",
            transliteration = "[ɡɔːnt]",
            translation = "измождённый, исхудалый",
            definition = "Very thin and bony — usually from hunger, hardship or long illness.",
            definitionNative = "Очень худой и костлявый — от голода, тягот или долгой болезни.",
            example = "After weeks without food, the rescued sailor was gaunt, with sunken cheeks.",
            exampleNative = "После нескольких недель без еды спасённый моряк был gaunt, со впалыми щеками.",
            pos = "adjective", semanticGroup = "appearance_literary_state", fillInBlankExclusions = listOf(38405L, 38407L, 38408L, 38409L, 38410L, 38411L, 38412L, 38413L, 38414L, 38415L, 38416L, 38417L, 38418L, 38419L, 38420L, 38421L, 38422L, 38424L, 38425L),
            fillInBlankDistractors = listOf("plump", "chubby", "stout", "muscular", "burly", "stocky", "portly", "rosy", "podgy", "tubby", "ruddy", "brawny", "overweight", "sturdy", "hefty", "well-fed", "beefy"),
            quizConflicts = listOf(38407L, 38409L, 38412L, 38415L, 38424L)),

        WordEntity(id = 38424, setId = 384, languagePair = "en-ru", rarity = "EPIC",
            original = "haggard",
            transliteration = "[ˈhæɡərd]",
            translation = "измученный, осунувшийся",
            definition = "Looking tired and worn out — with hollow cheeks and dark circles under the eyes.",
            definitionNative = "Усталый и измотанный на вид — со впалыми щеками и тёмными кругами под глазами.",
            example = "Three sleepless nights with a sick baby left her looking pale and haggard.",
            exampleNative = "После трёх бессонных ночей с больным малышом она выглядела бледной и haggard.",
            pos = "adjective", semanticGroup = "appearance_literary_state", fillInBlankExclusions = listOf(38407L, 38409L, 38416L, 38421L, 38422L, 38423L, 38425L),
            fillInBlankDistractors = listOf("radiant", "refreshed", "youthful", "ravishing", "jaunty", "glowing", "debonair", "fresh", "rosy", "lively", "energetic", "sprightly", "cheerful", "rested", "tanned", "plump", "carefree", "perky"),
            quizConflicts = listOf(38409L, 38423L, 38407L)),

        WordEntity(id = 38425, setId = 384, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "callow",
            transliteration = "[ˈkæloʊ]",
            translation = "юный и неопытный, зелёный",
            definition = "Young and lacking experience — still soft and not yet seasoned.",
            definitionNative = "Совсем молодой и наивный — ещё не закалённый жизнью.",
            example = "He was a callow youth of eighteen who knew nothing about life.",
            exampleNative = "Он был callow парнем восемнадцати лет, который ничего не знал о жизни.",
            pos = "adjective", semanticGroup = "appearance_literary_state", fillInBlankExclusions = listOf(38405L, 38407L, 38408L, 38409L, 38410L, 38411L, 38412L, 38413L, 38415L, 38416L, 38417L, 38419L, 38420L, 38421L, 38422L, 38423L, 38424L),
            fillInBlankDistractors = listOf("worldly", "seasoned", "mature", "hoary", "wise", "streetwise", "shrewd", "veteran", "middle-aged", "grey-haired", "retired", "battle-hardened", "well-travelled", "sophisticated", "savvy", "wizened")),
    )
}
