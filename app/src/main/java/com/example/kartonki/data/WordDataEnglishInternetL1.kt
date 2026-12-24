package com.example.kartonki.data

import com.example.kartonki.data.db.entity.WordEntity
import com.example.kartonki.data.db.entity.WordSetEntity

/**
 * English vocabulary — Интернет и соцсети (L1, COMMON+UNCOMMON).
 *
 * Set 390: «Интернет и соцсети» — основы.
 *          Базовая лексика A1-A2 о соцсетях, мессенджерах и веб-сайтах.
 *          Кнопки и действия в любом приложении: подписаться, листать,
 *          заблокировать, отключить звук — всё, что делает каждый пользователь
 *          в первый день регистрации.
 *
 * Тема пересекается с двумя уже существующими наборами: set 18 «Технологии»
 * (где живут internet, website, app, email, password, share, link, message,
 * download, upload, search, click, screen, wifi, browser, keyboard, camera)
 * и set 209 «Internet/Социальные сети» (username, hashtag, profile, post,
 * comment, chat, account, feed, emoji, avatar, follower, notification, meme,
 * spam, screenshot — почти весь основной слой). Поэтому все 25 слов этого
 * сета не пересекаются с существующими английскими словами в базе
 * (проверено grep'ом по `original = "..."`). Пришлось обойти базовые лексемы
 * (online, offline, photo, video, friend, like, share, link, post, follow*er,
 * profile, feed, account, emoji, message, chat, comment, hashtag, story) и
 * взять смежные понятия того же уровня — webpage, homepage, scroll, swipe,
 * selfie, GIF, news feed, group chat, video chat и т.д.
 *
 * Распределение редкости: 18 COMMON + 7 UNCOMMON — два смежных уровня (A1 + A2).
 *
 * SemanticGroups (5 × 5):
 *   internet_l1_basic     — webpage, homepage, site, user, bookmark
 *   internet_l1_actions   — follow, scroll, swipe, block, mute
 *   internet_l1_social    — selfie, status, forum, smiley, login
 *   internet_l1_messaging — group chat, voice message, video chat, bot, signup
 *   internet_l1_content   — GIF, search bar, wallpaper, privacy, news feed
 *
 * Word IDs: setId × 100 + position (39001..39025).
 *
 * isFillInBlankSafe = false на всех словах. fillInBlankExclusions пустые —
 * заполнятся через FILL_IN_BLANK pipeline централизованно после wave.
 */
object WordDataEnglishInternetL1 {

    val sets: List<WordSetEntity> = listOf(
        WordSetEntity(
            id = 390,
            languagePair = "en-ru",
            orderIndex = 390,
            name = "Интернет и соцсети",
            description = "Соцсети, мессенджеры и базовое использование веба",
            topic = "Интернет и соцсети",
            level = 1,
        ),
    )

    val words: List<WordEntity> = listOf(

        // ╔══════════════════════════════════════════════════════════════════╗
        // ║ Set 390 — Интернет и соцсети: основы (L1, COMMON+UNCOMMON)       ║
        // ╚══════════════════════════════════════════════════════════════════╝

        // ── internet_l1_basic (5) ─────────────────────────────────────────

        WordEntity(id = 39001, setId = 390, languagePair = "en-ru", rarity = "COMMON",
            original = "webpage", transliteration = "[ˈwɛbˌpeɪʤ]", translation = "веб-страница",
            definition = "One single document on the internet that you open in a browser.",
            definitionNative = "Один отдельный документ в интернете — открываешь его в браузере.",
            example = "I opened the webpage in my browser and read the article.",
            exampleNative = "Я открыл webpage в браузере и прочитал статью.",
            pos = "noun", semanticGroup = "internet_l1_basic", fillInBlankExclusions = listOf(39002L, 39003L, 39004L, 39005L, 39013L, 39022L, 39025L),
            fillInBlankDistractors = listOf("password", "keyboard", "battery", "printer", "charger", "speaker", "microphone", "camera", "mouse", "cable", "envelope", "fridge", "suitcase", "umbrella", "drawer", "wallet", "cupboard"),
            quizConflicts = listOf(39002L, 39003L, 39013L)),

        WordEntity(id = 39002, setId = 390, languagePair = "en-ru", rarity = "COMMON",
            original = "homepage", transliteration = "[ˈhoʊmˌpeɪʤ]", translation = "главная страница",
            definition = "The first thing you see when you open a website.",
            definitionNative = "Первое, что видишь на сайте, когда только зашёл на него.",
            example = "Click the logo at the top to go back to the homepage.",
            exampleNative = "Нажми на логотип вверху, чтобы вернуться на homepage.",
            pos = "noun", semanticGroup = "internet_l1_basic", fillInBlankExclusions = listOf(39001L, 39003L, 39004L, 39005L, 39013L, 39016L, 39025L),
            fillInBlankDistractors = listOf("keyboard", "printer", "battery", "charger", "camera", "microphone", "speaker", "selfie", "bot", "mouse", "cable", "headset", "ringtone", "office", "station", "beach", "kitchen"),
            quizConflicts = listOf(39001L, 39003L, 39025L)),

        WordEntity(id = 39003, setId = 390, languagePair = "en-ru", rarity = "COMMON",
            original = "site", transliteration = "[saɪt]", translation = "сайт",
            definition = "A whole place on the internet with many pages under one address.",
            definitionNative = "Целое место в интернете с множеством страниц под одним адресом.",
            example = "The shop has closed, but you can still buy from its site.",
            exampleNative = "Магазин закрылся, но покупать на его site всё ещё можно.",
            pos = "noun", semanticGroup = "internet_l1_basic", fillInBlankExclusions = listOf(39001L, 39002L, 39004L, 39005L, 39013L),
            quizConflicts = listOf(39001L, 39002L, 39013L),
            fillInBlankDistractors = listOf("password", "keyboard", "username", "wallpaper", "selfie", "battery", "bookmark", "printer", "screen", "camera", "logo", "ringtone", "status", "charger", "roof", "calendar")),

        WordEntity(id = 39004, setId = 390, languagePair = "en-ru", rarity = "COMMON",
            original = "user", transliteration = "[ˈjuzər]", translation = "пользователь",
            definition = "A person who has an account in an app or on a website.",
            definitionNative = "Человек, у которого есть аккаунт в приложении или на сайте.",
            example = "Each new user of the app must choose a password.",
            exampleNative = "Каждый новый user приложения должен придумать пароль.",
            pos = "noun", semanticGroup = "internet_l1_basic", fillInBlankExclusions = listOf(39001L, 39002L, 39003L, 39005L),
            fillInBlankDistractors = listOf("keyboard", "screen", "battery", "button", "photo", "icon", "message", "selfie", "bookmark", "video", "wallpaper", "printer", "charger", "smiley", "camera", "ringtone", "update")),

        WordEntity(id = 39005, setId = 390, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "bookmark", transliteration = "[ˈbʊkˌmɑrk]", translation = "закладка",
            definition = "A saved link in your browser so you can find a page again fast.",
            definitionNative = "Сохранённая ссылка в браузере — чтобы быстро найти страницу снова.",
            example = "I saved the page as a bookmark to find it quickly in my browser.",
            exampleNative = "Я сохранил страницу как bookmark, чтобы быстро находить её в браузере.",
            pos = "noun", semanticGroup = "internet_l1_basic", fillInBlankExclusions = listOf(39001L, 39002L, 39003L),
            fillInBlankDistractors = listOf("password", "username", "selfie", "smiley", "ringtone", "keyboard", "comment", "hashtag", "status", "printer", "speaker", "profile", "charger", "nickname", "signature", "microphone", "playlist")),

        // ── internet_l1_actions (5) ───────────────────────────────────────

        WordEntity(id = 39006, setId = 390, languagePair = "en-ru", rarity = "COMMON",
            original = "follow", transliteration = "[ˈfɑloʊ]", translation = "подписываться (на кого-то)",
            definition = "To start seeing someone's posts in your feed all the time.",
            definitionNative = "Начать видеть в своей ленте все посты другого человека.",
            example = "I follow this singer online and see all her new photos.",
            exampleNative = "Я follow на эту певицу в сети и вижу все её новые фото.",
            pos = "verb", semanticGroup = "internet_l1_actions", fillInBlankExclusions = listOf(39007L, 39008L, 39009L, 39010L),
            fillInBlankDistractors = listOf("upload", "delete", "type", "print", "charge", "install", "scan", "translate", "repair", "borrow", "cook", "wear", "click", "edit", "paste", "unlock", "spell")),

        WordEntity(id = 39007, setId = 390, languagePair = "en-ru", rarity = "COMMON",
            original = "scroll", transliteration = "[skroʊl]", translation = "листать, прокручивать",
            definition = "To move the screen up or down with your finger or a wheel.",
            definitionNative = "Двигать экран вверх или вниз пальцем или колёсиком мышки.",
            example = "The article is long, so scroll down to read the end.",
            exampleNative = "Статья длинная, поэтому scroll вниз, чтобы прочитать конец.",
            pos = "verb", semanticGroup = "internet_l1_actions", fillInBlankExclusions = listOf(39006L, 39008L, 39009L, 39010L),
            fillInBlankDistractors = listOf("upload", "download", "install", "charge", "reply", "chat", "subscribe", "print", "record", "delete", "smile", "dance", "sing", "listen", "knock", "shout", "sleep"),
            quizConflicts = listOf(39008L)),

        WordEntity(id = 39008, setId = 390, languagePair = "en-ru", rarity = "COMMON",
            original = "swipe", transliteration = "[swaɪp]", translation = "смахивать, свайпать",
            definition = "To slide your finger across a screen to move things sideways.",
            definitionNative = "Провести пальцем по экрану, чтобы сдвинуть что-то вбок.",
            example = "Please swipe left with your finger to see the next photo.",
            exampleNative = "Пожалуйста, swipe пальцем влево, чтобы увидеть следующее фото.",
            pos = "verb", semanticGroup = "internet_l1_actions", fillInBlankExclusions = listOf(39006L, 39007L, 39009L, 39010L),
            fillInBlankDistractors = listOf("type", "chat", "charge", "reply", "upload", "install", "download", "subscribe", "record", "print", "shout", "knock", "smile", "listen", "sleep", "sing", "dance"),
            quizConflicts = listOf(39007L)),

        WordEntity(id = 39009, setId = 390, languagePair = "en-ru", rarity = "COMMON",
            original = "block", transliteration = "[blɑk]", translation = "блокировать",
            definition = "To stop someone from contacting you or seeing your profile online.",
            definitionNative = "Запретить кому-то писать тебе или видеть твой профиль в сети.",
            example = "That man writes rude messages to me, so I will block him.",
            exampleNative = "Тот мужчина пишет мне грубые сообщения, поэтому я собираюсь block его.",
            pos = "verb", semanticGroup = "internet_l1_actions", fillInBlankExclusions = listOf(39006L, 39007L, 39008L, 39010L),
            fillInBlankDistractors = listOf("download", "upload", "install", "print", "type", "scroll", "click", "paste", "edit", "refresh", "unplug", "borrow", "cook", "wear", "bake", "repair", "spell"),
            quizConflicts = listOf(39010L)),

        WordEntity(id = 39010, setId = 390, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "mute", transliteration = "[mjut]", translation = "отключить звук, отключить уведомления",
            definition = "To stop a chat from making sounds or showing alerts, without leaving it.",
            definitionNative = "Сделать так, чтобы чат больше не пищал и не отвлекал, хотя ты в нём остаёшься.",
            example = "The chat buzzed all night, so I had to mute it.",
            exampleNative = "Чат жужжал всю ночь, поэтому мне пришлось mute его.",
            pos = "verb", semanticGroup = "internet_l1_actions", fillInBlankExclusions = listOf(39006L, 39007L, 39008L, 39009L),
            fillInBlankDistractors = listOf("install", "print", "download", "upload", "scan", "type", "translate", "borrow", "copy", "photograph", "decorate", "cook", "celebrate", "rent", "spell", "wear", "invite"),
            quizConflicts = listOf(39009L)),

        // ── internet_l1_social (5) ────────────────────────────────────────

        WordEntity(id = 39011, setId = 390, languagePair = "en-ru", rarity = "COMMON",
            original = "selfie", transliteration = "[ˈsɛlfi]", translation = "селфи",
            definition = "A photo you take of yourself, usually at arm's length.",
            definitionNative = "Фото самого себя, обычно сделанное на вытянутой руке.",
            example = "He turned the camera to his own face and took a selfie.",
            exampleNative = "Он повернул камеру к своему лицу и сделал selfie.",
            pos = "noun", semanticGroup = "internet_l1_social", fillInBlankExclusions = listOf(39012L, 39013L, 39014L, 39015L),
            quizConflicts = listOf(39023L),
            fillInBlankDistractors = listOf("password", "bookmark", "keyboard", "comment", "status", "smiley", "login", "website", "ringtone", "charger", "profile", "username", "bot", "forum", "hashtag", "nickname")),

        WordEntity(id = 39012, setId = 390, languagePair = "en-ru", rarity = "COMMON",
            original = "status", transliteration = "[ˈstætəs]", translation = "статус",
            definition = "A short note on your profile that says how you feel or what you're doing.",
            definitionNative = "Короткая надпись в профиле о том, какое у тебя настроение или чем ты занят.",
            example = "I changed my chat status to 'Busy' before the meeting.",
            exampleNative = "Перед встречей я сменил свой status в чате на «Занят».",
            pos = "noun", semanticGroup = "internet_l1_social", fillInBlankExclusions = listOf(39001L, 39002L, 39011L, 39013L, 39014L, 39015L),
            fillInBlankDistractors = listOf("keyboard", "battery", "printer", "camera", "selfie", "bookmark", "speaker", "charger", "website", "browser", "gif", "laptop", "webpage", "forum", "microphone", "link", "cable")),

        WordEntity(id = 39013, setId = 390, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "forum", transliteration = "[ˈfɔrəm]", translation = "форум",
            definition = "An online place where people post questions and answers about a topic.",
            definitionNative = "Место в сети, где люди задают вопросы и отвечают по одной теме.",
            example = "Gardeners from many countries ask questions and share advice on this forum.",
            exampleNative = "Садоводы из многих стран задают вопросы и делятся советами на этом forum.",
            pos = "noun", semanticGroup = "internet_l1_social", fillInBlankExclusions = listOf(39001L, 39002L, 39003L, 39011L, 39012L, 39014L, 39015L, 39016L, 39019L, 39025L),
            fillInBlankDistractors = listOf("keyboard", "password", "bookmark", "battery", "selfie", "printer", "username", "charger", "wallpaper", "ringtone", "signature", "screenshot", "smiley", "browser", "microphone", "status", "folder"),
            quizConflicts = listOf(39016L, 39001L, 39003L)),

        WordEntity(id = 39014, setId = 390, languagePair = "en-ru", rarity = "COMMON",
            original = "smiley", transliteration = "[ˈsmaɪli]", translation = "смайлик",
            definition = "A small round yellow face used to show feelings in messages.",
            definitionNative = "Маленькое жёлтое круглое лицо — показывает чувства в сообщениях.",
            example = "He ended the message with a smiley to show he was happy.",
            exampleNative = "Он закончил сообщение smiley, чтобы показать, что он рад.",
            pos = "noun", semanticGroup = "internet_l1_social", fillInBlankExclusions = listOf(39011L, 39012L, 39013L, 39015L, 39021L),
            fillInBlankDistractors = listOf("password", "bookmark", "website", "login", "browser", "forum", "printer", "battery", "ringtone", "charger", "webpage", "profile", "wallpaper", "moderator", "playlist", "folder", "search bar"),
            quizConflicts = listOf(39021L)),

        WordEntity(id = 39015, setId = 390, languagePair = "en-ru", rarity = "COMMON",
            original = "login", transliteration = "[ˈlɔˌɡɪn]", translation = "вход в аккаунт",
            definition = "Typing your name and password so that you can open your account.",
            definitionNative = "Когда набираешь имя и пароль, чтобы открыть свой профиль.",
            example = "The login page asks for your name and password.",
            exampleNative = "На странице login нужно указать имя и пароль.",
            pos = "noun", semanticGroup = "internet_l1_social", fillInBlankExclusions = listOf(39003L, 39011L, 39012L, 39013L, 39014L, 39023L, 39024L),
            fillInBlankDistractors = listOf("photo", "video", "music", "map", "gallery", "calendar", "weather", "recipe", "sports", "fashion", "joke", "horoscope", "history", "film", "menu", "cooking", "science"),
            quizConflicts = listOf(39020L)),

        // ── internet_l1_messaging (5) ─────────────────────────────────────

        WordEntity(id = 39016, setId = 390, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "group chat", transliteration = "[ɡrup ʧæt]", translation = "групповой чат",
            definition = "An online place where three or more people send messages together.",
            definitionNative = "Общая переписка, где трое или больше людей пишут друг другу.",
            example = "All ten of us plan our trips and share photos in one group chat.",
            exampleNative = "Мы вдесятером планируем поездки и делимся фото в одном group chat.",
            pos = "noun", semanticGroup = "internet_l1_messaging", fillInBlankExclusions = listOf(39001L, 39002L, 39003L, 39013L, 39017L, 39018L, 39019L, 39020L, 39025L),
            fillInBlankDistractors = listOf("search bar", "profile picture", "password", "bookmark", "web address", "phone case", "username", "selfie", "hashtag", "contact list", "error message", "photo filter", "keyboard", "login page", "phone number", "ringtone", "home button"),
            quizConflicts = listOf(39017L, 39018L, 39013L)),

        WordEntity(id = 39017, setId = 390, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "voice message", transliteration = "[vɔɪs ˈmɛsɪʤ]", translation = "голосовое сообщение",
            definition = "A short recording of you speaking, sent instead of typed text.",
            definitionNative = "Короткая запись твоей речи, которую отправляешь вместо текста.",
            example = "I was driving, so I recorded a voice message instead of typing.",
            exampleNative = "Я был за рулём, поэтому записал voice message, а не стал печатать.",
            pos = "noun", semanticGroup = "internet_l1_messaging", fillInBlankExclusions = listOf(39016L, 39018L, 39019L, 39020L),
            quizConflicts = listOf(39016L, 39018L),
            fillInBlankDistractors = listOf("search bar", "group chat", "web address", "browser tab", "bookmark", "news feed", "home screen", "profile picture", "login page", "phone case", "contact list", "hashtag", "smiley", "homepage", "friend request")),

        WordEntity(id = 39018, setId = 390, languagePair = "en-ru", rarity = "COMMON",
            original = "video chat", transliteration = "[ˈvɪdioʊ ʧæt]", translation = "видеочат",
            definition = "A live conversation where you see and hear each other on screen.",
            definitionNative = "Живой разговор через камеру: все на экране, хотя и далеко друг от друга.",
            example = "Grandma waved at us from her kitchen during our video chat.",
            exampleNative = "Бабушка помахала нам из своей кухни во время нашего video chat.",
            pos = "noun", semanticGroup = "internet_l1_messaging", fillInBlankExclusions = listOf(39016L, 39017L, 39019L, 39020L),
            fillInBlankDistractors = listOf("news feed", "search bar", "web address", "password", "homepage", "profile picture", "phone number", "browser tab", "contact list", "login page", "friend request", "phone case", "hashtag", "bookmark", "status", "wallpaper", "username"),
            quizConflicts = listOf(39016L, 39017L)),

        WordEntity(id = 39019, setId = 390, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "bot", transliteration = "[bɑt]", translation = "бот",
            definition = "A small program that talks to users automatically without a real person.",
            definitionNative = "Маленькая программа, которая общается с людьми сама — без живого человека.",
            example = "That was not a real person: a bot answered all my questions.",
            exampleNative = "Это был не живой человек: на все мои вопросы ответил bot.",
            pos = "noun", semanticGroup = "internet_l1_messaging", fillInBlankExclusions = listOf(39016L, 39017L, 39018L, 39020L),
            fillInBlankDistractors = listOf("password", "keyboard", "bookmark", "selfie", "printer", "wallpaper", "charger", "ringtone", "username", "hashtag", "folder", "battery", "cable", "smiley", "screenshot", "status", "microphone")),

        WordEntity(id = 39020, setId = 390, languagePair = "en-ru", rarity = "COMMON",
            original = "sign-up", transliteration = "[ˈsaɪnˌəp]", translation = "регистрация",
            definition = "The first step where you create a new account on a service.",
            definitionNative = "Первый шаг — когда ты создаёшь новый аккаунт на сервисе.",
            example = "The sign-up form asks new members to choose a password.",
            exampleNative = "В форме sign-up новых участников просят придумать пароль.",
            pos = "noun", semanticGroup = "internet_l1_messaging", fillInBlankExclusions = listOf(39001L, 39002L, 39015L, 39016L, 39017L, 39018L, 39019L),
            fillInBlankDistractors = listOf("feedback", "contact", "refund", "delivery", "complaint", "survey", "visa", "tax", "medical", "insurance", "donation", "repair", "divorce", "passport", "holiday", "exam", "lottery"),
            quizConflicts = listOf(39015L)),

        // ── internet_l1_content (5) ───────────────────────────────────────

        WordEntity(id = 39021, setId = 390, languagePair = "en-ru", rarity = "COMMON",
            original = "GIF", transliteration = "[ʤɪf]", translation = "гифка",
            definition = "A tiny silent video that loops over and over, often funny.",
            definitionNative = "Маленькое беззвучное видео, повторяющееся по кругу, — часто смешное.",
            example = "He sent me a funny GIF of a dancing cat.",
            exampleNative = "Он прислал мне смешную GIF с танцующим котом.",
            pos = "noun", semanticGroup = "internet_l1_content", fillInBlankExclusions = listOf(39014L, 39022L, 39023L, 39024L, 39025L),
            quizConflicts = listOf(39014L),
            fillInBlankDistractors = listOf("password", "keyboard", "username", "browser", "bookmark", "charger", "printer", "battery", "forum", "microphone", "folder", "URL", "PIN", "VPN", "FAQ", "USB", "GPS")),

        WordEntity(id = 39022, setId = 390, languagePair = "en-ru", rarity = "COMMON",
            original = "search bar", transliteration = "[sərʧ bɑr]", translation = "строка поиска",
            definition = "The long thin box at the top of an app where you type your question.",
            definitionNative = "Узкое поле вверху приложения: печатаешь вопрос — получаешь ответы.",
            example = "Type the name of the song into the search bar.",
            exampleNative = "Напечатай название песни в search bar.",
            pos = "noun", semanticGroup = "internet_l1_content", fillInBlankExclusions = listOf(39021L, 39023L, 39024L, 39025L),
            fillInBlankDistractors = listOf("home button", "phone case", "memory card", "profile picture", "power button", "photo album", "charging cable", "web camera", "shopping basket", "ringtone", "battery", "wallpaper", "headphones", "speaker", "selfie", "sound system")),

        WordEntity(id = 39023, setId = 390, languagePair = "en-ru", rarity = "COMMON",
            original = "wallpaper", transliteration = "[ˈwɔlˌpeɪpər]", translation = "обои (на экране)",
            definition = "The picture you see on your phone or computer behind all the icons.",
            definitionNative = "Картинка, которую видишь на телефоне или компьютере позади всех значков.",
            example = "My phone wallpaper is a photo of the sea.",
            exampleNative = "На телефоне у меня wallpaper с фотографией моря.",
            pos = "noun", semanticGroup = "internet_l1_content", fillInBlankExclusions = listOf(39002L, 39012L, 39021L, 39022L, 39024L, 39025L),
            fillInBlankDistractors = listOf("charger", "battery", "number", "bill", "call", "signal", "contract", "speaker", "cable", "camera", "shop", "microphone", "volume", "socket", "light", "keyboard", "button"),
            quizConflicts = listOf(39011L)),

        WordEntity(id = 39024, setId = 390, languagePair = "en-ru", rarity = "COMMON",
            original = "privacy", transliteration = "[ˈpraɪvəsi]", translation = "приватность, конфиденциальность",
            definition = "The right to keep your personal info hidden from strangers online.",
            definitionNative = "Право прятать свою личную информацию от чужих людей в сети.",
            example = "Hide your address online to protect your privacy from strangers.",
            exampleNative = "Скрывай свой адрес в сети, чтобы защитить свою privacy от чужих людей.",
            pos = "noun", semanticGroup = "internet_l1_content", fillInBlankExclusions = listOf(39003L, 39012L, 39015L, 39019L, 39020L, 39021L, 39022L, 39023L, 39025L),
            fillInBlankDistractors = listOf("advertising", "gossip", "spelling", "typing", "grammar", "shopping", "weather", "boredom", "laughter", "hunger", "patience", "rudeness", "laziness", "handwriting", "curiosity", "humour")),

        WordEntity(id = 39025, setId = 390, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "news feed", transliteration = "[nuz fid]", translation = "лента новостей",
            definition = "The endless list of fresh posts you see when you open a social app.",
            definitionNative = "Бесконечный список свежих постов, который открывается в соцсети.",
            example = "Every morning my news feed is full of new posts from friends.",
            exampleNative = "Каждое утро мой news feed полон новых постов от друзей.",
            pos = "noun", semanticGroup = "internet_l1_content", fillInBlankExclusions = listOf(39001L, 39002L, 39003L, 39013L, 39016L, 39021L, 39022L, 39023L, 39024L),
            fillInBlankDistractors = listOf("search bar", "phone case", "web address", "voice message", "charging cable", "phone number", "battery", "password", "keyboard", "username", "profile picture", "video call", "memory card", "power button", "ringtone", "camera", "login page"),
            quizConflicts = listOf(39002L)),
    )
}
