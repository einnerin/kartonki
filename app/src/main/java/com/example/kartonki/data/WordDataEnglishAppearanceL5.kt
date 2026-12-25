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
            description = "Книжные слова о внешности и манерах: лик, орлиный нос, смуглая кожа, стать",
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
            original = "mien", transliteration = "[min]", translation = "облик, манера держаться",
            definition = "A person's look and bearing, which hint at their mood or character.",
            definitionNative = "Общее впечатление от человека: осанка, взгляд, повадка — по нему угадывают нрав.",
            example = "With her head high and her calm, stately mien, she looked like a queen.",
            exampleNative = "С высоко поднятой головой и спокойным, величавым mien она походила на королеву.",
            pos = "noun", semanticGroup = "looks_bearing",
            quizConflicts = listOf(38402L, 38423L),
            fillInBlankDistractors = listOf("ailment", "torrent", "sediment", "seedling", "bribery", "cavity", "tenure", "skirmish", "loophole", "nostril", "eyelash", "vandal", "dowry", "tributary", "antidote")),

        WordEntity(id = 38402, setId = 384, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "countenance", transliteration = "[ˈkaʊntənəns]", translation = "лик, выражение лица",
            definition = "A person's face, especially the look that shows feelings or character.",
            definitionNative = "Всё, что видно от лба до подбородка, особенно когда там отражаются чувства.",
            example = "Her countenance brightened and her eyes shone when she saw her son arrive.",
            exampleNative = "Её countenance просветлел, а глаза засияли, когда она увидела, что приехал сын.",
            pos = "noun", semanticGroup = "looks_face",
            quizConflicts = listOf(38401L, 38424L),
            fillInBlankDistractors = listOf("ailment", "dowry", "cartilage", "trachea", "tenure", "affidavit", "gallbladder", "allotment", "sabbatical", "rebate", "consultancy", "kidney", "spleen", "vertebra", "alibi")),

        WordEntity(id = 38403, setId = 384, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "aquiline", transliteration = "[ˈækwəˌlaɪn]", translation = "орлиный (о носе)",
            definition = "Thin and curved like an eagle's beak.",
            definitionNative = "С заметной горбинкой, изогнутый, как клюв крупной хищной птицы.",
            example = "The emperor's aquiline nose, curved like a beak, stands out on every old coin.",
            exampleNative = "На каждой старой монете выделяется aquiline нос императора, изогнутый, как клюв.",
            pos = "adjective", semanticGroup = "looks_face",
            fillInBlankDistractors = listOf("snub", "stubby", "deciduous", "sedentary", "conscientious", "verbose", "biennial", "remorseful", "parsimonious", "volatile", "seismic", "bipartisan", "illiterate", "diligent", "voracious")),

        WordEntity(id = 38404, setId = 384, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "alabaster", transliteration = "[ˈæləˌbæstər]", translation = "алебастровый (о коже)",
            definition = "Of skin: smooth and very pale, like fine polished white stone.",
            definitionNative = "Гладкий и очень бледный — как отполированный белый камень.",
            example = "The pianist's alabaster hands looked like white marble against the black keys.",
            exampleNative = "На фоне чёрных клавиш alabaster руки пианиста выглядели как белый мрамор.",
            pos = "adjective", semanticGroup = "looks_skin",
            quizConflicts = listOf(38406L, 38407L, 38413L, 38419L, 38420L, 38422L),
            fillInBlankDistractors = listOf("swarthy", "ruddy", "hirsute", "jaundiced", "maroon", "colloquial", "venomous", "seismic", "hypothetical", "posthumous", "loquacious", "sunburned", "grimy", "charred", "sooty")),

        WordEntity(id = 38405, setId = 384, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "sallow", transliteration = "[ˈsæloʊ]", translation = "землистый, желтоватый",
            definition = "Of skin: dull and slightly yellow, as if the person is not well.",
            definitionNative = "О цвете лица: тусклый, нездоровый, как старый воск.",
            example = "Months of illness had left his skin sallow, with a dull yellow tinge.",
            exampleNative = "За месяцы болезни его кожа стала sallow, с тусклым жёлтым оттенком.",
            pos = "adjective", semanticGroup = "looks_skin",
            quizConflicts = listOf(38407L, 38408L, 38421L, 38422L, 38425L),
            fillInBlankDistractors = listOf("ruddy", "maroon", "incandescent", "magnanimous", "succulent", "melodious", "opulent", "voracious", "sarcastic", "ravishing", "immaculate", "crimson", "scarlet", "radiant", "flawless")),

        // ── appearance_literary_skin (5) ──────────────────────────────────

        WordEntity(id = 38406, setId = 384, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "hoary", transliteration = "[ˈhɔri]", translation = "седой, убелённый сединами",
            definition = "Of hair or a beard: white or gray with old age.",
            definitionNative = "Посеребрённый прожитыми годами — о волосах, бороде или старце.",
            example = "With his hoary beard, white as snow, my grandfather looked like Santa Claus.",
            exampleNative = "С hoary бородой, белой как снег, мой дедушка был похож на Санта-Клауса.",
            pos = "adjective", semanticGroup = "looks_hair",
            quizConflicts = listOf(38404L, 38415L, 38425L),
            fillInBlankDistractors = listOf("ruddy", "maroon", "swarthy", "mottled", "juvenile", "melodious", "seismic", "venomous", "hypocritical", "fiscal", "bipartisan", "auburn", "russet", "charred", "jet-black")),

        WordEntity(id = 38407, setId = 384, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "wan", transliteration = "[wɑn]", translation = "бледный, изнурённый",
            definition = "Pale and weak, as if from illness or deep sadness.",
            definitionNative = "Без кровинки в лице и усталый — будто после болезни или горя.",
            example = "Still weak after surgery, she managed only a wan smile.",
            exampleNative = "Всё ещё слабая после операции, она смогла выдавить лишь wan улыбку.",
            pos = "adjective", semanticGroup = "looks_skin",
            quizConflicts = listOf(38404L, 38405L, 38410L, 38417L, 38421L, 38422L),
            fillInBlankDistractors = listOf("ravishing", "rapturous", "ferocious", "sultry", "raunchy", "lascivious", "jaunty", "victorious", "fiendish", "belligerent", "voracious", "radiant", "jubilant", "triumphant", "dazzling")),

        WordEntity(id = 38408, setId = 384, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "swarthy", transliteration = "[ˈswɔrði]", translation = "смуглый",
            definition = "Having naturally dark skin, for example brown or olive.",
            definitionNative = "С тёмным от природы тоном кожи — коричневым или оливковым.",
            example = "His swarthy skin was much darker than his pale, blond brother's.",
            exampleNative = "Его swarthy кожа была гораздо темнее, чем у его бледного светловолосого брата.",
            pos = "adjective", semanticGroup = "looks_skin",
            quizConflicts = listOf(38405L, 38409L, 38415L, 38419L, 38425L),
            fillInBlankDistractors = listOf("alabaster", "ashen", "opalescent", "pellucid", "diaphanous", "colloquial", "punitive", "verbose", "bipartisan", "gastronomic", "posthumous", "pallid", "milky", "snow-white", "translucent")),

        WordEntity(id = 38409, setId = 384, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "willowy", transliteration = "[ˈwɪləwi]", translation = "стройный и гибкий (о фигуре)",
            definition = "Tall, slim and graceful, like a young tree bending in the wind.",
            definitionNative = "Высокий, тонкий и плавный — словно молодое деревце на ветру.",
            example = "On stage, the willowy dancer swayed like a slender young tree in the wind.",
            exampleNative = "На сцене willowy танцовщица покачивалась, словно тонкое молодое деревце на ветру.",
            pos = "adjective", semanticGroup = "looks_build",
            quizConflicts = listOf(38408L, 38413L, 38417L, 38420L, 38421L),
            fillInBlankDistractors = listOf("burly", "stocky", "rotund", "portly", "bulky", "stooped", "rickety", "flabby", "elephantine", "ponderous", "gnarled", "hulking", "squat", "stout", "thickset")),

        WordEntity(id = 38410, setId = 384, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "saturnine", transliteration = "[ˈsætərˌnaɪn]", translation = "мрачный, угрюмый",
            definition = "Dark and gloomy by nature, as if nothing could cheer you up.",
            definitionNative = "Вечно хмурый и неприветливый, будто тень лежит на душе.",
            example = "He was so saturnine that he never smiled, even at his own birthday party.",
            exampleNative = "Он был таким saturnine, что никогда не улыбался, даже на собственном дне рождения.",
            pos = "adjective", semanticGroup = "looks_manner",
            quizConflicts = listOf(38407L, 38412L, 38417L, 38421L),
            fillInBlankDistractors = listOf("exuberant", "bubbly", "euphoric", "jaunty", "ebullient", "elated", "rapturous", "winsome", "sanguine", "agreeable", "jovial", "jolly", "genial", "amiable", "upbeat")),

        // ── appearance_literary_figure (5) ────────────────────────────────

        WordEntity(id = 38411, setId = 384, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "debonair", transliteration = "[ˌdɛbəˈnɛr]", translation = "галантный, обходительный",
            definition = "Of a man: well-dressed, charming and confident, with fine manners.",
            definitionNative = "Элегантный, обаятельный и уверенный в себе — как герой старого кино.",
            example = "In his tuxedo the hero looked debonair: elegant, charming and sure of himself.",
            exampleNative = "В смокинге герой выглядел debonair: элегантным, обаятельным и уверенным в себе.",
            pos = "adjective", semanticGroup = "looks_manner",
            quizConflicts = listOf(38412L, 38413L, 38416L, 38420L),
            fillInBlankDistractors = listOf("unkempt", "scruffy", "disheveled", "haggard", "sheepish", "seedy", "timid", "emaciated", "cantankerous", "doddering", "truculent", "uncouth", "boorish", "slovenly", "surly")),

        WordEntity(id = 38412, setId = 384, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "raffish", transliteration = "[ˈræfɪʃ]", translation = "беспутный, с небрежным шармом",
            definition = "Not quite respectable, but attractive and stylish in a careless way.",
            definitionNative = "С виду чуть сомнительный и потрёпанный, зато стильный и обаятельный.",
            example = "Unshaven, in a loud silk scarf, he had the raffish charm of a gambler.",
            exampleNative = "Небритый, в кричащем шёлковом шарфе, он обладал raffish обаянием картёжника.",
            pos = "adjective", semanticGroup = "looks_manner",
            quizConflicts = listOf(38410L, 38411L, 38416L),
            fillInBlankDistractors = listOf("demure", "scholarly", "austere", "puritanical", "maternal", "virginal", "monastic", "prissy", "sedate", "ascetic", "sanctimonious", "pedantic", "priestly", "bashful", "abstemious")),

        WordEntity(id = 38413, setId = 384, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "comely", transliteration = "[ˈkʌmli]", translation = "пригожий, миловидный",
            definition = "Nice to look at in a simple, natural way, as people said in old books.",
            definitionNative = "Приятной наружности, без броской красоты — так говорят в старых сказках.",
            example = "Everyone admired the comely young bride for her sweet face and gentle eyes.",
            exampleNative = "Все любовались comely юной невестой: её нежным лицом и добрыми глазами.",
            pos = "adjective", semanticGroup = "looks_face",
            quizConflicts = listOf(38404L, 38409L, 38411L, 38414L, 38417L, 38418L, 38419L, 38420L),
            fillInBlankDistractors = listOf("haggard", "abhorrent", "gruesome", "venomous", "malicious", "truculent", "emaciated", "ferocious", "detestable", "cantankerous", "menacing", "hideous", "grotesque", "repulsive", "loathsome")),

        WordEntity(id = 38414, setId = 384, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "callow", transliteration = "[ˈkæloʊ]", translation = "незрелый, неопытный",
            definition = "Young and knowing little about life; not yet serious or wise.",
            definitionNative = "Совсем молодой и наивный — ещё не закалённый жизнью.",
            example = "At eighteen he was still callow and knew nothing about life.",
            exampleNative = "В восемнадцать лет он был ещё callow и ничего не знал о жизни.",
            pos = "adjective", semanticGroup = "looks_manner",
            quizConflicts = listOf(38413L, 38417L, 38418L),
            fillInBlankDistractors = listOf("sagacious", "wizened", "hoary", "knowledgeable", "perspicacious", "eminent", "insightful", "judicious", "prescient", "doddering", "shrewd", "worldly", "erudite", "astute", "octogenarian")),

        WordEntity(id = 38415, setId = 384, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "hirsute", transliteration = "[ˈhɜrˌsut]", translation = "волосатый (книжн.)",
            definition = "Having a lot of hair on the face or body.",
            definitionNative = "О мужчине, у которого растительность повсюду: на груди, руках и даже на спине.",
            example = "He was so hirsute that thick dark hair covered even his back and shoulders.",
            exampleNative = "Он был таким hirsute, что густые тёмные волосы покрывали даже его спину и плечи.",
            pos = "adjective", semanticGroup = "looks_hair",
            quizConflicts = listOf(38406L, 38408L, 38421L),
            fillInBlankDistractors = listOf("cherubic", "verbose", "emaciated", "loquacious", "magnanimous", "parsimonious", "conscientious", "sarcastic", "sedentary", "altruistic", "candid", "hairless", "beardless", "bald", "punctual")),

        // ── appearance_literary_demeanour (5) ─────────────────────────────

        WordEntity(id = 38416, setId = 384, languagePair = "en-ru", rarity = "EPIC",
            original = "jaunty", transliteration = "[ˈʤɔnti]", translation = "бойкий, лихой",
            definition = "Cheerful and sure of yourself, often in the way you walk or dress.",
            definitionNative = "Весёлый и уверенный в себе — будто вот-вот пустится в пляс.",
            example = "Cheered by the good news, he walked home with a jaunty step, whistling.",
            exampleNative = "Хорошие новости его приободрили, и он шёл домой jaunty шагом, насвистывая.",
            pos = "adjective", semanticGroup = "looks_manner",
            quizConflicts = listOf(38411L, 38412L),
            fillInBlankDistractors = listOf("weary", "sluggish", "gloomy", "mournful", "solemn", "somber", "plodding", "doleful", "timid", "lugubrious", "leaden", "faltering", "lethargic", "sullen", "dejected")),

        WordEntity(id = 38417, setId = 384, languagePair = "en-ru", rarity = "EPIC",
            original = "demure", transliteration = "[dɪˈmjʊr]", translation = "скромный, сдержанный",
            definition = "Quiet, modest and shy; usually said of a woman or girl.",
            definitionNative = "О девушке из старого романа: тихая, застенчивая, без вызова и кокетства.",
            example = "She was too demure to argue, so she lowered her eyes and said nothing.",
            exampleNative = "Она была слишком demure, чтобы спорить, поэтому опустила глаза и промолчала.",
            pos = "adjective", semanticGroup = "looks_manner",
            fillInBlankDistractors = listOf("outspoken", "belligerent", "quarrelsome", "cantankerous", "obstreperous", "truculent", "ferocious", "hostile", "forthright", "confrontational", "irascible", "brash", "boisterous", "insolent", "impudent"),
            quizConflicts = listOf(38407L, 38409L, 38410L, 38413L, 38414L, 38418L, 38419L, 38420L)),

        WordEntity(id = 38418, setId = 384, languagePair = "en-ru", rarity = "EPIC",
            original = "cherubic", transliteration = "[ʧəˈrubɪk]", translation = "ангельский, херувимский",
            definition = "With a sweet, round, innocent face, like a small winged child in a painting.",
            definitionNative = "Милый, круглощёкий и невинный на вид — как малыш с крыльями на старых картинах.",
            example = "With round pink cheeks and golden curls, the baby had a cherubic face.",
            exampleNative = "Круглые розовые щёчки, золотые кудряшки — у малыша было cherubic личико.",
            pos = "adjective", semanticGroup = "looks_face",
            fillInBlankDistractors = listOf("gaunt", "haggard", "bony", "sallow", "sinister", "menacing", "cadaverous", "wizened", "decrepit", "ghoulish", "hirsute", "stern", "weathered", "gnarled", "monstrous"),
            quizConflicts = listOf(38413L, 38414L, 38417L, 38419L)),

        WordEntity(id = 38419, setId = 384, languagePair = "en-ru", rarity = "EPIC",
            original = "voluptuous", transliteration = "[vəˈlʌpʧuəs]", translation = "пышный, пышнотелый",
            definition = "Of a woman: with a full, soft and attractively rounded body.",
            definitionNative = "О женщине с соблазнительно округлыми формами, как на старинных полотнах.",
            example = "The old master painted voluptuous women with full hips and soft, round arms.",
            exampleNative = "Старый мастер писал voluptuous женщин с полными бёдрами и мягкими, округлыми руками.",
            pos = "adjective", semanticGroup = "looks_build",
            quizConflicts = listOf(38404L, 38408L, 38413L, 38417L, 38418L, 38420L),
            fillInBlankDistractors = listOf("skinny", "bony", "scrawny", "emaciated", "skeletal", "angular", "wizened", "gangly", "wiry", "lanky", "haggard", "gnarled", "gaunt", "svelte", "sinewy")),

        WordEntity(id = 38420, setId = 384, languagePair = "en-ru", rarity = "EPIC",
            original = "statuesque", transliteration = "[ˌstæʧuˈɛsk]", translation = "статный, величественный",
            definition = "Of a woman: tall, graceful and impressive, as if made of marble.",
            definitionNative = "О рослой красавице с гордой осанкой, словно её высекли из мрамора.",
            example = "Tall and statuesque, the actress stood out in the crowd like a marble goddess.",
            exampleNative = "Высокая и statuesque, актриса выделялась в толпе, словно мраморная богиня.",
            pos = "adjective", semanticGroup = "looks_build",
            quizConflicts = listOf(38404L, 38409L, 38411L, 38413L, 38417L, 38419L),
            fillInBlankDistractors = listOf("petite", "stocky", "stooped", "hunched", "squat", "scrawny", "ungainly", "puny", "gangly", "dumpy", "scruffy", "stunted", "disheveled", "unkempt", "diminutive")),

        // ── appearance_literary_state (5) ─────────────────────────────────

        WordEntity(id = 38421, setId = 384, languagePair = "en-ru", rarity = "EPIC",
            original = "gaunt", transliteration = "[gɔnt]", translation = "измождённый, исхудалый",
            definition = "Very thin and bony from hunger, illness or suffering.",
            definitionNative = "Очень худой и костлявый — от голода, тягот или долгой болезни.",
            example = "After weeks without food, the rescued sailor was gaunt, with sunken cheeks.",
            exampleNative = "После нескольких недель без еды спасённый моряк был gaunt, со впалыми щеками.",
            pos = "adjective", semanticGroup = "looks_build",
            quizConflicts = listOf(38405L, 38407L, 38409L, 38410L, 38415L, 38422L, 38425L),
            fillInBlankDistractors = listOf("plump", "elephantine", "stout", "burly", "portly", "rotund", "brawny", "corpulent", "flabby", "hefty", "thickset", "paunchy", "pudgy", "robust", "bulky")),

        WordEntity(id = 38422, setId = 384, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "pallor", transliteration = "[ˈpælər]", translation = "мертвенная бледность",
            definition = "An unnaturally white look of the face, caused by illness or fear.",
            definitionNative = "Когда в лице ни кровинки — от болезни, страха или потрясения.",
            example = "Her sudden pallor scared us: all the color had left her face.",
            exampleNative = "Её внезапная pallor нас напугала: с лица сошла вся краска.",
            pos = "noun", semanticGroup = "looks_skin",
            quizConflicts = listOf(38404L, 38405L, 38407L, 38421L),
            fillInBlankDistractors = listOf("euphoria", "exuberance", "virtuosity", "versatility", "vitality", "snobbery", "ingenuity", "magnanimity", "philanthropy", "simplicity", "blush", "suntan", "eloquence", "jubilation", "obesity")),

        WordEntity(id = 38423, setId = 384, languagePair = "en-ru", rarity = "EPIC",
            original = "gait", transliteration = "[geɪt]", translation = "походка",
            definition = "The way a person or animal walks.",
            definitionNative = "По ней узнают человека издалека: кто-то семенит, кто-то шагает вразвалку.",
            example = "I recognized him from behind by his slow, heavy gait.",
            exampleNative = "Я узнал его со спины по медленной, тяжёлой gait.",
            pos = "noun", semanticGroup = "looks_bearing",
            quizConflicts = listOf(38401L),
            fillInBlankDistractors = listOf("nostril", "complexion", "dimple", "freckle", "eyelash", "wrinkle", "earlobe", "cheekbone", "kidney", "spine", "pupil", "ailment", "tattoo", "alibi", "ancestry")),

        WordEntity(id = 38424, setId = 384, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "jowl", transliteration = "[ʤaʊl]", translation = "отвисшая щека",
            definition = "A fold of loose skin or fat that hangs below the jaw.",
            definitionNative = "Дряблая складка у нижней челюсти — бывает у пожилых людей и бульдогов.",
            example = "Drool ran down the old bulldog's jowl and dripped onto my shoe.",
            exampleNative = "Слюна стекла по jowl старого бульдога и капнула мне на ботинок.",
            pos = "noun", semanticGroup = "looks_face",
            quizConflicts = listOf(38402L),
            fillInBlankDistractors = listOf("temperament", "pancreas", "agility", "trachea", "tenacity", "gallbladder", "ailment", "timidity", "lethargy", "vitality", "hostility", "pedigree", "stamina", "obedience", "eyesight")),

        WordEntity(id = 38425, setId = 384, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "wizened", transliteration = "[ˈwɪzənd]", translation = "сморщенный, высохший",
            definition = "Small, dry and full of wrinkles from old age.",
            definitionNative = "Маленький, старенький, с лицом как печёное яблоко.",
            example = "Grandma's wizened hands were as dry and wrinkled as an old leather glove.",
            exampleNative = "Бабушкины wizened руки были сухими и морщинистыми, как старая кожаная перчатка.",
            pos = "adjective", semanticGroup = "looks_skin",
            quizConflicts = listOf(38405L, 38406L, 38408L, 38421L),
            fillInBlankDistractors = listOf("supple", "satiny", "cherubic", "juvenile", "succulent", "creamy", "clammy", "melodious", "elastic", "lyrical", "verbose", "velvety", "youthful", "silky", "dewy")),
    )
}
