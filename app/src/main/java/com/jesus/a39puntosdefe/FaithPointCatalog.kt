package com.jesus.a39puntosdefe

data class FaithPointContent(
    val id: Int,
    val title: String,
    val belief: String,
    val references: String,
    val questions: List<QuizQuestion> = emptyList()
)

private fun fq(
    text: String,
    correct: String,
    wrong1: String,
    wrong2: String,
    wrong3: String
) = QuizQuestion(text, listOf(correct, wrong1, wrong2, wrong3), 0)

val faithPointCatalog: List<FaithPointContent> = listOf(
    FaithPointContent(
        1, "Palabra de Dios",
        "Creemos que la Santa Biblia, con sus divisiones del Antiguo y Nuevo Testamento, es la Palabra de Dios divinamente inspirada. Es infalible en su enseñanza y contiene la completa voluntad y revelación de Dios para la humanidad.",
        "2 Timoteo 3:16–17; 2 Pedro 1:19–21; Isaías 45:23; Hebreos 4:12; Mateo 24:35; Apocalipsis 22:18–19"
    ),
    FaithPointContent(
        2, "El Creador",
        "Creemos que Dios es la suprema deidad del universo, el Todopoderoso Creador. Con su poder sostiene los cielos, la tierra y todo lo que existe en ellos.",
        "Hechos 17:24–28; Génesis 1:1; Apocalipsis 1:7; Salmos 124:8; Nehemías 9:6; Isaías 40:28; Salmos 55:22",
        listOf(
            fq("¿Quién es el Creador de los cielos, la tierra y todo lo que existe?", "Dios, el Todopoderoso", "La humanidad", "Los ángeles", "La naturaleza por sí misma"),
            fq("¿Qué hace Dios con su poder?", "Sostiene todas las cosas creadas", "Deja el universo sin cuidado", "Sostiene solo a Israel", "Sostiene únicamente los cielos"),
            fq("¿Qué atributo identifica a Dios como Creador?", "Es la suprema deidad del universo", "Es uno de muchos dioses iguales", "Es un ser creado", "Es un gobernante terrenal"),
            fq("¿Qué abarca la creación que Dios sostiene?", "Los cielos, la tierra y todo lo que hay en ellos", "Solo la tierra", "Solo los seres humanos", "Únicamente las estrellas"),
            fq("¿Qué capacidad se atribuye a Dios como Creador?", "Es Todopoderoso", "Depende de la fuerza humana", "Tiene poder limitado a un pueblo", "Fue creado por otro ser")
        )
    ),
    FaithPointContent(
        3, "El único Hijo engendrado de Dios",
        "Creemos que Jesús de Nazaret es el único Hijo de Dios, engendrado por el Espíritu Santo y concebido por la Virgen María. Él es el Cristo o Mesías enviado por Dios como Salvador y Redentor.",
        "Juan 3:16; 4:9; 1:18; 6:65; Mateo 1:18–25; 16:16; Isaías 7:14; Lucas 1:26–36; 2:6–32; Tito 2:14",
        listOf(
            fq("¿Quién es Jesús de Nazaret?", "El único Hijo de Dios", "Un ángel creado", "Un profeta sin relación con Dios", "Un rey romano"),
            fq("¿Cómo fue concebido Jesús?", "Por el Espíritu Santo y la Virgen María", "Por una familia sacerdotal", "Por José sin intervención divina", "Por un nacimiento en Jerusalén"),
            fq("¿Qué significan los títulos Cristo y Mesías?", "El enviado de Dios como Salvador y Redentor", "Un título para los apóstoles", "El nombre de un lugar", "Un cargo del Imperio romano"),
            fq("¿Quién envió a Jesús al mundo?", "Dios", "El Sanedrín", "El Imperio romano", "Los discípulos"),
            fq("¿Para qué fue enviado Jesús?", "Para ser Salvador y Redentor", "Para establecer un reino romano", "Para reemplazar a los profetas", "Para fundar una nación política")
        )
    ),
    FaithPointContent(
        4, "El Espíritu Santo",
        "Creemos que el Espíritu Santo, también llamado Santo Paráclito, es el Consolador prometido por Jesucristo. Reside en quienes buscan a Dios, guía hacia la verdad y la justicia y ayuda a dar testimonio. Su presencia se manifiesta en palabra y en los frutos del Espíritu al guardar los mandamientos de Dios.",
        "Juan 14:15–19; 16:13; Lucas 11:9–13; Hechos 1:8; Romanos 5:5; Gálatas 5:22–26; 1 Corintios 12:7–11",
        listOf(
            fq("¿Qué otro nombre recibe el Espíritu Santo?", "El Santo Paráclito", "El Ángel del Pacto", "El Hijo del Hombre", "El rey de Israel"),
            fq("¿Quién prometió el Consolador?", "Jesucristo", "Moisés", "El rey David", "Juan el Bautista"),
            fq("¿A quién acompaña el Espíritu Santo?", "A quienes buscan diligentemente a Dios", "A quienes rechazan a Dios", "Solo a los gobernantes", "Únicamente a los profetas antiguos"),
            fq("¿Hacia dónde guía el Espíritu Santo?", "Hacia la verdad y la justicia", "Hacia la riqueza y el poder", "Hacia la venganza", "Hacia las tradiciones humanas"),
            fq("¿Qué ayuda a hacer el Espíritu Santo?", "Dar testimonio de Dios", "Evitar todo mandamiento", "Gobernar las naciones", "Reemplazar las Sagradas Escrituras")
        )
    ),
    FaithPointContent(
        5, "La Serpiente Antigua",
        "Creemos que Satanás es la serpiente antigua, llamada Diablo y Satanás, y que es adversario de Dios y de su pueblo.",
        "Apocalipsis 20:2; 1 Pedro 5:8; 2 Corintios 11:14; Mateo 13:39; Efesios 6:10–12",
        listOf(
            fq("¿A quién identifica la expresión «la serpiente antigua»?", "A Satanás, llamado Diablo", "Al apóstol Pedro", "A un rey de Israel", "Al Espíritu Santo"),
            fq("¿Contra quién es adversario Satanás?", "Contra Dios y su pueblo", "Contra los imperios antiguos solamente", "Contra los ángeles fieles", "Contra la creación inanimada"),
            fq("¿Cuál es otro nombre de la serpiente antigua?", "El Diablo", "El Consolador", "El Mesías", "El Creador"),
            fq("¿Qué actitud se atribuye a Satanás?", "Se opone a Dios y a su pueblo", "Guía a los creyentes a la justicia", "Redime a la humanidad", "Sostiene los cielos"),
            fq("¿Con qué figura bíblica se describe a Satanás?", "Como adversario", "Como mediador", "Como creador", "Como sumo sacerdote")
        )
    ),
    FaithPointContent(
        6, "La Caída del Hombre",
        "Creemos que el ser humano fue creado perfecto, pero desobedeció y cayó de la gracia de Dios. La caída trajo imperfección, muerte y maldición, consecuencias que alcanzan a toda la humanidad.",
        "Génesis 1:26–31; 3:8–20; 1 Corintios 15:21; Romanos 5:12",
        listOf(
            fq("¿Cómo fue creado inicialmente el ser humano?", "Como un ser perfecto", "Como un ser inmortal que nunca podía pecar", "Como un ángel", "Como un ser sin libertad"),
            fq("¿Qué llevó al ser humano a caer de la gracia de Dios?", "La desobediencia", "La falta de conocimiento científico", "La mortalidad de los animales", "La construcción de ciudades"),
            fq("¿Qué consecuencias se relacionan con la caída?", "Imperfección, muerte y maldición", "Inmortalidad y dominio eterno", "Riqueza y poder", "La desaparición del pecado"),
            fq("¿A quiénes alcanza el efecto de la caída?", "A toda la humanidad", "Solo a Adán", "Solo a los reyes", "Únicamente a quienes vivieron antes de Moisés"),
            fq("¿Qué perdió el hombre al desobedecer?", "La gracia de Dios", "La capacidad de trabajar", "El idioma hebreo", "La posibilidad de formar familias")
        )
    ),
    FaithPointContent(
        7, "El Plan Divino de Salvación",
        "Creemos que Dios estableció un plan de salvación para librar a la humanidad de las consecuencias de la caída. Dios envió a su Hijo Jesucristo para pagar la deuda de todos y hacer posible la salvación y la vida eterna.",
        "Juan 3:16; 10:1–7; Hechos 4:12; Romanos 5:11; 1 Pedro 1:18–19; Hebreos 9:13–14, 28",
        listOf(
            fq("¿Quién estableció el plan divino de salvación?", "Dios", "Los apóstoles", "El Imperio romano", "Los profetas por cuenta propia"),
            fq("¿De qué busca librar a la humanidad ese plan?", "De las consecuencias de la caída", "De toda responsabilidad moral", "De la vida en comunidad", "De las leyes civiles"),
            fq("¿A quién envió Dios como parte de su plan?", "A Jesucristo, su Hijo", "A un rey terrenal", "A un ejército de ángeles", "A Moisés por segunda vez"),
            fq("¿Qué hizo Jesucristo por la humanidad?", "Pagó la deuda de todos", "Eliminó la necesidad de obedecer", "Fundó un imperio terrenal", "Cambió los mandamientos"),
            fq("¿Qué hizo posible el plan de salvación?", "La redención y la vida eterna", "La inmortalidad humana desde el nacimiento", "La ausencia de juicio", "La prosperidad material para todos")
        )
    ),
    FaithPointContent(
        8, "La Sangre de Cristo",
        "Creemos que la sangre de Cristo fue derramada para la remisión de los pecados y que la expiación se realizó en la cruz.",
        "Mateo 26:28; Hechos 20:28; Romanos 3:25; Lucas 24:47; Hechos 10:43; Filipenses 2:8–12",
        listOf(
            fq("¿Para qué fue derramada la sangre de Cristo?", "Para la remisión de los pecados", "Para establecer un reino romano", "Para reemplazar la oración", "Para cancelar la creación"),
            fq("¿Dónde se realizó la expiación?", "En la cruz", "En el templo de Jerusalén", "En el monte Sinaí", "En el río Jordán"),
            fq("¿Qué ofrece la remisión de los pecados?", "Perdón de los pecados", "La eliminación de los mandamientos", "Poder político", "Inmortalidad inmediata"),
            fq("¿De quién es la sangre relacionada con la expiación?", "De Cristo", "De los profetas", "De los sacerdotes levitas", "De los apóstoles"),
            fq("¿Qué acto de Cristo hizo posible la expiación?", "Su entrega y muerte en la cruz", "Su coronación como rey romano", "La construcción de un templo", "La fundación de una escuela")
        )
    ),
    FaithPointContent(
        9, "La Obediencia",
        "Creemos que cada persona debe creer en Jesucristo y aceptarlo como Salvador personal, obedecer la doctrina del Evangelio e imitar la vida de Jesús para recibir los beneficios del plan de salvación.",
        "Hechos 4:12; Lucas 24:47; Romanos 10:6–10; 1 Juan 5:10–14; Romanos 6:16–18",
        listOf(
            fq("¿En quién debe creer cada persona?", "En Cristo Jesús", "En los gobernantes", "En los ángeles", "En sus propios méritos"),
            fq("¿Cómo se debe aceptar a Jesús?", "Como Salvador personal", "Como un maestro sin autoridad", "Como un rey romano", "Como uno de muchos dioses"),
            fq("¿Qué se debe obedecer?", "La doctrina del Evangelio", "Las costumbres de cada imperio", "Solo las reglas civiles", "Las tradiciones que contradicen el Evangelio"),
            fq("¿Qué ejemplo deben imitar los creyentes?", "La vida de Jesús", "La vida de los gobernantes", "La conducta de los adversarios", "Las costumbres de pueblos antiguos"),
            fq("¿Para qué sirve esta obediencia?", "Para recibir los beneficios del plan de salvación", "Para comprar el perdón", "Para evitar toda dificultad", "Para obtener autoridad política")
        )
    ),
    FaithPointContent(
        10, "Los términos del Evangelio",
        "Creemos que los términos del Evangelio incluyen fe en Dios y en Jesucristo, confesión y arrepentimiento del pecado, y bautismo de agua por inmersión. El bautismo representa sepultar la vida pecadora y levantarse a una vida nueva de obediencia a Dios.",
        "Hebreos 11:6; Romanos 10:9–10, 17; 6:1; Gálatas 3:26–27; Lucas 13:3; Hechos 2:38; 3:19",
        listOf(
            fq("¿En quién se debe tener fe como parte del Evangelio?", "En Dios y en su Hijo Jesucristo", "Solo en las autoridades civiles", "En los ángeles y profetas", "En las obras materiales"),
            fq("¿Qué respuesta al pecado incluye el Evangelio?", "Confesión y arrepentimiento", "Indiferencia y orgullo", "Ocultarlo y continuar", "Culpar siempre a otros"),
            fq("¿Cómo se realiza el bautismo de agua del Evangelio?", "Por inmersión", "Solo con una oración privada", "Mediante una aspersión simbólica sin agua", "Por imposición de manos únicamente"),
            fq("¿Qué representa el bautismo?", "La sepultura de la vida pecadora y el comienzo de una vida nueva", "La entrada a un cargo político", "La eliminación de la fe", "El fin de la obediencia a Dios"),
            fq("¿Cómo debe vivirse la vida nueva?", "En obediencia a Dios", "Sin mandamientos", "Aislada de toda comunidad", "Buscando honores humanos")
        )
    ),
    FaithPointContent(
        11, "Los Diez Mandamientos",
        "Creemos que los Diez Mandamientos son la Constitución eterna de Dios y que su pueblo debe observarlos también en esta época.",
        "Éxodo 20:1–17; Santiago 2:9–10; 1 Corintios 7:19; Mateo 5:18–19; 1 Juan 2:24; 3:4",
        listOf(
            fq("¿Cómo se consideran los Diez Mandamientos?", "La Constitución eterna de Dios", "Una ley temporal del Imperio romano", "Una colección de proverbios", "Una tradición sin vigencia"),
            fq("¿Quién debe observar los Diez Mandamientos?", "El pueblo de Dios", "Solo los sacerdotes antiguos", "Solo los gobernantes", "Únicamente el pueblo de Israel en el pasado"),
            fq("¿Siguen teniendo vigencia en esta época?", "Sí, deben observarse", "No, fueron anulados por completo", "Solo tienen valor histórico", "Únicamente se cumplen en sábado"),
            fq("¿Quién dio los mandamientos?", "Dios", "Los apóstoles", "El Senado romano", "Los reyes de Egipto"),
            fq("¿Qué afirmación describe los Diez Mandamientos?", "Son mandamientos eternos de Dios", "Cada generación inventa sus mandamientos", "Son solo tradiciones", "La obediencia reemplaza la fe")
        )
    ),
    FaithPointContent(
        12, "El Sábado del Señor",
        "Creemos que el cuarto mandamiento establece guardar el séptimo día, el sábado, como sagrado y santo desde la puesta del sol del viernes hasta la puesta del sol del sábado. Es un recordatorio de la creación dado al pueblo de Dios.",
        "Génesis 2:2–3; Éxodo 20:8–11; Isaías 58:13; Hebreos 4:4–11; Lucas 4:16; Marcos 2:27–28; Levítico 23:32",
        listOf(
            fq("¿Qué día de la semana se observa como sábado?", "El séptimo día", "El primer día", "El tercer día", "El quinto día"),
            fq("¿Cuándo comienza el sábado del Señor?", "Al ponerse el sol el viernes", "Al amanecer el domingo", "Al mediodía del viernes", "A medianoche del sábado"),
            fq("¿Cuándo termina el sábado?", "Al ponerse el sol el sábado", "Al amanecer del sábado", "Al ponerse el sol el domingo", "Al mediodía del viernes"),
            fq("¿Cómo debe guardarse el sábado?", "Como día sagrado y santo", "Como día de comercio obligatorio", "Como una festividad anual", "Como un día sin significado"),
            fq("¿Qué recuerda el sábado?", "La creación", "La salida de Egipto únicamente", "El nacimiento de Jesús", "La destrucción de Jerusalén")
        )
    ),
    FaithPointContent(
        13, "La Pascua Cristiana",
        "Creemos que la Cena del Señor es una ordenanza de la Iglesia que conmemora la muerte de Cristo y se observa anualmente al comienzo del día 14 de Nisán. Se usan pan sin levadura y jugo de uva sin fermentar, que representan su cuerpo y su sangre.",
        "Levítico 23:5–27; Mateo 26:26–29; Lucas 22:7–29; 1 Corintios 11:1–2, 18–31; Juan 19:14–15, 31",
        listOf(
            fq("¿Qué conmemora la Cena del Señor?", "La muerte de Cristo", "La creación del mundo", "La coronación de David", "El éxodo de Babilonia"),
            fq("¿Con qué frecuencia se observa?", "Anualmente", "Cada semana", "Cada mañana", "Una sola vez en la vida"),
            fq("¿En qué fecha se observa la Cena del Señor?", "Al comienzo del día 14 de Nisán", "El primer domingo de cada mes", "El día 1 de enero", "El día 10 de Tishrei"),
            fq("¿Qué pan se usa en la celebración?", "Pan sin levadura", "Pan con levadura", "Pan de cebada dulce", "No se usa pan"),
            fq("¿Qué representan el pan y el jugo de uva?", "El cuerpo y la sangre de Cristo", "La Ley y los Profetas", "El cielo y la tierra", "La Iglesia y el templo")
        )
    ),
    FaithPointContent(
        14, "El Lavatorio de Pies",
        "Creemos que Jesús enseñó el lavatorio de pies como ejemplo para practicar la humildad. Esta enseñanza se practica en conexión con la Pascua del Señor.",
        "Juan 13; Lucas 14:11; Santiago 4:10; 1 Pedro 2:21; 1 Timoteo 5:9–10",
        listOf(
            fq("¿Quién enseñó el lavatorio de pies?", "Jesús", "El rey David", "El apóstol Pablo", "El profeta Isaías"),
            fq("¿Qué virtud enseña el lavatorio de pies?", "La humildad", "El orgullo", "La riqueza", "La autoridad política"),
            fq("¿Cómo se entiende esta práctica?", "Como un ejemplo para los creyentes", "Como un castigo", "Como una ceremonia de coronación", "Como un rito de purificación de alimentos"),
            fq("¿Con qué celebración se conecta el lavatorio?", "Con la Pascua del Señor", "Con el Pentecostés solamente", "Con la fiesta de las Cabañas solamente", "Con el día de reposo semanal"),
            fq("¿Qué actitud invita a adoptar el ejemplo de Jesús?", "Servir con humildad", "Buscar reconocimiento", "Dominar a los demás", "Evitar ayudar al prójimo")
        )
    ),
    FaithPointContent(
        15, "La Organización de la Iglesia",
        "Creemos que la Iglesia fue ordenada de acuerdo con el plan bíblico para cooperar en la proclamación del Evangelio, sostener la verdad de la Biblia y promover la unidad de los creyentes. La salvación es por medio de la fe en Jesucristo.",
        "Hechos 6:1–8; 1:23–26; 1 Corintios 12:27–30; Efesios 4:10–17; 1 Timoteo 3:1–5; Hebreos 13:17; Tito 1:5–7",
        listOf(
            fq("¿De acuerdo con qué plan se organiza la Iglesia?", "Con el plan divino presentado en la Biblia", "Con el plan de un imperio", "Con las costumbres de cada ciudad", "Con una organización militar"),
            fq("¿Para qué coopera la Iglesia?", "Para proclamar el Evangelio", "Para gobernar a los países", "Para reemplazar a la familia", "Para acumular poder político"),
            fq("¿Qué debe sostener la organización de la Iglesia?", "La verdad de la Biblia", "Las tradiciones de los imperios", "Las ideas de una sola persona", "La riqueza como fin"),
            fq("¿Qué busca promover la Iglesia entre los creyentes?", "La unidad", "La competencia por el poder", "El aislamiento", "La división permanente"),
            fq("¿Por medio de quién es la salvación?", "Por medio de la fe en Jesucristo", "Por pertenecer a un cargo", "Por pagar diezmos solamente", "Por seguir leyes civiles")
        )
    ),
    FaithPointContent(
        16, "El Nombre de la Iglesia",
        "Creemos que la organización del pueblo de Dios debe ser conocida por el nombre bíblico «La Iglesia de Dios».",
        "Hechos 20:28; Efesios 3:14–15; Juan 17:11–12; Daniel 9:19; Jeremías 15:16; 1 Corintios 1:2; 11:22",
        listOf(
            fq("¿Qué nombre bíblico identifica a la organización del pueblo de Dios?", "La Iglesia de Dios", "La Iglesia del Imperio", "La Asamblea de los Reyes", "El Templo de los Apóstoles"),
            fq("¿A quién pertenece la Iglesia de Dios?", "A Dios", "A un gobernante humano", "A una ciudad", "A un apóstol en particular"),
            fq("¿Cómo debe conocerse la organización del pueblo de Dios?", "Por el nombre bíblico La Iglesia de Dios", "Por el nombre de su dirigente civil", "Por el nombre de cada ciudad", "Por un título imperial"),
            fq("¿Qué tipo de nombre se sostiene para la Iglesia?", "Un nombre bíblico", "Un nombre tomado de un imperio", "Un nombre comercial", "Un nombre asignado por los gobernantes"),
            fq("¿Qué comunidad recibe el nombre bíblico La Iglesia de Dios?", "La organización del pueblo de Dios", "Los ejércitos de Israel", "Los gobernantes de Judea", "Las sinagogas paganas")
        )
    ),
    FaithPointContent(
        17, "Los Diezmos y las Ofrendas",
        "Creemos que la obra del Evangelio se sostiene con diezmos y ofrendas. El diezmo corresponde a la décima parte de las ganancias; las primicias pertenecen a Dios y las ofrendas se dan con liberalidad según las posibilidades de cada persona.",
        "Mateo 23:23; 1 Corintios 9:12, 14; Levítico 27:30; Malaquías 3:8–10",
        listOf(
            fq("¿Para qué se destinan los diezmos y las ofrendas?", "Para sostener la obra del Evangelio", "Para financiar gobiernos", "Para pagar una salvación", "Para acumular riqueza personal"),
            fq("¿Qué proporción representa el diezmo?", "La décima parte de las ganancias", "La mitad de las ganancias", "Una centésima parte", "La totalidad de las posesiones"),
            fq("¿A quién pertenecen las primicias?", "A Dios", "A los gobernantes", "A los comerciantes", "A los sacerdotes romanos"),
            fq("¿Cómo deben darse las ofrendas?", "Con liberalidad y según las posibilidades", "Por obligación de dar todo lo que se posee", "Solo para recibir un beneficio", "Únicamente en bienes costosos"),
            fq("¿Qué plan financiero sostiene la obra del Evangelio?", "Diezmos y ofrendas", "Impuestos para sostener un imperio", "Préstamos para comprar cargos", "Ahorro personal como única prioridad")
        )
    ),
    FaithPointContent(
        18, "La Alimentación",
        "Creemos que el pueblo de Dios debe alimentarse de acuerdo con lo que Dios enseñó desde el principio y mantenerse apartado de los alimentos prohibidos por su Palabra.",
        "Génesis 7:1–2; Levítico 11:4–20; 1 Timoteo 4:5; Isaías 66:15–17; Mateo 15:17–20",
        listOf(
            fq("¿Qué guía la alimentación del pueblo de Dios?", "La enseñanza de Dios en su Palabra", "Las modas de cada época", "Las costumbres de los imperios", "La preferencia de los gobernantes"),
            fq("¿De qué debe guardarse el creyente?", "De los alimentos prohibidos por la Palabra de Dios", "De toda fruta y verdura", "De toda comida preparada", "De beber agua"),
            fq("¿Desde cuándo se considera la enseñanza sobre alimentación?", "Desde el principio", "Desde la época romana", "Desde la Edad Media", "Desde la época moderna"),
            fq("¿A quiénes se dirige esta instrucción?", "Al pueblo de Dios y a los seguidores de Cristo", "Solo a los sacerdotes del templo", "Únicamente a los niños", "Solo a los reyes"),
            fq("¿Qué criterio se debe seguir para elegir alimentos?", "Lo que Dios ha enseñado para ese propósito", "Lo que resulte más costoso", "Lo que prohíban las autoridades civiles", "Lo que esté de moda")
        )
    ),
    FaithPointContent(
        19, "El Templo del Espíritu Santo",
        "Creemos que el cuerpo es templo del Espíritu Santo y debe mantenerse limpio delante de Dios. Se deben abandonar prácticas y vicios que degraden a la persona, incluidas las drogas narcóticas, el tabaco y las bebidas alcohólicas.",
        "1 Corintios 3:16–17; 2 Corintios 6:16–18; 7:1; 1 Juan 2:15–17; Gálatas 5:19–21; Efesios 5:18",
        listOf(
            fq("¿Qué es el cuerpo del creyente?", "Templo del Espíritu Santo", "Un templo de piedra", "Una posesión de los gobernantes", "Un lugar sin valor espiritual"),
            fq("¿Cómo debe mantenerse el cuerpo?", "Limpio delante de Dios", "Sin cuidado ni responsabilidad", "Solo para la apariencia", "Apartado de toda actividad"),
            fq("¿Qué debe hacer el creyente con los vicios degradantes?", "Abandonarlos", "Practicarlos con moderación", "Ocultarlos", "Considerarlos parte del culto"),
            fq("¿Qué ejemplos de sustancias se pide eliminar?", "Drogas narcóticas, tabaco y bebidas alcohólicas", "Agua y alimentos", "Frutas y verduras", "Medicinas recetadas en todo caso"),
            fq("¿Cuál es la razón para cuidar el cuerpo?", "Es templo del Espíritu Santo", "Es propiedad de la Iglesia", "Debe agradar a los gobernantes", "Asegura riqueza material")
        )
    ),
    FaithPointContent(
        20, "La Lucha Espiritual",
        "Creemos que los cristianos deben amar a sus enemigos y procurar su salvación sin participar en guerras y luchas carnales, porque su lucha es espiritual.",
        "Éxodo 20:13; Mateo 5:44; Romanos 12:17–21; 2 Corintios 10:4; Efesios 6:12",
        listOf(
            fq("¿Cómo deben tratar los cristianos a sus enemigos?", "Amándolos", "Buscando venganza", "Odiándolos", "Ignorando toda posibilidad de ayuda"),
            fq("¿Qué deben procurar para sus enemigos?", "Su salvación", "Su derrota militar", "Su expulsión de toda ciudad", "Su conversión por la fuerza"),
            fq("¿En qué tipo de luchas no deben involucrarse?", "En guerras y luchas carnales", "En la lucha contra el pecado", "En la oración", "En el estudio de la Biblia"),
            fq("¿Cómo se describe la lucha de los cristianos?", "Espiritual", "Militar", "Comercial", "Política"),
            fq("¿Qué respuesta al mal promueve la fe cristiana?", "Amar al enemigo y buscar su bien", "Devolver mal por mal", "Tomar venganza personal", "Responder con violencia")
        )
    ),
    FaithPointContent(
        21, "La Oración",
        "Creemos que la Iglesia se comunica con Dios por medio de Jesús, Mediador y Sumo Pontífice que está a la diestra de Dios. La oración en el nombre de Jesús es eficaz para nuestras necesidades y Dios responde conforme a su voluntad.",
        "1 Timoteo 2:8, 5; Filipenses 4:6; Juan 14:13–14; Hebreos 7:25; 12:2; 4:14–16; Romanos 8:34",
        listOf(
            fq("¿Por medio de quién se comunica la Iglesia con Dios?", "Por medio de Jesús", "Por medio de los gobernantes", "Por medio de los ángeles exclusivamente", "Por medio de los sacrificios de animales"),
            fq("¿Qué papel tiene Jesús en la oración?", "Es Mediador y Sumo Pontífice", "Es un juez civil", "Es un profeta sin mediación", "Es un ángel"),
            fq("¿En nombre de quién se presenta la oración?", "En el nombre de Jesús", "En nombre de los apóstoles", "En nombre de los gobernantes", "En nombre de los patriarcas"),
            fq("¿Por qué necesidades se puede orar?", "Por todas nuestras necesidades", "Solo por asuntos del templo", "Solo por los gobernantes", "Únicamente por bienes materiales"),
            fq("¿Conforme a qué responde Dios la oración?", "Conforme a su voluntad", "Conforme a la voluntad de los gobernantes", "Siempre como exige quien ora", "Solo después de una ofrenda")
        )
    ),
    FaithPointContent(
        22, "La Oración por los Enfermos",
        "Creemos que la Biblia recomienda orar por la salud de los enfermos, individualmente y en comunidad. También se llama a los ancianos de la Iglesia para orar y ungir con aceite, confiando en que Dios escucha la oración hecha con fe.",
        "Santiago 5:13–16; 1:6; 1 Juan 5:14–15; Salmos 103:1–3",
        listOf(
            fq("¿Por quién se recomienda orar para pedir salud?", "Por las personas enfermas", "Solo por los gobernantes", "Únicamente por quienes viajan", "Por los ejércitos"),
            fq("¿De qué maneras puede hacerse esta oración?", "Individualmente y en comunidad", "Solo en secreto", "Únicamente en el templo", "Solo una vez al año"),
            fq("¿A quiénes se puede llamar para orar por el enfermo?", "A los ancianos de la Iglesia", "A los jueces civiles", "A los comerciantes", "A los soldados"),
            fq("¿Qué práctica acompaña la oración de los ancianos?", "Ungir con aceite al enfermo", "Dar una ofrenda obligatoria", "Realizar un sacrificio animal", "Imponer una dieta a todos"),
            fq("¿Qué acompaña a la oración que Dios escucha?", "La fe", "La riqueza", "El cargo político", "El conocimiento de idiomas")
        )
    ),
    FaithPointContent(
        23, "Cristo en el Principio",
        "Creemos que Jesucristo estuvo en el plan de salvación antes de la fundación del mundo. Él es el Verbo mencionado en Juan 1:1–2; su nacimiento de la Virgen María cumplió la declaración de que el Verbo se hizo carne y habitó entre nosotros.",
        "Juan 1:1–2, 8:57–58; Génesis 11:7; Juan 17:15; Colosenses 1:16–18",
        listOf(
            fq("¿Desde cuándo estaba Jesucristo en el plan de salvación?", "Desde antes de la fundación del mundo", "Desde el comienzo del ministerio de Pablo", "Desde la destrucción de Jerusalén", "Desde el reinado de David"),
            fq("¿Qué título de Juan 1:1–2 se aplica a Jesús?", "El Verbo", "El Consolador", "El Bautista", "El legislador"),
            fq("¿Qué ocurrió con el Verbo en Juan 1:14?", "Se hizo carne y habitó entre nosotros", "Se convirtió en un ángel", "Dejó de existir", "Se volvió un rey romano"),
            fq("¿Quién fue la madre de Jesús?", "La Virgen María", "Marta de Betania", "Elisabet", "Rut"),
            fq("¿Qué relación tiene el nacimiento de Jesús con la profecía?", "Cumple la declaración sobre el Verbo hecho carne", "Inicia el reino romano", "Reemplaza la creación", "Anuncia la construcción del templo")
        )
    ),
    FaithPointContent(
        24, "La Crucifixión de Cristo",
        "Creemos que Jesús fue crucificado el miércoles, permaneció en la tumba tres días y tres noches y resucitó al final del sábado, séptimo día de la semana, cumpliendo la señal profética que anunció.",
        "Mateo 12:39–40; 28:1–8; Daniel 9:27; 1 Corintios 15:3–4; Marcos 15:42; Juan 19:14; 20:1–20; Lucas 23:54–56; 24:1–8",
        listOf(
            fq("¿Qué día de la semana fue crucificado Jesús?", "Miércoles", "Lunes", "Viernes", "Domingo"),
            fq("¿Cuánto tiempo estuvo Jesús en la tumba?", "Tres días y tres noches", "Un día y una noche", "Dos días y dos noches", "Siete días completos"),
            fq("¿En qué momento completa Jesús tres días y tres noches en la tumba?", "Al final del sábado", "Al comienzo del viernes", "Al mediodía del domingo", "Al final del lunes"),
            fq("¿Qué día de la semana es el sábado?", "El séptimo día", "El primer día", "El segundo día", "El cuarto día"),
            fq("¿Qué cumplió el tiempo de la muerte y resurrección de Jesús?", "La señal profética anunciada", "Una ley del Imperio romano", "Una costumbre de los discípulos", "Una fiesta de cosecha")
        )
    ),
    FaithPointContent(
        25, "El Reino Milenial",
        "Creemos que, cuando vuelva Cristo, establecerá su reino en la tierra y los redimidos reinarán con él durante mil años. En ese tiempo se predicará el Evangelio a quienes no lo oyeron antes. Quienes acepten el Evangelio y conserven su esperanza serán como los ángeles; también habrá personas mortales. Al final, Cristo entregará el reino al Padre.",
        "Mateo 19:28; Lucas 20:34–36; Hechos 3:21; 1 Corintios 15:24–28; Zacarías 14:4–9; Apocalipsis 20:4–6",
        listOf(
            fq("¿Cuándo se establecerá el Reino Milenial?", "Con la venida de Cristo", "Antes de la creación", "Durante el éxodo de Egipto", "Con la coronación de David"),
            fq("¿Dónde se establecerá el reino de Cristo?", "Sobre la tierra", "Solo en el cielo", "En Roma", "En el desierto de Sinaí"),
            fq("¿Cuánto durará el reinado de los redimidos con Cristo?", "Mil años", "Cien años", "Cuarenta años", "Un día"),
            fq("¿Qué se predicará durante ese período a quienes no lo oyeron?", "El Evangelio", "La ley romana", "Las tradiciones de los reyes", "Un nuevo calendario"),
            fq("¿Qué hará Cristo al final del Reino Milenial?", "Entregará el reino al Padre", "Lo entregará al Imperio romano", "Abandonará la tierra", "Lo dividirá entre los gobernantes")
        )
    ),
    FaithPointContent(
        26, "La Nueva Jerusalén y la Tierra Nueva",
        "Creemos que al terminar el Milenio se completará la restauración y la tierra será hecha nueva como hogar eterno de los salvos. La Nueva Jerusalén descenderá del cielo después de que la tierra haya sido hecha nueva.",
        "Apocalipsis 21:1–8; Proverbios 10:30; Isaías 45:8–9",
        listOf(
            fq("¿Cuándo se completará la restauración de la tierra?", "Al final del Milenio", "Antes de la venida de Cristo", "Durante el éxodo", "Al comienzo de la creación"),
            fq("¿Qué le ocurrirá a la tierra?", "Será hecha nueva", "Desaparecerá antes del juicio", "Permanecerá bajo el mar", "Será trasladada a otro planeta"),
            fq("¿Para quién será la tierra nueva un hogar eterno?", "Para los salvos", "Para los impíos", "Para los ángeles caídos", "Para los gobernantes terrenales"),
            fq("¿De dónde descenderá la Nueva Jerusalén?", "Del cielo", "De Roma", "Del monte Sinaí", "De Babilonia"),
            fq("¿Cuándo descenderá la Nueva Jerusalén?", "Después de que la tierra sea hecha nueva", "Antes de la creación", "Durante el Reino de la Gracia", "Antes de la segunda venida de Cristo")
        )
    ),
    FaithPointContent(
        27, "El Reino Eterno de Dios",
        "Creemos que el Reino de Dios tiene tres fases: el Reino Espiritual de la Gracia, el Reino Milenial de Cristo y el Reino Eterno de Dios. Vivimos ahora en el Reino de la Gracia; después del Milenio, Dios será todo en todos.",
        "Hebreos 4:16; Mateo 25:31; Apocalipsis 20:6; 1 Corintios 15:24–28; Colosenses 1:12–14; Hechos 26:18",
        listOf(
            fq("¿Cuántas fases tiene el Reino de Dios?", "Tres", "Dos", "Cuatro", "Una"),
            fq("¿Cuál es la primera fase del reino?", "El Reino Espiritual de la Gracia", "El Reino Milenial", "El Reino Eterno", "El reino de Israel político"),
            fq("¿Qué fase vivimos ahora?", "El Reino de la Gracia", "El Reino Milenial", "El Reino Eterno", "El reino de los patriarcas"),
            fq("¿Qué fase sigue al Reino de la Gracia?", "El Reino Milenial de Cristo", "El Reino de Babilonia", "El reino de los profetas", "El gobierno romano"),
            fq("¿Qué ocurrirá en la fase eterna?", "Dios será todo en todos", "La humanidad gobernará a Dios", "El reino será dividido entre imperios", "La tierra volverá a ser como antes de la creación")
        )
    ),
    FaithPointContent(
        28, "El Recogimiento de Israel",
        "Creemos que el recogimiento literal de Israel a la tierra de Palestina está cumpliendo las profecías y es una de las señales de la pronta venida de Cristo.",
        "Jeremías 31:9; Isaías 61:4; Lucas 21:24; Ezequiel 21:25–27; 37:21–28",
        listOf(
            fq("¿A qué lugar se refiere el recogimiento de Israel?", "A la tierra de Palestina", "A Egipto", "A Roma", "A Babilonia"),
            fq("¿Cómo se describe este recogimiento?", "Literal y anunciado en las profecías", "Solo simbólico y sin relación con profecías", "Una tradición sin cumplimiento", "Un viaje de los apóstoles"),
            fq("¿Qué relación tiene con la venida de Cristo?", "Es una señal de su pronta venida", "La cancela", "Ocurre después del Reino Eterno", "No tiene relación alguna"),
            fq("¿Qué se encuentra en proceso de cumplimiento?", "El recogimiento de Israel", "La construcción del arca", "La salida de Egipto", "El reinado de David"),
            fq("¿Qué fundamenta esta creencia?", "Las profecías bíblicas", "Las decisiones de los imperios", "Una tradición comercial", "Los escritos de los gobernantes")
        )
    ),
    FaithPointContent(
        29, "La Segunda Venida de Cristo",
        "Creemos que Cristo volverá personalmente y de forma visible a la tierra. Con su venida establecerá su reino y llegará en las nubes del cielo, del mismo modo en que fue llevado a la diestra de Dios.",
        "Hechos 1:10–11; Juan 14:1–3; Apocalipsis 1:7; Hechos 3:20; Job 19:25–27",
        listOf(
            fq("¿Cómo será la venida de Cristo?", "Personal y visible", "Secreta e invisible para todos", "Solo simbólica", "A través de otro gobernante"),
            fq("¿Dónde aparecerá Cristo?", "En las nubes del cielo", "En el templo de Jerusalén solamente", "En Roma", "En el desierto de Egipto"),
            fq("¿Qué establecerá Cristo al venir?", "Su reino", "Un imperio romano", "Un nuevo templo de piedra", "Una nueva ley civil"),
            fq("¿De qué manera volverá Cristo?", "Como fue llevado a la diestra de Dios", "Como un rey elegido por los hombres", "Como una figura invisible", "Como un ejército"),
            fq("¿Qué sucederá en la segunda venida de Cristo?", "Cristo regresará personalmente a la tierra", "Cristo ya no regresará", "Solo regresará en sueños", "Regresará únicamente por medio de profetas")
        )
    ),
    FaithPointContent(
        30, "La Profecía",
        "Creemos que la profecía no nació de la voluntad humana: hombres santos hablaron inspirados por el Espíritu Santo. La profecía permite estudiar las señales de los tiempos y comprender la cercanía de la segunda venida de Cristo.",
        "2 Pedro 1:18–21; Romanos 15:4; Mateo 24; Salmos 119:105",
        listOf(
            fq("¿De dónde provino la profecía?", "De hombres inspirados por el Espíritu Santo", "De la voluntad de los gobernantes", "De los sabios de Roma", "De las tradiciones comerciales"),
            fq("¿Qué no originó la profecía?", "La voluntad humana", "La inspiración del Espíritu Santo", "La palabra de Dios", "La enseñanza de los profetas"),
            fq("¿Para qué se estudia la profecía?", "Para conocer las señales de los tiempos", "Para calcular riquezas", "Para establecer gobiernos", "Para reemplazar el Evangelio"),
            fq("¿Respecto a qué acontecimiento ayudan las señales proféticas?", "La segunda venida de Cristo", "La construcción del templo de Salomón", "La salida de Egipto", "La coronación de David"),
            fq("¿Quién inspiró a los hombres santos que profetizaron?", "El Espíritu Santo", "El Imperio romano", "Los comerciantes", "Los reyes de Babilonia")
        )
    ),
    FaithPointContent(
        31, "Las Señales de los Últimos Tiempos",
        "Al considerar las señales del mundo político, religioso, físico, social e industrial, creemos que vivimos en los tiempos del fin y que la segunda venida de Cristo está muy cerca.",
        "Lucas 21:25; 17:26–31; Apocalipsis 11:18; Mateo 24:6–7, 36, 40; 2 Timoteo 3:1–7, 13; 4:3–4",
        listOf(
            fq("¿Qué tipos de señales anuncian los últimos tiempos?", "Políticas, religiosas, físicas, sociales e industriales", "Solo señales económicas", "Únicamente señales del clima", "Señales de la vida de los apóstoles"),
            fq("¿En qué época creemos que vivimos?", "En los tiempos del fin", "En el Reino Milenial", "En los días de la creación", "En la época de los patriarcas"),
            fq("¿Qué acontecimiento se considera cercano?", "La segunda venida de Cristo", "La salida de Egipto", "La primera venida de Moisés", "La reconstrucción del arca"),
            fq("¿En qué ámbitos del mundo se observan señales?", "En varios ámbitos de la vida humana y del mundo", "Solo en los templos", "Únicamente en el comercio", "Solo en el gobierno de Israel antiguo"),
            fq("¿Qué conclusión se obtiene al considerar las señales?", "La venida de Cristo está muy cerca", "La profecía ha terminado", "El mundo no tendrá fin", "El Reino Milenial ya concluyó")
        )
    ),
    FaithPointContent(
        32, "La Condición de los Muertos",
        "Creemos que al morir, el ser humano entra en un estado de inconsciencia y permanece en el sepulcro hasta la resurrección. Entonces los justos reciben la inmortalidad y los impíos la muerte eterna.",
        "Salmos 146:4; Eclesiastés 9:5–6; 1 Corintios 15:42–56; Job 17:13; Apocalipsis 20:11–15; Job 14:13–14",
        listOf(
            fq("¿En qué estado entra el ser humano al morir?", "En un estado de inconsciencia", "En plena conciencia fuera del sepulcro", "En un nuevo cuerpo inmediatamente", "En el Reino Milenial"),
            fq("¿Dónde permanece la persona muerta hasta la resurrección?", "En el sepulcro", "En la tierra nueva", "En el trono de Cristo", "En las nubes"),
            fq("¿Cuándo reciben inmortalidad los justos?", "En la resurrección", "Al nacer", "Al morir", "Al comenzar el sábado"),
            fq("¿Qué recibirán los impíos?", "La muerte eterna", "La inmortalidad", "El Reino de la Gracia", "Un reinado de mil años"),
            fq("¿Qué ocurre después de que los muertos permanecen en el sepulcro?", "La resurrección", "La reencarnación", "La coronación de los muertos", "La desaparición del juicio")
        )
    ),
    FaithPointContent(
        33, "El Castigo de los Impíos",
        "Creemos que los impíos muertos resucitarán al final de los mil años del reinado de Cristo para el juicio final. Serán echados al lago de fuego, la segunda muerte, donde serán destruidos completamente.",
        "Apocalipsis 20:5, 11–15; Malaquías 4:1; Salmos 62:9; 37:20",
        listOf(
            fq("¿Cuándo resucitarán los impíos muertos?", "Al final de los mil años del reinado de Cristo", "Al comienzo de la creación", "Antes de la segunda venida", "Durante el éxodo de Egipto"),
            fq("¿Para qué resucitarán los impíos?", "Para el juicio final", "Para recibir el Reino de la Gracia", "Para gobernar a los redimidos", "Para reconstruir Jerusalén"),
            fq("¿Dónde serán echados después del juicio?", "En el lago de fuego", "En la Nueva Jerusalén", "En el río Jordán", "En el templo de Salomón"),
            fq("¿Cómo se llama también el lago de fuego?", "La segunda muerte", "La primera resurrección", "El Reino Eterno", "La nueva creación"),
            fq("¿Qué ocurrirá con los impíos en el lago de fuego?", "Serán destruidos completamente", "Serán inmortales para siempre", "Reinarán por mil años", "Serán trasladados al cielo")
        )
    ),
    FaithPointContent(
        34, "Las Cosas Mundanales",
        "Creemos que las Escrituras condenan la concupiscencia de la carne, la concupiscencia de los ojos y el orgullo de la vida. Se deben evitar prácticas mundanas que alimentan la envidia, la codicia y las disputas, y edificar la vida en las cosas espirituales.",
        "1 Juan 2:15–16; Juan 17:16; Romanos 12:2; Gálatas 5:17–26; 1 Pedro 3:3–4; Colosenses 3:1–10",
        listOf(
            fq("¿Qué deseos mundanos condenan las Escrituras?", "La concupiscencia de la carne y de los ojos, y el orgullo de la vida", "El deseo de justicia", "El deseo de ayudar al prójimo", "El amor a Dios"),
            fq("¿Qué debe evitar el creyente?", "Prácticas que fomenten vicio, envidia, codicia y disputas", "La oración", "El servicio al prójimo", "El estudio de la Palabra"),
            fq("¿En qué debe edificar su vida el creyente?", "En las cosas espirituales", "En la ostentación de riqueza", "En la búsqueda de fama", "En la rivalidad"),
            fq("¿Qué actitud hacia el mundo se espera?", "No conformarse a sus deseos mundanos", "Buscar siempre sus honores", "Imitar toda moda", "Rechazar toda relación humana"),
            fq("¿Qué puede causar la ostentación de joyas costosas?", "Envidias, codicias y pleitos", "La unidad de los creyentes", "La humildad", "La salvación de todos")
        )
    ),
    FaithPointContent(
        35, "Las Festividades Paganas",
        "Creemos que celebraciones como Navidad, Cuaresma, Viernes Santo, Pascua de Resurrección y el domingo como día de reposo son de origen pagano y no bíblico; por ello, los miembros de la Iglesia de Dios no deben observarlas.",
        "Jeremías 10:2; Mateo 15:13; Deuteronomio 16:2; Gálatas 1:6–8; Ezequiel 8:13–18",
        listOf(
            fq("¿Qué origen se atribuye a la Navidad, Cuaresma y Viernes Santo?", "Pagano y no bíblico", "Mandamientos dados en el Sinaí", "Fiestas divinas obligatorias", "Celebraciones establecidas por los apóstoles"),
            fq("¿Cuál de estas celebraciones se considera de origen pagano?", "Navidad", "Pentecostés", "Fiesta de las Cabañas", "Día de Expiación"),
            fq("¿Qué día no se reconoce como reposo bíblico en la creencia de la Iglesia de Dios (Israelita)?", "El domingo", "El sábado", "El miércoles", "El jueves"),
            fq("¿Qué deben hacer los miembros de la Iglesia respecto a esas fiestas?", "No observarlas", "Celebrarlas todas", "Cambiar su fecha", "Celebrarlas solo cada siete años"),
            fq("¿Qué criterio se usa para evaluar esas festividades?", "Su origen y fundamento bíblico", "Su popularidad", "La aprobación de los gobiernos", "Su costo")
        )
    ),
    FaithPointContent(
        36, "Las Plagas",
        "Creemos que la ira de Dios contra el pecado alcanzará su cumplimiento antes y durante la segunda venida de Cristo en las siete últimas plagas de Apocalipsis 16. Estas representan acontecimientos que causarán gran aflicción y terror.",
        "Apocalipsis 16; Colosenses 1:9–10; 2 Pedro 1:19–21; 3:18; Juan 5:39; Santiago 1:15",
        listOf(
            fq("¿Cuántas plagas finales se mencionan?", "Siete", "Tres", "Diez", "Doce"),
            fq("¿En qué capítulo se describen las siete últimas plagas?", "Apocalipsis 16", "Génesis 1", "Éxodo 20", "Mateo 5"),
            fq("¿Cuándo alcanzarán su cumplimiento?", "Antes y durante la segunda venida de Cristo", "Después del Reino Eterno", "Antes de la creación", "Durante el éxodo"),
            fq("¿Qué representan las plagas?", "Acontecimientos de gran aflicción y terror", "Siete fiestas anuales", "Siete mandamientos", "Siete fases de la creación"),
            fq("¿Contra quién se dirige la ira de Dios en las siete últimas plagas?", "Contra el pecado y los pecadores", "Contra los justos", "Contra los ángeles fieles", "Contra la creación de Dios")
        )
    ),
    FaithPointContent(
        37, "El Mensaje del Tercer Ángel",
        "Creemos que antes y hasta la segunda venida de Cristo existirá un poder diabólico llamado la Bestia. La Iglesia de Dios predica el mensaje del tercer ángel como advertencia contra ese poder; quienes acepten el mensaje podrán escapar de la ira de Dios.",
        "Apocalipsis 13:1–10; 14:9–11; 17:7–14; 15:1",
        listOf(
            fq("¿Cómo se llama el poder diabólico de Apocalipsis 13?", "La Bestia", "El Consolador", "El Cordero", "El Verbo"),
            fq("¿Hasta cuándo existirá ese poder?", "Hasta el tiempo de la segunda venida de Cristo", "Solo antes de la creación", "Únicamente durante el éxodo", "Después del Reino Eterno"),
            fq("¿Quién predica el mensaje del tercer ángel?", "La Iglesia de Dios", "El Imperio romano", "Los reyes de Babilonia", "Los comerciantes"),
            fq("¿Qué propósito tiene ese mensaje?", "Advertir contra el poder de la Bestia", "Anunciar el Reino de Babilonia", "Eliminar los mandamientos", "Reemplazar el Evangelio"),
            fq("¿Qué pueden alcanzar quienes aceptan el mensaje?", "Escapar de la ira de Dios", "Gobernar el Imperio romano", "Evitar toda responsabilidad", "Obtener riquezas automáticamente")
        )
    ),
    FaithPointContent(
        38, "El Matrimonio y el Divorcio",
        "Creemos que el matrimonio es una institución sagrada de Dios. La Iglesia solicita que un ministro realice la ceremonia religiosa; acepta matrimonios civiles celebrados antes de la conversión. Después de la conversión, el divorcio no se admite salvo las razones indicadas por Jesús, que una comisión ministerial investiga. La Iglesia no condena un nuevo matrimonio cuando el divorcio se efectuó por esas causas bíblicas.",
        "Génesis 2:20–24; Mateo 5:32; 19:1–6; Deuteronomio 24:1–2; 1 Corintios 7",
        listOf(
            fq("¿Cómo se considera el matrimonio?", "Una institución sagrada de Dios", "Un contrato sin valor espiritual", "Una costumbre exclusiva de los gobernantes", "Un rito pagano"),
            fq("¿Quién realiza la ceremonia matrimonial religiosa de la Iglesia?", "Un ministro", "Un juez militar", "Un comerciante", "Un gobernante romano"),
            fq("¿Qué ocurre con un matrimonio civil realizado antes de la conversión?", "La Iglesia lo acepta si lo realizó una autoridad del Registro Civil", "Se anula automáticamente", "Se considera inválido en todos los casos", "Debe repetirse fuera del Registro Civil"),
            fq("¿Cuándo se admite considerar el divorcio después de la conversión?", "Por las razones que Jesús expuso en Mateo 5:32", "Por cualquier desacuerdo", "Cuando lo solicite un tercero", "Solo por razones económicas"),
            fq("¿Quién investiga los casos de divorcio bajo las condiciones bíblicas?", "Una comisión designada por el Ministerio", "Los gobernantes civiles de cualquier país", "Los familiares de la pareja", "Una comisión de comerciantes")
        )
    ),
    FaithPointContent(
        39, "Festividades Divinas",
        "Creemos que tres fiestas de las instituciones antiguas continúan en la era cristiana y deben ser observadas por el pueblo de Dios: la Pascua o fiesta de los Ázimos, el Pentecostés o fiesta de las Semanas y la fiesta de las Cabañas o Tabernáculos.",
        "Deuteronomio 16:16; Levítico 23:2; Juan 7:2, 8, 10; Hechos 2:18–21; 20:16; 1 Corintios 16:7–8",
        listOf(
            fq("¿Cuántas festividades se consideran divinas y vigentes en la era cristiana?", "Tres", "Dos", "Siete", "Doce"),
            fq("¿Cuál es una de las festividades que se deben observar?", "La Pascua o fiesta de los Ázimos", "La Navidad", "El Viernes Santo", "La Pascua de Resurrección"),
            fq("¿Qué otro nombre recibe Pentecostés?", "Fiesta de las Semanas", "Fiesta de las Cabañas", "Día de reposo", "Fiesta de los Primogénitos"),
            fq("¿Qué otro nombre recibe la fiesta de las Cabañas?", "Tabernáculos", "Pentecostés", "Pascua de los Ázimos", "Cuaresma"),
            fq("¿Hasta qué época creemos que abarcan estas fiestas?", "Hasta la era cristiana", "Solo hasta antes de Moisés", "Solo durante el Reino Milenial", "Hasta la caída de Roma")
        )
    )
)

private val generalReviewQuestions = listOf(
    faithPointCatalog[1].questions[0],
    faithPointCatalog[11].questions[0],
    faithPointCatalog[16].questions[1],
    faithPointCatalog[24].questions[2],
    faithPointCatalog[38].questions[0]
)

fun faithPointTitle(pointId: Int): String = when (pointId) {
    REVIEW_ID -> "Repaso general"
    in 1..DOCTRINAL_POINTS -> faithPointCatalog[pointId - 1].title
    else -> "Punto de fe"
}

/**
 * Texto corto de respaldo para la lectura. La lectura completa vive en un
 * solo lugar: el archivo de texto en assets/faith_points/point_NN.txt.
 * Si el archivo falta, la pantalla de lectura avisa y muestra este resumen
 * en vez de fallar en silencio.
 */
fun faithPointReading(pointId: Int): String? = when (pointId) {
    REVIEW_ID -> "Este repaso recorre enseñanzas de los 39 Puntos de Fe: quién es Dios, cómo vivir la fe, las ordenanzas de la Iglesia y la esperanza en el reino de Cristo. Las preguntas se pueden contestar por sí mismas, sin haber leído antes una sección."
    in 1..DOCTRINAL_POINTS -> faithPointCatalog[pointId - 1].belief
    else -> null
}

fun faithPointContent(pointId: Int): FaithPointContent? =
    faithPointCatalog.getOrNull(pointId - 1)?.takeIf { pointId in 1..39 }

fun questionsForFaithPoint(pointId: Int): List<QuizQuestion> = when (pointId) {
    1 -> faithPoint1Questions
    40 -> (faithPointCatalog.flatMap { it.questions.take(1) } + generalReviewQuestions)
        .distinctBy { it.text }
    in 2..39 -> faithPointCatalog[pointId - 1].questions +
        additionalQuestionsForFaithPoint(pointId) +
        expandedQuestionsForFaithPoint(pointId)
    else -> emptyList()
}
