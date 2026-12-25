package com.example.kartonki.data

import com.example.kartonki.data.db.entity.WordEntity
import com.example.kartonki.data.db.entity.WordSetEntity

/**
 * English vocabulary — Путешествия (level 5, носитель языка).
 *
 * Set 337: «Путешествия: носитель языка» — литературная и архаичная
 * лексика странствий: высокие глаголы пути, типы странников, старинные
 * средства передвижения и редкие географические концепции (C2+).
 *
 * Распределение редкости: 23 LEGENDARY + 2 EPIC — два смежных уровня шкалы.
 *
 * Дополняет уже существующие сеты темы «Путешествия»:
 *   - Set 20  (WordDataEnglish.kt)            — L1 COMMON/UNCOMMON (туризм, поездки).
 *   - Set 261 (WordDataEnglishBatch6.kt)      — L2 COMMON/UNCOMMON (кемпинг, поход).
 *   - Set 335 (WordDataEnglishTravelL3.kt)    — L3 RARE (углублённая туристическая лексика).
 *   - Set 336 (WordDataEnglishTravelL4.kt)    — L4 RARE/EPIC (туриндустрия, сервис, литературные обороты).
 *
 * Слова setId=337 не пересекаются ни с одним из этих наборов и не
 * дублируют L5-Повседневная (set 329, где уже взяты `peregrinate, wend,
 * meander, gallivant`) — здесь использованы другие корни.
 *
 * SemanticGroups (5 × 5):
 *   travel_journeying_acts    — traverse, errantry, hegira, junket, circumnavigation
 *   travel_wanderers          — wayfaring, peripatetic, itinerant, vagabond, gadabout
 *   travel_old_conveyance     — caravanserai, postilion, equipage, palanquin, dromedary
 *   travel_far_lands          — hinterland, antipodes, badlands, environs, vicinage
 *   travel_old_dwellings      — hostelry, wayside, byway, posada, tarry
 *
 * Word IDs: 33701..33725 (setId × 100 + position).
 */
object WordDataEnglishTravelL5 {

    val sets: List<WordSetEntity> = listOf(
        WordSetEntity(
            id = 337, name = "Путешествия",
            description = "Странствия в книгах: бродяги, постоялые дворы, глухие дороги и дальние земли",
            languagePair = "en-ru",
            topic = "Путешествия", level = 5),
    )

    val words: List<WordEntity> = listOf(

        // ── travel_journeying_acts (5) ────────────────────────────────────

        WordEntity(id = 33701, setId = 337, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "circumnavigation", transliteration = "[ˌsɜrkəmˌnævɪˈgeɪʃən]", translation = "кругосветное плавание",
            definition = "A voyage all the way around the world, ending where it began.",
            definitionNative = "Морской путь, который огибает весь земной шар и возвращается к началу.",
            example = "The ship's circumnavigation ended in the same port where it had begun.",
            exampleNative = "Circumnavigation корабля закончилось в том же порту, где и началось.",
            pos = "noun", semanticGroup = "journey_voyages",
            fillInBlankDistractors = listOf("hull", "rudder", "gangway", "porthole", "mast", "forecastle", "buoyancy", "tonnage", "helm", "bulkhead", "bowsprit", "binnacle", "anchor", "cabin", "deck"),
            quizConflicts = listOf(33715L, 33717L, 33721L, 33723L, 33724L)),

        WordEntity(id = 33702, setId = 337, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "peripatetic", transliteration = "[ˌpɛrəpəˈtɛtɪk]", translation = "разъездной, работающий в разных местах",
            definition = "Having a job in several places and regularly traveling between them.",
            definitionNative = "Не привязанный к одному адресу: по службе сегодня здесь, завтра там.",
            example = "A peripatetic music teacher, she works at four different schools every week.",
            exampleNative = "Она — peripatetic учительница музыки и каждую неделю работает в четырёх разных школах.",
            pos = "adjective", semanticGroup = "journey_wanderers",
            quizConflicts = listOf(33703L, 33705L, 33706L),
            fillInBlankDistractors = listOf("posthumous", "landlocked", "perishable", "molecular", "seismic", "deciduous", "tectonic", "boreal", "fiscal", "geothermal", "geomorphic", "stationary", "housebound", "bedridden", "motionless")),

        WordEntity(id = 33703, setId = 337, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "itinerant", transliteration = "[aɪˈtɪnərənt]", translation = "странствующий, бродячий (о работнике)",
            definition = "Going from place to place to find work, like farmhands at harvest time.",
            definitionNative = "Кочующий из села в село, чтобы прокормиться, — как точильщик ножей.",
            example = "Every fall, itinerant workers move from farm to farm, picking fruit.",
            exampleNative = "Каждую осень itinerant рабочие переходят с фермы на ферму и собирают фрукты.",
            pos = "adjective", semanticGroup = "journey_wanderers",
            quizConflicts = listOf(33702L, 33705L, 33706L),
            fillInBlankDistractors = listOf("sunken", "antediluvian", "colloquial", "lunisolar", "embryonic", "alluvial", "orthogonal", "geomorphic", "sepulchral", "endothermic", "immobile", "homebound", "clerical", "geothermal", "extinct")),

        WordEntity(id = 33704, setId = 337, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "bucolic", transliteration = "[bjuˈkɑlɪk]", translation = "пасторальный, буколический",
            definition = "Showing the quiet charm of country life: green fields, sheep, old barns.",
            definitionNative = "Дышащий покоем деревни: зелёные луга, овечки, старая мельница.",
            example = "Cows graze in green meadows beside the old mill, a truly bucolic scene.",
            exampleNative = "Коровы пасутся на зелёных лугах возле старой мельницы — поистине bucolic сцена.",
            pos = "adjective", semanticGroup = "journey_lands",
            quizConflicts = listOf(33725L),
            fillInBlankDistractors = listOf("lugubrious", "tempestuous", "cataclysmic", "sepulchral", "calamitous", "posthumous", "nautical", "sanguinary", "stentorian", "subarctic", "urban", "industrial", "apocalyptic", "futuristic", "hectic")),

        WordEntity(id = 33705, setId = 337, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "vagabond", transliteration = "[ˈvægəˌbɑnd]", translation = "бродяга",
            definition = "A person who roams from place to place with no fixed home or trade.",
            definitionNative = "Человек, скитающийся по миру без постоянного дома и ремесла.",
            example = "With no home or job, the vagabond slept under a different bridge each night.",
            exampleNative = "Не имея ни дома, ни работы, vagabond каждую ночь спал под другим мостом.",
            pos = "noun", semanticGroup = "journey_wanderers",
            quizConflicts = listOf(33702L, 33703L, 33706L),
            fillInBlankDistractors = listOf("magistrate", "hotelier", "tycoon", "magnate", "alderman", "potentate", "concierge", "actuary", "comptroller", "courtier", "homeowner", "landlord", "shopkeeper", "banker", "mayor")),

        // ── travel_wanderers (5) ──────────────────────────────────────────

        WordEntity(id = 33706, setId = 337, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "gadabout", transliteration = "[ˈgædəˌbaʊt]", translation = "гуляка, непоседа",
            definition = "A person always out having fun, never happy to spend an evening at home.",
            definitionNative = "Человек, которого не застать дома: то гости, то концерт, то поездка.",
            example = "My aunt is a real gadabout: parties, concerts, trips, never an evening home.",
            exampleNative = "Моя тётя — настоящая gadabout: вечеринки, концерты, поездки и ни одного вечера дома.",
            pos = "noun", semanticGroup = "journey_wanderers",
            quizConflicts = listOf(33702L, 33703L, 33705L, 33722L),
            fillInBlankDistractors = listOf("misanthrope", "curmudgeon", "ideologue", "lexicographer", "metallurgist", "numismatist", "antiquarian", "autodidact", "bibliophile", "amanuensis", "homebody", "hermit", "recluse", "introvert", "ascetic")),

        WordEntity(id = 33707, setId = 337, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "caravanserai", transliteration = "[ˌkærəˈvænsəˌraɪ]", translation = "караван-сарай",
            definition = "An old walled inn on an Asian trade route where merchants and camels rested.",
            definitionNative = "Старинный приют на Шёлковом пути, где отдыхали купцы и верблюды.",
            example = "Merchants crossing the desert rested overnight with their camels at a caravanserai.",
            exampleNative = "Купцы, пересекавшие пустыню, останавливались с верблюдами на ночлег в caravanserai.",
            pos = "noun", semanticGroup = "journey_roads_inns",
            quizConflicts = listOf(33712L, 33713L),
            fillInBlankDistractors = listOf("marina", "fjord", "taxiway", "turnstile", "tollway", "mezzanine", "gangway", "porthole", "conurbation", "footplate", "helipad", "boathouse", "lighthouse", "ski resort", "shipyard")),

        WordEntity(id = 33708, setId = 337, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "hinterland", transliteration = "[ˈhɪntərˌlænd]", translation = "глубинка, отдалённые внутренние земли",
            definition = "The remote inner part of a country, away from the coast and big cities.",
            definitionNative = "Глухой и тихий край страны, где нет ни моря, ни больших городов.",
            example = "Away from the coast, the country's hinterland is all forests and lonely farms.",
            exampleNative = "Вдали от побережья hinterland страны — это сплошные леса и одинокие фермы.",
            pos = "noun", semanticGroup = "journey_lands",
            quizConflicts = listOf(33709L, 33710L, 33711L, 33714L, 33725L),
            fillInBlankDistractors = listOf("marina", "jetty", "quay", "megalopolis", "conurbation", "promenade", "electorate", "estuary", "strait", "bourse", "harbor", "capital", "seafront", "embassy", "airport")),

        WordEntity(id = 33709, setId = 337, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "antipodes", transliteration = "[ænˈtɪpəˌdiz]", translation = "противоположный край земли, антиподы",
            definition = "The places on the exact opposite side of the globe from you.",
            definitionNative = "Места, куда попадёшь, если прокопать тоннель сквозь всю планету.",
            example = "When it is noon here, it is midnight at the antipodes.",
            exampleNative = "Когда здесь полдень, на antipodes — полночь.",
            pos = "noun", semanticGroup = "journey_lands",
            quizConflicts = listOf(33708L, 33725L),
            fillInBlankDistractors = listOf("rapids", "nuptials", "eaves", "rafters", "quays", "jetties", "parapets", "turnstiles", "cloisters", "cisterns", "suburbs", "crossroads", "stables", "docks", "gates")),

        WordEntity(id = 33710, setId = 337, languagePair = "en-ru", rarity = "EPIC",
            original = "badlands", transliteration = "[ˈbædˌlændz]", translation = "бесплодная изрезанная местность, бедленд",
            definition = "A bare, dry area of deep gullies and steep clay ridges where little grows.",
            definitionNative = "Голая земля из сухих оврагов и глиняных гребней, где трудно пройти.",
            example = "Little grows in the badlands, a maze of bare clay ridges and dry gullies.",
            exampleNative = "В badlands почти ничего не растёт: это лабиринт голых глиняных гребней и сухих оврагов.",
            pos = "noun", semanticGroup = "journey_lands",
            quizConflicts = listOf(33708L, 33711L),
            fillInBlankDistractors = listOf("hedgerows", "vestibules", "cloisters", "glades", "thickets", "copses", "mangroves", "canopies", "promenades", "peatlands", "orchards", "meadows", "gardens", "marshes", "vineyards")),

        // ── travel_old_conveyance (5) ─────────────────────────────────────

        WordEntity(id = 33711, setId = 337, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "environs", transliteration = "[ɪnˈvaɪrənz]", translation = "окрестности",
            definition = "The area just around a town, including its nearest villages and roads.",
            definitionNative = "Всё, что лежит сразу за городом: ближние сёла, дороги, поля.",
            example = "The guidebook covers the city and its environs, up to twenty miles from downtown.",
            exampleNative = "Путеводитель охватывает город и его environs — до двадцати миль от центра.",
            pos = "noun", semanticGroup = "journey_lands",
            quizConflicts = listOf(33708L, 33710L, 33713L),
            fillInBlankDistractors = listOf("parapets", "turnstiles", "mezzanines", "cisterns", "bollards", "magistrates", "culverts", "bylaws", "vestibules", "porticos", "lampposts", "staircases", "balconies", "basements", "cellars")),

        WordEntity(id = 33712, setId = 337, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "hostelry", transliteration = "[ˈhɑstəlri]", translation = "постоялый двор, старинная гостиница",
            definition = "An old roadside inn where travelers could eat, drink and sleep.",
            definitionNative = "Придорожный приют прежних времён, где можно поесть, выпить и переночевать.",
            example = "The old hostelry offered riders supper, ale, and a warm bed for the night.",
            exampleNative = "Старый hostelry предлагал всадникам ужин, эль и тёплую постель на ночь.",
            pos = "noun", semanticGroup = "journey_roads_inns",
            quizConflicts = listOf(33707L, 33713L),
            fillInBlankDistractors = listOf("ziggurat", "obelisk", "culvert", "lathe", "sarcophagus", "causeway", "turnstile", "quarry", "cistern", "aqueduct", "necropolis", "taxiway", "scarecrow", "orchard", "cemetery")),

        WordEntity(id = 33713, setId = 337, languagePair = "en-ru", rarity = "EPIC",
            original = "wayside", transliteration = "[ˈweɪˌsaɪd]", translation = "обочина",
            definition = "The edge of a road, where a tired traveler can sit and rest.",
            definitionNative = "Полоса травы у края дороги, где путник может передохнуть.",
            example = "The tired pilgrims sat down by the wayside and watched the carts roll past.",
            exampleNative = "Усталые паломники присели на wayside и смотрели, как мимо катятся повозки.",
            pos = "noun", semanticGroup = "journey_roads_inns",
            quizConflicts = listOf(33707L, 33711L, 33712L, 33714L),
            fillInBlankDistractors = listOf("porthole", "syntax", "footplate", "aileron", "fuselage", "bulkhead", "mezzanine", "buoyancy", "cockpit", "binnacle", "etiquette", "torque", "dashboard", "treadmill", "jurisprudence")),

        WordEntity(id = 33714, setId = 337, languagePair = "en-ru", rarity = "EPIC",
            original = "byway", transliteration = "[ˈbaɪˌweɪ]", translation = "просёлок, глухая дорога",
            definition = "A small, quiet country road that few people use.",
            definitionNative = "Узкий тихий путь вдали от шоссе, известный лишь местным.",
            example = "Leaving the busy interstate, they followed a quiet byway between the cornfields.",
            exampleNative = "Съехав с оживлённой автострады, они поехали по тихому byway между кукурузными полями.",
            pos = "noun", semanticGroup = "journey_roads_inns",
            quizConflicts = listOf(33708L, 33713L),
            fillInBlankDistractors = listOf("gangway", "mezzanine", "turnstile", "porthole", "vestibule", "jetty", "quay", "minaret", "parapet", "marina", "escalator", "staircase", "bathroom", "elevator", "harbor")),

        WordEntity(id = 33715, setId = 337, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "peregrination", transliteration = "[ˌpɛrəgrəˈneɪʃən]", translation = "долгое странствие (книжное)",
            definition = "A slow, wandering journey through many different places.",
            definitionNative = "Неспешный путь через множество городов и стран, который тянется месяцами.",
            example = "The poet's peregrination through twelve countries took half his life.",
            exampleNative = "Peregrination поэта по двенадцати странам заняло полжизни.",
            pos = "noun", semanticGroup = "journey_voyages",
            quizConflicts = listOf(33701L, 33717L, 33722L, 33723L, 33724L),
            fillInBlankDistractors = listOf("plumage", "countenance", "pallor", "cravat", "dowry", "larynx", "cassock", "visage", "trousseau", "solecism", "breakfast", "beard", "signature", "haircut", "handwriting")),

        // ── travel_far_lands (5) ──────────────────────────────────────────

        WordEntity(id = 33716, setId = 337, languagePair = "en-ru", rarity = "EPIC",
            original = "provisions", transliteration = "[prəˈvɪʒənz]", translation = "провизия, запасы продовольствия",
            definition = "Food and drink taken along on a long trip.",
            definitionNative = "Еда и питьё, собранные в дорогу на много дней вперёд.",
            example = "They packed enough provisions to eat well for a week in the mountains.",
            exampleNative = "Они взяли достаточно provisions, чтобы хорошо питаться в горах целую неделю.",
            pos = "noun", semanticGroup = "journey_prep",
            fillInBlankDistractors = listOf("carabiners", "groundsheets", "hatchets", "ledgers", "hacksaws", "bonnets", "trinkets", "garters", "vestments", "epaulets", "maps", "candles", "blankets", "postcards", "helmets")),

        WordEntity(id = 33717, setId = 337, languagePair = "en-ru", rarity = "EPIC",
            original = "escapade", transliteration = "[ˈɛskəˌpeɪd]", translation = "авантюра, рискованная выходка",
            definition = "A wild, risky little adventure that breaks the rules, done just for fun.",
            definitionNative = "Маленькое безумное приключение ради азарта, о котором лучше помалкивать.",
            example = "Swimming in the hotel fountain at midnight was the wildest escapade of their vacation.",
            exampleNative = "Купание в фонтане отеля в полночь стало самой безумной escapade их отпуска.",
            pos = "noun", semanticGroup = "journey_voyages",
            quizConflicts = listOf(33701L, 33715L, 33723L, 33724L),
            fillInBlankDistractors = listOf("gratuity", "concierge", "awning", "chalet", "hotelier", "trinket", "gazebo", "vestibule", "reimbursement", "bellhop", "suitcase", "receipt", "brochure", "postcard", "passport")),

        WordEntity(id = 33718, setId = 337, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "tarry", transliteration = "[ˈtæri]", translation = "задерживаться, медлить (архаич.)",
            definition = "To stay in a place too long when it is time to go.",
            definitionNative = "Топтаться на месте, когда давно пора в путь.",
            example = "We must not tarry here, or we will miss the last ferry.",
            exampleNative = "Нам нельзя tarry здесь, иначе мы опоздаем на последний паром.",
            pos = "verb", semanticGroup = "journey_moves",
            quizConflicts = listOf(33723L),
            fillInBlankDistractors = listOf("crystallize", "coalesce", "ossify", "proliferate", "culminate", "dwindle", "disintegrate", "burgeon", "oscillate", "atrophy", "hurry", "rush", "hasten", "sprint", "accelerate")),

        WordEntity(id = 33719, setId = 337, languagePair = "en-ru", rarity = "EPIC",
            original = "decamp", transliteration = "[diˈkæmp]", translation = "сняться с места, спешно уехать",
            definition = "To pack up and leave a place in a hurry, often without a word.",
            definitionNative = "Второпях собрать вещи и уйти, часто без предупреждения.",
            example = "With the river rising, the hikers had to pack up and decamp at once.",
            exampleNative = "Река поднималась, поэтому туристам пришлось собрать вещи и немедленно decamp.",
            pos = "verb", semanticGroup = "journey_moves",
            quizConflicts = listOf(33720L),
            fillInBlankDistractors = listOf("linger", "loiter", "dawdle", "hibernate", "slumber", "reminisce", "ruminate", "canoodle", "oscillate", "effervesce", "sunbathe", "meditate", "snooze", "vegetate", "relax")),

        WordEntity(id = 33720, setId = 337, languagePair = "en-ru", rarity = "EPIC",
            original = "abscond", transliteration = "[æbˈskɑnd]", translation = "тайно скрыться, сбежать (обычно с деньгами)",
            definition = "To run away in secret, often after stealing or breaking the law.",
            definitionNative = "Незаметно исчезнуть, чтобы не отвечать за кражу или обман.",
            example = "The cashier planned to abscond with the money before anyone noticed it was gone.",
            exampleNative = "Кассир собирался abscond с деньгами, прежде чем кто-нибудь заметит пропажу.",
            pos = "verb", semanticGroup = "journey_moves",
            quizConflicts = listOf(33719L),
            fillInBlankDistractors = listOf("hibernate", "oscillate", "reminisce", "slumber", "collaborate", "converge", "dawdle", "coalesce", "cohabit", "persevere", "argue", "chat", "compete", "sneeze", "quarrel")),

        // ── travel_old_dwellings (5) ──────────────────────────────────────

        WordEntity(id = 33721, setId = 337, languagePair = "en-ru", rarity = "EPIC",
            original = "traverse", transliteration = "[trəˈvɜrs]", translation = "пересекать, преодолевать (пространство)",
            definition = "To travel across a wide area, usually with time and effort.",
            definitionNative = "Идти с одного края огромной равнины или пустыни до другого.",
            example = "The camels traverse the desert at night, when the sand is finally cool.",
            exampleNative = "Верблюды traverse пустыню ночью, когда песок наконец остывает.",
            pos = "verb", semanticGroup = "journey_moves",
            fillInBlankDistractors = listOf("irrigate", "excavate", "promulgate", "illuminate", "appraise", "subjugate", "liquidate", "crystallize", "extradite", "delineate", "unload", "melt", "ratify", "borrow", "harvest"),
            quizConflicts = listOf(33701L)),

        WordEntity(id = 33722, setId = 337, languagePair = "en-ru", rarity = "EPIC",
            original = "wanderlust", transliteration = "[ˈwɑndərˌlʌst]", translation = "тяга к странствиям",
            definition = "A strong longing to see new places and never stay home for long.",
            definitionNative = "Зов дальних дорог, который не даёт усидеть дома.",
            example = "Her wanderlust had sent her to forty countries, and she still dreamed of more.",
            exampleNative = "Wanderlust привела её в сорок стран, а она всё мечтала о новых.",
            pos = "noun", semanticGroup = "journey_prep",
            quizConflicts = listOf(33706L, 33715L, 33724L),
            fillInBlankDistractors = listOf("lassitude", "torpor", "pallor", "inertia", "complacency", "cartilage", "larynx", "atrophy", "plumage", "hemline", "laziness", "shyness", "handwriting", "haircut", "stinginess")),

        WordEntity(id = 33723, setId = 337, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "sojourn", transliteration = "[ˈsoʊʤərn]", translation = "пребывание (временное)",
            definition = "A stay in some place for a while, after which a person moves on.",
            definitionNative = "Недолгая жизнь на новом месте: погостил — и снова в дорогу.",
            example = "After a brief sojourn in the village, the painter moved on to the coast.",
            exampleNative = "После недолгого sojourn в деревне художник отправился дальше, на побережье.",
            pos = "noun", semanticGroup = "journey_voyages",
            quizConflicts = listOf(33701L, 33715L, 33717L, 33718L, 33724L),
            fillInBlankDistractors = listOf("countenance", "ecotone", "causeway", "cornice", "parapet", "larynx", "obelisk", "cassock", "lintel", "aileron", "sidewalk", "eyebrow", "wardrobe", "fireplace", "blanket")),

        WordEntity(id = 33724, setId = 337, languagePair = "en-ru", rarity = "EPIC",
            original = "odyssey", transliteration = "[ˈɑdəsi]", translation = "одиссея, долгое странствие",
            definition = "A long journey full of adventures and trials, often to get back home.",
            definitionNative = "Путь длиной в годы, полный бурь, чудес и испытаний.",
            example = "Their odyssey began with a shipwreck and ended at home ten years later.",
            exampleNative = "Их odyssey началась с кораблекрушения и закончилась дома десять лет спустя.",
            pos = "noun", semanticGroup = "journey_voyages",
            quizConflicts = listOf(33701L, 33715L, 33717L, 33722L, 33723L),
            fillInBlankDistractors = listOf("plumage", "upholstery", "posture", "complexion", "masonry", "vestibule", "larynx", "cartilage", "awning", "ladle", "alphabet", "forehead", "bathroom", "ceiling", "furniture")),

        WordEntity(id = 33725, setId = 337, languagePair = "en-ru", rarity = "EPIC",
            original = "far-flung", transliteration = "[ˈfɑrˈflʌŋ]", translation = "далёкий, отдалённый",
            definition = "Very distant and hard to reach, like a tiny island in the middle of an ocean.",
            definitionNative = "Такой, что добираться туда много дней, да ещё с пересадками.",
            example = "Letters from far-flung islands took weeks to arrive by ship.",
            exampleNative = "Письма с far-flung островов неделями шли морем.",
            pos = "adjective", semanticGroup = "journey_lands",
            quizConflicts = listOf(33704L, 33708L, 33709L),
            fillInBlankDistractors = listOf("landlocked", "orthogonal", "posthumous", "perishable", "molecular", "hereditary", "verbose", "conjugal", "fiscal", "colloquial", "intravenous", "endothermic", "indoor", "bipartisan", "loquacious")),
    )
}
