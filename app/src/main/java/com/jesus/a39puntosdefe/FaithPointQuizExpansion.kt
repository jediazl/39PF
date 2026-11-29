package com.jesus.a39puntosdefe

private fun extra(
    text: String,
    correct: String,
    wrong1: String,
    wrong2: String,
    wrong3: String
) = QuizQuestion(text, listOf(correct, wrong1, wrong2, wrong3), 0)

/** Additional recall questions checked against the complete teachings in the supplied PDF. */
private val expandedQuestionsByPoint = mapOf(
    2 to listOf(
        extra("Según Hechos 17, ¿qué necesita Dios de las manos humanas para existir?", "Nada: Él da vida y aliento a todos", "Que construyan los cielos", "Que sostengan la tierra", "Que le den vida"),
        extra("¿Qué relación presenta el punto entre Dios y todo lo creado?", "Dios lo creó y lo sostiene", "La creación existe sin su poder", "Los seres humanos crearon los cielos", "Los ángeles sostienen a Dios"),
        extra("¿Qué atributo permite llamar a Dios Todopoderoso?", "Su poder sobre toda la creación", "Su dependencia de los seres humanos", "Su autoridad limitada a un país", "Su origen dentro del universo"),
        extra("¿Qué conclusión se desprende de reconocer a Dios como Creador?", "La creación depende de Él", "Dios depende de la creación", "El universo no tiene Creador", "Solo una parte del universo fue creada por Dios")
    ),
    3 to listOf(
        extra("¿Qué dos naturalezas se manifestaron en Jesucristo?", "La espiritual y la material", "La angelical y la humana", "La divina y la romana", "La profética y la sacerdotal"),
        extra("¿Qué expresa el título «Redentor» aplicado a Jesús?", "Que fue enviado para redimir", "Que fue un rey político", "Que fue un ángel creado", "Que fue solamente un maestro"),
        extra("¿Qué relación establece el punto entre la existencia de Cristo y su nacimiento humano?", "Existía antes de manifestarse en carne", "Comenzó a existir después de la resurrección", "Fue creado por sus discípulos", "Su existencia empezó en el ministerio de Pablo"),
        extra("¿Qué profecía se relaciona con la concepción de Jesús?", "La señal de la virgen que concebiría", "La construcción del arca", "El regreso de Israel de Egipto", "La elección de los doce apóstoles")
    ),
    4 to listOf(
        extra("¿Cómo se manifiesta también la presencia del Espíritu Santo?", "En palabra y en los frutos del Espíritu", "En la riqueza de quien lo recibe", "En la autoridad política", "En la eliminación de los mandamientos"),
        extra("¿Qué condición acompaña, según el punto, la manifestación de los frutos del Espíritu?", "Guardar los mandamientos de Dios", "Buscar honores públicos", "Evitar dar testimonio", "Reemplazar la Palabra de Dios"),
        extra("¿Qué función cumple el Espíritu Santo respecto a la Palabra?", "Guía a la verdad y justicia de Dios", "La sustituye por tradiciones", "La limita a una época", "La convierte en una opinión humana"),
        extra("¿Quién prometió el Consolador a sus discípulos?", "Jesucristo", "El rey David", "El apóstol Pedro", "Moisés")
    ),
    5 to listOf(
        extra("¿Qué figura usa 1 Pedro 5:8 para describir la amenaza del adversario?", "Un león rugiente que busca a quién devorar", "Un cordero que guía al rebaño", "Una paloma que anuncia paz", "Una lámpara que alumbra el camino"),
        extra("¿Qué postura recomienda la enseñanza frente a Satanás?", "Estar alerta ante el adversario", "Considerarlo mediador ante Dios", "Imitar sus obras", "Atribuirle la creación del universo"),
        extra("¿A quiénes se opone Satanás?", "A Dios y a su pueblo", "Solo a los gobernantes", "A la creación inanimada únicamente", "A los profetas del Antiguo Testamento exclusivamente"),
        extra("¿Qué nombre adicional de Satanás aparece en Apocalipsis 12:9?", "El gran dragón", "El Santo Paráclito", "El Hijo del Hombre", "El Sumo Pontífice")
    ),
    6 to listOf(
        extra("¿Qué acto se presenta como causa de la caída de Adán y Eva?", "Comer del árbol prohibido", "Rechazar el arca de Noé", "Abandonar Egipto", "Negarse a construir el templo"),
        extra("¿Qué significa «la caída del hombre» en la doctrina sobre Adán y Eva?", "La pérdida de su estado perfecto por desobedecer", "Una caída física desde el cielo", "La destrucción de toda la humanidad en el diluvio", "La caída de un reino político"),
        extra("¿Qué consecuencias de la caída enumera el punto?", "Imperfección, muerte y maldición", "Inmortalidad, perfección y riqueza", "Exilio, guerra y dominio político", "Enfermedad únicamente"),
        extra("¿A quiénes alcanzan las consecuencias de la caída?", "A toda la humanidad", "Solo a Adán y Eva", "Solo a los habitantes de Edén", "Únicamente a los reyes de Israel")
    ),
    7 to listOf(
        extra("¿Quién hizo el Plan Divino de Salvación?", "Dios el Padre", "Los apóstoles después de Pentecostés", "Los reyes de Israel", "La Iglesia de Roma"),
        extra("¿De qué resultados ofrece salida el plan de salvación?", "De las consecuencias de la caída", "De toda responsabilidad personal", "De la necesidad de creer", "De la existencia de la muerte física inmediatamente"),
        extra("¿Qué pagó Jesucristo dentro del plan de salvación?", "La deuda de todos los hombres", "Una deuda del Imperio romano", "El diezmo de los apóstoles", "El costo de construir el templo"),
        extra("¿Qué resultado final relaciona el punto con la salvación y la redención?", "La vida eterna", "El poder sobre otros pueblos", "La ausencia de toda dificultad", "La riqueza garantizada")
    ),
    8 to listOf(
        extra("¿Dónde se hizo la expiación según el punto?", "En la cruz", "En el trono de David", "En el desierto de Sinaí", "En el sepulcro de los apóstoles"),
        extra("¿Qué necesidad humana muestra la enseñanza sobre la sangre de Cristo?", "Necesitamos expiación y reconciliación con Dios", "Necesitamos autoridad política", "Necesitamos reemplazar la oración", "Necesitamos abolir el Evangelio"),
        extra("¿Qué proclama Lucas 24:47 en el nombre de Cristo?", "Arrepentimiento y remisión de pecados", "La inauguración del Reino Milenial", "La sustitución del sábado", "La formación de un gobierno terrenal"),
        extra("¿Qué representa la muerte de Cristo dentro de esta doctrina?", "La expiación hecha en la cruz", "La victoria de un imperio", "La abolición de toda obediencia", "La muerte definitiva de la esperanza")
    ),
    9 to listOf(
        extra("¿Qué debe aceptar cada individuo para recibir los beneficios del plan de salvación?", "A Cristo Jesús como su Salvador personal", "Un cargo en la Iglesia", "La autoridad de un gobierno", "Una tradición sin relación con el Evangelio"),
        extra("¿Qué significa imitar a Jesús al obedecer el Evangelio?", "Seguir su ejemplo de vida", "Repetir únicamente sus palabras", "Buscar poder político como él", "Evitar obedecer el Evangelio"),
        extra("¿Qué lugar ocupa la obediencia en los términos de la salvación?", "Se obedece la doctrina del Evangelio", "La obediencia sustituye a Cristo", "Solo los apóstoles obedecen", "La obediencia es innecesaria para todos"),
        extra("¿Qué vínculo presenta la enseñanza entre creer en Cristo y vivir?", "La fe se acompaña de obediencia y de su ejemplo", "Creer elimina toda responsabilidad", "La conducta hace innecesario creer", "La fe solo consiste en conocer una fecha")
    ),
    10 to listOf(
        extra("¿Qué debe hacer el creyente respecto a los daños que pueda reparar?", "Restituir en todo lo posible", "Ocultarlos sin corregirlos", "Esperar que otros los reparen", "Considerarlos irrelevantes después del bautismo"),
        extra("¿Qué representa el agua del bautismo por inmersión?", "El sepulcro del hombre viejo y el comienzo de una vida nueva", "La recepción de un cargo ministerial", "La purificación de los alimentos", "La entrada al Reino Milenial"),
        extra("¿Qué acompaña a la confesión dentro de los términos del Evangelio?", "El arrepentimiento del pecado", "La búsqueda de honores", "La venganza", "La renuncia a la oración"),
        extra("¿Cómo se describe la vida que comienza después del bautismo?", "Una vida nueva en obediencia a Dios", "Una vida sin mandamientos", "Una vida dedicada al poder civil", "Una vida que ya no requiere fe")
    ),
    11 to listOf(
        extra("¿Sobre qué material fueron escritos los Diez Mandamientos?", "Dos tablas de piedra", "Un rollo de papiro romano", "Una placa de bronce", "Las paredes del templo de Salomón"),
        extra("¿Quién escribió los Diez Mandamientos en las tablas?", "Dios, con su dedo", "El rey David", "Los escribas de Babilonia", "Los apóstoles en Jerusalén"),
        extra("¿Qué imagen usa Jesús para afirmar la permanencia de la Ley?", "Ni una jota ni una tilde desaparecerán antes de cumplirse", "La Ley desaparece con la primera generación", "Solo permanecen las normas civiles", "Los mandamientos cambian con cada reino"),
        extra("¿Qué papel tienen los mandamientos dentro de la vida del pueblo de Dios?", "Son observados por su pueblo en esta época", "Solo tuvieron valor antes de Moisés", "Se aplican únicamente a los gobernantes", "Fueron reemplazados por costumbres humanas")
    ),
    12 to listOf(
        extra("¿Qué límite horario establece la enseñanza para el sábado?", "Desde la puesta del sol del viernes hasta la del sábado", "Desde la medianoche del sábado hasta la del domingo", "Desde el amanecer del viernes hasta el del domingo", "Solo durante las horas de culto"),
        extra("¿Qué mandamiento establece la observancia del sábado?", "El cuarto", "El primero", "El sexto", "El décimo"),
        extra("¿Qué recuerda el sábado como memorial?", "La creación", "La salida de Babilonia", "La coronación de David", "La resurrección de Lázaro"),
        extra("¿Qué día guardaba Jesús según los ejemplos citados en el punto?", "El sábado", "El domingo como reposo semanal", "El miércoles", "El primer día de cada mes")
    ),
    13 to listOf(
        extra("¿En qué fecha del calendario bíblico comienza la observancia anual de la Cena?", "Al principio del día 14 de Nisán", "El primer día de Tishrei", "El séptimo día del mes de Siván", "El último día de cada año civil"),
        extra("¿Qué ordenanza conmemora la Cena del Señor?", "La muerte de Cristo", "La creación de la tierra", "La salida de Babilonia", "La coronación de los apóstoles"),
        extra("¿Qué característica debe tener el pan de la Cena?", "Ser sin levadura", "Ser fermentado", "Llevar miel", "Ser reemplazado por trigo sin preparar"),
        extra("¿Qué representan el pan y el jugo de uva en la Cena?", "El cuerpo y la sangre de Cristo", "Las tablas de la Ley y el Jordán", "El maná y el aceite", "La corona y el manto de Jesús")
    ),
    14 to listOf(
        extra("¿Qué costumbre de hospitalidad se relaciona con el lavatorio de pies?", "Ofrecer agua para lavar los pies al visitante", "Compartir la primera cosecha", "Ungir a los reyes antes de una batalla", "Lavar los alimentos antes de la Pascua"),
        extra("¿Qué actitud invierte Jesús al lavar los pies de sus discípulos?", "El orgullo, mediante un ejemplo de humildad", "La fe, mediante un ejemplo de riqueza", "La oración, mediante un ejemplo de autoridad", "La obediencia, mediante un ejemplo de dominio"),
        extra("¿En qué contexto religioso se practica esta enseñanza?", "En conexión con la Pascua del Señor", "En lugar del bautismo", "Como sustituto del sábado", "Solo durante el Reino Milenial"),
        extra("¿Qué deben aprender los discípulos del acto de Jesús?", "Servirse unos a otros con humildad", "Competir por el primer lugar", "Evitar todo servicio", "Buscar reconocimiento público")
    ),
    15 to listOf(
        extra("¿Qué necesidad práctica atiende la organización de la Iglesia?", "La cooperación de los creyentes para servir y proclamar el Evangelio", "El gobierno civil de las naciones", "La sustitución de la Biblia", "La competencia por riquezas"),
        extra("¿Qué fuente guía la organización de la Iglesia?", "El plan divino de la Biblia", "Las estructuras de los imperios", "Las preferencias de cada dirigente", "Las costumbres comerciales"),
        extra("¿Qué aspecto bíblico se busca sostener mediante la organización?", "La verdad estándar de la Biblia", "Una autoridad que reemplace a Cristo", "Las tradiciones contrarias a la Escritura", "El poder político de la Iglesia"),
        extra("¿Qué principio debe conservarse entre los creyentes organizados?", "La unidad", "La rivalidad por puestos", "La separación permanente", "La obediencia a los imperios")
    ),
    16 to listOf(
        extra("¿Qué función cumple el nombre bíblico de la Iglesia?", "Identificar a la organización del pueblo de Dios", "Nombrar una autoridad civil", "Distinguir los libros del Antiguo Testamento", "Señalar una fiesta anual"),
        extra("¿Qué nombre debe distinguir a la organización del pueblo de Dios?", "La Iglesia de Dios", "La Iglesia del Imperio", "La Asamblea de los Reyes", "La Iglesia de una ciudad"),
        extra("¿Qué autoridad sustenta el nombre propuesto para la Iglesia?", "La designación bíblica", "La elección de un gobernante", "La costumbre de un imperio", "El nombre de un apóstol"),
        extra("¿A quién pertenece la comunidad llamada «Iglesia de Dios»?", "A Dios", "A un rey terrenal", "A una nación política", "A un solo ministro")
    ),
    17 to listOf(
        extra("¿Qué porcentaje de las ganancias representa la décima parte?", "El diez por ciento", "El cincuenta por ciento", "El uno por ciento", "El cien por ciento"),
        extra("¿Qué pertenece a Dios además del diezmo, según la enseñanza?", "Las primicias de todo", "La totalidad de las posesiones de cada persona", "Los bienes de los gobernantes", "Solo las ofrendas materiales"),
        extra("¿Qué propósito tiene el plan financiero de diezmos y ofrendas?", "Sostener la obra del Evangelio", "Comprar la salvación", "Financiar campañas políticas", "Garantizar riqueza a quien da"),
        extra("¿Cómo se determina la medida de las ofrendas?", "Se dan liberalmente según las posibilidades", "Todos deben entregar idéntica cantidad", "Se entregan para recibir reconocimiento", "Se exige dar todas las posesiones")
    ),
    18 to listOf(
        extra("¿Qué distinción alimentaria aparece en la instrucción dada a Noé?", "Animales limpios y no limpios", "Alimentos crudos y cocidos", "Alimentos de Israel y de Egipto", "Frutas de verano e invierno"),
        extra("¿Qué debe evitar el pueblo de Dios al alimentarse?", "Lo que la Palabra prohíbe", "Todos los productos de origen vegetal", "Cualquier alimento cocido", "El agua"),
        extra("¿Qué criterio usa la enseñanza para determinar qué es alimento apropiado?", "La instrucción de Dios en su Palabra", "La costumbre más popular", "El precio del alimento", "La preferencia de cada gobernante"),
        extra("¿A quiénes se dirige la enseñanza sobre alimentación en la edad evangélica?", "Al pueblo de Dios y a los seguidores de Cristo", "Solo a los sacerdotes del templo antiguo", "Únicamente a los apóstoles", "A los gobernantes de Israel exclusivamente")
    ),
    19 to listOf(
        extra("¿Qué bebidas menciona expresamente la enseñanza entre las prácticas que deben eliminarse?", "Las bebidas alcohólicas", "El agua", "Todas las bebidas calientes", "Los jugos de uva sin fermentar"),
        extra("¿Qué incluye la exhortación a mantener limpio el cuerpo?", "Apartarse de vicios que degradan a la persona", "Buscar una apariencia perfecta", "Evitar toda actividad física", "Rechazar la atención médica"),
        extra("¿Qué imagen usa el punto para explicar el cuidado del cuerpo?", "El templo del Espíritu Santo", "Una posesión del gobierno", "Una herramienta comercial", "Una morada temporal sin valor"),
        extra("¿Qué sustancias nombra el punto junto con el tabaco?", "Drogas narcóticas y bebidas alcohólicas", "Agua y alimentos", "Aceite de unción y pan", "Medicamentos prescritos en todos los casos")
    ),
    20 to listOf(
        extra("¿Por qué los cristianos evitan las guerras y luchas carnales?", "Porque su lucha es espiritual", "Porque deben gobernar los ejércitos", "Porque la oración reemplaza toda ayuda", "Porque sus enemigos no existen"),
        extra("¿Qué deberían procurar los creyentes para sus enemigos?", "Hacer todo lo posible por su salvación", "Obligarlos a convertirse", "Vencerlos en una guerra", "Excluirlos de toda ayuda"),
        extra("¿Qué respuesta propone Romanos 12:17–21 ante el mal?", "Vencer el mal con el bien", "Devolver cada ofensa", "Buscar venganza personal", "Responder con violencia"),
        extra("¿Qué clase de armas se asocia con la lucha del creyente en 2 Corintios 10:4?", "Armas que no son carnales", "Armas del ejército romano", "Armas para conquistar naciones", "Armas para castigar a los adversarios")
    ),
    21 to listOf(
        extra("¿Dónde está sentado Jesús como Sumo Pontífice?", "A la diestra de Dios en los cielos", "En el trono de Roma", "En el templo de Jerusalén", "En el monte Sinaí"),
        extra("¿Qué actitud acompaña a la oración ante la incertidumbre?", "Presentar las peticiones a Dios con fe", "Exigir que Dios responda de una sola manera", "Repetir una cantidad exacta de palabras", "Dejar de pedir ayuda"),
        extra("¿Qué límites pone la enseñanza a la respuesta esperada?", "Dios contestará conforme a su voluntad", "Dios siempre concede riqueza", "Toda petición se cumple inmediatamente", "Solo se responde a quienes tienen cargo ministerial"),
        extra("¿Por medio de quién llega la Iglesia a Dios en oración?", "Por medio de Jesús, su Mediador", "Por medio de los gobernantes", "Por medio de los ángeles únicamente", "Por medio de sacrificios de animales")
    ),
    22 to listOf(
        extra("¿Qué no garantiza la oración por la salud de una persona?", "Que Dios conceda exactamente la respuesta que pedimos", "Que se pueda orar por los enfermos", "Que los ancianos puedan orar", "Que la oración se haga con fe"),
        extra("¿Qué deben hacer los ancianos cuando se les llama por un enfermo?", "Orar por él y ungirlo con aceite", "Prometer una curación inmediata", "Reemplazar toda atención médica", "Exigir una ofrenda"),
        extra("¿Qué disposición se relaciona con la oración por los enfermos?", "Confiar en Dios y orar con fe", "Exigir un resultado específico", "Evitar la oración comunitaria", "Atribuir la enfermedad siempre a falta de fe"),
        extra("¿Qué alcance puede tener la oración por la salud?", "Individual y comunitario", "Solo público", "Solo privado", "Únicamente durante una fiesta anual")
    ),
    23 to listOf(
        extra("¿Qué relación atribuye el punto a Jesucristo antes de la creación material?", "Ya existía y estaba en el plan de salvación", "Comenzó a existir después del bautismo", "Fue creado por los apóstoles", "Solo aparece al final del Milenio"),
        extra("¿Qué frase de Juan 1:14 identifica el cumplimiento en el nacimiento de Jesús?", "El Verbo se hizo carne y habitó entre nosotros", "La tierra fue hecha nueva", "El sábado llegó a su fin", "El templo se convirtió en el Reino"),
        extra("¿Qué título usa Juan 1:1–2 para Jesucristo?", "El Verbo", "El tercer ángel", "El adversario", "El rey de Babilonia"),
        extra("¿Qué dimensión del plan divino precede al nacimiento humano de Jesús?", "Su lugar en el plan de salvación", "La organización de Roma", "La construcción del tabernáculo", "La elección de los jueces de Israel")
    ),
    24 to listOf(
        extra("¿Qué señal relaciona Jesús con el tiempo que estaría en la tumba?", "La señal de Jonás", "La señal del arco iris", "La zarza ardiente", "La escalera de Jacob"),
        extra("¿Qué combinación de duración y día presenta esta cronología?", "Tres días y tres noches, hasta la parte final del sábado", "Dos días y dos noches, hasta el viernes", "Tres noches, hasta el domingo por la mañana", "Siete días, hasta el miércoles"),
        extra("¿Qué día de la semana señala el punto para la crucifixión?", "Miércoles", "Viernes", "Domingo", "Lunes"),
        extra("¿Qué día señala el punto para la resurrección de Jesús?", "La parte final del sábado", "El amanecer del viernes", "El comienzo del domingo", "La noche del miércoles")
    ),
    25 to listOf(
        extra("¿Qué grupo recibirá la predicación del Evangelio durante el Milenio?", "Quienes no lo oyeron en la era precristiana o postcristiana", "Solo los gobernantes de Roma", "Los apóstoles resucitados exclusivamente", "Quienes ya lo rechazaron todos por igual"),
        extra("¿Qué condición acompaña a quienes aceptan el Evangelio y retienen su esperanza?", "Serán como los ángeles", "Regresarán a una vida mortal", "Gobernarán el Imperio romano", "Dejarán de formar parte del reino"),
        extra("¿Qué dos grupos de seres humanos contempla el punto durante el Milenio?", "Redimidos inmortales y personas mortales", "Solo ángeles y profetas", "Solo impíos resucitados", "Únicamente gobernantes"),
        extra("¿Qué título bíblico se relaciona con ese período de mil años?", "La regeneración y los tiempos de la restauración", "La primera creación", "El día de Pentecostés", "La cautividad de Babilonia")
    ),
    26 to listOf(
        extra("¿Qué debe ocurrir antes de que descienda la Nueva Jerusalén?", "La tierra debe ser hecha nueva", "Debe concluir el Reino de la Gracia", "Debe comenzar la crucifixión", "Debe reunirse el pueblo en el Sinaí"),
        extra("¿Qué función tendrá la tierra nueva para los salvos?", "Será su hogar eterno", "Será un lugar temporal antes del Milenio", "Será la morada de los impíos", "Será un reino mortal de paso"),
        extra("¿En qué momento se completa la restitución de la tierra?", "Al fin del Milenio", "Antes de la venida de Cristo", "Durante el éxodo", "Al comenzar el Reino de la Gracia"),
        extra("¿De dónde desciende la Nueva Jerusalén?", "Del cielo", "De Palestina", "De Roma", "Del desierto")
    ),
    27 to listOf(
        extra("¿Cuál de estas secuencias presenta las tres fases del Reino de Dios?", "Gracia, Reino Milenial de Cristo y Reino Eterno de Dios", "Milenio, cautividad y Reino de Roma", "Creación, diluvio y éxodo", "Ley, profetas y evangelios"),
        extra("¿En cuál de las tres fases viven los creyentes actualmente?", "En el Reino Espiritual de la Gracia", "En el Reino Milenial de Cristo", "En el Reino Eterno de Dios", "En el reino de Babilonia"),
        extra("¿Cuándo reina Cristo junto con sus redimidos por mil años?", "En la segunda fase, el Reino Milenial", "En la fase actual de la Gracia", "Después del Reino Eterno", "Antes de la creación"),
        extra("¿Qué expresa la frase «Dios será todo en todos»?", "La culminación del Reino Eterno", "El inicio del recogimiento de Israel", "La primera predicación del Evangelio", "El comienzo de la caída del hombre")
    ),
    28 to listOf(
        extra("¿Qué característica tiene el recogimiento profetizado de Israel?", "Es literal y se dirige a la tierra de Palestina", "Es solo simbólico y no tiene lugar geográfico", "Se refiere a la salida de Egipto", "Ocurre después del Reino Eterno"),
        extra("¿Cómo se relaciona el recogimiento con la profecía?", "Se considera en proceso de cumplimiento", "Se declara cancelado", "Se limita a una tradición sin profecía", "Se sitúa antes de la creación"),
        extra("¿Qué acontecimiento señala el recogimiento de Israel?", "La pronta venida de Cristo", "El comienzo del diluvio", "La destrucción de Roma", "El fin del sábado semanal"),
        extra("¿A qué tierra se refiere el recogimiento anunciado?", "Palestina", "Egipto", "Babilonia", "Grecia")
    ),
    29 to listOf(
        extra("¿Cómo describe el punto la venida de Cristo?", "Personal y visible", "Secreta e invisible para todos", "Solo como un recuerdo simbólico", "Como una sucesión de gobiernos humanos"),
        extra("¿En qué forma volverá Cristo, según la comparación con su ascensión?", "En las nubes, de la misma forma en que fue llevado", "Como un gobernante romano", "En secreto desde el sepulcro", "En una serie de profetas"),
        extra("¿Qué se establecerá con la venida personal de Cristo?", "Su reino sobre la tierra", "Un imperio romano renovado", "La desaparición inmediata de toda profecía", "El regreso de los sacrificios animales"),
        extra("¿Qué vieron los discípulos cuando Jesús fue llevado al cielo?", "Su ascensión", "La creación de la Nueva Jerusalén", "La primera de las siete plagas", "El recogimiento de Israel")
    ),
    30 to listOf(
        extra("¿Por voluntad de quién no vino la profecía en tiempos pasados?", "No vino por voluntad humana", "Vino por voluntad de los gobernantes", "Vino por decisión de los comerciantes", "Vino por elección de los imperios"),
        extra("¿Quién inspiró a los santos hombres que hablaron profecía?", "El Espíritu Santo", "Los reyes de Israel", "Los escribas de Roma", "Los discípulos de Juan el Bautista"),
        extra("¿Para qué se estudia la profecía inspirada?", "Para conocer las señales del tiempo y nuestra relación con la venida de Cristo", "Para fijar el día y la hora exactos", "Para predecir la prosperidad individual", "Para reemplazar la enseñanza bíblica"),
        extra("¿Qué imagen de Salmos 119:105 se relaciona con la Palabra profética?", "Lámpara a los pies y lumbrera al camino", "Espada de un ejército romano", "Corona de un rey", "Puerta del templo")
    ),
    31 to listOf(
        extra("¿Qué ámbitos incluyen las señales consideradas en el punto?", "Político, religioso, físico, social e industrial", "Solo el astronómico", "Únicamente el militar", "Exclusivamente el económico"),
        extra("¿Qué conclusión extrae la enseñanza al considerar esas señales?", "Que vivimos en los tiempos del fin y Cristo está cerca", "Que se conoce el día exacto del regreso", "Que la segunda venida fue cancelada", "Que dejaron de cumplirse las profecías"),
        extra("¿Qué actitud debe evitarse al hablar de la venida de Cristo?", "Afirmar conocer el día y la hora", "Examinar las señales bíblicas", "Mantener esperanza", "Atender las profecías"),
        extra("¿Qué relación guardan las señales con la segunda venida?", "Apuntan a que está muy cerca", "Demuestran que nunca ocurrirá", "Solo describen acontecimientos pasados", "Reemplazan la esperanza cristiana")
    ),
    32 to listOf(
        extra("¿Qué afirma Eclesiastés 9:5 sobre la memoria de quien ha muerto?", "Queda en olvido", "Se vuelve omnisciente", "Reaparece en otra persona", "Continúa gobernando desde el cielo"),
        extra("¿Con qué compara el Nuevo Testamento el estado de los muertos antes de la resurrección?", "Con el sueño", "Con un viaje a otra vida consciente", "Con el Reino Milenial", "Con la primera creación"),
        extra("¿En qué orden sitúa el punto las dos resurrecciones?", "Los justos al principio del Milenio y los impíos al final", "Los impíos antes de la creación y los justos al final", "Ambos grupos al mismo tiempo antes del Milenio", "Los justos al final y los impíos al principio del Milenio"),
        extra("¿Quién guía al ser humano para entender los misterios de Dios?", "El Espíritu Santo", "La sabiduría humana por sí sola", "Los gobernantes civiles", "Las culturas paganas")
    ),
    33 to listOf(
        extra("¿En qué momento resucitarán los impíos muertos para el juicio final?", "Al final de los mil años", "Antes de la creación", "Al inicio del Reino de la Gracia", "Durante el ministerio de Jesús"),
        extra("¿Qué nombre recibe el lago de fuego en el juicio final?", "La segunda muerte", "La primera resurrección", "El Reino de la Gracia", "La Nueva Jerusalén"),
        extra("¿Qué resultado final tendrán los impíos en el lago de fuego?", "Serán destruidos completamente", "Vivirán eternamente en tormento consciente", "Reinarán durante el Milenio", "Recibirán una nueva oportunidad sin juicio"),
        extra("¿Qué acontecimiento precede al castigo final de los impíos?", "El juicio final", "La primera creación", "El bautismo de Jesús", "La salida de Egipto")
    ),
    34 to listOf(
        extra("¿Qué tres deseos condena expresamente 1 Juan 2:15–16?", "La concupiscencia de la carne, de los ojos y el orgullo de la vida", "La fe, la esperanza y el amor", "La oración, el ayuno y la caridad", "El trabajo, el descanso y el estudio"),
        extra("¿Qué pueden provocar las joyas costosas cuando se ostentan, según el punto?", "Envidias, codicias y pleitos", "Humildad y reconciliación", "Fe y obediencia", "Servicio y unidad"),
        extra("¿Qué lugar ocupa el creyente respecto a los deseos del mundo?", "No debe conformar su vida a ellos", "Debe imitarlos para obtener honor", "Debe buscar toda forma de ostentación", "Debe promover la rivalidad"),
        extra("¿En qué debe modelarse la vida del creyente?", "En las cosas espirituales", "En la riqueza y el prestigio", "En la competencia por cargos", "En la ostentación")
    ),
    35 to listOf(
        extra("¿Qué celebraciones enumera el punto entre las de origen pagano y no bíblico?", "Navidad, Cuaresma, Viernes Santo y Pascua de Resurrección", "Pascua de los Ázimos, Pentecostés y Cabañas", "El sábado y el Pentecostés", "La Cena anual del Señor y el lavatorio"),
        extra("¿Qué deben hacer los miembros respecto a esas festividades?", "No observarlas", "Convertirlas en días de reposo", "Celebrarlas como fiestas divinas", "Cambiarles el nombre y mantenerlas"),
        extra("¿Qué día semanal menciona el punto entre las prácticas no reconocidas como reposo bíblico?", "El domingo", "El sábado", "El miércoles", "El viernes al atardecer"),
        extra("¿Qué criterio distingue las festividades divinas de las paganas en estas enseñanzas?", "Su origen y fundamento bíblico", "Su popularidad", "La antigüedad de la costumbre", "La aprobación del gobierno")
    ),
    36 to listOf(
        extra("¿A quiénes se dirige la advertencia sobre el castigo por el pecado?", "A santos y pecadores", "Solo a los reyes de la tierra", "Únicamente a quienes ya murieron", "Solo a los ministros de la Iglesia"),
        extra("¿En qué período se cumple la ira descrita por las plagas?", "Antes y durante la segunda venida de Cristo", "Antes de la creación", "Después del Reino Eterno", "Durante el ministerio de los apóstoles"),
        extra("¿Qué efecto producirán los acontecimientos representados por las plagas?", "Gran aflicción y terror", "Prosperidad sin sufrimiento", "La desaparición de toda profecía", "La conversión inmediata de todos los imperios"),
        extra("¿Contra qué se dirigen las siete últimas plagas?", "Contra el pecado y los pecadores", "Contra los justos", "Contra los ángeles fieles", "Contra la creación de Dios")
    ),
    37 to listOf(
        extra("¿Qué función cumple el mensaje del tercer ángel?", "Advertir contra el poder de la Bestia", "Anunciar la permanencia de la Bestia", "Reemplazar el Evangelio", "Abandonar la profecía"),
        extra("¿Hasta qué período existirá el poder llamado la Bestia?", "Hasta el tiempo de la segunda venida de Cristo", "Solo antes de la creación", "Únicamente durante el éxodo", "Después del Reino Eterno"),
        extra("¿Qué lugar ocupa el mensaje del tercer ángel dentro de la predicación cristiana?", "Es parte del Evangelio", "Es una tradición ajena a la Biblia", "Sustituye a Cristo", "Es una orden política"),
        extra("¿Qué esperanza ofrece aceptar la advertencia del tercer ángel?", "Escapar de la ira de Dios", "Evitar toda obediencia", "Obtener poder sobre las naciones", "No enfrentar nunca pruebas")
    ),
    38 to listOf(
        extra("¿Qué requisito menciona el punto para reconocer un matrimonio civil anterior a la conversión?", "Que lo haya celebrado una autoridad del Registro Civil", "Que lo haya celebrado un ministro de la Iglesia", "Que se haya realizado durante una fiesta bíblica", "Que se haya inscrito en el Ministerio"),
        extra("¿Quién realiza la ceremonia religiosa matrimonial solicitada por la Iglesia?", "Uno de sus ministros", "Un juez militar", "Un comerciante", "Un gobernante romano"),
        extra("¿Qué ocurre después de la conversión respecto al divorcio?", "Solo se consideran las causas expuestas por Jesús", "Se admite por cualquier desacuerdo", "Se concede por decisión de terceros", "Se acepta únicamente por motivos económicos"),
        extra("¿Quién investiga si existe una causa bíblica para el divorcio?", "Una comisión ministerial", "Los familiares de la pareja", "Los gobernantes de cualquier país", "Una comisión de comerciantes")
    ),
    39 to listOf(
        extra("¿Qué nombre alternativo recibe la fiesta de la Pascua en el punto?", "Fiesta de los Ázimos", "Fiesta de las Semanas", "Fiesta de los Tabernáculos", "Fiesta de la Trompeta"),
        extra("¿Qué nombre alternativo recibe Pentecostés?", "Fiesta de las Semanas", "Fiesta de los Ázimos", "Fiesta de las Cabañas", "Día de Expiación"),
        extra("¿Qué nombre alternativo recibe la fiesta de las Cabañas?", "Tabernáculos", "Pentecostés", "Pascua de Resurrección", "Cuaresma"),
        extra("¿Hasta qué época se extiende la observancia de las tres fiestas bíblicas?", "Hasta la era cristiana", "Solo hasta antes de Moisés", "Solo durante el Reino Milenial", "Hasta la caída de Roma")
    )
)

fun expandedQuestionsForFaithPoint(pointId: Int): List<QuizQuestion> =
    expandedQuestionsByPoint[pointId].orEmpty()
