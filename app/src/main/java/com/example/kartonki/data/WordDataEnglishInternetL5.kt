package com.example.kartonki.data

import com.example.kartonki.data.db.entity.WordEntity
import com.example.kartonki.data.db.entity.WordSetEntity

/**
 * English vocabulary — Интернет и соцсети (L5, EPIC+LEGENDARY).
 *
 * Set 394: «Интернет и соцсети» — носитель/архаика индустрии/философия/
 *          продвинутая культура. Архаика индустрии (BBS, USENET, Geocities,
 *          dial-up, webring), философия сети (cyberspace, panopticon,
 *          surveillance capitalism, attention economy, technosphere),
 *          продвинутая безопасность (cypherpunk, end-to-end, threat model,
 *          onion routing, air gap), продвинутая культура (Web3, metaverse,
 *          posthuman, parasocial, hyperreality), литературные описания
 *          (digerati, neo-Luddite, algorithmic, datafication, platformization).
 *
 * Тема «Интернет и соцсети» — продолжение L1 (set 390), L2 (set 391),
 * L3 (set 392). L4 (set 393) — соседний уровень (B2-C1), создаётся в той
 * же волне параллельным агентом. Чтобы избежать дублей с L4, этот сет
 * строго придерживается LEGENDARY-уровня — устаревшие термины индустрии,
 * философские категории, литературные описания, — а не базовые
 * технические термины.
 *
 * Все 25 слов этого сета не пересекаются ни с одним существующим английским
 * словом в базе (проверено grep по `original = "..."`). В частности обойдены
 * уже занятые слова: blockchain, steganography, cryptography, zero-day, VPN,
 * honeypot (set 235/247 Expanded), encryption (set 39), zeitgeist (set 77),
 * surveillance (set 69), technocracy (Expanded), hyperlink (set 51), sandbox
 * (Expanded/EntertainmentL1L2L3), deplatforming (set 392 InternetL3).
 *
 * Распределение редкости: 18 LEGENDARY + 7 EPIC — два смежных уровня (C1 + C2+).
 *
 * SemanticGroups (5 × 5):
 *   internet_l5_archaic_tech         — BBS, USENET, Geocities, dial-up, webring
 *   internet_l5_philosophy           — cyberspace, panopticon, surveillance capitalism, attention economy, technosphere
 *   internet_l5_advanced_security    — cypherpunk, end-to-end, threat model, onion routing, air gap
 *   internet_l5_culture_advanced     — Web3, metaverse, posthuman, parasocial, hyperreality
 *   internet_l5_descriptive          — digerati, neo-Luddite, algorithmic, datafication, platformization
 *
 * Word IDs: setId × 100 + position (39401..39425).
 *
 * fillInBlankExclusions / isFillInBlankSafe — НЕ задаются здесь. Заполнятся
 * через FILL_IN_BLANK pipeline централизованно после wave (известный баг:
 * если выставить заранее, pipeline пропустит запись).
 */
object WordDataEnglishInternetL5 {

    val sets: List<WordSetEntity> = listOf(
        WordSetEntity(
            id = 394,
            languagePair = "en-ru",
            orderIndex = 394,
            name = "Интернет и соцсети",
            description = "Архаика индустрии, философия и продвинутая культура сети",
            topic = "Интернет и соцсети",
            level = 5,
        ),
    )

    val words: List<WordEntity> = listOf(

        // ╔══════════════════════════════════════════════════════════════════╗
        // ║ Set 394 — Интернет и соцсети: носитель/архаика (L5, EPIC+LEGENDARY) ║
        // ╚══════════════════════════════════════════════════════════════════╝

        // ── internet_l5_archaic_tech (5) ──────────────────────────────────

        WordEntity(id = 39401, setId = 394, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "BBS",
            transliteration = "[ˌbi bi ˈɛs]",
            translation = "электронная доска объявлений",
            definition = "An old service people reached by modem to post messages and swap files before the web.",
            definitionNative = "Старый сервис до эпохи веба: к нему звонили по модему, чтобы оставить сообщение или скачать файл.",
            example = "In the eighties, you rang a BBS by modem to read messages and swap files.",
            exampleNative = "В восьмидесятых на BBS звонили по модему, чтобы читать сообщения и обмениваться файлами.",
            pos = "noun", semanticGroup = "internet_l5_archaic_tech", fillInBlankExclusions = listOf(39403L, 39404L, 39405L),
            fillInBlankDistractors = listOf("PDF", "GIF", "CD", "DVD", "JPEG", "CPU", "GPU", "PIN", "barcode", "keyboard", "joystick", "podcast", "selfie", "screensaver", "webcam", "hashtag", "wallpaper"),
            quizConflicts = listOf(39402L, 39403L, 39404L)),

        WordEntity(id = 39402, setId = 394, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "Usenet",
            transliteration = "[ˈjuzˌnɛt]",
            translation = "Юзнет (старая система дискуссионных групп)",
            definition = "A worldwide system of discussion newsgroups that thrived long before social media existed.",
            definitionNative = "Всемирное собрание тематических конференций, где люди спорили и переписывались задолго до соцсетей.",
            example = "In the 1980s, before the web existed, people argued in the newsgroups of Usenet.",
            exampleNative = "В 1980-х, когда веба ещё не было, люди спорили в группах новостей Usenet.",
            pos = "noun", semanticGroup = "internet_l5_archaic_tech", fillInBlankExclusions = listOf(39401L, 39403L, 39404L, 39405L),
            fillInBlankDistractors = listOf("Instagram", "TikTok", "YouTube", "Spotify", "Netflix", "Snapchat", "Twitter", "WhatsApp", "Pinterest", "Telegram", "LinkedIn", "Airbnb", "Uber", "Tinder", "Skype", "Zoom", "Wikipedia"),
            quizConflicts = listOf(39401L, 39403L)),

        WordEntity(id = 39403, setId = 394, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "GeoCities",
            transliteration = "[ˌʤioʊˈsɪtiz]",
            translation = "«Геоситиз» (бесплатный хостинг личных страниц)",
            definition = "A nineties hosting service where amateurs built bright cluttered home pages by hand.",
            definitionNative = "Популярный в девяностых сервис, где любители сами собирали свои первые пёстрые сайты.",
            example = "In the nineties, fans built their first free home pages on GeoCities.",
            exampleNative = "В девяностых фанаты делали свои первые бесплатные домашние страницы на GeoCities.",
            pos = "noun", semanticGroup = "internet_l5_archaic_tech", fillInBlankExclusions = listOf(39401L, 39402L, 39404L, 39405L),
            fillInBlankDistractors = listOf("Instagram", "TikTok", "Spotify", "Netflix", "Snapchat", "WhatsApp", "Telegram", "Uber", "Airbnb", "Tinder", "Zoom", "Wikipedia", "YouTube", "Pinterest", "LinkedIn", "Skype", "Twitter"),
            quizConflicts = listOf(39401L, 39402L, 39405L)),

        WordEntity(id = 39404, setId = 394, languagePair = "en-ru", rarity = "EPIC",
            original = "dial-up",
            transliteration = "[ˈdaɪəl ʌp]",
            translation = "диалап, модемный доступ в интернет",
            definition = "An old way of joining the network through a phone line and a screeching modem.",
            definitionNative = "Старый медленный способ выйти в сеть — по телефонной линии, под писк и скрежет.",
            example = "The modem screeched as dial-up slowly connected us through the phone line.",
            exampleNative = "Модем скрежетал, пока dial-up медленно подключал нас по телефонной линии.",
            pos = "noun", semanticGroup = "internet_l5_archaic_tech", fillInBlankExclusions = listOf(39401L, 39402L, 39403L, 39405L),
            quizConflicts = listOf(39401L),
            fillInBlankDistractors = listOf("Bluetooth", "spam", "antivirus", "encryption", "electricity", "satnav", "autocorrect", "clickbait", "malware", "streaming", "television", "blogging", "podcasting", "spellcheck", "karaoke", "photocopying")),

        WordEntity(id = 39405, setId = 394, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "webring",
            transliteration = "[ˈwɛbˌrɪŋ]",
            translation = "веб-кольцо",
            definition = "An old chain of related amateur sites linked one to the next in a circular loop.",
            definitionNative = "Старая цепочка любительских сайтов на одну тему: каждый ведёт на следующий, и так по кругу.",
            example = "Each site in the webring linked to the next, and the last one to the first.",
            exampleNative = "Каждый сайт в webring ссылался на следующий, а последний — на первый.",
            pos = "noun", semanticGroup = "internet_l5_archaic_tech", fillInBlankExclusions = listOf(39401L, 39402L, 39403L, 39404L),
            fillInBlankDistractors = listOf("inbox", "password", "hashtag", "ringtone", "keyboard", "chatroom", "username", "selfie", "firewall", "webcam", "podcast", "emoji", "livestream", "antivirus", "screenshot", "voicemail", "cursor"),
            quizConflicts = listOf(39403L)),

        // ── internet_l5_philosophy (5) ────────────────────────────────────

        WordEntity(id = 39406, setId = 394, languagePair = "en-ru", rarity = "EPIC",
            original = "cyberspace",
            transliteration = "[ˈsaɪbərˌspeɪs]",
            translation = "киберпространство",
            definition = "The imagined non-physical realm in which digital communication and identity unfold.",
            definitionNative = "Воображаемый мир без стен и расстояний, где люди общаются через компьютерные сети.",
            example = "In the novel, hackers plug their minds into cyberspace and fly among glowing data.",
            exampleNative = "В романе хакеры подключают свой разум к cyberspace и летают среди светящихся данных.",
            pos = "noun", semanticGroup = "internet_l5_philosophy", fillInBlankExclusions = listOf(39407L, 39408L, 39409L, 39410L, 39416L, 39417L, 39420L),
            fillInBlankDistractors = listOf("spam", "clickbait", "paperwork", "piracy", "privacy", "copyright", "parliament", "bankruptcy", "wallpaper", "poverty", "plastic", "spelling", "autocorrect", "advertising", "voicemail", "punctuation", "shareware"),
            quizConflicts = listOf(39416L, 39417L, 39410L, 39420L)),

        WordEntity(id = 39407, setId = 394, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "panopticon",
            transliteration = "[pəˈnɑptɪkən]",
            translation = "паноптикон, система тотальной слежки",
            definition = "A round prison where one hidden guard can see every cell — now an image of constant watching.",
            definitionNative = "Круглая тюрьма, где один скрытый сторож видит каждую камеру, — образ постоянного надзора.",
            example = "In the panopticon, one guard in a central tower could watch every prisoner.",
            exampleNative = "В panopticon один охранник в центральной башне мог следить за каждым заключённым.",
            pos = "noun", semanticGroup = "internet_l5_philosophy", fillInBlankExclusions = listOf(39406L, 39408L, 39409L, 39410L, 39420L),
            fillInBlankDistractors = listOf("greenhouse", "bakery", "library", "theatre", "gallery", "planetarium", "aquarium", "observatory", "cathedral", "nursery", "laboratory", "gymnasium", "supermarket", "ballroom", "vineyard", "pharmacy", "orchestra"),
            quizConflicts = listOf(39408L)),

        WordEntity(id = 39408, setId = 394, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "surveillance capitalism",
            transliteration = "[sərˈveɪləns ˈkæpɪtəˌlɪzəm]",
            translation = "надзорный капитализм",
            definition = "An economic order that turns private behaviour into raw material for prediction and profit.",
            definitionNative = "Хозяйственный строй, при котором сведения о частной жизни людей становятся сырьём для прогнозов и прибыли.",
            example = "Selling predictions based on our every click is the heart of surveillance capitalism.",
            exampleNative = "Продажа прогнозов, построенных на каждом нашем клике, — суть surveillance capitalism.",
            pos = "noun", semanticGroup = "internet_l5_philosophy", fillInBlankExclusions = listOf(39406L, 39407L, 39409L, 39410L, 39411L, 39414L, 39416L, 39417L, 39420L, 39424L, 39425L),
            fillInBlankDistractors = listOf("data protection", "freedom of speech", "fair trade", "organic farming", "public transport", "civil engineering", "net neutrality", "cloud storage", "graphic design", "space exploration", "charity work", "remote work", "quantum physics", "distance learning", "video editing", "password security", "file sharing"),
            quizConflicts = listOf(39424L, 39409L, 39425L, 39407L)),

        WordEntity(id = 39409, setId = 394, languagePair = "en-ru", rarity = "EPIC",
            original = "attention economy",
            transliteration = "[əˈtɛnʃən ɪˈkɑnəmi]",
            translation = "экономика внимания",
            definition = "A system where people's limited focus is the prize that apps and adverts fight over.",
            definitionNative = "Рынок, где главный товар — наше время и интерес, за которые борются приложения и реклама.",
            example = "In the attention economy, apps compete to keep your eyes on the screen.",
            exampleNative = "В attention economy приложения соревнуются за то, чтобы удержать твой взгляд на экране.",
            pos = "noun", semanticGroup = "internet_l5_philosophy", fillInBlankExclusions = listOf(39406L, 39407L, 39408L, 39410L, 39417L, 39425L),
            quizConflicts = listOf(39408L, 39425L),
            fillInBlankDistractors = listOf("food chain", "solar system", "black market", "housing market", "green economy", "space race", "job market", "gold rush", "supply chain", "stock market", "opening ceremony", "nervous system", "water cycle", "fishing industry", "ice age", "steel industry")),

        WordEntity(id = 39410, setId = 394, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "technosphere",
            transliteration = "[ˈtɛknoʊˌsfɪr]",
            translation = "техносфера",
            definition = "Everything people have built around the planet — wires, roads, satellites, machines and waste.",
            definitionNative = "Всё, чем люди опутали планету, — провода, дороги, спутники, машины и свалки.",
            example = "Roads, cables, satellites and machines together form the technosphere.",
            exampleNative = "Дороги, кабели, спутники и машины вместе образуют technosphere.",
            pos = "noun", semanticGroup = "internet_l5_philosophy", fillInBlankExclusions = listOf(39406L, 39407L, 39408L, 39409L, 39417L, 39424L, 39425L),
            fillInBlankDistractors = listOf("biosphere", "atmosphere", "hydrosphere", "stratosphere", "rainforest", "coastline", "wilderness", "climate", "countryside", "solar system", "ozone layer", "food chain", "permafrost", "seabed", "tundra", "equator", "savannah"),
            quizConflicts = listOf(39425L, 39406L)),

        // ── internet_l5_advanced_security (5) ─────────────────────────────

        WordEntity(id = 39411, setId = 394, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "cypherpunk",
            transliteration = "[ˈsaɪfərˌpʌŋk]",
            translation = "шифропанк",
            definition = "A member of the movement that defends privacy by writing and spreading strong cryptography.",
            definitionNative = "Сторонник движения, отстаивающего право на тайну личной жизни с помощью стойкой криптографии.",
            example = "As a true cypherpunk, he wrote encryption software to protect everyone's privacy.",
            exampleNative = "Как истинный cypherpunk, он писал программы для шифрования, чтобы защитить приватность каждого.",
            pos = "noun", semanticGroup = "internet_l5_advanced_security", fillInBlankExclusions = listOf(39413L, 39414L, 39415L, 39416L),
            fillInBlankDistractors = listOf("troll", "spammer", "scammer", "streamer", "influencer", "technophobe", "gourmet", "snob", "bookworm", "cosplayer", "vegetarian", "sportsman", "poet", "nomad", "aristocrat")),

        WordEntity(id = 39412, setId = 394, languagePair = "en-ru", rarity = "EPIC",
            original = "end-to-end",
            transliteration = "[ˈɛnd tu ˈɛnd]",
            translation = "сквозной (о шифровании)",
            definition = "Of encryption that lets only the two people in a chat read the messages.",
            definitionNative = "О такой защите переписки, когда прочесть её могут только сами собеседники, но не сервис.",
            example = "The app uses end-to-end encryption, so even its makers can't read your chats.",
            exampleNative = "В приложении есть end-to-end шифрование, поэтому прочитать твои чаты не могут даже его создатели.",
            pos = "adjective", semanticGroup = "internet_l5_advanced_security", fillInBlankExclusions = listOf(39411L, 39414L, 39416L),
            fillInBlankDistractors = listOf("weak", "broken", "outdated", "faulty", "fake", "poor", "careless", "flawed", "insecure", "unreliable", "half-finished", "second-rate", "amateur", "primitive", "leaky", "sloppy", "out-of-date"),
            quizConflicts = listOf(39414L, 39415L)),

        WordEntity(id = 39413, setId = 394, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "threat model",
            transliteration = "[θrɛt ˈmɑdəl]",
            translation = "модель угроз",
            definition = "A formal map of who might attack a system, by what means, and what they could gain.",
            definitionNative = "Формальная карта того, кто может напасть на систему, какими средствами и что он с этого получит.",
            example = "First, write a threat model: who might attack your system, and how?",
            exampleNative = "Сначала составьте threat model: кто может атаковать вашу систему и как?",
            pos = "noun", semanticGroup = "internet_l5_advanced_security", fillInBlankExclusions = listOf(39411L, 39414L, 39415L),
            fillInBlankDistractors = listOf("user manual", "love letter", "shopping list", "cover letter", "thank-you note", "press release", "lesson plan", "birthday card", "travel guide", "film review", "sales report", "fairy tale", "meeting agenda", "job advert", "book review", "product description")),

        WordEntity(id = 39414, setId = 394, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "onion routing",
            transliteration = "[ˈʌnjən ˈrutɪŋ]",
            translation = "луковая маршрутизация",
            definition = "A way of hiding traffic by wrapping it in layers, each peeled off only by the next relay.",
            definitionNative = "Способ скрывать трафик, упаковывая его слоями, которые снимает по одному каждый следующий узел.",
            example = "The Tor browser uses onion routing to hide its users behind layers of encryption.",
            exampleNative = "Браузер Tor использует onion routing, чтобы скрывать своих пользователей за слоями шифрования.",
            pos = "noun", semanticGroup = "internet_l5_advanced_security", fillInBlankExclusions = listOf(39402L, 39411L, 39413L, 39415L, 39416L),
            fillInBlankDistractors = listOf("voice recognition", "machine learning", "cloud storage", "spam filtering", "facial recognition", "file sharing", "online banking", "image editing", "video streaming", "data mining", "web design", "screen sharing", "speed dialling", "predictive text", "targeted advertising", "spell checking", "fingerprint scanning"),
            quizConflicts = listOf(39412L, 39415L)),

        WordEntity(id = 39415, setId = 394, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "air gap",
            transliteration = "[ɛr ɡæp]",
            translation = "воздушный зазор, физическая изоляция от сети",
            definition = "A physical separation between a sensitive machine and any network — no cable, no wireless.",
            definitionNative = "Когда важный компьютер намеренно ни к чему не подключён — ни кабелем, ни по Wi-Fi.",
            example = "Thanks to its air gap, the secret computer had no link to any network.",
            exampleNative = "Благодаря air gap секретный компьютер не был связан ни с одной сетью.",
            pos = "noun", semanticGroup = "internet_l5_advanced_security", fillInBlankExclusions = listOf(39411L, 39413L, 39414L),
            fillInBlankDistractors = listOf("touch screen", "web browser", "fast modem", "search engine", "spam filter", "email client", "video card", "sound card", "network cable", "mouse pad", "chat app", "home page", "cloud storage", "mobile data", "satellite dish", "carrying case", "glossy cover"),
            quizConflicts = listOf(39412L, 39414L)),

        // ── internet_l5_culture_advanced (5) ──────────────────────────────

        WordEntity(id = 39416, setId = 394, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "Web3",
            transliteration = "[wɛb θri]",
            translation = "децентрализованный интернет на блокчейне",
            definition = "A vision of an internet run on blockchains, where users own their data and digital goods.",
            definitionNative = "Идея новой сети без гигантов-посредников: данными и цифровыми вещами владеют сами пользователи.",
            example = "Fans of Web3 want users, not big companies, to own the internet through blockchain.",
            exampleNative = "Сторонники Web3 хотят, чтобы интернетом благодаря блокчейну владели пользователи, а не крупные компании.",
            pos = "noun", semanticGroup = "internet_l5_culture_advanced", fillInBlankExclusions = listOf(39406L, 39411L, 39417L, 39420L, 39424L, 39425L),
            fillInBlankDistractors = listOf("Nintendo", "Photoshop", "Excel", "Bluetooth", "Minecraft", "Tetris", "podcasting", "karaoke", "vinyl", "e-books", "smartwatches", "blogging", "clickbait", "emojis", "cosplay", "streaming", "webcams"),
            quizConflicts = listOf(39417L, 39406L)),

        WordEntity(id = 39417, setId = 394, languagePair = "en-ru", rarity = "EPIC",
            original = "metaverse",
            transliteration = "[ˈmɛtəˌvərs]",
            translation = "метавселенная",
            definition = "A persistent shared virtual world in which users live, work, and trade through avatars.",
            definitionNative = "Постоянный общий виртуальный мир, где пользователи живут, трудятся и торгуют через аватары.",
            example = "Through an avatar and a VR headset, she works, shops and meets friends in the metaverse.",
            exampleNative = "С помощью аватара и VR-шлема она работает, ходит по магазинам и встречается с друзьями в metaverse.",
            pos = "noun", semanticGroup = "internet_l5_culture_advanced", fillInBlankExclusions = listOf(39410L, 39416L, 39420L),
            quizConflicts = listOf(39416L, 39420L, 39406L),
            fillInBlankDistractors = listOf("inbox", "firewall", "password", "keyboard", "newsletter", "spreadsheet", "stratosphere", "recycle bin", "search bar", "address bar", "antivirus", "toolbar", "motherboard", "printer", "router", "webcam")),

        WordEntity(id = 39418, setId = 394, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "posthuman",
            transliteration = "[poʊstˈhjumən]",
            translation = "постчеловеческий",
            definition = "Of a future being who has gone beyond our nature — fused with code, implants or networks.",
            definitionNative = "О существе будущего, которое вышло за пределы нашей природы, слившись с машинами и кодом.",
            example = "In the novel's posthuman future, people have no bodies and live on as computer code.",
            exampleNative = "В posthuman будущем, описанном в романе, у людей нет тел, и они живут в виде компьютерного кода.",
            pos = "adjective", semanticGroup = "internet_l5_culture_advanced", fillInBlankExclusions = listOf(39419L),
            fillInBlankDistractors = listOf("medieval", "prehistoric", "Victorian", "rural", "primitive", "tribal", "nomadic", "pastoral", "feudal", "rustic", "colonial", "low-tech", "seafaring", "barefoot", "vegetarian", "coal-powered")),

        WordEntity(id = 39419, setId = 394, languagePair = "en-ru", rarity = "EPIC",
            original = "parasocial",
            transliteration = "[ˌpærəˈsoʊʃəl]",
            translation = "парасоциальный",
            definition = "Of a one-sided bond with a star or streamer who has no idea that you exist.",
            definitionNative = "Об односторонней привязанности поклонника к знаменитости, которая о нём даже не подозревает.",
            example = "He feels close to a YouTuber he has never met: it is a parasocial bond.",
            exampleNative = "Он чувствует близость с ютубером, которого никогда не встречал: это parasocial связь.",
            pos = "adjective", semanticGroup = "internet_l5_culture_advanced", fillInBlankExclusions = listOf(39418L, 39423L),
            fillInBlankDistractors = listOf("mutual", "legal", "parental", "financial", "two-way", "neighbourly", "physical", "professional", "contractual", "maternal", "face-to-face", "chemical", "biological", "diplomatic", "reciprocal", "marital", "commercial")),

        WordEntity(id = 39420, setId = 394, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "hyperreality",
            transliteration = "[ˌhaɪpərriˈæləti]",
            translation = "гиперреальность",
            definition = "A condition where copies and simulations feel more vivid and true than the originals they mimic.",
            definitionNative = "Состояние, когда копии и симуляции кажутся ярче и правдивее того, что они изображают.",
            example = "When a copy seems truer than the original, philosophers call it hyperreality.",
            exampleNative = "Когда копия кажется правдивее оригинала, философы называют это hyperreality.",
            pos = "noun", semanticGroup = "internet_l5_culture_advanced", fillInBlankExclusions = listOf(39416L, 39417L),
            fillInBlankDistractors = listOf("stoicism", "scepticism", "optimism", "nihilism", "materialism", "free will", "logic", "virtue", "humanism", "hedonism", "determinism", "atheism", "pacifism", "morality", "immortality", "altruism", "justice"),
            quizConflicts = listOf(39417L, 39406L)),

        // ── internet_l5_descriptive (5) ───────────────────────────────────

        WordEntity(id = 39421, setId = 394, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "digerati",
            transliteration = "[ˌdɪʤəˈrɑti]",
            translation = "цифровая элита",
            definition = "The small circle of people seen as wise and powerful in the computer and internet world.",
            definitionNative = "Узкий круг влиятельных людей, которых считают главными знатоками компьютеров и интернета.",
            example = "The digerati of Silicon Valley gathered to show off the future of computing.",
            exampleNative = "Показать будущее компьютерных технологий собралась digerati Кремниевой долины.",
            pos = "noun", semanticGroup = "internet_l5_descriptive", fillInBlankExclusions = listOf(39422L, 39424L, 39425L),
            fillInBlankDistractors = listOf("farmers", "sailors", "monks", "peasants", "miners", "fishermen", "shepherds", "clergy", "gardeners", "bakers", "plumbers", "lumberjacks", "nuns", "butchers", "hairdressers", "blacksmiths", "florists")),

        WordEntity(id = 39422, setId = 394, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "neo-Luddite",
            transliteration = "[ˌnioʊ ˈlʌˌdaɪt]",
            translation = "неолуддит",
            definition = "A modern critic who refuses or resists new technology on social or moral grounds.",
            definitionNative = "Наш современник, который отвергает новые технологии, считая, что они вредят людям.",
            example = "My uncle is a neo-Luddite: he refuses to own a phone or a computer.",
            exampleNative = "Мой дядя — neo-Luddite: он отказывается заводить телефон или компьютер.",
            pos = "noun", semanticGroup = "internet_l5_descriptive", fillInBlankExclusions = listOf(39411L, 39421L, 39424L, 39425L),
            fillInBlankDistractors = listOf("programmer", "gamer", "blogger", "streamer", "hacker", "web designer", "YouTuber", "technician", "data scientist", "podcaster", "coder", "gadget lover", "video editor", "game designer", "tech reviewer", "webmaster", "vlogger")),

        WordEntity(id = 39423, setId = 394, languagePair = "en-ru", rarity = "EPIC",
            original = "algorithmic",
            transliteration = "[ˌælɡəˈrɪðmɪk]",
            translation = "алгоритмический",
            definition = "Chosen, ranked or filtered by a computer program rather than by people.",
            definitionNative = "О подборе или выдаче, где порядок определяет программа, а не человек.",
            example = "Human editors were replaced by algorithmic ranking, so code now decides what you see.",
            exampleNative = "Живых редакторов заменило algorithmic ранжирование, и теперь код решает, что ты видишь.",
            pos = "adjective", semanticGroup = "internet_l5_descriptive", fillInBlankExclusions = listOf(39409L),
            fillInBlankDistractors = listOf("manual", "handwritten", "verbal", "old-fashioned", "printed", "emotional", "editorial", "democratic", "intuitive", "oral", "paper-based", "journalistic", "artistic", "academic", "military", "musical", "culinary", "sporting")),

        WordEntity(id = 39424, setId = 394, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "datafication",
            transliteration = "[ˌdeɪtəfɪˈkeɪʃən]",
            translation = "датафикация",
            definition = "The turning of every act, mood and step into numbers that can be stored and sold.",
            definitionNative = "Когда каждый шаг, покупка и настроение превращаются в цифры, которые хранят и продают.",
            example = "Turning every step and heartbeat into stored numbers is called datafication.",
            exampleNative = "Превращение каждого шага и удара сердца в сохранённые цифры называется datafication.",
            pos = "noun", semanticGroup = "internet_l5_descriptive", fillInBlankExclusions = listOf(39406L, 39407L, 39409L, 39410L, 39416L, 39417L, 39420L, 39421L, 39422L, 39425L),
            fillInBlankDistractors = listOf("urbanisation", "translation", "pollution", "recycling", "hibernation", "evolution", "deforestation", "gentrification", "meditation", "censorship", "photosynthesis", "navigation", "plagiarism", "vaccination", "inflation", "immigration", "digestion"),
            quizConflicts = listOf(39408L, 39425L)),

        WordEntity(id = 39425, setId = 394, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "platformisation",
            transliteration = "[ˌplætfɔrməˈzeɪʃən]",
            translation = "платформизация",
            definition = "The slow takeover of news, trade and public life by a few giant websites and apps.",
            definitionNative = "Когда новости, торговля и общение постепенно переходят под власть нескольких гигантских сервисов.",
            example = "Taxi drivers now depend on one app for customers — a clear case of platformisation.",
            exampleNative = "Таксисты теперь зависят от одного приложения, которое даёт им клиентов, — явный случай platformisation.",
            pos = "noun", semanticGroup = "internet_l5_descriptive", fillInBlankExclusions = listOf(39407L, 39408L, 39409L, 39410L, 39416L, 39417L, 39420L, 39421L, 39422L, 39424L),
            fillInBlankDistractors = listOf("deforestation", "hibernation", "plagiarism", "pollution", "evaporation", "vandalism", "erosion", "vaccination", "translation", "food poisoning", "photosynthesis", "smuggling", "kidnapping", "hypnosis", "reincarnation", "amnesia", "demolition"),
            quizConflicts = listOf(39408L, 39409L, 39410L, 39424L)),
    )
}
