package com.jesus.a39puntosdefe

private fun moreQuestion(
    text: String,
    correct: String,
    wrong1: String,
    wrong2: String,
    wrong3: String
) = QuizQuestion(text, listOf(correct, wrong1, wrong2, wrong3), 0)

// Word counts come from the supplied 39-points PDF. Longer teachings receive more questions.
private val faithPointWordCounts = listOf(
    798, 385, 522, 365, 374, 384, 467, 409, 538, 517,
    579, 664, 701, 454, 460, 369, 656, 515, 453, 539,
    608, 381, 476, 907, 611, 411, 480, 393, 328, 588,
    481, 602, 510, 745, 526, 615, 591, 754, 447
)

fun expectedQuestionCount(pointId: Int): Int {
    if (pointId == REVIEW_ID) return 12
    val wordCount = faithPointWordCounts.getOrNull(pointId - 1) ?: return 0
    return when {
        wordCount < 400 -> 10
        wordCount < 500 -> 11
        wordCount < 600 -> 12
        else -> 13
    }
}

private val additionalFaithPointQuestions = mapOf(
    2 to listOf(
        moreQuestion("¿Qué naturaleza se atribuye al Creador, que no tiene carne ni huesos?", "Es espíritu", "Es un ser mortal", "Es una fuerza humana", "Es un cuerpo material")
    ),
    3 to listOf(
        moreQuestion("¿Desde cuándo formaba parte Jesucristo del plan de salvación?", "Desde antes de la fundación del mundo", "Desde el reinado de David", "Desde la destrucción de Jerusalén", "Desde el ministerio de Pablo"),
        moreQuestion("¿Qué título de Jesús se presenta como el Verbo que estaba en el principio?", "El Verbo", "El Consolador", "Elías", "El sumo sacerdote levita"),
        moreQuestion("¿Por medio de quién fueron hechas todas las cosas, según Juan 1?", "Por medio del Verbo, Jesucristo", "Por medio de Moisés", "Por medio de los ángeles caídos", "Por medio de los reyes de Israel")
    ),
    4 to listOf(
        moreQuestion("¿Qué puede hacer el Espíritu Santo cuando un creyente da testimonio?", "Dirigir sus palabras", "Reemplazar la Biblia", "Evitar que hable de su fe", "Conceder autoridad política"),
        moreQuestion("¿Qué ayuda a hacer el Espíritu Santo durante la oración?", "A pedir como conviene", "A dejar de orar", "A obtener riquezas", "A evitar toda responsabilidad"),
        moreQuestion("¿Qué debe pedir el creyente a Dios respecto al Espíritu Santo?", "Que lo mantenga en su vida", "Que lo aparte para siempre", "Que lo cambie por honores", "Que lo reserve solo para los profetas antiguos")
    ),
    5 to listOf(
        moreQuestion("¿Qué nombres recibe la serpiente antigua?", "Diablo y Satanás", "Mesías y Redentor", "Paráclito y Consolador", "Creador y Libertador")
    ),
    6 to listOf(
        moreQuestion("¿Qué consecuencia de la caída pasó a toda la humanidad?", "La muerte", "La inmortalidad inmediata", "La ausencia de pecado", "La vida angelical")
    ),
    7 to listOf(
        moreQuestion("¿Qué hizo posible el sacrificio de Jesucristo dentro del plan de Dios?", "La reconciliación con Dios", "La eliminación de toda responsabilidad", "La salvación por méritos humanos", "La fundación de un reino romano"),
        moreQuestion("¿Qué esperanza ofrece el plan de salvación a quienes creen y obedecen?", "La vida eterna", "La inmunidad ante toda dificultad", "La autoridad sobre otros pueblos", "La riqueza como recompensa garantizada")
    ),
    8 to listOf(
        moreQuestion("¿Qué representa la sangre de Cristo en el pacto con sus seguidores?", "La sangre derramada para el perdón de los pecados", "Una ofrenda para los gobernantes", "La sustitución de los mandamientos", "Una señal de poder terrenal"),
        moreQuestion("¿Qué proclamación se relaciona con la Cena del Señor?", "La muerte de Cristo", "La coronación de un rey", "La construcción del templo", "La caída de Jerusalén")
    ),
    9 to listOf(
        moreQuestion("¿Qué debe hacer una persona después de aceptar a Jesús como Salvador?", "Obedecer la doctrina del Evangelio", "Abandonar toda enseñanza bíblica", "Buscar la aprobación de los gobernantes", "Imitar las costumbres del mundo"),
        moreQuestion("¿Qué ejemplo orienta la conducta del creyente?", "La vida de Jesucristo", "La vida de los emperadores", "La tradición de cada época", "La conducta de sus adversarios"),
        moreQuestion("¿Qué relación presenta la fe con la obediencia al Evangelio?", "La fe se manifiesta al obedecer a Cristo", "La obediencia vuelve innecesaria la fe", "La fe depende de los méritos humanos", "La obediencia solo corresponde a los apóstoles")
    ),
    10 to listOf(
        moreQuestion("¿Qué representa el bautismo por inmersión?", "Sepultar la vida pecadora y comenzar una vida nueva", "Obtener un cargo en la Iglesia", "Evitar la necesidad de arrepentirse", "Recibir honores ante la comunidad"),
        moreQuestion("¿Qué acompaña a la fe como respuesta al pecado?", "Confesión y arrepentimiento", "Orgullo y silencio", "Venganza y acusación", "Indiferencia y desobediencia"),
        moreQuestion("¿Qué debe seguir al bautismo como parte de una vida nueva?", "Una vida de obediencia a Dios", "El regreso deliberado a la vida pecadora", "La búsqueda de poder político", "El abandono de la comunidad cristiana")
    ),
    11 to listOf(
        moreQuestion("¿Qué afirma Jesús acerca de la Ley mientras existan el cielo y la tierra?", "No desaparecerá ni una jota ni una tilde hasta que todo se cumpla", "Quedará anulada por completo", "Solo se aplicará a los gobernantes", "Será reemplazada por costumbres humanas"),
        moreQuestion("¿Qué importancia tiene guardar los mandamientos de Dios?", "Es una expresión de amor y obediencia", "Es una manera de comprar la salvación", "Solo tiene valor histórico", "Permite reemplazar la fe en Cristo"),
        moreQuestion("¿Quién dio los Diez Mandamientos a su pueblo?", "Dios", "El Imperio romano", "Los escribas de Babilonia", "Los discípulos después de Pentecostés")
    ),
    12 to listOf(
        moreQuestion("¿Qué acontecimiento recuerda el sábado semanal?", "La creación de los cielos y la tierra", "La coronación de Salomón", "La destrucción del templo", "El nacimiento de Moisés"),
        moreQuestion("¿En qué momento termina el sábado del Señor?", "Al ponerse el sol el sábado", "Al amanecer del domingo", "A medianoche del viernes", "Al ponerse el sol el domingo"),
        moreQuestion("¿Qué día de la semana es el séptimo día?", "Sábado", "Domingo", "Viernes", "Lunes"),
        moreQuestion("¿Qué ejemplo dio Jesús respecto al sábado?", "Lo guardó y enseñó su propósito para el ser humano", "Lo trasladó al primer día de la semana", "Lo dedicó al comercio", "Lo reservó únicamente para los sacerdotes")
    ),
    13 to listOf(
        moreQuestion("¿Qué debe examinar una persona antes de participar de la Cena del Señor?", "A sí misma", "La posición de los demás", "Las leyes del gobierno", "El calendario civil solamente"),
        moreQuestion("¿Qué simboliza el pan sin levadura de la Cena del Señor?", "El cuerpo de Cristo", "La corona de David", "Las tablas de la Ley", "El agua del bautismo"),
        moreQuestion("¿Qué simboliza el jugo de uva sin fermentar?", "La sangre de Cristo", "El río Jordán", "El maná del desierto", "El aceite de la unción"),
        moreQuestion("¿Qué recuerda la celebración anual de la Cena del Señor?", "La entrega y muerte de Jesús", "La creación del sábado", "El llamado de Abraham", "La caída de Babilonia")
    ),
    14 to listOf(
        moreQuestion("¿Qué relación tiene el lavatorio de pies con la enseñanza de Jesús?", "Es un ejemplo de servicio humilde", "Es una ceremonia para obtener riqueza", "Es un castigo por pecar", "Es una señal de autoridad civil"),
        moreQuestion("¿Qué actitud mostró Jesús al lavar los pies de sus discípulos?", "Humildad y servicio", "Orgullo y dominio", "Indiferencia y rechazo", "Temor a sus discípulos")
    ),
    15 to listOf(
        moreQuestion("¿Qué propósito cumple la organización de la Iglesia?", "Coordinar la proclamación del Evangelio y el servicio", "Gobernar a los países", "Reemplazar las Escrituras", "Acumular autoridad política"),
        moreQuestion("¿Qué debe promover la organización entre los creyentes?", "Unidad", "Competencia por cargos", "Aislamiento permanente", "División entre congregaciones")
    ),
    16 to listOf(
        moreQuestion("¿Cuál es el nombre bíblico de la organización del pueblo de Dios?", "La Iglesia de Dios", "La Iglesia de Roma", "El Reino de Israel", "La Sinagoga de los Apóstoles")
    ),
    17 to listOf(
        moreQuestion("¿Qué proporción de las ganancias corresponde al diezmo?", "La décima parte", "La mitad", "Una centésima parte", "La totalidad"),
        moreQuestion("¿Qué libro bíblico citado declara que el diezmo pertenece al Señor?", "Levítico", "Hechos", "Apocalipsis", "Rut"),
        moreQuestion("¿Con qué actitud deben darse las ofrendas?", "Con liberalidad y según las posibilidades", "Para comprar el perdón", "Solo para recibir reconocimiento", "Entregando necesariamente todas las posesiones"),
        moreQuestion("¿Qué responsabilidad expresa el diezmo para el creyente?", "Reconocer que una parte de sus ganancias pertenece a Dios", "Pagar por la salvación", "Comprar un cargo en la Iglesia", "Evitar ayudar a otras personas")
    ),
    18 to listOf(
        moreQuestion("¿Qué criterio guía la alimentación del pueblo de Dios?", "Lo que Dios enseñó en su Palabra", "Las modas de cada época", "Las preferencias de los gobernantes", "Las costumbres de los imperios"),
        moreQuestion("¿De qué alimentos debe apartarse el creyente?", "De los que la Palabra de Dios prohíbe", "De toda fruta", "De todos los alimentos cocidos", "De toda bebida"),
        moreQuestion("¿Qué distinción alimentaria se presenta en la ley bíblica?", "Entre animales limpios y no limpios", "Entre alimentos costosos y baratos", "Entre comida preparada y cruda", "Entre alimentos de Israel y de Egipto")
    ),
    19 to listOf(
        moreQuestion("¿Qué debe hacer el creyente con prácticas que degradan su cuerpo?", "Abandonarlas", "Ocultarlas", "Considerarlas parte del culto", "Practicarlas sin límite"),
        moreQuestion("¿Por qué se exhorta a mantener limpio el cuerpo?", "Porque es templo del Espíritu Santo", "Porque pertenece a los gobernantes", "Para alcanzar prestigio", "Para evitar toda enfermedad")
    ),
    20 to listOf(
        moreQuestion("¿Cómo responde el cristiano al mal que recibe?", "Procura vencer el mal con el bien", "Busca venganza personal", "Devuelve siempre la ofensa", "Obliga a otros a convertirse"),
        moreQuestion("¿Qué debe procurar el creyente para quienes lo adversan?", "Su bien y su salvación", "Su derrota por la fuerza", "Que abandonen sus hogares", "Que pierdan sus derechos civiles"),
        moreQuestion("¿Contra qué lucha principalmente el creyente?", "Contra poderes espirituales del mal", "Contra sus vecinos", "Contra toda autoridad civil", "Contra quienes no pertenecen a su familia")
    ),
    21 to listOf(
        moreQuestion("¿Quién es el Mediador de la Iglesia ante Dios?", "Jesucristo", "Moisés", "El rey David", "El profeta Elías"),
        moreQuestion("¿En nombre de quién se presentan las peticiones cristianas?", "En el nombre de Jesús", "En nombre de los apóstoles", "En nombre de los gobernantes", "En nombre de los ángeles"),
        moreQuestion("¿Cómo responde Dios a las oraciones?", "Conforme a su voluntad", "Siempre concediendo riqueza", "Sin considerar la petición", "Solo cuando se repiten una cantidad exacta de veces"),
        moreQuestion("¿Dónde está Jesús como Sumo Pontífice?", "A la diestra de Dios en los cielos", "En el trono de Roma", "En el templo de Jerusalén", "En el monte Sinaí")
    ),
    22 to listOf(
        moreQuestion("¿Qué deben hacer los ancianos de la Iglesia por una persona enferma?", "Orar por ella y ungirla con aceite", "Sustituir toda atención médica", "Aislarla de la congregación", "Exigirle una ofrenda")
    ),
    23 to listOf(
        moreQuestion("¿Qué expresa la frase «el Verbo se hizo carne»?", "Que Jesucristo nació como ser humano", "Que la Ley dejó de existir", "Que los ángeles se hicieron hombres", "Que el templo fue reconstruido"),
        moreQuestion("¿En qué plan estaba Jesucristo antes de la fundación del mundo?", "En el plan de salvación", "En un plan para gobernar Roma", "En la construcción de Jerusalén", "En la división de las tribus")
    ),
    24 to listOf(
        moreQuestion("¿En qué día de la semana fue crucificado Jesús según esta cronología?", "Miércoles", "Lunes", "Viernes", "Domingo"),
        moreQuestion("¿Cuánto tiempo permaneció Jesús en la tumba?", "Tres días y tres noches", "Un día y una noche", "Dos días completos", "Siete días y siete noches"),
        moreQuestion("¿En qué momento de la semana resucitó Jesús según esta cronología?", "Al final del sábado", "Al comienzo del domingo", "Al amanecer del viernes", "Al anochecer del miércoles"),
        moreQuestion("¿Qué señal anunció Jesús acerca de su muerte y resurrección?", "La señal de Jonás", "La señal del arco iris", "La señal de la zarza", "La señal de la escalera de Jacob")
    ),
    25 to listOf(
        moreQuestion("¿Cuánto tiempo reinarán Cristo y los redimidos en el Reino Milenial?", "Mil años", "Cien años", "Cuarenta años", "Un solo día"),
        moreQuestion("¿Dónde establecerá Cristo su reino cuando vuelva?", "En la tierra", "En Roma", "En el desierto de Sinaí", "En una ciudad construida por seres humanos"),
        moreQuestion("¿A quién entregará Cristo el reino al final del Milenio?", "A Dios Padre", "Al Imperio romano", "A los reyes de la tierra", "A los ángeles caídos"),
        moreQuestion("¿Qué clase de personas vivirán durante el Reino Milenial?", "Habrá redimidos inmortales y también personas mortales", "Solo habrá ángeles", "Solo vivirán los impíos resucitados", "Todos serán gobernantes terrenales")
    ),
    26 to listOf(
        moreQuestion("¿Qué astros no serán necesarios para iluminar la Nueva Jerusalén?", "El sol y la luna", "Marte y Venus", "Las estrellas y los cometas", "La Tierra y Júpiter"),
        moreQuestion("¿Qué será la tierra renovada para los salvos?", "Su hogar eterno", "Un lugar de paso por un día", "Un reino mortal", "Un sitio reservado a los ángeles")
    ),
    27 to listOf(
        moreQuestion("¿En qué fase del Reino de Dios viven los creyentes actualmente?", "En el Reino Espiritual de la Gracia", "En el Reino Milenial", "En el Reino Eterno después del Milenio", "En un reino terrenal de David"),
        moreQuestion("¿Qué ocurrirá después del Reino Milenial?", "Dios será todo en todos", "Comenzará otro reino romano", "La tierra volverá a ser destruida", "Los redimidos perderán su esperanza")
    ),
    28 to listOf(
        moreQuestion("¿Qué acontecimiento se considera señal de la pronta venida de Cristo?", "El recogimiento literal de Israel a Palestina", "La reconstrucción de Roma", "La división de Egipto", "El traslado de todos los pueblos a Jerusalén")
    ),
    29 to listOf(
        moreQuestion("¿Qué acontecimiento anterior sirve de modelo para el regreso visible de Cristo?", "Su ascensión a la diestra de Dios", "La coronación de David", "La salida de Egipto", "La caída de Babilonia")
    ),
    30 to listOf(
        moreQuestion("¿De quién provino la profecía bíblica?", "Del Espíritu Santo que inspiró a hombres santos", "De la voluntad de los gobernantes", "De la imaginación de los pueblos", "De los cálculos de los comerciantes"),
        moreQuestion("¿Qué permite estudiar la profecía?", "Las señales de los tiempos y la cercanía de Cristo", "La fecha exacta del fin del mundo", "Los planes de los imperios antiguos", "La prosperidad material de cada nación"),
        moreQuestion("¿Qué actitud debe acompañar el estudio de la profecía?", "Atender a la palabra inspirada", "Fijar fechas por cuenta propia", "Despreciar las Escrituras", "Seguir rumores sin examinarlos")
    ),
    31 to listOf(
        moreQuestion("¿Qué clase de señales se consideran al reconocer los últimos tiempos?", "Políticas, religiosas, físicas, sociales e industriales", "Solo astronómicas", "Únicamente económicas", "Exclusivamente militares"),
        moreQuestion("¿Qué esperanza anuncian las señales de los últimos tiempos?", "La pronta segunda venida de Cristo", "La permanencia eterna de los imperios", "La eliminación de toda profecía", "La ausencia de juicio")
    ),
    32 to listOf(
        moreQuestion("¿En qué estado permanece una persona después de morir?", "En inconsciencia hasta la resurrección", "Consciente en un cuerpo inmortal", "Reencarnada en otro ser", "Gobernando desde el cielo"),
        moreQuestion("¿Dónde permanece el ser humano muerto hasta la resurrección?", "En el sepulcro", "En un reino milenial", "En el mar de Galilea", "En la Nueva Jerusalén"),
        moreQuestion("¿Qué sucede con los pensamientos de una persona cuando muere?", "Perecen", "Se convierten en ángeles", "Gobiernan desde el cielo", "Regresan en otra persona"),
        moreQuestion("¿Cuál es el destino final de los impíos según esta enseñanza?", "La muerte eterna", "La inmortalidad en el cielo", "Una nueva vida en la tierra", "La reencarnación")
    ),
    33 to listOf(
        moreQuestion("¿Cuándo resucitarán los impíos muertos para el juicio final?", "Al final de los mil años", "Antes del nacimiento de Cristo", "Al inicio de la creación", "Al principio del Reino de la Gracia"),
        moreQuestion("¿Cómo se describe el castigo final de los impíos?", "La segunda muerte y destrucción completa", "Una vida eterna de tormento consciente", "Una nueva oportunidad sin juicio", "Una vida mortal en el Reino Milenial"),
        moreQuestion("¿Qué representa el lago de fuego en el juicio final?", "La segunda muerte", "El bautismo de los creyentes", "El inicio del Reino de la Gracia", "La purificación de la Nueva Jerusalén")
    ),
    34 to listOf(
        moreQuestion("¿Cuáles son las tres cosas que las Escrituras condenan?", "La concupiscencia de la carne, de los ojos y el orgullo de la vida", "La oración, el ayuno y la caridad", "La fe, la esperanza y el amor", "El trabajo, el descanso y el estudio"),
        moreQuestion("¿Qué actitudes pueden alimentar las prácticas mundanas?", "Envidia, codicia y disputas", "Humildad, paciencia y servicio", "Oración, fe y esperanza", "Templanza, justicia y misericordia"),
        moreQuestion("¿En qué debe edificarse la vida del creyente?", "En las cosas espirituales", "En la búsqueda de lujos", "En la competencia por honores", "En la acumulación de poder"),
        moreQuestion("¿Qué debe hacer una persona con aquello que alimenta la codicia y el orgullo?", "Apartarse de esas prácticas", "Promoverlas en su familia", "Considerarlas necesarias para la fe", "Buscar más reconocimiento mediante ellas")
    ),
    35 to listOf(
        moreQuestion("¿Qué postura mantiene la Iglesia respecto a las festividades paganas?", "No observarlas", "Observarlas como mandamientos bíblicos", "Celebrarlas como días de reposo", "Reemplazar con ellas las fiestas de Dios"),
        moreQuestion("¿Qué día semanal se reconoce como reposo bíblico?", "El sábado", "El domingo", "El lunes", "El viernes"),
        moreQuestion("¿Por qué no se observan estas festividades como ordenanzas bíblicas?", "Se consideran de origen pagano y no bíblico", "Fueron ordenadas en el Sinaí", "Son parte de las fiestas de las Semanas", "Conmemoran la creación del sábado")
    ),
    36 to listOf(
        moreQuestion("¿Cuántas plagas finales describe Apocalipsis 16?", "Siete", "Tres", "Diez", "Doce"),
        moreQuestion("¿Cuándo se cumplirán las siete últimas plagas?", "Antes y durante la segunda venida de Cristo", "Antes de la creación", "Después de que desaparezca el juicio", "Durante el ministerio de los apóstoles"),
        moreQuestion("¿Qué expresan las siete últimas plagas?", "La ira de Dios contra el pecado", "La promesa de un nuevo templo", "La restauración de Jerusalén", "La elección de los apóstoles"),
        moreQuestion("¿Qué efecto causarán los acontecimientos representados por las plagas?", "Gran aflicción y terror", "Prosperidad sin sufrimiento", "La desaparición de toda profecía", "La conversión de todos los imperios")
    ),
    37 to listOf(
        moreQuestion("¿Qué poder advierte el mensaje del tercer ángel?", "La Bestia, un poder diabólico", "El poder del Espíritu Santo", "El reino eterno de Dios", "La organización de la Iglesia"),
        moreQuestion("¿Qué ofrece aceptar el mensaje del tercer ángel?", "Escapar de la ira de Dios", "Evitar toda obediencia", "Obtener autoridad sobre las naciones", "Vivir sin enfrentar pruebas"),
        moreQuestion("¿Qué anuncia la Iglesia de Dios mediante el mensaje del tercer ángel?", "Una advertencia contra el poder de la Bestia", "La aceptación de la autoridad de la Bestia", "El abandono de las profecías", "La sustitución del Evangelio por tradiciones")
    ),
    38 to listOf(
        moreQuestion("¿Qué debe caracterizar la vida en común de los esposos?", "Amor y ayuda mutua", "Competencia y dominio", "Indiferencia y separación", "Búsqueda de honores públicos"),
        moreQuestion("¿Qué compromiso mutuo describe la enseñanza matrimonial?", "Respetarse hasta la muerte", "Separarse ante cualquier desacuerdo", "Evitar formar un hogar", "Buscar siempre la aprobación de terceros"),
        moreQuestion("¿Qué ocurre cuando una comisión ministerial confirma una causa bíblica para el divorcio?", "La Iglesia no condena un nuevo matrimonio", "Se anula todo matrimonio anterior", "Se prohíbe volver a congregarse", "Se exige permanecer sin participar de la Iglesia"),
        moreQuestion("¿Qué es más importante que los adornos de una ceremonia matrimonial?", "Cumplir los mandamientos de Dios", "Usar coronas y vestimenta especial", "Seguir las costumbres de cada sociedad", "Hacer una celebración ostentosa")
    ),
    39 to listOf(
        moreQuestion("¿Qué tres fiestas continúan en la era cristiana?", "Pascua, Pentecostés y Cabañas", "Purim, Hanukkah y Año Nuevo", "Navidad, Cuaresma y Viernes Santo", "Luna nueva, jubileo y coronación"),
        moreQuestion("¿Con qué otros nombres se conocen Pentecostés y la fiesta de las Cabañas?", "Fiesta de las Semanas y Tabernáculos", "Fiesta de los Purim y Jubileo", "Fiesta de la Luna y los Panes", "Cuaresma y Viernes Santo")
    )
)

fun additionalQuestionsForFaithPoint(pointId: Int): List<QuizQuestion> =
    additionalFaithPointQuestions[pointId].orEmpty()
