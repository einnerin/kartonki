package com.example.kartonki.data

import com.example.kartonki.data.db.entity.WordEntity
import com.example.kartonki.data.db.entity.WordSetEntity

/**
 * English vocabulary — set 465.
 * Наука: физика — механика, энергия, электричество, оптика, термодинамика
 * (L3 / UNCOMMON + RARE).
 *
 * Расширение темы «Наука». Дополняет:
 *   - 37   (L2) — базовая научная лексика.
 *   - 55   (L3) — продвинутая научная лексика.
 *   - 70-74 (L4) — закономерности, процессы, продвинутые термины.
 *   - 216  (L3) — космос и небесные тела.
 *   - 218  (L3) — числа, фигуры, математика.
 *   - 219  (L2) — химия базовая.
 *   - 248  (L4) — химия углублённая.
 *   - 324  (L1) — наука для начинающих.
 *   - 325  (L5) — методология и философия науки.
 *
 * Подтема — физика B1-B2: понятия из учебника и научпопа.
 * Пять семантических групп:
 *   science_physics_mechanics    — acceleration, momentum, inertia, friction, torque
 *   science_physics_energy       — kinetic energy, potential energy, efficiency, mass, pressure
 *   science_physics_electricity  — voltage, current, resistance, circuit, magnetism
 *   science_physics_optics_waves — photon, refraction, reflection, lens, oscillation
 *   science_physics_thermo       — conduction, viscosity, buoyancy, equilibrium, insulator
 *
 * Исключены дубли (21 слово):
 *   - velocity, gravity, electron, charge, wavelength, frequency, spectrum,
 *     temperature, entropy, radiation — setId 1/2 (WordDataEnglish.kt, общая лексика).
 *   - weight, density, power, conductor, heat, vacuum — WordDataEnglishExpanded.kt.
 *   - energy — setId 1 + HealthFitness.
 *   - force — setId 324 (ScienceL1).
 *   - wave — Batch11.
 *   - convection — WeatherL4.
 *   - work — setId 22 (значение «работа = место»).
 *
 * Word IDs: 46501..46525 (setId × 100 + position).
 */
object WordDataEnglishSciencePhysics {

    val sets = listOf(
        WordSetEntity(
            id = 465,
            name = "Наука",
            description = "Физика: механика, электричество, оптика, термодинамика",
            languagePair = "en-ru",
            orderIndex = 465,
            topic = "Наука",
            level = 3,
        ),
    )

    val words = listOf(

        // ── science_physics_mechanics (механика и силы) ───────────────────────
        WordEntity(
            id = 46501, original = "acceleration", transliteration = "[ækˌseləˈreɪʃən]", translation = "ускорение",
            definition = "The rate at which velocity changes as something speeds up, slows down or turns.",
            definitionNative = "То, насколько быстро тело набирает ход, тормозит или меняет направление движения.",
            example = "At take-off, the plane's acceleration presses passengers back into their seats.",
            exampleNative = "При взлёте acceleration самолёта вжимает пассажиров в кресла.",
            rarity = "RARE", setId = 465, languagePair = "en-ru", pos = "noun",
            semanticGroup = "science_physics_mechanics", fillInBlankExclusions = listOf(46503L),
            fillInBlankDistractors = listOf("voltage", "viscosity", "refraction", "reflection", "buoyancy", "magnetism", "density", "frequency", "temperature", "altitude", "circuit", "insulator", "shadow", "length", "wingspan", "brightness", "wiring"),
            quizConflicts = listOf(46502L, 46503L)),
        WordEntity(
            id = 46502, original = "momentum", transliteration = "[moʊˈmentəm]", translation = "импульс",
            definition = "The quantity of motion a body has: its mass multiplied by its velocity.",
            definitionNative = "Произведение массы тела на его скорость: чем оно больше, тем труднее остановить тело.",
            example = "To find the momentum of a ball, multiply its mass by its velocity.",
            exampleNative = "Чтобы найти momentum мяча, умножьте его массу на скорость.",
            rarity = "RARE", setId = 465, languagePair = "en-ru", pos = "noun",
            semanticGroup = "science_physics_mechanics", fillInBlankExclusions = listOf(46501L, 46503L, 46504L, 46505L, 46509L),
            fillInBlankDistractors = listOf("acceleration", "torque", "pressure", "density", "friction", "volume", "resistance", "buoyancy", "temperature", "voltage", "viscosity", "diameter", "radius", "height", "colour", "surface area", "elasticity"),
            quizConflicts = listOf(46501L, 46503L, 46505L, 46506L, 46509L)),
        WordEntity(
            id = 46503, original = "inertia", transliteration = "[ɪˈnɜːrʃə]", translation = "инерция",
            definition = "A body's tendency to stay still or keep moving steadily until a force acts.",
            definitionNative = "Свойство тела сохранять текущее состояние движения или покоя, пока на него не подействует что-то.",
            example = "When the bus stops suddenly, inertia keeps the passengers moving forward.",
            exampleNative = "Когда автобус резко останавливается, inertia заставляет пассажиров двигаться вперёд.",
            rarity = "RARE", setId = 465, languagePair = "en-ru", pos = "noun",
            semanticGroup = "science_physics_mechanics", fillInBlankExclusions = listOf(46501L, 46502L, 46504L, 46505L),
            fillInBlankDistractors = listOf("friction", "gravity", "viscosity", "buoyancy", "magnetism", "pressure", "resistance", "torque", "voltage", "refraction", "reflection", "conduction", "electricity", "radiation", "equilibrium", "evaporation", "humidity"),
            quizConflicts = listOf(46501L, 46502L, 46504L, 46509L, 46524L)),
        WordEntity(
            id = 46504, original = "friction", transliteration = "[ˈfrɪkʃən]", translation = "трение",
            definition = "The force that resists when two touching surfaces slide past each other.",
            definitionNative = "Сила, которая мешает соприкасающимся поверхностям скользить друг по другу.",
            example = "Rub your hands together, and friction will quickly make them warm.",
            exampleNative = "Потрите ладони друг о друга, и friction быстро их согреет.",
            rarity = "UNCOMMON", setId = 465, languagePair = "en-ru", pos = "noun",
            semanticGroup = "science_physics_mechanics", fillInBlankExclusions = listOf(46501L, 46502L, 46503L, 46505L, 46513L),
            fillInBlankDistractors = listOf("gravity", "inertia", "magnetism", "buoyancy", "viscosity", "torque", "acceleration", "oscillation", "refraction", "reflection", "voltage", "equilibrium", "density", "elasticity", "evaporation", "condensation", "humidity"),
            quizConflicts = listOf(46513L, 46522L, 46505L, 46503L)),
        WordEntity(
            id = 46505, original = "torque", transliteration = "[tɔːrk]", translation = "момент силы",
            definition = "The turning effect of a force around an axis, as when you tighten a bolt.",
            definitionNative = "Вращающее действие на тело вокруг оси, как при затягивании болта ключом.",
            example = "A longer spanner gives you more torque, so a tight nut turns more easily.",
            exampleNative = "Более длинный гаечный ключ даёт больший torque, поэтому тугая гайка поворачивается легче.",
            rarity = "RARE", setId = 465, languagePair = "en-ru", pos = "noun",
            semanticGroup = "science_physics_mechanics", fillInBlankExclusions = listOf(46501L, 46502L, 46503L, 46504L),
            fillInBlankDistractors = listOf("friction", "inertia", "voltage", "current", "viscosity", "buoyancy", "magnetism", "gravity", "refraction", "reflection", "conduction", "equilibrium", "resistance", "radiation", "humidity", "insulation", "heat"),
            quizConflicts = listOf(46504L, 46510L, 46502L)),

        // ── science_physics_energy (энергия, масса, давление) ─────────────────
        WordEntity(
            id = 46506, original = "kinetic energy", transliteration = "[kɪˈnetɪk ˈenərdʒi]", translation = "кинетическая энергия",
            definition = "The ability to do work that a body has because it is moving.",
            definitionNative = "Способность тела совершить работу за счёт своего движения: чем быстрее оно летит, тем она больше.",
            example = "A flying ball has kinetic energy simply because it is moving.",
            exampleNative = "Летящий мяч обладает kinetic energy просто потому, что он движется.",
            rarity = "RARE", setId = 465, languagePair = "en-ru", pos = "noun",
            semanticGroup = "science_physics_energy", fillInBlankExclusions = listOf(46502L, 46507L, 46508L, 46509L, 46510L),
            fillInBlankDistractors = listOf("potential energy", "chemical energy", "nuclear energy", "solar energy", "electrical resistance", "surface tension", "voltage", "magnetism", "buoyancy", "viscosity", "refraction", "reflection", "conduction", "thermal insulation", "air pressure", "humidity", "natural light"),
            quizConflicts = listOf(46507L, 46509L, 46502L)),
        WordEntity(
            id = 46507, original = "potential energy", transliteration = "[pəˈtenʃəl ˈenərdʒi]", translation = "потенциальная энергия",
            definition = "The stored ability to do work that a body has thanks to its position or shape.",
            definitionNative = "Способность совершить работу, которую тело хранит благодаря своему положению или форме, как сжатая пружина.",
            example = "A book on a high shelf has potential energy because it could fall.",
            exampleNative = "Книга на высокой полке обладает potential energy, потому что может упасть.",
            rarity = "RARE", setId = 465, languagePair = "en-ru", pos = "noun",
            semanticGroup = "science_physics_energy", fillInBlankExclusions = listOf(46506L, 46508L, 46509L, 46510L),
            fillInBlankDistractors = listOf("kinetic energy", "solar energy", "electrical resistance", "electric current", "surface tension", "voltage", "magnetism", "buoyancy", "refraction", "conduction", "viscosity", "oscillation", "friction", "thermal insulation", "sound insulation", "natural light", "humidity"),
            quizConflicts = listOf(46506L, 46511L)),
        WordEntity(
            id = 46508, original = "efficiency", transliteration = "[ɪˈfɪʃənsi]", translation = "КПД",
            definition = "The share of input that comes back as useful output, with the rest lost as heat, noise or waste.",
            definitionNative = "Доля затраченной энергии, которая идёт на нужную работу, а не теряется впустую.",
            example = "An electric motor with high efficiency wastes very little energy as heat.",
            exampleNative = "Электродвигатель с высоким efficiency теряет в виде тепла очень мало энергии.",
            rarity = "RARE", setId = 465, languagePair = "en-ru", pos = "noun",
            semanticGroup = "science_physics_energy", fillInBlankExclusions = listOf(46506L, 46507L, 46509L, 46510L),
            fillInBlankDistractors = listOf("friction", "resistance", "viscosity", "pressure", "inertia", "mass", "density", "temperature", "humidity", "buoyancy", "refraction", "altitude", "radiation", "salinity", "acidity", "volume", "frequency")),
        WordEntity(
            id = 46509, original = "mass", transliteration = "[mæs]", translation = "масса",
            definition = "The amount of matter in a body; it is the same on Earth and the Moon.",
            definitionNative = "Мера того, сколько материи в теле: на Луне она такая же, как на Земле.",
            example = "The mass of this bag of flour is exactly one kilogram.",
            exampleNative = "У этого пакета муки mass ровно один килограмм.",
            rarity = "UNCOMMON", setId = 465, languagePair = "en-ru", pos = "noun",
            semanticGroup = "science_physics_energy", fillInBlankExclusions = listOf(46503L, 46506L, 46507L, 46508L, 46510L),
            fillInBlankDistractors = listOf("volume", "density", "pressure", "temperature", "momentum", "acceleration", "voltage", "resistance", "length", "height", "width", "depth", "thickness", "price", "speed", "colour", "age"),
            quizConflicts = listOf(46506L, 46502L, 46503L)),
        WordEntity(
            id = 46510, original = "pressure", transliteration = "[ˈpreʃər]", translation = "давление",
            definition = "The force acting on each unit of area, like air pushing on a tyre from inside.",
            definitionNative = "Сила, которая приходится на каждую единицу площади: например, так воздух действует на стенки шины изнутри.",
            example = "The deeper you dive, the greater the water pressure on your ears becomes.",
            exampleNative = "Чем глубже ныряешь, тем сильнее pressure воды на уши.",
            rarity = "UNCOMMON", setId = 465, languagePair = "en-ru", pos = "noun",
            semanticGroup = "science_physics_energy", fillInBlankExclusions = listOf(46506L, 46507L, 46508L, 46509L),
            fillInBlankDistractors = listOf("temperature", "viscosity", "buoyancy", "friction", "density", "inertia", "torque", "acceleration", "voltage", "reflection", "refraction", "efficiency", "conduction", "magnetism", "oscillation", "colour", "vapour"),
            quizConflicts = listOf(46505L, 46523L, 46511L)),

        // ── science_physics_electricity (электричество и магнетизм) ───────────
        WordEntity(
            id = 46511, original = "voltage", transliteration = "[ˈvoʊltɪdʒ]", translation = "напряжение",
            definition = "The difference in potential between two points of a circuit that drives charges along a wire.",
            definitionNative = "Разность потенциалов между двумя точками цепи: она и гонит заряды по проводу.",
            example = "Never touch these power lines, because they carry deadly high voltage.",
            exampleNative = "Никогда не трогайте эти линии электропередачи, ведь они под смертельно высоким voltage.",
            rarity = "RARE", setId = 465, languagePair = "en-ru", pos = "noun",
            semanticGroup = "science_physics_electricity", fillInBlankExclusions = listOf(46512L, 46513L, 46514L, 46515L),
            fillInBlankDistractors = listOf("friction", "pressure", "torque", "viscosity", "inertia", "density", "momentum", "acceleration", "refraction", "reflection", "humidity", "buoyancy", "altitude", "mass", "speed", "efficiency", "salinity"),
            quizConflicts = listOf(46512L, 46513L, 46507L, 46510L)),
        WordEntity(
            id = 46512, original = "current", transliteration = "[ˈkɜːrənt]", translation = "ток",
            definition = "The steady flow of electric charges through a wire, measured in amperes.",
            definitionNative = "Упорядоченное движение заряженных частиц по проводу; измеряется в амперах.",
            example = "Copper wires carry electric current from the socket to the lamp.",
            exampleNative = "По медным проводам электрический current идёт от розетки к лампе.",
            rarity = "UNCOMMON", setId = 465, languagePair = "en-ru", pos = "noun",
            semanticGroup = "science_physics_electricity", fillInBlankExclusions = listOf(46511L, 46513L, 46514L, 46515L),
            fillInBlankDistractors = listOf("resistance", "insulation", "friction", "magnetism", "pressure", "momentum", "inertia", "torque", "refraction", "reflection", "gravity", "viscosity", "buoyancy", "radiation", "equilibrium", "acceleration", "steam"),
            quizConflicts = listOf(46521L, 46514L, 46511L)),
        WordEntity(
            id = 46513, original = "resistance", transliteration = "[rɪˈzɪstəns]", translation = "сопротивление",
            definition = "How strongly a material fights the flow of electric charges, turning some of the energy into heat.",
            definitionNative = "Способность материала препятствовать потоку зарядов, превращая часть энергии в тепло.",
            example = "A long thin wire has more resistance than a short thick one, so less current flows.",
            exampleNative = "У длинного тонкого провода resistance больше, чем у короткого толстого, поэтому и ток слабее.",
            rarity = "RARE", setId = 465, languagePair = "en-ru", pos = "noun",
            semanticGroup = "science_physics_electricity", fillInBlankExclusions = listOf(46511L, 46512L, 46514L, 46515L),
            fillInBlankDistractors = listOf("friction", "viscosity", "magnetism", "inertia", "momentum", "pressure", "torque", "density", "buoyancy", "refraction", "reflection", "gravity", "humidity", "acceleration", "radiation", "equilibrium", "transparency"),
            quizConflicts = listOf(46504L, 46522L, 46525L, 46511L)),
        WordEntity(
            id = 46514, original = "circuit", transliteration = "[ˈsɜːrkɪt]", translation = "электрическая цепь",
            definition = "A closed loop along which electric charges can travel from a power source through devices and back.",
            definitionNative = "Замкнутая петля, по которой заряды идут от источника питания через приборы и обратно.",
            example = "When you press the switch, the circuit closes and the lamp lights up.",
            exampleNative = "Когда нажимаешь на выключатель, circuit замыкается и лампа загорается.",
            rarity = "UNCOMMON", setId = 465, languagePair = "en-ru", pos = "noun",
            semanticGroup = "science_physics_electricity", fillInBlankExclusions = listOf(46511L, 46512L, 46513L, 46515L),
            fillInBlankDistractors = listOf("insulator", "battery", "magnet", "voltage", "resistance", "socket", "cable", "photon", "prism", "pendulum", "compass", "thermometer", "spring", "friction", "microscope", "barometer", "lever"),
            quizConflicts = listOf(46512L)),
        WordEntity(
            id = 46515, original = "magnetism", transliteration = "[ˈmæɡnəˌtɪzəm]", translation = "магнетизм",
            definition = "The pull or push some materials and moving charges produce on iron, nickel and each other.",
            definitionNative = "Сила природы, из-за которой железо тянется к некоторым предметам, а стрелка компаса — к северу.",
            example = "It is magnetism that makes a compass needle point north.",
            exampleNative = "Именно magnetism заставляет стрелку компаса указывать на север.",
            rarity = "RARE", setId = 465, languagePair = "en-ru", pos = "noun",
            semanticGroup = "science_physics_electricity", fillInBlankExclusions = listOf(46511L, 46512L, 46513L, 46514L),
            fillInBlankDistractors = listOf("gravity", "friction", "inertia", "pressure", "conduction", "radiation", "momentum", "voltage", "refraction", "reflection", "viscosity", "buoyancy", "acceleration", "equilibrium", "evaporation", "oscillation", "humidity")),

        // ── science_physics_optics_waves (оптика и волны) ─────────────────────
        WordEntity(
            id = 46516, original = "photon", transliteration = "[ˈfoʊtɑːn]", translation = "фотон",
            definition = "The smallest possible packet of light or any other electromagnetic radiation.",
            definitionNative = "Наименьшая порция света или другого электромагнитного излучения; массы покоя у неё нет.",
            example = "Light is made of tiny particles, and each photon carries a little energy.",
            exampleNative = "Свет состоит из крошечных частиц, и каждый photon несёт немного энергии.",
            rarity = "RARE", setId = 465, languagePair = "en-ru", pos = "noun",
            semanticGroup = "science_physics_optics_waves", fillInBlankExclusions = listOf(46517L, 46518L, 46519L),
            fillInBlankDistractors = listOf("proton", "neutron", "electron", "atom", "molecule", "nucleus", "ion", "crystal", "lens", "mirror", "prism", "magnet", "wire", "circuit", "battery", "insulator", "shadow")),
        WordEntity(
            id = 46517, original = "refraction", transliteration = "[rɪˈfrækʃən]", translation = "преломление",
            definition = "The bend a light ray takes when it crosses into a medium where it travels at a different speed.",
            definitionNative = "Изгиб луча света при переходе в среду, где скорость его распространения становится иной.",
            example = "Because of refraction, a straw in a glass of water looks broken.",
            exampleNative = "Из-за refraction соломинка в стакане воды кажется сломанной.",
            rarity = "RARE", setId = 465, languagePair = "en-ru", pos = "noun",
            semanticGroup = "science_physics_optics_waves", fillInBlankExclusions = listOf(46516L, 46518L, 46519L, 46520L),
            fillInBlankDistractors = listOf("friction", "gravity", "magnetism", "viscosity", "buoyancy", "conduction", "inertia", "pressure", "evaporation", "radiation", "humidity", "acceleration", "equilibrium", "voltage", "momentum", "resistance", "insulation"),
            quizConflicts = listOf(46518L, 46519L)),
        WordEntity(
            id = 46518, original = "reflection", transliteration = "[rɪˈflekʃən]", translation = "отражение",
            definition = "The bouncing of light, sound or any other wave off a surface back into the medium it came from.",
            definitionNative = "Отскок света, звука или другой волны от поверхности обратно в ту среду, откуда она пришла.",
            example = "We see the Moon because of the reflection of sunlight from its surface.",
            exampleNative = "Мы видим Луну благодаря reflection солнечного света от её поверхности.",
            rarity = "UNCOMMON", setId = 465, languagePair = "en-ru", pos = "noun",
            semanticGroup = "science_physics_optics_waves", fillInBlankExclusions = listOf(46516L, 46517L, 46519L, 46520L),
            fillInBlankDistractors = listOf("conduction", "friction", "magnetism", "buoyancy", "viscosity", "inertia", "resistance", "acceleration", "evaporation", "condensation", "gravity", "equilibrium", "voltage", "torque", "momentum", "absence", "disappearance"),
            quizConflicts = listOf(46517L, 46519L)),
        WordEntity(
            id = 46519, original = "lens", transliteration = "[lenz]", translation = "линза",
            definition = "A curved piece of glass or plastic shaped to bend light rays and form a sharp picture beyond it.",
            definitionNative = "Изогнутый кусок стекла или пластика, преломляющий лучи света и собирающий из них чёткую картинку.",
            example = "This magnifying glass has a single curved lens that makes small letters look bigger.",
            exampleNative = "В этой лупе всего одна изогнутая lens, которая делает мелкие буквы крупнее на вид.",
            rarity = "UNCOMMON", setId = 465, languagePair = "en-ru", pos = "noun",
            semanticGroup = "science_physics_optics_waves", fillInBlankExclusions = listOf(46516L, 46517L, 46518L, 46520L),
            fillInBlankDistractors = listOf("wire", "magnet", "insulator", "circuit", "photon", "battery", "bulb", "spring", "handle", "ruler", "needle", "shadow", "pendulum", "lever", "cable", "hook", "blade"),
            quizConflicts = listOf(46517L, 46518L)),
        WordEntity(
            id = 46520, original = "oscillation", transliteration = "[ˌɑːsəˈleɪʃən]", translation = "колебание",
            definition = "A back-and-forth motion around a middle point, like a swinging pendulum or a vibrating string.",
            definitionNative = "Движение туда-обратно вокруг среднего положения, как у качающегося маятника или вибрирующей струны.",
            example = "Each full oscillation of the pendulum, there and back, takes two seconds.",
            exampleNative = "Каждое полное oscillation маятника, туда и обратно, занимает две секунды.",
            rarity = "RARE", setId = 465, languagePair = "en-ru", pos = "noun",
            semanticGroup = "science_physics_optics_waves", fillInBlankExclusions = listOf(46516L, 46517L, 46518L, 46519L),
            fillInBlankDistractors = listOf("reflection", "refraction", "collision", "acceleration", "voltage", "charge", "photon", "explosion", "lens", "insulator", "battery", "shadow", "length", "weight", "colour", "spring", "shape")),

        // ── science_physics_thermo (термодинамика и состояния вещества) ───────
        WordEntity(
            id = 46521, original = "conduction", transliteration = "[kənˈdʌkʃən]", translation = "теплопроводность",
            definition = "The movement of heat through a material as its particles pass energy to their neighbours.",
            definitionNative = "Передача энергии от горячих частиц тела соседним, более холодным, без перемещения вещества.",
            example = "Heat reaches the handle of a metal spoon in hot tea by conduction.",
            exampleNative = "Тепло доходит до ручки металлической ложки в горячем чае благодаря conduction.",
            rarity = "RARE", setId = 465, languagePair = "en-ru", pos = "noun",
            semanticGroup = "science_physics_thermo", fillInBlankExclusions = listOf(46522L, 46523L, 46524L, 46525L),
            fillInBlankDistractors = listOf("refraction", "reflection", "magnetism", "buoyancy", "oscillation", "inertia", "gravity", "insulation", "evaporation", "condensation", "acceleration", "momentum", "viscosity", "equilibrium", "resistance", "combustion", "freezing"),
            quizConflicts = listOf(46512L, 46525L)),
        WordEntity(
            id = 46522, original = "viscosity", transliteration = "[vɪˈskɑːsəti]", translation = "вязкость",
            definition = "How thick a fluid is, or how strongly its inner layers drag against one another as it flows.",
            definitionNative = "Густота жидкости — насколько сильно её внутренние слои тормозят друг друга при течении.",
            example = "Honey has a higher viscosity than water, so it pours much more slowly.",
            exampleNative = "У мёда более высокая viscosity, чем у воды, поэтому он льётся гораздо медленнее.",
            rarity = "RARE", setId = 465, languagePair = "en-ru", pos = "noun",
            semanticGroup = "science_physics_thermo", fillInBlankExclusions = listOf(46521L, 46523L, 46524L, 46525L),
            quizConflicts = listOf(46504L, 46513L),
            fillInBlankDistractors = listOf("voltage", "frequency", "pressure", "buoyancy", "acceleration", "torque", "momentum", "efficiency", "speed", "altitude", "volume", "brightness", "humidity", "transparency", "wavelength", "current")),
        WordEntity(
            id = 46523, original = "buoyancy", transliteration = "[ˈbɔɪənsi]", translation = "плавучесть",
            definition = "The upward push of a liquid or gas that helps a body float in it.",
            definitionNative = "Способность тела держаться на воде: жидкость выталкивает его вверх.",
            example = "The air in a life jacket gives it enough buoyancy to keep you afloat.",
            exampleNative = "Воздух в спасательном жилете придаёт ему достаточную buoyancy, чтобы держать вас на воде.",
            rarity = "RARE", setId = 465, languagePair = "en-ru", pos = "noun",
            semanticGroup = "science_physics_thermo", fillInBlankExclusions = listOf(46513L, 46521L, 46522L, 46524L, 46525L),
            fillInBlankDistractors = listOf("friction", "viscosity", "inertia", "torque", "gravity", "momentum", "acceleration", "resistance", "voltage", "refraction", "reflection", "conduction", "magnetism", "humidity", "radiation", "electricity", "brightness"),
            quizConflicts = listOf(46510L)),
        WordEntity(
            id = 46524, original = "equilibrium", transliteration = "[ˌiːkwəˈlɪbriəm]", translation = "равновесие",
            definition = "A state in which all the forces on a body cancel out and nothing changes.",
            definitionNative = "Состояние, когда все силы, действующие на тело, гасят друг друга и ничего не меняется.",
            example = "The scales are in equilibrium when both sides carry the same weight.",
            exampleNative = "Весы находятся в equilibrium, когда на обеих чашах одинаковый вес.",
            rarity = "RARE", setId = 465, languagePair = "en-ru", pos = "noun",
            semanticGroup = "science_physics_thermo", fillInBlankExclusions = listOf(46521L, 46522L, 46523L, 46525L),
            fillInBlankDistractors = listOf("motion", "acceleration", "oscillation", "rotation", "friction", "reflection", "orbit", "reverse", "danger", "conflict", "storage", "trouble", "transit", "decline", "fashion", "disorder", "demand"),
            quizConflicts = listOf(46503L)),
        WordEntity(
            id = 46525, original = "insulator", transliteration = "[ˈɪnsəˌleɪtər]", translation = "изолятор",
            definition = "A material that hardly lets heat or electric charges pass, used to block them where needed.",
            definitionNative = "Материал, почти не пропускающий тепло или электрические заряды; ставится там, где их надо удержать.",
            example = "Rubber is a good insulator, so electric cables are covered with it.",
            exampleNative = "Резина — хороший insulator, поэтому ею покрывают электрические кабели.",
            rarity = "RARE", setId = 465, languagePair = "en-ru", pos = "noun",
            semanticGroup = "science_physics_thermo", fillInBlankExclusions = listOf(46521L, 46522L, 46523L, 46524L),
            fillInBlankDistractors = listOf("conductor", "magnet", "battery", "lens", "circuit", "mirror", "metal", "antenna", "lubricant", "fuel", "solvent", "liquid", "gas", "fertiliser", "medicine", "detergent", "sweetener"),
            quizConflicts = listOf(46513L, 46521L)),
    )
}
