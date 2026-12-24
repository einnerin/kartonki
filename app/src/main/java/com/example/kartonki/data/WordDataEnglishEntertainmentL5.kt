package com.example.kartonki.data

import com.example.kartonki.data.db.entity.WordEntity
import com.example.kartonki.data.db.entity.WordSetEntity

/**
 * English vocabulary — Развлечения и досуг (level 5, носитель языка).
 *
 * Set 359: «Развлечения и досуг» — носитель языка (L5, EPIC+LEGENDARY):
 *          теория экранных искусств, кинокритика, философия искусства,
 *          экономика индустрии, продвинутые жанры.
 *
 * Слова не пересекаются с L1/L2/L3 (351-353): другая лексика, нет однокоренных.
 * Дубли с темой «Культура и искусство» (auteur 24521, diegetic 24524, leitmotif 8016,
 * aesthetic 6008, blockbuster 20622, anthology 22401, critic 2317), темой «Наука»
 * (peer review 7417), темой «Лингвистика» (catharsis 7708) — допустимы как
 * межтематические совпадения; в данном сете используются как многословные термины
 * («auteur theory», «blockbuster economics», «peer review», «anthology series»),
 * либо как самостоятельные термины индустрии.
 *
 * Распределение редкости: 13 EPIC + 12 LEGENDARY (2 смежных уровня).
 *
 * SemanticGroups (5 × 5):
 *   entertainment_theory          — auteur theory, mise-en-scène, diegetic sound,
 *                                   fourth wall, leitmotif
 *   entertainment_criticism       — film critic, peer review, longform essay,
 *                                   retrospective analysis, semiotic reading
 *   entertainment_philosophy      — aesthetic experience, suspension of disbelief,
 *                                   catharsis, sublime, gesamtkunstwerk
 *   entertainment_industry_econ   — box office return, residual payment,
 *                                   ancillary revenue, syndication deal,
 *                                   blockbuster economics
 *   entertainment_advanced_genre  — magical realism, surrealism, slipstream,
 *                                   anthology series, dieselpunk
 *
 * Все 25 слов помечены isFillInBlankSafe=false: это специализированные многословные
 * термины из теории/индустрии, для которых FILL_IN_BLANK выдаёт generic-контекст
 * (любой из соседей по semanticGroup правдоподобен). Квиз использует TRANSLATION/
 * DEFINITION-форматы, где близкие дистракторы по делу.
 *
 * Word IDs: setId × 100 + position (35901..35925).
 */
object WordDataEnglishEntertainmentL5 {

    val sets: List<WordSetEntity> = listOf(
        WordSetEntity(
            id = 359, languagePair = "en-ru", orderIndex = 359,
            name = "Развлечения и досуг",
            description = "Уровень носителя: теория и критика искусства, экономика индустрии",
            topic = "Развлечения и досуг", level = 5,
        ),
    )

    val words: List<WordEntity> = listOf(

        // ╔══════════════════════════════════════════════════════════════════╗
        // ║ Set 359 — Развлечения и досуг: носитель языка (L5, EPIC+LEG)     ║
        // ╚══════════════════════════════════════════════════════════════════╝

        // ── entertainment_theory (5) ──────────────────────────────────────

        WordEntity(
            id = 35901, setId = 359, languagePair = "en-ru", rarity = "EPIC",
            original = "auteur theory", transliteration = "[oʊˈtɜːr ˈθɪri]",
            translation = "теория авторского кино",
            definition = "The view that a director shapes a film like a writer shapes a book.",
            definitionNative = "Взгляд, по которому режиссёр — такой же полноправный создатель фильма, как писатель — создатель книги.",
            example = "According to auteur theory, the director is the true creator of a film.",
            exampleNative = "Согласно auteur theory, настоящий создатель фильма — режиссёр.",
            pos = "noun", semanticGroup = "entertainment_theory",
         fillInBlankExclusions = listOf(35902L, 35903L, 35904L, 35905L),
            fillInBlankDistractors = listOf("colour theory", "music theory", "game theory", "chaos theory", "attachment theory", "evolutionary theory", "probability theory", "number theory", "quantum theory", "string theory", "set theory", "cell theory", "Greek mythology", "classical physics", "contract law", "modern medicine"),
            quizConflicts = listOf(35906L, 35902L)),

        WordEntity(
            id = 35902, setId = 359, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "mise-en-scène", transliteration = "[ˌmiːzɒ̃ˈsɛn]",
            translation = "мизансцена",
            definition = "Everything visible in a single shot — set, light, costume and blocking.",
            definitionNative = "Всё, что видно в одном кадре, — декорации, свет, костюмы и расположение актёров.",
            example = "Costumes, lighting and furniture all belong to the film's mise-en-scène.",
            exampleNative = "Костюмы, освещение и мебель — всё это относится к mise-en-scène фильма.",
            pos = "noun", semanticGroup = "entertainment_theory",
         fillInBlankExclusions = listOf(35901L, 35903L, 35904L, 35905L),
            fillInBlankDistractors = listOf("soundtrack", "dialogue", "plot", "script", "screenplay", "leitmotif", "voice-over", "narration", "prologue", "ending", "sequel", "title", "subtitles", "running time", "audience", "reviews"),
            quizConflicts = listOf(35915L, 35901L)),

        WordEntity(
            id = 35903, setId = 359, languagePair = "en-ru", rarity = "EPIC",
            original = "diegetic sound", transliteration = "[ˌdaɪəˈʤɛtɪk saʊnd]",
            translation = "диегетический звук",
            definition = "Audio whose source belongs to the world the characters live inside.",
            definitionNative = "Всё, что слышат сами герои фильма, — их речь, шаги, радио в комнате.",
            example = "The song on the character's car radio is diegetic sound, because she can hear it too.",
            exampleNative = "Песня по радио в машине героини — это diegetic sound, ведь она тоже её слышит.",
            pos = "noun", semanticGroup = "entertainment_theory",
         fillInBlankExclusions = listOf(35901L, 35902L, 35904L, 35905L),
            fillInBlankDistractors = listOf("voice-over narration", "camera movement", "slow motion", "film editing", "set design", "costume design", "colour grading", "natural lighting", "stage lighting", "visual imagery", "foreign dubbing", "method acting", "dramatic irony", "character development", "silent comedy", "stop motion"),
            quizConflicts = listOf(35905L)),

        WordEntity(
            id = 35904, setId = 359, languagePair = "en-ru", rarity = "EPIC",
            original = "fourth wall", transliteration = "[fɔːrθ wɔːl]",
            translation = "четвёртая стена",
            definition = "An imagined screen that keeps actors from talking to the audience.",
            definitionNative = "Воображаемая преграда, мешающая актёрам обращаться к залу напрямую.",
            example = "The actor broke the fourth wall by turning to the audience and asking them a question.",
            exampleNative = "Актёр сломал fourth wall, повернувшись к зрителям и задав им вопрос.",
            pos = "noun", semanticGroup = "entertainment_theory",
         fillInBlankExclusions = listOf(35901L, 35902L, 35903L, 35905L),
            fillInBlankDistractors = listOf("castle wall", "garden wall", "back wall", "sound barrier", "world record", "camera lens", "wooden stage", "stage lamp", "leading role", "front door", "school window", "garden fence", "stone bridge", "coffee table", "dinner plate", "speed limit", "piggy bank"),
            quizConflicts = listOf(35912L)),

        WordEntity(
            id = 35905, setId = 359, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "leitmotif", transliteration = "[ˈlaɪtmoʊˌtiːf]",
            translation = "лейтмотив (повторяющаяся тема)",
            definition = "A short musical phrase tied to a character or idea that returns often.",
            definitionNative = "Короткая музыкальная фраза, связанная с героем или идеей: она звучит снова и снова.",
            example = "The villain has his own leitmotif: the same five notes play whenever he appears.",
            exampleNative = "У злодея есть собственный leitmotif: одни и те же пять нот звучат при каждом его появлении.",
            pos = "noun", semanticGroup = "entertainment_theory",
         fillInBlankExclusions = listOf(35901L, 35902L, 35903L, 35904L),
            fillInBlankDistractors = listOf("catchphrase", "costume", "backstory", "sidekick", "nickname", "disguise", "laugh", "motive", "prophecy", "stuntman", "bodyguard", "uniform", "weapon", "spaceship", "castle", "horse"),
            quizConflicts = listOf(35903L)),

        // ── entertainment_criticism (5) ───────────────────────────────────

        WordEntity(
            id = 35906, setId = 359, languagePair = "en-ru", rarity = "EPIC",
            original = "film critic", transliteration = "[fɪlm ˈkrɪtɪk]",
            translation = "кинокритик",
            definition = "A writer who studies cinema for a living and judges how good new releases are.",
            definitionNative = "Автор, чья работа — разбирать фильмы и оценивать их достоинства.",
            example = "As a film critic, she watches new releases and reviews them for a newspaper.",
            exampleNative = "Работая film critic, она смотрит новинки проката и пишет на них рецензии для газеты.",
            pos = "noun", semanticGroup = "entertainment_criticism",
         fillInBlankExclusions = listOf(35907L, 35908L, 35909L, 35910L),
            fillInBlankDistractors = listOf("food critic", "sports reporter", "crime reporter", "war reporter", "travel writer", "news reader", "weather presenter", "casting director", "camera operator", "sound engineer", "costume designer", "fashion designer", "stunt double", "make-up artist", "music teacher", "ballet dancer"),
            quizConflicts = listOf(35907L, 35908L, 35901L)),

        WordEntity(
            id = 35907, setId = 359, languagePair = "en-ru", rarity = "EPIC",
            original = "peer review", transliteration = "[pɪr rɪˈvjuː]",
            translation = "экспертное рецензирование",
            definition = "The checking of a scholar's work by other specialists in the field before it is published.",
            definitionNative = "Проверка научной статьи другими учёными из той же области до её публикации.",
            example = "Two outside experts found a mistake in her research paper during peer review.",
            exampleNative = "Во время peer review два сторонних эксперта нашли ошибку в её научной статье.",
            pos = "noun", semanticGroup = "entertainment_criticism",
         fillInBlankExclusions = listOf(35906L, 35908L, 35909L, 35910L),
            quizConflicts = listOf(35906L, 35908L, 35909L, 35910L),
            fillInBlankDistractors = listOf("customer service", "film editing", "voice acting", "method acting", "vocal training", "stage lighting", "driving practice", "home schooling", "medical treatment", "physical therapy", "plastic surgery", "military service", "crowd control", "space travel", "weight loss")),

        WordEntity(
            id = 35908, setId = 359, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "longform essay", transliteration = "[ˈlɒŋfɔːrm ˈɛseɪ]",
            translation = "лонгрид, большое эссе",
            definition = "An in-depth piece of writing that explores a topic far beyond a quick take.",
            definitionNative = "Глубокий текст, исследующий тему гораздо подробнее короткой заметки.",
            example = "Her longform essay on silent cinema took readers more than an hour to finish.",
            exampleNative = "Чтобы дочитать её longform essay о немом кино, читателям требовалось больше часа.",
            pos = "noun", semanticGroup = "entertainment_criticism",
         fillInBlankExclusions = listOf(35906L, 35907L, 35909L, 35910L),
            fillInBlankDistractors = listOf("news headline", "photo caption", "short poem", "film trailer", "film poster", "one-line summary", "opening sentence", "magazine cover", "book title", "brief tweet", "text message", "postcard message", "radio jingle", "crossword clue", "product label", "birthday card"),
            quizConflicts = listOf(35906L, 35907L, 35909L, 35910L)),

        WordEntity(
            id = 35909, setId = 359, languagePair = "en-ru", rarity = "EPIC",
            original = "retrospective analysis", transliteration = "[ˌrɛtrəˈspɛktɪv əˈnæləsɪs]",
            translation = "ретроспективный анализ",
            definition = "A look back at a film or an artist's work, years later, to judge it afresh.",
            definitionNative = "Разбор фильма или всего творчества автора спустя годы, с высоты прошедшего времени.",
            example = "Fifty years after the premiere, the magazine published a retrospective analysis of the film.",
            exampleNative = "Через пятьдесят лет после премьеры журнал опубликовал retrospective analysis этого фильма.",
            pos = "noun", semanticGroup = "entertainment_criticism",
         fillInBlankExclusions = listOf(35906L, 35907L, 35908L, 35910L),
            quizConflicts = listOf(35907L, 35908L, 35910L),
            fillInBlankDistractors = listOf("sneak preview", "casting call", "live broadcast", "test screening", "dress rehearsal", "hasty prediction", "rough draft", "job advert", "weather forecast", "bus timetable", "road map", "cooking recipe", "birth certificate", "tax return", "shopping list", "crossword puzzle")),

        WordEntity(
            id = 35910, setId = 359, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "semiotic reading", transliteration = "[ˌsɛmiˈɒtɪk ˈriːdɪŋ]",
            translation = "семиотический анализ",
            definition = "An interpretation that decodes the visual and verbal signs in a work.",
            definitionNative = "Толкование, в котором расшифровываются визуальные и словесные знаки произведения.",
            example = "Her semiotic reading of the poster explains what each colour and symbol stands for.",
            exampleNative = "Её semiotic reading этого плаката объясняет, что означает каждый цвет и символ.",
            pos = "noun", semanticGroup = "entertainment_criticism",
         fillInBlankExclusions = listOf(35906L, 35907L, 35908L, 35909L),
            fillInBlankDistractors = listOf("early sketch", "pencil copy", "paper version", "film adaptation", "stage adaptation", "radio adaptation", "framed print", "digital scan", "blurred photo", "careless printing", "tiny photocopy", "price estimate", "online purchase", "quick sale", "free delivery", "accidental damage"),
            quizConflicts = listOf(35907L, 35908L, 35909L)),

        // ── entertainment_philosophy (5) ──────────────────────────────────

        WordEntity(
            id = 35911, setId = 359, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "aesthetic experience", transliteration = "[ɛsˈθɛtɪk ɪkˈspɪriəns]",
            translation = "эстетическое переживание",
            definition = "A deep state in which beauty or form holds you fully in the moment.",
            definitionNative = "Глубокое состояние, в котором красота или форма захватывает целиком.",
            example = "The sheer beauty of the opera gave her a true aesthetic experience.",
            exampleNative = "Сама красота оперы подарила ей настоящее aesthetic experience.",
            pos = "noun", semanticGroup = "entertainment_philosophy",
            fillInBlankDistractors = listOf("technical fault", "practical skill", "scientific discovery", "historical document", "political debate", "financial reward", "business opportunity", "athletic victory", "culinary disaster", "legal problem", "medical examination", "physical injury", "military career", "driving lesson", "job interview", "working holiday"),
            quizConflicts = listOf(35912L, 35913L, 35914L)),

        WordEntity(
            id = 35912, setId = 359, languagePair = "en-ru", rarity = "EPIC",
            original = "suspension of disbelief", transliteration = "[səˈspɛnʃən əv dɪsbɪˈliːf]",
            translation = "подавление недоверия (готовность поверить вымыслу)",
            definition = "A reader's quiet deal to accept impossible events for the sake of a story.",
            definitionNative = "Молчаливое согласие читателя или зрителя не придираться к невозможному ради хорошей истории.",
            example = "A story about talking cats requires suspension of disbelief from the reader.",
            exampleNative = "История о говорящих котах требует от читателя suspension of disbelief.",
            pos = "noun", semanticGroup = "entertainment_philosophy",
         fillInBlankExclusions = listOf(35911L, 35913L, 35914L, 35915L),
            fillInBlankDistractors = listOf("freedom of speech", "proof of identity", "peace of mind", "loss of memory", "invasion of privacy", "abuse of power", "division of labour", "balance of power", "freedom of movement", "breach of contract", "proof of purchase", "change of address", "knowledge of chemistry", "lack of sleep", "loss of blood", "payment of tax"),
            quizConflicts = listOf(35904L, 35911L)),

        WordEntity(
            id = 35913, setId = 359, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "catharsis", transliteration = "[kəˈθɑːrsɪs]",
            translation = "катарсис",
            definition = "A cleansing release of strong feeling brought on by tragedy on stage.",
            definitionNative = "Очищающее высвобождение сильных чувств, вызванное трагедией на сцене.",
            example = "Greek tragedy offered catharsis: viewers wept with the hero and left feeling cleansed.",
            exampleNative = "Греческая трагедия дарила catharsis: зрители плакали вместе с героем и уходили с чувством очищения.",
            pos = "noun", semanticGroup = "entertainment_philosophy",
         fillInBlankExclusions = listOf(35911L, 35912L, 35914L, 35915L),
            fillInBlankDistractors = listOf("satire", "suspense", "irony", "slapstick", "romance", "humour", "nostalgia", "sarcasm", "propaganda", "boredom", "confusion", "jealousy", "vanity", "gossip", "trivia", "publicity", "advertising"),
            quizConflicts = listOf(35914L, 35911L)),

        WordEntity(
            id = 35914, setId = 359, languagePair = "en-ru", rarity = "EPIC",
            original = "sublime", transliteration = "[səˈblaɪm]",
            translation = "возвышенное (категория эстетики)",
            definition = "A feeling of awe so vast it borders on fear — Romantic philosophers' ideal.",
            definitionNative = "Чувство трепета такой силы, что оно граничит со страхом, — идеал романтиков.",
            example = "Huge storms and endless mountains filled Romantic painters with a sense of the sublime.",
            exampleNative = "Огромные бури и бескрайние горы наполняли художников-романтиков чувством, которое называют sublime.",
            pos = "noun", semanticGroup = "entertainment_philosophy",
         fillInBlankExclusions = listOf(35911L, 35912L, 35913L, 35915L),
            quizConflicts = listOf(35913L, 35911L),
            fillInBlankDistractors = listOf("ordinary", "comic", "ridiculous", "trivial", "mundane", "banal", "everyday", "familiar", "domestic", "modern", "urban", "artificial", "practical", "fashionable", "commercial", "polite", "cute")),

        WordEntity(
            id = 35915, setId = 359, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "gesamtkunstwerk", transliteration = "[ɡəˈzɑmtˌkʊnstvɛrk]",
            translation = "гезамткунстверк (тотальное произведение искусства)",
            definition = "A grand work that fuses music, drama and visuals into a single whole.",
            definitionNative = "Грандиозный замысел, в котором музыка, драма, живопись и декорации сливаются в одно целое.",
            example = "Wagner wanted opera to be a gesamtkunstwerk, uniting music, poetry, drama and stage design.",
            exampleNative = "Вагнер хотел, чтобы опера была gesamtkunstwerk, объединяющим музыку, поэзию, драму и сценографию.",
            pos = "noun", semanticGroup = "entertainment_philosophy",
         fillInBlankExclusions = listOf(35912L, 35913L, 35914L),
            quizConflicts = listOf(35902L),
            fillInBlankDistractors = listOf("monologue", "solo", "sonnet", "ballad", "parody", "comedy", "sketch", "portrait", "landscape", "documentary", "short story", "folk song", "lullaby", "haiku", "sermon", "lecture", "slogan")),

        // ── entertainment_industry_econ (5) ───────────────────────────────

        WordEntity(
            id = 35916, setId = 359, languagePair = "en-ru", rarity = "EPIC",
            original = "box office return", transliteration = "[bɒks ˈɒfɪs rɪˈtɜːrn]",
            translation = "кассовые сборы",
            definition = "The total amount a film earns from ticket sales.",
            definitionNative = "Деньги, которые фильм заработал на продаже билетов.",
            example = "With tickets selling so badly, the film's box office return didn't even cover its budget.",
            exampleNative = "Билеты продавались так плохо, что box office return фильма даже не покрыли его бюджет.",
            pos = "noun", semanticGroup = "entertainment_industry_econ",
         fillInBlankExclusions = listOf(35917L, 35918L, 35919L, 35920L),
            fillInBlankDistractors = listOf("running time", "musical score", "lead actress", "opening scene", "happy ending", "age rating", "film poster", "camera work", "sound design", "costume design", "main plot", "plot twist", "final twist", "colour palette", "shooting schedule", "stunt team"),
            quizConflicts = listOf(35920L, 35917L, 35918L)),

        WordEntity(
            id = 35917, setId = 359, languagePair = "en-ru", rarity = "EPIC",
            original = "residual payment", transliteration = "[rɪˈzɪdjuəl ˈpeɪmənt]",
            translation = "выплата за повторный показ",
            definition = "Money an actor receives each time their old work airs or streams again.",
            definitionNative = "Деньги, которые актёр получает каждый раз, когда его старый сериал снова идёт в эфире.",
            example = "Whenever the old sitcom is repeated, the actor still gets a small residual payment.",
            exampleNative = "Когда старый ситком показывают снова, актёр всё ещё получает небольшую residual payment.",
            pos = "noun", semanticGroup = "entertainment_industry_econ",
         fillInBlankExclusions = listOf(35916L, 35918L, 35919L, 35920L),
            quizConflicts = listOf(35916L, 35918L, 35919L),
            fillInBlankDistractors = listOf("supporting role", "dressing room", "tax refund", "bank loan", "student loan", "scholarship grant", "heating allowance", "insurance claim", "speeding fine", "parking ticket", "hospital bill", "phone bill", "lottery ticket", "birthday present", "wedding gift", "sick note")),

        WordEntity(
            id = 35918, setId = 359, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "ancillary revenue", transliteration = "[ænˈsɪləri ˈrɛvənjuː]",
            translation = "побочный доход",
            definition = "Extra cash from products and rights tied to a hit beyond ticket sales.",
            definitionNative = "Деньги от игрушек, одежды и прав, связанных с хитом, помимо продажи билетов.",
            example = "Toys, T-shirts and theme parks bring the film studio plenty of ancillary revenue.",
            exampleNative = "Игрушки, футболки и тематические парки приносят киностудии немало ancillary revenue.",
            pos = "noun", semanticGroup = "entertainment_industry_econ",
         fillInBlankExclusions = listOf(35916L, 35917L, 35919L, 35920L),
            fillInBlankDistractors = listOf("government funding", "bank interest", "acting talent", "film music", "camera equipment", "costume design", "stage lighting", "dramatic tension", "script advice", "critical theory", "voice training", "background noise", "fresh dialogue", "public transport", "hospital treatment", "heavy rain"),
            quizConflicts = listOf(35920L, 35916L, 35917L, 35919L)),

        WordEntity(
            id = 35919, setId = 359, languagePair = "en-ru", rarity = "EPIC",
            original = "syndication deal", transliteration = "[ˌsɪndɪˈkeɪʃən diːl]",
            translation = "сделка о синдикации",
            definition = "A contract that lets local stations rerun a finished show for years.",
            definitionNative = "Контракт, позволяющий местным каналам годами повторять готовый сериал.",
            example = "Thanks to a syndication deal, dozens of local channels still show repeats of the sitcom.",
            exampleNative = "Благодаря syndication deal десятки местных каналов до сих пор показывают повторы этого ситкома.",
            pos = "noun", semanticGroup = "entertainment_industry_econ",
         fillInBlankExclusions = listOf(35916L, 35917L, 35918L, 35920L),
            quizConflicts = listOf(35917L, 35918L),
            fillInBlankDistractors = listOf("record contract", "book deal", "modelling contract", "football transfer", "job offer", "phone contract", "property sale", "pay rise", "hotel booking", "marriage contract", "plea bargain", "peace treaty", "tax refund", "bank loan", "parking permit")),

        WordEntity(
            id = 35920, setId = 359, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "blockbuster economics", transliteration = "[ˈblɒkbʌstər ˌiːkəˈnɒmɪks]",
            translation = "экономика блокбастеров",
            definition = "A business model where one giant hit pays for a slate of weaker titles.",
            definitionNative = "Бизнес-модель, в которой один большой хит окупает целую линейку слабых фильмов.",
            example = "In blockbuster economics, one giant hit pays for ten films that lose money.",
            exampleNative = "В blockbuster economics один огромный хит окупает десять убыточных фильмов.",
            pos = "noun", semanticGroup = "entertainment_industry_econ",
         fillInBlankExclusions = listOf(35916L, 35917L, 35918L, 35919L),
            fillInBlankDistractors = listOf("home economics", "film criticism", "method acting", "sound editing", "costume design", "set design", "voice acting", "stage lighting", "silent comedy", "film photography", "amateur theatre", "art history", "colour theory", "game theory", "classical physics", "family law", "ballet training"),
            quizConflicts = listOf(35916L, 35918L)),

        // ── entertainment_advanced_genre (5) ──────────────────────────────

        WordEntity(
            id = 35921, setId = 359, languagePair = "en-ru", rarity = "EPIC",
            original = "magical realism", transliteration = "[ˈmæʤɪkəl ˈriəlɪzəm]",
            translation = "магический реализм",
            definition = "A style where strange or wondrous events appear inside an ordinary world.",
            definitionNative = "Стиль, в котором чудеса происходят посреди обычной жизни и никого не удивляют.",
            example = "In magical realism, ghosts join the family for dinner and nobody finds it strange.",
            exampleNative = "В magical realism призраки садятся ужинать с семьёй, и никто этому не удивляется.",
            pos = "noun", semanticGroup = "entertainment_advanced_genre",
         fillInBlankExclusions = listOf(35922L, 35923L, 35924L, 35925L),
            fillInBlankDistractors = listOf("social realism", "film noir", "historical fiction", "crime fiction", "detective fiction", "spy fiction", "courtroom drama", "war drama", "sports drama", "legal drama", "biographical drama", "political satire", "travel writing", "nature writing", "investigative journalism", "military history"),
            quizConflicts = listOf(35922L, 35923L, 35925L)),

        WordEntity(
            id = 35922, setId = 359, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "surrealism", transliteration = "[səˈrɪəlɪzəm]",
            translation = "сюрреализм",
            definition = "A movement that draws on dreams and the unconscious to break logic.",
            definitionNative = "Направление в искусстве, которое черпает образы из снов и бессознательного и нарушает привычную логику.",
            example = "Salvador Dalí's melting clocks are a famous image of surrealism.",
            exampleNative = "Тающие часы Сальвадора Дали — знаменитый образ surrealism.",
            pos = "noun", semanticGroup = "entertainment_advanced_genre",
         fillInBlankExclusions = listOf(35921L, 35923L, 35924L, 35925L),
            fillInBlankDistractors = listOf("impressionism", "cubism", "realism", "expressionism", "romanticism", "classicism", "futurism", "minimalism", "pointillism", "constructivism", "naturalism", "pop art", "art nouveau", "street art", "graffiti", "portraiture"),
            quizConflicts = listOf(35921L, 35923L, 35925L)),

        WordEntity(
            id = 35923, setId = 359, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "slipstream", transliteration = "[ˈslɪpstriːm]",
            translation = "слипстрим (в литературе)",
            definition = "A genre that blurs the line between literary fiction and the strange.",
            definitionNative = "Жанр на границе серьёзной прозы и фантастики, от которого остаётся чувство странности.",
            example = "Critics call her novel slipstream because it sits between literary fiction and science fiction.",
            exampleNative = "Критики называют её роман slipstream, потому что он находится между серьёзной прозой и научной фантастикой.",
            pos = "noun", semanticGroup = "entertainment_advanced_genre",
         fillInBlankExclusions = listOf(35921L, 35922L, 35924L, 35925L),
            fillInBlankDistractors = listOf("crime fiction", "historical fiction", "true crime", "romance", "satire", "melodrama", "tragedy", "farce", "biography", "autobiography", "poetry", "folklore", "mythology", "travel writing", "journalism", "propaganda", "slapstick"),
            quizConflicts = listOf(35921L, 35922L, 35925L)),

        WordEntity(
            id = 35924, setId = 359, languagePair = "en-ru", rarity = "EPIC",
            original = "anthology series", transliteration = "[ænˈθɒləʤi ˈsɪriːz]",
            translation = "сериал-антология",
            definition = "A show whose seasons tell separate stories with new casts each time.",
            definitionNative = "Шоу, где каждый сезон — отдельная история с новыми героями и актёрами.",
            example = "Each season of the anthology series tells a new story with a different cast.",
            exampleNative = "Каждый сезон этого anthology series рассказывает новую историю с другим актёрским составом.",
            pos = "noun", semanticGroup = "entertainment_advanced_genre",
         fillInBlankExclusions = listOf(35921L, 35922L, 35923L, 35925L),
            fillInBlankDistractors = listOf("quiz show", "talk show", "game show", "cookery show", "breakfast show", "news programme", "travel programme", "baking contest", "sports channel", "music channel", "shopping channel", "weather forecast", "fashion show", "football league", "chess tournament", "tennis championship")),

        WordEntity(
            id = 35925, setId = 359, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "dieselpunk", transliteration = "[ˈdiːzəlpʌŋk]",
            translation = "дизельпанк",
            definition = "A retro style mixing inter-war machines with alternate-history grit.",
            definitionNative = "Фантастический стиль, где техника 1930–40-х годов встречается с мрачной альтернативной историей.",
            example = "With its huge airships and 1930s engines, the comic is pure dieselpunk.",
            exampleNative = "Этот комикс с огромными дирижаблями и моторами 1930-х — чистый dieselpunk.",
            pos = "noun", semanticGroup = "entertainment_advanced_genre",
         fillInBlankExclusions = listOf(35921L, 35922L, 35923L, 35924L),
            quizConflicts = listOf(35921L, 35922L, 35923L),
            fillInBlankDistractors = listOf("cyberpunk", "high fantasy", "space opera", "magical realism", "gothic horror", "surrealism", "melodrama", "romance", "satire", "slapstick", "farce", "folklore", "minimalism", "impressionism", "travel writing", "biography")),
    )
}
