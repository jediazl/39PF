package com.jesus.a39puntosdefe

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class CompetitionRoundTest {
    @Test
    fun correctAnswerWaitsForAdvanceAndThenRestartsTheClock() {
        val answered = CompetitionRoundState(secondsRemaining = 20)
            .answer(isCorrect = true, totalQuestions = 20)

        // La respuesta queda registrada, pero la pregunta contestada sigue
        // visible mientras la UI muestra la retroalimentación.
        assertEquals(0, answered.currentQuestion)
        assertEquals(1, answered.correctAnswers)
        assertEquals(true, answered.answeredCorrectly)
        assertNull(answered.outcome)

        val advanced = answered.advance(nextQuestionSeconds = 25)
        assertEquals(1, advanced.currentQuestion)
        assertEquals(1, advanced.correctAnswers)
        assertNull(advanced.answeredCorrectly)
        assertEquals(25, advanced.secondsRemaining)
        assertNull(advanced.outcome)
    }

    @Test
    fun firstWrongAnswerDoesNotEndTheRoundButSecondDoes() {
        val firstError = CompetitionRoundState()
            .answer(isCorrect = false, totalQuestions = 20)

        assertEquals(1, firstError.wrongAnswers)
        assertEquals(false, firstError.answeredCorrectly)
        assertNull(firstError.outcome)

        val secondError = firstError
            .advance(nextQuestionSeconds = 15)
            .answer(isCorrect = false, totalQuestions = 20)

        assertEquals(2, secondError.wrongAnswers)
        assertEquals(0, secondError.correctAnswers)
        assertEquals(2, secondError.outcome?.attemptedQuestions)
        assertEquals(0, secondError.outcome?.percentage)
        assertFalse(secondError.outcome?.timedOut ?: true)
        assertFalse(secondError.outcome?.completedAllQuestions ?: true)
        assertEquals(secondError, secondError.answer(isCorrect = true, totalQuestions = 20))
    }

    @Test
    fun wrongAnswerOnTheLastQuestionEndsTheRound() {
        val state = CompetitionRoundState(currentQuestion = 4, correctAnswers = 4)
            .answer(isCorrect = false, totalQuestions = 5)

        assertEquals(5, state.outcome?.attemptedQuestions)
        assertEquals(4, state.outcome?.correctAnswers)
        assertEquals(80, state.outcome?.percentage)
        assertFalse(state.outcome?.timedOut ?: true)
    }

    @Test
    fun timeoutCountsAsAnErrorAndEndsTheRoundOnTheSecondError() {
        val firstTimeout = (1..COMPETITION_SECONDS).fold(CompetitionRoundState()) { round, _ ->
            round.tick(totalQuestions = 20)
        }

        assertEquals(0, firstTimeout.secondsRemaining)
        assertEquals(1, firstTimeout.wrongAnswers)
        assertEquals(false, firstTimeout.answeredCorrectly)
        assertNull(firstTimeout.outcome)

        val secondTimeout = (1..COMPETITION_SECONDS).fold(
            firstTimeout.advance(nextQuestionSeconds = COMPETITION_SECONDS)
        ) { round, _ -> round.tick(totalQuestions = 20) }

        assertEquals(0, secondTimeout.secondsRemaining)
        assertEquals(2, secondTimeout.wrongAnswers)
        assertEquals(2, secondTimeout.outcome?.attemptedQuestions)
        assertEquals(0, secondTimeout.outcome?.correctAnswers)
        assertTrue(secondTimeout.outcome?.timedOut ?: false)
    }

    @Test
    fun completingTheLastQuestionEndsAtOneHundredPercent() {
        val state = CompetitionRoundState(currentQuestion = 2, correctAnswers = 2)
            .answer(isCorrect = true, totalQuestions = 3)

        assertEquals(3, state.outcome?.correctAnswers)
        assertEquals(3, state.outcome?.attemptedQuestions)
        assertEquals(100, state.outcome?.percentage)
        assertTrue(state.outcome?.completedAllQuestions ?: false)
    }

    @Test
    fun advanceWithoutAnswerAndSecondAnswerAreIgnored() {
        val initial = CompetitionRoundState()
        assertEquals(initial, initial.advance())

        val answered = initial.answer(isCorrect = true, totalQuestions = 5)
        assertEquals(answered, answered.answer(isCorrect = false, totalQuestions = 5))
        assertEquals(answered, answered.tick(totalQuestions = 5))
    }

    @Test
    fun longerQuestionsGetMoreSecondsUpToFortyFive() {
        val shortQuestion = DisplayQuestion(
            "¿Dios?",
            listOf(
                QuizOption("A", "Sí"),
                QuizOption("B", "No"),
                QuizOption("C", "Tal vez"),
                QuizOption("D", "Nunca")
            ),
            "A"
        )
        val longQuestion = shortQuestion.copy(
            text = "Pregunta larga. " + "palabra ".repeat(100).trim(),
            options = shortQuestion.options.map {
                it.copy(text = "opción larga " + "palabra ".repeat(20).trim())
            }
        )
        val hugeQuestion = longQuestion.copy(text = "Pregunta enorme. " + "palabra ".repeat(600).trim())

        val shortSeconds = competitionSecondsFor(shortQuestion)
        val longSeconds = competitionSecondsFor(longQuestion)
        assertTrue(shortSeconds >= COMPETITION_SECONDS)
        assertTrue(longSeconds > shortSeconds)
        assertEquals(45, competitionSecondsFor(hugeQuestion))
    }

    @Test
    fun saverRoundTripsRoundState() {
        val state = CompetitionRoundState(
            currentQuestion = 3,
            correctAnswers = 2,
            wrongAnswers = 1,
            secondsRemaining = 12
        ).answer(isCorrect = true, totalQuestions = 10)

        val saved = CompetitionRoundStateSaver.save(state)
        val restored = CompetitionRoundStateSaver.restore(saved!!)
        assertEquals(state, restored)
    }
}
