# 39 Puntos de Fe

App Android para estudiar y repasar los 39 Puntos de Fe de la Iglesia de
Dios (Israelita). Funciona sin conexión: las enseñanzas, las preguntas y el
progreso viven en el dispositivo.

## Qué hace

- **Biblioteca**: los 39 puntos con búsqueda por título, número o palabra, y
  filtros por favoritos, aprobados y "a repasar". Incluye el repaso general
  (id 40), con preguntas mezcladas de todos los puntos.
- **Lectura**: texto completo de cada punto (letra de 18 a 28 puntos) y
  lectura en voz alta con TTS en español de México (`es-MX`).
- **Cuestionario**: modo Normal y modo Avanzado (preguntas de doble
  afirmación I y II) por punto. Se aprueba con 80 % o más.
- **Modo competencia**: 195 preguntas mezcladas de los 39 puntos (3 normales
  y 2 avanzadas por punto). Cada pregunta tiene al menos 15 segundos, y más
  tiempo si la pregunta es larga (máximo 45 s). Dos errores terminan el reto.
- **Favoritos, progreso y mejor puntaje**, guardados en el dispositivo.

## Qué no hace

- No tiene cuentas, registro ni inicio de sesión.
- No usa red, no envía datos a ningún servidor y no muestra anuncios. La
  única salida a internet es el enlace opcional "Consultar fuente", que abre
  el navegador con la página de los puntos de fe en
  `iglesiadediosisraelita.org`.
- No modifica ni sustituye el estudio de la Biblia: es una herramienta de
  repaso. Los textos y versículos corresponden a la enseñanza de la Iglesia
  de Dios (Israelita).

## Cómo compilar

Requisitos: Android Studio (Ladybug o posterior) con JDK 17, Android SDK 36
y un dispositivo o emulador con Android 7.0 (API 24) o superior.

```bash
./gradlew assembleDebug        # APK en app/build/outputs/apk/debug/
./gradlew testDebugUnitTest    # pruebas unitarias
./gradlew connectedDebugAndroidTest   # pruebas instrumentadas (requiere dispositivo/emulador)
```

También se puede abrir el proyecto en Android Studio y pulsar Run.

## Estructura

```
app/src/main/
  assets/faith_points/point_01.txt … point_39.txt   # lectura completa de cada punto
  java/com/jesus/a39puntosdefe/
    MainActivity.kt              # UI en Jetpack Compose (pantallas y navegación)
    AppNavigation.kt             # destinos y estado de navegación
    FaithPointCatalog.kt         # títulos, creencias y referencias de los 39 puntos
    QuestionBank.kt              # preguntas del punto 1
    FaithPointQuestionExtensions.kt  # preguntas adicionales y conteo esperado
    FaithPointQuizExpansion.kt   # preguntas de ampliación
    QuizEngine.kt                # cuestionarios, modo competencia y su temporizador
    StudyProgress.kt             # progreso, favoritos y mejor puntaje (SharedPreferences)
  res/drawable/ic_*.xml          # iconos vectoriales de la app
  res/mipmap-*/                  # icono del lanzador
app/src/test/                    # pruebas unitarias (JUnit)
app/src/androidTest/             # pruebas instrumentadas (assets y contexto)
```

La lectura completa de cada punto vive en un solo lugar: su archivo
`assets/faith_points/point_NN.txt`. El código solo guarda el resumen corto
(creencia) como respaldo si un archivo llegara a faltar; en ese caso la
pantalla de lectura lo avisa visiblemente.

El icono de Play Store (`app/src/main/ic_launcher-playstore.png`, 512 × 512)
está en la ubicación estándar que usa Android Studio para la ficha de la
tienda; no se usa dentro de la app.

## Privacidad

La app no pide permisos. No recoge, guarda ni comparte datos personales: el
progreso, los favoritos y el mejor puntaje se guardan solo en el dispositivo
(`SharedPreferences`). El permiso `ACCESS_NETWORK_STATE` solo sirve para
comprobar si hay conexión antes de abrir el enlace externo a la fuente.
