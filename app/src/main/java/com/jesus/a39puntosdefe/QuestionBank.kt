package com.jesus.a39puntosdefe

data class QuizQuestion(
    val text: String,
    val options: List<String>,
    val correctIndex: Int
)

data class DisplayQuestion(
    val text: String,
    val options: List<QuizOption>,
    val correctId: String
)

data class QuizOption(val id: String, val text: String)

private fun q(
    text: String,
    a: String,
    b: String,
    c: String,
    d: String,
    correct: Char
) = QuizQuestion(
    text = text,
    options = listOf(a, b, c, d),
    correctIndex = correct.code - 'A'.code
)

val FAITH_POINT_1_READING = """
Punto de Fe N.º 1: La Santa Biblia

Creemos que la Santa Biblia, con sus divisiones del Antiguo y del Nuevo Testamento, es la Palabra de Dios, divinamente inspirada. Ninguna otra escritura ha sido inspirada de la misma manera. La Biblia es infalible en su enseñanza y contiene la voluntad y la revelación completas de Dios para la humanidad (2.ª Timoteo 3:16-17; 2.ª Pedro 1:19-21; Isaías 45:23; Hebreos 4:12; Mateo 24:35; Apocalipsis 22:18-19). Por medio de ella, Dios nos habla y nos muestra su voluntad.

Los pueblos de la antigüedad escribieron normas legislativas, morales y religiosas. Con el tiempo, esos escritos se tradujeron y quedaron registrados en libros que hoy se consideran sagrados. Sin embargo, creemos que no tienen la inspiración del Dios de Israel. La Biblia presenta pruebas de que es la verdadera Palabra de Dios y es infalible, como Dios mismo (Números 23:19).

La palabra griega biblion significa «libro» y biblia, «libros». Se dice que, en el siglo IV, el clérigo Jerónimo llamó «Biblioteca Divina» al conjunto de libros sagrados. Este nombre concuerda con la palabra Biblia, pues la Biblia reúne sesenta y seis libros.

La Biblia se designa con varios nombres: «las Escrituras» (Juan 5:39), «las Sagradas Escrituras» (2.ª Timoteo 3:15), «la Palabra de Dios» (Romanos 3:2) y «la Palabra de Jehová» (Isaías 28:13). La palabra Biblia ayuda a reconocer este conjunto de libros, aunque no aparece en el texto de la Sagrada Escritura. Juan Crisóstomo (344-407), patriarca de Constantinopla, introdujo el uso común de la palabra Biblia para designar los Libros Sagrados.

La Biblia se divide en dos partes: el Antiguo Testamento, que contiene 39 libros, y el Nuevo Testamento, que contiene 27. En total, son 66 libros. El Antiguo Testamento se escribió en hebreo, aunque algunos pasajes se escribieron en arameo: Jeremías 10:11, Daniel 2:4-7 y Esdras 4:8-6:18 y 7:12-26. Salvo algunas palabras y oraciones en arameo, el Nuevo Testamento se escribió en griego, idioma común en la época.

Alrededor del año 132 a. C., los judíos dividieron los 39 libros escritos en hebreo en tres partes: la Ley o Torá, los Profetas o Nevi'im y las Escrituras Sagradas o Ketuvim.

La Ley comprende los cinco libros de Moisés: Génesis, Éxodo, Levítico, Números y Deuteronomio.

La sección de los Profetas se divide en tres partes. Los Anteriores, también llamados Nevi'im Rishonim, incluyen Josué, Jueces, 1.º y 2.º de Samuel y 1.º y 2.º de Reyes. Los Posteriores, llamados Nevi'im Ajarónim, incluyen Isaías, Jeremías y Ezequiel. En un solo rollo se reúnen los doce Profetas Menores: Oseas, Joel, Amós, Abdías, Jonás, Miqueas, Nahum, Habacuc, Sofonías, Hageo, Zacarías y Malaquías.

Las Escrituras Sagradas o Ketuvim contienen trece libros. Los tres primeros, llamados «la Verdad», son Salmos, Proverbios y Job. A los cinco siguientes se les llama «Rollos» o Megillot: Cantares, Rut, Lamentaciones, Eclesiastés y Ester. El último grupo incluye Daniel, Esdras, Nehemías y 1.º y 2.º de Crónicas.

A esta división se refería Jesucristo cuando dijo: «Era necesario que se cumpliesen todas las cosas que están escritas de mí en la ley de Moisés, y en los profetas y en los salmos» (Lucas 24:44).

La Biblia fue inspirada por Dios por medio del Espíritu Santo, quien guio a hombres elegidos por el Altísimo en diferentes épocas (2.ª Pedro 1:21). No hay contradicción entre sus libros: creemos que una sola mente divina inspiró su enseñanza. Por eso, su mensaje mantiene continuidad a través de las épocas.

Estos son algunos motivos por los que creemos que la Biblia es la verdadera, única y auténtica Palabra de Dios. Ella fortalece nuestra fe, nos amonesta y nos instruye en todos los aspectos de la vida. Es la voluntad de Dios, a la que debemos sujetarnos si queremos heredar la vida eterna.
""".trimIndent()

val faithPoint1Questions: List<QuizQuestion> = listOf(
    q(
        "¿Cómo definimos la Santa Biblia?",
        "Un conjunto de mitos antiguos",
        "La divinamente inspirada Palabra de Dios",
        "Una colección de leyes humanas",
        "Un libro filosófico sin autoridad divina",
        'B'
    ),
    q(
        "¿Cuántos libros contiene la Biblia en total?",
        "39",
        "27",
        "66",
        "73",
        'C'
    ),
    q(
        "¿Cuáles son las dos grandes divisiones de la Biblia?",
        "Ley y Profetas",
        "Antiguo y Nuevo Testamento",
        "Evangelios y Epístolas",
        "Salmos y Proverbios",
        'B'
    ),
    q(
        "¿Cuántos libros contiene el Antiguo Testamento?",
        "27",
        "39",
        "66",
        "12",
        'B'
    ),
    q(
        "¿Cuántos libros contiene el Nuevo Testamento?",
        "27",
        "39",
        "66",
        "22",
        'A'
    ),
    q(
        "¿Qué afirmamos sobre la inspiración de otras escrituras antiguas?",
        "Todas son igualmente inspiradas por Dios",
        "Ninguna otra escritura ha sido inspirada de la misma manera",
        "Son superiores a la Biblia",
        "Tienen la misma autoridad que la Biblia",
        'B'
    ),
    q(
        "¿Qué característica tiene la Biblia respecto a su enseñanza?",
        "Es opinable y sujeta a error",
        "Es infalible en enseñanza",
        "Es solo un documento histórico",
        "Es simbólica únicamente",
        'B'
    ),
    q(
        "¿Qué contiene la Biblia respecto a la voluntad de Dios?",
        "Solo una parte de su voluntad",
        "La completa voluntad y revelación de Dios hacia el hombre",
        "Opiniones humanas sobre Dios",
        "Nada sobre la voluntad divina",
        'B'
    ),
    q(
        "¿Cómo nos relaciona Dios con nosotros por medio de la Biblia?",
        "Solo mediante tradiciones humanas",
        "Nos habla y nos muestra su voluntad",
        "Solo mediante sueños y visiones",
        "Solo mediante concilios eclesiásticos",
        'B'
    ),
    q(
        "¿Qué significa la palabra griega Biblion en singular?",
        "Biblioteca",
        "Libro",
        "Palabra",
        "Escritura",
        'B'
    ),
    q(
        "¿Qué significa el término Biblia en su sentido literal?",
        "Libro único",
        "Libros",
        "Palabra de Dios",
        "Biblioteca humana",
        'B'
    ),
    q(
        "¿Quién llamó al conjunto de libros «Biblioteca Divina» en el siglo IV?",
        "Juan Crisóstomo",
        "Jerónimo",
        "Agustín",
        "Atanasio",
        'B'
    ),
    q(
        "¿Quién introdujo la palabra Biblia al uso común para designar los Libros Sagrados?",
        "Jerónimo",
        "Juan Crisóstomo",
        "Martín Lutero",
        "Orígenes",
        'B'
    ),
    q(
        "¿Cuál de estos calificativos NO usa la Biblia para designarse a sí misma?",
        "Las Escrituras",
        "La Palabra de Dios",
        "La Palabra de Jehová",
        "El Libro de los Héroes",
        'D'
    ),
    q(
        "¿En qué idioma se escribió principalmente el Antiguo Testamento?",
        "Griego",
        "Latín",
        "Hebreo",
        "Arameo exclusivamente",
        'C'
    ),
    q(
        "¿En qué idioma fue escrito mayormente el Nuevo Testamento?",
        "Latín",
        "Hebreo",
        "Arameo",
        "Griego",
        'D'
    ),
    q(
        "¿Qué pasajes del Antiguo Testamento fueron escritos en arameo?",
        "Todo el libro de Isaías",
        "Jeremías 10:11; Daniel 2:4-7; Esdras 4:8-6:18; 7:12-26",
        "Todos los Salmos",
        "Génesis y Éxodo completos",
        'B'
    ),
    q(
        "¿En qué año aproximado los judíos dividieron los 39 libros hebreos en tres partes?",
        "70 d.C.",
        "132 a.C.",
        "325 d.C.",
        "1517 d.C.",
        'B'
    ),
    q(
        "¿Cómo se llaman las tres partes de la división judía del Antiguo Testamento?",
        "Ley, Evangelios y Epístolas",
        "Torá, Nevi'im y Ketuvim",
        "Pentateuco, Salmos y Profetas",
        "Ley, Historias y Poesía",
        'B'
    ),
    q(
        "¿Qué libros comprenden la Ley o Torá?",
        "Salmos, Proverbios y Job",
        "Génesis, Éxodo, Levítico, Números y Deuteronomio",
        "Isaías, Jeremías y Ezequiel",
        "Mateo, Marcos, Lucas y Juan",
        'B'
    ),
    q(
        "¿Cómo se denomina el grupo que incluye Josué, Jueces, Samuel y Reyes?",
        "Los Profetas Menores",
        "Los Anteriores o Nevi'im Rishonim",
        "Los Escritos o Ketuvim",
        "Los Rollos o Megillot",
        'B'
    ),
    q(
        "¿Qué profetas forman los Profetas Posteriores o Nevi'im Ajarónim?",
        "Oseas, Joel y Amós únicamente",
        "Isaías, Jeremías, Ezequiel y los doce Profetas Menores",
        "Salmos, Proverbios y Job",
        "Daniel, Esdras y Nehemías",
        'B'
    ),
    q(
        "¿Cuáles son los doce Profetas Menores?",
        "Isaías, Jeremías y Ezequiel",
        "Oseas, Joel, Amós, Abdías, Jonás, Miqueas, Nahum, Habacuc, Sofonías, Hageo, Zacarías y Malaquías",
        "Mateo, Marcos, Lucas y Juan",
        "Génesis, Éxodo, Levítico y Números",
        'B'
    ),
    q(
        "¿Cuántos libros contiene la sección Ketuvim o Escrituras Sagradas?",
        "Cinco",
        "Doce",
        "Trece",
        "Veintisiete",
        'C'
    ),
    q(
        "¿Cuáles son los tres primeros libros de Ketuvim llamados la VERDAD?",
        "Cantares, Rut y Ester",
        "Salmos, Proverbios y Job",
        "Daniel, Esdras y Nehemías",
        "Génesis, Éxodo y Levítico",
        'B'
    ),
    q(
        "¿Qué libros se conocen como los Rollos o Megillot?",
        "Daniel, Esdras y Nehemías",
        "Cantares, Rut, Lamentaciones, Eclesiastés y Ester",
        "Salmos, Proverbios y Job",
        "Josué, Jueces y Samuel",
        'B'
    ),
    q(
        "¿Qué libros integran el último grupo de Ketuvim?",
        "Los Evangelios",
        "Daniel, Esdras, Nehemías y 1.ª y 2.ª de Crónicas",
        "Los doce Profetas Menores",
        "Solo los Salmos",
        'B'
    ),
    q(
        "¿A qué división se refería Jesucristo al hablar de la ley de Moisés, los profetas y los salmos?",
        "A los Evangelios únicamente",
        "A la división judía: Torá, Nevi'im y Ketuvim",
        "A la tradición oral farisaica",
        "A los escritos apócrifos",
        'B'
    ),
    q(
        "¿Cómo fue inspirada la Biblia?",
        "Por la sabiduría humana acumulada",
        "Literalmente dictada por el Espíritu Santo a hombres elegidos por Dios",
        "Por revelaciones privadas posteriores a los apóstoles",
        "Por tradiciones filosóficas griegas",
        'B'
    ),
    q(
        "¿Qué afirmamos sobre la unidad de los libros bíblicos?",
        "Hay contradicciones inevitables entre ellos",
        "No hay contradicción; una sola mente divina la concibió y dictó",
        "Cada libro es independiente y sin relación",
        "Son colecciones de mitos sin unidad",
        'B'
    ),
    q(
        "¿Cuál es uno de los propósitos de la Biblia en la vida del creyente?",
        "Servir solo como documento histórico",
        "Fortalecer la fe, amonestar e instruir en la vida",
        "Reemplazar la ley civil de cada nación",
        "Ser un manual de política",
        'B'
    ),
    q(
        "¿Qué efecto produce oír la Biblia en la fe del creyente?",
        "La debilita",
        "La fortalece",
        "No tiene efecto alguno",
        "La reemplaza por rituales",
        'B'
    ),
    q(
        "¿Qué relación tiene la Biblia con la Vida Eterna?",
        "No tiene relación alguna",
        "Debemos sujetarnos a ella para heredar la Vida Eterna",
        "Solo los rituales garantizan la Vida Eterna",
        "La Vida Eterna depende de la riqueza material",
        'B'
    ),
    q(
        "¿Por qué otros libros llamados sagrados no tienen la misma autoridad que la Biblia?",
        "Porque son más recientes",
        "Porque no tienen la inspiración del Dios de Israel",
        "Porque están escritos en latín",
        "Porque no contienen leyes morales",
        'B'
    ),
    q(
        "¿Qué libro NO pertenece a la Torá?",
        "Levítico",
        "Números",
        "Josué",
        "Deuteronomio",
        'C'
    ),
    q(
        "¿Qué versículo de Números apoya que la Biblia es infalible como Dios mismo?",
        "Números 23:19",
        "Números 12:3",
        "Números 6:24",
        "Números 1:1",
        'A'
    ),
    q(
        "¿Qué versículo de Hebreos describe la Escritura como viva y eficaz?",
        "Hebreos 4:12",
        "Hebreos 11:1",
        "Hebreos 1:1",
        "Hebreos 13:8",
        'A'
    ),
    q(
        "¿Qué advierte Apocalipsis 22:18-19 respecto a la Escritura?",
        "Que puede adaptarse según la cultura",
        "Que no se debe añadir ni quitar de sus palabras",
        "Que solo los concilios pueden modificarla",
        "Que no hay advertencia alguna",
        'B'
    ),
    q(
        "¿Cuántos libros en total componen la «Biblioteca Divina» o Biblia?",
        "39 libros",
        "27 libros",
        "66 libros",
        "73 libros",
        'C'
    )
)
