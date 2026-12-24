package com.example.kartonki.data

import com.example.kartonki.data.db.entity.WordEntity
import com.example.kartonki.data.db.entity.WordSetEntity

/**
 * English vocabulary — Интернет и соцсети (L2, UNCOMMON+RARE).
 *
 * Set 391: «Интернет и соцсети» — продвинутый уровень.
 *          Engagement-метрики, продвинутый контент-формат, кибербезопасность,
 *          инфлюенсер-маркетинг и модерация сообществ уровня A2-B2
 *          (UNCOMMON+RARE). Не пересекается с L1 (set 390) и со старыми
 *          наборами по теме «Интернет/соцсети» (Batch5 «social_media_*»,
 *          set 209 «Internet/Социальные сети», set 247 «Cybersecurity»,
 *          set 51 «Media business»).
 *
 * Распределение редкости: 18 UNCOMMON + 7 RARE — два смежных уровня (A2-B1 + B2).
 *
 * SemanticGroups (5 × 5):
 *   internet_l2_engagement   — retweet, mention, pinned, click-through, virality
 *   internet_l2_content_pro  — livestream, admin, geotag, deepfake, growth hack
 *   internet_l2_security     — antivirus, two-factor, biometric, scam, catfish
 *   internet_l2_marketing    — sponsor, ad-block, sponsorship, opt-out, tip jar
 *   internet_l2_community    — moderator, harassment, hoax, takedown, gaslighting
 *
 * Word IDs: setId × 100 + position (39101..39125).
 *
 * fillInBlankExclusions / isFillInBlankSafe не задаются — заполнятся через
 * FILL_IN_BLANK pipeline централизованно после wave.
 */
object WordDataEnglishInternetL2 {

    val sets: List<WordSetEntity> = listOf(
        WordSetEntity(
            id = 391,
            languagePair = "en-ru",
            orderIndex = 391,
            name = "Интернет и соцсети",
            description = "Вовлечённость, безопасность, маркетинг и сообщества",
            topic = "Интернет и соцсети",
            level = 2,
        ),
    )

    val words: List<WordEntity> = listOf(

        // ╔══════════════════════════════════════════════════════════════════╗
        // ║ Set 391 — Интернет и соцсети: продвинутый (L2, UNCOMMON+RARE)    ║
        // ╚══════════════════════════════════════════════════════════════════╝

        // ── internet_l2_engagement (5) ────────────────────────────────────

        WordEntity(id = 39101, setId = 391, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "repost", transliteration = "[ˈriˌpoʊst]", translation = "репост",
            definition = "Another person's post that you share again on your own page.",
            definitionNative = "Чужая запись, которой ты снова делишься у себя на странице.",
            example = "She did not write the joke herself; it was just a repost.",
            exampleNative = "Эту шутку написала не она: это был просто repost.",
            pos = "noun", semanticGroup = "internet_l2_engagement", fillInBlankExclusions = listOf(39102L, 39104L, 39105L, 39106L, 39109L, 39124L),
            quizConflicts = listOf(39105L, 39102L),
            fillInBlankDistractors = listOf("password", "username", "hashtag", "selfie", "bookmark", "keyboard", "login", "homepage", "geotag", "moderator", "browser", "charger", "ringtone", "profile", "forum", "webcam")),

        WordEntity(id = 39102, setId = 391, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "mention", transliteration = "[ˈmɛnʃən]", translation = "упоминание (с @)",
            definition = "When somebody writes your username in a post, so that you get an alert.",
            definitionNative = "Когда кто-то пишет твоё имя в посте или комментарии и тебе приходит оповещение.",
            example = "My phone buzzed because of a mention: a friend had typed my name in a comment.",
            exampleNative = "Телефон зажужжал из-за mention: друг написал моё имя в комментарии.",
            pos = "noun", semanticGroup = "internet_l2_engagement", fillInBlankExclusions = listOf(39101L, 39104L, 39105L, 39106L, 39110L, 39118L, 39123L, 39124L),
            fillInBlankDistractors = listOf("password", "download", "bookmark", "login", "wallpaper", "selfie", "livestream", "refund", "username", "screenshot", "deepfake", "geotag", "charger", "browser", "playlist", "keyboard", "folder"),
            quizConflicts = listOf(39108L, 39101L)),

        WordEntity(id = 39103, setId = 391, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "pinned", transliteration = "[pɪnd]", translation = "закреплённый (пост)",
            definition = "Stuck to the very top of a profile or chat so it always shows first.",
            definitionNative = "Такой, что всегда висит первым, вверху профиля или чата.",
            example = "The pinned post always stays at the top of the page, above newer ones.",
            exampleNative = "Этот pinned пост всегда остаётся вверху страницы, над более новыми.",
            pos = "adjective", semanticGroup = "internet_l2_engagement",
            fillInBlankDistractors = listOf("deleted", "hidden", "private", "short", "funny", "boring", "rude", "anonymous", "blurred", "sad", "clever", "polite", "angry", "handwritten", "personal", "silly")),

        WordEntity(id = 39104, setId = 391, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "click-through", transliteration = "[ˈklɪkˌθru]", translation = "переход по ссылке",
            definition = "When a person taps an advert and lands on the advertiser's website.",
            definitionNative = "Когда человек нажимает на баннер и попадает на сайт рекламодателя.",
            example = "The shop pays the blogger for every click-through from her page to its website.",
            exampleNative = "Магазин платит блогеру за каждый click-through с её страницы на свой сайт.",
            pos = "noun", semanticGroup = "internet_l2_engagement", fillInBlankExclusions = listOf(39101L, 39102L, 39105L, 39114L, 39116L, 39119L),
            fillInBlankDistractors = listOf("selfie", "password", "hashtag", "username", "keyboard", "wallpaper", "typo", "smiley", "forum", "browser", "bookmark", "charger", "nickname", "ringtone", "profile", "hoax", "geotag")),

        WordEntity(id = 39105, setId = 391, languagePair = "en-ru", rarity = "RARE",
            original = "virality", transliteration = "[vaɪˈræləti]", translation = "вирусность (контента)",
            definition = "The power of a post to spread very fast from person to person online.",
            definitionNative = "Способность поста очень быстро расходиться от человека к человеку в сети.",
            example = "The video owes its virality to millions of people who shared it within hours.",
            exampleNative = "Это видео обязано своей virality миллионам людей, которые поделились им за считаные часы.",
            pos = "noun", semanticGroup = "internet_l2_engagement", fillInBlankExclusions = listOf(39101L, 39102L, 39104L, 39108L, 39116L, 39118L, 39124L),
            fillInBlankDistractors = listOf("privacy", "silence", "accuracy", "secrecy", "honesty", "boredom", "loneliness", "security", "anonymity", "length", "spelling", "politeness", "resolution", "darkness", "modesty", "brevity", "obscurity"),
            quizConflicts = listOf(39101L, 39110L)),

        // ── internet_l2_content_pro (5) ───────────────────────────────────

        WordEntity(id = 39106, setId = 391, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "livestream", transliteration = "[ˈlaɪvˌstrim]", translation = "прямая трансляция",
            definition = "A video shown on the internet exactly as it is happening, with no delay.",
            definitionNative = "Видео в интернете, которое показывают ровно тогда, когда оно идёт, без задержки.",
            example = "Thousands of fans watched the concert at home on a livestream as it happened.",
            exampleNative = "Тысячи фанатов смотрели концерт дома через livestream прямо во время выступления.",
            pos = "noun", semanticGroup = "internet_l2_content_pro", fillInBlankExclusions = listOf(39107L, 39108L, 39109L, 39110L),
            fillInBlankDistractors = listOf("password", "hashtag", "forum", "geotag", "username", "keyboard", "newsletter", "bookmark", "selfie", "comment", "screenshot", "login", "ringtone", "nickname", "hyperlink", "printer", "questionnaire")),

        WordEntity(id = 39107, setId = 391, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "admin", transliteration = "[ˈædmɪn]", translation = "админ (группы, чата)",
            definition = "The person who runs an online group and decides who joins or leaves.",
            definitionNative = "Тот, кто управляет сообществом и решает, кого впускать, а кого выгонять.",
            example = "Only the admin can add new members to our group chat or remove them.",
            exampleNative = "Только admin может добавлять новых участников в наш групповой чат или удалять их.",
            pos = "noun", semanticGroup = "internet_l2_content_pro", fillInBlankExclusions = listOf(39106L, 39108L, 39109L, 39110L, 39116L, 39121L),
            fillInBlankDistractors = listOf("guest", "spammer", "stranger", "viewer", "customer", "visitor", "hashtag", "livestream", "geotag", "password", "keyboard", "wallpaper", "newsletter", "antivirus", "username", "selfie", "bookmark"),
            quizConflicts = listOf(39121L)),

        WordEntity(id = 39108, setId = 391, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "geotag", transliteration = "[ˈʤioʊˌtæɡ]", translation = "геометка",
            definition = "A small location label added to a post that shows where the photo was taken.",
            definitionNative = "Подпись к снимку, которая показывает, в каком месте он сделан.",
            example = "The geotag on her photo shows exactly which beach she visited.",
            exampleNative = "По geotag на её фото точно видно, на каком пляже она была.",
            pos = "noun", semanticGroup = "internet_l2_content_pro", fillInBlankExclusions = listOf(39102L, 39106L, 39109L, 39110L),
            fillInBlankDistractors = listOf("smiley", "filter", "frame", "shadow", "password", "typo", "scratch", "signature", "fingerprint", "stain", "crack", "username", "pixel", "virus", "bookmark", "ringtone", "keyboard"),
            quizConflicts = listOf(39102L)),

        WordEntity(id = 39109, setId = 391, languagePair = "en-ru", rarity = "RARE",
            original = "deepfake", transliteration = "[ˈdipˌfeɪk]", translation = "дипфейк (поддельное видео)",
            definition = "A false video where a computer puts one person's face onto another body.",
            definitionNative = "Обманный ролик, где компьютер приставил лицо одного человека к телу другого.",
            example = "The actor never said those words: the video was a deepfake made by a computer.",
            exampleNative = "Актёр никогда не говорил этих слов: видео оказалось deepfake, созданным компьютером.",
            pos = "noun", semanticGroup = "internet_l2_content_pro", fillInBlankExclusions = listOf(39101L, 39106L, 39107L, 39108L, 39110L, 39114L, 39123L),
            fillInBlankDistractors = listOf("livestream", "documentary", "password", "selfie", "hashtag", "podcast", "rehearsal", "newsletter", "forum", "bookmark", "webcam", "login", "playlist", "moderator", "username", "browser", "sponsor"),
            quizConflicts = listOf(39114L, 39123L, 39115L)),

        WordEntity(id = 39110, setId = 391, languagePair = "en-ru", rarity = "RARE",
            original = "growth hack", transliteration = "[ɡroʊθ hæk]", translation = "хитрый приём для роста аудитории",
            definition = "A clever trick that helps a small page get many new followers fast.",
            definitionNative = "Остроумная уловка, с которой маленькая страница быстро набирает много подписчиков.",
            example = "Giving stickers to every new follower was a growth hack that doubled her audience.",
            exampleNative = "Стикеры в подарок каждому новому подписчику стали growth hack, который удвоил её аудиторию.",
            pos = "noun", semanticGroup = "internet_l2_content_pro", fillInBlankExclusions = listOf(39106L, 39107L, 39108L, 39109L),
            fillInBlankDistractors = listOf("password reset", "privacy setting", "computer virus", "software bug", "power cut", "login page", "search bar", "memory card", "phone case", "voice message", "news feed", "data leak", "video chat", "customer complaint", "browser tab", "keyboard shortcut", "contact list"),
            quizConflicts = listOf(39105L)),

        // ── internet_l2_security (5) ──────────────────────────────────────

        WordEntity(id = 39111, setId = 391, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "antivirus", transliteration = "[ˌæntiˈvaɪrəs]", translation = "антивирус",
            definition = "A program that watches your computer and removes harmful files it finds.",
            definitionNative = "Программа, которая следит за компьютером и удаляет вредные файлы.",
            example = "My antivirus found a dangerous file and deleted it before I opened it.",
            exampleNative = "Мой antivirus нашёл опасный файл и удалил его до того, как я его открыл.",
            pos = "noun", semanticGroup = "internet_l2_security", fillInBlankExclusions = listOf(39114L, 39115L, 39117L, 39119L),
            fillInBlankDistractors = listOf("keyboard", "password", "webcam", "ringtone", "charger", "printer", "wallpaper", "hashtag", "username", "bookmark", "playlist", "newsletter", "microphone", "headset", "profile", "selfie", "signature"),
            quizConflicts = listOf(39117L)),

        WordEntity(id = 39112, setId = 391, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "two-factor", transliteration = "[ˈtuˌfæktər]", translation = "двухфакторный",
            definition = "Needing both a password and a code before you can enter an account.",
            definitionNative = "Такой, где для входа мало одного пароля: нужен ещё и код.",
            example = "Turn on two-factor protection, and a stolen password alone won't open your account.",
            exampleNative = "Включи two-factor защиту, и одного украденного пароля не хватит, чтобы войти в твой аккаунт.",
            pos = "adjective", semanticGroup = "internet_l2_security", fillInBlankExclusions = listOf(39113L),
            fillInBlankDistractors = listOf("handwritten", "weekly", "public", "musical", "colourful", "silent", "printed", "seasonal", "viral", "pinned", "sponsored", "blurred", "muted", "animated", "illustrated"),
            quizConflicts = listOf(39113L)),

        WordEntity(id = 39113, setId = 391, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "biometric", transliteration = "[ˌbaɪoʊˈmɛtrɪk]", translation = "биометрический (вход)",
            definition = "Working by reading a part of your body, like a finger or face, to log in.",
            definitionNative = "Такой, что узнаёт тебя по пальцу, лицу или голосу.",
            example = "The phone has a biometric lock that opens only when it sees my face.",
            exampleNative = "У телефона biometric замок, который открывается, только когда видит моё лицо.",
            pos = "adjective", semanticGroup = "internet_l2_security", fillInBlankExclusions = listOf(39112L),
            fillInBlankDistractors = listOf("rusty", "wooden", "mechanical", "magnetic", "manual", "handwritten", "decorative", "viral", "pinned", "muted", "numeric", "leather", "sponsored", "seasonal", "ceramic", "musical", "printed"),
            quizConflicts = listOf(39112L)),

        WordEntity(id = 39114, setId = 391, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "scam", transliteration = "[skæm]", translation = "мошенническая схема",
            definition = "A clever lie online that tricks a person into giving money or data.",
            definitionNative = "Хитрая ложь в сети — заставляет человека отдать деньги или личные данные.",
            example = "The email about a free car was a scam to steal people's bank details.",
            exampleNative = "Письмо о бесплатной машине было scam: так у людей хотели украсть банковские данные.",
            pos = "noun", semanticGroup = "internet_l2_security", fillInBlankExclusions = listOf(39102L, 39109L, 39111L, 39115L, 39123L, 39125L),
            fillInBlankDistractors = listOf("hashtag", "newsletter", "livestream", "password", "reminder", "refund", "receipt", "selfie", "bookmark", "sponsorship", "username", "compliment", "playlist", "podcast", "greeting", "moderator", "discount"),
            quizConflicts = listOf(39123L, 39109L, 39115L)),

        WordEntity(id = 39115, setId = 391, languagePair = "en-ru", rarity = "RARE",
            original = "catfish", transliteration = "[ˈkætˌfɪʃ]", translation = "интернет-самозванец (с чужими фото)",
            definition = "Someone who uses a false name and pictures online to trick people into a relationship.",
            definitionNative = "Тот, кто знакомится онлайн под выдуманным именем и выдаёт себя за другую личность.",
            example = "The handsome pilot she met online was a catfish using photos of another man.",
            exampleNative = "Красивый лётчик, с которым она познакомилась в сети, оказался catfish с фото другого мужчины.",
            pos = "noun", semanticGroup = "internet_l2_security", fillInBlankExclusions = listOf(39109L, 39114L, 39123L),
            fillInBlankDistractors = listOf("password", "hashtag", "livestream", "browser", "username", "newsletter", "webcam", "forum", "geotag", "podcast", "bookmark", "login", "hyperlink", "keyboard", "ringtone", "refund", "playlist"),
            quizConflicts = listOf(39114L, 39123L, 39109L)),

        // ── internet_l2_marketing (5) ─────────────────────────────────────

        WordEntity(id = 39116, setId = 391, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "sponsor", transliteration = "[ˈspɑnsər]", translation = "спонсор (поста, канала)",
            definition = "A company that pays a creator to mention its product in a post or video.",
            definitionNative = "Компания, которая платит автору за рассказ о её товаре в ролике.",
            example = "The channel's sponsor pays for each video, so its logo appears at the start.",
            exampleNative = "Каждое видео оплачивает sponsor канала, поэтому его логотип появляется в начале.",
            pos = "noun", semanticGroup = "internet_l2_marketing", fillInBlankExclusions = listOf(39102L, 39117L, 39118L, 39119L, 39120L),
            fillInBlankDistractors = listOf("viewer", "follower", "subscriber", "fan", "moderator", "spammer", "stranger", "hacker", "hashtag", "password", "username", "critic", "bot", "beginner", "newsletter", "trailer", "playlist"),
            quizConflicts = listOf(39120L, 39118L)),

        WordEntity(id = 39117, setId = 391, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "ad blocker", transliteration = "[ˈæd ˌblɑkər]", translation = "блокировщик рекламы",
            definition = "A small program that hides banners and pop-ups while you read web pages.",
            definitionNative = "Маленькая программа, которая прячет баннеры и всплывающие окна на сайтах.",
            example = "My browser's ad blocker hides the banners on every web page.",
            exampleNative = "В моём браузере ad blocker прячет баннеры на каждой веб-странице.",
            pos = "noun", semanticGroup = "internet_l2_marketing", fillInBlankExclusions = listOf(39111L, 39119L),
            quizConflicts = listOf(39119L, 39111L),
            fillInBlankDistractors = listOf("webcam", "hashtag", "password", "microphone", "username", "ringtone", "sponsor", "charger", "headset", "geotag", "homepage", "printer", "bookmark", "address bar", "history", "mouse pad", "wallpaper")),

        WordEntity(id = 39118, setId = 391, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "sponsorship", transliteration = "[ˈspɑnsərˌʃɪp]", translation = "спонсорство, спонсорский контракт",
            definition = "A deal in which a brand pays a creator to promote it for some time.",
            definitionNative = "Договор, по которому бренд платит автору за рекламу в течение какого-то срока.",
            example = "Under the sponsorship, the sports brand pays her to wear its shoes in videos.",
            exampleNative = "По условиям sponsorship спортивный бренд платит ей за то, что она носит его обувь в видео.",
            pos = "noun", semanticGroup = "internet_l2_marketing", fillInBlankExclusions = listOf(39102L, 39106L, 39114L, 39116L, 39117L, 39119L, 39120L),
            fillInBlankDistractors = listOf("password", "hashtag", "subscription", "refund", "warranty", "guarantee", "newsletter", "survey", "takedown", "livestream", "lawsuit", "mortgage", "delivery", "tenancy", "insurance", "nickname", "discount"),
            quizConflicts = listOf(39120L, 39116L)),

        WordEntity(id = 39119, setId = 391, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "opt-out", transliteration = "[ɑpt aʊt]", translation = "отказ от рассылки, отписка",
            definition = "A choice to stop getting emails or adverts from a company.",
            definitionNative = "Решение больше не получать письма или рекламу от сервиса.",
            example = "If you don't want our emails any more, use the opt-out at the bottom.",
            exampleNative = "Если больше не хочешь получать наши письма, используй opt-out внизу.",
            pos = "noun", semanticGroup = "internet_l2_marketing", fillInBlankExclusions = listOf(39102L, 39104L, 39116L, 39117L, 39118L, 39120L),
            fillInBlankDistractors = listOf("hashtag", "password", "livestream", "webcam", "keyboard", "selfie", "playlist", "microphone", "headset", "printer", "ringtone", "nickname", "username", "caption", "logo", "map", "headline"),
            quizConflicts = listOf(39117L)),

        WordEntity(id = 39120, setId = 391, languagePair = "en-ru", rarity = "RARE",
            original = "tip jar", transliteration = "[tɪp ʤɑr]", translation = "кнопка для донатов, онлайн-чаевые",
            definition = "A button on a creator's page where fans can send a small money gift.",
            definitionNative = "Место на странице стримера, куда зрители могут отправить немного денег в благодарность.",
            example = "Fans who enjoy her free videos can leave a few pounds in the tip jar.",
            exampleNative = "Фанаты, которым нравятся её бесплатные видео, могут оставить пару фунтов в tip jar.",
            pos = "noun", semanticGroup = "internet_l2_marketing", fillInBlankExclusions = listOf(39102L, 39104L, 39106L, 39116L, 39118L),
            fillInBlankDistractors = listOf("search bar", "news feed", "group chat", "login page", "voice message", "contact list", "web address", "browser tab", "phone case", "profile picture", "hashtag", "comment section", "photo filter", "spam folder", "video player", "error message", "playlist"),
            quizConflicts = listOf(39116L, 39118L)),

        // ── internet_l2_community (5) ─────────────────────────────────────

        WordEntity(id = 39121, setId = 391, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "moderator", transliteration = "[ˈmɑdəˌreɪtər]", translation = "модератор",
            definition = "A person who watches a chat or forum and removes posts that break the rules.",
            definitionNative = "Человек, который следит за чатом или форумом и удаляет посты против правил.",
            example = "The moderator deleted two rude comments and warned their author.",
            exampleNative = "Этот moderator удалил два грубых комментария и предупредил их автора.",
            pos = "noun", semanticGroup = "internet_l2_community", fillInBlankExclusions = listOf(39107L, 39116L, 39122L, 39123L, 39124L, 39125L),
            quizConflicts = listOf(39107L),
            fillInBlankDistractors = listOf("hashtag", "livestream", "password", "geotag", "newsletter", "selfie", "wallpaper", "username", "keyboard", "webcam", "podcast", "hoax", "ringtone", "bookmark", "spammer", "troll")),

        WordEntity(id = 39122, setId = 391, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "harassment", transliteration = "[həˈræsmənt]", translation = "травля, домогательства",
            definition = "Repeated mean messages or actions that make a person feel unsafe online.",
            definitionNative = "Повторяющиеся злые сообщения или действия, от которых человеку страшно в сети.",
            example = "Sending someone cruel messages every day is harassment, not a joke.",
            exampleNative = "Каждый день слать кому-то жестокие сообщения — это harassment, а не шутка.",
            pos = "noun", semanticGroup = "internet_l2_community", fillInBlankExclusions = listOf(39121L, 39123L, 39124L, 39125L),
            fillInBlankDistractors = listOf("privacy", "advertising", "marketing", "sponsorship", "friendship", "politeness", "generosity", "entertainment", "hospitality", "journalism", "censorship", "piracy", "plagiarism", "virality", "networking", "flattery", "shoplifting"),
            quizConflicts = listOf(39125L)),

        WordEntity(id = 39123, setId = 391, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "hoax", transliteration = "[hoʊks]", translation = "фейк, мистификация",
            definition = "A made-up story shared online to fool many people for fun or harm.",
            definitionNative = "Выдуманная история, в которую пытаются заставить поверить много людей.",
            example = "The photo of a shark in the city pool was a hoax, but thousands believed it.",
            exampleNative = "Фото акулы в городском бассейне было hoax, но тысячи людей поверили.",
            pos = "noun", semanticGroup = "internet_l2_community", fillInBlankExclusions = listOf(39101L, 39102L, 39106L, 39109L, 39114L, 39121L, 39122L, 39124L, 39125L),
            fillInBlankDistractors = listOf("podcast", "password", "livestream", "hashtag", "newsletter", "reminder", "username", "refund", "forum", "sponsorship", "playlist", "receipt", "webcam", "moderator", "bookmark", "survey", "subscription"),
            quizConflicts = listOf(39114L, 39115L, 39109L)),

        WordEntity(id = 39124, setId = 391, languagePair = "en-ru", rarity = "RARE",
            original = "takedown", transliteration = "[ˈteɪkˌdaʊn]", translation = "удаление контента (по жалобе)",
            definition = "When a site removes a video or post because it breaks the rules.",
            definitionNative = "Когда сайт убирает чужой ролик или пост, потому что тот нарушает правила.",
            example = "The singer asked for a takedown because the site had posted her song without permission.",
            exampleNative = "Певица попросила о takedown, потому что сайт выложил её песню без разрешения.",
            pos = "noun", semanticGroup = "internet_l2_community", fillInBlankExclusions = listOf(39121L, 39122L, 39123L, 39125L),
            fillInBlankDistractors = listOf("livestream", "password", "hashtag", "username", "bookmark", "selfie", "discount", "subscription", "playlist", "newsletter", "podcast", "sponsorship", "wallpaper", "ringtone", "tutorial", "webcam", "survey")),

        WordEntity(id = 39125, setId = 391, languagePair = "en-ru", rarity = "RARE",
            original = "gaslighting", transliteration = "[ˈɡæsˌlaɪtɪŋ]", translation = "газлайтинг (манипуляция)",
            definition = "Slowly making a person doubt their own memory by lying about what really happened.",
            definitionNative = "Когда человека ложью заставляют сомневаться в своей памяти и здравом уме.",
            example = "He kept telling her she had imagined everything, which was pure gaslighting.",
            exampleNative = "Он твердил ей, что она всё выдумала, и это был чистой воды gaslighting.",
            pos = "noun", semanticGroup = "internet_l2_community", fillInBlankExclusions = listOf(39121L, 39122L, 39123L, 39124L),
            fillInBlankDistractors = listOf("advertising", "flattery", "politeness", "marketing", "networking", "encouragement", "plagiarism", "journalism", "hospitality", "spam", "navigation", "streaming", "shoplifting", "privacy", "praise", "translation", "piracy"),
            quizConflicts = listOf(39122L)),
    )
}
