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
            description = "Литературная и архаичная лексика путешествий: романтика странствий, географические редкости, поэтические образы",
            languagePair = "en-ru",
            topic = "Путешествия", level = 5),
    )

    val words: List<WordEntity> = listOf(

        // ── travel_journeying_acts (5) ────────────────────────────────────

        WordEntity(id = 33701, setId = 337, languagePair = "en-ru", rarity = "EPIC",
            original = "traverse", transliteration = "[trəˈvɜːrs]", translation = "пересекать, преодолевать (пространство)",
            definition = "To move across a wide land or area — usually with effort and time.",
            definitionNative = "Двигаться через обширную область — обычно с трудом и неспешно.",
            example = "It took the explorers two months to traverse the frozen continent on skis.",
            exampleNative = "Исследователям понадобилось два месяца, чтобы traverse ледяной континент на лыжах.",
            pos = "verb", semanticGroup = "travel_journeying_acts",
            fillInBlankExclusions = listOf(33702L, 33703L, 33704L, 33705L),
            fillInBlankDistractors = listOf("board", "unload", "refuel", "pack", "book", "moor", "steer", "park", "irrigate", "harvest", "plough", "excavate", "melt", "evacuate", "populate", "demolish", "export", "inhabit"),
            quizConflicts = listOf(33705L)),

        WordEntity(id = 33702, setId = 337, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "errantry", transliteration = "[ˈerəntri]", translation = "рыцарские странствия",
            definition = "Old life of a knight roaming the world looking for noble deeds to do.",
            definitionNative = "Скитания воина в доспехах по свету ради подвигов и славы.",
            example = "The young knight left his castle for a life of errantry, fighting dragons and rescuing maidens.",
            exampleNative = "Молодой рыцарь покинул свой замок ради жизни в errantry, сражаясь с драконами и спасая девиц.",
            pos = "noun", semanticGroup = "travel_journeying_acts",
            fillInBlankExclusions = listOf(33701L, 33703L, 33704L, 33705L),
            fillInBlankDistractors = listOf("sightseeing", "camping", "commuting", "backpacking", "leisure", "idleness", "trade", "farming", "banking", "gardening", "bookkeeping", "retirement", "carpentry", "fishing", "journalism", "housekeeping", "accountancy", "beekeeping"),
            quizConflicts = listOf(33703L, 33706L, 33707L, 33708L, 33709L)),

        WordEntity(id = 33703, setId = 337, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "hegira", transliteration = "[hɪˈdʒaɪrə]", translation = "хиджра, исход (в дальние края)",
            definition = "A long flight away from one's home to a safer or holier place.",
            definitionNative = "Долгий путь прочь от дома — туда, где безопаснее или святее.",
            example = "After the harvest failed, the whole village began a hegira to greener lands.",
            exampleNative = "После неурожая вся деревня начала hegira в более зелёные края.",
            pos = "noun", semanticGroup = "travel_journeying_acts",
            fillInBlankExclusions = listOf(33701L, 33702L, 33704L, 33705L),
            fillInBlankDistractors = listOf("commute", "stopover", "layover", "junket", "honeymoon", "picnic", "regatta", "sprint", "siesta", "sleepover", "festival", "banquet", "rehearsal", "lecture", "nap", "masquerade", "tournament"),
            quizConflicts = listOf(33704L, 33705L, 33702L)),

        WordEntity(id = 33704, setId = 337, languagePair = "en-ru", rarity = "EPIC",
            original = "junket", transliteration = "[ˈdʒʌŋkɪt]", translation = "увеселительная поездка (часто за чужой счёт)",
            definition = "A pleasure trip — often paid for by someone else, like a sponsor.",
            definitionNative = "Путешествие ради удовольствия, за которое платит кто-то другой, например спонсор.",
            example = "The company flew the journalists to Hawaii on a junket with free champagne and golf.",
            exampleNative = "Компания отправила журналистов самолётом на Гавайи в junket с бесплатным шампанским и гольфом.",
            pos = "noun", semanticGroup = "travel_journeying_acts",
            fillInBlankExclusions = listOf(33701L, 33702L, 33703L, 33705L),
            quizConflicts = listOf(33705L, 33703L),
            fillInBlankDistractors = listOf("pilgrimage", "trek", "march", "crusade", "hike", "patrol", "commute", "ferry", "diet", "tractor", "bicycle", "raft", "motorbike", "camel", "honeymoon", "rescue mission", "manhunt", "treasure hunt")),

        WordEntity(id = 33705, setId = 337, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "circumnavigation", transliteration = "[ˌsɜːrkəmnævɪˈɡeɪʃən]", translation = "кругосветное плавание",
            definition = "Sailing all the way around the entire globe and back to the start.",
            definitionNative = "Морской путь, который огибает весь земной шар и возвращается к началу.",
            example = "After three years, Magellan's last ship completed the first circumnavigation of the globe.",
            exampleNative = "Через три года последний корабль Магеллана завершил первое circumnavigation вокруг земного шара.",
            pos = "noun", semanticGroup = "travel_journeying_acts",
            fillInBlankExclusions = listOf(33701L, 33702L, 33703L, 33704L),
            fillInBlankDistractors = listOf("ascent", "descent", "boarding", "landing", "launch", "takeoff", "evacuation", "invasion", "excavation", "demolition", "renovation", "rehearsal", "harvest", "restoration", "purchase", "eviction", "coronation", "siege"),
            quizConflicts = listOf(33704L, 33701L, 33703L)),

        // ── travel_wanderers (5) ──────────────────────────────────────────

        WordEntity(id = 33706, setId = 337, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "wayfaring", transliteration = "[ˈweɪˌfeərɪŋ]", translation = "странствующий (пешком, по дорогам)",
            definition = "Travelling on foot from one place to another — old word for road life.",
            definitionNative = "Шагающий на своих двоих из края в край — старинное слово.",
            example = "The wayfaring monk walked from town to town with only a staff and a blanket.",
            exampleNative = "Из города в город wayfaring монах ходил с одним лишь посохом и одеялом.",
            pos = "adjective", semanticGroup = "travel_wanderers",
            fillInBlankExclusions = listOf(33707L, 33708L, 33709L, 33710L),
            fillInBlankDistractors = listOf("chauffeured", "motorised", "jet-setting", "housebound", "stay-at-home", "airborne", "stationary", "sedentary", "bedridden", "paralysed", "imprisoned", "cloistered", "hibernating", "armchair", "unconscious", "drowned", "comatose", "marooned"),
            quizConflicts = listOf(33702L, 33707L, 33708L, 33709L, 33710L)),

        WordEntity(id = 33707, setId = 337, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "peripatetic", transliteration = "[ˌperɪpəˈtetɪk]", translation = "разъездной, работающий в разных местах",
            definition = "Moving often from one town to another for work — never settled long.",
            definitionNative = "По службе не сидящий подолгу в одном городе: сегодня здесь, завтра там.",
            example = "A peripatetic music teacher, she works at four different schools every week.",
            exampleNative = "Она — peripatetic учительница музыки и каждую неделю работает в четырёх разных школах.",
            pos = "adjective", semanticGroup = "travel_wanderers",
            fillInBlankExclusions = listOf(33706L, 33708L, 33709L, 33710L),
            quizConflicts = listOf(33702L, 33706L, 33708L, 33709L, 33710L),
            fillInBlankDistractors = listOf("sedentary", "stationary", "settled", "desk-bound", "home-based", "housebound", "live-in", "bedridden", "jobless", "deceased", "fictional", "redundant", "motionless", "shipwrecked", "stay-at-home", "cloistered")),

        WordEntity(id = 33708, setId = 337, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "itinerant", transliteration = "[aɪˈtɪnərənt]", translation = "странствующий, бродячий (о работнике)",
            definition = "Moving around for work — like an old preacher or a roving tinker.",
            definitionNative = "Перемещающийся из села в село ради заработка — как точильщик ножей.",
            example = "Every autumn, itinerant workers move from farm to farm, picking fruit for a few weeks.",
            exampleNative = "Каждую осень itinerant рабочие переходят с фермы на ферму, по несколько недель собирая фрукты.",
            pos = "adjective", semanticGroup = "travel_wanderers",
            fillInBlankExclusions = listOf(33706L, 33707L, 33709L, 33710L),
            fillInBlankDistractors = listOf("settled", "sedentary", "stationary", "permanent", "housebound", "desk-bound", "railway", "office", "factory", "bedridden", "clerical", "hospital", "shipyard", "library", "laboratory", "steel"),
            quizConflicts = listOf(33702L, 33706L, 33707L, 33709L, 33710L)),

        WordEntity(id = 33709, setId = 337, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "vagabond", transliteration = "[ˈvæɡəbɒnd]", translation = "бродяга",
            definition = "A person who roams from place to place with no fixed home or trade.",
            definitionNative = "Человек, скитающийся по миру без постоянного дома и ремесла.",
            example = "With no home and no job, the vagabond slept under a different bridge each night.",
            exampleNative = "Не имея ни дома, ни работы, vagabond каждую ночь спал под другим мостом.",
            pos = "noun", semanticGroup = "travel_wanderers",
            fillInBlankExclusions = listOf(33706L, 33707L, 33708L, 33710L),
            quizConflicts = listOf(33702L, 33706L, 33707L, 33708L, 33710L),
            fillInBlankDistractors = listOf("commuter", "innkeeper", "homeowner", "landlord", "householder", "postman", "butler", "banker", "mayor", "farmer", "surgeon", "headmaster", "shopkeeper", "judge", "millionaire", "estate agent")),

        WordEntity(id = 33710, setId = 337, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "gadabout", transliteration = "[ˈɡædəbaʊt]", translation = "гуляка, непоседа",
            definition = "A person who keeps going to many places just for fun — restless and idle.",
            definitionNative = "Человек, без устали мотающийся по разным местам ради развлечений.",
            example = "My aunt is a real gadabout: parties, theatres and trips, never an evening at home.",
            exampleNative = "Моя тётя — настоящая gadabout: вечеринки, театры и поездки, ни одного вечера дома.",
            pos = "noun", semanticGroup = "travel_wanderers",
            fillInBlankExclusions = listOf(33706L, 33707L, 33708L, 33709L),
            fillInBlankDistractors = listOf("homebody", "hermit", "recluse", "loner", "shut-in", "couch potato", "introvert", "workaholic", "miser", "invalid", "nun", "coward", "pessimist", "perfectionist", "vegetarian", "housekeeper", "bookworm", "misanthrope"),
            quizConflicts = listOf(33706L, 33707L, 33708L, 33709L)),

        // ── travel_old_conveyance (5) ─────────────────────────────────────

        WordEntity(id = 33711, setId = 337, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "caravanserai", transliteration = "[ˌkærəˈvænsəraɪ]", translation = "караван-сарай",
            definition = "An old walled inn on the Silk Road where merchants and camels rested.",
            definitionNative = "Старинный приют на Шёлковом пути, где отдыхали купцы и верблюды.",
            example = "Merchants crossing the desert rested with their camels overnight at a caravanserai.",
            exampleNative = "Купцы, пересекавшие пустыню, ночевали со своими верблюдами в caravanserai.",
            pos = "noun", semanticGroup = "travel_old_conveyance",
            fillInBlankExclusions = listOf(33712L, 33713L, 33714L, 33715L),
            quizConflicts = listOf(33721L, 33724L),
            fillInBlankDistractors = listOf("ski resort", "chalet", "marina", "harbour", "lighthouse", "railway station", "ferry terminal", "boathouse", "skyscraper", "shipyard", "casino", "cinema", "laboratory", "kindergarten", "supermarket", "greenhouse")),

        WordEntity(id = 33712, setId = 337, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "postilion", transliteration = "[poʊˈstɪljən]", translation = "форейтор",
            definition = "A rider on the front horse of a coach — guides the team along the road.",
            definitionNative = "Всадник на передней лошади кареты — направляет упряжку по дороге.",
            example = "Mounted on the front left horse, the postilion guided the royal carriage.",
            exampleNative = "Сидя верхом на передней левой лошади, postilion направлял королевскую карету.",
            pos = "noun", semanticGroup = "travel_old_conveyance",
            fillInBlankExclusions = listOf(33711L, 33713L, 33714L, 33715L),
            fillInBlankDistractors = listOf("chauffeur", "helmsman", "conductor", "ferryman", "gondolier", "navigator", "skipper", "cyclist", "pilot", "sailor", "oarsman", "stoker", "engine driver", "stowaway", "innkeeper", "lighthouse keeper", "flight attendant", "boatman"),
            quizConflicts = listOf(33713L)),

        WordEntity(id = 33713, setId = 337, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "equipage", transliteration = "[ˈekwɪpɪdʒ]", translation = "экипаж, парадный выезд",
            definition = "An old grand turn-out for travel — coach, horses and serving men together.",
            definitionNative = "Роскошная карета вместе с лошадьми и слугами в ливреях.",
            example = "The duke's equipage — gilded coach, six white horses and four footmen — filled the street.",
            exampleNative = "Герцогский equipage — золочёная карета, шесть белых лошадей и четыре лакея — занял всю улицу.",
            pos = "noun", semanticGroup = "travel_old_conveyance",
            fillInBlankExclusions = listOf(33711L, 33712L, 33714L, 33715L),
            fillInBlankDistractors = listOf("yacht", "palanquin", "gondola", "canoe", "bicycle", "luggage", "palace", "wardrobe", "library", "orchestra", "garden", "kitchen", "umbrella", "sword", "crown", "banquet", "treasury", "wine cellar"),
            quizConflicts = listOf(33712L, 33714L)),

        WordEntity(id = 33714, setId = 337, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "palanquin", transliteration = "[ˌpælənˈkiːn]", translation = "паланкин",
            definition = "A covered chair for one person, carried on poles by four bearers.",
            definitionNative = "Закрытое кресло на двух шестах, которое несут четыре носильщика.",
            example = "Four bearers lifted the palanquin onto their shoulders and carried the princess to the palace.",
            exampleNative = "Четверо носильщиков подняли palanquin на плечи и понесли принцессу во дворец.",
            pos = "noun", semanticGroup = "travel_old_conveyance",
            fillInBlankExclusions = listOf(33711L, 33712L, 33713L, 33715L),
            fillInBlankDistractors = listOf("carriage", "chariot", "wagon", "stagecoach", "camel", "elephant", "barge", "limousine", "tram", "tractor", "ferry", "locomotive", "steamboat", "lorry", "hot-air balloon", "yacht", "omnibus", "submarine"),
            quizConflicts = listOf(33713L)),

        WordEntity(id = 33715, setId = 337, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "dromedary", transliteration = "[ˈdrɒmədəri]", translation = "дромадер, одногорбый верблюд",
            definition = "A tall single-humped beast of the hot deserts — long-legged and swift.",
            definitionNative = "Длинноногое животное жарких пустынь, которое подолгу обходится без воды.",
            example = "Unlike its two-humped cousin, the dromedary has just one hump on its back.",
            exampleNative = "В отличие от своего двугорбого сородича, у dromedary на спине всего один горб.",
            pos = "noun", semanticGroup = "travel_old_conveyance",
            fillInBlankExclusions = listOf(33711L, 33712L, 33713L, 33714L),
            fillInBlankDistractors = listOf("horse", "donkey", "mule", "antelope", "gazelle", "zebra", "ostrich", "giraffe", "elephant", "rhinoceros", "buffalo", "hippopotamus", "kangaroo", "goat", "hyena", "jackal", "lion")),

        // ── travel_far_lands (5) ──────────────────────────────────────────

        WordEntity(id = 33716, setId = 337, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "hinterland", transliteration = "[ˈhɪntərlænd]", translation = "глубинка, отдалённые внутренние земли",
            definition = "The remote inner regions far from the coast or main cities — wild and quiet.",
            definitionNative = "Глухой и тихий край вдали от моря и больших городов.",
            example = "Far from the coast, the country's hinterland is a region of forests and lonely farms.",
            exampleNative = "Вдали от побережья hinterland страны — это край лесов и одиноких ферм.",
            pos = "noun", semanticGroup = "travel_far_lands",
            fillInBlankExclusions = listOf(33717L, 33718L, 33719L, 33720L),
            fillInBlankDistractors = listOf("harbour", "seafront", "port", "capital", "metropolis", "promenade", "marina", "quay", "pier", "jetty", "airport", "parliament", "lighthouse", "railway", "embassy", "stadium", "esplanade", "currency"),
            quizConflicts = listOf(33717L, 33718L, 33719L, 33720L, 33723L)),

        WordEntity(id = 33717, setId = 337, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "antipodes", transliteration = "[ænˈtɪpədiːz]", translation = "антиподы, противоположный край земли",
            definition = "The lands lying directly opposite on the globe — the far side of the world.",
            definitionNative = "Места, куда попадёшь, если прокопать тоннель сквозь всю планету.",
            example = "If you could dig straight through the Earth, you would come out at the antipodes.",
            exampleNative = "Если бы можно было прокопать Землю насквозь, вы бы вышли у antipodes.",
            pos = "noun", semanticGroup = "travel_far_lands",
            fillInBlankExclusions = listOf(33716L, 33718L, 33719L, 33720L),
            fillInBlankDistractors = listOf("suburbs", "outskirts", "foothills", "highlands", "crossroads", "environs", "moors", "docks", "barracks", "gates", "stables", "baths", "catacombs", "cloisters", "headquarters", "allotments", "quays", "vineyards"),
            quizConflicts = listOf(33716L, 33718L)),

        WordEntity(id = 33718, setId = 337, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "badlands", transliteration = "[ˈbædlændz]", translation = "бэдленды, бесплодная изрезанная местность",
            definition = "A bare, broken area of dry gullies and steep clay ridges — hard to cross.",
            definitionNative = "Голая земля из сухих оврагов и глиняных гребней, где трудно пройти.",
            example = "Nothing grows in the badlands, a maze of bare clay ridges and dry gullies.",
            exampleNative = "Ничто не растёт в badlands — лабиринте голых глиняных гребней и сухих оврагов.",
            pos = "noun", semanticGroup = "travel_far_lands",
            fillInBlankExclusions = listOf(33716L, 33717L, 33719L, 33720L),
            fillInBlankDistractors = listOf("wetlands", "woodlands", "farmlands", "meadows", "pastures", "marshes", "swamps", "rainforests", "orchards", "vineyards", "gardens", "tropics", "suburbs", "allotments", "parks", "greenhouses", "lagoons", "hedgerows"),
            quizConflicts = listOf(33716L, 33717L)),

        WordEntity(id = 33719, setId = 337, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "environs", transliteration = "[ɪnˈvaɪrənz]", translation = "окрестности",
            definition = "The area around a town or place — the lands and roads just outside it.",
            definitionNative = "Местность вокруг города или иного места — земли и дороги сразу за его границей.",
            example = "The guidebook covers the city and its environs, up to twenty miles from the centre.",
            exampleNative = "Путеводитель охватывает город и его environs — до двадцати миль от центра.",
            pos = "noun", semanticGroup = "travel_far_lands",
            fillInBlankExclusions = listOf(33716L, 33717L, 33718L, 33720L),
            fillInBlankDistractors = listOf("squares", "alleys", "pavements", "crossroads", "skyscrapers", "rooftops", "inhabitants", "antipodes", "citizens", "mayors", "cellars", "ceilings", "corridors", "lampposts", "staircases", "basements", "cobblestones", "balconies"),
            quizConflicts = listOf(33720L, 33722L, 33716L)),

        WordEntity(id = 33720, setId = 337, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "vicinage", transliteration = "[ˈvɪsɪnɪdʒ]", translation = "ближняя округа, соседство (архаич.)",
            definition = "The nearby area around a place — old word for the close neighbourhood.",
            definitionNative = "Дома, поля и дороги, до которых рукой подать, — старинное слово.",
            example = "There was no other inn in the immediate vicinage of the castle.",
            exampleNative = "Другого трактира в ближайшей vicinage замка не было.",
            pos = "noun", semanticGroup = "travel_far_lands",
            fillInBlankExclusions = listOf(33716L, 33717L, 33718L, 33719L),
            fillInBlankDistractors = listOf("capital", "continent", "horizon", "latitude", "altitude", "climate", "dungeon", "cellar", "roof", "throne", "ceiling", "staircase", "chimney", "corridor", "keyhole", "basement", "moat"),
            quizConflicts = listOf(33716L, 33719L)),

        // ── travel_old_dwellings (5) ──────────────────────────────────────

        WordEntity(id = 33721, setId = 337, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "hostelry", transliteration = "[ˈhɒstəlri]", translation = "старинная гостиница, постоялый двор",
            definition = "An old roadside inn — a place to eat, drink and sleep on a long road.",
            definitionNative = "Придорожный приют прежних времён — поесть, выпить и переночевать.",
            example = "The landlord of the old hostelry poured us ale and showed us to our rooms.",
            exampleNative = "Хозяин старой hostelry налил нам эля и проводил нас в наши комнаты.",
            pos = "noun", semanticGroup = "travel_old_dwellings",
            fillInBlankExclusions = listOf(33722L, 33723L, 33724L, 33725L),
            fillInBlankDistractors = listOf("windmill", "lighthouse", "chapel", "smithy", "sawmill", "granary", "courthouse", "library", "shipyard", "prison", "observatory", "tannery", "foundry", "nunnery", "cemetery", "orchard", "brickworks"),
            quizConflicts = listOf(33722L, 33724L, 33711L)),

        WordEntity(id = 33722, setId = 337, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "wayside", transliteration = "[ˈweɪsaɪd]", translation = "обочина",
            definition = "The strip of grass and trees along the edge of a road — a spot to rest or eat.",
            definitionNative = "Полоса травы у края дороги, где путник может передохнуть.",
            example = "The tired pilgrims sat down by the wayside and watched the carts roll past.",
            exampleNative = "Усталые паломники присели у wayside и смотрели, как мимо катятся повозки.",
            pos = "noun", semanticGroup = "travel_old_dwellings",
            fillInBlankExclusions = listOf(33721L, 33723L, 33724L, 33725L),
            quizConflicts = listOf(33721L, 33723L, 33719L),
            fillInBlankDistractors = listOf("runway", "shipwreck", "iceberg", "horizon", "escalator", "altar", "lift", "seabed", "cloakroom", "cockpit", "conveyor belt", "wardrobe", "bathtub", "staircase", "dashboard", "fridge")),

        WordEntity(id = 33723, setId = 337, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "byway", transliteration = "[ˈbaɪweɪ]", translation = "просёлок, глухая дорога",
            definition = "A small, quiet road away from the main route — used by locals only.",
            definitionNative = "Узкий тихий путь вдали от шоссе, известный лишь местным.",
            example = "Leaving the busy motorway, they followed a quiet byway between the hedges.",
            exampleNative = "Съехав с оживлённой автомагистрали, они поехали по тихой byway между живыми изгородями.",
            pos = "noun", semanticGroup = "travel_old_dwellings",
            fillInBlankExclusions = listOf(33721L, 33722L, 33724L, 33725L),
            quizConflicts = listOf(33722L, 33716L),
            fillInBlankDistractors = listOf("runway", "flyover", "viaduct", "roundabout", "subway", "seaway", "car park", "airstrip", "staircase", "escalator", "harbour", "lift shaft", "cable car", "platform", "petrol station", "toll booth", "lighthouse")),

        WordEntity(id = 33724, setId = 337, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "posada", transliteration = "[poʊˈsɑːdə]", translation = "испанский постоялый двор",
            definition = "A small Spanish inn for travellers — simple rooms, wine and a hot meal.",
            definitionNative = "Скромный приют для путников в Андалусии — вино и горячий ужин.",
            example = "We booked two rooms at a Spanish posada and ate paella with the owner's family.",
            exampleNative = "Мы забронировали две комнаты на испанском posada и ели паэлью с семьёй хозяина.",
            pos = "noun", semanticGroup = "travel_old_dwellings",
            fillInBlankExclusions = listOf(33721L, 33722L, 33723L, 33725L),
            fillInBlankDistractors = listOf("embassy", "consulate", "bakery", "windmill", "galleon", "bullring", "supermarket", "petrol station", "guitar", "newspaper", "orchestra", "airline", "shipyard", "pharmacy", "cinema", "bookshop", "fishing boat", "racehorse"),
            quizConflicts = listOf(33721L, 33711L)),

        WordEntity(id = 33725, setId = 337, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "tarry", transliteration = "[ˈtæri]", translation = "медлить, задерживаться (архаич.)",
            definition = "To linger somewhere on the road — staying longer than one had planned.",
            definitionNative = "Засидеться где-то по дороге — дольше, чем собирался.",
            example = "We must not tarry here, or we will miss the last ferry.",
            exampleNative = "Нам нельзя tarry здесь, иначе мы опоздаем на последний паром.",
            pos = "verb", semanticGroup = "travel_old_dwellings",
            fillInBlankExclusions = listOf(33721L, 33722L, 33723L, 33724L),
            fillInBlankDistractors = listOf("hurry", "rush", "hasten", "sprint", "accelerate", "speed", "race", "dash", "gallop", "scurry", "hustle", "bolt", "scamper", "trot", "scuttle", "zoom")),
    )
}
