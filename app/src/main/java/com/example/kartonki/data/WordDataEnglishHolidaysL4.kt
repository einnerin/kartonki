package com.example.kartonki.data

import com.example.kartonki.data.db.entity.WordEntity
import com.example.kartonki.data.db.entity.WordSetEntity

/**
 * English vocabulary — Праздники и традиции (level 4).
 *
 * Set 373: «Праздники и традиции» — профессиональный уровень: фольклор,
 * этнография, культурные обычаи разных стран (L4 / EPIC+LEGENDARY).
 *
 * Подтемы (5×5):
 *   - holidays_world          — мировые праздники (Diwali, Lunar New Year…)
 *   - holidays_ethnography    — этнография и фольклор (folklore, taboo, totem…)
 *   - holidays_religious      — религиозные практики (pilgrimage, fasting…)
 *   - holidays_pagan_roots    — языческие корни (solstice, equinox, bonfire…)
 *   - holidays_modern         — современный формат (public holiday, observance…)
 *
 * Слова не пересекаются с параллельными L1-L3 (370-372) и темами Religion,
 * History. Несколько слов (folklore, taboo, pilgrimage, solstice, equinox)
 * фигурируют в других темах (Политика, Наука) — это допустимо по правилу
 * «между темами одно слово разрешено».
 *
 * Все слова помечены isFillInBlankSafe=false до прохождения FILL_IN_BLANK
 * pipeline (см. docs/claude/fill-in-blank-pipeline.md).
 */
object WordDataEnglishHolidaysL4 {

    val sets: List<WordSetEntity> = listOf(
        WordSetEntity(
            id = 373,
            languagePair = "en-ru",
            orderIndex = 373,
            name = "Праздники и традиции",
            description = "Профессиональный: фольклор, этнография, культурные обычаи разных стран",
            topic = "Праздники и традиции",
            level = 4,
        ),
    )

    val words: List<WordEntity> = listOf(

        // ── holidays_world (5) ────────────────────────────────────────────

        WordEntity(id = 37301, setId = 373, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "Diwali", transliteration = "[dɪˈwɑːli]", translation = "Дивали (праздник огней)",
            definition = "An Indian autumn festival of bright lamps, sweets and family gatherings.",
            definitionNative = "Осеннее торжество в Индии — с яркими лампами, сладостями и встречами родных.",
            example = "In India, families light rows of small oil lamps at Diwali to welcome the goddess Lakshmi.",
            exampleNative = "В Индии на Diwali семьи зажигают ряды маленьких масляных ламп, чтобы встретить богиню Лакшми.",
            pos = "noun", semanticGroup = "holidays_world", fillInBlankExclusions = listOf(37302L, 37303L, 37304L, 37305L, 37316L, 37317L, 37318L, 37320L),
            fillInBlankDistractors = listOf("Christmas", "Easter", "Hanukkah", "Halloween", "Thanksgiving", "Purim", "Passover", "Epiphany", "Pentecost", "Candlemas", "Sukkot", "Midsummer", "Hogmanay", "Rosh Hashanah", "Yom Kippur", "Ramadan"),
            quizConflicts = listOf(37303L)),

        WordEntity(id = 37302, setId = 373, languagePair = "en-ru", rarity = "EPIC",
            original = "Lunar New Year", transliteration = "[ˈluːnər njuː jɪər]", translation = "лунный Новый год",
            definition = "An East Asian festival whose date follows the moon — with red envelopes and dragon dances.",
            definitionNative = "Праздник Восточной Азии в январе или феврале — с красными конвертами и танцем дракона.",
            example = "In China, children get red envelopes with money at Lunar New Year.",
            exampleNative = "В Китае дети получают на Lunar New Year красные конверты с деньгами.",
            pos = "noun", semanticGroup = "holidays_world", fillInBlankExclusions = listOf(37301L, 37303L, 37304L, 37305L, 37316L, 37317L, 37318L, 37320L),
            fillInBlankDistractors = listOf("Christmas", "Easter", "Hanukkah", "Halloween", "Thanksgiving", "Purim", "Passover", "Epiphany", "Pentecost", "Candlemas", "Diwali", "Midsummer", "Hogmanay", "Rosh Hashanah", "Yom Kippur", "Ramadan")),

        WordEntity(id = 37303, setId = 373, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "Hanukkah", transliteration = "[ˈhɑːnəkə]", translation = "Ханука",
            definition = "A Jewish winter feast lasting eight nights, marked by candles on a menorah.",
            definitionNative = "Еврейский зимний праздник, который длится восемь вечеров, — со свечами на меноре.",
            example = "Jewish families light one more candle each night during the eight days of Hanukkah.",
            exampleNative = "Еврейские семьи каждый вечер зажигают на одну свечу больше в течение восьми дней Hanukkah.",
            pos = "noun", semanticGroup = "holidays_world", fillInBlankExclusions = listOf(37301L, 37302L, 37304L, 37305L, 37316L, 37317L, 37318L, 37320L),
            fillInBlankDistractors = listOf("Christmas", "Easter", "Lent", "Ramadan", "Diwali", "Advent", "Carnival", "Halloween", "Thanksgiving", "Epiphany", "Pentecost", "Eid", "Holi", "Midsummer", "Oktoberfest", "Hogmanay"),
            quizConflicts = listOf(37301L)),

        WordEntity(id = 37304, setId = 373, languagePair = "en-ru", rarity = "EPIC",
            original = "Mardi Gras", transliteration = "[ˈmɑːrdi ɡrɑː]", translation = "Марди Гра / жирный вторник",
            definition = "A loud street carnival on the last day before Christian fasting begins.",
            definitionNative = "Шумный уличный карнавал в последний день перед началом христианского поста.",
            example = "On Mardi Gras, the last day before Lent, masked crowds dance in New Orleans.",
            exampleNative = "На Mardi Gras, в последний день перед Великим постом, толпы в масках танцуют в Новом Орлеане.",
            pos = "noun", semanticGroup = "holidays_world", fillInBlankExclusions = listOf(37301L, 37302L, 37303L, 37305L, 37316L, 37317L, 37318L, 37320L),
            fillInBlankDistractors = listOf("Christmas Eve", "New Year's Eve", "Halloween", "Thanksgiving", "Easter Sunday", "Valentine's Day", "Independence Day", "May Day", "Good Friday", "Boxing Day", "St Patrick's Day", "Mother's Day", "Father's Day", "April Fools' Day", "Bastille Day", "Palm Sunday", "Labour Day", "Memorial Day")),

        WordEntity(id = 37305, setId = 373, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "Day of the Dead", transliteration = "[deɪ əv ðə dɛd]", translation = "День мёртвых",
            definition = "A Mexican autumn celebration when families honour relatives who have passed away.",
            definitionNative = "Мексиканский осенний праздник — семьи чтят память ушедших родных.",
            example = "In Mexico, families decorate graves with marigolds and sugar skulls for Day of the Dead.",
            exampleNative = "В Мексике семьи украшают могилы бархатцами и сахарными черепами на Day of the Dead.",
            pos = "noun", semanticGroup = "holidays_world", fillInBlankExclusions = listOf(37301L, 37302L, 37303L, 37304L, 37316L, 37317L, 37318L, 37320L),
            fillInBlankDistractors = listOf("Christmas Eve", "New Year's Eve", "Easter Sunday", "Thanksgiving", "Valentine's Day", "Independence Day", "May Day", "Lunar New Year", "Hanukkah", "Diwali", "Ramadan", "Palm Sunday", "St Patrick's Day", "Boxing Day", "April Fools' Day", "Labour Day")),

        // ── holidays_ethnography (5) ──────────────────────────────────────

        WordEntity(id = 37306, setId = 373, languagePair = "en-ru", rarity = "EPIC",
            original = "folklore", transliteration = "[ˈfoʊklɔːr]", translation = "фольклор",
            definition = "Stories, songs and customs of common people, passed from grandparent to child.",
            definitionNative = "Истории, песни и обычаи простых людей — передаются от бабушек внукам.",
            example = "Dragons, witches and talking animals are common in the folklore of many countries.",
            exampleNative = "Драконы, ведьмы и говорящие звери часто встречаются в folklore многих стран.",
            pos = "noun", semanticGroup = "holidays_ethnography", fillInBlankExclusions = listOf(37307L, 37308L, 37309L, 37310L),
            quizConflicts = listOf(37307L, 37308L),
            fillInBlankDistractors = listOf("cuisine", "etiquette", "geography", "astronomy", "medicine", "education", "fashion", "journalism", "grammar", "chess", "hockey", "law", "industry", "agriculture", "mathematics")),

        WordEntity(id = 37307, setId = 373, languagePair = "en-ru", rarity = "EPIC",
            original = "oral tradition", transliteration = "[ˈɔːrəl trəˈdɪʃən]", translation = "устная традиция",
            definition = "The practice of preserving stories or rules by speaking them across generations.",
            definitionNative = "Способ сохранять рассказы или правила, передавая их голосом из поколения в поколение.",
            example = "The tribe had no writing, so its legends survived through oral tradition.",
            exampleNative = "У племени не было письменности, поэтому его легенды сохранились благодаря oral tradition.",
            pos = "noun", semanticGroup = "holidays_ethnography", fillInBlankExclusions = listOf(37306L, 37308L, 37309L, 37310L),
            fillInBlankDistractors = listOf("foreign trade", "mass tourism", "higher education", "military service", "civil law", "social media", "digital photography", "public transport", "heavy industry", "organic farming", "chemical analysis", "solar energy", "online banking", "regular exercise", "private enterprise", "fast food"),
            quizConflicts = listOf(37306L)),

        WordEntity(id = 37308, setId = 373, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "superstition", transliteration = "[ˌsuːpərˈstɪʃən]", translation = "суеверие",
            definition = "A folk belief, with no real reason behind it, that some action brings good or bad luck.",
            definitionNative = "Народная примета: чёрная кошка или разбитое зеркало якобы приносят беду.",
            example = "Out of superstition, he never walks under a ladder on Friday the thirteenth.",
            exampleNative = "Из superstition он никогда не проходит под лестницей в пятницу, тринадцатого.",
            pos = "noun", semanticGroup = "holidays_ethnography", fillInBlankExclusions = listOf(37306L, 37307L, 37309L, 37310L),
            fillInBlankDistractors = listOf("curiosity", "politeness", "generosity", "hospitality", "gratitude", "modesty", "nostalgia", "jealousy", "greed", "laziness", "boredom", "hunger", "homesickness", "loneliness", "ambition", "thrift", "impatience"),
            quizConflicts = listOf(37306L, 37309L)),

        WordEntity(id = 37309, setId = 373, languagePair = "en-ru", rarity = "EPIC",
            original = "taboo", transliteration = "[təˈbuː]", translation = "табу / запрет",
            definition = "A strict cultural ban — something one must never say, touch or eat.",
            definitionNative = "Строгое культурное «нельзя» — то, чего не говорят, не трогают и не едят.",
            example = "The dead chief's name was a taboo: nobody in the tribe dared to say it.",
            exampleNative = "Имя умершего вождя было taboo: никто в племени не смел его произнести.",
            pos = "noun", semanticGroup = "holidays_ethnography", fillInBlankExclusions = listOf(37306L, 37307L, 37308L, 37310L),
            fillInBlankDistractors = listOf("blessing", "greeting", "compliment", "prayer", "toast", "proverb", "lullaby", "riddle", "joke", "slogan", "nickname", "gift", "reward", "celebration", "souvenir", "costume", "hobby"),
            quizConflicts = listOf(37312L, 37308L)),

        WordEntity(id = 37310, setId = 373, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "totem", transliteration = "[ˈtoʊtəm]", translation = "тотем",
            definition = "An animal or plant a clan treats as its sacred ancestor and protector.",
            definitionNative = "Животное или растение, которое род считает священным предком и защитником.",
            example = "The tribe honoured the bear as its totem, a sacred ancestor that protected everyone.",
            exampleNative = "Племя почитало медведя как свой totem — священного предка, который всех защищал.",
            pos = "noun", semanticGroup = "holidays_ethnography", fillInBlankExclusions = listOf(37306L, 37307L, 37308L, 37309L),
            fillInBlankDistractors = listOf("enemy", "rival", "prey", "servant", "prisoner", "pet", "guest", "neighbour", "harvest", "bonfire", "festival", "feast", "banquet", "costume", "dialect", "anthem", "weapon", "recipe")),

        // ── holidays_religious (5) ────────────────────────────────────────

        WordEntity(id = 37311, setId = 373, languagePair = "en-ru", rarity = "EPIC",
            original = "pilgrimage", transliteration = "[ˈpɪlɡrəmɪdʒ]", translation = "паломничество",
            definition = "A long sacred journey to a holy site, often on foot and as a spiritual duty.",
            definitionNative = "Долгое священное путешествие к святому месту — часто пешком, как духовный долг.",
            example = "Barefoot, she made a long pilgrimage to the holy shrine to pray.",
            exampleNative = "Босиком она совершила долгое pilgrimage к святыне, чтобы помолиться.",
            pos = "noun", semanticGroup = "holidays_religious", fillInBlankExclusions = listOf(37312L, 37313L, 37314L, 37315L),
            fillInBlankDistractors = listOf("cruise", "safari", "honeymoon", "business trip", "shopping trip", "school trip", "camping trip", "fishing trip", "sightseeing tour", "treasure hunt", "city break", "ski holiday", "gap year", "picnic", "commute", "diet")),

        WordEntity(id = 37312, setId = 373, languagePair = "en-ru", rarity = "EPIC",
            original = "fasting", transliteration = "[ˈfæstɪŋ]", translation = "пост (воздержание от пищи)",
            definition = "Refusing food for a set time as a religious or health discipline.",
            definitionNative = "Отказ от еды на установленный срок — ради веры или здоровья.",
            example = "During Ramadan, Muslims practise fasting and do not eat or drink until sunset.",
            exampleNative = "Во время Рамадана мусульмане соблюдают fasting и не едят и не пьют до заката.",
            pos = "noun", semanticGroup = "holidays_religious", fillInBlankExclusions = listOf(37311L, 37313L, 37314L, 37315L),
            fillInBlankDistractors = listOf("feasting", "singing", "dancing", "cooking", "baking", "carving", "painting", "sewing", "knitting", "gardening", "fishing", "hunting", "camping", "swimming", "cycling", "boxing", "juggling"),
            quizConflicts = listOf(37309L)),

        WordEntity(id = 37313, setId = 373, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "communion", transliteration = "[kəˈmjuːnjən]", translation = "причастие",
            definition = "A Christian rite of sharing bread and wine in memory of the Last Supper.",
            definitionNative = "Христианский обряд, на котором вкушают хлеб и вино в память о Тайной вечере.",
            example = "At communion, the priest offers believers bread and wine in memory of the Last Supper.",
            exampleNative = "На communion священник предлагает верующим хлеб и вино в память о Тайной вечере.",
            pos = "noun", semanticGroup = "holidays_religious", fillInBlankExclusions = listOf(37311L, 37312L, 37314L, 37315L),
            fillInBlankDistractors = listOf("baptism", "confession", "choir practice", "Sunday school", "breakfast", "bedtime", "sunset", "school", "university", "work", "rehearsal", "reception", "half-time", "check-in", "camp", "kindergarten"),
            quizConflicts = listOf(37314L, 37315L)),

        WordEntity(id = 37314, setId = 373, languagePair = "en-ru", rarity = "EPIC",
            original = "baptism", transliteration = "[ˈbæptɪzəm]", translation = "крещение",
            definition = "A Christian water rite that marks a person joining the church.",
            definitionNative = "Христианский обряд с погружением в воду или окроплением: после него человек входит в церковь.",
            example = "At his baptism, the baby cried when the priest poured holy water on his head.",
            exampleNative = "На своём baptism малыш заплакал, когда священник полил ему голову святой водой.",
            pos = "noun", semanticGroup = "holidays_religious", fillInBlankExclusions = listOf(37311L, 37312L, 37313L, 37315L),
            fillInBlankDistractors = listOf("wedding", "funeral", "confession", "ordination", "coronation", "pilgrimage", "birthday", "graduation", "housewarming", "picnic", "concert", "haircut", "check-up", "vaccination", "breakfast", "interview", "audition"),
            quizConflicts = listOf(37313L, 37315L)),

        WordEntity(id = 37315, setId = 373, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "ordination", transliteration = "[ˌɔːrdəˈneɪʃən]", translation = "рукоположение / посвящение в сан",
            definition = "The solemn ceremony that makes someone a priest or a rabbi.",
            definitionNative = "Торжественный обряд, после которого человек становится пастором, епископом или раввином.",
            example = "He became a priest at his ordination, when the bishop laid hands on his head.",
            exampleNative = "Он стал священником на своём ordination, когда епископ возложил руки ему на голову.",
            pos = "noun", semanticGroup = "holidays_religious", fillInBlankExclusions = listOf(37311L, 37312L, 37313L, 37314L),
            fillInBlankDistractors = listOf("baptism", "christening", "wedding", "funeral", "confession", "coronation", "engagement", "birthday", "retirement", "housewarming", "trial", "audition", "interview", "vaccination", "picnic", "concert", "stag party"),
            quizConflicts = listOf(37313L, 37314L)),

        // ── holidays_pagan_roots (5) ──────────────────────────────────────

        WordEntity(id = 37316, setId = 373, languagePair = "en-ru", rarity = "EPIC",
            original = "midwinter", transliteration = "[ˌmɪdˈwɪntər]", translation = "середина зимы",
            definition = "The darkest time of the year, around late December — long ago, people lit fires on these nights.",
            definitionNative = "Самое тёмное время года, конец декабря — в старину в эти ночи жгли костры.",
            example = "In the Arctic, the sun does not rise at all in midwinter.",
            exampleNative = "В Арктике в midwinter солнце совсем не восходит.",
            pos = "noun", semanticGroup = "holidays_pagan_roots", fillInBlankExclusions = listOf(37301L, 37302L, 37303L, 37304L, 37305L, 37317L, 37318L, 37319L, 37320L),
            fillInBlankDistractors = listOf("midsummer", "summertime", "springtime", "summer", "spring", "late spring", "early autumn", "harvest season", "mid-June", "mid-July", "mid-August", "late August", "mid-May", "early April", "late March", "early September"),
            quizConflicts = listOf(37319L)),

        WordEntity(id = 37317, setId = 373, languagePair = "en-ru", rarity = "EPIC",
            original = "Lughnasadh", transliteration = "[ˈluːnəsə]", translation = "Лугнасад (кельтский праздник урожая)",
            definition = "An old Celtic feast at the start of August, marking the first grain harvest.",
            definitionNative = "Древнее торжество ирландцев в начале августа — в честь первого собранного зерна.",
            example = "The ancient Celts celebrated the first wheat harvest in August with the festival of Lughnasadh.",
            exampleNative = "Древние кельты отмечали первую жатву пшеницы в августе праздником Lughnasadh.",
            pos = "noun", semanticGroup = "holidays_pagan_roots", fillInBlankExclusions = listOf(37301L, 37302L, 37303L, 37304L, 37305L, 37316L, 37318L, 37319L, 37320L),
            fillInBlankDistractors = listOf("Beltane", "Imbolc", "Christmas", "Easter", "Hanukkah", "Diwali", "Ramadan", "Purim", "Passover", "Holi", "Eid", "Epiphany", "Pentecost", "Candlemas", "Mardi Gras", "Lunar New Year", "Halloween"),
            quizConflicts = listOf(37320L, 37318L)),

        WordEntity(id = 37318, setId = 373, languagePair = "en-ru", rarity = "EPIC",
            original = "harvest festival", transliteration = "[ˈhɑːrvɪst ˈfɛstɪvəl]", translation = "праздник урожая",
            definition = "A village feast in late summer or autumn when grain has been gathered.",
            definitionNative = "Деревенское торжество в конце лета или осенью, когда зерно уже собрано.",
            example = "After the wheat was gathered, villagers brought bread and pumpkins to the harvest festival.",
            exampleNative = "Когда пшеницу собрали, жители деревни принесли на harvest festival хлеб и тыквы.",
            pos = "noun", semanticGroup = "holidays_pagan_roots", fillInBlankExclusions = listOf(37316L, 37317L, 37319L, 37320L),
            fillInBlankDistractors = listOf("film festival", "jazz festival", "science fair", "book fair", "job fair", "art exhibition", "fashion show", "dog show", "beauty contest", "poetry evening", "chess tournament", "school play", "sports day", "ice rink", "driving test", "press conference"),
            quizConflicts = listOf(37320L, 37317L)),

        WordEntity(id = 37319, setId = 373, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "bonfire", transliteration = "[ˈbɑːnfaɪər]", translation = "костёр (праздничный)",
            definition = "A tall pile of burning wood lit outdoors for a celebration — old beliefs say it scares evil spirits.",
            definitionNative = "Высокий уличный огонь для торжества — по старым поверьям, отгоняет злых духов.",
            example = "We threw dry branches on the bonfire and danced around it until the flames died.",
            exampleNative = "Мы бросали в bonfire сухие ветки и танцевали вокруг него, пока пламя не погасло.",
            pos = "noun", semanticGroup = "holidays_pagan_roots", fillInBlankExclusions = listOf(37316L, 37317L, 37318L, 37320L),
            fillInBlankDistractors = listOf("maypole", "totem", "wreath", "scarecrow", "snowman", "stage", "carousel", "fountain", "statue", "monument", "tent", "sandcastle", "drum", "piano", "banner", "swing", "carpet", "lawn"),
            quizConflicts = listOf(37316L)),

        WordEntity(id = 37320, setId = 373, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "May Day", transliteration = "[meɪ deɪ]", translation = "Первое мая / Первомай",
            definition = "A spring festival of flowers, ribbons and dancing around a tall pole.",
            definitionNative = "Весеннее торжество с цветами, лентами и танцами вокруг высокого шеста.",
            example = "On May Day, villagers dance around a tall pole with ribbons to welcome spring.",
            exampleNative = "На May Day жители деревни танцуют вокруг высокого шеста с лентами, встречая весну.",
            pos = "noun", semanticGroup = "holidays_pagan_roots", fillInBlankExclusions = listOf(37301L, 37302L, 37303L, 37304L, 37305L, 37316L, 37317L, 37318L, 37319L),
            fillInBlankDistractors = listOf("Christmas Eve", "New Year's Eve", "Halloween", "Thanksgiving", "Valentine's Day", "Independence Day", "Remembrance Day", "Bonfire Night", "Burns Night", "Ash Wednesday", "Good Friday", "Boxing Day", "St Patrick's Day", "Mother's Day", "Father's Day", "April Fools' Day", "Bastille Day"),
            quizConflicts = listOf(37317L, 37318L, 37321L, 37322L, 37323L, 37325L)),

        // ── holidays_modern (5) ───────────────────────────────────────────

        WordEntity(id = 37321, setId = 373, languagePair = "en-ru", rarity = "EPIC",
            original = "civic holiday", transliteration = "[ˈsɪvɪk ˈhɑːlədeɪ]", translation = "гражданский праздник",
            definition = "A non-religious day off marking a national or city event.",
            definitionNative = "Нерелигиозный выходной в честь события из жизни страны или города.",
            example = "City Day is a civic holiday: it celebrates the town, not a religious event.",
            exampleNative = "День города — это civic holiday: он посвящён городу, а не религиозному событию.",
            pos = "noun", semanticGroup = "holidays_modern", fillInBlankExclusions = listOf(37322L, 37323L, 37324L, 37325L),
            fillInBlankDistractors = listOf("church service", "saint's day", "religious feast", "holy day", "fasting period", "funeral service", "baptism ceremony", "harvest supper", "family reunion", "wedding anniversary", "housewarming party", "retirement party", "baby shower", "night shift", "school exam", "driving test", "job interview"),
            quizConflicts = listOf(37320L, 37322L, 37323L, 37324L, 37325L)),

        WordEntity(id = 37322, setId = 373, languagePair = "en-ru", rarity = "EPIC",
            original = "public holiday", transliteration = "[ˈpʌblɪk ˈhɑːlədeɪ]", translation = "государственный праздник",
            definition = "An official day off when shops, banks and schools are normally closed.",
            definitionNative = "Дата, когда почти вся страна отдыхает: закрыты банки, школы и многие магазины.",
            example = "Schools and banks are closed today because it is a public holiday.",
            exampleNative = "Сегодня школы и банки закрыты, потому что это public holiday.",
            pos = "noun", semanticGroup = "holidays_modern", fillInBlankExclusions = listOf(37321L, 37323L, 37324L, 37325L),
            quizConflicts = listOf(37320L, 37321L, 37323L, 37324L, 37325L),
            fillInBlankDistractors = listOf("working day", "business day", "school day", "market day", "weekday morning", "leap year", "busy season", "birthday party", "wedding anniversary", "baby shower", "family dinner", "maths lesson", "training session", "tennis match", "job interview")),

        WordEntity(id = 37323, setId = 373, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "national holiday", transliteration = "[ˈnæʃənəl ˈhɑːlədeɪ]", translation = "национальный праздник",
            definition = "A day off written into a country's law to honour a major shared event.",
            definitionNative = "Выходной, закреплённый законом страны, в честь важного общего события.",
            example = "Bastille Day, the fourteenth of July, is a national holiday in France.",
            exampleNative = "День взятия Бастилии, четырнадцатое июля, — это national holiday во Франции.",
            pos = "noun", semanticGroup = "holidays_modern", fillInBlankExclusions = listOf(37321L, 37322L, 37324L, 37325L),
            fillInBlankDistractors = listOf("religious feast", "saint's day", "fasting period", "church service", "harvest festival", "film festival", "wedding custom", "working day", "family reunion", "baby shower", "wine fair", "flower market", "fashion show", "bicycle race", "cooking contest", "beauty contest", "school exam"),
            quizConflicts = listOf(37320L, 37321L, 37322L, 37324L, 37325L)),

        WordEntity(id = 37324, setId = 373, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "paid leave", transliteration = "[peɪd liːv]", translation = "оплачиваемый отпуск",
            definition = "Time away from work when you still get your salary — for rest, illness or family.",
            definitionNative = "Дни отдыха или болезни, за которые сотрудник всё равно получает деньги.",
            example = "She spent two weeks of paid leave on the beach and still got her salary.",
            exampleNative = "Она провела две недели paid leave на пляже и всё равно получила зарплату.",
            pos = "noun", semanticGroup = "holidays_modern", fillInBlankExclusions = listOf(37321L, 37322L, 37323L, 37325L),
            fillInBlankDistractors = listOf("office work", "factory work", "overtime work", "unpaid work", "night shifts", "staff meetings", "business talks", "job interviews", "military service", "jury service", "hard labour", "computer training", "evening classes", "exam practice", "driving lessons", "medical tests", "court hearings"),
            quizConflicts = listOf(37321L, 37322L, 37323L, 37325L)),

        WordEntity(id = 37325, setId = 373, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "bank holiday", transliteration = "[bæŋk ˈhɑːlədeɪ]", translation = "нерабочий праздничный день (в Британии)",
            definition = "An extra day off in Britain, often a Monday, when most offices and schools close.",
            definitionNative = "Дополнительный выходной у англичан, шотландцев и валлийцев, часто в понедельник.",
            example = "We had a three-day weekend in London because Monday was a bank holiday.",
            exampleNative = "В Лондоне у нас были трёхдневные выходные, потому что в понедельник был bank holiday.",
            pos = "noun", semanticGroup = "holidays_modern", fillInBlankExclusions = listOf(37321L, 37322L, 37323L, 37324L),
            quizConflicts = listOf(37320L, 37321L, 37322L, 37323L, 37324L),
            fillInBlankDistractors = listOf("working day", "business day", "school day", "market day", "delivery day", "shopping day", "washing day", "typical weekday", "normal workday", "busy day", "cold day", "foggy morning", "long shift", "late shift", "full workday")),
    )
}
