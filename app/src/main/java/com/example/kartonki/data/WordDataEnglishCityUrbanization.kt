package com.example.kartonki.data

import com.example.kartonki.data.db.entity.WordEntity
import com.example.kartonki.data.db.entity.WordSetEntity

/**
 * English vocabulary — set 460.
 * Город: Районы и урбанизация (L3 / RARE + EPIC).
 *
 * Седьмой набор темы «Город». Дополняет:
 *   - 277 (L1) — заведения и улицы
 *   - 288 (L2) — общественные пространства, транспорт
 *   - 289 (L3) — муниципальные службы, планирование
 *   - 290 (L4) — урбанистика, градостроительство
 *   - 291 (L5) — теория города, антропология
 *   - 299 (L3 #2) — городской пейзаж, жильё, улицы
 *
 * Фокус — типы районов (slum, ghetto, barrio, inner city) и городская
 * иерархия / urban planning vocabulary (CBD, primate city, NIMBY/YIMBY,
 * anchor tenant, infill).
 */
object WordDataEnglishCityUrbanization {

    val sets = listOf(
        WordSetEntity(
            id = 460,
            name = "Город",
            description = "Типы районов и урбанизация: трущобы, джентрификация, деловой центр",
            languagePair = "en-ru",
            orderIndex = 460,
            topic = "Город",
            level = 3,
        ),
    )

    val words = listOf(

        // ── city_urbanization_districts (типы районов) ─────────────────────────
        WordEntity(
            id = 46001, original = "slum", transliteration = "[slʌm]", translation = "трущоба",
            definition = "A poor, run-down city area where people live in cramped, unsafe homes.",
            definitionNative = "Бедный, обветшалый район города, где люди живут в тесных и опасных жилищах.",
            example = "In the novel, a poor family shares one damp room in a crowded slum.",
            exampleNative = "В романе бедная семья ютится в одной сырой комнате в перенаселённой slum.",
            rarity = "RARE", setId = 460, languagePair = "en-ru", pos = "noun",
            semanticGroup = "city_urbanization_districts",
         fillInBlankExclusions = listOf(46002L, 46003L, 46004L, 46005L, 46006L),
            fillInBlankDistractors = listOf("business park", "shopping centre", "boulevard", "roundabout", "motorway", "car park", "marina", "playground", "stadium", "theme park", "golf course", "botanical garden", "nature reserve", "ski resort", "high street", "food court", "bus lane"),
            quizConflicts = listOf(46002L, 46003L, 46004L, 46007L, 46008L, 46015L)),
        WordEntity(
            id = 46002, original = "ghetto", transliteration = "[ˈɡetoʊ]", translation = "гетто",
            definition = "A district where one ethnic or social group is forced to live apart from others.",
            definitionNative = "Район, в котором одна этническая или социальная группа вынуждена жить отдельно.",
            example = "Centuries ago, Venice forced its Jewish residents to live in a closed ghetto.",
            exampleNative = "Много веков назад Венеция заставила своих жителей-евреев жить в закрытом ghetto.",
            rarity = "RARE", setId = 460, languagePair = "en-ru", pos = "noun",
            semanticGroup = "city_urbanization_districts",
         fillInBlankExclusions = listOf(46001L, 46003L, 46004L, 46005L, 46006L),
            quizConflicts = listOf(46008L, 46001L, 46003L, 46004L),
            fillInBlankDistractors = listOf("boulevard", "business park", "shopping centre", "high street", "city hall", "car park", "garden city", "skyscraper", "roundabout", "campus", "harbour", "market stall", "railway station", "seaport", "motorway", "office tower")),
        WordEntity(
            id = 46003, original = "barrio", transliteration = "[ˈbɑːrioʊ]", translation = "латиноамериканский квартал",
            definition = "An area of a US city where most people speak Spanish and share Latin roots.",
            definitionNative = "Часть города в США, где большинство говорит по-испански и хранит общие традиции.",
            example = "In this Los Angeles barrio, most families speak Spanish and the shops sell fresh tortillas.",
            exampleNative = "В этом barrio Лос-Анджелеса большинство семей говорит по-испански, а в магазинах продают свежие тортильи.",
            rarity = "RARE", setId = 460, languagePair = "en-ru", pos = "noun",
            semanticGroup = "city_urbanization_districts",
         fillInBlankExclusions = listOf(46001L, 46002L, 46004L, 46005L, 46006L),
            quizConflicts = listOf(46020L, 46001L, 46002L, 46004L, 46006L, 46007L),
            fillInBlankDistractors = listOf("skyscraper", "freeway", "ghost town", "business park", "car park", "city hall", "subway", "skyline", "roundabout", "golf course", "stadium", "penthouse", "footbridge", "marina", "lighthouse")),
        WordEntity(
            id = 46004, original = "inner city", transliteration = "[ˈɪnər ˈsɪti]", translation = "старые кварталы вокруг центра",
            definition = "The older, crowded part near the centre of a large town, often with lower incomes.",
            definitionNative = "Густонаселённая часть мегаполиса близ его сердца, где доходы людей часто невысоки.",
            example = "Old factories in the inner city, a short walk from the centre, are becoming flats.",
            exampleNative = "Старые фабрики в inner city, в двух шагах от центра, превращают в квартиры.",
            rarity = "RARE", setId = 460, languagePair = "en-ru", pos = "noun",
            semanticGroup = "city_urbanization_districts",
         fillInBlankExclusions = listOf(46001L, 46002L, 46003L, 46005L, 46006L),
            fillInBlankDistractors = listOf("countryside", "outer suburbs", "green belt", "commuter belt", "satellite town", "farmland", "nature reserve", "wilderness", "desert", "rainforest", "outback", "highlands", "wetlands", "mountain pass", "river delta", "jungle", "savannah"),
            quizConflicts = listOf(46017L, 46001L, 46002L, 46003L, 46005L, 46006L, 46007L, 46008L, 46015L)),
        WordEntity(
            id = 46005, original = "urban core", transliteration = "[ˈɜːrbən kɔːr]", translation = "ядро города",
            definition = "The dense middle of a town, where jobs and shops are packed together.",
            definitionNative = "Самая плотная часть в середине мегаполиса, где больше всего офисов и магазинов.",
            example = "The tallest towers stand in the urban core, while low houses fill the outskirts.",
            exampleNative = "Самые высокие башни стоят в urban core, а окраины заняты невысокими домами.",
            rarity = "RARE", setId = 460, languagePair = "en-ru", pos = "noun",
            semanticGroup = "city_urbanization_districts",
         fillInBlankExclusions = listOf(46001L, 46002L, 46003L, 46004L, 46006L),
            fillInBlankDistractors = listOf("suburbs", "countryside", "green belt", "commuter belt", "village green", "farmland", "hinterland", "nature reserve", "playground", "allotment", "wilderness", "marshland", "rainforest", "river delta", "wetlands", "outback", "meadow"),
            quizConflicts = listOf(46017L, 46018L, 46019L, 46004L)),
        WordEntity(
            id = 46006, original = "borough", transliteration = "[ˈbʌroʊ]", translation = "городской округ",
            definition = "One of the large areas that London or New York is divided into.",
            definitionNative = "Одна из крупных частей, на которые поделён Лондон или Нью-Йорк.",
            example = "Brooklyn is a borough of New York, and so is Queens.",
            exampleNative = "Бруклин — это borough Нью-Йорка, и Куинс тоже.",
            rarity = "RARE", setId = 460, languagePair = "en-ru", pos = "noun",
            semanticGroup = "city_urbanization_districts",
         fillInBlankExclusions = listOf(46001L, 46002L, 46003L, 46004L, 46005L),
            fillInBlankDistractors = listOf("skyscraper", "province", "village", "capital", "seaport", "harbour", "motorway", "railway station", "twin town", "museum", "monument", "colony", "continent", "kingdom", "shopping centre", "stadium", "power station"),
            quizConflicts = listOf(46017L, 46003L, 46004L)),

        // ── city_urbanization_housing (жильё и его модели) ─────────────────────
        WordEntity(
            id = 46007, original = "council estate", transliteration = "[ˈkaʊnsəl ɪˈsteɪt]", translation = "квартал муниципального жилья",
            definition = "A group of low-rent British homes built and let by the local authority.",
            definitionNative = "Группа недорогих домов в Британии, которые построила и сдаёт местная власть.",
            example = "Every block of flats on this council estate belongs to the local authority.",
            exampleNative = "Каждый многоквартирный дом в этом council estate принадлежит местным властям.",
            rarity = "RARE", setId = 460, languagePair = "en-ru", pos = "noun",
            semanticGroup = "city_urbanization_housing",
         fillInBlankExclusions = listOf(46008L, 46009L),
            quizConflicts = listOf(46020L, 46001L, 46003L, 46004L, 46008L),
            fillInBlankDistractors = listOf("trading estate", "retail park", "business park", "village green", "car park", "roundabout", "motorway", "playground", "golf course", "nature reserve", "racecourse", "football pitch", "beach", "runway", "cruise ship", "railway platform")),
        WordEntity(
            id = 46008, original = "housing project", transliteration = "[ˈhaʊzɪŋ ˈprɑːdʒekt]", translation = "комплекс социального жилья",
            definition = "A group of low-rent American flats paid for by the government.",
            definitionNative = "Группа недорогих домов в США: государство сдаёт там квартиры семьям с низким доходом.",
            example = "In Chicago, low-income families rent flats in a housing project run by the city.",
            exampleNative = "В Чикаго семьи с низким доходом снимают квартиры в housing project, которым управляет город.",
            rarity = "RARE", setId = 460, languagePair = "en-ru", pos = "noun",
            semanticGroup = "city_urbanization_housing",
         fillInBlankExclusions = listOf(46007L, 46009L),
            fillInBlankDistractors = listOf("shopping mall", "business park", "parking lot", "bus station", "food court", "power station", "courthouse", "public library", "country club", "football stadium", "theme park", "science museum", "freeway", "concert hall", "ski resort", "marina", "botanical garden"),
            quizConflicts = listOf(46001L, 46002L, 46004L, 46007L)),
        WordEntity(
            id = 46009, original = "garden city", transliteration = "[ˈɡɑːrdən ˈsɪti]", translation = "город-сад",
            definition = "A planned place with lots of green space, mixing country and urban life.",
            definitionNative = "Заранее спланированное поселение, где много зелени, а вокруг поля и фермы.",
            example = "Planners surrounded the homes in this garden city with parks, orchards and farms.",
            exampleNative = "Проектировщики окружили дома в этом garden city парками, фруктовыми садами и фермами.",
            rarity = "RARE", setId = 460, languagePair = "en-ru", pos = "noun",
            semanticGroup = "city_urbanization_housing",
         fillInBlankExclusions = listOf(46007L, 46008L),
            fillInBlankDistractors = listOf("business district", "shopping centre", "ring road", "car park", "ghost town", "industrial zone", "office tower", "railway station", "motorway", "seaport", "power station", "skyscraper", "airport terminal", "car factory", "football stadium", "night market", "underground station"),
            quizConflicts = listOf(46010L, 46011L)),

        // ── city_urbanization_satellite (пригороды и отдельные поселения) ─────
        WordEntity(
            id = 46010, original = "satellite town", transliteration = "[ˈsætəlaɪt taʊn]", translation = "город-спутник",
            definition = "A smaller place near a big city, closely tied to it but with its own jobs and services.",
            definitionNative = "Отдельное поселение возле мегаполиса: тесно с ним связано, но имеет свои предприятия и услуги.",
            example = "Thousands of workers travel daily from the satellite town to the big city nearby.",
            exampleNative = "Тысячи работников каждый день ездят из satellite town в соседний большой город.",
            rarity = "RARE", setId = 460, languagePair = "en-ru", pos = "noun",
            semanticGroup = "city_urbanization_satellite",
         fillInBlankExclusions = listOf(46011L, 46012L, 46013L),
            fillInBlankDistractors = listOf("city centre", "urban core", "business district", "ghost town", "metropolis", "megacity", "superblock", "central square", "shopping centre", "roundabout", "footbridge", "nature reserve", "desert island", "space station", "theme park", "ice rink", "skyscraper"),
            quizConflicts = listOf(46009L, 46011L, 46013L)),
        WordEntity(
            id = 46011, original = "bedroom community", transliteration = "[ˈbedruːm kəˈmjuːnəti]", translation = "спальный пригород",
            definition = "A quiet place outside a big city where people live but do not work.",
            definitionNative = "Тихое место у мегаполиса: тут живут, а работать ездят в центр.",
            example = "Every morning this quiet bedroom community empties as people commute to work in the city.",
            exampleNative = "Каждое утро этот тихий bedroom community пустеет: люди едут на работу в город.",
            rarity = "RARE", setId = 460, languagePair = "en-ru", pos = "noun",
            semanticGroup = "city_urbanization_satellite",
         fillInBlankExclusions = listOf(46010L, 46012L, 46013L),
            quizConflicts = listOf(46009L, 46010L),
            fillInBlankDistractors = listOf("business district", "financial district", "city centre", "ghost town", "shopping centre", "industrial zone", "office tower", "trade centre", "night market", "ski resort", "nature reserve", "art gallery", "desert island", "food court", "mining camp")),
        WordEntity(
            id = 46012, original = "ghost town", transliteration = "[ɡoʊst taʊn]", translation = "город-призрак",
            definition = "A place once full of people but now almost empty, often after the mines closed.",
            definitionNative = "Место, когда-то полное жителей, а теперь почти пустое — часто после закрытия шахт.",
            example = "When the gold ran out, everyone left and the place became a ghost town.",
            exampleNative = "Когда золото кончилось, все уехали, и это место стало ghost town.",
            rarity = "RARE", setId = 460, languagePair = "en-ru", pos = "noun",
            semanticGroup = "city_urbanization_satellite",
         fillInBlankExclusions = listOf(46010L, 46011L, 46013L),
            fillInBlankDistractors = listOf("boomtown", "capital city", "satellite town", "garden city", "megacity", "metropolis", "market town", "port city", "business district", "financial hub", "housing estate", "superblock", "shopping centre", "seaport", "bus terminal")),
        WordEntity(
            id = 46013, original = "boomtown", transliteration = "[ˈbuːmtaʊn]", translation = "бурно растущий город",
            definition = "A small place that suddenly grows fast because of oil, gold, or new industry.",
            definitionNative = "Небольшое место, куда вдруг хлынули люди из-за нефти, золота или новой отрасли.",
            example = "Oil was found here, and within a year the sleepy village became a boomtown.",
            exampleNative = "Здесь нашли нефть, и за год сонная деревня превратилась в boomtown.",
            rarity = "RARE", setId = 460, languagePair = "en-ru", pos = "noun",
            semanticGroup = "city_urbanization_satellite",
         fillInBlankExclusions = listOf(46010L, 46011L, 46012L),
            fillInBlankDistractors = listOf("ghost town", "bedroom community", "hamlet", "fishing village", "food desert", "nature reserve", "national park", "holiday camp", "campsite", "wildlife park", "monastery", "golf course", "ski resort", "beach resort", "graveyard", "castle", "lighthouse"),
            quizConflicts = listOf(46010L)),

        // ── city_urbanization_growth (динамика и доступность) ──────────────────
        WordEntity(
            id = 46014, original = "gentrifier", transliteration = "[ˈdʒentrɪfaɪər]", translation = "джентрификатор",
            definition = "A wealthier newcomer whose arrival pushes long-time poorer residents out of an area.",
            definitionNative = "Более богатый новосёл, чьё появление вытесняет давних небогатых жителей квартала.",
            example = "Locals called the wealthy newcomer a gentrifier because rents rose after he moved in.",
            exampleNative = "Местные назвали состоятельного новичка gentrifier, потому что после его переезда выросла аренда.",
            rarity = "RARE", setId = 460, languagePair = "en-ru", pos = "noun",
            semanticGroup = "city_urbanization_growth",
         fillInBlankExclusions = listOf(46015L, 46016L),
            fillInBlankDistractors = listOf("squatter", "commuter", "lodger", "caretaker", "villager", "pedestrian", "cyclist", "pensioner", "tourist", "nomad", "hermit", "farmer", "bricklayer", "plumber", "gardener", "street cleaner", "bus driver", "vegetarian")),
        WordEntity(
            id = 46015, original = "food desert", transliteration = "[fuːd ˈdezərt]", translation = "продовольственная пустыня",
            definition = "A poor area with no nearby shops selling fresh fruit, vegetables, or healthy meals.",
            definitionNative = "Бедный квартал без ближайших магазинов со свежими фруктами, овощами и здоровой едой.",
            example = "With no supermarket for miles, our neighbourhood is a real food desert: nobody sells fresh fruit.",
            exampleNative = "На много километров вокруг нет ни одного супермаркета: наш район — настоящий food desert, без свежих фруктов.",
            rarity = "RARE", setId = 460, languagePair = "en-ru", pos = "noun",
            semanticGroup = "city_urbanization_growth",
         fillInBlankExclusions = listOf(46014L, 46016L),
            fillInBlankDistractors = listOf("food market", "food court", "shopping centre", "market square", "retail park", "garden centre", "transport hub", "trading hub", "boomtown", "tourist magnet", "food festival", "food factory", "food chain", "health resort", "vegetable garden", "culinary school", "restaurant chain", "seaport"),
            quizConflicts = listOf(46001L, 46004L)),
        WordEntity(
            id = 46016, original = "bikeability", transliteration = "[ˌbaɪkəˈbɪləti]", translation = "удобство для велосипедистов",
            definition = "How safe and easy it is to get around a town on two wheels.",
            definitionNative = "Насколько легко и безопасно ездить по улицам на двух колёсах.",
            example = "New cycle lanes have greatly improved the city's bikeability.",
            exampleNative = "Новые велодорожки заметно улучшили bikeability города.",
            rarity = "EPIC", setId = 460, languagePair = "en-ru", pos = "noun",
            semanticGroup = "city_urbanization_growth",
         fillInBlankExclusions = listOf(46014L, 46015L),
            fillInBlankDistractors = listOf("street lighting", "water supply", "drainage", "recycling", "nightlife", "population", "birth rate", "harbour", "coastline", "altitude", "cuisine", "literacy", "broadband", "history", "orchestra", "football team", "dialect")),

        // ── city_urbanization_hierarchy (иерархия городов) ─────────────────────
        WordEntity(
            id = 46017, original = "central business district", transliteration = "[ˈsentrəl ˈbɪznəs ˈdɪstrɪkt]", translation = "центральный деловой район",
            definition = "The dense downtown zone with banks, offices, and tall corporate towers.",
            definitionNative = "Плотно застроенная часть города с банками, офисами и высокими корпоративными башнями.",
            example = "Office towers and banks fill the central business district, which is nearly empty at night.",
            exampleNative = "Офисные башни и банки заполняют central business district, который ночью почти пуст.",
            rarity = "EPIC", setId = 460, languagePair = "en-ru", pos = "noun",
            semanticGroup = "city_urbanization_hierarchy",
         fillInBlankExclusions = listOf(46018L, 46019L, 46020L),
            fillInBlankDistractors = listOf("residential suburb", "bedroom community", "housing estate", "garden city", "green belt", "university campus", "museum quarter", "village green", "fishing village", "botanical garden", "nature reserve", "seaside promenade", "children's playground", "caravan park", "countryside", "farmland"),
            quizConflicts = listOf(46019L, 46004L, 46005L, 46006L)),
        WordEntity(
            id = 46018, original = "primate city", transliteration = "[ˈpraɪmət ˈsɪti]", translation = "доминирующий город страны",
            definition = "A country's leading urban centre, far larger and stronger than any other there.",
            definitionNative = "Крупнейший населённый пункт государства, в разы больше и влиятельнее всех остальных.",
            example = "Thailand has one primate city: Bangkok is many times larger than any other.",
            exampleNative = "В Таиланде один primate city: Бангкок во много раз больше любого другого.",
            rarity = "EPIC", setId = 460, languagePair = "en-ru", pos = "noun",
            semanticGroup = "city_urbanization_hierarchy",
         fillInBlankExclusions = listOf(46017L, 46019L, 46020L),
            fillInBlankDistractors = listOf("satellite town", "garden city", "ghost town", "bedroom community", "border town", "market town", "mining town", "university town", "twin town", "county town", "superblock", "suburb", "fishing village", "seaside resort", "holiday island", "ski resort", "floating market"),
            quizConflicts = listOf(46019L, 46005L)),
        WordEntity(
            id = 46019, original = "global city", transliteration = "[ˈɡloʊbəl ˈsɪti]", translation = "глобальный город",
            definition = "A major hub like London or Tokyo where world finance and culture meet.",
            definitionNative = "Крупный узел вроде Лондона или Токио, где сходятся мировые финансы и культура.",
            example = "As a global city, London shapes finance and culture far beyond Britain.",
            exampleNative = "Как global city, Лондон влияет на финансы и культуру далеко за пределами Британии.",
            rarity = "EPIC", setId = 460, languagePair = "en-ru", pos = "noun",
            semanticGroup = "city_urbanization_hierarchy",
         fillInBlankExclusions = listOf(46017L, 46018L, 46020L),
            fillInBlankDistractors = listOf("satellite town", "ghost town", "garden city", "bedroom community", "market town", "county town", "border town", "university town", "mining town", "suburb", "superblock", "food desert", "village", "hamlet", "fishing port", "seaside resort", "ski resort", "farming community"),
            quizConflicts = listOf(46017L, 46018L, 46005L)),
        WordEntity(
            id = 46020, original = "superblock", transliteration = "[ˈsuːpərblɑːk]", translation = "суперквартал",
            definition = "A group of streets closed to through traffic, so people can walk freely there.",
            definitionNative = "Несколько улиц, закрытых для сквозного движения, где пешеходы гуляют свободно.",
            example = "Cars must drive around the superblock, so children can play in its inner streets.",
            exampleNative = "Машины обязаны объезжать superblock, поэтому на его внутренних улицах могут играть дети.",
            rarity = "EPIC", setId = 460, languagePair = "en-ru", pos = "noun",
            semanticGroup = "city_urbanization_hierarchy",
         fillInBlankExclusions = listOf(46017L, 46018L, 46019L),
            fillInBlankDistractors = listOf("motorway", "flyover", "ring road", "bus lane", "car park", "skyscraper", "office tower", "petrol station", "bus station", "footbridge", "tunnel", "railway line", "football stadium", "seaport", "power station", "museum", "lighthouse", "cable car"),
            quizConflicts = listOf(46003L, 46007L)),

        // ── city_urbanization_planning (политика и инструменты) ────────────────
        WordEntity(
            id = 46021, original = "NIMBY", transliteration = "[ˈnɪmbi]", translation = "противник застройки по соседству",
            definition = "A resident who welcomes new buildings in theory but fights them next door.",
            definitionNative = "Человек, который согласен на новые дома где угодно, только не возле своего.",
            example = "He wants new homes built, but never near his own, so neighbours call him a NIMBY.",
            exampleNative = "Он за новые дома, но только не рядом со своим, поэтому соседи зовут его NIMBY.",
            rarity = "EPIC", setId = 460, languagePair = "en-ru", pos = "noun",
            semanticGroup = "city_urbanization_planning",
         fillInBlankExclusions = listOf(46022L, 46023L, 46024L, 46025L),
            fillInBlankDistractors = listOf("YIMBY", "landlord", "tenant", "squatter", "lodger", "commuter", "caretaker", "bricklayer", "pedestrian", "cyclist", "tourist", "nomad", "globetrotter", "workaholic", "vegetarian", "bookworm", "night owl", "hitchhiker")),
        WordEntity(
            id = 46022, original = "YIMBY", transliteration = "[ˈjɪmbi]", translation = "сторонник застройки по соседству",
            definition = "Someone who is happy to see more homes built in their own area.",
            definitionNative = "Человек, который рад новым домам даже на собственной улице.",
            example = "Unlike her neighbours, she welcomes new flats on her street: she is a true YIMBY.",
            exampleNative = "В отличие от соседей, она рада новым квартирам на своей улице: она настоящая YIMBY.",
            rarity = "EPIC", setId = 460, languagePair = "en-ru", pos = "noun",
            semanticGroup = "city_urbanization_planning",
         fillInBlankExclusions = listOf(46021L, 46023L, 46024L, 46025L),
            fillInBlankDistractors = listOf("NIMBY", "squatter", "lodger", "commuter", "caretaker", "bricklayer", "pedestrian", "cyclist", "tourist", "nomad", "hermit", "pessimist", "vegetarian", "globetrotter", "bookworm", "night owl", "workaholic", "perfectionist")),
        WordEntity(
            id = 46023, original = "anchor tenant", transliteration = "[ˈæŋkər ˈtenənt]", translation = "якорный арендатор",
            definition = "A big, well-known shop in a shopping centre that draws customers to the smaller ones.",
            definitionNative = "Крупный известный магазин в торговом центре: он привлекает покупателей и к соседям.",
            example = "The big supermarket is the anchor tenant, drawing shoppers to the whole centre.",
            exampleNative = "Большой супермаркет — это anchor tenant: он привлекает покупателей во весь торговый центр.",
            rarity = "EPIC", setId = 460, languagePair = "en-ru", pos = "noun",
            semanticGroup = "city_urbanization_planning",
         fillInBlankExclusions = listOf(46021L, 46022L, 46024L, 46025L),
            fillInBlankDistractors = listOf("corner shop", "market stall", "pop-up shop", "food court", "car park", "loading bay", "shop assistant", "security guard", "estate agent", "lodger", "delivery driver", "night watchman", "window display", "vending machine", "shopping trolley", "fire exit", "escalator", "building site")),
        WordEntity(
            id = 46024, original = "infill", transliteration = "[ˈɪnfɪl]", translation = "уплотнительная застройка",
            definition = "Building new homes on empty land between existing ones.",
            definitionNative = "Возведение новых домов на пустых участках между уже стоящими зданиями.",
            example = "Building houses in the gaps between old ones is called infill, and it saves farmland.",
            exampleNative = "Строительство домов в промежутках между старыми называется infill, и оно сберегает поля.",
            rarity = "EPIC", setId = 460, languagePair = "en-ru", pos = "noun",
            semanticGroup = "city_urbanization_planning",
         fillInBlankExclusions = listOf(46021L, 46022L, 46023L, 46025L),
            fillInBlankDistractors = listOf("sprawl", "demolition", "zoning", "renovation", "restoration", "eviction", "excavation", "landscaping", "scaffolding", "paving", "drainage", "insulation", "plumbing", "maintenance", "decoration", "commuting", "farming", "recycling"),
            quizConflicts = listOf(46025L)),
        WordEntity(
            id = 46025, original = "ribbon development", transliteration = "[ˈrɪbən dɪˈveləpmənt]", translation = "ленточная застройка",
            definition = "A long, thin line of houses built only along a main road, with empty land behind.",
            definitionNative = "Длинная узкая полоса домов вдоль главной дороги, с пустой землёй позади.",
            example = "Planners call it ribbon development when houses are built only along a main road.",
            exampleNative = "Когда дома строят только вдоль главной дороги, проектировщики называют это ribbon development.",
            rarity = "EPIC", setId = 460, languagePair = "en-ru", pos = "noun",
            semanticGroup = "city_urbanization_planning",
         fillInBlankExclusions = listOf(46021L, 46022L, 46023L, 46024L),
            fillInBlankDistractors = listOf("urban renewal", "urban decay", "land reclamation", "rent control", "town twinning", "traffic congestion", "public transport", "property tax", "waste disposal", "landscape gardening", "interior design", "water treatment", "coastal erosion", "soil erosion", "river pollution", "crop rotation", "forest management", "mass tourism", "home insurance"),
            quizConflicts = listOf(46024L)),
    )
}
