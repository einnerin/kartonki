package com.example.kartonki.data

import com.example.kartonki.data.db.entity.WordEntity
import com.example.kartonki.data.db.entity.WordSetEntity

/**
 * English vocabulary — Journalism, Level 4 (Professional).
 * Set 310 — профессиональный мир медиа: редакционная работа, правовые аспекты,
 * жаргон отрасли, профессиональные форматы материалов и этика.
 *
 * Rarity strategy: EPIC + LEGENDARY (adjacent CEFR C1-C2+), per rule 3
 * «разброс редкости в наборе ≤ 2 смежных уровня». Level 4 (профессиональный)
 * соответствует знанию отраслевого жаргона и специализированной терминологии.
 *
 * Соседи по теме «Журналистика» (дубли исключены):
 *  - Set 33  — UNCOMMON лексика (commentary, headline, editor, source, column ...).
 *  - Set 51  — RARE лексика (broadcast, media, bias, censorship, propaganda ...).
 *  - Set 305 — COMMON/UNCOMMON основы (news, interview, reporter, newspaper ...).
 *
 * SemanticGroups (5 × 3-6 слов, в оптимуме 3-8):
 *   journalism_editorial_process     — subedit, copyedit, fact-check, lede, nut graf, spike
 *   journalism_legal                 — defamation, libel, slander, privilege, redact
 *   journalism_formats               — op-ed, longform, backgrounder, explainer, exposé
 *   journalism_pro_lingo             — stringer, copydesk, scoop, embargo, attribution
 *   journalism_publication_elements  — byline, dateline, masthead, stylebook
 *
 * Распределение редкости: 16 EPIC + 9 LEGENDARY (2 смежных уровня).
 * Word IDs: 31001..31025 (setId × 100 + position).
 */
object WordDataEnglishJournalismL4 {

    val sets: List<WordSetEntity> = listOf(
        WordSetEntity(
            id = 310,
            name = "Журналистика",
            description = "Профессиональный мир медиа: выпуск, редакционная политика, правовые аспекты",
            orderIndex = 130,
            languagePair = "en-ru",
            topic = "Журналистика",
            level = 4,
        ),
    )

    val words: List<WordEntity> = listOf(

        // ── journalism_editorial_process (редакционный процесс) ────────────
        WordEntity(
            id = 31001, setId = 310, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "subedit", transliteration = "[ˈsʌbˌedɪt]", translation = "редактировать и готовить текст к печати",
            pos = "verb", semanticGroup = "journalism_editorial_process",
            definition = "To polish a reporter's draft — cut length, fix errors, add a title.",
            definitionNative = "Довести статью репортёра до ума — сократить, исправить ошибки, придумать заголовок.",
            example = "Jane will subedit my article tonight: trim it, correct the spelling and add a headline.",
            exampleNative = "Сегодня вечером Джейн будет subedit мою статью: сократит, исправит орфографию и добавит заголовок.",
            fillInBlankExclusions = listOf(31002L, 31004L, 31005L, 31006L),
            fillInBlankDistractors = listOf("plagiarise", "retract", "syndicate", "leak", "serialise", "narrate", "transcribe", "commission", "shred", "boycott", "memorise", "recite", "photocopy", "burn", "dictate", "auction"),
            quizConflicts = listOf(31011L, 31002L, 31003L, 31018L)),
        WordEntity(
            id = 31002, setId = 310, languagePair = "en-ru", rarity = "EPIC",
            original = "copyedit", transliteration = "[ˈkɒpiˌedɪt]", translation = "литературно править текст",
            pos = "verb", semanticGroup = "journalism_editorial_process",
            definition = "To correct grammar, spelling and house style in somebody else's text.",
            definitionNative = "Убрать из чужой рукописи ошибки в грамматике, орфографии и оформлении.",
            example = "Please copyedit my essay: just fix the commas, spelling and grammar, not the ideas.",
            exampleNative = "Пожалуйста, copyedit моё эссе: исправь только запятые, орфографию и грамматику, а не идеи.",
            fillInBlankExclusions = listOf(31001L, 31004L, 31005L, 31006L),
            fillInBlankDistractors = listOf("plagiarise", "serialise", "narrate", "illustrate", "publish", "summarise", "transcribe", "syndicate", "recite", "memorise", "shred", "photocopy", "dictate", "burn", "praise", "applaud"),
            quizConflicts = listOf(31001L, 31018L, 31003L)),
        WordEntity(
            id = 31003, setId = 310, languagePair = "en-ru", rarity = "EPIC",
            original = "fact-check", transliteration = "[ˈfæktˌʧek]", translation = "проверять факты в материале",
            pos = "verb", semanticGroup = "journalism_editorial_process",
            definition = "To verify every claim in a draft against original sources before print.",
            definitionNative = "Сверить каждое утверждение черновика с первоисточниками до выхода номера.",
            example = "We phoned three witnesses to fact-check the story before it went to print.",
            exampleNative = "Мы обзвонили трёх свидетелей, чтобы fact-check статью до того, как она ушла в печать.",
            fillInBlankExclusions = listOf(31001L, 31002L, 31006L),
            quizConflicts = listOf(31001L, 31002L),
            fillInBlankDistractors = listOf("serialise", "syndicate", "proofread", "shorten", "plagiarise", "typeset", "paraphrase", "translate", "narrate", "photocopy", "laminate", "memorise", "recite", "auction", "decorate", "subtitle")),
        WordEntity(
            id = 31004, setId = 310, languagePair = "en-ru", rarity = "EPIC",
            original = "lede", transliteration = "[liːd]", translation = "лид (первый абзац)",
            pos = "noun", semanticGroup = "journalism_editorial_process",
            definition = "The opening paragraph that hooks the reader and states the main point.",
            definitionNative = "Открывающая часть статьи — цепляет читателя и излагает суть новости.",
            example = "Put the most important fact in the lede, the very first paragraph of your story.",
            exampleNative = "Самый важный факт помести в lede — самый первый абзац своей статьи.",
            fillInBlankExclusions = listOf(31005L, 31025L),
            fillInBlankDistractors = listOf("byline", "headline", "footnote", "caption", "masthead", "sidebar", "obituary", "epilogue", "conclusion", "index", "appendix", "glossary", "bibliography", "crossword", "horoscope", "postscript"),
            quizConflicts = listOf(31005L, 31023L)),
        WordEntity(
            id = 31005, setId = 310, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "nut graf", transliteration = "[nʌt ɡræf]", translation = "ключевой абзац (с главной мыслью)",
            pos = "noun", semanticGroup = "journalism_editorial_process",
            definition = "The paragraph a few lines in that explains why this story matters.",
            definitionNative = "Место в тексте сразу после вступления: здесь говорят, почему история важна читателю.",
            example = "After a touching opening scene, the nut graf explains why the story matters.",
            exampleNative = "После трогательной вступительной сцены nut graf объясняет, почему эта история важна.",
            fillInBlankExclusions = listOf(31004L, 31025L),
            fillInBlankDistractors = listOf("byline", "dateline", "masthead", "crossword", "footnote", "stylebook", "classified ad", "horoscope", "index", "barcode", "price tag", "bibliography", "glossary", "page number", "weather forecast", "logo", "bookmark"),
            quizConflicts = listOf(31004L, 31014L, 31015L)),
        WordEntity(
            id = 31006, setId = 310, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "spike", transliteration = "[spaɪk]", translation = "снимать материал с публикации",
            pos = "verb", semanticGroup = "journalism_editorial_process",
            definition = "To kill a finished story — pull it from print after editors decide against it.",
            definitionNative = "Не пустить готовую статью в номер, потому что редакция передумала.",
            example = "Fearing a lawsuit, the editor decided to spike the story, and it never ran.",
            exampleNative = "Опасаясь судебного иска, редактор решил spike статью, и она так и не вышла.",
            fillInBlankExclusions = listOf(31001L, 31002L, 31003L),
            fillInBlankDistractors = listOf("serialise", "syndicate", "reprint", "publish", "broadcast", "illustrate", "advertise", "plagiarise", "expand", "promote", "celebrate", "exaggerate", "narrate", "memorise", "applaud", "recite"),
            quizConflicts = listOf(31011L, 31020L)),

        // ── journalism_legal (правовые аспекты) ────────────────────────────
        WordEntity(
            id = 31007, setId = 310, languagePair = "en-ru", rarity = "EPIC",
            original = "defamation", transliteration = "[ˌdefəˈmeɪʃən]", translation = "клевета (общий термин)",
            pos = "noun", semanticGroup = "journalism_legal",
            definition = "A false public statement that harms the good name of a real person.",
            definitionNative = "Ложное публичное высказывание, причиняющее вред репутации реального человека.",
            example = "The actor sued the magazine for defamation after it falsely called him a thief.",
            exampleNative = "Актёр подал на журнал в суд за defamation после того, как тот ложно назвал его вором.",
            fillInBlankExclusions = listOf(31008L, 31009L, 31010L, 31011L),
            fillInBlankDistractors = listOf("bribery", "perjury", "forgery", "piracy", "espionage", "embezzlement", "extortion", "burglary", "vandalism", "arson", "smuggling", "kidnapping", "shoplifting", "treason", "speeding", "poaching", "tax evasion"),
            quizConflicts = listOf(31008L, 31009L)),
        WordEntity(
            id = 31008, setId = 310, languagePair = "en-ru", rarity = "EPIC",
            original = "libel", transliteration = "[ˈlaɪbəl]", translation = "клевета (в печати или эфире)",
            pos = "noun", semanticGroup = "journalism_legal",
            definition = "A harmful untrue claim about a person published in writing or on air.",
            definitionNative = "Опубликованная ложь о человеке — в газете, книге или телепередаче, — которая портит ему репутацию.",
            example = "The newspaper was sued for libel after printing lies about the singer.",
            exampleNative = "На газету подали в суд за libel после того, как она напечатала ложь о певице.",
            fillInBlankExclusions = listOf(31007L, 31009L, 31011L),
            fillInBlankDistractors = listOf("bribery", "piracy", "plagiarism", "espionage", "perjury", "embezzlement", "extortion", "arson", "smuggling", "burglary", "vandalism", "trespassing", "shoplifting", "tax evasion", "kidnapping", "treason", "hijacking"),
            quizConflicts = listOf(31009L, 31007L)),
        WordEntity(
            id = 31009, setId = 310, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "slander", transliteration = "[ˈslɑːndə]", translation = "устная клевета",
            pos = "noun", semanticGroup = "journalism_legal",
            definition = "An untrue harmful claim made aloud, not in print — at a meeting or in a chat.",
            definitionNative = "Ложное вредное утверждение вслух — на собрании или в разговоре, не в печати.",
            example = "Telling the whole village lies about your neighbour is slander, even if nothing is written down.",
            exampleNative = "Рассказывать всей деревне ложь о соседе — это slander, даже если ничего не записано.",
            fillInBlankExclusions = listOf(31007L, 31008L, 31011L),
            fillInBlankDistractors = listOf("bribery", "piracy", "censorship", "espionage", "embezzlement", "plagiarism", "forgery", "arson", "vandalism", "burglary", "smuggling", "shoplifting", "tax evasion", "poaching", "trespassing", "treason", "bigamy"),
            quizConflicts = listOf(31008L, 31007L)),
        WordEntity(
            id = 31010, setId = 310, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "privilege", transliteration = "[ˈprɪvɪlɪʤ]", translation = "привилегия (правовой иммунитет прессы)",
            pos = "noun", semanticGroup = "journalism_legal",
            definition = "A legal shield that lets papers safely report what was said in court or parliament.",
            definitionNative = "Защита по закону: газета может честно писать о судах и парламенте, не боясь исков.",
            example = "Fair reports of court hearings are protected by privilege, so nobody can sue the paper.",
            exampleNative = "Честные отчёты о судебных заседаниях защищены privilege, поэтому на газету нельзя подать в суд.",
            fillInBlankExclusions = listOf(31007L, 31008L, 31009L, 31011L),
            fillInBlankDistractors = listOf("slander", "defamation", "gossip", "plagiarism", "propaganda", "sensationalism", "circulation", "hearsay", "bankruptcy", "rivalry", "punctuation", "nostalgia", "vanity", "sarcasm", "curiosity", "bribery")),
        WordEntity(
            id = 31011, setId = 310, languagePair = "en-ru", rarity = "EPIC",
            original = "redact", transliteration = "[rɪˈdækt]", translation = "вымарывать (секретные данные)",
            pos = "verb", semanticGroup = "journalism_legal",
            definition = "To black out sensitive names or numbers in a document before you release it.",
            definitionNative = "Замазать фамилии или цифры в бумагах перед публикацией, чтобы их не видели.",
            example = "Before releasing the file, they had to redact the witnesses' names with thick black lines.",
            exampleNative = "Перед публикацией дела им пришлось redact имена свидетелей толстыми чёрными линиями.",
            fillInBlankExclusions = listOf(31007L, 31008L, 31009L, 31010L),
            fillInBlankDistractors = listOf("publish", "reveal", "announce", "misspell", "translate", "broadcast", "confirm", "leak", "pronounce", "memorise", "spell", "recite", "shout", "whisper", "forget", "invent", "repeat", "guess"),
            quizConflicts = listOf(31001L, 31006L)),

        // ── journalism_formats (профессиональные форматы) ──────────────────
        WordEntity(
            id = 31012, setId = 310, languagePair = "en-ru", rarity = "EPIC",
            original = "op-ed", transliteration = "[ˌɒpˈed]", translation = "авторская колонка (мнение со стороны)",
            pos = "noun", semanticGroup = "journalism_formats",
            definition = "A signed opinion piece by an outside writer on the page facing the editorials.",
            definitionNative = "Подписанная статья приглашённого эксперта со своим взглядом — рядом с редакционными.",
            example = "The paper ran a professor's op-ed arguing that children need less homework.",
            exampleNative = "Газета напечатала op-ed профессора о том, что детям нужно меньше домашних заданий.",
            fillInBlankExclusions = listOf(31013L, 31014L, 31015L, 31016L),
            fillInBlankDistractors = listOf("obituary", "horoscope", "crossword", "byline", "masthead", "classified ad", "dateline", "weather forecast", "recipe", "autograph", "barcode", "subscription", "wedding notice", "lullaby", "press pass", "bibliography"),
            quizConflicts = listOf(31016L, 31013L, 31014L, 31015L)),
        WordEntity(
            id = 31013, setId = 310, languagePair = "en-ru", rarity = "EPIC",
            original = "longform", transliteration = "[ˈlɒŋfɔːm]", translation = "лонгрид (длинный журналистский материал)",
            pos = "noun", semanticGroup = "journalism_formats",
            definition = "A deep piece of several thousand words with scenes, dialogue and analysis.",
            definitionNative = "Глубокая статья на несколько тысяч слов — со сценами, диалогами и анализом.",
            example = "This 9,000-word longform about prison life took me a whole evening to read.",
            exampleNative = "Этот longform на 9000 слов о тюремной жизни я читал целый вечер.",
            fillInBlankExclusions = listOf(31012L, 31014L, 31015L, 31016L),
            fillInBlankDistractors = listOf("headline", "caption", "byline", "news brief", "strapline", "dateline", "classified ad", "tagline", "slogan", "tweet", "haiku", "text message", "crossword", "cartoon", "horoscope", "logo", "telegram", "postcard"),
            quizConflicts = listOf(31016L, 31012L, 31014L, 31015L)),
        WordEntity(
            id = 31014, setId = 310, languagePair = "en-ru", rarity = "EPIC",
            original = "backgrounder", transliteration = "[ˈbækˌɡraʊndə]", translation = "справочный материал (контекст)",
            pos = "noun", semanticGroup = "journalism_formats",
            definition = "A piece that gives the history and context of today's big news.",
            definitionNative = "Статья, которая рассказывает предысторию сегодняшней крупной новости.",
            example = "To help readers follow the strike, the paper ran a backgrounder on how it started.",
            exampleNative = "Чтобы читатели разобрались в забастовке, газета напечатала backgrounder о том, как она началась.",
            fillInBlankExclusions = listOf(31012L, 31013L, 31015L, 31016L),
            fillInBlankDistractors = listOf("horoscope", "crossword", "weather forecast", "classified ad", "byline", "masthead", "dateline", "film listing", "recipe", "sudoku", "price list", "birthday greeting", "word search", "tide table", "stylebook", "bus timetable", "lottery result"),
            quizConflicts = listOf(31012L, 31013L, 31015L, 31016L, 31005L)),
        WordEntity(
            id = 31015, setId = 310, languagePair = "en-ru", rarity = "EPIC",
            original = "explainer", transliteration = "[ɪkˈspleɪnə]", translation = "разъяснительный материал",
            pos = "noun", semanticGroup = "journalism_formats",
            definition = "A short piece that answers basic questions about a hard topic in plain words.",
            definitionNative = "Короткая статья — простым языком отвечает на основные вопросы по сложной теме.",
            example = "Baffled by the new tax rules? Our simple explainer answers your questions in plain English.",
            exampleNative = "Запутались в новых налоговых правилах? Наш простой explainer понятно ответит на ваши вопросы.",
            fillInBlankExclusions = listOf(31012L, 31013L, 31014L, 31016L),
            fillInBlankDistractors = listOf("obituary", "scoop", "byline", "masthead", "dateline", "headline", "caption", "classified ad", "crossword", "horoscope", "weather forecast", "sudoku", "cartoon", "price list", "gossip column", "recipe", "press pass"),
            quizConflicts = listOf(31012L, 31013L, 31014L, 31016L, 31005L)),
        WordEntity(
            id = 31016, setId = 310, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "exposé", transliteration = "[ɪkˈspəʊzeɪ]", translation = "разоблачительный материал",
            pos = "noun", semanticGroup = "journalism_formats",
            definition = "A long published report that reveals wrongdoing somebody has tried to hide.",
            definitionNative = "Большая статья — вскрывает злоупотребления, которые пытались скрыть.",
            example = "Her exposé revealed that the charity's boss had been stealing donations for years.",
            exampleNative = "Её exposé показал, что глава благотворительного фонда годами крал пожертвования.",
            fillInBlankExclusions = listOf(31012L, 31013L, 31014L, 31015L),
            fillInBlankDistractors = listOf("horoscope", "crossword", "weather forecast", "byline", "stylebook", "book review", "film review", "travel guide", "recipe", "dateline", "sudoku", "shopping list", "lullaby", "press pass", "restaurant review", "fairy tale", "autograph"),
            quizConflicts = listOf(31012L, 31013L, 31014L, 31015L, 31019L)),

        // ── journalism_pro_lingo (профессиональный жаргон) ─────────────────
        WordEntity(
            id = 31017, setId = 310, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "stringer", transliteration = "[ˈstrɪŋə]", translation = "внештатный корреспондент",
            pos = "noun", semanticGroup = "journalism_pro_lingo",
            definition = "A freelance reporter far from head office who is paid for each story.",
            definitionNative = "Журналист в далёком городе, которому газета платит за каждую статью отдельно.",
            example = "The paper has no office in Nepal, so it buys stories from a local stringer.",
            exampleNative = "У газеты нет офиса в Непале, поэтому она покупает статьи у местного stringer.",
            fillInBlankExclusions = listOf(31018L),
            fillInBlankDistractors = listOf("printer", "typesetter", "newsagent", "paperboy", "cartoonist", "illustrator", "proofreader", "subscriber", "shopkeeper", "plumber", "baker", "librarian", "tailor", "dentist", "referee", "butcher", "landlord", "postman")),
        WordEntity(
            id = 31018, setId = 310, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "copydesk", transliteration = "[ˈkɒpiˌdesk]", translation = "отдел редакторской правки",
            pos = "noun", semanticGroup = "journalism_pro_lingo",
            definition = "The team at a paper that polishes and lays out every story before print.",
            definitionNative = "Команда в газете — вычитывает и верстает каждую статью перед печатью.",
            example = "Every article goes through the copydesk, where editors correct it and lay it out.",
            exampleNative = "Каждая статья проходит через copydesk, где редакторы исправляют её и верстают.",
            fillInBlankExclusions = listOf(31017L),
            fillInBlankDistractors = listOf("newsstand", "press box", "darkroom", "mailroom", "post room", "kiosk", "radio studio", "letterbox", "car park", "canteen", "reception", "lobby", "warehouse", "loading bay", "gift shop", "cloakroom", "car wash"),
            quizConflicts = listOf(31001L, 31002L)),
        WordEntity(
            id = 31019, setId = 310, languagePair = "en-ru", rarity = "EPIC",
            original = "scoop", transliteration = "[skuːp]", translation = "эксклюзивная сенсация",
            pos = "noun", semanticGroup = "journalism_pro_lingo",
            definition = "A big news story you print before any of your rivals get the information.",
            definitionNative = "Важная новость, которую газета печатает раньше всех, пока конкуренты о ней не знают.",
            example = "She beat every rival paper to the story and got the scoop of the decade.",
            exampleNative = "Она опередила с этой новостью все газеты-конкуренты и получила scoop десятилетия.",
            fillInBlankExclusions = listOf(31020L, 31021L),
            fillInBlankDistractors = listOf("misprint", "obituary", "byline", "masthead", "dateline", "caption", "embargo", "correction", "apology", "crossword", "subscription", "horoscope", "footnote", "cliché", "weather forecast", "typo"),
            quizConflicts = listOf(31016L)),
        WordEntity(
            id = 31020, setId = 310, languagePair = "en-ru", rarity = "EPIC",
            original = "embargo", transliteration = "[emˈbɑːɡəʊ]", translation = "эмбарго на публикацию",
            pos = "noun", semanticGroup = "journalism_pro_lingo",
            definition = "A rule from a source that holds a story back until an agreed date.",
            definitionNative = "Условие источника — попридержать материал до согласованной даты выхода.",
            example = "Because of the embargo, no newspaper may publish the report before Friday.",
            exampleNative = "Из-за embargo ни одна газета не может опубликовать доклад раньше пятницы.",
            fillInBlankExclusions = listOf(31019L, 31021L),
            fillInBlankDistractors = listOf("byline", "stylebook", "masthead", "caption", "dateline", "front page", "readership", "book review", "crossword", "horoscope", "footnote", "cartoon", "logo", "subscription", "font", "layout", "paperboy", "price tag"),
            quizConflicts = listOf(31006L)),
        WordEntity(
            id = 31021, setId = 310, languagePair = "en-ru", rarity = "EPIC",
            original = "attribution", transliteration = "[ˌætrɪˈbjuːʃən]", translation = "ссылка на источник",
            pos = "noun", semanticGroup = "journalism_pro_lingo",
            definition = "The line in a piece that tells the reader who gave each claim or quote.",
            definitionNative = "Фраза в тексте — указывает читателю, от кого получено каждое утверждение.",
            example = "Every quote needs clear attribution, so readers know exactly who said it.",
            exampleNative = "Каждой цитате нужна чёткая attribution, чтобы читатели точно знали, кто это сказал.",
            fillInBlankExclusions = listOf(31019L, 31020L),
            quizConflicts = listOf(31022L, 31023L),
            fillInBlankDistractors = listOf("translation", "circulation", "illustration", "censorship", "photography", "advertising", "grammar", "handwriting", "pronunciation", "lighting", "packaging", "distribution", "decoration", "spelling", "ventilation")),

        // ── journalism_publication_elements (элементы выпуска) ─────────────
        WordEntity(
            id = 31022, setId = 310, languagePair = "en-ru", rarity = "EPIC",
            original = "byline", transliteration = "[ˈbaɪlaɪn]", translation = "строка с именем автора",
            pos = "noun", semanticGroup = "journalism_publication_elements",
            definition = "A few words at the top of a piece that tell you who wrote it.",
            definitionNative = "Подпись вверху статьи — сообщает, кто её написал.",
            example = "Readers learn who wrote the article from the byline under the headline.",
            exampleNative = "Читатели узнают, кто написал статью, из byline под заголовком.",
            fillInBlankExclusions = listOf(31023L, 31024L, 31025L),
            quizConflicts = listOf(31024L, 31021L, 31023L),
            fillInBlankDistractors = listOf("dateline", "cartoon", "advert", "pull quote", "embargo", "stylebook", "scoop", "crossword", "horoscope", "barcode", "price", "date", "weather forecast", "logo", "slogan")),
        WordEntity(
            id = 31023, setId = 310, languagePair = "en-ru", rarity = "EPIC",
            original = "dateline", transliteration = "[ˈdeɪtlaɪn]", translation = "место и дата написания",
            pos = "noun", semanticGroup = "journalism_publication_elements",
            definition = "A few words at the start of a piece giving the city and day of filing.",
            definitionNative = "Строка в начале материала — указывает город и день, когда был сдан текст.",
            example = "According to the dateline, the story was filed from Cairo on 5 May.",
            exampleNative = "Судя по dateline, статью отправили из Каира 5 мая.",
            fillInBlankExclusions = listOf(31022L, 31024L, 31025L),
            fillInBlankDistractors = listOf("masthead", "stylebook", "obituary", "cartoon", "book review", "classified ad", "TV guide", "crossword", "horoscope", "weather forecast", "barcode", "price list", "slogan", "logo", "recipe", "glossary", "sudoku"),
            quizConflicts = listOf(31024L, 31004L, 31021L, 31022L)),
        WordEntity(
            id = 31024, setId = 310, languagePair = "en-ru", rarity = "EPIC",
            original = "masthead", transliteration = "[ˈmɑːsthed]", translation = "выходные данные издания",
            pos = "noun", semanticGroup = "journalism_publication_elements",
            definition = "The box in a paper listing the staff, address and owner of the title.",
            definitionNative = "Рамка в газете, где перечислены сотрудники, адрес и владелец.",
            example = "Look in the masthead to find the editor's name and the paper's address.",
            exampleNative = "Загляните в masthead, чтобы найти имя редактора и адрес газеты.",
            fillInBlankExclusions = listOf(31022L, 31023L, 31025L),
            fillInBlankDistractors = listOf("headline", "dateline", "caption", "book review", "sports section", "obituary", "lede", "nut graf", "crossword", "horoscope", "weather forecast", "cartoon", "sudoku", "glossary", "comic strip", "TV guide", "recipe"),
            quizConflicts = listOf(31022L, 31023L)),
        WordEntity(
            id = 31025, setId = 310, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "stylebook", transliteration = "[ˈstaɪlbʊk]", translation = "редакционный справочник стиля",
            pos = "noun", semanticGroup = "journalism_publication_elements",
            definition = "The in-house guide that tells reporters how to spell, cite and format things.",
            definitionNative = "Внутренние правила газеты: как репортёрам писать, цитировать и оформлять тексты.",
            example = "If you're unsure whether our paper writes email or e-mail, check the stylebook.",
            exampleNative = "Если не уверены, пишет ли наша газета email или e-mail, загляните в stylebook.",
            fillInBlankExclusions = listOf(31022L, 31023L, 31024L),
            fillInBlankDistractors = listOf("crossword", "horoscope", "obituary", "TV guide", "weather forecast", "atlas", "phone book", "calendar", "cookbook", "timetable", "price list", "guest book", "barcode", "scoreboard", "menu", "road map", "photo album")),
    )
}
