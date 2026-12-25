package com.example.kartonki.data

import com.example.kartonki.data.db.entity.WordEntity
import com.example.kartonki.data.db.entity.WordSetEntity

/**
 * English vocabulary — Повседневная жизнь (level 3, углублённый).
 *
 * Set 327: «Повседневная жизнь: углублённый» — B2-лексика быта:
 * бытовые глаголы с эмоциональным оттенком, тонкие описания состояний,
 * носительские concept'ы и разговорные дескрипторы.
 *
 * Распределение редкости: 7 UNCOMMON + 18 RARE — два смежных уровня шкалы (B1→B2).
 *
 * Дополняет уже существующие сеты темы «Повседневная жизнь»:
 *   - Set 25  (WordDataEnglish.kt)         — L2 UNCOMMON (привычки, расписание).
 *   - Set 256 (WordDataEnglishBatch5.kt)   — L2 COMMON/UNCOMMON (распорядок дня).
 *   - Set 265 (WordDataEnglishBatch8.kt)   — L1 COMMON/UNCOMMON (месяцы, сезоны, погода).
 *
 * Слова setId=327 не пересекаются ни с одним из этих наборов (проверено grep).
 *
 * SemanticGroups (5 × 5):
 *   everyday_actions       — linger, dawdle, fidget, slouch, fumble
 *   everyday_emotions      — grumpy, nostalgic, restless, sheepish, smug
 *   everyday_descriptions  — tedious, dreary, mundane, sluggish, cosy
 *   everyday_concepts      — leftover, knack, hassle, quirk, hunch
 *   everyday_movement      — mingle, hover, browse, stroll, tinker
 *
 * Word IDs: 32701..32725 (setId × 100 + position).
 */
object WordDataEnglishEverydayL3 {

    val sets: List<WordSetEntity> = listOf(
        WordSetEntity(
            id = 327, name = "Повседневная жизнь",
            description = "Повадки и настроение: сутулиться, ёрзать, ворчать, прогуливаться; мелкие заботы и причуды",
            languagePair = "en-ru",
            topic = "Повседневная жизнь", level = 3),
    )

    val words: List<WordEntity> = listOf(

        // ── everyday_actions (5) ─────────────────────────────────────────

        WordEntity(id = 32701, setId = 327, languagePair = "en-ru", rarity = "RARE",
            original = "linger", transliteration = "[ˈlɪŋgər]", translation = "задерживаться, медлить",
            definition = "To stay somewhere longer than you need to because you don't want to leave.",
            definitionNative = "Не спешить уходить, потому что тут хорошо или жаль расставаться.",
            example = "On Sundays nobody rushes, and we linger over breakfast until noon.",
            exampleNative = "По воскресеньям никто не спешит, и мы linger за завтраком до полудня.",
            pos = "verb", semanticGroup = "daily_idling",
            quizConflicts = listOf(32705L, 32706L, 32707L, 32708L),
            fillInBlankDistractors = listOf("hurry", "sprint", "faint", "panic", "gallop", "vanish", "flee", "drown", "sneeze", "commute", "hibernate", "kneel", "parachute", "evaporate", "depart")),

        WordEntity(id = 32702, setId = 327, languagePair = "en-ru", rarity = "RARE",
            original = "fidget", transliteration = "[ˈfɪʤɪt]", translation = "ёрзать, вертеться",
            definition = "To keep making small movements because you are bored or nervous.",
            definitionNative = "Не сидеть спокойно: дёргать ногой, крутить что-то в руках.",
            example = "Small children often fidget in their seats because they can't sit still.",
            exampleNative = "Маленькие дети часто fidget на своих местах, потому что не могут сидеть спокойно.",
            pos = "verb", semanticGroup = "daily_posture",
            quizConflicts = listOf(32703L, 32704L, 32706L, 32708L),
            fillInBlankDistractors = listOf("freeze", "relax", "rest", "doze", "pose", "meditate", "concentrate", "snore", "nap", "snooze", "hibernate", "melt", "listen", "faint", "dream")),

        WordEntity(id = 32703, setId = 327, languagePair = "en-ru", rarity = "RARE",
            original = "slouch", transliteration = "[slaʊʧ]", translation = "сутулиться, горбиться",
            definition = "To stand or sit with rounded shoulders and a curved back.",
            definitionNative = "Сидеть или стоять, не держа спину: плечи вперёд, голова вниз.",
            example = "Sit up straight! If you slouch like that, your back will start to hurt.",
            exampleNative = "Сядь прямо! Если будешь так slouch, у тебя заболит спина.",
            pos = "verb", semanticGroup = "daily_posture",
            quizConflicts = listOf(32702L, 32708L),
            fillInBlankDistractors = listOf("wink", "blink", "smile", "whisper", "giggle", "mumble", "whistle", "clap", "sing", "frown", "stare", "hum", "applaud", "grin", "yawn")),

        WordEntity(id = 32704, setId = 327, languagePair = "en-ru", rarity = "RARE",
            original = "fumble", transliteration = "[ˈfʌmbəl]", translation = "шарить, неловко возиться",
            definition = "To use your hands in a clumsy way while trying to do or find something.",
            definitionNative = "Неуклюже искать что-то на ощупь или никак не справиться с пуговицей.",
            example = "With frozen fingers, I had to fumble in my pocket for the keys.",
            exampleNative = "Замёрзшими пальцами мне пришлось fumble в кармане в поисках ключей.",
            pos = "verb", semanticGroup = "daily_posture",
            quizConflicts = listOf(32702L),
            fillInBlankDistractors = listOf("kneel", "limp", "shiver", "blink", "wander", "hop", "whistle", "yawn", "sneeze", "shout", "bargain", "apologize", "doze", "giggle", "march")),

        WordEntity(id = 32705, setId = 327, languagePair = "en-ru", rarity = "RARE",
            original = "mingle", transliteration = "[ˈmɪŋgəl]", translation = "общаться (на вечеринке)",
            definition = "To move around at a party and chat a little with many people.",
            definitionNative = "Переходить от одного гостя к другому и с каждым немного болтать.",
            example = "Don't stand alone in the corner. Go and mingle with the other guests!",
            exampleNative = "Не стой один в углу. Иди и mingle с другими гостями!",
            pos = "verb", semanticGroup = "daily_company",
            quizConflicts = listOf(32701L, 32708L, 32725L),
            fillInBlankDistractors = listOf("quarrel", "clash", "wrestle", "collide", "interfere", "struggle", "cope", "tamper", "coincide", "haggle", "elope", "overlap", "bargain", "disagree", "comply")),

        // ── everyday_emotions (5) ────────────────────────────────────────

        WordEntity(id = 32706, setId = 327, languagePair = "en-ru", rarity = "RARE",
            original = "hover", transliteration = "[ˈhʌvər]", translation = "стоять над душой, топтаться рядом",
            definition = "To stay too close to someone and watch them in an annoying or worried way.",
            definitionNative = "Не отходить от человека ни на шаг и следить, что он делает.",
            example = "Don't hover over me and watch my every move while I cook.",
            exampleNative = "Не надо hover и следить за каждым моим движением, пока я готовлю.",
            pos = "verb", semanticGroup = "daily_idling",
            fillInBlankDistractors = listOf("snore", "doze", "sprint", "gallop", "faint", "hurry", "vanish", "retire", "hibernate", "disappear", "drown", "commute", "nap", "yawn", "emigrate"),
            quizConflicts = listOf(32701L, 32702L, 32708L, 32721L)),

        WordEntity(id = 32707, setId = 327, languagePair = "en-ru", rarity = "RARE",
            original = "stroll", transliteration = "[stroʊl]", translation = "прогуливаться",
            definition = "To walk slowly and calmly for pleasure, not in a hurry.",
            definitionNative = "Идти медленно и спокойно ради удовольствия, наслаждаясь дорогой.",
            example = "After dinner they stroll arm in arm through the park, in no hurry.",
            exampleNative = "После ужина они stroll под руку по парку, никуда не торопясь.",
            pos = "verb", semanticGroup = "daily_idling",
            quizConflicts = listOf(32701L, 32708L),
            fillInBlankDistractors = listOf("sprint", "race", "gallop", "dive", "drown", "snore", "tumble", "ski", "dash", "rush", "crawl", "cycle", "sneeze", "parachute", "swim")),

        WordEntity(id = 32708, setId = 327, languagePair = "en-ru", rarity = "RARE",
            original = "loiter", transliteration = "[ˈlɔɪtər]", translation = "слоняться без дела",
            definition = "To stand around in a public place for no clear reason.",
            definitionNative = "Торчать у магазина или подъезда просто так, не зная, чем заняться.",
            example = "Store owners hate it when teens loiter by the door and buy nothing.",
            exampleNative = "Владельцы магазинов терпеть не могут, когда подростки loiter у входа и ничего не покупают.",
            pos = "verb", semanticGroup = "daily_idling",
            quizConflicts = listOf(32701L, 32702L, 32703L, 32705L, 32706L, 32707L),
            fillInBlankDistractors = listOf("commute", "drown", "gallop", "emigrate", "retire", "invest", "graduate", "evaporate", "resign", "vote", "hibernate", "migrate", "harvest", "erupt", "skydive")),

        WordEntity(id = 32709, setId = 327, languagePair = "en-ru", rarity = "RARE",
            original = "grumpy", transliteration = "[ˈgrʌmpi]", translation = "ворчливый, угрюмый",
            definition = "In a bad mood and easily annoyed, often for no real reason.",
            definitionNative = "В дурном настроении: на всех сердится и огрызается по пустякам.",
            example = "Grandpa is grumpy in the morning and snaps at everyone until he's had coffee.",
            exampleNative = "Дедушка по утрам grumpy и огрызается на всех, пока не выпьет кофе.",
            pos = "adjective", semanticGroup = "daily_moods",
            fillInBlankDistractors = listOf("cheerful", "friendly", "patient", "gentle", "calm", "affectionate", "amused", "polite", "generous", "delighted", "charming", "grateful", "sociable", "playful", "courteous"),
            quizConflicts = listOf(32710L, 32711L, 32713L, 32715L, 32716L, 32721L)),

        WordEntity(id = 32710, setId = 327, languagePair = "en-ru", rarity = "RARE",
            original = "nostalgic", transliteration = "[nɔˈstælʤɪk]", translation = "ностальгический",
            definition = "Full of soft, sad feelings about happy times in the past.",
            definitionNative = "Полный светлой грусти по былым временам, которых уже не вернуть.",
            example = "Songs of my youth put me in a nostalgic mood: I miss those days.",
            exampleNative = "Песни моей юности настраивают меня на nostalgic лад: я скучаю по тем дням.",
            pos = "adjective", semanticGroup = "daily_moods",
            quizConflicts = listOf(32709L, 32713L, 32715L),
            fillInBlankDistractors = listOf("competitive", "hostile", "greedy", "punctual", "hungry", "scientific", "political", "businesslike", "suspicious", "practical", "nervous", "ruthless", "panicky", "furious", "thrifty")),

        // ── everyday_descriptions (5) ────────────────────────────────────

        WordEntity(id = 32711, setId = 327, languagePair = "en-ru", rarity = "RARE",
            original = "smug", transliteration = "[smʌg]", translation = "самодовольный",
            definition = "Too pleased with yourself in a way that annoys other people.",
            definitionNative = "Так гордится своими успехами, что это раздражает окружающих.",
            example = "She looked smug after winning the bet, as if saying: I told you so.",
            exampleNative = "Выиграв спор, она выглядела smug, словно хотела сказать: я же говорила.",
            pos = "adjective", semanticGroup = "daily_moods",
            quizConflicts = listOf(32709L),
            fillInBlankDistractors = listOf("modest", "humble", "ashamed", "shy", "guilty", "embarrassed", "apologetic", "frightened", "lonely", "homesick", "miserable", "nervous", "sympathetic", "heartbroken", "disappointed")),

        WordEntity(id = 32712, setId = 327, languagePair = "en-ru", rarity = "RARE",
            original = "tedious", transliteration = "[ˈtidiəs]", translation = "нудный, утомительный",
            definition = "Boring and slow because it goes on too long without any change.",
            definitionNative = "Скучный и тягучий: тянется слишком долго, и всё одно и то же.",
            example = "Copying hundreds of names by hand is slow, tedious work.",
            exampleNative = "Переписывать сотни имён от руки — медленная и tedious работа.",
            pos = "adjective", semanticGroup = "daily_dullness",
            fillInBlankDistractors = listOf("thrilling", "exciting", "entertaining", "amusing", "lively", "effortless", "hilarious", "glamorous", "instant", "breathtaking", "adventurous", "suspenseful", "spontaneous", "magical", "romantic"),
            quizConflicts = listOf(32713L, 32714L, 32715L, 32718L)),

        WordEntity(id = 32713, setId = 327, languagePair = "en-ru", rarity = "RARE",
            original = "dreary", transliteration = "[ˈdrɪri]", translation = "унылый, безрадостный",
            definition = "Dull, gray and a little sad, like a rainy day with no sunlight.",
            definitionNative = "Серый, тоскливый и немного печальный, как день, когда льёт с утра.",
            example = "It was a dreary November day, with gray skies and endless drizzle.",
            exampleNative = "Стоял dreary ноябрьский день с серым небом и бесконечной моросью.",
            pos = "adjective", semanticGroup = "daily_dullness",
            quizConflicts = listOf(32709L, 32710L, 32712L, 32714L, 32715L),
            fillInBlankDistractors = listOf("sunny", "bright", "cheerful", "glorious", "cloudless", "dry", "joyful", "dazzling", "blazing", "sweltering", "colorful", "scorching", "sparkling", "starry", "radiant")),

        WordEntity(id = 32714, setId = 327, languagePair = "en-ru", rarity = "RARE",
            original = "mundane", transliteration = "[mənˈdeɪn]", translation = "будничный, прозаичный",
            definition = "Ordinary and not interesting, like the small things you do every day.",
            definitionNative = "Самый обыкновенный, в котором нет ничего интересного или особенного.",
            example = "Tell me everything, even mundane details like what you had for lunch.",
            exampleNative = "Расскажи мне всё, даже mundane подробности вроде того, что было на обед.",
            pos = "adjective", semanticGroup = "daily_dullness",
            quizConflicts = listOf(32712L, 32713L),
            fillInBlankDistractors = listOf("extraordinary", "thrilling", "exotic", "glamorous", "spectacular", "heroic", "magical", "luxurious", "miraculous", "dangerous", "supernatural", "historic", "scandalous", "forbidden", "tragic")),

        WordEntity(id = 32715, setId = 327, languagePair = "en-ru", rarity = "RARE",
            original = "sluggish", transliteration = "[ˈslʌgɪʃ]", translation = "вялый, заторможенный",
            definition = "Moving or thinking slowly, without the usual energy.",
            definitionNative = "Еле двигается и туго соображает, будто не выспался или переел.",
            example = "After that huge lunch, I felt too sluggish to go for a run.",
            exampleNative = "После такого огромного обеда я был слишком sluggish, чтобы идти на пробежку.",
            pos = "adjective", semanticGroup = "daily_moods",
            quizConflicts = listOf(32709L, 32710L, 32712L, 32713L, 32722L),
            fillInBlankDistractors = listOf("energetic", "lively", "alert", "refreshed", "nimble", "active", "eager", "athletic", "enthusiastic", "speedy", "motivated", "youthful", "agile", "healthy", "swift")),

        // ── everyday_concepts (5) ────────────────────────────────────────

        WordEntity(id = 32716, setId = 327, languagePair = "en-ru", rarity = "EPIC",
            original = "sheepish", transliteration = "[ˈʃipɪʃ]", translation = "сконфуженный, смущённый",
            definition = "Looking embarrassed because you have done something silly or wrong.",
            definitionNative = "С виноватым и неловким видом: сделал глупость и сам это понимает.",
            example = "He turned red and looked sheepish after calling his teacher Mom by mistake.",
            exampleNative = "Он покраснел и выглядел sheepish, когда по ошибке назвал учительницу мамой.",
            pos = "adjective", semanticGroup = "daily_moods",
            quizConflicts = listOf(32709L, 32722L),
            fillInBlankDistractors = listOf("triumphant", "carefree", "indifferent", "majestic", "fearless", "smug", "elated", "vindictive", "ruthless", "haughty", "jubilant", "serene", "nonchalant", "menacing", "glamorous")),

        WordEntity(id = 32717, setId = 327, languagePair = "en-ru", rarity = "RARE",
            original = "knack", transliteration = "[næk]", translation = "особое умение, сноровка",
            definition = "A natural talent for doing something well without much training.",
            definitionNative = "Природный талант делать что-то легко и ловко, без долгой учёбы.",
            example = "She has a knack for fixing things and never needs the instructions.",
            exampleNative = "У неё knack чинить вещи, и инструкция ей никогда не нужна.",
            pos = "noun", semanticGroup = "daily_traits",
            quizConflicts = listOf(32719L),
            fillInBlankDistractors = listOf("grudge", "nickname", "blunder", "receipt", "passport", "diagnosis", "rumor", "feud", "bruise", "ticket", "whim", "hunch", "funeral", "rash", "mustache")),

        WordEntity(id = 32718, setId = 327, languagePair = "en-ru", rarity = "RARE",
            original = "hassle", transliteration = "[ˈhæsəl]", translation = "морока, хлопоты",
            definition = "Something annoying that takes too much time and effort.",
            definitionNative = "Вроде бы простое дело, а сил и нервов отнимает уйму.",
            example = "Changing all my passwords was such a hassle that I gave up halfway.",
            exampleNative = "Менять все пароли оказалось такой hassle, что я бросил на полпути.",
            pos = "noun", semanticGroup = "daily_troubles",
            fillInBlankDistractors = listOf("delight", "treat", "pleasure", "relief", "comfort", "breeze", "joy", "bargain", "compliment", "thrill", "luxury", "privilege", "blessing", "triumph", "miracle"),
            quizConflicts = listOf(32712L, 32721L, 32723L, 32724L)),

        WordEntity(id = 32719, setId = 327, languagePair = "en-ru", rarity = "RARE",
            original = "quirk", transliteration = "[kwɜrk]", translation = "причуда, странность",
            definition = "An odd little habit or feature that makes someone different from others.",
            definitionNative = "Забавная привычка или чёрточка, которой человек отличается от других.",
            example = "My aunt has one funny quirk: she always puts salt in her coffee.",
            exampleNative = "У моей тёти есть одна забавная quirk: она всегда кладёт соль в кофе.",
            pos = "noun", semanticGroup = "daily_traits",
            quizConflicts = listOf(32717L, 32724L),
            fillInBlankDistractors = listOf("nickname", "laugh", "mustache", "accent", "hunch", "hat", "photo", "cartoon", "costume", "rumor", "mask", "wig", "tattoo", "poster", "riddle")),

        WordEntity(id = 32720, setId = 327, languagePair = "en-ru", rarity = "RARE",
            original = "hunch", transliteration = "[hʌnʧ]", translation = "предчувствие, догадка",
            definition = "A feeling that something is true even though you have no proof.",
            definitionNative = "Внутренний голос подсказывает: всё именно так, хотя доказательств нет.",
            example = "I can't prove it, but I have a hunch that he is lying.",
            exampleNative = "Я не могу это доказать, но у меня hunch, что он лжёт.",
            pos = "noun", semanticGroup = "daily_traits",
            fillInBlankDistractors = listOf("quirk", "knack", "talent", "habit", "hobby", "tradition", "receipt", "diploma", "recipe", "nickname", "contract", "license", "prescription", "headache", "passport")),

        // ── everyday_movement (5) ────────────────────────────────────────

        WordEntity(id = 32721, setId = 327, languagePair = "en-ru", rarity = "EPIC",
            original = "nag", transliteration = "[næg]", translation = "пилить (придирками), донимать",
            definition = "To keep complaining to someone about the same thing again and again.",
            definitionNative = "Изо дня в день твердить одно и то же: почему не сделал, когда сделаешь.",
            example = "My parents nag me every single day about my messy room.",
            exampleNative = "Родители каждый божий день nag меня из-за неубранной комнаты.",
            pos = "verb", semanticGroup = "daily_company",
            fillInBlankDistractors = listOf("commend", "emulate", "impersonate", "exonerate", "idolize", "serenade", "evade", "extradite", "acquit", "venerate", "congratulate", "flatter", "evacuate", "applaud", "inherit"),
            quizConflicts = listOf(32706L, 32709L, 32718L)),

        WordEntity(id = 32722, setId = 327, languagePair = "en-ru", rarity = "RARE",
            original = "absent-minded", transliteration = "[ˌæbsəntˈmaɪndəd]", translation = "рассеянный",
            definition = "Often forgetting things because you are busy with other thoughts.",
            definitionNative = "О том, кто вечно витает в облаках и забывает, куда что положил.",
            example = "He's so absent-minded that he put his phone in the fridge again.",
            exampleNative = "Он такой absent-minded, что опять положил телефон в холодильник.",
            pos = "adjective", semanticGroup = "daily_traits",
            quizConflicts = listOf(32715L, 32716L),
            fillInBlankDistractors = listOf("organized", "punctual", "attentive", "careful", "athletic", "musical", "polite", "wealthy", "observant", "graceful", "tidy", "precise", "alert", "handsome", "efficient")),

        WordEntity(id = 32723, setId = 327, languagePair = "en-ru", rarity = "RARE",
            original = "clutter", transliteration = "[ˈklʌtər]", translation = "беспорядок, нагромождение вещей",
            definition = "Too many things lying around, so a place looks messy and crowded.",
            definitionNative = "Всё раскидано и навалено так, что не повернуться и ничего не найти.",
            example = "With so much clutter in the garage, there's no room for the car.",
            exampleNative = "Из-за такого clutter в гараже для машины нет места.",
            pos = "noun", semanticGroup = "daily_troubles",
            quizConflicts = listOf(32718L),
            fillInBlankDistractors = listOf("silence", "space", "sunshine", "fresh air", "order", "tidiness", "advice", "laughter", "daylight", "darkness", "music", "humidity", "noise", "electricity", "gossip")),

        WordEntity(id = 32724, setId = 327, languagePair = "en-ru", rarity = "EPIC",
            original = "mishap", transliteration = "[ˈmɪsˌhæp]", translation = "досадное происшествие, неприятность",
            definition = "A small accident or piece of bad luck that does no serious harm.",
            definitionNative = "Что-то пошло не так: обидно, но никто всерьёз не пострадал.",
            example = "Apart from one small mishap with the cake, the wedding went perfectly.",
            exampleNative = "Если не считать одного маленького mishap с тортом, свадьба прошла идеально.",
            pos = "noun", semanticGroup = "daily_troubles",
            quizConflicts = listOf(32718L, 32719L),
            fillInBlankDistractors = listOf("accolade", "milestone", "heirloom", "epiphany", "sanctuary", "expedition", "masterpiece", "paragon", "edifice", "treatise", "talisman", "bastion", "decree", "triumph", "monument")),

        WordEntity(id = 32725, setId = 327, languagePair = "en-ru", rarity = "RARE",
            original = "small talk", transliteration = "[ˈsmɔl ˌtɔk]", translation = "светская беседа, разговор ни о чём",
            definition = "Polite, light conversation about unimportant things.",
            definitionNative = "Вежливая болтовня о погоде и прочих пустяках с малознакомыми людьми.",
            example = "We made small talk about the weather while waiting for the elevator.",
            exampleNative = "Мы вели small talk о погоде, пока ждали лифт.",
            pos = "noun", semanticGroup = "daily_company",
            quizConflicts = listOf(32705L),
            fillInBlankDistractors = listOf("furniture", "jewelry", "soup", "money", "progress", "breakfast", "pottery", "bread", "coffee", "lemonade", "jam", "history", "cheese", "orange juice", "ice cream")),
    )
}
