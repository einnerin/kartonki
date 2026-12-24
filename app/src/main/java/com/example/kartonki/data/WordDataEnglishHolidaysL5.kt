package com.example.kartonki.data

import com.example.kartonki.data.db.entity.WordEntity
import com.example.kartonki.data.db.entity.WordSetEntity

/**
 * English vocabulary — Праздники и традиции (level 5, носитель языка).
 *
 * Set 374: «Праздники и традиции» — уровень носителя:
 * антропология обряда, академическая терминология, архаичные/возрождённые праздники,
 * редкие мировые торжества, концепты обрядовой жизни (C2+).
 *
 * Распределение редкости: 13 EPIC + 12 LEGENDARY — два смежных уровня шкалы.
 * isFillInBlankSafe = false для всех 25 слов: формы (Twelfth Night, Yom Kippur и т.п.)
 * многословные либо несклоняемые антропологические термины — generic-пропуски.
 *
 * Параллельные сеты темы «Праздники и традиции»:
 *   - Set 370 (L1, основы)         — параллельная разработка.
 *   - Set 371 (L2, продвинутый)    — параллельная разработка.
 *   - Set 372 (L3, углублённый)    — параллельная разработка.
 *   - Set 373 (L4, профессиональный) — параллельная разработка.
 *
 * Слова setId=374 не пересекаются с темами Religion (нет L*-сетов),
 * History (set 31, 217, 306, 312, 313) и Philosophy (set 87, 258, 83, 341, 342)
 * — проверено grep по ключевым лексемам.
 *
 * SemanticGroups (5 × 5):
 *   holidays_anthropology      — liminality, communitas, sacred time, syncretism, ritual purity
 *   holidays_advanced_terms    — observance, secularization, cultural appropriation, commodification, vernacular tradition
 *   holidays_obsolete_revived  — wassail, Twelfth Night, Beltane, Candlemas, Michaelmas
 *   holidays_obscure_world     — Obon, Kwanzaa, Holi, Yom Kippur, Vesak
 *   holidays_concepts          — rite of passage, gift economy, ceremonial exchange, ancestor veneration, taboo lifting
 *
 * Word IDs: 37401..37425 (setId × 100 + position).
 */
object WordDataEnglishHolidaysL5 {

    val sets: List<WordSetEntity> = listOf(
        WordSetEntity(
            id = 374, name = "Праздники и традиции",
            description = "Уровень носителя: антропология, обрядовая лексика, академическая терминология",
            languagePair = "en-ru",
            orderIndex = 374,
            topic = "Праздники и традиции", level = 5),
    )

    val words: List<WordEntity> = listOf(

        // ── holidays_anthropology (5) ─────────────────────────────────────

        WordEntity(id = 37401, setId = 374, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "liminality", transliteration = "[ˌlɪmɪˈnæləti]", translation = "лиминальность, пороговое состояние",
            definition = "A threshold stage in a ritual — no longer the old self, not yet the new one.",
            definitionNative = "Промежуток внутри обряда: человек уже не прежний, но ещё не стал новым.",
            example = "During initiation, the boy is neither child nor adult: anthropologists call this liminality.",
            exampleNative = "Во время инициации мальчик уже не ребёнок, но ещё не взрослый: антропологи называют это liminality.",
            pos = "noun", semanticGroup = "holidays_anthropology", fillInBlankExclusions = listOf(37402L, 37404L, 37407L),
            fillInBlankDistractors = listOf("syncretism", "secularization", "commodification", "animism", "veneration", "idolatry", "polytheism", "heresy", "superstition", "mythology", "matriarchy", "nomadism", "folklore", "monotheism", "urbanization", "globalization", "capitalism", "feudalism"),
            quizConflicts = listOf(37425L, 37402L, 37403L, 37421L)),

        WordEntity(id = 37402, setId = 374, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "communitas", transliteration = "[kəˈmjuːnɪtəs]", translation = "коммунитас (общность участников обряда)",
            definition = "A feeling of equal bond among people sharing a sacred moment outside daily roles.",
            definitionNative = "Чувство равенства между людьми, переживающими священный миг вне обычных ролей.",
            example = "Strangers on the pilgrimage felt like one family — a feeling scholars call communitas.",
            exampleNative = "Незнакомцы в паломничестве чувствовали себя одной семьёй — это чувство учёные называют communitas.",
            pos = "noun", semanticGroup = "holidays_anthropology", fillInBlankExclusions = listOf(37401L, 37404L),
            fillInBlankDistractors = listOf("syncretism", "secularization", "commodification", "superstition", "idolatry", "heresy", "solitude", "nostalgia", "jealousy", "melancholy", "scepticism", "rivalry", "insomnia", "boredom", "homesickness", "anxiety", "vanity"),
            quizConflicts = listOf(37401L, 37403L, 37423L)),

        WordEntity(id = 37403, setId = 374, languagePair = "en-ru", rarity = "EPIC",
            original = "sacred time", transliteration = "[ˈseɪkrɪd taɪm]", translation = "священное (сакральное) время",
            definition = "A special period set apart from daily life when people feel close to the divine.",
            definitionNative = "Особый период, отделённый от будней, когда люди ощущают близость к божественному.",
            example = "During the festival, ordinary life stops and believers enter sacred time.",
            exampleNative = "Во время праздника обычная жизнь замирает, и верующие вступают в sacred time.",
            pos = "phrase", semanticGroup = "holidays_anthropology", fillInBlankExclusions = listOf(37401L, 37405L),
            fillInBlankDistractors = listOf("secular life", "daily routine", "working hours", "office hours", "rush hour", "cultural appropriation", "gift economy", "ceremonial exchange", "peak season", "old age", "middle age", "early retirement", "public office", "paid employment", "military service", "high society", "foreign territory", "local politics"),
            quizConflicts = listOf(37401L, 37402L, 37406L, 37425L)),

        WordEntity(id = 37404, setId = 374, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "syncretism", transliteration = "[ˈsɪŋkrətɪzəm]", translation = "синкретизм, смешение религий",
            definition = "The blending of beliefs and customs from different faiths into one new whole.",
            definitionNative = "Соединение верований и обычаев разных народов в одно новое целое.",
            example = "When two religions blend into one, scholars call the result syncretism.",
            exampleNative = "Когда две религии сливаются в одну, учёные называют результат syncretism.",
            pos = "noun", semanticGroup = "holidays_anthropology", fillInBlankExclusions = listOf(37401L, 37402L, 37408L),
            fillInBlankDistractors = listOf("secularization", "liminality", "communitas", "commodification", "atheism", "secularism", "pilgrimage", "celibacy", "martyrdom", "fasting", "repentance", "hospitality", "nationalism", "feudalism", "colonialism", "tourism", "urbanization", "capitalism"),
            quizConflicts = listOf(37408L, 37407L)),

        WordEntity(id = 37405, setId = 374, languagePair = "en-ru", rarity = "EPIC",
            original = "ritual purity", transliteration = "[ˈrɪtʃuəl ˈpjʊrəti]", translation = "ритуальная чистота",
            definition = "A state of being clean in a sacred sense, required before approaching holy things.",
            definitionNative = "Священная незапятнанность: её достигают омовением, прежде чем подойти к святыне.",
            example = "Worshippers wash their hands and feet before prayer to achieve ritual purity.",
            exampleNative = "Верующие моют руки и ноги перед молитвой, чтобы достичь ritual purity.",
            pos = "phrase", semanticGroup = "holidays_anthropology", fillInBlankExclusions = listOf(37403L, 37406L),
            fillInBlankDistractors = listOf("cultural appropriation", "ceremonial exchange", "sacred time", "eternal youth", "national unity", "public recognition", "social status", "great wealth", "higher education", "political power", "military victory", "financial independence", "physical strength", "scientific progress", "perfect pitch", "commercial success", "universal literacy"),
            quizConflicts = listOf(37406L)),

        // ── holidays_advanced_terms (5) ───────────────────────────────────

        WordEntity(id = 37406, setId = 374, languagePair = "en-ru", rarity = "EPIC",
            original = "observance", transliteration = "[əbˈzɜːrvəns]", translation = "соблюдение (обычая, праздника)",
            definition = "The careful keeping of a custom, holiday or sacred rule by a community.",
            definitionNative = "Верность традиции: община из года в год отмечает день так, как велят правила.",
            example = "In her family, observance of the fast means no food until sunset.",
            exampleNative = "В её семье observance поста означает, что до заката ничего не едят.",
            pos = "noun", semanticGroup = "holidays_advanced_terms", fillInBlankExclusions = listOf(37405L, 37407L, 37409L),
            fillInBlankDistractors = listOf("secularization", "commodification", "abolition", "violation", "neglect", "cancellation", "mockery", "invention", "imitation", "translation", "decoration", "ownership", "publication", "production", "photography", "delivery", "navigation", "exploration"),
            quizConflicts = listOf(37410L, 37421L, 37424L, 37403L, 37405L)),

        WordEntity(id = 37407, setId = 374, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "secularization", transliteration = "[ˌsɛkjələrɪˈzeɪʃən]", translation = "секуляризация (обмирщение)",
            definition = "The slow drift of customs and feasts away from religious meaning into civic life.",
            definitionNative = "Постепенный уход веры из жизни общества: праздники теряют церковный смысл.",
            example = "As religion loses its role in public life, sociologists speak of secularization.",
            exampleNative = "Когда религия теряет свою роль в общественной жизни, социологи говорят о secularization.",
            pos = "noun", semanticGroup = "holidays_advanced_terms", fillInBlankExclusions = listOf(37404L, 37406L, 37408L, 37409L),
            fillInBlankDistractors = listOf("syncretism", "liminality", "communitas", "idolatry", "monotheism", "theocracy", "pilgrimage", "martyrdom", "observance", "industrialization", "colonization", "deforestation", "overpopulation", "unemployment", "immigration", "inflation", "hospitality", "nomadism"),
            quizConflicts = listOf(37409L, 37404L)),

        WordEntity(id = 37408, setId = 374, languagePair = "en-ru", rarity = "EPIC",
            original = "cultural appropriation", transliteration = "[ˈkʌltʃərəl əˌproʊpriˈeɪʃən]", translation = "культурная апроприация, присвоение чужой культуры",
            definition = "Taking symbols or rites from another people without respect for their meaning.",
            definitionNative = "Заимствование символов или обрядов другого народа без уважения к их смыслу.",
            example = "Wearing another people's sacred headdress as a party costume is often called cultural appropriation.",
            exampleNative = "Ношение священного головного убора другого народа как костюма для вечеринки часто называют cultural appropriation.",
            pos = "phrase", semanticGroup = "holidays_advanced_terms", fillInBlankExclusions = listOf(37404L, 37407L, 37409L, 37410L),
            fillInBlankDistractors = listOf("ritual purity", "ancestor veneration", "ceremonial exchange", "gift economy", "sacred time", "religious fasting", "political asylum", "foreign aid", "genetic engineering", "natural selection", "social security", "public transport", "climate change", "higher education", "urban planning", "mass production", "scientific research", "civil engineering"),
            quizConflicts = listOf(37409L, 37404L)),

        WordEntity(id = 37409, setId = 374, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "commodification", transliteration = "[kəˌmɑdəfɪˈkeɪʃən]", translation = "коммодификация (превращение в товар)",
            definition = "Turning a meaningful tradition into a product to be bought and sold for profit.",
            definitionNative = "Процесс, при котором дорогую людям традицию начинают покупать и продавать ради прибыли.",
            example = "Shops sell every holiday symbol for profit — critics call it commodification.",
            exampleNative = "Магазины продают каждый символ праздника ради прибыли — критики называют это commodification.",
            pos = "noun", semanticGroup = "holidays_advanced_terms", fillInBlankExclusions = listOf(37404L, 37406L, 37407L, 37408L),
            fillInBlankDistractors = listOf("syncretism", "liminality", "communitas", "veneration", "observance", "pilgrimage", "asceticism", "fasting", "charity", "philanthropy", "hospitality", "minimalism", "censorship", "bankruptcy", "conservation", "nationalization", "solitude", "celibacy"),
            quizConflicts = listOf(37408L, 37407L)),

        WordEntity(id = 37410, setId = 374, languagePair = "en-ru", rarity = "EPIC",
            original = "vernacular tradition", transliteration = "[vərˈnækjələr trəˈdɪʃən]", translation = "народная (местная) традиция",
            definition = "A custom kept by ordinary folk in their own region, not by any official church.",
            definitionNative = "Обычай простых людей одного края: его хранят в семьях, а не по церковному уставу.",
            example = "No church or king ordered this dance: it is a vernacular tradition of local farmers.",
            exampleNative = "Ни церковь, ни король не предписывали этот танец: это vernacular tradition местных крестьян.",
            pos = "phrase", semanticGroup = "holidays_advanced_terms", fillInBlankExclusions = listOf(37408L),
            quizConflicts = listOf(37424L, 37411L, 37421L, 37406L),
            fillInBlankDistractors = listOf("royal decree", "state ceremony", "papal decree", "court ritual", "church doctrine", "religious law", "military parade", "gift economy", "legal requirement", "scientific theory", "medical procedure", "foreign import", "government project", "school subject", "parliamentary vote", "cultural appropriation")),

        // ── holidays_obsolete_revived (5) ─────────────────────────────────

        WordEntity(id = 37411, setId = 374, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "wassail", transliteration = "[ˈwɑːseɪl]", translation = "уоссейл (горячий рождественский напиток)",
            definition = "Warm ale or cider with spices, shared from one big bowl at Christmas in old England.",
            definitionNative = "Подогретый эль или сидр со специями: в старой Англии его зимой разливали из общей чаши.",
            example = "The carol singers were offered hot wassail made of cider, apples and spices.",
            exampleNative = "Певцам рождественских песен предложили горячий wassail из сидра, яблок и пряностей.",
            pos = "noun", semanticGroup = "holidays_obsolete_revived", fillInBlankExclusions = listOf(37413L, 37414L, 37415L),
            quizConflicts = listOf(37410L, 37412L),
            fillInBlankDistractors = listOf("champagne", "lemonade", "cocoa", "coffee", "milk", "porridge", "custard", "gingerbread", "whisky", "vodka", "gravy", "mustard", "turkey", "honey", "roast goose", "jelly")),

        WordEntity(id = 37412, setId = 374, languagePair = "en-ru", rarity = "EPIC",
            original = "Twelfth Night", transliteration = "[twɛlfθ naɪt]", translation = "Двенадцатая ночь (канун Богоявления)",
            definition = "The eve of January sixth, the close of Christmas time in old English custom.",
            definitionNative = "Вечер перед шестым января: по старому английскому обычаю Рождество на этом кончается.",
            example = "Many English families take down their Christmas tree on Twelfth Night, early in January.",
            exampleNative = "Многие английские семьи убирают рождественскую ёлку на Twelfth Night, в начале января.",
            pos = "phrase", semanticGroup = "holidays_obsolete_revived", fillInBlankExclusions = listOf(37413L, 37414L, 37415L, 37416L, 37417L, 37418L, 37419L, 37420L),
            fillInBlankDistractors = listOf("Christmas Eve", "Boxing Day", "Halloween", "Bonfire Night", "Michaelmas", "Easter Sunday", "Good Friday", "Palm Sunday", "Ash Wednesday", "Shrove Tuesday", "Valentine's Day", "Mother's Day", "Father's Day", "Midsummer Day", "May Day", "Remembrance Day", "St Patrick's Day"),
            quizConflicts = listOf(37411L)),

        WordEntity(id = 37413, setId = 374, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "Beltane", transliteration = "[ˈbɛltən]", translation = "Бельтайн (праздник начала лета у кельтов)",
            definition = "An ancient Celtic feast on May first, marked by bonfires and cattle blessings.",
            definitionNative = "Древнее торжество первого мая: ирландцы и шотландцы жгли костры и благословляли скот.",
            example = "On the first of May, the ancient Celts celebrated Beltane with great fires.",
            exampleNative = "Первого мая древние кельты праздновали Beltane с большими кострами.",
            pos = "noun", semanticGroup = "holidays_obsolete_revived", fillInBlankExclusions = listOf(37411L, 37412L, 37414L, 37415L, 37416L, 37417L, 37418L, 37419L, 37420L),
            fillInBlankDistractors = listOf("Michaelmas", "Candlemas", "Halloween", "Vesak", "Holi", "Obon", "Kwanzaa", "Christmas", "Easter", "Ramadan", "Hanukkah", "Diwali", "Thanksgiving", "Passover", "Epiphany", "Purim", "Pentecost")),

        WordEntity(id = 37414, setId = 374, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "Candlemas", transliteration = "[ˈkændləməs]", translation = "Сретение",
            definition = "A Christian feast on 2 February, recalling the day baby Jesus was brought to the Temple.",
            definitionNative = "Праздник западных христиан второго февраля — в храме освящают свечи.",
            example = "Forty days after Christmas, on 2 February, the church celebrates Candlemas.",
            exampleNative = "Через сорок дней после Рождества, 2 февраля, церковь отмечает Candlemas.",
            pos = "noun", semanticGroup = "holidays_obsolete_revived", fillInBlankExclusions = listOf(37411L, 37412L, 37413L, 37415L, 37416L, 37417L, 37419L, 37420L),
            fillInBlankDistractors = listOf("Michaelmas", "Easter", "Pentecost", "Epiphany", "Palm Sunday", "Good Friday", "All Saints' Day", "Halloween", "Christmas Eve", "Boxing Day", "Passover", "Hanukkah", "Ramadan", "Diwali", "Thanksgiving", "Vesak", "Holi")),

        WordEntity(id = 37415, setId = 374, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "Michaelmas", transliteration = "[ˈmɪkəlməs]", translation = "Михайлов день (29 сентября)",
            definition = "An English autumn feast of the archangel, once tied to harvest and quarter rents.",
            definitionNative = "Английский осенний праздник архангела: к нему заканчивали жатву и платили за аренду.",
            example = "In old England, farmers paid their rent and ate roast goose at Michaelmas in September.",
            exampleNative = "В старой Англии фермеры вносили арендную плату и ели жареного гуся на Michaelmas в сентябре.",
            pos = "noun", semanticGroup = "holidays_obsolete_revived", fillInBlankExclusions = listOf(37411L, 37412L, 37413L, 37414L, 37416L, 37417L, 37418L, 37419L, 37420L),
            fillInBlankDistractors = listOf("Candlemas", "Easter", "Christmas", "Whitsun", "Pentecost", "Epiphany", "Midsummer", "Twelfth Night", "Beltane", "Halloween", "Passover", "Hanukkah", "Diwali", "Thanksgiving", "Holi", "Obon", "Vesak", "New Year")),

        // ── holidays_obscure_world (5) ────────────────────────────────────

        WordEntity(id = 37416, setId = 374, languagePair = "en-ru", rarity = "EPIC",
            original = "Obon", transliteration = "[ˈoʊbɒn]", translation = "Обон (праздник поминовения усопших)",
            definition = "A Japanese summer feast when families welcome the souls of dead kin home.",
            definitionNative = "Летняя традиция в Японии: семьи встречают души умерших родных и зажигают фонари.",
            example = "In Japan, families light lanterns during Obon to guide the spirits of their ancestors.",
            exampleNative = "В Японии семьи зажигают фонари во время Obon, чтобы указать путь духам предков.",
            pos = "noun", semanticGroup = "holidays_obscure_world", fillInBlankExclusions = listOf(37412L, 37413L, 37414L, 37415L, 37417L, 37418L, 37419L, 37420L),
            fillInBlankDistractors = listOf("Holi", "Kwanzaa", "Yom Kippur", "Beltane", "Candlemas", "Michaelmas", "Easter", "Christmas", "Hanukkah", "Ramadan", "Passover", "Thanksgiving", "Lent", "Advent", "Carnival", "Pentecost", "Purim"),
            quizConflicts = listOf(37424L)),

        WordEntity(id = 37417, setId = 374, languagePair = "en-ru", rarity = "EPIC",
            original = "Kwanzaa", transliteration = "[ˈkwɑːnzə]", translation = "Кванза (праздник афроамериканцев)",
            definition = "An African-American winter feast of seven days honouring heritage and unity.",
            definitionNative = "Семь зимних дней в США: семьи зажигают свечи, чествуя наследие предков и единство.",
            example = "During the seven days of Kwanzaa, African-American families light a candle every evening.",
            exampleNative = "В семь дней Kwanzaa афроамериканские семьи каждый вечер зажигают свечу.",
            pos = "noun", semanticGroup = "holidays_obscure_world", fillInBlankExclusions = listOf(37412L, 37413L, 37414L, 37415L, 37416L, 37418L, 37419L, 37420L),
            fillInBlankDistractors = listOf("Holi", "Obon", "Vesak", "Diwali", "Halloween", "Thanksgiving", "Ramadan", "Easter", "Lent", "Michaelmas", "Beltane", "Candlemas", "Yom Kippur", "Carnival", "Pentecost", "Purim", "Epiphany")),

        WordEntity(id = 37418, setId = 374, languagePair = "en-ru", rarity = "EPIC",
            original = "Holi", transliteration = "[ˈhoʊli]", translation = "Холи (праздник красок)",
            definition = "An Indian spring festival when crowds throw bright coloured powders at each other.",
            definitionNative = "Весенний день в Индии, когда люди весело осыпают друг друга яркими порошками.",
            example = "In India, people throw bright coloured powder at each other during Holi.",
            exampleNative = "В Индии люди бросают друг в друга яркий цветной порошок во время Holi.",
            pos = "noun", semanticGroup = "holidays_obscure_world", fillInBlankExclusions = listOf(37412L, 37413L, 37414L, 37415L, 37416L, 37417L, 37419L, 37420L),
            fillInBlankDistractors = listOf("Diwali", "Vesak", "Obon", "Kwanzaa", "Yom Kippur", "Ramadan", "Easter", "Christmas", "Hanukkah", "Halloween", "Thanksgiving", "Lent", "Michaelmas", "Candlemas", "Passover", "Advent", "Epiphany", "Purim")),

        WordEntity(id = 37419, setId = 374, languagePair = "en-ru", rarity = "EPIC",
            original = "Yom Kippur", transliteration = "[ˌjɔːm kɪˈpʊər]", translation = "Йом-Киппур (Судный день)",
            definition = "The Jewish day of repentance and fasting, the most solemn date of the calendar.",
            definitionNative = "Самая строгая иудейская дата года: верующие постятся, каются и молятся.",
            example = "On Yom Kippur, observant Jews fast for about twenty-five hours and pray for forgiveness.",
            exampleNative = "В Yom Kippur соблюдающие традицию иудеи постятся около двадцати пяти часов и молятся о прощении.",
            pos = "phrase", semanticGroup = "holidays_obscure_world", fillInBlankExclusions = listOf(37412L, 37413L, 37414L, 37415L, 37416L, 37417L, 37418L, 37420L),
            fillInBlankDistractors = listOf("Good Friday", "Palm Sunday", "Easter Sunday", "Christmas Day", "All Saints' Day", "Candlemas", "Michaelmas", "Epiphany", "Twelfth Night", "Halloween", "Boxing Day", "Thanksgiving", "Valentine's Day", "May Day", "Mother's Day", "Bastille Day", "St Patrick's Day", "Independence Day")),

        WordEntity(id = 37420, setId = 374, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "Vesak", transliteration = "[ˈveɪsɑːk]", translation = "Весак (буддийский праздник)",
            definition = "A Buddhist feast in May marking the birth, awakening and passing of the Buddha.",
            definitionNative = "Майское торжество в память о рождении, просветлении и уходе царевича Гаутамы.",
            example = "At Vesak, Buddhists remember the birth and enlightenment of the Buddha.",
            exampleNative = "На Vesak буддисты вспоминают рождение и просветление Будды.",
            pos = "noun", semanticGroup = "holidays_obscure_world", fillInBlankExclusions = listOf(37413L, 37414L, 37415L, 37416L, 37417L, 37418L, 37419L),
            fillInBlankDistractors = listOf("Diwali", "Holi", "Kwanzaa", "Christmas", "Easter", "Hanukkah", "Passover", "Pentecost", "Epiphany", "Candlemas", "Michaelmas", "Beltane", "Halloween", "Thanksgiving", "Purim", "Whitsun", "Twelfth Night")),

        // ── holidays_concepts (5) ─────────────────────────────────────────

        WordEntity(id = 37421, setId = 374, languagePair = "en-ru", rarity = "EPIC",
            original = "rite of passage", transliteration = "[raɪt əv ˈpæsɪʤ]", translation = "обряд перехода, инициация",
            definition = "A ceremony marking a person's move from one stage of life to the next.",
            definitionNative = "Церемония, после которой человек вступает в новый этап жизни, например во взрослый.",
            example = "For many teenagers, the first job is a rite of passage into adulthood.",
            exampleNative = "Для многих подростков первая работа — это rite of passage во взрослую жизнь.",
            pos = "phrase", semanticGroup = "holidays_concepts", fillInBlankExclusions = listOf(37422L, 37423L, 37424L, 37425L),
            fillInBlankDistractors = listOf("place of worship", "day of mourning", "minute of silence", "code of conduct", "vote of confidence", "state of emergency", "change of address", "breach of contract", "waste of time", "piece of cake", "point of view", "work of art", "matter of taste", "loss of memory", "lack of money", "sense of humour", "rate of exchange", "house of cards"),
            quizConflicts = listOf(37401L, 37410L, 37406L, 37423L)),

        WordEntity(id = 37422, setId = 374, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "gift economy", transliteration = "[ɡɪft ɪˈkɑnəmi]", translation = "экономика дара, экономика дарения",
            definition = "A way of sharing where goods are given freely, not sold or bartered.",
            definitionNative = "Порядок, при котором вещи отдают бесплатно, без цены, торга и ожидания оплаты.",
            example = "In a gift economy, people give things away and never ask for payment.",
            exampleNative = "В gift economy люди отдают вещи и никогда не просят платы.",
            pos = "phrase", semanticGroup = "holidays_concepts", fillInBlankExclusions = listOf(37421L, 37423L, 37424L, 37425L),
            quizConflicts = listOf(37423L),
            fillInBlankDistractors = listOf("market economy", "cash economy", "free market", "stock exchange", "currency exchange", "trade war", "price war", "business deal", "flea market", "shopping centre", "department store", "savings bank", "tax office", "betting shop", "law firm", "travel agency")),

        WordEntity(id = 37423, setId = 374, languagePair = "en-ru", rarity = "EPIC",
            original = "ceremonial exchange", transliteration = "[ˌsɛrəˈmoʊniəl ɪksˈʧeɪnʤ]", translation = "церемониальный обмен",
            definition = "A formal swap of presents between groups, binding them by honour and respect.",
            definitionNative = "Торжественное взаимное вручение подарков: оно связывает группы честью и уважением.",
            example = "The two chiefs gave each other shells in a ceremonial exchange to seal their friendship.",
            exampleNative = "Два вождя передали друг другу раковины в ходе ceremonial exchange, чтобы скрепить дружбу.",
            pos = "phrase", semanticGroup = "holidays_concepts", fillInBlankExclusions = listOf(37421L, 37422L, 37424L, 37425L),
            quizConflicts = listOf(37402L, 37421L, 37422L),
            fillInBlankDistractors = listOf("currency exchange", "public auction", "trade war", "price war", "business takeover", "bitter quarrel", "court case", "sword fight", "boxing match", "football match", "chess game", "job interview", "driving test", "bank robbery", "police raid", "language lesson", "phone call")),

        WordEntity(id = 37424, setId = 374, languagePair = "en-ru", rarity = "EPIC",
            original = "ancestor veneration", transliteration = "[ˈænsɛstər ˌvɛnəˈreɪʃən]", translation = "почитание предков",
            definition = "Honouring those who came before with offerings, prayers and remembered names.",
            definitionNative = "Уважение к ушедшим родичам: им приносят дары, молятся и хранят их имена.",
            example = "Offering food at the graves of grandparents is a form of ancestor veneration.",
            exampleNative = "Приносить еду на могилы бабушек и дедушек — это форма ancestor veneration.",
            pos = "phrase", semanticGroup = "holidays_concepts", fillInBlankExclusions = listOf(37406L, 37421L, 37422L, 37423L, 37425L),
            fillInBlankDistractors = listOf("cultural appropriation", "animal worship", "nature worship", "religious fasting", "public protest", "political propaganda", "mass tourism", "tax evasion", "child labour", "animal cruelty", "physical exercise", "modern art", "street art", "air pollution", "identity theft", "market research", "money laundering", "intensive farming"),
            quizConflicts = listOf(37416L, 37410L, 37406L)),

        WordEntity(id = 37425, setId = 374, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "libation", transliteration = "[laɪˈbeɪʃən]", translation = "возлияние (ритуальное)",
            definition = "Wine or another drink poured out as an offering to a god or to the dead.",
            definitionNative = "Вино, которое выплёскивают на землю или алтарь в дар богам или умершим.",
            example = "Before the feast, the priest poured a libation of wine on the ground for the gods.",
            exampleNative = "Перед пиром жрец вылил на землю libation вина в дар богам.",
            pos = "noun", semanticGroup = "holidays_concepts", fillInBlankExclusions = listOf(37406L, 37421L, 37422L, 37423L, 37424L),
            quizConflicts = listOf(37401L, 37403L),
            fillInBlankDistractors = listOf("pilgrimage", "candle", "necklace", "ribbon", "sermon", "festival", "banner", "costume", "lantern", "statue", "sword", "hymn", "prayer", "garland", "temple", "procession", "psalm")),
    )
}
