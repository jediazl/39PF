package com.jesus.a39puntosdefe

import org.junit.Assert.assertEquals
import org.junit.Test

class AppNavigationTest {
    @Test
    fun backFromReadingReturnsToLibrary() {
        val reading = AppNavigation().selectTab(1).openPoint(12)

        assertEquals(AppNavigation(AppDestination.Library), reading.returnToLibrary())
    }

    @Test
    fun choosingAQuizOpensTheDifficultyPickerFirst() {
        val quiz = AppNavigation().selectTab(1).openPoint(24, quiz = true)

        assertEquals(AppDestination.QuizSetup, quiz.destination)
        assertEquals(24, quiz.pointId)
        assertEquals(AppDestination.Library, quiz.returnToLibrary().destination)
    }

    @Test
    fun startingQuizKeepsTheSelectedPoint() {
        val quiz = AppNavigation().selectTab(1).openPoint(5).beginQuiz()

        assertEquals(AppDestination.Quiz, quiz.destination)
        assertEquals(5, quiz.pointId)
        assertEquals(1, quiz.quizSessionId)
        assertEquals(QuizDifficulty.Normal, quiz.quizDifficulty)
    }

    @Test
    fun advancedQuizAndCompetitionKeepTheirSessionSettings() {
        val advanced = AppNavigation().selectTab(1).openPoint(9, quiz = true)
            .beginQuiz(QuizDifficulty.Advanced)
        assertEquals(QuizDifficulty.Advanced, advanced.quizDifficulty)
        assertEquals(9, advanced.pointId)

        val competition = AppNavigation().startCompetition(seed = 728)
        assertEquals(AppDestination.Competition, competition.destination)
        assertEquals(728, competition.competitionSeed)
        assertEquals(AppDestination.Home, competition.returnHome().destination)
    }

    @Test
    fun malformedSavedNavigationFallsBackToHomeInsteadOfCrashing() {
        val restored = AppNavigationSaver.restore(listOf("not-a-destination"))

        assertEquals(AppNavigation(), restored)
    }

    @Test
    fun restoredNavigationClampsImpossibleValues() {
        val restored = AppNavigationSaver.restore(
            listOf(AppDestination.Reading.name, 999, QuizDifficulty.Normal.name, -4, 12)
        )

        assertEquals(REVIEW_ID, restored.pointId)
        assertEquals(0, restored.quizSessionId)
    }
}
