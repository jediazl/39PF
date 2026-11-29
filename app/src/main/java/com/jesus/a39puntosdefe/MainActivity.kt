package com.jesus.a39puntosdefe

import android.content.ActivityNotFoundException
import android.content.Context
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import android.os.Bundle
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.jesus.a39puntosdefe.ui.theme.FaithAmber
import com.jesus.a39puntosdefe.ui.theme.FaithBlue
import com.jesus.a39puntosdefe.ui.theme.FaithGreen
import com.jesus.a39puntosdefe.ui.theme.FaithRed
import com.jesus.a39puntosdefe.ui.theme._39PuntosDeFeTheme
import kotlinx.coroutines.delay
import java.util.Locale
import kotlin.random.Random

private const val FAITH_SOURCE_URL = "https://www.iglesiadediosisraelita.org/puntos-de-fe"

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            _39PuntosDeFeTheme { AppRoot() }
        }
    }
}

@Composable
private fun AppRoot() {
    val context = LocalContext.current
    val progressStore = remember { StudyProgressStore(context) }
    val savedProgress = remember { progressStore.load() }
    var navigation by rememberSaveable(stateSaver = AppNavigationSaver) {
        mutableStateOf(AppNavigation())
    }
    val passedPoints = remember { mutableStateListOf<Int>().also { it.addAll(savedProgress.passedIds) } }
    val failedPoints = remember { mutableStateListOf<Int>().also { it.addAll(savedProgress.failedIds) } }
    val bookmarkedPoints = remember { mutableStateListOf<Int>().also { it.addAll(savedProgress.bookmarkedIds) } }
    var bestScorePercent by remember { mutableIntStateOf(savedProgress.bestScorePercent) }
    var showResetConfirmation by rememberSaveable { mutableStateOf(false) }

    fun persistProgress() {
        progressStore.save(
            StudyProgress(
                passedIds = passedPoints.toSet(),
                failedIds = failedPoints.toSet(),
                bestScorePercent = bestScorePercent,
                bookmarkedIds = bookmarkedPoints.toSet()
            )
        )
    }

    fun toggleBookmark(pointId: Int) {
        val next = StudyProgress(
            passedIds = passedPoints.toSet(),
            failedIds = failedPoints.toSet(),
            bestScorePercent = bestScorePercent,
            bookmarkedIds = bookmarkedPoints.toSet()
        ).withBookmarkToggle(pointId)
        bookmarkedPoints.clear()
        bookmarkedPoints.addAll(next.bookmarkedIds)
        persistProgress()
    }

    fun resetProgress() {
        passedPoints.clear()
        failedPoints.clear()
        bookmarkedPoints.clear()
        bestScorePercent = 0
        persistProgress()
        showResetConfirmation = false
    }

    BackHandler(
        enabled = navigation.destination in setOf(
            AppDestination.Reading,
            AppDestination.QuizSetup,
            AppDestination.Quiz,
            AppDestination.Competition
        )
    ) {
        navigation = if (navigation.destination == AppDestination.Competition) {
            navigation.returnHome()
        } else {
            navigation.returnToLibrary()
        }
    }

    val selectedTab = if (navigation.destination == AppDestination.Home) 0 else 1
    val showingBottomTabs = navigation.destination in setOf(AppDestination.Home, AppDestination.Library)

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        contentWindowInsets = WindowInsets(0, 0, 0, 0),
        topBar = {
            Surface(
                color = MaterialTheme.colorScheme.surface,
                shadowElevation = 3.dp,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier
                        .windowInsetsPadding(WindowInsets.safeDrawing.only(WindowInsetsSides.Top + WindowInsetsSides.Horizontal))
                        .padding(horizontal = 20.dp, vertical = 14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Surface(color = FaithBlue, shape = CircleShape, modifier = Modifier.size(40.dp)) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(painter = painterResource(R.drawable.ic_star), contentDescription = null, tint = Color.White, modifier = Modifier.size(22.dp))
                        }
                    }
                    Column {
                        Text("Puntos de Fe", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                        Text("Aprende a tu ritmo", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
            }
        },
        bottomBar = {
            if (showingBottomTabs) BottomTabs(selectedTab) { navigation = navigation.selectTab(it) }
        }
    ) { innerPadding ->
        AnimatedContent(
            targetState = navigation,
            modifier = Modifier
                .padding(innerPadding)
                .then(
                    if (showingBottomTabs) {
                        Modifier
                    } else {
                        Modifier.windowInsetsPadding(
                            WindowInsets.safeDrawing.only(WindowInsetsSides.Bottom + WindowInsetsSides.Horizontal)
                        )
                    }
                ),
            transitionSpec = {
                val isForward = targetState.destination != AppDestination.Home && initialState.destination == AppDestination.Home
                val slideSign = if (isForward) 1 else -1
                if (targetState.destination in setOf(AppDestination.Home, AppDestination.Library) &&
                    initialState.destination in setOf(AppDestination.Home, AppDestination.Library)) {
                    (slideInHorizontally(animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessLow)) { it * slideSign } +
                            fadeIn(animationSpec = spring(stiffness = Spring.StiffnessMedium)))
                        .togetherWith(
                            slideOutHorizontally(animationSpec = spring(dampingRatio = Spring.DampingRatioNoBouncy, stiffness = Spring.StiffnessLow)) { -it * slideSign } +
                                    fadeOut(animationSpec = spring(stiffness = Spring.StiffnessMedium))
                        )
                } else {
                    (slideInVertically(animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessLow)) { it / 8 } +
                            fadeIn(animationSpec = spring(stiffness = Spring.StiffnessMedium)) +
                            scaleIn(initialScale = 0.94f, animationSpec = spring(stiffness = Spring.StiffnessLow)))
                        .togetherWith(
                            slideOutVertically(animationSpec = spring(dampingRatio = Spring.DampingRatioNoBouncy, stiffness = Spring.StiffnessLow)) { it / 8 } +
                                    fadeOut(animationSpec = spring(stiffness = Spring.StiffnessMedium)) +
                                    scaleOut(targetScale = 0.94f, animationSpec = spring(stiffness = Spring.StiffnessLow))
                        )
                }
            },
            label = "mainContentTransition"
        ) { state ->
            when (state.destination) {
                AppDestination.Home -> HomeScreen(
                    passedCount = passedPoints.size,
                    bookmarkedCount = bookmarkedPoints.size,
                    bestScorePercent = bestScorePercent,
                    onStartStudy = { navigation = navigation.selectTab(1) },
                    onStartCompetition = {
                        navigation = navigation.startCompetition(Random.nextInt())
                    },
                    onResetProgress = { showResetConfirmation = true },
                    onOpenPoint = { navigation = navigation.openPoint(it) }
                )
                AppDestination.Library -> FaithPointsScreen(
                    passedPoints = passedPoints.toSet(),
                    failedPoints = failedPoints.toSet(),
                    bookmarkedPoints = bookmarkedPoints.toSet(),
                    onRead = { navigation = navigation.openPoint(it) },
                    onQuiz = { navigation = navigation.openPoint(it, quiz = true) },
                    onToggleBookmark = { toggleBookmark(it) }
                )
                AppDestination.Reading -> ReadingScreen(
                    pointId = state.pointId,
                    isBookmarked = state.pointId in bookmarkedPoints,
                    onBack = { navigation = navigation.returnToLibrary() },
                    onStartQuiz = { navigation = navigation.copy(destination = AppDestination.QuizSetup) },
                    onToggleBookmark = { toggleBookmark(state.pointId) }
                )
                AppDestination.QuizSetup -> QuizModeScreen(
                    pointId = state.pointId,
                    onBack = { navigation = navigation.returnToLibrary() },
                    onStartQuiz = { difficulty -> navigation = navigation.beginQuiz(difficulty) }
                )
                AppDestination.Quiz -> QuizScreen(
                    pointId = state.pointId,
                    difficulty = state.quizDifficulty,
                    sessionId = state.quizSessionId,
                    onQuit = { navigation = navigation.returnToLibrary() },
                    onRetry = { navigation = navigation.beginQuiz(navigation.quizDifficulty) },
                    onFinish = { scorePercent, passed ->
                        val finishedPointId = state.pointId
                        val next = StudyProgress(
                            passedIds = passedPoints.toSet(),
                            failedIds = failedPoints.toSet(),
                            bestScorePercent = bestScorePercent,
                            bookmarkedIds = bookmarkedPoints.toSet()
                        ).withQuizResult(finishedPointId, passed, scorePercent)
                        passedPoints.clear()
                        passedPoints.addAll(next.passedIds)
                        failedPoints.clear()
                        failedPoints.addAll(next.failedIds)
                        bestScorePercent = next.bestScorePercent
                        persistProgress()
                        navigation = navigation.returnToLibrary()
                    }
                )
                AppDestination.Competition -> CompetitionScreen(
                    seed = state.competitionSeed,
                    onHome = { navigation = navigation.returnHome() },
                    onReplay = { navigation = navigation.startCompetition(Random.nextInt()) },
                    onFinish = { scorePercent ->
                        bestScorePercent = maxOf(bestScorePercent, scorePercent)
                        persistProgress()
                    }
                )
            }
        }
    }

    if (showResetConfirmation) {
        AlertDialog(
            onDismissRequest = { showResetConfirmation = false },
            title = { Text("¿Reiniciar progreso?") },
            text = { Text("Se borrarán los puntos aprobados, intentos fallidos y favoritos. Esta acción no se puede deshacer.") },
            confirmButton = {
                TextButton(onClick = ::resetProgress) {
                    Text("Reiniciar", color = FaithRed, fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = { showResetConfirmation = false }) { Text("Cancelar") }
            }
        )
    }
}

@Composable
private fun BottomTabs(selectedTab: Int, onTabSelected: (Int) -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.surface)
            .windowInsetsPadding(WindowInsets.safeDrawing.only(WindowInsetsSides.Bottom + WindowInsetsSides.Horizontal))
            .padding(horizontal = 14.dp, vertical = 10.dp),
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        listOf(R.drawable.ic_home to "Inicio", R.drawable.ic_book to "Estudio").forEachIndexed { index, tab ->
            val selected = selectedTab == index
            val bg by animateColorAsState(
                targetValue = if (selected) FaithBlue else MaterialTheme.colorScheme.surfaceVariant,
                label = "tabBackground"
            )
            val fg by animateColorAsState(
                targetValue = if (selected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant,
                label = "tabForeground"
            )
            Surface(
                modifier = Modifier.weight(1f).clickable { onTabSelected(index) },
                shape = MaterialTheme.shapes.large,
                color = bg
            ) {
                Row(
                    modifier = Modifier.padding(vertical = 14.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(painter = painterResource(tab.first), contentDescription = null, tint = fg, modifier = Modifier.size(20.dp))
                    Text(tab.second, color = fg, style = MaterialTheme.typography.labelLarge)
                }
            }
        }
    }
}

@Composable
private fun HomeScreen(
    passedCount: Int,
    bookmarkedCount: Int,
    bestScorePercent: Int,
    onStartStudy: () -> Unit,
    onStartCompetition: () -> Unit,
    onResetProgress: () -> Unit,
    onOpenPoint: (Int) -> Unit
) {
    val spotlightId = remember { ((System.currentTimeMillis() / 86400000L) % DOCTRINAL_POINTS).toInt() + 1 }
    val spotlightTitle = faithPointTitle(spotlightId)
    val spotlightBelief = faithPointContent(spotlightId)?.belief ?: ""

    val rankTitle = when {
        passedCount >= 39 -> "Maestro de los 39 Puntos de Fe"
        passedCount >= 25 -> "Discípulo Avanzado"
        passedCount >= 10 -> "Estudioso de las Doctrinas"
        passedCount >= 1 -> "Caminante de la Fe"
        else -> "Iniciando el Camino"
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .background(MaterialTheme.colorScheme.background)
            .padding(18.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Card(
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
        ) {
            Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("¿Cómo funciona?", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                Text("1. Elige un punto de fe de la biblioteca o guárdalo en favoritos.", style = MaterialTheme.typography.bodyMedium)
                Text("2. Lee o escucha la enseñanza. También puedes responder su cuestionario.", style = MaterialTheme.typography.bodyMedium)
                Text("3. Consulta tu avance cuando quieras. En el reto, dos errores terminan la partida y al final verás tu puntaje.", style = MaterialTheme.typography.bodyMedium)
            }
        }

        Surface(
            shape = MaterialTheme.shapes.extraLarge,
            color = FaithBlue,
            shadowElevation = 8.dp,
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier
                    .background(Brush.linearGradient(listOf(FaithBlue, FaithBlue.copy(alpha = 0.78f), FaithGreen.copy(alpha = 0.88f))))
                    .padding(22.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text("ESTUDIO BÍBLICO", color = FaithAmber, style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold)
                Text(
                    "Explora los 39 Puntos de Fe",
                    color = Color.White,
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    "Lee o escucha cada enseñanza a tu ritmo. Tienes $bookmarkedCount puntos guardados en favoritos.",
                    color = Color.White.copy(alpha = 0.9f),
                    style = MaterialTheme.typography.bodyLarge
                )
                Button(
                    onClick = onStartStudy,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.surface,
                        contentColor = FaithBlue
                    ),
                    contentPadding = PaddingValues(horizontal = 18.dp, vertical = 12.dp)
                ) {
                    Text("Comenzar estudio", fontWeight = FontWeight.Bold)
                }
            }
        }

        // Spotlight Card
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .clickable { onOpenPoint(spotlightId) },
            colors = CardDefaults.cardColors(containerColor = FaithAmber.copy(alpha = 0.22f)),
            elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
        ) {
            Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                    Text("PUNTO DESTACADO DE HOY", color = FaithBlue, style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold)
                    Surface(color = FaithBlue, shape = CircleShape) {
                        Text("N.º $spotlightId", color = Color.White, modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp), style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold)
                    }
                }
                Text(spotlightTitle, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Text(spotlightBelief, style = MaterialTheme.typography.bodySmall, maxLines = 2, overflow = TextOverflow.Ellipsis, color = MaterialTheme.colorScheme.onSurfaceVariant)
                Text("Toca para leer y estudiar", color = FaithBlue, style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold)
            }
        }

        StatsCard(
            passedCount = passedCount,
            rankTitle = rankTitle,
            bestScorePercent = bestScorePercent,
            onResetProgress = onResetProgress
        )

        CompetitionEntryCard(onStartCompetition)
    }
}

@Composable
private fun CompetitionEntryCard(onStart: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = FaithBlue),
        elevation = CardDefaults.cardElevation(defaultElevation = 5.dp)
    ) {
        Column(
            modifier = Modifier
                .background(Brush.linearGradient(listOf(FaithBlue, Color(0xFF263C73), FaithGreen)))
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(9.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                Icon(painter = painterResource(R.drawable.ic_bolt), contentDescription = null, tint = FaithAmber, modifier = Modifier.size(18.dp))
                Text("RETO DE LOS 39 PUNTOS", color = FaithAmber, style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold)
            }
            Text("Modo competencia", color = Color.White, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
            Text(
                "Responde preguntas de los 39 puntos. Tienes al menos 15 segundos por pregunta; dos errores terminan el reto y verás tu puntaje.",
                color = Color.White.copy(alpha = 0.92f),
                style = MaterialTheme.typography.bodyMedium
            )
            Button(
                onClick = onStart,
                colors = ButtonDefaults.buttonColors(containerColor = Color.White, contentColor = FaithBlue),
                contentPadding = PaddingValues(horizontal = 18.dp, vertical = 11.dp)
            ) {
                Text("Iniciar competencia", fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
private fun StatsCard(passedCount: Int, rankTitle: String, bestScorePercent: Int, onResetProgress: () -> Unit) {
    val percent = studyProgressPercent(passedCount)
    val progress by animateFloatAsState(
        targetValue = percent / 100f,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessLow),
        label = "studyProgress"
    )
    Card(
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(11.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                Column {
                    Text("Avance general", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                    Text(rankTitle, style = MaterialTheme.typography.labelMedium, color = FaithBlue, fontWeight = FontWeight.Bold)
                }
                Surface(color = FaithGreen.copy(alpha = 0.12f), shape = MaterialTheme.shapes.large) {
                    Text("$percent%", color = FaithGreen, modifier = Modifier.padding(horizontal = 14.dp, vertical = 9.dp), fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium)
                }
            }
            LinearProgressIndicator(progress = { progress }, modifier = Modifier.fillMaxWidth(), color = FaithGreen)
            Text("$passedCount de $DOCTRINAL_POINTS puntos aprobados", style = MaterialTheme.typography.labelLarge)
            if (bestScorePercent > 0) {
                Text("Mejor puntaje en cuestionarios: $bestScorePercent%", style = MaterialTheme.typography.labelLarge, color = FaithBlue)
            }

            // Reset Progress Button
            Button(
                onClick = onResetProgress,
                colors = ButtonDefaults.buttonColors(containerColor = FaithRed, contentColor = Color.White),
                modifier = Modifier.fillMaxWidth(),
                contentPadding = PaddingValues(vertical = 12.dp)
            ) {
                Text("Reiniciar progreso", fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
private fun FaithPointsScreen(
    passedPoints: Set<Int>,
    failedPoints: Set<Int>,
    bookmarkedPoints: Set<Int>,
    onRead: (Int) -> Unit,
    onQuiz: (Int) -> Unit,
    onToggleBookmark: (Int) -> Unit
) {
    var query by rememberSaveable { mutableStateOf("") }
    var filterMode by rememberSaveable { mutableStateOf(0) } // 0: Todos, 1: Favoritos, 2: Aprobados, 3: A repasar

    val allIds = (1..DOCTRINAL_POINTS).toList() + REVIEW_ID
    val filteredIds = allIds.filter { id ->
        val title = faithPointTitle(id)
        val details = faithPointContent(id)?.belief.orEmpty()
        val matchesQuery = query.isBlank() || title.contains(query, ignoreCase = true) || details.contains(query, ignoreCase = true) || id.toString() == query.trim()
        val matchesFilter = when (filterMode) {
            1 -> id in bookmarkedPoints
            2 -> id in passedPoints
            3 -> id in failedPoints && id !in passedPoints
            else -> true
        }
        matchesQuery && matchesFilter
    }

    Column(modifier = Modifier.fillMaxSize()) {
        Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(verticalAlignment = Alignment.Bottom, horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                Column {
                    Text("Biblioteca de fe", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
                    Text("39 enseñanzas · 1 repaso", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
                Surface(color = FaithBlue.copy(alpha = 0.1f), shape = MaterialTheme.shapes.large) {
                    Text("$DOCTRINAL_POINTS temas", color = FaithBlue, modifier = Modifier.padding(horizontal = 10.dp, vertical = 7.dp), style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold)
                }
            }
            OutlinedTextField(
                value = query,
                onValueChange = { query = it },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                shape = MaterialTheme.shapes.large,
                label = { Text("Buscar enseñanza") },
                placeholder = { Text("Escribe el título o número del punto") },
                trailingIcon = if (query.isNotEmpty()) ({
                    TextButton(onClick = { query = "" }, contentPadding = PaddingValues(horizontal = 8.dp, vertical = 6.dp)) {
                        Text("Borrar")
                    }
                }) else null
            )
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState())) {
                FilterChip(
                    selected = filterMode == 0,
                    onClick = { filterMode = 0 },
                    label = { Text("Todos") }
                )
                FilterChip(
                    selected = filterMode == 1,
                    onClick = { filterMode = 1 },
                    label = { Text("Favoritos (${bookmarkedPoints.size})") }
                )
                FilterChip(
                    selected = filterMode == 2,
                    onClick = { filterMode = 2 },
                    label = { Text("Aprobados (${passedPoints.size})") }
                )
                FilterChip(
                    selected = filterMode == 3,
                    onClick = { filterMode = 3 },
                    label = { Text("A repasar (${failedPoints.size})") }
                )
            }
        }

        if (filteredIds.isEmpty()) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text("No encontramos enseñanzas con ese filtro.", color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(10.dp),
                contentPadding = PaddingValues(start = 14.dp, end = 14.dp, top = 2.dp, bottom = 18.dp)
            ) {
                items(filteredIds, key = { it }) { pointId ->
                    FaithPointCard(
                        pointId = pointId,
                        passed = pointId in passedPoints,
                        failed = pointId in failedPoints && pointId !in passedPoints,
                        bookmarked = pointId in bookmarkedPoints,
                        onRead = { onRead(pointId) },
                        onQuiz = { onQuiz(pointId) },
                        onToggleBookmark = { onToggleBookmark(pointId) }
                    )
                }
            }
        }
    }
}

@Composable
private fun FaithPointCard(
    pointId: Int,
    passed: Boolean,
    failed: Boolean,
    bookmarked: Boolean,
    onRead: () -> Unit,
    onQuiz: () -> Unit,
    onToggleBookmark: () -> Unit
) {
    val isReview = pointId == REVIEW_ID
    val title = faithPointTitle(pointId)
    val belief = faithPointContent(pointId)?.belief ?: "Repasa preguntas de varias enseñanzas y comprueba lo que recuerdas."
    val status = when {
        isReview -> "Disponible cuando quieras"
        passed -> "Aprobado · $PASS_PERCENT% o más"
        failed -> "Inténtalo de nuevo cuando quieras"
        else -> "Listo para estudiar"
    }
    val statusColor = when {
        passed -> FaithGreen
        failed -> FaithRed
        else -> MaterialTheme.colorScheme.onSurfaceVariant
    }
    Card(
        modifier = Modifier.fillMaxWidth().animateContentSize(animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessLow)),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Row(verticalAlignment = Alignment.Top, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Surface(
                    color = if (isReview) FaithAmber.copy(alpha = 0.2f) else FaithBlue.copy(alpha = 0.11f),
                    shape = MaterialTheme.shapes.medium,
                    modifier = Modifier.size(44.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        if (isReview) {
                            Icon(painter = painterResource(R.drawable.ic_star), contentDescription = null, tint = FaithAmber, modifier = Modifier.size(20.dp))
                        } else {
                            Text(pointId.toString().padStart(2, '0'), color = FaithBlue, fontWeight = FontWeight.Bold)
                        }
                    }
                }
                Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                    Text(
                        if (isReview) "Repaso general" else title,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Text(status, style = MaterialTheme.typography.labelSmall, color = statusColor)
                }
                IconButton(
                    onClick = onToggleBookmark,
                    modifier = Modifier.size(36.dp).semantics { contentDescription = if (bookmarked) "Quitar de favoritos" else "Guardar en favoritos" }
                ) {
                    Icon(
                        painter = painterResource(if (bookmarked) R.drawable.ic_star else R.drawable.ic_star_outline),
                        contentDescription = null,
                        tint = if (bookmarked) FaithAmber else MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(24.dp)
                    )
                }
                if (passed) Icon(painter = painterResource(R.drawable.ic_check), contentDescription = "Aprobado", tint = FaithGreen, modifier = Modifier.size(24.dp))
            }
            Text(
                belief,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 3,
                overflow = TextOverflow.Ellipsis
            )
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                FilledTonalButton(
                    onClick = onRead,
                    modifier = Modifier.weight(1f),
                    contentPadding = PaddingValues(horizontal = 8.dp, vertical = 9.dp)
                ) { Text("Leer", fontWeight = FontWeight.SemiBold) }
                Button(
                    onClick = onQuiz,
                    modifier = Modifier.weight(1f),
                    contentPadding = PaddingValues(horizontal = 8.dp, vertical = 9.dp)
                ) { Text(if (isReview) "Repasar" else "Cuestionario", fontWeight = FontWeight.SemiBold) }
            }
        }
    }
}

/** Resultado de cargar la lectura de un punto. */
private data class ReadingLoad(val text: String, val assetMissing: Boolean)

/**
 * Carga el texto completo del punto desde assets. Si el archivo falta o está
 * vacío, devuelve el resumen disponible y marca [ReadingLoad.assetMissing]
 * para que la pantalla lo avise en vez de sustituirlo en silencio.
 * El repaso general (id 40) no tiene archivo: su texto es el resumen.
 */
private fun loadReadingText(context: Context, pointId: Int): ReadingLoad {
    if (pointId !in 1..DOCTRINAL_POINTS) {
        return ReadingLoad(faithPointReading(pointId).orEmpty(), assetMissing = false)
    }
    val assetName = "faith_points/point_${pointId.toString().padStart(2, '0')}.txt"
    val assetText = runCatching {
        context.assets.open(assetName).bufferedReader().use { it.readText() }
    }.getOrNull()
    if (!assetText.isNullOrBlank()) return ReadingLoad(assetText, assetMissing = false)
    return ReadingLoad(faithPointReading(pointId).orEmpty(), assetMissing = true)
}

@Composable
private fun ReadingScreen(
    pointId: Int,
    isBookmarked: Boolean,
    onBack: () -> Unit,
    onStartQuiz: () -> Unit,
    onToggleBookmark: () -> Unit
) {
    val content = faithPointContent(pointId)
    val context = LocalContext.current
    val readingLoad = remember(pointId) { loadReadingText(context, pointId) }
    val reading = readingLoad.text
    val sourceUrl = if (pointId in 1..DOCTRINAL_POINTS) {
        "$FAITH_SOURCE_URL?punto=$pointId#indice"
    } else {
        "$FAITH_SOURCE_URL#indice"
    }
    val uriHandler = LocalUriHandler.current
    var sourceLinkMessage by rememberSaveable(pointId) { mutableStateOf<String?>(null) }

    fun openSourceLink() {
        val online = runCatching {
            val connectivityManager =
                context.getSystemService(Context.CONNECTIVITY_SERVICE) as? ConnectivityManager
            val capabilities = connectivityManager?.getNetworkCapabilities(connectivityManager.activeNetwork)
            capabilities?.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET) == true
        }.getOrNull()
        if (online == false) {
            sourceLinkMessage = "Sin conexión a internet. Revisa tu conexión e inténtalo de nuevo."
            return
        }
        try {
            uriHandler.openUri(sourceUrl)
            sourceLinkMessage = null
        } catch (_: ActivityNotFoundException) {
            sourceLinkMessage = "No hay un navegador disponible en este dispositivo para abrir el enlace."
        }
    }
    var readingFontSize by rememberSaveable(pointId) { mutableIntStateOf(20) }
    var speechReady by remember(pointId) { mutableStateOf(false) }
    var speechFailed by remember(pointId) { mutableStateOf(false) }
    var isSpeaking by remember(pointId) { mutableStateOf(false) }
    var textToSpeech by remember(pointId) { mutableStateOf<TextToSpeech?>(null) }

    DisposableEffect(context, pointId) {
        var engineRef: TextToSpeech? = null
        val engine = TextToSpeech(context) { status ->
            val activeEngine = engineRef
            if (status == TextToSpeech.SUCCESS && activeEngine != null) {
                val languageStatus = activeEngine.setLanguage(Locale.forLanguageTag("es-MX"))
                val isLanguageSupported = languageStatus >= TextToSpeech.LANG_AVAILABLE
                speechReady = isLanguageSupported
                speechFailed = !isLanguageSupported
                if (isLanguageSupported) {
                    activeEngine.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
                        override fun onStart(utteranceId: String?) { isSpeaking = true }
                        override fun onDone(utteranceId: String?) { isSpeaking = false }
                        override fun onError(utteranceId: String?) { isSpeaking = false }
                    })
                }
            } else {
                speechReady = false
                speechFailed = true
                isSpeaking = false
            }
        }
        engineRef = engine
        textToSpeech = engine
        onDispose {
            if (textToSpeech === engine) textToSpeech = null
            speechReady = false
            isSpeaking = false
            engine.stop()
            engine.shutdown()
        }
    }

    val readingParagraphs = remember(reading) {
        reading
            .replace(Regex("\\s+([A-ZÁÉÍÓÚÜÑ][A-ZÁÉÍÓÚÜÑ ,:()'’\\-]{3,})(?=\\s+Creemos)"), "\n$1\n")
            .lineSequence()
            .map(String::trim)
            .filter(String::isNotEmpty)
            .toList()
    }

    Column(modifier = Modifier.fillMaxSize().padding(horizontal = 16.dp, vertical = 10.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
            TextButton(onClick = onBack, contentPadding = PaddingValues(horizontal = 4.dp, vertical = 4.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                    Icon(painter = painterResource(R.drawable.ic_arrow_back), contentDescription = null, tint = FaithBlue, modifier = Modifier.size(18.dp))
                    Text("Volver a los puntos", color = FaithBlue, fontWeight = FontWeight.SemiBold)
                }
            }
            IconButton(
                onClick = onToggleBookmark,
                modifier = Modifier.semantics { contentDescription = if (isBookmarked) "Quitar de favoritos" else "Guardar en favoritos" }
            ) {
                Icon(
                    painter = painterResource(if (isBookmarked) R.drawable.ic_star else R.drawable.ic_star_outline),
                    contentDescription = null,
                    tint = if (isBookmarked) FaithAmber else MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.size(24.dp)
                )
            }
        }
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            Surface(color = FaithBlue.copy(alpha = 0.12f), shape = CircleShape, modifier = Modifier.size(42.dp)) {
                Box(contentAlignment = Alignment.Center) {
                    if (pointId == REVIEW_ID) {
                        Icon(painter = painterResource(R.drawable.ic_star), contentDescription = null, tint = FaithBlue, modifier = Modifier.size(20.dp))
                    } else {
                        Text(pointId.toString().padStart(2, '0'), color = FaithBlue, fontWeight = FontWeight.Bold)
                    }
                }
            }
            Column(modifier = Modifier.weight(1f)) {
                Text(if (pointId == REVIEW_ID) "Repaso general" else "Punto de Fe N.º $pointId", style = MaterialTheme.typography.labelMedium, color = FaithBlue)
                Text(faithPointTitle(pointId), style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            }
        }
        Column(
            modifier = Modifier.weight(1f).fillMaxWidth().verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            if (content != null) {
                Card(colors = CardDefaults.cardColors(containerColor = FaithAmber.copy(alpha = 0.18f))) {
                    Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text("Idea principal", style = MaterialTheme.typography.titleMedium, color = FaithBlue, fontWeight = FontWeight.Bold)
                        Text(
                            content.belief,
                            style = MaterialTheme.typography.bodyLarge.copy(lineHeight = 30.sp, fontWeight = FontWeight.SemiBold),
                            textAlign = TextAlign.Justify
                        )
                    }
                }
            }
            if (readingLoad.assetMissing) {
                Card(colors = CardDefaults.cardColors(containerColor = FaithRed.copy(alpha = 0.12f))) {
                    Text(
                        "No se pudo cargar el texto completo de este punto. Se muestra el resumen disponible.",
                        color = FaithRed,
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.SemiBold,
                        modifier = Modifier.padding(16.dp)
                    )
                }
            }
            Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface), elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)) {
                Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
                    Text("La enseñanza", style = MaterialTheme.typography.titleLarge, color = FaithBlue, fontWeight = FontWeight.Bold)
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        OutlinedButton(
                            onClick = { readingFontSize = (readingFontSize - 2).coerceAtLeast(18) },
                            enabled = readingFontSize > 18,
                            modifier = Modifier.size(48.dp).semantics { contentDescription = "Reducir tamaño de letra" },
                            contentPadding = PaddingValues(0.dp)
                        ) { Text("A−", fontWeight = FontWeight.Bold) }
                        Text("Letra $readingFontSize", style = MaterialTheme.typography.bodyMedium)
                        OutlinedButton(
                            onClick = { readingFontSize = (readingFontSize + 2).coerceAtMost(28) },
                            enabled = readingFontSize < 28,
                            modifier = Modifier.size(48.dp).semantics { contentDescription = "Aumentar tamaño de letra" },
                            contentPadding = PaddingValues(0.dp)
                        ) { Text("A+", fontWeight = FontWeight.Bold) }
                    }
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                        OutlinedButton(
                            onClick = {
                                textToSpeech?.speak(reading, TextToSpeech.QUEUE_FLUSH, null, "faith-point-$pointId")
                            },
                            enabled = speechReady,
                            modifier = Modifier.weight(1f),
                            contentPadding = PaddingValues(horizontal = 8.dp, vertical = 10.dp)
                        ) { Text("Escuchar enseñanza", fontWeight = FontWeight.SemiBold) }
                        OutlinedButton(
                            onClick = {
                                textToSpeech?.stop()
                                isSpeaking = false
                            },
                            enabled = speechReady && isSpeaking,
                            modifier = Modifier.weight(1f),
                            contentPadding = PaddingValues(horizontal = 8.dp, vertical = 10.dp)
                        ) { Text("Detener lectura", fontWeight = FontWeight.SemiBold) }
                    }
                    Text(
                        when {
                            isSpeaking -> "La lectura en voz alta está en curso."
                            speechReady -> "Puedes escuchar el texto o leerlo a tu ritmo."
                            speechFailed -> "No se pudo preparar una voz en español en este dispositivo."
                            else -> "Preparando la lectura en voz alta…"
                        },
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    readingParagraphs.forEach { paragraph ->
                        Text(
                            paragraph,
                            style = MaterialTheme.typography.bodyLarge.copy(
                                fontSize = readingFontSize.sp,
                                lineHeight = (readingFontSize * 1.65f).sp
                            ),
                            textAlign = TextAlign.Justify
                        )
                    }
                }
            }
            if (content != null) {
                Card(colors = CardDefaults.cardColors(containerColor = FaithAmber.copy(alpha = 0.13f))) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(7.dp)) {
                        Text("Pasajes para consultar", style = MaterialTheme.typography.titleSmall, color = FaithBlue, fontWeight = FontWeight.Bold)
                        Text(content.references, style = MaterialTheme.typography.bodyMedium)
                    }
                }
            }
            Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.65f))) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(7.dp)) {
                    Text("Sobre el cuestionario", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                    Text("Puedes responderlo directamente; cada pregunta incluye el tema necesario para entenderla sin volver a esta lectura.", style = MaterialTheme.typography.bodyMedium)
                }
            }
            TextButton(onClick = ::openSourceLink, modifier = Modifier.align(Alignment.CenterHorizontally)) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                    Icon(painter = painterResource(R.drawable.ic_open_in_new), contentDescription = null, tint = FaithBlue, modifier = Modifier.size(18.dp))
                    Text("Consultar fuente: Iglesia de Dios (Israelita)", color = FaithBlue)
                }
            }
            sourceLinkMessage?.let { message ->
                Text(
                    message,
                    color = FaithRed,
                    style = MaterialTheme.typography.bodyMedium,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.align(Alignment.CenterHorizontally)
                )
            }
        }
        Button(onClick = onStartQuiz, modifier = Modifier.fillMaxWidth(), contentPadding = PaddingValues(vertical = 14.dp)) {
            Text("Ir al cuestionario", fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
private fun QuizModeScreen(
    pointId: Int,
    onBack: () -> Unit,
    onStartQuiz: (QuizDifficulty) -> Unit
) {
    val isReview = pointId == REVIEW_ID
    val title = if (isReview) "Repaso general" else "Punto $pointId: ${faithPointTitle(pointId)}"
    var selectedDifficulty by rememberSaveable { mutableStateOf(QuizDifficulty.Normal) }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
        TextButton(onClick = onBack, contentPadding = PaddingValues(horizontal = 0.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                Icon(painter = painterResource(R.drawable.ic_arrow_back), contentDescription = null, tint = FaithBlue, modifier = Modifier.size(18.dp))
                Text("Volver", color = FaithBlue, fontWeight = FontWeight.SemiBold)
            }
        }
        Text("Modo de Cuestionario", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
        Text(title, style = MaterialTheme.typography.bodyLarge, color = MaterialTheme.colorScheme.onSurfaceVariant)

        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            DifficultyCard(
                title = "Modo Normal",
                description = "Preguntas claras y directas sobre la enseñanza fundamental.",
                selected = selectedDifficulty == QuizDifficulty.Normal,
                onClick = { selectedDifficulty = QuizDifficulty.Normal }
            )
            DifficultyCard(
                title = "Modo Avanzado",
                description = "Preguntas de doble afirmación (I y II) para comprobar un dominio profundo de los pasajes y doctrinas.",
                selected = selectedDifficulty == QuizDifficulty.Advanced,
                onClick = { selectedDifficulty = QuizDifficulty.Advanced }
            )
        }

        Button(
            onClick = { onStartQuiz(selectedDifficulty) },
            modifier = Modifier.fillMaxWidth(),
            contentPadding = PaddingValues(vertical = 14.dp)
        ) {
            Text("Comenzar cuestionario", fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
private fun DifficultyCard(
    title: String,
    description: String,
    selected: Boolean,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth().clickable(onClick = onClick),
        colors = CardDefaults.cardColors(
            containerColor = if (selected) FaithBlue.copy(alpha = 0.12f) else MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = if (selected) 4.dp else 1.dp)
    ) {
        Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                Text(title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = if (selected) FaithBlue else MaterialTheme.colorScheme.onSurface)
                if (selected) {
                    Surface(color = FaithBlue, shape = CircleShape, modifier = Modifier.size(24.dp)) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(painter = painterResource(R.drawable.ic_check), contentDescription = null, tint = Color.White, modifier = Modifier.size(14.dp))
                        }
                    }
                }
            }
            Text(description, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

@Composable
private fun CompetitionScreen(
    seed: Int,
    onHome: () -> Unit,
    onReplay: () -> Unit,
    onFinish: (Int) -> Unit
) {
    val questions = remember(seed) { buildCompetitionQuestionPool(seed) }
    val totalQuestions = questions.size
    // La duración de cada pregunta sale de competitionSecondsFor(): el mismo
    // cálculo que usa el motor de la ronda. No hay un segundo temporizador.
    val initialSeconds = remember(seed) {
        questions.firstOrNull()?.question?.let(::competitionSecondsFor) ?: COMPETITION_SECONDS
    }
    // Con la semilla como clave, al repetir el reto el índice, el puntaje y
    // los errores vuelven a cero en vez de conservar la ronda anterior.
    var round by rememberSaveable(seed, stateSaver = CompetitionRoundStateSaver) {
        mutableStateOf(CompetitionRoundState(secondsRemaining = initialSeconds))
    }
    var selectedOptionId by rememberSaveable(seed) { mutableStateOf<String?>(null) }

    val currentComp = questions.getOrNull(round.currentQuestion)
    val currentQuestion = currentComp?.question

    // Un solo temporizador: cada segundo descuenta en el estado de la ronda.
    LaunchedEffect(round.currentQuestion, round.answeredCorrectly, round.outcome) {
        while (round.secondsRemaining > 0 && round.answeredCorrectly == null && round.outcome == null) {
            delay(1000L)
            round = round.tick(totalQuestions)
        }
    }

    LaunchedEffect(round.outcome) {
        round.outcome?.let { onFinish(it.percentage) }
    }

    if (round.outcome != null || currentComp == null || currentQuestion == null) {
        CompetitionResultScreen(
            score = round.correctAnswers,
            attempted = round.outcome?.attemptedQuestions ?: 0,
            onHome = onHome,
            onReplay = onReplay
        )
        return
    }

    val timedOut = round.answeredCorrectly == false && round.secondsRemaining == 0

    Column(modifier = Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
            TextButton(onClick = onHome, contentPadding = PaddingValues(0.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                    Icon(painter = painterResource(R.drawable.ic_close), contentDescription = null, tint = FaithRed, modifier = Modifier.size(18.dp))
                    Text("Salir del reto", color = FaithRed, fontWeight = FontWeight.SemiBold)
                }
            }
            Surface(color = if (round.wrongAnswers == 0) FaithGreen.copy(alpha = 0.14f) else FaithRed.copy(alpha = 0.14f), shape = MaterialTheme.shapes.large) {
                Text("Errores: ${round.wrongAnswers} / $MAX_COMPETITION_ERRORS", color = if (round.wrongAnswers == 0) FaithGreen else FaithRed, modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp), fontWeight = FontWeight.Bold)
            }
        }
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
            Text("Punto de Fe N.º ${currentComp.pointId} · ${currentComp.difficulty}", style = MaterialTheme.typography.labelLarge, color = FaithBlue)
            Surface(
                color = if (round.secondsRemaining <= 5) FaithRed.copy(alpha = 0.15f) else FaithAmber.copy(alpha = 0.18f),
                shape = CircleShape
            ) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp), modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)) {
                    Icon(painter = painterResource(R.drawable.ic_schedule), contentDescription = null, tint = if (round.secondsRemaining <= 5) FaithRed else FaithAmber, modifier = Modifier.size(16.dp))
                    Text("${round.secondsRemaining}s", color = if (round.secondsRemaining <= 5) FaithRed else FaithAmber, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.labelMedium)
                }
            }
        }

        Card(
            modifier = Modifier.fillMaxWidth().animateContentSize(animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessLow)),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
        ) {
            Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    currentQuestion.text,
                    style = MaterialTheme.typography.titleMedium.copy(lineHeight = 26.sp),
                    fontWeight = FontWeight.Bold
                )
            }
        }

        LinearProgressIndicator(
            progress = { (round.currentQuestion + 1).toFloat() / totalQuestions.coerceAtLeast(1).toFloat() },
            modifier = Modifier.fillMaxWidth(),
            color = FaithBlue
        )
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text("Pregunta ${round.currentQuestion + 1} de $totalQuestions", style = MaterialTheme.typography.labelLarge)
            Text("Aciertos: ${round.correctAnswers}", style = MaterialTheme.typography.labelLarge, color = FaithGreen, fontWeight = FontWeight.Bold)
        }

        Column(modifier = Modifier.weight(1f).verticalScroll(rememberScrollState()), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            currentQuestion.options.forEach { option ->
                val isSelected = selectedOptionId == option.id
                val isCorrectOption = option.id == currentQuestion.correctId
                val containerColor = when {
                    selectedOptionId != null && isCorrectOption -> FaithGreen.copy(alpha = 0.22f)
                    isSelected && !isCorrectOption -> FaithRed.copy(alpha = 0.22f)
                    else -> MaterialTheme.colorScheme.surface
                }
                Card(
                    modifier = Modifier.fillMaxWidth().clickable(enabled = selectedOptionId == null) {
                        selectedOptionId = option.id
                        round = round.answer(option.id == currentQuestion.correctId, totalQuestions)
                    },
                    colors = CardDefaults.cardColors(containerColor = containerColor),
                    elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Surface(
                            color = MaterialTheme.colorScheme.surfaceVariant,
                            shape = CircleShape,
                            modifier = Modifier.size(28.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Text(option.id.uppercase(), fontWeight = FontWeight.Bold, style = MaterialTheme.typography.labelSmall)
                            }
                        }
                        Text(option.text, style = MaterialTheme.typography.bodyMedium, modifier = Modifier.weight(1f))
                    }
                }
            }
        }

        if (round.answeredCorrectly != null) {
            if (timedOut) {
                Text(
                    "Se acabó el tiempo para esta pregunta.",
                    color = FaithRed,
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth()
                )
            }
            Button(
                onClick = {
                    val nextSeconds = questions.getOrNull(round.currentQuestion + 1)
                        ?.question?.let(::competitionSecondsFor) ?: COMPETITION_SECONDS
                    round = round.advance(nextSeconds)
                    selectedOptionId = null
                },
                modifier = Modifier.fillMaxWidth(),
                contentPadding = PaddingValues(vertical = 12.dp)
            ) {
                Text("Siguiente pregunta", fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
private fun CompetitionResultScreen(
    score: Int,
    attempted: Int,
    onHome: () -> Unit,
    onReplay: () -> Unit
) {
    val percentage = (score * 100) / attempted.coerceAtLeast(1)
    val message = when {
        percentage >= 90 -> "¡Extraordinario! Tienes un dominio absoluto de los 39 Puntos de Fe."
        percentage >= 70 -> "¡Muy bien! Conoces profundamente las enseñanzas doctrinales."
        percentage >= 50 -> "¡Buen trabajo! Sigue repasando para afianzar tus conocimientos."
        else -> "Sigue explorando la biblioteca y repasa los puntos clave."
    }

    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Resultado del reto", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center)
        Spacer(modifier = Modifier.height(12.dp))
        Text("Puntuación: $score/${attempted.coerceAtLeast(1)}", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold, color = FaithBlue)
        Text("Aciertos: ${score}", style = MaterialTheme.typography.labelLarge, color = FaithGreen, fontWeight = FontWeight.Bold)
        Text("Errores: ${attempted - score}", style = MaterialTheme.typography.labelLarge, color = FaithRed, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(24.dp))
        Text(
            message,
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(horizontal = 16.dp)
        )
        Spacer(modifier = Modifier.height(28.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(16.dp), modifier = Modifier.fillMaxWidth()) {
            Button(
                onClick = onHome,
                modifier = Modifier.weight(1f),
                colors = ButtonDefaults.buttonColors(containerColor = FaithBlue, contentColor = Color.White),
                contentPadding = PaddingValues(vertical = 12.dp)
            ) {
                Text("Volver a inicio", fontWeight = FontWeight.Bold)
            }
            Button(
                onClick = onReplay,
                modifier = Modifier.weight(1f),
                colors = ButtonDefaults.buttonColors(containerColor = FaithGreen, contentColor = Color.White),
                contentPadding = PaddingValues(vertical = 12.dp)
            ) {
                Text("Repetir reto", fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
private fun QuizScreen(
    pointId: Int,
    difficulty: QuizDifficulty,
    sessionId: Int,
    onQuit: () -> Unit,
    onRetry: () -> Unit,
    onFinish: (Int, Boolean) -> Unit
) {
    val questions = remember(pointId, difficulty, sessionId) {
        prepareQuizQuestions(pointId, seed = sessionId * 31, difficulty = difficulty)
    }
    // Con punto, dificultad y sesión como claves, al reintentar el
    // cuestionario el índice y el puntaje vuelven a cero en vez de conservar
    // los de la sesión anterior.
    var currentIndex by remember(pointId, difficulty, sessionId) { mutableIntStateOf(0) }
    var score by remember(pointId, difficulty, sessionId) { mutableIntStateOf(0) }
    var selectedOptionId by remember(pointId, difficulty, sessionId) { mutableStateOf<String?>(null) }
    var isAnswerCorrect by remember(pointId, difficulty, sessionId) { mutableStateOf<Boolean?>(null) }
    var isFinished by remember(pointId, difficulty, sessionId) { mutableStateOf(false) }
    val currentQuestion = questions.getOrNull(currentIndex)

    if (isFinished || currentQuestion == null) {
        val scorePercent = (score * 100) / questions.size.coerceAtLeast(1)
        val passed = scorePercent >= PASS_PERCENT
        QuizResultScreen(pointId, score, questions.size, scorePercent, passed, onQuit, onRetry) { onFinish(scorePercent, passed) }
        return
    }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
            TextButton(onClick = onQuit, contentPadding = PaddingValues(0.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                    Icon(painter = painterResource(R.drawable.ic_close), contentDescription = null, tint = FaithRed, modifier = Modifier.size(18.dp))
                    Text("Salir", color = FaithRed, fontWeight = FontWeight.SemiBold)
                }
            }
            Surface(color = FaithBlue.copy(alpha = 0.12f), shape = MaterialTheme.shapes.large) {
                Text("Pregunta ${currentIndex + 1} / ${questions.size}", color = FaithBlue, modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp), fontWeight = FontWeight.Bold)
            }
        }
        val quizProgress by animateFloatAsState(
            targetValue = (currentIndex + 1).toFloat() / questions.size.toFloat(),
            animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessLow),
            label = "quizProgress"
        )
        LinearProgressIndicator(progress = { quizProgress }, modifier = Modifier.fillMaxWidth())

        Card(modifier = Modifier.fillMaxWidth().animateContentSize(), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface), elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)) {
            Column(modifier = Modifier.padding(18.dp)) {
                Text(currentQuestion.text, style = MaterialTheme.typography.titleMedium.copy(lineHeight = 26.sp), fontWeight = FontWeight.Bold)
            }
        }

        Column(modifier = Modifier.weight(1f).verticalScroll(rememberScrollState()), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            currentQuestion.options.forEach { option ->
                val isSelected = selectedOptionId == option.id
                val isCorrectOption = option.id == currentQuestion.correctId
                val containerColor = when {
                    selectedOptionId != null && isCorrectOption -> FaithGreen.copy(alpha = 0.22f)
                    isSelected && !isCorrectOption -> FaithRed.copy(alpha = 0.22f)
                    else -> MaterialTheme.colorScheme.surface
                }
                Card(
                    modifier = Modifier.fillMaxWidth().clickable(enabled = selectedOptionId == null) {
                        selectedOptionId = option.id
                        val correct = option.id == currentQuestion.correctId
                        isAnswerCorrect = correct
                        if (correct) score++
                    },
                    colors = CardDefaults.cardColors(containerColor = containerColor),
                    elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
                ) {
                    Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        Surface(color = MaterialTheme.colorScheme.surfaceVariant, shape = CircleShape, modifier = Modifier.size(28.dp)) {
                            Box(contentAlignment = Alignment.Center) { Text(option.id.uppercase(), fontWeight = FontWeight.Bold, style = MaterialTheme.typography.labelSmall) }
                        }
                        Text(option.text, style = MaterialTheme.typography.bodyMedium, modifier = Modifier.weight(1f))
                    }
                }
            }
        }

        if (selectedOptionId != null) {
            Button(onClick = {
                if (currentIndex + 1 < questions.size) {
                    currentIndex++
                    selectedOptionId = null
                    isAnswerCorrect = null
                } else isFinished = true
            }, modifier = Modifier.fillMaxWidth(), contentPadding = PaddingValues(vertical = 12.dp)) {
                Text("Siguiente pregunta", fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
private fun QuizResultScreen(
    pointId: Int,
    score: Int,
    total: Int,
    scorePercent: Int,
    passed: Boolean,
    onQuit: () -> Unit,
    onRetry: () -> Unit,
    onFinish: () -> Unit
) {
    val title = if (pointId == REVIEW_ID) "Resultado del Repaso" else "Resultado del Cuestionario"
    val message = if (passed) {
        "¡Felicitaciones! Has aprobado con un $scorePercent%. Tu esfuerzo en esta enseñanza ha dado fruto."
    } else {
        "Obtuviste un $scorePercent%. Se requiere al menos un $PASS_PERCENT% para aprobar. Puedes repasar la enseñanza e intentarlo de nuevo."
    }
    Column(modifier = Modifier.fillMaxSize().padding(24.dp), verticalArrangement = Arrangement.Center, horizontalAlignment = Alignment.CenterHorizontally) {
        Surface(color = (if (passed) FaithGreen else FaithRed).copy(alpha = 0.15f), shape = CircleShape, modifier = Modifier.size(80.dp)) {
            Box(contentAlignment = Alignment.Center) {
                Icon(
                    painter = painterResource(if (passed) R.drawable.ic_check else R.drawable.ic_close),
                    contentDescription = if (passed) "Aprobado" else "No aprobado",
                    tint = if (passed) FaithGreen else FaithRed,
                    modifier = Modifier.size(40.dp)
                )
            }
        }
        Spacer(modifier = Modifier.height(16.dp))
        Text(title, style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
        Text("$score de $total correctas ($scorePercent%)", style = MaterialTheme.typography.titleLarge, color = if (passed) FaithGreen else FaithRed, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(12.dp))
        Text(message, style = MaterialTheme.typography.bodyLarge, textAlign = TextAlign.Center, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Spacer(modifier = Modifier.height(24.dp))
        Button(onClick = onFinish, modifier = Modifier.fillMaxWidth(), contentPadding = PaddingValues(vertical = 12.dp)) { Text("Guardar y continuar", fontWeight = FontWeight.Bold) }
        Spacer(modifier = Modifier.height(8.dp))
        OutlinedButton(onClick = onRetry, modifier = Modifier.fillMaxWidth(), contentPadding = PaddingValues(vertical = 12.dp)) { Text("Intentar de nuevo", fontWeight = FontWeight.Bold) }
        Spacer(modifier = Modifier.height(8.dp))
        TextButton(onClick = onQuit) { Text("Volver a la biblioteca", color = FaithBlue) }
    }
}

@Preview(showBackground = true)
@Composable
private fun AppPreview() {
    _39PuntosDeFeTheme {
        HomeScreen(passedCount = 12, bookmarkedCount = 3, bestScorePercent = 90, onStartStudy = {}, onStartCompetition = {}, onResetProgress = {}, onOpenPoint = {})
    }
}
