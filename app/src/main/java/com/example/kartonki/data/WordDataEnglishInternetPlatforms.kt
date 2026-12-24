package com.example.kartonki.data

import com.example.kartonki.data.db.entity.WordEntity
import com.example.kartonki.data.db.entity.WordSetEntity

/**
 * English vocabulary — Интернет и соцсети, расширение #6 (L2, UNCOMMON+RARE).
 *
 * Set 454: «Интернет и соцсети» — современные платформы и форматы контента.
 *          Брендовые названия соцсетей (TikTok, Discord, Reddit, Twitch, Patreon),
 *          форматы коротких видео (shorts, reels, stories, FYP, stitch), стриминг
 *          (raid, emote, super chat, donation, subscriber), creator economy
 *          (creator, creator economy, merch, ad-free, demonetization) и
 *          сообщества (subreddit, karma, AMA, shoutout, collab).
 *
 * Тема — продолжение L1-L5 (set 390-394). Все 25 слов проверены grep'ом против
 * базы — нет пересечений ни с InternetL1-L5, ни с другими en-ru сетами:
 *   - Платформы (TikTok/Discord/Reddit/Twitch/Patreon) — отсутствуют в базе
 *   - Форматы (shorts/reels/stories/FYP/stitch) — свободны (story в L1, reel в Batch5
 *     — но множественное "reels" = Instagram-формат и "stories" = Instagram-формат
 *     — отдельные лексемы)
 *   - Стриминг (raid/emote/super chat/donation/subscriber) — свободны (livestream
 *     в L2, streamer в Batch18, но эти 5 — отдельные термины)
 *   - Creator economy (creator/creator economy/merch/ad-free/demonetization) —
 *     свободны (monetization в L3, monetize в WorkL5 — это разные формы)
 *   - Сообщества (subreddit/karma/AMA/shoutout/collab) — отсутствуют
 *
 * Распределение редкости: 17 UNCOMMON + 8 RARE — два смежных уровня (A2-B1 + B2).
 * Брендовые имена платформ — UNCOMMON (узнаваемы любым подростком в мире).
 * Бизнес-термины (creator economy, demonetization, influencer-related) — RARE.
 *
 * SemanticGroups (5 × 5):
 *   internet_l6_platforms     — TikTok, Discord, Reddit, Twitch, Patreon
 *   internet_l6_short_video   — shorts, reels, stories, FYP, stitch
 *   internet_l6_streaming     — raid, emote, super chat, donation, subscriber
 *   internet_l6_creator_econ  — creator, creator economy, merch, ad-free, demonetization
 *   internet_l6_community     — subreddit, karma, AMA, shoutout, collab
 *
 * Word IDs: setId × 100 + position (45401..45425).
 *
 * fillInBlankExclusions / isFillInBlankSafe — НЕ задаются здесь. Заполнятся через
 * FILL_IN_BLANK pipeline централизованно (известный баг: если выставить заранее,
 * pipeline пропустит запись).
 */
object WordDataEnglishInternetPlatforms {

    val sets: List<WordSetEntity> = listOf(
        WordSetEntity(
            id = 454,
            languagePair = "en-ru",
            orderIndex = 454,
            name = "Интернет и соцсети",
            description = "Платформы и форматы контента: соцсети, мессенджеры, стримы",
            topic = "Интернет и соцсети",
            level = 2,
        ),
    )

    val words: List<WordEntity> = listOf(

        // ╔══════════════════════════════════════════════════════════════════╗
        // ║ Set 454 — Интернет и соцсети: платформы и форматы (L2, UNCOMMON+RARE) ║
        // ╚══════════════════════════════════════════════════════════════════╝

        // ── internet_l6_platforms (5) ─────────────────────────────────────

        WordEntity(id = 45401, setId = 454, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "TikTok", transliteration = "[ˈtɪkˌtɑk]", translation = "ТикТок",
            definition = "A mobile app where people post short vertical videos, often with music.",
            definitionNative = "Мобильное приложение, где люди публикуют короткие вертикальные видео, часто под музыку.",
            example = "She filmed a fifteen-second dance in her kitchen and posted it on TikTok.",
            exampleNative = "Она сняла на кухне пятнадцатисекундный танец и выложила его в TikTok.",
            pos = "noun", semanticGroup = "internet_l6_platforms", fillInBlankExclusions = listOf(45402L, 45403L, 45404L, 45405L),
            fillInBlankDistractors = listOf("Wikipedia", "Audible", "PayPal", "Airbnb", "Duolingo", "Gmail", "Uber", "Google Maps", "Kindle", "Shazam", "Excel", "PowerPoint", "Photoshop", "Zoom", "Amazon", "eBay", "Etsy"),
            quizConflicts = listOf(45409L, 45410L, 45404L, 45406L, 45407L)),

        WordEntity(id = 45402, setId = 454, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "Discord", transliteration = "[ˈdɪsˌkɔrd]", translation = "Дискорд",
            definition = "A chat app for gamers and communities with text rooms and voice rooms inside servers.",
            definitionNative = "Приложение, где геймеры и сообщества общаются в текстовых и голосовых комнатах.",
            example = "We put on our headphones and talk on Discord while we play online games.",
            exampleNative = "Мы надеваем наушники и разговариваем в Discord, пока играем в онлайн-игры.",
            pos = "noun", semanticGroup = "internet_l6_platforms", fillInBlankExclusions = listOf(45401L, 45403L, 45404L, 45405L),
            fillInBlankDistractors = listOf("Wikipedia", "Pinterest", "Netflix", "Spotify", "PayPal", "Airbnb", "Duolingo", "Amazon", "eBay", "Photoshop", "Excel", "Kindle", "Patreon", "Google Maps", "Audible", "Etsy", "Shazam", "Uber"),
            quizConflicts = listOf(45403L, 45404L, 45421L)),

        WordEntity(id = 45403, setId = 454, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "Reddit", transliteration = "[ˈrɛdɪt]", translation = "Реддит",
            definition = "A site of thousands of small forums where users vote posts up or down.",
            definitionNative = "Сайт из тысяч маленьких форумов, где пользователи голосуют за посты или против них.",
            example = "Strangers on Reddit voted my answer to the top of the discussion.",
            exampleNative = "Незнакомцы на Reddit проголосовали за мой ответ, и он поднялся на самый верх обсуждения.",
            pos = "noun", semanticGroup = "internet_l6_platforms", fillInBlankExclusions = listOf(45401L, 45402L, 45404L, 45405L),
            fillInBlankDistractors = listOf("Netflix", "Spotify", "PayPal", "Uber", "Airbnb", "Duolingo", "Gmail", "Google Maps", "Excel", "Photoshop", "Kindle", "Audible", "Shazam", "PowerPoint", "Skype", "Tinder", "Etsy", "eBay"),
            quizConflicts = listOf(45402L, 45421L, 45422L)),

        WordEntity(id = 45404, setId = 454, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "Twitch", transliteration = "[twɪʧ]", translation = "Твич",
            definition = "A website where people show their games live and viewers chat with them.",
            definitionNative = "Сайт, где люди в прямом эфире показывают свои игры, а зрители пишут им в чате.",
            example = "She plays chess live on Twitch while viewers type comments in the chat.",
            exampleNative = "Она играет в шахматы в прямом эфире на Twitch, а зрители пишут комментарии в чате.",
            pos = "noun", semanticGroup = "internet_l6_platforms", fillInBlankExclusions = listOf(45401L, 45402L, 45403L, 45405L),
            fillInBlankDistractors = listOf("Spotify", "Wikipedia", "PayPal", "Pinterest", "Airbnb", "Gmail", "Google Maps", "Audible", "Kindle", "Photoshop", "Excel", "Uber", "Etsy", "eBay", "Shazam", "PowerPoint", "Tinder"),
            quizConflicts = listOf(45401L, 45402L)),

        WordEntity(id = 45405, setId = 454, languagePair = "en-ru", rarity = "RARE",
            original = "Patreon", transliteration = "[ˈpeɪtriɑn]", translation = "Патреон",
            definition = "A website where fans pay a little money every month to support an artist or writer.",
            definitionNative = "Сайт, где поклонники каждый месяц платят немного денег, чтобы поддержать любимого автора.",
            example = "The writer lives on the money her fans send her every month through Patreon.",
            exampleNative = "Писательница живёт на деньги, которые поклонники каждый месяц присылают ей через Patreon.",
            pos = "noun", semanticGroup = "internet_l6_platforms", fillInBlankExclusions = listOf(45401L, 45402L, 45403L, 45404L),
            quizConflicts = listOf(45417L, 45413L, 45414L),
            fillInBlankDistractors = listOf("Netflix", "Wikipedia", "Pinterest", "Gmail", "Duolingo", "Google Maps", "Tinder", "Shazam", "Excel", "Photoshop", "Zoom", "Uber", "Airbnb", "PowerPoint", "Skype")),

        // ── internet_l6_short_video (5) ───────────────────────────────────

        WordEntity(id = 45406, setId = 454, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "shorts", transliteration = "[ʃɔrts]", translation = "шортсы",
            definition = "Very brief vertical clips on YouTube that you swipe through one after another.",
            definitionNative = "Очень короткие вертикальные ролики на YouTube, которые листают один за другим.",
            example = "Her long videos get few views, but her thirty-second shorts on YouTube are popular.",
            exampleNative = "Её длинные видео мало смотрят, зато её тридцатисекундные shorts на YouTube популярны.",
            pos = "noun", semanticGroup = "internet_l6_short_video", fillInBlankExclusions = listOf(45407L, 45408L, 45409L, 45410L),
            fillInBlankDistractors = listOf("subscribers", "hashtags", "passwords", "headphones", "keyboards", "followers", "usernames", "thumbnails", "microphones", "hoodies", "webcams", "emojis", "bookmarks", "profiles", "notifications", "logins", "browsers"),
            quizConflicts = listOf(45408L, 45401L, 45410L, 45407L)),

        WordEntity(id = 45407, setId = 454, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "reels", transliteration = "[rilz]", translation = "рилсы",
            definition = "Short vertical videos on Instagram set to music, often dance or comedy.",
            definitionNative = "Короткие вертикальные видео в Instagram под музыку, часто с танцами или юмором.",
            example = "She filmed three reels for Instagram and set them all to the same song.",
            exampleNative = "Она сняла три reels для Instagram и наложила на все одну и ту же песню.",
            pos = "noun", semanticGroup = "internet_l6_short_video", fillInBlankExclusions = listOf(45406L, 45408L, 45409L, 45410L),
            fillInBlankDistractors = listOf("passwords", "usernames", "hashtags", "captions", "profiles", "notifications", "emojis", "bookmarks", "playlists", "links", "newsletters", "logos", "browsers", "logins", "downloads", "keywords", "polls"),
            quizConflicts = listOf(45408L, 45401L, 45410L, 45406L)),

        WordEntity(id = 45408, setId = 454, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "stories", transliteration = "[ˈstɔriz]", translation = "сторис, истории",
            definition = "Photos and videos that sit at the top of an app and vanish after a day.",
            definitionNative = "Фото и видео в верхней части приложения, которые исчезают через сутки.",
            example = "Watch my Instagram stories today, because they will be gone by tomorrow evening.",
            exampleNative = "Посмотри мои stories в Instagram сегодня, потому что к завтрашнему вечеру они исчезнут.",
            pos = "noun", semanticGroup = "internet_l6_short_video", fillInBlankExclusions = listOf(45406L, 45407L, 45409L, 45410L),
            fillInBlankDistractors = listOf("passwords", "hashtags", "captions", "usernames", "settings", "emojis", "bookmarks", "logins", "links", "filters", "keywords", "notifications", "hoodies", "subscriptions", "inboxes", "payments", "newsletters"),
            quizConflicts = listOf(45406L, 45407L)),

        WordEntity(id = 45409, setId = 454, languagePair = "en-ru", rarity = "RARE",
            original = "FYP", transliteration = "[ˌɛf waɪ ˈpi]", translation = "лента рекомендаций",
            definition = "The main TikTok screen, where the app picks clips to match your taste.",
            definitionNative = "Главный экран TikTok, где приложение само подбирает ролики под твой вкус.",
            example = "TikTok keeps putting cat videos on my FYP because I liked one.",
            exampleNative = "Приложение TikTok всё время показывает видео с котами на моей FYP, потому что я лайкнул одно.",
            pos = "noun", semanticGroup = "internet_l6_short_video", fillInBlankExclusions = listOf(45406L, 45407L, 45408L, 45410L),
            fillInBlankDistractors = listOf("URL", "PDF", "GIF", "VPN", "FAQ", "PIN", "ATM", "GPS", "API", "RAM", "HTML", "JPG", "CEO", "AMA", "CPU", "ID", "VIP", "LED"),
            quizConflicts = listOf(45401L)),

        WordEntity(id = 45410, setId = 454, languagePair = "en-ru", rarity = "RARE",
            original = "stitch", transliteration = "[stɪʧ]", translation = "стич",
            definition = "A TikTok clip that starts with a piece of someone else's video and then adds yours.",
            definitionNative = "Ролик в TikTok, который начинается куском чужого видео, а дальше идёт твоё.",
            example = "Her TikTok stitch begins with a piece of a chef's video, then shows her own attempt.",
            exampleNative = "Её stitch в TikTok начинается с куска видео шеф-повара, а потом показывает её собственную попытку.",
            pos = "noun", semanticGroup = "internet_l6_short_video", fillInBlankExclusions = listOf(45406L, 45407L, 45408L, 45409L),
            fillInBlankDistractors = listOf("password", "username", "hashtag", "follower", "caption", "emoji", "login", "comment", "subscription", "notification", "nickname", "hoodie", "keyboard", "inbox", "microphone", "donation", "subscriber", "logo"),
            quizConflicts = listOf(45401L, 45425L, 45406L, 45407L)),

        // ── internet_l6_streaming (5) ─────────────────────────────────────

        WordEntity(id = 45411, setId = 454, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "raid", transliteration = "[reɪd]", translation = "рейд",
            definition = "The moment a streamer ends the show and sends all the viewers to another channel.",
            definitionNative = "Момент, когда стример заканчивает эфир и отправляет всех зрителей на чужой канал.",
            example = "The raid brought five hundred viewers from a friend's stream to her channel at once.",
            exampleNative = "Благодаря этому raid на её канал разом пришли пятьсот зрителей со стрима друга.",
            pos = "noun", semanticGroup = "internet_l6_streaming", fillInBlankExclusions = listOf(45412L, 45413L, 45414L, 45415L),
            fillInBlankDistractors = listOf("password", "keyboard", "refund", "headset", "hoodie", "webcam", "wallpaper", "microphone", "username", "charger", "emote", "bookmark", "ringtone", "nickname", "subscription", "folder", "spreadsheet", "screensaver"),
            quizConflicts = listOf(45424L, 45425L)),

        WordEntity(id = 45412, setId = 454, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "emote", transliteration = "[ɪˈmoʊt]", translation = "эмоут",
            definition = "A small special picture that viewers post in a stream chat to show a feeling.",
            definitionNative = "Маленькая особая картинка, которой зрители показывают чувства в чате стрима.",
            example = "After his silly joke, the whole stream chat sent the same laughing emote.",
            exampleNative = "После его глупой шутки весь чат стрима отправил один и тот же смеющийся emote.",
            pos = "noun", semanticGroup = "internet_l6_streaming", fillInBlankExclusions = listOf(45411L, 45413L, 45414L, 45415L),
            fillInBlankDistractors = listOf("password", "username", "webcam", "donation", "subscriber", "keyboard", "refund", "hoodie", "microphone", "playlist", "browser", "bookmark", "folder", "inbox", "nickname", "channel", "charger"),
            quizConflicts = listOf(45413L)),

        WordEntity(id = 45413, setId = 454, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "super chat", transliteration = "[ˈsupər ʧæt]", translation = "суперчат",
            definition = "A paid, brightly coloured message that a viewer sends so that the streamer notices it.",
            definitionNative = "Платное яркое сообщение от зрителя, которое автор эфира точно заметит.",
            example = "The streamer read my super chat aloud and thanked me for the money.",
            exampleNative = "Стример прочитал мой super chat вслух и поблагодарил меня за деньги.",
            pos = "noun", semanticGroup = "internet_l6_streaming", fillInBlankExclusions = listOf(45411L, 45412L, 45414L, 45415L),
            quizConflicts = listOf(45424L, 45412L, 45405L, 45414L),
            fillInBlankDistractors = listOf("search engine", "web browser", "video game", "sound card", "hard drive", "home button", "computer mouse", "power cable", "memory stick", "touch screen", "phone case", "battery charger", "gaming chair", "web camera", "internet connection", "profile picture", "news feed", "channel logo")),

        WordEntity(id = 45414, setId = 454, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "donation", transliteration = "[doʊˈneɪʃən]", translation = "донат, пожертвование",
            definition = "Money that a viewer gives to a streamer as a gift, just to support them.",
            definitionNative = "Деньги, которые зритель дарит автору канала просто так, чтобы поддержать его.",
            example = "The streamer thanked a viewer for a donation of twenty pounds.",
            exampleNative = "Стример поблагодарил зрителя за donation в двадцать фунтов.",
            pos = "noun", semanticGroup = "internet_l6_streaming", fillInBlankExclusions = listOf(45411L, 45412L, 45413L, 45415L),
            fillInBlankDistractors = listOf("password", "hashtag", "playlist", "selfie", "livestream", "follower", "channel", "keyboard", "webcam", "comment", "username", "nickname", "browser", "podcast", "profile", "meme", "screenshot"),
            quizConflicts = listOf(45405L, 45413L)),

        WordEntity(id = 45415, setId = 454, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "subscriber", transliteration = "[səbˈskraɪbər]", translation = "подписчик",
            definition = "Someone who follows a channel and hears about every new video.",
            definitionNative = "Тот, кто следит за каналом и узнаёт о каждом новом видео.",
            example = "The streamer thanked her newest subscriber by name during the show.",
            exampleNative = "Во время эфира стримерша поблагодарила по имени своего самого нового subscriber.",
            pos = "noun", semanticGroup = "internet_l6_streaming", fillInBlankExclusions = listOf(45411L, 45412L, 45413L, 45414L, 45416L),
            fillInBlankDistractors = listOf("playlist", "keyboard", "hashtag", "thumbnail", "webcam", "microphone", "password", "logo", "caption", "emote", "screenshot", "browser", "livestream", "bookmark", "hoodie", "username", "headset")),

        // ── internet_l6_creator_econ (5) ──────────────────────────────────

        WordEntity(id = 45416, setId = 454, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "creator", transliteration = "[kriˈeɪtər]", translation = "автор контента, создатель",
            definition = "Anyone who makes videos, photos or posts for an online audience as a job or hobby.",
            definitionNative = "Тот, кто делает видео, фото или посты для онлайн-аудитории — по работе или для души.",
            example = "The video's creator spent three days filming and editing it on her own.",
            exampleNative = "Три дня creator этого видео сама снимала и монтировала его.",
            pos = "noun", semanticGroup = "internet_l6_creator_econ", fillInBlankExclusions = listOf(45415L, 45417L, 45418L, 45420L),
            fillInBlankDistractors = listOf("viewer", "title", "thumbnail", "hashtag", "caption", "link", "soundtrack", "subtitle", "background", "description", "logo", "ending", "length", "browser", "playlist", "password", "webcam"),
            quizConflicts = listOf(45417L)),

        WordEntity(id = 45417, setId = 454, languagePair = "en-ru", rarity = "RARE",
            original = "creator economy", transliteration = "[kriˈeɪtər ɪˈkɑnəmi]", translation = "экономика авторов контента",
            definition = "The business world where ordinary people earn a living from posts, videos and fans.",
            definitionNative = "Мир бизнеса, где обычные люди живут на доход от постов, видео и поддержки фанатов.",
            example = "In the creator economy, people earn a living from their own videos and posts.",
            exampleNative = "В creator economy люди зарабатывают на жизнь собственными видео и постами.",
            pos = "noun", semanticGroup = "internet_l6_creator_econ", fillInBlankExclusions = listOf(45416L, 45418L, 45420L),
            fillInBlankDistractors = listOf("car industry", "fishing industry", "housing market", "stock market", "steel industry", "public sector", "farming sector", "coal industry", "oil business", "space programme", "education system", "health service", "food industry", "tourist trade", "postal service", "justice system", "wine trade", "building trade"),
            quizConflicts = listOf(45416L, 45405L)),

        WordEntity(id = 45418, setId = 454, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "merch", transliteration = "[mərʧ]", translation = "мерч",
            definition = "Branded T-shirts, mugs and hoodies that fans buy to show love for a creator.",
            definitionNative = "Футболки, кружки и худи с символикой автора, которые фанаты покупают в знак любви к нему.",
            example = "T-shirts and mugs with the YouTuber's logo are the most popular merch in her shop.",
            exampleNative = "Футболки и кружки с логотипом блогерши — самый популярный merch в её магазине.",
            pos = "noun", semanticGroup = "internet_l6_creator_econ", fillInBlankExclusions = listOf(45416L, 45417L, 45420L),
            fillInBlankDistractors = listOf("software", "jewellery", "furniture", "cutlery", "petrol", "perfume", "medicine", "fruit", "meat", "coffee", "bread", "wine", "make-up", "footwear", "luggage", "seafood", "cheese")),

        WordEntity(id = 45419, setId = 454, languagePair = "en-ru", rarity = "RARE",
            original = "ad-free", transliteration = "[ˌæd ˈfri]", translation = "без рекламы",
            definition = "With no commercials to interrupt what you watch, read or listen to.",
            definitionNative = "Такой, где просмотр не прерывают баннеры и ролики — обычно за дополнительную плату.",
            example = "The podcast app is completely ad-free, so no commercials ever interrupt the show.",
            exampleNative = "Это приложение для подкастов полностью ad-free, так что рекламные ролики никогда не прерывают выпуск.",
            pos = "adjective", semanticGroup = "internet_l6_creator_econ",
            fillInBlankDistractors = listOf("waterproof", "bilingual", "anonymous", "handmade", "outdated", "useless", "dangerous", "random", "unreadable", "dishonest", "unfinished", "old-fashioned", "wireless", "colourful", "unsafe", "boring", "confusing", "automatic"),
            quizConflicts = listOf(45420L)),

        WordEntity(id = 45420, setId = 454, languagePair = "en-ru", rarity = "RARE",
            original = "demonetisation", transliteration = "[diˌmɑnətəˈzeɪʃən]", translation = "демонетизация",
            definition = "The loss of income when a platform turns off advertising on a video.",
            definitionNative = "Отключение рекламы на видео, из-за которого автор больше ничего на нём не зарабатывает.",
            example = "Because of demonetisation, his videos no longer earn any money from advertising.",
            exampleNative = "Из-за demonetisation его видео больше не приносят денег от рекламы.",
            pos = "noun", semanticGroup = "internet_l6_creator_econ", fillInBlankExclusions = listOf(45416L, 45417L, 45418L),
            quizConflicts = listOf(45419L),
            fillInBlankDistractors = listOf("popularity", "encryption", "autocorrect", "photography", "multitasking", "typing", "brainstorming", "gravity", "punctuality", "navigation", "insulation", "recycling", "jet lag", "nostalgia", "handwriting", "etiquette")),

        // ── internet_l6_community (5) ─────────────────────────────────────

        WordEntity(id = 45421, setId = 454, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "subreddit", transliteration = "[ˈsʌbˌrɛdɪt]", translation = "сабреддит",
            definition = "A single forum on a huge site, devoted to one hobby, topic or city.",
            definitionNative = "Отдельный форум внутри огромного сайта — про одно хобби, тему или город.",
            example = "Strangers in a gardening subreddit told me why my tomato plants were dying.",
            exampleNative = "Незнакомцы в садоводческом subreddit объяснили мне, почему гибнут мои помидоры.",
            pos = "noun", semanticGroup = "internet_l6_community", fillInBlankExclusions = listOf(45422L, 45423L, 45424L, 45425L),
            fillInBlankDistractors = listOf("playlist", "password", "hashtag", "username", "keyboard", "webcam", "screenshot", "selfie", "browser", "wallpaper", "emote", "folder", "headset", "glove", "spade", "donation", "bookmark"),
            quizConflicts = listOf(45402L, 45403L)),

        WordEntity(id = 45422, setId = 454, languagePair = "en-ru", rarity = "RARE",
            original = "karma", transliteration = "[ˈkɑrmə]", translation = "карма",
            definition = "A Reddit score that rises or falls as other users vote on your posts.",
            definitionNative = "Очки на Reddit, которые растут или падают, когда другие голосуют за твои посты.",
            example = "Her funny comment won so many votes that her Reddit karma doubled overnight.",
            exampleNative = "Её смешной комментарий собрал столько голосов, что её karma на Reddit за ночь удвоилась.",
            pos = "noun", semanticGroup = "internet_l6_community", fillInBlankExclusions = listOf(45415L, 45421L, 45423L, 45424L, 45425L),
            fillInBlankDistractors = listOf("password", "username", "nickname", "avatar", "moderator", "browser", "homepage", "login", "wallpaper", "emote", "keyboard", "bio", "link", "banner", "shoutout", "hoodie", "logo"),
            quizConflicts = listOf(45403L)),

        WordEntity(id = 45423, setId = 454, languagePair = "en-ru", rarity = "RARE",
            original = "AMA", transliteration = "[ˌeɪ ɛm ˈeɪ]", translation = "сессия вопросов и ответов",
            definition = "An online event where a well-known guest talks about whatever users want to know.",
            definitionNative = "Онлайн-встреча, где известный гость рассказывает всё, что хотят узнать пользователи.",
            example = "During her AMA on the forum, the astronaut answered hundreds of questions.",
            exampleNative = "Во время своей AMA на форуме космонавтка ответила на сотни вопросов.",
            pos = "noun", semanticGroup = "internet_l6_community", fillInBlankExclusions = listOf(45421L, 45422L, 45424L, 45425L),
            fillInBlankDistractors = listOf("GIF", "PDF", "URL", "VPN", "PIN", "ATM", "GPS", "CPU", "API", "LED", "DNA", "JPG", "FYP", "CEO", "HTML", "ID", "USB", "RAM")),

        WordEntity(id = 45424, setId = 454, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "shoutout", transliteration = "[ˈʃaʊtˌaʊt]", translation = "шаутаут, упоминание в эфире",
            definition = "Friendly words about somebody in front of all your viewers or followers.",
            definitionNative = "Тёплые слова о ком-то перед всеми зрителями — например, привет другу или спасибо.",
            example = "Thanks for the shoutout in your last video — lots of new people follow me now.",
            exampleNative = "Спасибо за shoutout в твоём последнем видео — теперь на меня подписано много новых людей.",
            pos = "noun", semanticGroup = "internet_l6_community", fillInBlankExclusions = listOf(45414L, 45421L, 45422L, 45423L, 45425L),
            fillInBlankDistractors = listOf("password", "refund", "keyboard", "browser", "username", "webcam", "charger", "folder", "hoodie", "subscription", "wallpaper", "headset", "printer", "homework", "inbox", "firewall", "login", "antivirus"),
            quizConflicts = listOf(45425L, 45411L, 45413L)),

        WordEntity(id = 45425, setId = 454, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "collab", transliteration = "[kəˈlæb]", translation = "коллаб, совместный проект",
            definition = "A video or post that two channels make together to reach both audiences.",
            definitionNative = "Видео или пост, который два автора делают вдвоём, чтобы его увидела аудитория обоих.",
            example = "Their collab appeared on both channels, because they had made the video together.",
            exampleNative = "Их collab вышел на обоих каналах, потому что они сделали это видео вместе.",
            pos = "noun", semanticGroup = "internet_l6_community", fillInBlankExclusions = listOf(45421L, 45422L, 45423L, 45424L),
            fillInBlankDistractors = listOf("password", "username", "subscriber", "browser", "keyboard", "charger", "inbox", "webcam", "login", "antivirus", "refund", "firewall", "microphone", "ringtone", "bookmark", "headset", "subscription", "printer"),
            quizConflicts = listOf(45424L, 45410L, 45411L)),
    )
}
