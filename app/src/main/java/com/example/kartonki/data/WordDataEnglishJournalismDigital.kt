package com.example.kartonki.data

import com.example.kartonki.data.db.entity.WordEntity
import com.example.kartonki.data.db.entity.WordSetEntity

/**
 * English vocabulary — set 471.
 * Журналистика: fact-checking и цифровая журналистика (L4 / RARE + EPIC).
 *
 * Расширение темы «Журналистика». Дополняет существующие сеты:
 *   - 33        — СМИ и технологии (L2): newspaper, journalist, podcast, blog, anchor.
 *   - 51        — Влияние СМИ и источники (L3): propaganda, disinformation,
 *                 fake news, viral, clickbait, paywall.
 *   - 305 (L4)  — Производство материала: fact-check, lede, op-ed, longform,
 *                 stringer, scoop, embargo, byline, dateline, attribution.
 *   - 311 (L5)  — Архаика типографики: linotype, muckraker, samizdat.
 *
 * Подтема — современная digital-журналистика (середина 2020-х):
 *   fact-checking процедуры (debunk, retraction, correction, source verification,
 *     primary source),
 *   дезинформация и поддельные медиа (misinformation, conspiracy theory,
 *     AI-generated content, manipulated media, doctored image),
 *   цифровые форматы (newsletter, native advertising, sponsored content,
 *     listicle, secondary source),
 *   профессиональная лексика (exclusive, investigative journalism, beat reporter,
 *     Pulitzer, on-background),
 *   workflow и взаимодействие с источниками (off-the-record, OSINT, wire service,
 *     embed, fixer).
 *
 * НЕ дубли с другими en-ru сетами (проверено grep по всем WordDataEnglish*.kt):
 *   propaganda/disinformation/viral/clickbait/paywall (51), fact-check/lede/op-ed/
 *   longform/stringer/scoop/embargo/byline/dateline (305), podcast (33),
 *   deepfake/hoax (Internet L2), ghostwriter (Literature), sponsored post (257
 *   social_media_business — там другой паттерн, у нас sponsored content как
 *   формат материала). exclusive, retraction, correction, debunk, misinformation,
 *   conspiracy theory, OSINT, Pulitzer и прочие — впервые в базе.
 *
 * Распределение редкости (2 смежных уровня по `validate_rarity_spread`):
 *   RARE — 13 слов (отраслевой стандарт цифровой журналистики).
 *   EPIC — 12 слов (продвинутая профлексика: source verification, primary source,
 *          manipulated media, doctored image, secondary source, Pulitzer,
 *          on-background, OSINT, wire service, embed, fixer, listicle no —
 *          listicle = RARE; считаем точно ниже).
 *
 * Пять семантических подгрупп:
 *   journalism_fact_checking   — процедуры проверки фактов (5 слов)
 *   journalism_disinformation  — дезинформация и поддельные медиа (5 слов)
 *   journalism_digital_formats — цифровые форматы материалов (5 слов)
 *   journalism_pro_lexicon     — профлексика репортёра (5 слов)
 *   journalism_workflow        — workflow и взаимодействие с источниками (5 слов)
 *
 * Word IDs: 47101..47125 (setId × 100 + position).
 */
object WordDataEnglishJournalismDigital {

    val sets: List<WordSetEntity> = listOf(
        WordSetEntity(
            id = 471,
            name = "Журналистика",
            description = "Цифровая журналистика: проверка фактов, дезинформация, новые форматы",
            languagePair = "en-ru",
            orderIndex = 471,
            topic = "Журналистика",
            level = 4,
        ),
    )

    val words: List<WordEntity> = listOf(

        // ── journalism_fact_checking (процедуры проверки фактов) ──────────────
        WordEntity(
            id = 47101, original = "debunk", transliteration = "[diːˈbʌŋk]", translation = "развенчивать",
            definition = "To prove that a popular claim, rumour or theory is false by checking the evidence.",
            definitionNative = "Показывать, проверив факты, что популярное утверждение, слух или теория ложны.",
            example = "Simple tests helped scientists debunk the myth that goldfish have no memory.",
            exampleNative = "Простые опыты помогли учёным debunk миф о том, что у золотых рыбок нет памяти.",
            rarity = "RARE", setId = 471, languagePair = "en-ru", pos = "verb",
            semanticGroup = "journalism_fact_checking",
            fillInBlankDistractors = listOf("publish", "translate", "illustrate", "paraphrase", "transcribe", "plagiarise", "sponsor", "advertise", "serialise", "dramatise", "interview", "photograph", "recite", "memorise", "rehearse", "celebrate", "decorate", "bribe"),
            quizConflicts = listOf(47104L, 47102L)),
        WordEntity(
            id = 47102, original = "retraction", transliteration = "[rɪˈtrækʃən]", translation = "опровержение, отзыв публикации",
            definition = "An official statement by a media outlet that withdraws a story shown to be wrong.",
            definitionNative = "Официальное заявление издания: материал неверен, и доверять ему больше нельзя.",
            example = "The whole story was false, so the paper published a retraction and apologised to its readers.",
            exampleNative = "Вся история оказалась ложью, поэтому газета опубликовала retraction и извинилась перед читателями.",
            rarity = "RARE", setId = 471, languagePair = "en-ru", pos = "noun",
            semanticGroup = "journalism_fact_checking", fillInBlankExclusions = listOf(47103L),
            fillInBlankDistractors = listOf("book review", "celebrity interview", "sports report", "weather forecast", "listicle", "podcast", "headline", "preview", "cartoon", "crossword", "horoscope", "quiz", "job advert", "photo gallery", "travel guide", "recipe", "poem", "map"),
            quizConflicts = listOf(47101L, 47103L)),
        WordEntity(
            id = 47103, original = "correction", transliteration = "[kəˈrɛkʃən]", translation = "поправка",
            definition = "A short note that fixes a factual mistake in an already published article.",
            definitionNative = "Короткая заметка, которая уточняет ошибочную деталь в вышедшем материале.",
            example = "The paper misspelled the singer's name, so it printed a correction the next day.",
            exampleNative = "Газета написала имя певицы с ошибкой, поэтому на следующий день напечатала correction.",
            rarity = "RARE", setId = 471, languagePair = "en-ru", pos = "noun",
            semanticGroup = "journalism_fact_checking", fillInBlankExclusions = listOf(47102L),
            fillInBlankDistractors = listOf("cartoon", "crossword", "horoscope", "listicle", "weather map", "TV guide", "travel guide", "job advert", "book extract", "recipe", "puzzle", "sudoku", "bus timetable", "lottery result", "discount coupon", "price list", "calendar", "poem"),
            quizConflicts = listOf(47102L)),
        WordEntity(
            id = 47104, original = "source verification", transliteration = "[sɔːrs ˌvɛrɪfɪˈkeɪʃən]", translation = "проверка источника",
            definition = "Step-by-step checking that the person or document behind a story is real and reliable.",
            definitionNative = "Когда журналист выясняет, кто на самом деле прислал материал и надёжен ли он.",
            example = "Good source verification means checking who sent the photo before you publish it.",
            exampleNative = "Хорошая source verification — это когда выясняют, кто прислал фото, до его публикации.",
            rarity = "EPIC", setId = 471, languagePair = "en-ru", pos = "phrase",
            semanticGroup = "journalism_fact_checking", fillInBlankExclusions = listOf(47105L),
            fillInBlankDistractors = listOf("headline writing", "video editing", "page design", "ad placement", "sports coverage", "film criticism", "food photography", "sound recording", "voice acting", "market research", "brand awareness", "customer service", "time management", "data storage", "team building", "crowd control", "weather forecasting"),
            quizConflicts = listOf(47105L, 47122L, 47115L, 47101L)),
        WordEntity(
            id = 47105, original = "primary source", transliteration = "[ˈpraɪmɛri sɔːrs]", translation = "первичный источник",
            definition = "An original document, witness or recording — the closest possible evidence of an event.",
            definitionNative = "Документ, свидетель или запись прямо с места событий, а не чужой пересказ.",
            example = "A soldier's diary written in the trenches is a primary source for historians of the war.",
            exampleNative = "Солдатский дневник, написанный в окопах, — это primary source для историков той войны.",
            rarity = "EPIC", setId = 471, languagePair = "en-ru", pos = "phrase",
            semanticGroup = "journalism_fact_checking", fillInBlankExclusions = listOf(47104L),
            fillInBlankDistractors = listOf("secondary source", "press release", "news agency", "press conference", "live broadcast", "breaking story", "daily newspaper", "front page", "gossip column", "photo caption", "book review", "weather report", "history textbook", "travel guide", "job reference", "legal contract", "public library", "school subject"),
            quizConflicts = listOf(47104L, 47115L)),

        // ── journalism_disinformation (дезинформация и поддельные медиа) ──────
        WordEntity(
            id = 47106, original = "misinformation", transliteration = "[ˌmɪsɪnfərˈmeɪʃən]", translation = "недостоверная информация",
            definition = "False facts that people share by mistake, honestly believing they are true.",
            definitionNative = "Ложные сведения, которыми делятся без умысла, искренне считая их правдой.",
            example = "False health tips shared by mistake are misinformation, even if people mean well.",
            exampleNative = "Ложные советы о здоровье, которыми делятся по ошибке, — это misinformation, даже если люди хотят добра.",
            rarity = "RARE", setId = 471, languagePair = "en-ru", pos = "noun",
            semanticGroup = "journalism_disinformation",
            fillInBlankDistractors = listOf("journalism", "fact-checking", "breaking news", "live coverage", "investigative reporting", "expert advice", "scientific evidence", "medical research", "common sense", "first aid", "public service", "photography", "copyright", "transparency", "homework", "good manners", "weather forecasting"),
            quizConflicts = listOf(47107L, 47109L, 47110L)),
        WordEntity(
            id = 47107, original = "conspiracy theory", transliteration = "[kənˈspɪrəsi ˈθɪəri]", translation = "теория заговора",
            definition = "An explanation that blames secret powerful groups for events that have ordinary causes.",
            definitionNative = "Объяснение, по которому за обычными событиями тайно стоят могущественные группы.",
            example = "According to one conspiracy theory, a secret group controls the weather.",
            exampleNative = "Согласно одной conspiracy theory, погодой управляет тайная группа.",
            rarity = "RARE", setId = 471, languagePair = "en-ru", pos = "phrase",
            semanticGroup = "journalism_disinformation", fillInBlankExclusions = listOf(47108L, 47109L, 47110L),
            quizConflicts = listOf(47106L),
            fillInBlankDistractors = listOf("weather forecast", "opinion poll", "medical report", "scientific law", "dictionary entry", "travel brochure", "user manual", "job advert", "peace treaty", "train timetable", "road sign", "food label", "price list", "bank statement", "birth certificate", "tax form")),
        WordEntity(
            id = 47108, original = "AI-generated content", transliteration = "[ˌeɪ ˈaɪ ˈʤɛnəreɪtɪd ˈkɒntɛnt]", translation = "контент, созданный ИИ",
            definition = "Text, pictures or video made by a machine learning model, not by a person.",
            definitionNative = "Текст, картинка или видео, которые сделала нейросеть, а не человек.",
            example = "A neural network drew this portrait, so the site labels it as AI-generated content.",
            exampleNative = "Этот портрет нарисовала нейросеть, поэтому сайт помечает его как AI-generated content.",
            rarity = "RARE", setId = 471, languagePair = "en-ru", pos = "phrase",
            semanticGroup = "journalism_disinformation", fillInBlankExclusions = listOf(47107L, 47109L, 47110L),
            fillInBlankDistractors = listOf("breaking news", "live coverage", "investigative journalism", "native advertising", "paid promotion", "eyewitness footage", "archive footage", "wildlife photography", "street photography", "expert opinion", "sports news", "weather data", "legal advice", "oil painting", "ancient art", "classical music", "personal correspondence"),
            quizConflicts = listOf(47109L, 47110L)),
        WordEntity(
            id = 47109, original = "manipulated media", transliteration = "[məˈnɪpjʊleɪtɪd ˈmiːdiə]", translation = "искажённые медиаматериалы",
            definition = "Photos, videos or audio that have been edited to create a false impression of an event.",
            definitionNative = "Фото, видео или аудио, которые изменили так, чтобы обмануть зрителя.",
            example = "The video was slowed down to make him sound drunk, so experts called it manipulated media.",
            exampleNative = "Видео замедлили, чтобы он казался пьяным, поэтому эксперты назвали его manipulated media.",
            rarity = "EPIC", setId = 471, languagePair = "en-ru", pos = "phrase",
            semanticGroup = "journalism_disinformation", fillInBlankExclusions = listOf(47107L, 47108L, 47110L),
            fillInBlankDistractors = listOf("social media", "mass media", "print media", "local media", "independent media", "live coverage", "breaking news", "raw footage", "native advertising", "investigative journalism", "citizen journalism", "objective journalism", "responsible reporting", "eyewitness testimony", "wildlife photography", "classic cinema", "common sense"),
            quizConflicts = listOf(47106L, 47108L, 47110L)),
        WordEntity(
            id = 47110, original = "doctored image", transliteration = "[ˈdɒktərd ˈɪmɪʤ]", translation = "поддельное изображение",
            definition = "A photo secretly altered — for example, with a person added or removed — to mislead viewers.",
            definitionNative = "Фото, которое тайно изменили: например, убрали человека или добавили предмет.",
            example = "Experts proved that the shark had been added to the photo later: it was a doctored image.",
            exampleNative = "Эксперты доказали, что акулу добавили на фото позже: это было doctored image.",
            rarity = "EPIC", setId = 471, languagePair = "en-ru", pos = "phrase",
            semanticGroup = "journalism_disinformation", fillInBlankExclusions = listOf(47107L, 47109L),
            quizConflicts = listOf(47106L, 47108L, 47109L),
            fillInBlankDistractors = listOf("family portrait", "passport photo", "school photo", "wedding picture", "baby picture", "selfie", "close-up", "landscape shot", "black-and-white print", "front page", "press pass", "bird's-eye view", "genuine photo", "live broadcast", "weather map")),

        // ── journalism_digital_formats (цифровые форматы материалов) ──────────
        WordEntity(
            id = 47111, original = "newsletter", transliteration = "[ˈnuːzlɛtər]", translation = "рассылка",
            definition = "A regular email publication a journalist sends directly to readers who subscribed.",
            definitionNative = "Регулярная email-публикация, которую журналист отправляет подписавшимся читателям.",
            example = "I subscribed to her weekly newsletter, and it lands in my inbox every Monday.",
            exampleNative = "Я подписался на её еженедельную newsletter, и она приходит мне на почту каждый понедельник.",
            rarity = "RARE", setId = 471, languagePair = "en-ru", pos = "noun",
            semanticGroup = "journalism_digital_formats", fillInBlankExclusions = listOf(47114L),
            fillInBlankDistractors = listOf("TV series", "press conference", "staff meeting", "exhibition", "quiz night", "street market", "yoga class", "piano lesson", "choir practice", "football match", "food delivery", "shopping list", "cleaning rota", "bus pass", "salary", "day off")),
        WordEntity(
            id = 47112, original = "native advertising", transliteration = "[ˈneɪtɪv ˈædvərtaɪzɪŋ]", translation = "нативная реклама",
            definition = "Paid promotion disguised as an ordinary article so that it blends in with the site.",
            definitionNative = "Платный материал, который маскируется под обычную статью сайта.",
            example = "The article looked like normal news, but it was native advertising for a mattress brand.",
            exampleNative = "Статья выглядела как обычная новость, но это была native advertising бренда матрасов.",
            rarity = "RARE", setId = 471, languagePair = "en-ru", pos = "phrase",
            semanticGroup = "journalism_digital_formats", fillInBlankExclusions = listOf(47113L, 47115L),
            fillInBlankDistractors = listOf("investigative journalism", "breaking news", "live coverage", "war reporting", "fact-checking", "sports commentary", "film criticism", "celebrity gossip", "photo editing", "weather forecasting", "legal advice", "customer support", "technical support", "job training", "data storage", "office furniture", "foreign policy"),
            quizConflicts = listOf(47113L)),
        WordEntity(
            id = 47113, original = "sponsored content", transliteration = "[ˈspɒnsərd ˈkɒntɛnt]", translation = "спонсорский материал",
            definition = "An article or video paid for by a brand and clearly labelled as such above the headline.",
            definitionNative = "Статья или видео, за которые заплатил бренд, с честной пометкой об этом.",
            example = "A bank paid for this article, so the words 'sponsored content' appear above the headline.",
            exampleNative = "За эту статью заплатил банк, поэтому над заголовком стоят слова «sponsored content».",
            rarity = "RARE", setId = 471, languagePair = "en-ru", pos = "phrase",
            semanticGroup = "journalism_digital_formats", fillInBlankExclusions = listOf(47112L, 47115L),
            fillInBlankDistractors = listOf("breaking news", "live coverage", "war reporting", "citizen journalism", "sports commentary", "celebrity gossip", "literary criticism", "political satire", "eyewitness testimony", "archive material", "classified information", "science fiction", "weather data", "local history", "common knowledge"),
            quizConflicts = listOf(47112L)),
        WordEntity(
            id = 47114, original = "listicle", transliteration = "[ˈlɪstɪkəl]", translation = "статья-список",
            definition = "An article made of numbered points — ten tips, seven mistakes or five places to visit.",
            definitionNative = "Материал из пронумерованных пунктов — например, десять советов или семь ошибок.",
            example = "Her listicle names ten beaches, each with a number, a photo and two short lines.",
            exampleNative = "В её listicle перечислены десять пляжей, у каждого — номер, фото и две короткие строчки.",
            rarity = "RARE", setId = 471, languagePair = "en-ru", pos = "noun",
            semanticGroup = "journalism_digital_formats", fillInBlankExclusions = listOf(47111L),
            fillInBlankDistractors = listOf("obituary", "editorial", "film review", "war report", "retraction", "cartoon", "horoscope", "crossword", "weather forecast", "biography", "political speech", "love letter", "school report", "legal contract", "birth certificate", "press pass", "recipe")),
        WordEntity(
            id = 47115, original = "secondary source", transliteration = "[ˈsɛkənˌdɛri sɔːrs]", translation = "вторичный источник",
            definition = "Material that retells or analyses an event without being direct evidence of it.",
            definitionNative = "Материал, который пересказывает или разбирает событие с чужих слов.",
            example = "A modern textbook about ancient Rome is a secondary source, not direct evidence.",
            exampleNative = "Современный учебник о Древнем Риме — это secondary source, а не прямое свидетельство.",
            rarity = "EPIC", setId = 471, languagePair = "en-ru", pos = "phrase",
            semanticGroup = "journalism_digital_formats", fillInBlankExclusions = listOf(47112L, 47113L),
            fillInBlankDistractors = listOf("primary source", "press release", "news agency", "breaking story", "live broadcast", "daily newspaper", "front page", "gossip column", "war diary", "love letter", "birth certificate", "museum exhibit", "historical site", "treasure map", "family photo", "personal memory", "job reference"),
            quizConflicts = listOf(47104L, 47105L)),

        // ── journalism_pro_lexicon (профлексика репортёра) ────────────────────
        WordEntity(
            id = 47116, original = "exclusive", transliteration = "[ɪkˈskluːsɪv]", translation = "эксклюзив",
            definition = "A story that one newspaper gets first, before any rival can publish it.",
            definitionNative = "Материал, который одно издание выпускает раньше всех конкурентов.",
            example = "No other paper had the story: it was our exclusive, and rivals were furious.",
            exampleNative = "Ни у одной другой газеты не было этой истории: это был наш exclusive, и конкуренты были в ярости.",
            rarity = "RARE", setId = 471, languagePair = "en-ru", pos = "noun",
            semanticGroup = "journalism_pro_lexicon",
            fillInBlankDistractors = listOf("retraction", "correction", "obituary", "book review", "caption", "cartoon", "crossword", "horoscope", "weather forecast", "typo", "deadline", "newsroom", "archive", "subscription", "press pass", "editor", "photographer", "logo", "printer"),
            quizConflicts = listOf(47117L)),
        WordEntity(
            id = 47117, original = "investigative journalism", transliteration = "[ɪnˈvɛstɪɡətɪv ˈʤɜːrnəlɪzəm]", translation = "расследовательская журналистика",
            definition = "Long-form reporting that uncovers wrongdoing hidden by powerful people or institutions.",
            definitionNative = "Репортажи, которые готовят месяцами, чтобы раскрыть чьи-то тайные нарушения.",
            example = "Months of investigative journalism revealed that the factory was secretly poisoning the river.",
            exampleNative = "Месяцы investigative journalism показали, что завод тайно отравлял реку.",
            rarity = "RARE", setId = 471, languagePair = "en-ru", pos = "phrase",
            semanticGroup = "journalism_pro_lexicon", fillInBlankExclusions = listOf(47118L, 47120L),
            fillInBlankDistractors = listOf("sports commentary", "native advertising", "celebrity gossip", "film criticism", "travel writing", "food blogging", "fashion photography", "page design", "weather forecasting", "voice training", "language learning", "home schooling", "job hunting", "wedding planning", "unpaid leave", "physical therapy", "strict dieting"),
            quizConflicts = listOf(47122L, 47116L, 47118L)),
        WordEntity(
            id = 47118, original = "beat reporter", transliteration = "[biːt rɪˈpɔːrtər]", translation = "профильный корреспондент",
            definition = "A journalist who covers one topic, such as courts or technology, week after week.",
            definitionNative = "Журналист, который из недели в неделю освещает одну тему — например, суды или технологии.",
            example = "Our beat reporter has covered the city courts, and nothing else, for ten years.",
            exampleNative = "Наш beat reporter уже десять лет освещает городские суды — и ничего больше.",
            rarity = "RARE", setId = 471, languagePair = "en-ru", pos = "phrase",
            semanticGroup = "journalism_pro_lexicon", fillInBlankExclusions = listOf(47117L, 47120L),
            fillInBlankDistractors = listOf("film critic", "food blogger", "newsreader", "news anchor", "weather presenter", "sports commentator", "gossip columnist", "travel writer", "war correspondent", "fashion editor", "copy editor", "radio host", "cartoonist", "crossword setter", "sound engineer", "delivery driver", "paperboy"),
            quizConflicts = listOf(47124L, 47117L)),
        WordEntity(
            id = 47119, original = "Pulitzer", transliteration = "[ˈpʊlɪtsər]", translation = "Пулитцеровская премия",
            definition = "The top American award for journalism, also given for books, drama and music.",
            definitionNative = "Самая престижная награда США за журналистику, её дают и за книги, пьесы и музыку.",
            example = "The reporter won a Pulitzer, the highest honour in American journalism.",
            exampleNative = "Репортёр получил Pulitzer — высшую награду в американской журналистике.",
            rarity = "EPIC", setId = 471, languagePair = "en-ru", pos = "noun",
            semanticGroup = "journalism_pro_lexicon",
            fillInBlankDistractors = listOf("Nobel", "Booker", "Grammy", "Tony", "BAFTA", "Golden Globe", "Golden Lion", "Golden Bear", "Golden Raspberry", "Brit Award", "Turner Prize", "Fields Medal", "World Cup", "Stanley Cup", "Grand Slam", "Michelin Star", "Victoria Cross")),
        WordEntity(
            id = 47120, original = "on background", transliteration = "[ɒn ˈbækɡraʊnd]", translation = "на условиях анонимности",
            definition = "When a reporter may use what someone says but must not name them.",
            definitionNative = "Когда слова собеседника печатать можно, а его имя — нет.",
            example = "She spoke on background, so the article quotes her only as a company insider.",
            exampleNative = "Она говорила on background, поэтому статья цитирует её лишь как источник внутри компании.",
            rarity = "EPIC", setId = 471, languagePair = "en-ru", pos = "phrase",
            semanticGroup = "journalism_pro_lexicon", fillInBlankExclusions = listOf(47117L, 47118L),
            quizConflicts = listOf(47121L),
            fillInBlankDistractors = listOf("on air", "on stage", "on screen", "on site", "off topic", "off key", "non-stop", "face to face", "on television", "in public", "at length", "on schedule", "too fast", "fluently", "loudly", "in rhyme", "in Latin")),

        // ── journalism_workflow (workflow и взаимодействие с источниками) ─────
        WordEntity(
            id = 47121, original = "off the record", transliteration = "[ˌɒf ðə ˈrɛkɔːrd]", translation = "не для печати",
            definition = "When nothing a person tells a reporter may appear in the story at all.",
            definitionNative = "Когда сказанное журналисту нельзя публиковать ни в каком виде.",
            example = "This is off the record, so please put your notebook away and don't publish a word.",
            exampleNative = "Это off the record, поэтому уберите, пожалуйста, блокнот и не публикуйте ни слова.",
            rarity = "RARE", setId = 471, languagePair = "en-ru", pos = "phrase",
            semanticGroup = "journalism_workflow", fillInBlankExclusions = listOf(47123L),
            quizConflicts = listOf(47120L),
            fillInBlankDistractors = listOf("word for word", "up to date", "well written", "well researched", "easy to read", "free of errors", "based on facts", "worth reading", "good for sales", "out of print", "on the front page", "in black and white", "on special offer", "in high demand", "ready to print", "open to everyone", "known worldwide")),
        WordEntity(
            id = 47122, original = "OSINT", transliteration = "[ˈɒsɪnt]", translation = "разведка по открытым источникам",
            definition = "Finding facts in public maps, satellite images and social media posts.",
            definitionNative = "Поиск сведений в публичных картах, снимках и соцсетях, доступных каждому.",
            example = "With OSINT, she located the house using only public maps and holiday photos.",
            exampleNative = "С помощью OSINT она нашла этот дом, используя только общедоступные карты и фото из отпуска.",
            rarity = "EPIC", setId = 471, languagePair = "en-ru", pos = "noun",
            semanticGroup = "journalism_workflow", fillInBlankExclusions = listOf(47124L, 47125L),
            fillInBlankDistractors = listOf("CGI", "HTML", "HTTP", "SMS", "LED", "STEM", "DIY", "CPR", "BMI", "VAT", "GDP", "GMT", "RSVP", "FOMO", "UNESCO", "FIFA", "UEFA", "WWF"),
            quizConflicts = listOf(47104L, 47117L)),
        WordEntity(
            id = 47123, original = "wire service", transliteration = "[ˈwaɪər ˈsɜːrvɪs]", translation = "новостное агентство",
            definition = "A company that sells ready-made news reports to many newspapers and broadcasters.",
            definitionNative = "Компания, которая продаёт свежие сообщения о событиях сразу многим изданиям.",
            example = "Our paper has no staff abroad, so it buys foreign news from a wire service.",
            exampleNative = "У нашей газеты нет сотрудников за границей, поэтому она покупает зарубежные новости у wire service.",
            rarity = "EPIC", setId = 471, languagePair = "en-ru", pos = "phrase",
            semanticGroup = "journalism_workflow", fillInBlankExclusions = listOf(47121L),
            fillInBlankDistractors = listOf("gossip column", "news anchor", "radio host", "printing press", "film studio", "record label", "TV guide", "press pass", "weather station", "postal service", "phone company", "travel agency", "public library", "bookshop", "cinema chain", "museum shop", "dating site", "taxi firm")),
        WordEntity(
            id = 47124, original = "embed", transliteration = "[ɪmˈbɛd]", translation = "прикомандированный журналист",
            definition = "A reporter who lives and travels with a military unit to cover it from inside.",
            definitionNative = "Репортёр, который живёт и ездит вместе с воинской частью, чтобы писать о ней.",
            example = "The paper sent her as its embed, so she lived in a tent with the soldiers.",
            exampleNative = "Газета отправила её как своего embed, поэтому она жила в палатке с солдатами.",
            rarity = "EPIC", setId = 471, languagePair = "en-ru", pos = "noun",
            semanticGroup = "journalism_workflow", fillInBlankExclusions = listOf(47122L),
            fillInBlankDistractors = listOf("film critic", "food critic", "fashion columnist", "gossip columnist", "cartoonist", "newsreader", "proofreader", "crossword setter", "weather presenter", "travel writer", "art director", "web designer", "sales manager", "librarian", "receptionist", "accountant", "lawyer", "printer"),
            quizConflicts = listOf(47125L, 47118L)),
        WordEntity(
            id = 47125, original = "fixer", transliteration = "[ˈfɪksər]", translation = "фиксер",
            definition = "A local contact in a foreign country who arranges interviews, translation and logistics for a reporter.",
            definitionNative = "Местный помощник в чужой стране, организующий интервью, перевод и логистику для репортёра.",
            example = "The foreign crew hired a local fixer to translate, drive and arrange interviews.",
            exampleNative = "Иностранная съёмочная группа наняла местного fixer, чтобы он переводил, водил машину и договаривался об интервью.",
            rarity = "EPIC", setId = 471, languagePair = "en-ru", pos = "noun",
            semanticGroup = "journalism_workflow", fillInBlankExclusions = listOf(47122L, 47124L),
            fillInBlankDistractors = listOf("photographer", "cameraman", "sound engineer", "make-up artist", "columnist", "cartoonist", "film critic", "newsreader", "DJ", "chef", "plumber", "electrician", "barber", "florist", "tailor", "dentist", "lifeguard", "babysitter", "goalkeeper"),
            quizConflicts = listOf(47124L)),
    )
}
