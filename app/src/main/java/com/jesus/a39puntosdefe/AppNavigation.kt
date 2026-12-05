package com.jesus.a39puntosdefe

import androidx.compose.runtime.saveable.Saver
import androidx.compose.runtime.saveable.listSaver

enum class AppDestination { Home, Library, Reading, QuizSetup, Quiz, Competition }

data class AppNavigation(
    val destination: AppDestination = AppDestination.Home,
    val pointId: Int = 0,
    val quizDifficulty: QuizDifficulty = QuizDifficulty.Normal,
    val quizSessionId: Int = 0,
    val competitionSeed: Int = 0
) {
    fun selectTab(index: Int): AppNavigation = copy(
        destination = if (index == 0) AppDestination.Home else AppDestination.Library,
        pointId = 0
    )

    fun openPoint(id: Int, quiz: Boolean = false): AppNavigation = copy(
        destination = if (quiz) AppDestination.QuizSetup else AppDestination.Reading,
        pointId = id
    )

    fun beginQuiz(difficulty: QuizDifficulty = quizDifficulty): AppNavigation = copy(
        destination = AppDestination.Quiz,
        quizDifficulty = difficulty,
        quizSessionId = quizSessionId + 1
    )

    fun startCompetition(seed: Int): AppNavigation = copy(
        destination = AppDestination.Competition,
        pointId = 0,
        competitionSeed = seed
    )

    fun returnHome(): AppNavigation = copy(destination = AppDestination.Home, pointId = 0)

    fun returnToLibrary(): AppNavigation = AppNavigation(AppDestination.Library)
}

val AppNavigationSaver: Saver<AppNavigation, Any> = listSaver(
    save = {
        listOf(
            it.destination.name,
            it.pointId,
            it.quizDifficulty.name,
            it.quizSessionId,
            it.competitionSeed
        )
    },
    restore = { values ->
        runCatching {
            require(values.size >= 5)
            AppNavigation(
                destination = AppDestination.valueOf(values[0] as String),
                pointId = (values[1] as Int).coerceIn(0, REVIEW_ID),
                quizDifficulty = QuizDifficulty.valueOf(values[2] as String),
                quizSessionId = (values[3] as Int).coerceAtLeast(0),
                competitionSeed = values[4] as Int
            )
        }.getOrDefault(AppNavigation())
    }
)
