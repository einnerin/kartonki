package com.example.kartonki.data

import com.example.kartonki.data.db.entity.WordEntity
import com.example.kartonki.data.db.entity.WordSetEntity

/**
 * English vocabulary — Развлечения и досуг (level 2, продвинутый, gaming-focus).
 *
 * Set 459: «Развлечения и досуг» — продвинутые (L2, UNCOMMON+RARE):
 *          видеоигры и геймерская культура — жанры, gameplay-термины,
 *          киберспорт, экономика игр, фан-сленг.
 *
 * Это 6-й сет темы (расширение). L1-L5 уже покрыты сетами 351-353, 358, 359.
 * Этот сет идёт параллельно 352 на L2, но фокусируется именно на видеоиграх и
 * геймерской культуре, тогда как 352 — широкий L2 (жанры экрана, события,
 * стриминг, фан-мета). Все 25 слов проверены grep'ом против всей базы и
 * против существующих gaming-терминов в сетах 249 (Технологии), 351-353,
 * 358, 359, 454 (Internet Platforms).
 *
 * Cross-topic совпадения отсутствуют — все 25 слов уникальны для базы.
 *
 * Распределение редкости: 12 UNCOMMON + 13 RARE (2 смежных уровня).
 *
 * SemanticGroups (5 × 5):
 *   entertainment_gaming_genres      — MOBA, FPS, MMORPG, open-world, free-to-play
 *   entertainment_gaming_play        — joystick, walkthrough, skin, lag, ping
 *   entertainment_gaming_competitive — ranked, casual, PvP, guild, OP
 *   entertainment_gaming_culture     — noob, nerf, buff, easter egg, Let's Play
 *   entertainment_gaming_economy     — DLC, gacha, loot box, pay-to-win, crossplay
 *
 * Word IDs: setId × 100 + position (45901..45925).
 */
object WordDataEnglishEntertainmentGaming {

    val sets: List<WordSetEntity> = listOf(
        WordSetEntity(
            id = 459, languagePair = "en-ru", orderIndex = 459,
            name = "Развлечения и досуг",
            description = "Видеоигры и геймерская культура: жанры, игровой процесс, киберспорт, сленг",
            topic = "Развлечения и досуг", level = 2,
        ),
    )

    val words: List<WordEntity> = listOf(

        // ╔══════════════════════════════════════════════════════════════════╗
        // ║ Set 459 — Развлечения и досуг: видеоигры (L2, UNCOMMON+RARE)     ║
        // ╚══════════════════════════════════════════════════════════════════╝

        // ── entertainment_gaming_genres (5) ───────────────────────────────

        WordEntity(id = 45901, setId = 459, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "MOBA", transliteration = "[ˈmoʊbə]", translation = "МОБА, онлайн-арена",
            definition = "A team genre where each side's heroes try to destroy the enemy base.",
            definitionNative = "Командный жанр, где герои каждой стороны стараются разрушить базу противника.",
            example = "Two teams of heroes push along three lanes towards the enemy base in a typical MOBA.",
            exampleNative = "Две команды героев продвигаются по трём линиям к вражеской базе в типичной MOBA.",
            pos = "noun", semanticGroup = "entertainment_gaming_genres", fillInBlankExclusions = listOf(45902L, 45903L),
            fillInBlankDistractors = listOf("RPG", "MMORPG", "DLC", "NPC", "HUD", "GPU", "CPU", "USB", "GPS", "DVD", "VPN", "PDF", "FAQ", "URL", "PIN", "SMS", "ATM"),
            quizConflicts = listOf(45913L, 45902L, 45903L)),

        WordEntity(id = 45902, setId = 459, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "FPS", transliteration = "[ˌɛf piː ˈɛs]", translation = "шутер от первого лица",
            definition = "A genre of gun battles seen through the eyes of your own character.",
            definitionNative = "Жанр с перестрелками, где смотришь на бой глазами своего героя.",
            example = "In a typical FPS, you see only your own hands and gun on the screen.",
            exampleNative = "В типичном FPS на экране видны только собственные руки и оружие.",
            pos = "noun", semanticGroup = "entertainment_gaming_genres", fillInBlankExclusions = listOf(45901L, 45903L),
            fillInBlankDistractors = listOf("MOBA", "MMORPG", "DLC", "NPC", "GPU", "CPU", "USB", "GPS", "DVD", "VPN", "PDF", "FAQ", "URL", "PIN", "SMS", "ATM", "LED"),
            quizConflicts = listOf(45913L, 45901L, 45903L)),

        WordEntity(id = 45903, setId = 459, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "MMORPG", transliteration = "[ˌɛm ɛm oʊ ɑr piː ˈʤiː]", translation = "массовая ролевая онлайн-игра",
            definition = "A huge virtual world where thousands of people level up their heroes side by side.",
            definitionNative = "Огромный виртуальный мир, где тысячи людей одновременно прокачивают своих героев.",
            example = "Thousands of players share one fantasy world and level up their heroes in this MMORPG.",
            exampleNative = "Тысячи игроков делят один фэнтезийный мир и прокачивают своих героев в этой MMORPG.",
            pos = "noun", semanticGroup = "entertainment_gaming_genres", fillInBlankExclusions = listOf(45901L, 45902L),
            quizConflicts = listOf(45904L, 45914L, 45901L, 45902L),
            fillInBlankDistractors = listOf("FPS", "NPC", "HUD", "GPU", "CPU", "USB", "GPS", "DVD", "VPN", "PDF", "FAQ", "URL", "PIN", "SMS", "ATM", "LED")),

        WordEntity(id = 45904, setId = 459, languagePair = "en-ru", rarity = "RARE",
            original = "open-world", transliteration = "[ˈoʊpən ˌwɜːrld]", translation = "с открытым миром",
            definition = "Letting you roam a huge map freely instead of following a set path.",
            definitionNative = "Такой, где можно свободно бродить по огромной карте, а не идти по коридорам.",
            example = "You can ride for hours in any direction in this open-world game.",
            exampleNative = "В этой open-world игре можно часами скакать в любом направлении.",
            pos = "adjective", semanticGroup = "entertainment_gaming_genres", fillInBlankExclusions = listOf(45905L),
            fillInBlankDistractors = listOf("text-based", "linear", "card-based", "tile-matching", "word-guessing", "quiz-style", "dice-based", "single-screen", "two-minute", "board-style", "paper-based", "brick-breaking", "number-matching", "music-based", "maths-based", "memory-training", "chess-like"),
            quizConflicts = listOf(45903L)),

        WordEntity(id = 45905, setId = 459, languagePair = "en-ru", rarity = "RARE",
            original = "free-to-play", transliteration = "[ˌfri tə ˈpleɪ]", translation = "условно-бесплатный",
            definition = "Costing nothing to start, but selling extra items inside.",
            definitionNative = "Такой, что начать можно даром, но внутри продают дополнительные вещи.",
            example = "The game is free-to-play: you download it for nothing and pay only for extras.",
            exampleNative = "Эта игра free-to-play: её скачивают даром и платят только за дополнительные вещи.",
            pos = "adjective", semanticGroup = "entertainment_gaming_genres", fillInBlankExclusions = listOf(45904L),
            fillInBlankDistractors = listOf("overpriced", "expensive", "sold-out", "subscription-only", "second-hand", "discontinued", "unreleased", "unavailable", "costly", "limited-edition", "pre-owned", "banned", "pay-per-view", "unaffordable", "disc-only", "high-priced", "cancelled"),
            quizConflicts = listOf(45921L, 45922L, 45924L)),

        // ── entertainment_gaming_play (5) ─────────────────────────────────

        WordEntity(id = 45906, setId = 459, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "joystick", transliteration = "[ˈʤɔɪˌstɪk]", translation = "джойстик",
            definition = "A vertical lever you tilt with your hand to steer planes or arcade ships.",
            definitionNative = "Вертикальный рычаг, который наклоняют рукой, чтобы управлять самолётом или кораблём.",
            example = "Tilt the joystick to the left and the plane on the screen turns left.",
            exampleNative = "Наклони joystick влево, и самолёт на экране повернёт влево.",
            pos = "noun", semanticGroup = "entertainment_gaming_play", fillInBlankExclusions = listOf(45907L, 45908L, 45909L, 45910L),
            fillInBlankDistractors = listOf("keyboard", "speaker", "webcam", "microphone", "charger", "router", "printer", "projector", "memory card", "battery", "scoreboard", "cable", "loading bar", "power button", "modem", "socket", "desk lamp")),

        WordEntity(id = 45907, setId = 459, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "walkthrough", transliteration = "[ˈwɔːkˌθruː]", translation = "гайд по прохождению",
            definition = "A step-by-step guide that shows how to finish every part of a game.",
            definitionNative = "Пошаговая инструкция, которая помогает добраться от начала игры до финала.",
            example = "Stuck on a hard level, he read a walkthrough that explained every step.",
            exampleNative = "Застряв на сложном уровне, он прочитал walkthrough, где объяснялся каждый шаг.",
            pos = "noun", semanticGroup = "entertainment_gaming_play", fillInBlankExclusions = listOf(45906L, 45908L, 45909L, 45910L),
            fillInBlankDistractors = listOf("leaderboard", "scoreboard", "review", "press release", "price list", "licence agreement", "fan letter", "news report", "novel", "poem", "thriller", "diary", "receipt", "contract", "job advert", "birthday card", "biography"),
            quizConflicts = listOf(45920L)),

        WordEntity(id = 45908, setId = 459, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "skin", transliteration = "[skɪn]", translation = "скин",
            definition = "A new outfit or paint job for your character that changes only how it looks.",
            definitionNative = "Новый наряд или окраска персонажа, меняющие лишь его внешний вид.",
            example = "The new skin makes my hero look like a pirate, but his powers stay the same.",
            exampleNative = "Новый skin делает моего героя похожим на пирата, но его способности остаются прежними.",
            pos = "noun", semanticGroup = "entertainment_gaming_play", fillInBlankExclusions = listOf(45906L, 45907L, 45909L, 45910L),
            quizConflicts = listOf(45921L, 45923L),
            fillInBlankDistractors = listOf("map", "server", "controller", "headset", "password", "soundtrack", "scoreboard", "keyboard", "tutorial", "leaderboard", "monitor", "mouse", "router", "subtitle", "username")),

        WordEntity(id = 45909, setId = 459, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "lag", transliteration = "[læɡ]", translation = "лаг, задержка",
            definition = "An annoying delay between your action and what appears on the screen.",
            definitionNative = "Когда картинка на экране заметно запаздывает после нажатия кнопки.",
            example = "The lag was so bad that my shots landed two seconds late.",
            exampleNative = "Был такой сильный lag, что мои выстрелы попадали в цель с опозданием в две секунды.",
            pos = "noun", semanticGroup = "entertainment_gaming_play", fillInBlankExclusions = listOf(45906L, 45907L, 45908L, 45910L),
            fillInBlankDistractors = listOf("storyline", "soundtrack", "dialogue", "ending", "plot", "artwork", "voice acting", "tutorial", "cover art", "translation", "trailer", "storytelling", "costume", "narrator", "title song", "box art", "script"),
            quizConflicts = listOf(45910L)),

        WordEntity(id = 45910, setId = 459, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "ping", transliteration = "[pɪŋ]", translation = "пинг",
            definition = "A number in milliseconds that shows how fast your signal gets to the server and back.",
            definitionNative = "Число в миллисекундах, показывающее, как быстро сигнал доходит до сервера и обратно.",
            example = "With a ping of 300 milliseconds, online matches are almost unplayable.",
            exampleNative = "При ping в 300 миллисекунд в онлайн-матчах почти невозможно играть.",
            pos = "noun", semanticGroup = "entertainment_gaming_play", fillInBlankExclusions = listOf(45906L, 45907L, 45908L, 45909L),
            fillInBlankDistractors = listOf("score", "level", "rank", "budget", "price", "distance", "temperature", "weight", "password", "height", "discount", "bonus", "salary", "prize", "lifespan", "health bar", "username"),
            quizConflicts = listOf(45909L)),

        // ── entertainment_gaming_competitive (5) ──────────────────────────

        WordEntity(id = 45911, setId = 459, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "ranked", transliteration = "[ræŋkt]", translation = "рейтинговый",
            definition = "Played for points that move you up or down a public ladder.",
            definitionNative = "Такой, где победа или поражение меняет твоё место в общей таблице.",
            example = "In ranked matches, every win moves you up the ladder and every loss pulls you down.",
            exampleNative = "В ranked матчах каждая победа поднимает тебя в таблице, а каждое поражение опускает.",
            pos = "adjective", semanticGroup = "entertainment_gaming_competitive", fillInBlankExclusions = listOf(45915L),
            quizConflicts = listOf(45913L),
            fillInBlankDistractors = listOf("casual", "friendly", "practice", "unofficial", "training", "tutorial", "charity", "warm-up", "just-for-fun", "demo", "exhibition", "cancelled", "postponed", "abandoned", "imaginary")),

        WordEntity(id = 45912, setId = 459, languagePair = "en-ru", rarity = "RARE",
            original = "casual", transliteration = "[ˈkæʒuəl]", translation = "казуальный",
            definition = "Playing now and then just for fun, without chasing top results.",
            definitionNative = "Играющий время от времени ради удовольствия, без гонки за победами.",
            example = "She's a casual gamer who plays for half an hour a week just to relax.",
            exampleNative = "Она — casual игрок: играет полчаса в неделю, просто чтобы расслабиться.",
            pos = "adjective", semanticGroup = "entertainment_gaming_competitive", fillInBlankExclusions = listOf(45911L),
            fillInBlankDistractors = listOf("professional", "competitive", "full-time", "hardcore", "serious", "dedicated", "passionate", "devoted", "champion", "top-ranked", "legendary", "world-class", "fanatical", "paid", "sponsored", "tireless", "ruthless"),
            quizConflicts = listOf(45916L)),

        WordEntity(id = 45913, setId = 459, languagePair = "en-ru", rarity = "RARE",
            original = "PvP", transliteration = "[ˌpiː viː ˈpiː]", translation = "ПвП, бои между игроками",
            definition = "A mode where humans fight other humans rather than computer foes.",
            definitionNative = "Режим, где твои соперники — живые люди, а не компьютер.",
            example = "I'm tired of computer enemies, so let's try PvP and fight real people.",
            exampleNative = "Мне надоели компьютерные враги, так что давай попробуем PvP и сразимся с живыми людьми.",
            pos = "noun", semanticGroup = "entertainment_gaming_competitive", fillInBlankExclusions = listOf(45914L),
            fillInBlankDistractors = listOf("PvE", "DLC", "CGI", "GPS", "DIY", "HTML", "SMS", "HDMI", "USB", "CCTV", "JPEG", "DNA", "CPR", "VAT", "MP3", "PDF", "FM"),
            quizConflicts = listOf(45925L, 45901L, 45902L, 45911L)),

        WordEntity(id = 45914, setId = 459, languagePair = "en-ru", rarity = "RARE",
            original = "guild", transliteration = "[ɡɪld]", translation = "гильдия",
            definition = "A long-term group of players who join forces to share goals and rewards.",
            definitionNative = "Постоянная группа игроков, объединившихся ради общих целей и наград.",
            example = "Forty players joined our guild, and we raid the dragon's cave together every Friday.",
            exampleNative = "Сорок игроков вступили в нашу guild, и каждую пятницу мы вместе штурмуем пещеру дракона.",
            pos = "noun", semanticGroup = "entertainment_gaming_competitive", fillInBlankExclusions = listOf(45913L),
            fillInBlankDistractors = listOf("inventory", "tutorial", "leaderboard", "avatar", "controller", "soundtrack", "treasure", "loading screen", "headset", "storyline", "potion", "weapon", "spell", "trailer", "console", "high score", "costume"),
            quizConflicts = listOf(45903L)),

        WordEntity(id = 45915, setId = 459, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "OP", transliteration = "[ˌoʊ ˈpiː]", translation = "имбовый, слишком сильный",
            definition = "So powerful that fighting against it feels unfair.",
            definitionNative = "Настолько мощный, что бой против него кажется нечестным.",
            example = "The new rifle is so OP that one shot kills anyone instantly.",
            exampleNative = "Новая винтовка настолько OP, что один выстрел мгновенно убивает любого.",
            pos = "adjective", semanticGroup = "entertainment_gaming_competitive", fillInBlankExclusions = listOf(45911L, 45912L),
            quizConflicts = listOf(45924L),
            fillInBlankDistractors = listOf("AFK", "PvE", "CGI", "VIP", "DIY", "HD", "3D", "Gothic", "Victorian", "harmless", "useless", "outdated", "toothless", "fragile", "rusty", "blunt", "clumsy")),

        // ── entertainment_gaming_culture (5) ──────────────────────────────

        WordEntity(id = 45916, setId = 459, languagePair = "en-ru", rarity = "RARE",
            original = "noob", transliteration = "[nuːb]", translation = "нуб",
            definition = "A slang term for a newcomer who hasn't yet learned the basic moves.",
            definitionNative = "Сленговое слово для новичка, ещё не освоившего базовые приёмы игры.",
            example = "I'm still a total noob: I've only just learned how to jump.",
            exampleNative = "Я пока полный noob: только-только научился прыгать.",
            pos = "noun", semanticGroup = "entertainment_gaming_culture", fillInBlankExclusions = listOf(45919L, 45920L),
            fillInBlankDistractors = listOf("expert", "champion", "veteran", "legend", "genius", "hero", "winner", "professional", "villain", "boss", "master", "cheater", "bully", "hacker", "millionaire", "wizard", "celebrity"),
            quizConflicts = listOf(45912L)),

        WordEntity(id = 45917, setId = 459, languagePair = "en-ru", rarity = "RARE",
            original = "nerf", transliteration = "[nɜːrf]", translation = "ослабить",
            definition = "To weaken a hero or weapon in a patch so it stops dominating matches.",
            definitionNative = "Понизить силу героя или оружия патчем, чтобы они перестали доминировать.",
            example = "The wizard won every match, so the developers had to nerf him by halving his damage.",
            exampleNative = "Волшебник выигрывал каждый матч, и разработчикам пришлось nerf его, вдвое снизив урон.",
            pos = "verb", semanticGroup = "entertainment_gaming_culture", fillInBlankExclusions = listOf(45918L),
            fillInBlankDistractors = listOf("buff", "strengthen", "boost", "upgrade", "reward", "promote", "praise", "empower", "arm", "heal", "celebrate", "revive", "protect", "applaud", "advertise", "congratulate", "thank")),

        WordEntity(id = 45918, setId = 459, languagePair = "en-ru", rarity = "RARE",
            original = "buff", transliteration = "[bʌf]", translation = "усилить",
            definition = "To make a hero or weapon stronger in a patch so people start picking it.",
            definitionNative = "Повысить урон или здоровье героя патчем, чтобы его снова начали выбирать.",
            example = "Nobody picks the healer, so the developers will buff her by doubling her health.",
            exampleNative = "Целительницу никто не выбирает, поэтому разработчики собираются buff её, вдвое увеличив здоровье.",
            pos = "verb", semanticGroup = "entertainment_gaming_culture", fillInBlankExclusions = listOf(45917L),
            fillInBlankDistractors = listOf("nerf", "weaken", "delete", "remove", "ban", "shrink", "hide", "cancel", "ignore", "criticise", "forget", "insult", "erase", "block", "exclude", "downgrade", "silence")),

        WordEntity(id = 45919, setId = 459, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "easter egg", transliteration = "[ˈiːstər ɛɡ]", translation = "пасхалка",
            definition = "A secret joke or hidden reference quietly tucked inside a game for sharp-eyed fans.",
            definitionNative = "Секретная шутка или скрытая отсылка, незаметно спрятанная в игре для внимательных игроков.",
            example = "The secret room with the developers' photos is a famous easter egg.",
            exampleNative = "Секретная комната с фотографиями разработчиков — знаменитый easter egg.",
            pos = "noun", semanticGroup = "entertainment_gaming_culture",
            fillInBlankDistractors = listOf("boss fight", "loading screen", "power-up", "high score", "final boss", "weapon", "character", "soundtrack", "sequel", "trailer", "controller", "tutorial", "health bar", "save file", "username", "opponent", "tournament")),

        WordEntity(id = 45920, setId = 459, languagePair = "en-ru", rarity = "RARE",
            original = "Let's Play", transliteration = "[lɛts pleɪ]", translation = "летсплей",
            definition = "A recorded video of someone going from level to level while talking about it.",
            definitionNative = "Видео, где автор проходит уровень за уровнем и вслух комментирует происходящее.",
            example = "In his Let's Play, he finishes the whole horror game and jokes about every monster.",
            exampleNative = "В своём Let's Play он проходит весь хоррор до конца и шутит про каждого монстра.",
            pos = "noun", semanticGroup = "entertainment_gaming_culture", fillInBlankExclusions = listOf(45916L, 45919L),
            quizConflicts = listOf(45907L),
            fillInBlankDistractors = listOf("DLC", "NPC", "HUD", "GPU", "CPU", "FAQ", "CV", "PhD", "Christmas card", "ID card", "SMS", "PDF", "X-ray", "IQ test", "DNA test")),

        // ── entertainment_gaming_economy (5) ──────────────────────────────

        WordEntity(id = 45921, setId = 459, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "DLC", transliteration = "[ˌdiː ɛl ˈsiː]", translation = "загружаемое дополнение",
            definition = "An add-on with new missions, maps or items for an existing game.",
            definitionNative = "Новые миссии, карты или предметы, которые скачивают к уже вышедшей игре.",
            example = "The main story is over, but the new DLC adds three more missions.",
            exampleNative = "Основной сюжет закончен, но новое DLC добавляет ещё три миссии.",
            pos = "noun", semanticGroup = "entertainment_gaming_economy", fillInBlankExclusions = listOf(45922L, 45923L, 45925L),
            quizConflicts = listOf(45905L, 45923L, 45908L),
            fillInBlankDistractors = listOf("GPU", "CPU", "USB", "PDF", "GPS", "VPN", "HUD", "LED", "PIN", "ATM", "SMS", "URL", "HDMI", "RAM", "CCTV")),

        WordEntity(id = 45922, setId = 459, languagePair = "en-ru", rarity = "RARE",
            original = "gacha", transliteration = "[ˈɡɑːʧə]", translation = "гача",
            definition = "A system where you spend money on a random draw for heroes or items.",
            definitionNative = "Система, в которой за деньги получают случайного героя или предмет.",
            example = "In a gacha game, you spend coins on a spin and hope for a rare hero.",
            exampleNative = "В gacha игре тратишь монеты на прокрутку и надеешься на редкого героя.",
            pos = "noun", semanticGroup = "entertainment_gaming_economy", fillInBlankExclusions = listOf(45921L, 45923L, 45925L),
            quizConflicts = listOf(45905L, 45923L, 45924L),
            fillInBlankDistractors = listOf("chess", "racing", "football", "trivia", "platform", "cooking", "farming", "golf", "tennis", "quiz", "snake", "word", "dancing", "basketball", "memory")),

        WordEntity(id = 45923, setId = 459, languagePair = "en-ru", rarity = "RARE",
            original = "loot box", transliteration = "[luːt bɒks]", translation = "лутбокс",
            definition = "A sealed in-game crate that drops random items when you pay or earn it.",
            definitionNative = "Запечатанный игровой ящик, выдающий случайные предметы за плату или активность.",
            example = "Players pay for a loot box without knowing which random item is inside.",
            exampleNative = "Игроки платят за loot box, не зная, какой случайный предмет внутри.",
            pos = "noun", semanticGroup = "entertainment_gaming_economy", fillInBlankExclusions = listOf(45921L, 45922L, 45925L),
            fillInBlankDistractors = listOf("headset", "controller", "keyboard", "subscription", "soundtrack", "monitor", "gaming chair", "laptop", "webcam", "mouse mat", "microphone", "console", "strategy guide", "poster", "tournament ticket", "sequel", "memory card"),
            quizConflicts = listOf(45921L, 45922L, 45924L, 45908L)),

        WordEntity(id = 45924, setId = 459, languagePair = "en-ru", rarity = "RARE",
            original = "pay-to-win", transliteration = "[ˌpeɪ tə ˈwɪn]", translation = "пэй-ту-вин, «плати и побеждай»",
            definition = "Giving an unfair edge to anyone who spends real money.",
            definitionNative = "Такой, где нечестное преимущество получают те, кто тратит настоящие деньги.",
            example = "The game is pay-to-win: rich players simply buy the strongest weapons.",
            exampleNative = "Эта игра pay-to-win: богатые игроки просто покупают самое сильное оружие.",
            pos = "adjective", semanticGroup = "entertainment_gaming_economy",
            fillInBlankDistractors = listOf("fair", "well-balanced", "skill-based", "single-player", "text-based", "educational", "peaceful", "family-friendly", "unreleased", "luck-based", "story-driven", "non-profit", "weapon-free", "wordless", "black-and-white", "relaxing", "cooperative"),
            quizConflicts = listOf(45905L, 45922L, 45923L, 45915L)),

        WordEntity(id = 45925, setId = 459, languagePair = "en-ru", rarity = "RARE",
            original = "crossplay", transliteration = "[ˈkrɒsˌpleɪ]", translation = "кроссплей",
            definition = "A feature that lets people on different platforms share the same online match.",
            definitionNative = "Возможность, позволяющая людям с разных платформ играть в одном онлайн-матче.",
            example = "Thanks to crossplay, console owners can team up with friends on PCs.",
            exampleNative = "Благодаря crossplay владельцы приставок могут играть в одной команде с друзьями на компьютерах.",
            pos = "noun", semanticGroup = "entertainment_gaming_economy", fillInBlankExclusions = listOf(45921L, 45922L, 45923L),
            fillInBlankDistractors = listOf("autosave", "motion control", "autopilot", "background music", "slow motion", "parental control", "autofocus", "spellcheck", "dark mode", "night vision", "vibration", "facial recognition", "motion capture", "voice acting", "fast travel", "colour correction", "autocorrect"),
            quizConflicts = listOf(45913L)),
    )
}
