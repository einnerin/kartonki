package com.example.kartonki.data

import com.example.kartonki.data.db.entity.WordEntity
import com.example.kartonki.data.db.entity.WordSetEntity

/**
 * English vocabulary — Праздники и традиции (level 3, углублённый / B2).
 *
 * Set 372: «Праздники и традиции: углублённый» — конкретные праздники
 * (Рождество, Хэллоуин, Пасха, Благодарение, день рождения), обряды и
 * жизненные вехи (свадьба, выпускной, baby shower, новоселье),
 * традиционные обычаи (тост, фейерверк, парад, семейная встреча).
 *
 * Распределение редкости: 13 RARE + 12 EPIC — два смежных уровня (B2→C1).
 *
 * Дополняет существующие сеты темы «Праздники и традиции»:
 *   - Set 370 (WordDataEnglishHolidaysL1.kt) — L1 COMMON/UNCOMMON (параллельная разработка).
 *   - Set 371 (WordDataEnglishHolidaysL2.kt) — L2 UNCOMMON/RARE (параллельная разработка).
 *
 * Слова выбраны так, чтобы не пересекаться со всем corpus'ом по теме
 * (parade/toast/fireworks/costume/wedding/graduation/reunion есть в других
 * темах — set 202 «Культура и искусство», set 285 «Семья» — но это разные
 * темы, политика проекта это разрешает).
 *
 * SemanticGroups (5 × 5):
 *   holidays_christmas   — Christmas, Christmas Eve, mistletoe, carol, advent
 *   holidays_halloween   — Halloween, costume, jack-o'-lantern, trick-or-treat, haunted house
 *   holidays_seasonal    — Easter, Thanksgiving, New Year's Eve, Valentine's Day, Independence Day
 *   holidays_milestones  — wedding, graduation, baby shower, retirement party, housewarming
 *   holidays_traditions  — toast, fireworks, parade, family reunion, white elephant gift
 *
 * Все слова помечены isFillInBlankSafe = false: FILL_IN_BLANK для них отключён,
 * пока LLM-pipeline не пройдёт по набору и не проставит fillInBlankExclusions.
 *
 * Word IDs: 37201..37225 (setId × 100 + position).
 */
object WordDataEnglishHolidaysL3 {

    val sets: List<WordSetEntity> = listOf(
        WordSetEntity(
            id = 372, languagePair = "en-ru", orderIndex = 372,
            name = "Праздники и традиции",
            description = "Углублённый: конкретные праздники, обряды, обычаи, юбилеи",
            topic = "Праздники и традиции", level = 3,
        ),
    )

    val words: List<WordEntity> = listOf(

        // ── holidays_christmas (5) — Рождество и сопутствующие реалии ──────

        WordEntity(id = 37201, setId = 372, languagePair = "en-ru", rarity = "RARE",
            original = "Christmas", transliteration = "[ˈkrɪsməs]", translation = "Рождество",
            definition = "The big winter celebration on December 25 with a tree, gifts and family dinner.",
            definitionNative = "Большой зимний праздник 25 декабря — с ёлкой, подарками и семейным ужином.",
            example = "Children hope Santa Claus will bring them lots of presents this Christmas.",
            exampleNative = "Дети надеются, что на это Christmas Санта-Клаус принесёт им много подарков.",
            pos = "noun", semanticGroup = "holidays_christmas", fillInBlankExclusions = listOf(37202L, 37203L, 37204L, 37205L, 37206L, 37211L, 37212L, 37213L, 37214L, 37215L),
            fillInBlankDistractors = listOf("Easter", "Halloween", "Thanksgiving", "Valentine's Day", "Independence Day", "April Fools' Day", "Mother's Day", "Father's Day", "Passover", "Ramadan", "Labour Day", "August", "July", "October", "September", "May"),
            quizConflicts = listOf(37202L, 37213L, 37205L)),

        WordEntity(id = 37202, setId = 372, languagePair = "en-ru", rarity = "RARE",
            original = "Christmas Eve", transliteration = "[ˈkrɪsməs iv]", translation = "канун Рождества / сочельник",
            definition = "The evening before December 25 — when families gather and children wait for gifts.",
            definitionNative = "Вечер перед 25 декабря — родные собираются, дети ждут подарков.",
            example = "On Christmas Eve, the twenty-fourth of December, children hang up their stockings for Santa.",
            exampleNative = "В Christmas Eve, двадцать четвёртого декабря, дети развешивают чулки для Санты.",
            pos = "noun", semanticGroup = "holidays_christmas", fillInBlankExclusions = listOf(37201L, 37203L, 37204L, 37205L, 37206L, 37211L, 37212L, 37213L, 37214L, 37215L),
            fillInBlankDistractors = listOf("New Year's Eve", "Halloween", "Thanksgiving", "Easter Sunday", "Valentine's Day", "Independence Day", "Good Friday", "Boxing Day", "St Patrick's Day", "Mother's Day", "Father's Day", "April Fools' Day", "Bastille Day", "Palm Sunday", "Labour Day", "Memorial Day"),
            quizConflicts = listOf(37201L, 37213L, 37205L)),

        WordEntity(id = 37203, setId = 372, languagePair = "en-ru", rarity = "EPIC",
            original = "mistletoe", transliteration = "[ˈmɪsəlˌtoʊ]", translation = "омела",
            definition = "A green plant with white berries hung at doorways — couples kiss under it.",
            definitionNative = "Зелёное растение с белыми ягодами над дверью — под ним по обычаю целуются.",
            example = "By tradition, couples kiss under the mistletoe, a plant with white berries, at Christmas.",
            exampleNative = "По традиции на Рождество влюблённые целуются под mistletoe — растением с белыми ягодами.",
            pos = "noun", semanticGroup = "holidays_christmas", fillInBlankExclusions = listOf(37201L, 37202L, 37204L, 37205L),
            fillInBlankDistractors = listOf("holly", "ivy", "poinsettia", "heather", "fern", "thistle", "nettle", "lavender", "clover", "bamboo", "cactus", "sunflower", "tulip", "dandelion", "basil", "parsley", "seaweed")),

        WordEntity(id = 37204, setId = 372, languagePair = "en-ru", rarity = "RARE",
            original = "carol", transliteration = "[ˈkærəl]", translation = "рождественская песня",
            definition = "A cheerful song people sing in groups around the time of December 25.",
            definitionNative = "Радостный напев — его исполняют хором в конце декабря, ходя от дома к дому.",
            example = "Silent Night is a carol that choirs sing in churches every Christmas.",
            exampleNative = "«Тихая ночь» — это carol, которую хоры каждое Рождество поют в церквях.",
            pos = "noun", semanticGroup = "holidays_christmas", fillInBlankExclusions = listOf(37201L, 37202L, 37203L, 37205L),
            fillInBlankDistractors = listOf("waltz", "polka", "tango", "symphony", "concerto", "sonata", "jingle", "limerick", "nursery rhyme", "national anthem", "military march", "ballet", "comedy", "riddle", "proverb", "fairy tale", "tongue-twister")),

        WordEntity(id = 37205, setId = 372, languagePair = "en-ru", rarity = "EPIC",
            original = "advent", transliteration = "[ˈædˌvɛnt]", translation = "адвент (предрождественский период)",
            definition = "The four weeks before December 25 — kids open one tiny door each morning.",
            definitionNative = "Четыре недели перед 25 декабря — дети открывают по дверце каждое утро.",
            example = "Each morning in December, children open a little door on their advent calendar.",
            exampleNative = "Каждое утро в декабре дети открывают маленькую дверцу на своём advent-календаре.",
            pos = "noun", semanticGroup = "holidays_christmas", fillInBlankExclusions = listOf(37201L, 37202L, 37203L, 37204L, 37206L, 37211L),
            fillInBlankDistractors = listOf("wedding", "harvest", "school", "exam", "desk", "football", "fashion", "garden", "racing", "concert", "fishing", "university", "theatre", "tax", "pocket", "sports", "moon"),
            quizConflicts = listOf(37201L, 37202L)),

        // ── holidays_halloween (5) — Хэллоуин и его атрибуты ───────────────

        WordEntity(id = 37206, setId = 372, languagePair = "en-ru", rarity = "RARE",
            original = "Halloween", transliteration = "[ˌhæloʊˈin]", translation = "Хэллоуин",
            definition = "An autumn evening on October 31 with spooky costumes and pumpkin decorations.",
            definitionNative = "Осенний вечер 31 октября — со страшными костюмами и тыквенным декором.",
            example = "On Halloween, children dress up as witches and ghosts and ask neighbours for sweets.",
            exampleNative = "На Halloween дети наряжаются ведьмами и привидениями и просят у соседей сладости.",
            pos = "noun", semanticGroup = "holidays_halloween", fillInBlankExclusions = listOf(37201L, 37202L, 37207L, 37208L, 37210L, 37211L, 37212L, 37213L, 37214L, 37215L),
            fillInBlankDistractors = listOf("New Year's Eve", "Christmas Day", "Thanksgiving", "Valentine's Day", "Independence Day", "Ash Wednesday", "Good Friday", "Boxing Day", "St Patrick's Day", "Mother's Day", "Father's Day", "Bastille Day", "Palm Sunday", "Labour Day", "Memorial Day"),
            quizConflicts = listOf(37208L, 37209L, 37210L, 37207L)),

        WordEntity(id = 37207, setId = 372, languagePair = "en-ru", rarity = "RARE",
            original = "disguise", transliteration = "[dɪsˈɡaɪz]", translation = "маскировка / маскарадный наряд",
            definition = "Clothes or a mask that hide who you are — for fun or as a prank.",
            definitionNative = "Одежда или накладная борода, скрывающая, кто ты, — для забавы или розыгрыша.",
            example = "The actor wore a fake beard as a disguise so that fans would not recognise him.",
            exampleNative = "Актёр носил накладную бороду как disguise, чтобы поклонники его не узнали.",
            pos = "noun", semanticGroup = "holidays_halloween", fillInBlankExclusions = listOf(37208L, 37210L),
            fillInBlankDistractors = listOf("souvenir", "trophy", "decoration", "toy", "prize", "medal", "necklace", "ribbon", "wreath", "lantern", "candle", "greeting", "reward", "bookmark", "pillow", "blanket", "hobby"),
            quizConflicts = listOf(37206L)),

        WordEntity(id = 37208, setId = 372, languagePair = "en-ru", rarity = "EPIC",
            original = "jack-o'-lantern", transliteration = "[ˈʤækəˌlæntərn]", translation = "тыква-фонарь",
            definition = "A pumpkin with a scary face cut into it — lit by a candle in October.",
            definitionNative = "Большой оранжевый овощ с вырезанной страшной рожицей и свечой внутри — на 31 октября.",
            example = "Dad cut a scary face in a pumpkin, put a candle inside and made a jack-o'-lantern.",
            exampleNative = "Папа вырезал в тыкве страшную рожицу, поставил внутрь свечу и сделал jack-o'-lantern.",
            pos = "noun", semanticGroup = "holidays_halloween", fillInBlankExclusions = listOf(37206L, 37207L, 37210L),
            fillInBlankDistractors = listOf("snowman", "wreath", "gingerbread house", "Christmas cracker", "birthday cake", "bouquet", "paper crown", "bonfire", "campfire", "sandcastle", "birdhouse", "teddy bear", "rocking horse", "kite", "fruit salad", "necklace", "tent"),
            quizConflicts = listOf(37209L, 37206L)),

        WordEntity(id = 37209, setId = 372, languagePair = "en-ru", rarity = "EPIC",
            original = "trick-or-treat", transliteration = "[ˈtrɪk ɔr trit]", translation = "сладость или гадость",
            definition = "What children shout at the door on October 31 to get sweets from neighbours.",
            definitionNative = "Возглас детей у двери 31 октября — чтобы соседи дали им конфет.",
            example = "On Halloween, kids in masks ring the doorbell and shout trick-or-treat to get sweets.",
            exampleNative = "На Хэллоуин дети в масках звонят в дверь и кричат trick-or-treat, чтобы получить конфеты.",
            pos = "phrase", semanticGroup = "holidays_halloween",
            fillInBlankDistractors = listOf("happy birthday", "happy anniversary", "happy new year", "congratulations", "bon voyage", "bon appétit", "get well soon", "good night", "good morning", "sweet dreams", "bless you", "good luck", "well done", "see you later", "cheers", "encore", "excuse me"),
            quizConflicts = listOf(37208L, 37206L)),

        WordEntity(id = 37210, setId = 372, languagePair = "en-ru", rarity = "EPIC",
            original = "haunted house", transliteration = "[ˈhɔntəd haʊs]", translation = "дом с привидениями",
            definition = "A spooky place — real or pretend — where people scream and laugh together.",
            definitionNative = "Жуткое место — настоящее или игрушечное, — где люди визжат и смеются вместе.",
            example = "At the fair, we screamed when a ghost jumped out in the haunted house.",
            exampleNative = "На ярмарке мы закричали, когда в haunted house выскочило привидение.",
            pos = "noun", semanticGroup = "holidays_halloween", fillInBlankExclusions = listOf(37206L, 37207L, 37208L, 37223L),
            fillInBlankDistractors = listOf("bouncy castle", "petting zoo", "ticket office", "food court", "ice rink", "gift shop", "flower market", "beer tent", "toy shop", "art gallery", "first-aid tent", "coffee shop", "swimming pool", "car park", "shooting gallery", "bakery stall", "tea room"),
            quizConflicts = listOf(37206L)),

        // ── holidays_seasonal (5) — Сезонные праздники ─────────────────────

        WordEntity(id = 37211, setId = 372, languagePair = "en-ru", rarity = "RARE",
            original = "Easter", transliteration = "[ˈistər]", translation = "Пасха",
            definition = "A spring holiday with painted eggs, chocolate bunnies and baskets for children.",
            definitionNative = "Весенний праздник — с крашеными яйцами, шоколадными зайцами и корзинками.",
            example = "At Easter, children paint eggs and look for chocolate bunnies in the garden.",
            exampleNative = "На Easter дети красят яйца и ищут в саду шоколадных кроликов.",
            pos = "noun", semanticGroup = "holidays_seasonal", fillInBlankExclusions = listOf(37212L, 37213L, 37214L, 37215L),
            fillInBlankDistractors = listOf("Christmas", "Halloween", "Thanksgiving", "Hanukkah", "New Year", "Diwali", "Purim", "Eid", "Epiphany", "Yom Kippur", "Midsummer", "Oktoberfest", "Hogmanay", "Sukkot", "Burns Night", "Bonfire Night")),

        WordEntity(id = 37212, setId = 372, languagePair = "en-ru", rarity = "RARE",
            original = "Thanksgiving", transliteration = "[ˈθæŋksˌgɪvɪŋ]", translation = "День благодарения",
            definition = "An American autumn feast with turkey, pie and a big family dinner table.",
            definitionNative = "Американский осенний пир — с индейкой, пирогом и большим семейным столом.",
            example = "Every November, American families gather for roast turkey and pumpkin pie on Thanksgiving.",
            exampleNative = "Каждый ноябрь американские семьи собираются на Thanksgiving за жареной индейкой и тыквенным пирогом.",
            pos = "noun", semanticGroup = "holidays_seasonal", fillInBlankExclusions = listOf(37201L, 37202L, 37206L, 37211L, 37213L, 37214L, 37215L),
            fillInBlankDistractors = listOf("New Year's Eve", "Christmas Day", "Halloween", "Valentine's Day", "Independence Day", "Easter Sunday", "May Day", "Good Friday", "Boxing Day", "St Patrick's Day", "Mother's Day", "Father's Day", "April Fools' Day", "Bastille Day", "Palm Sunday", "Labour Day", "Memorial Day"),
            quizConflicts = listOf(37224L, 37215L)),

        WordEntity(id = 37213, setId = 372, languagePair = "en-ru", rarity = "RARE",
            original = "New Year's Eve", transliteration = "[nu ˈjɪrz iv]", translation = "канун Нового года",
            definition = "The party night on December 31 — people count down and clink glasses.",
            definitionNative = "Праздничная ночь 31 декабря — отсчитывают секунды и чокаются бокалами.",
            example = "On New Year's Eve, we count down the last seconds of December and watch fireworks.",
            exampleNative = "В New Year's Eve мы отсчитываем последние секунды декабря и смотрим салют.",
            pos = "noun", semanticGroup = "holidays_seasonal", fillInBlankExclusions = listOf(37201L, 37202L, 37206L, 37211L, 37212L, 37214L, 37215L),
            fillInBlankDistractors = listOf("Christmas Eve", "Halloween", "Thanksgiving", "Valentine's Day", "Independence Day", "Easter Sunday", "Good Friday", "Boxing Day", "St Patrick's Day", "Mother's Day", "Father's Day", "April Fools' Day", "Bastille Day", "Palm Sunday", "Labour Day", "Memorial Day"),
            quizConflicts = listOf(37201L, 37202L, 37222L)),

        WordEntity(id = 37214, setId = 372, languagePair = "en-ru", rarity = "RARE",
            original = "Valentine's Day", transliteration = "[ˈvæləntaɪnz deɪ]", translation = "День святого Валентина",
            definition = "A February celebration of love — people give cards, roses and chocolate hearts.",
            definitionNative = "Февральский праздник влюблённых — с открытками, розами и шоколадными сердечками.",
            example = "Every February, he buys his girlfriend red roses and a heart-shaped card for Valentine's Day.",
            exampleNative = "Каждый февраль он покупает своей девушке на Valentine's Day красные розы и открытку в форме сердца.",
            pos = "noun", semanticGroup = "holidays_seasonal", fillInBlankExclusions = listOf(37201L, 37202L, 37206L, 37211L, 37212L, 37213L, 37215L),
            fillInBlankDistractors = listOf("Christmas Eve", "New Year's Eve", "Halloween", "Thanksgiving", "Independence Day", "Easter Sunday", "May Day", "Good Friday", "Boxing Day", "St Patrick's Day", "Mother's Day", "Father's Day", "April Fools' Day", "Bastille Day", "Palm Sunday", "Labour Day", "Memorial Day")),

        WordEntity(id = 37215, setId = 372, languagePair = "en-ru", rarity = "EPIC",
            original = "Independence Day", transliteration = "[ˌɪndɪˈpɛndəns deɪ]", translation = "День независимости",
            definition = "The summer holiday on July 4 — Americans celebrate with parades and fireworks.",
            definitionNative = "Летний праздник 4 июля — американцы отмечают парадами и фейерверками.",
            example = "Americans celebrate Independence Day on the fourth of July with parades and fireworks.",
            exampleNative = "Американцы отмечают Independence Day четвёртого июля парадами и фейерверками.",
            pos = "noun", semanticGroup = "holidays_seasonal", fillInBlankExclusions = listOf(37201L, 37202L, 37206L, 37211L, 37212L, 37213L, 37214L),
            fillInBlankDistractors = listOf("Christmas Eve", "New Year's Eve", "Halloween", "Thanksgiving", "Valentine's Day", "Easter Sunday", "May Day", "Good Friday", "Boxing Day", "St Patrick's Day", "Mother's Day", "Father's Day", "April Fools' Day", "Palm Sunday", "Labour Day", "Memorial Day"),
            quizConflicts = listOf(37212L, 37222L, 37223L)),

        // ── holidays_milestones (5) — Жизненные вехи и торжества ───────────

        WordEntity(id = 37216, setId = 372, languagePair = "en-ru", rarity = "RARE",
            original = "wedding", transliteration = "[ˈwedɪŋ]", translation = "свадьба",
            definition = "The day a couple promises to share their lives — with rings, vows and guests.",
            definitionNative = "День, когда двое обещают делить жизнь — с кольцами, клятвами и гостями.",
            example = "At the wedding, the bride threw her flowers to the girls behind her.",
            exampleNative = "На wedding невеста бросила букет девушкам, стоявшим позади.",
            pos = "noun", semanticGroup = "holidays_milestones", fillInBlankExclusions = listOf(37217L, 37218L, 37219L, 37220L),
            fillInBlankDistractors = listOf("graduation", "housewarming", "retirement party", "farewell party", "baptism", "reunion", "coronation", "picnic", "concert", "audition", "interview", "trial", "lecture", "exam", "driving test", "yoga class", "book launch")),

        WordEntity(id = 37217, setId = 372, languagePair = "en-ru", rarity = "RARE",
            original = "commencement", transliteration = "[kəˈmɛnsmənt]", translation = "церемония вручения дипломов",
            definition = "The formal ceremony at the end of university — students in robes walk across the stage.",
            definitionNative = "Праздник в конце учёбы в университете — студенты в мантиях по очереди выходят на сцену.",
            example = "At the university commencement, students in gowns and square caps received their diplomas.",
            exampleNative = "На университетском commencement студенты в мантиях и квадратных шапочках получили дипломы.",
            pos = "noun", semanticGroup = "holidays_milestones", fillInBlankExclusions = listOf(37216L, 37218L, 37219L, 37220L),
            fillInBlankDistractors = listOf("picnic", "concert", "barbecue", "regatta", "debate", "quiz", "lecture", "seminar", "rehearsal", "workshop", "audition", "auction", "marathon", "strike", "bake sale", "housewarming"),
            quizConflicts = listOf(37219L)),

        WordEntity(id = 37218, setId = 372, languagePair = "en-ru", rarity = "EPIC",
            original = "baby shower", transliteration = "[ˈbeɪbi ˈʃaʊər]", translation = "вечеринка перед рождением ребёнка",
            definition = "A party before a birth — friends bring small gifts for the parents-to-be.",
            definitionNative = "Праздник для будущей мамы — подруги дарят пелёнки, игрушки и крошечные носочки.",
            example = "A month before the birth, friends brought tiny socks and toys to her baby shower.",
            exampleNative = "За месяц до родов подруги принесли на её baby shower крошечные носочки и игрушки.",
            pos = "noun", semanticGroup = "holidays_milestones", fillInBlankExclusions = listOf(37216L, 37217L, 37219L, 37220L, 37224L),
            quizConflicts = listOf(37219L, 37220L),
            fillInBlankDistractors = listOf("retirement party", "graduation ceremony", "school reunion", "book launch", "poetry reading", "art exhibition", "job interview", "driving test", "piano lesson", "yoga class", "cooking class", "language exam", "court hearing", "chess match", "football match")),

        WordEntity(id = 37219, setId = 372, languagePair = "en-ru", rarity = "EPIC",
            original = "retirement party", transliteration = "[rɪˈtaɪrmənt ˈpɑrti]", translation = "проводы на пенсию",
            definition = "The office goodbye for someone leaving work for good — with cake and speeches.",
            definitionNative = "Офисное прощание с тем, кто уходит на покой — с тортом и речами.",
            example = "After forty years at the factory, Grandad got a gold watch at his retirement party.",
            exampleNative = "После сорока лет на заводе дедушка получил на своей retirement party золотые часы.",
            pos = "noun", semanticGroup = "holidays_milestones", fillInBlankExclusions = listOf(37216L, 37217L, 37218L, 37220L),
            fillInBlankDistractors = listOf("baby shower", "school reunion", "graduation", "housewarming", "baptism", "stag party", "coronation", "job interview", "driving test", "audition", "trial", "medical check-up", "swimming lesson", "guitar lesson", "karate class", "fishing trip"),
            quizConflicts = listOf(37217L, 37218L, 37220L)),

        WordEntity(id = 37220, setId = 372, languagePair = "en-ru", rarity = "EPIC",
            original = "housewarming", transliteration = "[ˈhaʊsˌwɔrmɪŋ]", translation = "новоселье",
            definition = "A friendly party in a home someone has just moved into — guests bring plants, wine or kitchen things.",
            definitionNative = "Дружеская вечеринка после переезда — гости приносят цветы, вино и посуду.",
            example = "They moved in last week, and at the housewarming guests admired the new kitchen.",
            exampleNative = "Они въехали на прошлой неделе, и на housewarming гости восхищались новой кухней.",
            pos = "noun", semanticGroup = "holidays_milestones", fillInBlankExclusions = listOf(37216L, 37217L, 37218L, 37219L, 37224L),
            fillInBlankDistractors = listOf("graduation", "baptism", "coronation", "parade", "concert", "regatta", "picnic", "prom", "lecture", "auction", "match", "trial", "seminar", "marathon", "audition", "rehearsal", "exam"),
            quizConflicts = listOf(37218L, 37219L)),

        // ── holidays_traditions (5) — Традиционные обычаи и обряды ─────────

        WordEntity(id = 37221, setId = 372, languagePair = "en-ru", rarity = "RARE",
            original = "salutation", transliteration = "[ˌsæljəˈteɪʃən]", translation = "обращение / официальное приветствие",
            definition = "A formal opening of a letter — for example, \"Dear Sir\" or \"Dear Madam\".",
            definitionNative = "Вежливые слова в начале письма — вроде «Уважаемый господин» перед основным текстом.",
            example = "Begin a formal letter with a polite salutation such as Dear Sir or Dear Madam.",
            exampleNative = "Начните деловое письмо с вежливого salutation вроде «Уважаемый господин» или «Уважаемая госпожа».",
            pos = "noun", semanticGroup = "holidays_traditions", fillInBlankExclusions = listOf(37222L, 37223L, 37224L, 37225L),
            fillInBlankDistractors = listOf("farewell", "goodbye", "apology", "refusal", "request", "compliment", "invitation", "toast", "reply", "excuse", "complaint", "reminder", "warning", "suggestion", "question", "joke", "bow")),

        WordEntity(id = 37222, setId = 372, languagePair = "en-ru", rarity = "RARE",
            original = "pyrotechnics", transliteration = "[ˌpaɪrəˈtɛknɪks]", translation = "пиротехника",
            definition = "Loud colourful explosives set off at night for shows and big celebrations.",
            definitionNative = "Шумные разноцветные огни и взрывы в ночном небе на концертах и больших торжествах.",
            example = "The concert ended with pyrotechnics that lit up the night sky with colourful sparks.",
            exampleNative = "Концерт закончился pyrotechnics, которая озарила ночное небо разноцветными искрами.",
            pos = "noun", semanticGroup = "holidays_traditions", fillInBlankExclusions = listOf(37221L, 37223L, 37224L, 37225L),
            fillInBlankDistractors = listOf("applause", "confetti", "balloons", "speeches", "toasts", "carols", "hymns", "drums", "dancing", "acrobatics", "magic tricks", "puppets", "clowns", "flowers", "refreshments", "autographs", "prayers"),
            quizConflicts = listOf(37213L, 37215L, 37223L)),

        WordEntity(id = 37223, setId = 372, languagePair = "en-ru", rarity = "EPIC",
            original = "parade", transliteration = "[pəˈreɪd]", translation = "парад",
            definition = "A long line of people, bands and floats moving slowly through city streets.",
            definitionNative = "Длинная вереница людей, оркестров и платформ — медленно идёт по улицам.",
            example = "Soldiers, bands and dancers marched down the main street in the parade.",
            exampleNative = "По главной улице на parade прошли маршем солдаты, оркестры и танцоры.",
            pos = "noun", semanticGroup = "holidays_traditions", fillInBlankExclusions = listOf(37221L, 37222L, 37224L, 37225L),
            fillInBlankDistractors = listOf("picnic", "banquet", "exhibition", "auction", "opera", "ballet", "housewarming", "baby shower", "regatta", "bazaar", "lecture", "exam", "quiz", "workshop", "museum", "library", "play"),
            quizConflicts = listOf(37222L, 37215L)),

        WordEntity(id = 37224, setId = 372, languagePair = "en-ru", rarity = "EPIC",
            original = "family reunion", transliteration = "[ˈfæməli riˈjunjən]", translation = "встреча всей семьи",
            definition = "A big gathering of relatives — cousins, aunts and uncles seen once a year.",
            definitionNative = "Праздник, на который раз в год съезжаются кузены, тёти, дяди и бабушки.",
            example = "All my cousins, aunts and uncles meet once a year at our family reunion.",
            exampleNative = "Все мои кузены, тёти и дяди раз в год встречаются на нашем family reunion.",
            pos = "noun", semanticGroup = "holidays_traditions", fillInBlankExclusions = listOf(37216L, 37218L, 37219L, 37220L, 37221L, 37222L, 37223L, 37225L),
            fillInBlankDistractors = listOf("class reunion", "office party", "staff meeting", "board meeting", "parents' evening", "school play", "science fair", "sports day", "job fair", "trade fair", "business lunch", "union meeting", "press conference", "medical conference", "language course", "fire drill", "job interview"),
            quizConflicts = listOf(37212L)),

        WordEntity(id = 37225, setId = 372, languagePair = "en-ru", rarity = "EPIC",
            original = "white elephant gift", transliteration = "[waɪt ˈɛləfənt gɪft]", translation = "бесполезный подарок-шутка",
            definition = "A funny or silly present for an office swap game — guests laugh and trade them.",
            definitionNative = "Нелепая вещица для офисной игры — гости со смехом обмениваются такими сюрпризами.",
            example = "For the office swap game, I wrapped a singing plastic fish as my white elephant gift.",
            exampleNative = "Для офисной игры с обменом я завернул поющую пластиковую рыбу в качестве своего white elephant gift.",
            pos = "noun", semanticGroup = "holidays_traditions", fillInBlankExclusions = listOf(37221L, 37222L, 37223L, 37224L),
            fillInBlankDistractors = listOf("birthday cake", "wedding dress", "Christmas dinner", "thank-you note", "holiday photo", "retirement speech", "business card", "work uniform", "packed lunch", "job application", "monthly report", "concert ticket", "travel insurance", "house key", "alarm clock", "winter coat", "parking permit")),
    )
}
