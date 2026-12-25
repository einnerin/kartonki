package com.example.kartonki.data

import com.example.kartonki.data.db.entity.WordEntity
import com.example.kartonki.data.db.entity.WordSetEntity

/**
 * English vocabulary — Городская жизнь и услуги (level 5, носитель языка).
 *
 * Set 369: «Городская жизнь и услуги» — высокая лексика уровня носителя:
 * governance, public administration, юридическая лексика, urban planning
 * advanced terms, муниципальные финансы.
 *
 * Распределение редкости: 13 EPIC + 12 LEGENDARY — два смежных уровня шкалы.
 *
 * Параллельно создаются L1–L4 (365–368) — базовая, продвинутая, углублённая
 * и профессиональная лексика. Слова setId=369 не пересекаются ни с L1–L4
 * темы «Городская жизнь и услуги», ни с темами «Финансы» (344, 214),
 * «Право» (220–221), «Политика» (236, 237, 363).
 *
 * Замены при подготовке (объявленные конфликты):
 *   - escrow      → home rule       (escrow в Финансы L5, set 344)
 *   - due process → civic engagement (due process в Право, set 221)
 *   - fiscal year → general fund    (fiscal year в Финансы L3, set 214)
 *
 * SemanticGroups (5 × 5):
 *   city_governance         — ombudsman, civic engagement, separation of powers,
 *                             procurement law, public-private partnership
 *   city_advanced_legal     — eminent domain, easement, encumbrance, home rule, lien
 *   city_admin              — adjudication, statutory body, regulatory framework,
 *                             comptroller, audit trail
 *   city_planning_advanced  — transit-oriented development, smart city,
 *                             green infrastructure, walkability index, place-making
 *   city_advanced_finance   — municipal bond, property tax assessment,
 *                             cost-of-living index, general fund, levy
 *
 * isFillInBlankSafe = false на всех 25 словах: лексика governance/legal —
 * многие термины формально подходят в чужие пропуски (regulatory framework
 * vs. statutory body и т.п.). FILL_IN_BLANK pipeline решит точечно.
 *
 * Word IDs: 36901..36925 (setId × 100 + position).
 */
object WordDataEnglishCityLifeL5 {

    val sets: List<WordSetEntity> = listOf(
        WordSetEntity(
            id = 369, languagePair = "en-ru", orderIndex = 369,
            name = "Городская жизнь и услуги",
            description = "Право и финансы города: постановления, сборы, залог имущества, растраты и откаты",
            topic = "Городская жизнь и услуги", level = 5),
    )

    val words: List<WordEntity> = listOf(

        // ── city_governance (5) ───────────────────────────────────────────

        WordEntity(id = 36901, setId = 369, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "easement", transliteration = "[ˈizmənt]", translation = "сервитут (право пользования чужим участком)",
            definition = "A legal right to use part of someone else's land for a set purpose.",
            definitionNative = "Законная возможность ходить через соседский двор или тянуть по нему кабель.",
            example = "Our easement lets us cross the neighbor's field to reach the road.",
            exampleNative = "Наш easement позволяет нам проходить через соседское поле к дороге.",
            pos = "noun", semanticGroup = "city_law_property",
            quizConflicts = listOf(36902L, 36912L, 36915L, 36918L),
            fillInBlankDistractors = listOf("arraignment", "amortization", "aphorism", "pendant", "visage", "cadence", "montage", "libation", "solecism", "peregrination", "euphemism", "hygrometer", "anachronism", "devaluation", "abstention")),

        WordEntity(id = 36902, setId = 369, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "lien", transliteration = "[lin]", translation = "залоговое право",
            definition = "A legal claim on someone's property that lasts until a debt is paid.",
            definitionNative = "Претензия кредитора на дом или машину: снимут её, только когда долг погашен.",
            example = "The builder was never paid, so he put a lien on the house.",
            exampleNative = "Строителю так и не заплатили, и он оформил lien на дом.",
            pos = "noun", semanticGroup = "city_law_property",
            quizConflicts = listOf(36901L, 36911L, 36912L, 36916L, 36923L),
            fillInBlankDistractors = listOf("solecism", "fallacy", "lament", "conjecture", "peregrination", "dalliance", "refutation", "devaluation", "vocation", "cadence", "syncopation", "sonata", "sommelier", "proclivity", "libation")),

        WordEntity(id = 36903, setId = 369, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "comptroller", transliteration = "[kənˈtroʊlər]", translation = "финансовый контролёр (города)",
            definition = "The official in charge of a city's accounts who checks how its money is spent.",
            definitionNative = "Главный чиновник по казне: следит, куда уходят бюджетные деньги.",
            example = "As city comptroller, she checks every bill the mayor's office pays.",
            exampleNative = "На посту городского comptroller она проверяет каждый счёт, который оплачивает мэрия.",
            pos = "noun", semanticGroup = "city_law_officials",
            quizConflicts = listOf(36904L, 36905L, 36919L, 36921L),
            fillInBlankDistractors = listOf("sommelier", "radiologist", "epidemiologist", "couturier", "numismatist", "conquistador", "chronicler", "anesthesiologist", "prizefighter", "choreographer", "linesman", "dowager", "neurologist", "footman", "beekeeper")),

        WordEntity(id = 36904, setId = 369, languagePair = "en-ru", rarity = "EPIC",
            original = "ombudsman", transliteration = "[ˈɑmbədzmən]", translation = "омбудсмен (защитник прав граждан)",
            definition = "An independent official who looks into people's complaints about public offices.",
            definitionNative = "Независимый чиновник, который разбирает жалобы жителей на городские службы.",
            example = "The city ignored her complaint, so the ombudsman investigated it.",
            exampleNative = "Город оставил её жалобу без внимания, и разбираться с ней взялся ombudsman.",
            pos = "noun", semanticGroup = "city_law_officials",
            fillInBlankDistractors = listOf("hotelier", "sommelier", "choreographer", "radiologist", "prizefighter", "auctioneer", "paleontologist", "linesman", "conquistador", "veterinarian", "courtier", "goalkeeper", "couturier", "anesthesiologist", "sculptor"),
            quizConflicts = listOf(36903L, 36905L, 36919L, 36921L)),

        WordEntity(id = 36905, setId = 369, languagePair = "en-ru", rarity = "EPIC",
            original = "oversight", transliteration = "[ˈoʊvərˌsaɪt]", translation = "надзор, контроль",
            definition = "The job of checking that officials do their work properly and honestly.",
            definitionNative = "Когда кто-то сверху следит, чтобы чиновники работали честно и по правилам.",
            example = "Without proper oversight, nobody noticed that millions were missing from the budget.",
            exampleNative = "Без должного oversight никто не заметил, что из бюджета пропали миллионы.",
            pos = "noun", semanticGroup = "city_law_control",
            fillInBlankDistractors = listOf("germination", "precipitation", "embroidery", "distillation", "upholstery", "afforestation", "infatuation", "oxidation", "haulage", "photosynthesis", "exuberance", "solubility", "insulation", "choreography", "refrigeration"),
            quizConflicts = listOf(36903L, 36904L, 36907L, 36909L, 36910L, 36914L)),

        // ── city_advanced_legal (5) ────────────────────────────────────────

        WordEntity(id = 36906, setId = 369, languagePair = "en-ru", rarity = "EPIC",
            original = "home rule", transliteration = "[ˌhoʊm ˈrul]", translation = "местное самоуправление",
            definition = "A city's power to run its own affairs without permission from the state.",
            definitionNative = "Право города решать свои дела, не спрашивая разрешения у штата.",
            example = "Under home rule, the city can set local policy without asking the state.",
            exampleNative = "При home rule город может определять местную политику, не спрашивая разрешения у штата.",
            pos = "noun", semanticGroup = "city_law_rules",
            quizConflicts = listOf(36909L, 36912L, 36914L, 36915L, 36918L),
            fillInBlankDistractors = listOf("cognitive dissonance", "internal bleeding", "kinetic energy", "bossa nova", "excess baggage", "oxidative stress", "magical realism", "yellow journalism", "muscle soreness", "sleep hygiene", "blank verse", "existential dread", "tidal lock", "body horror", "compassion fatigue")),

        WordEntity(id = 36907, setId = 369, languagePair = "en-ru", rarity = "EPIC",
            original = "adjudication", transliteration = "[əˌʤudɪˈkeɪʃən]", translation = "вынесение решения (по делу)",
            definition = "The official process of deciding who is right in a dispute or claim.",
            definitionNative = "Официальный разбор спора: судья или комиссия говорит, кто прав.",
            example = "The neighbors couldn't agree, so the dispute went to a judge for adjudication.",
            exampleNative = "Соседи не смогли договориться, и спор передали судье для adjudication.",
            pos = "noun", semanticGroup = "city_law_control",
            quizConflicts = listOf(36905L, 36916L, 36922L),
            fillInBlankDistractors = listOf("demolition", "fumigation", "embroidery", "refrigeration", "germination", "centrifugation", "vaccination", "pollination", "afforestation", "distillation", "choreography", "hibernation", "pasteurization", "upholstery", "combustion")),

        WordEntity(id = 36908, setId = 369, languagePair = "en-ru", rarity = "EPIC",
            original = "misconduct", transliteration = "[mɪsˈkɑndəkt]", translation = "должностной проступок",
            definition = "Wrong or dishonest behavior by someone in an official position.",
            definitionNative = "Когда человек на службе врёт в отчётах или использует власть в своих целях.",
            example = "The inspector was fired for serious misconduct: he had lied in his reports.",
            exampleNative = "Инспектора уволили за серьёзный misconduct: он лгал в своих отчётах.",
            pos = "noun", semanticGroup = "city_law_abuse",
            quizConflicts = listOf(36917L, 36920L),
            fillInBlankDistractors = listOf("altruism", "precipitation", "resilience", "frugality", "hospitality", "craftsmanship", "diligence", "eloquence", "agility", "generosity", "accountability", "competence", "serenity", "stoicism", "integrity")),

        WordEntity(id = 36909, setId = 369, languagePair = "en-ru", rarity = "EPIC",
            original = "regulatory framework", transliteration = "[ˈrɛgjələˌtɔri ˈfreɪmˌwɜrk]", translation = "нормативная база",
            definition = "The whole set of laws and standards that govern one area of business.",
            definitionNative = "Все законы и требования, по которым живёт целая отрасль, вместе взятые.",
            example = "Drone companies want a clear regulatory framework so they know where they may fly.",
            exampleNative = "Компаниям, работающим с дронами, нужна понятная regulatory framework, чтобы знать, где можно летать.",
            pos = "noun", semanticGroup = "city_law_rules",
            quizConflicts = listOf(36905L, 36906L, 36915L, 36918L),
            fillInBlankDistractors = listOf("golden parachute", "fire hydrant", "tape measure", "haunted house", "steering wheel", "frock coat", "plot twist", "adrenal gland", "foam roller", "rearview mirror", "flea market", "party popper", "trailer park", "vending machine", "profit margin")),

        WordEntity(id = 36910, setId = 369, languagePair = "en-ru", rarity = "EPIC",
            original = "audit trail", transliteration = "[ˈɔdɪt ˌtreɪl]", translation = "аудиторский след, журнал аудита",
            definition = "A step-by-step record of who did what with money or documents.",
            definitionNative = "Запись каждого действия с деньгами или бумагами: кто, что и когда сделал.",
            example = "The audit trail shows exactly who changed the payment and when.",
            exampleNative = "По audit trail точно видно, кто и когда изменил платёж.",
            pos = "noun", semanticGroup = "city_law_control",
            quizConflicts = listOf(36905L),
            fillInBlankDistractors = listOf("fire hydrant", "steering wheel", "jet stream", "profit margin", "greenhouse gas", "asteroid belt", "speed bump", "flea market", "carbon footprint", "life jacket", "neutron star", "placebo effect", "golden parachute", "dish rack", "trailer park")),

        // ── city_admin (5) ─────────────────────────────────────────────────

        WordEntity(id = 36911, setId = 369, languagePair = "en-ru", rarity = "EPIC",
            original = "levy", transliteration = "[ˈlɛvi]", translation = "сбор, налог",
            definition = "Money that a government makes people pay for a public purpose.",
            definitionNative = "Деньги, которые власти обязывают всех платить, например на ремонт дорог.",
            example = "Every hotel guest pays a small levy, which goes to the city's parks.",
            exampleNative = "Каждый гость отеля платит небольшой levy, который идёт на городские парки.",
            pos = "noun", semanticGroup = "city_law_money",
            quizConflicts = listOf(36902L, 36913L, 36915L, 36920L, 36923L, 36925L),
            fillInBlankDistractors = listOf("aphorism", "monologue", "pendant", "montage", "fallacy", "sonata", "silhouette", "plunger", "conjecture", "geyser", "garter", "euphemism", "pseudonym", "hallucination", "curvature")),

        WordEntity(id = 36912, setId = 369, languagePair = "en-ru", rarity = "EPIC",
            original = "eminent domain", transliteration = "[ˈɛmənənt doʊˈmeɪn]", translation = "принудительное изъятие земли (для государственных нужд)",
            definition = "The government's right to take private land for public use if it pays for it.",
            definitionNative = "Власти вправе забрать ваш двор под дорогу или школу, но обязаны заплатить.",
            example = "The state used eminent domain to take his farm for a new highway.",
            exampleNative = "Штат применил eminent domain, чтобы забрать его ферму под новое шоссе.",
            pos = "noun", semanticGroup = "city_law_property",
            quizConflicts = listOf(36901L, 36902L, 36906L, 36915L, 36916L, 36925L),
            fillInBlankDistractors = listOf("kinetic energy", "blank verse", "bossa nova", "sleep hygiene", "garam masala", "oxidative stress", "cognitive dissonance", "greenhouse gas", "magical realism", "tai chi", "excess baggage", "compassion fatigue", "existential dread", "solar wind", "muscle soreness")),

        WordEntity(id = 36913, setId = 369, languagePair = "en-ru", rarity = "EPIC",
            original = "municipal bond", transliteration = "[mjuˈnɪsəpəl ˈbɑnd]", translation = "муниципальная облигация",
            definition = "An investment in which you lend money to a city and earn interest.",
            definitionNative = "Бумага, купив которую вы даёте городу в долг и получаете проценты.",
            example = "Her municipal bond pays interest each year and helps the city build schools.",
            exampleNative = "Её municipal bond каждый год приносит проценты и помогает городу строить школы.",
            pos = "noun", semanticGroup = "city_law_money",
            quizConflicts = listOf(36911L, 36925L),
            fillInBlankDistractors = listOf("parking violation", "utility bill", "excess baggage", "file cabinet", "clerical error", "return label", "power outage", "press release", "tape measure", "sales pitch", "plea bargain", "court summons", "aisle seat", "life jacket", "carbon footprint")),

        WordEntity(id = 36914, setId = 369, languagePair = "en-ru", rarity = "EPIC",
            original = "civic engagement", transliteration = "[ˈsɪvɪk ɛnˈgeɪʤmənt]", translation = "гражданское участие",
            definition = "Taking an active part in the life of your town, not just living there.",
            definitionNative = "Когда жители не сидят дома, а голосуют, ходят на собрания и помогают району.",
            example = "Voting, volunteering and attending town meetings are all forms of civic engagement.",
            exampleNative = "Голосование, волонтёрство и походы на городские собрания — всё это формы civic engagement.",
            pos = "noun", semanticGroup = "city_law_control",
            quizConflicts = listOf(36905L, 36906L),
            fillInBlankDistractors = listOf("oxidative stress", "internal bleeding", "yellow journalism", "screwball comedy", "kinetic energy", "short selling", "muscle soreness", "magical realism", "crony capitalism", "native advertising", "cognitive dissonance", "greenhouse gas", "capital gain", "solar wind", "dynamic pricing")),

        WordEntity(id = 36915, setId = 369, languagePair = "en-ru", rarity = "EPIC",
            original = "ordinance", transliteration = "[ˈɔrdənəns]", translation = "муниципальное постановление",
            definition = "A law passed by a city council that applies only within that city.",
            definitionNative = "Закон местного масштаба: его принимает горсовет, и действует он только в своём городе.",
            example = "The city passed a new ordinance banning loud music in parks at night.",
            exampleNative = "Город принял новое ordinance, запрещающее громкую музыку в парках по ночам.",
            pos = "noun", semanticGroup = "city_law_rules",
            quizConflicts = listOf(36901L, 36906L, 36909L, 36911L, 36912L, 36918L, 36925L),
            fillInBlankDistractors = listOf("skyscraper", "aphorism", "silhouette", "pendant", "sonata", "curvature", "geyser", "tenement", "cartilage", "monologue", "freighter", "conjecture", "aquifer", "embroidery", "fuselage")),

        // ── city_planning_advanced (5) ─────────────────────────────────────

        WordEntity(id = 36916, setId = 369, languagePair = "en-ru", rarity = "EPIC",
            original = "foreclosure", transliteration = "[fɔrˈkloʊʒər]", translation = "изъятие заложенного жилья за долги",
            definition = "When a bank takes a home because the owner stopped paying the loan.",
            definitionNative = "Банк забирает дом, потому что хозяин перестал платить по ипотеке.",
            example = "They stopped paying the mortgage, and the bank began foreclosure.",
            exampleNative = "Они перестали платить по ипотеке, и банк начал foreclosure.",
            pos = "noun", semanticGroup = "city_law_property",
            fillInBlankDistractors = listOf("hibernation", "pollination", "fermentation", "choreography", "germination", "embroidery", "photosynthesis", "refrigeration", "circumnavigation", "levitation", "afforestation", "distillation", "archery", "chemotherapy", "meditation"),
            quizConflicts = listOf(36902L, 36907L, 36912L, 36922L, 36923L)),

        WordEntity(id = 36917, setId = 369, languagePair = "en-ru", rarity = "EPIC",
            original = "embezzlement", transliteration = "[ɛmˈbɛzəlmənt]", translation = "растрата, хищение",
            definition = "Secretly stealing money that you were trusted to look after at work.",
            definitionNative = "Кража денег, которые человеку доверили: бухгалтер тихо переводит их себе.",
            example = "The treasurer moved city money to his own account and was jailed for embezzlement.",
            exampleNative = "Казначей перевёл городские деньги на свой счёт и сел в тюрьму за embezzlement.",
            pos = "noun", semanticGroup = "city_law_abuse",
            quizConflicts = listOf(36908L, 36920L, 36925L),
            fillInBlankDistractors = listOf("philanthropy", "frugality", "insomnia", "embroidery", "seniority", "hypothermia", "craftsmanship", "nostalgia", "agility", "transparency", "stoicism", "hospitality", "eloquence", "resilience", "altruism")),

        WordEntity(id = 36918, setId = 369, languagePair = "en-ru", rarity = "EPIC",
            original = "bylaw", transliteration = "[ˈbaɪˌlɔ]", translation = "внутреннее правило (организации)",
            definition = "A rule that a club or other group writes for its own members.",
            definitionNative = "Норма, которую клуб или компания придумывает только для своих.",
            example = "The homeowners' association has a bylaw against keeping chickens in the yard.",
            exampleNative = "В товариществе домовладельцев есть bylaw, запрещающее держать кур во дворе.",
            pos = "noun", semanticGroup = "city_law_rules",
            quizConflicts = listOf(36901L, 36906L, 36909L, 36915L),
            fillInBlankDistractors = listOf("silhouette", "plunger", "sonata", "pedestal", "curvature", "monsoon", "pseudonym", "tenement", "metabolism", "geyser", "freighter", "montage", "denominator", "chandelier", "labyrinth")),

        WordEntity(id = 36919, setId = 369, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "alderman", transliteration = "[ˈɔldərmən]", translation = "олдермен, член городского совета",
            definition = "An elected council member who represents one part of a city.",
            definitionNative = "Депутат от одного района: жители голосуют, чтобы он говорил от их имени.",
            example = "Voters in our ward elected a new alderman to the city council.",
            exampleNative = "Избиратели нашего округа выбрали в городской совет нового alderman.",
            pos = "noun", semanticGroup = "city_law_officials",
            quizConflicts = listOf(36903L, 36904L, 36921L, 36924L),
            fillInBlankDistractors = listOf("sommelier", "numismatist", "prizefighter", "conquistador", "dowager", "progenitor", "auctioneer", "anesthesiologist", "footman", "epidemiologist", "couturier", "journeyman", "radiologist", "understudy", "wayfarer")),

        WordEntity(id = 36920, setId = 369, languagePair = "en-ru", rarity = "EPIC",
            original = "kickback", transliteration = "[ˈkɪkˌbæk]", translation = "откат (взятка)",
            definition = "A secret payment to someone who helped a company win a contract.",
            definitionNative = "Тайная плата чиновнику: фирма получила заказ и делится с ним деньгами.",
            example = "The builder got the contract and secretly paid the mayor a kickback.",
            exampleNative = "Строитель получил контракт и тайно заплатил мэру kickback.",
            pos = "noun", semanticGroup = "city_law_abuse",
            quizConflicts = listOf(36908L, 36911L, 36917L),
            fillInBlankDistractors = listOf("curvature", "sonata", "monologue", "silhouette", "metabolism", "latitude", "pedestal", "fallacy", "hypothesis", "plateau", "geyser", "pseudonym", "labyrinth", "turbine", "tenement")),

        // ── city_advanced_finance (5) ──────────────────────────────────────

        WordEntity(id = 36921, setId = 369, languagePair = "en-ru", rarity = "EPIC",
            original = "assessor", transliteration = "[əˈsɛsər]", translation = "оценщик (имущества)",
            definition = "An official who decides how much a house is worth for tax purposes.",
            definitionNative = "Чиновник, который осматривает ваш дом и говорит, сколько он стоит.",
            example = "The county assessor said our house was worth more, so our taxes went up.",
            exampleNative = "Окружной assessor сказал, что наш дом подорожал, и наши налоги выросли.",
            pos = "noun", semanticGroup = "city_law_officials",
            quizConflicts = listOf(36903L, 36904L, 36919L),
            fillInBlankDistractors = listOf("choreographer", "archaeologist", "ventriloquist", "linesman", "pediatrician", "chronicler", "radiologist", "beekeeper", "coroner", "lifeguard", "epidemiologist", "veterinarian", "midwife", "neurologist", "paramedic")),

        WordEntity(id = 36922, setId = 369, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "probate", transliteration = "[ˈproʊˌbeɪt]", translation = "утверждение завещания судом",
            definition = "The court process of confirming that a dead person's will is valid.",
            definitionNative = "Проверка последней воли покойного: без неё наследники дом не получат.",
            example = "Grandma left us her house, but we can't sell it until probate is over.",
            exampleNative = "Бабушка оставила нам свой дом, но продать его нельзя, пока не закончится probate.",
            pos = "noun", semanticGroup = "city_law_property",
            quizConflicts = listOf(36907L, 36916L),
            fillInBlankDistractors = listOf("hibernation", "photosynthesis", "germination", "syncopation", "polymerization", "afforestation", "levitation", "oscillation", "infatuation", "circumnavigation", "salinization", "fermentation", "matriculation", "transpiration", "pollination")),

        WordEntity(id = 36923, setId = 369, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "arrears", transliteration = "[əˈrɪrz]", translation = "просроченная задолженность",
            definition = "Money that is still owed because it was not paid on time.",
            definitionNative = "Деньги, которые надо было отдать ещё месяц назад, а они всё не отданы.",
            example = "After missing rent for three months, she finally paid off her arrears.",
            exampleNative = "Она три месяца не платила за аренду, но наконец погасила свою arrears.",
            pos = "noun", semanticGroup = "city_law_money",
            fillInBlankDistractors = listOf("aphorisms", "fallacies", "euphemisms", "solecisms", "premonitions", "libations", "vestments", "conjectures", "anachronisms", "isomers", "cadences", "hygrometers", "sonatas", "peregrinations", "syncopations"),
            quizConflicts = listOf(36902L, 36911L, 36916L)),

        WordEntity(id = 36924, setId = 369, languagePair = "en-ru", rarity = "EPIC",
            original = "constituent", transliteration = "[kənˈstɪʧuənt]", translation = "избиратель (из округа депутата)",
            definition = "A person who lives in the area that an elected official represents.",
            definitionNative = "Житель района, чьи интересы политик обязан отстаивать на своём посту.",
            example = "Since you live in the congressman's district, you are his constituent.",
            exampleNative = "Раз вы живёте в округе этого конгрессмена, вы — его constituent.",
            pos = "noun", semanticGroup = "city_law_officials",
            quizConflicts = listOf(36919L),
            fillInBlankDistractors = listOf("radiologist", "sommelier", "couturier", "progenitor", "chronicler", "predecessor", "accomplice", "adversary", "anesthesiologist", "choreographer", "understudy", "footman", "auctioneer", "neurologist", "stepfather")),

        WordEntity(id = 36925, setId = 369, languagePair = "en-ru", rarity = "EPIC",
            original = "appropriation", transliteration = "[əˌproʊpriˈeɪʃən]", translation = "бюджетное ассигнование",
            definition = "Public money that lawmakers officially set aside for one purpose.",
            definitionNative = "Деньги из казны, которые депутаты официально отвели строго на одну цель.",
            example = "The council approved a two-million-dollar appropriation for road repairs.",
            exampleNative = "Совет одобрил appropriation в размере двух миллионов долларов на ремонт дорог.",
            pos = "noun", semanticGroup = "city_law_money",
            quizConflicts = listOf(36911L, 36912L, 36913L, 36915L, 36917L),
            fillInBlankDistractors = listOf("aphorism", "monologue", "silhouette", "premonition", "eulogy", "sonata", "hallucination", "metamorphosis", "migraine", "abduction", "phobia", "superstition", "odyssey", "curfew", "apparition")),
    )
}
