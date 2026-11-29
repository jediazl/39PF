package com.jesus.a39puntosdefe

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class CompetitionRoundTest {
    @Test
    fun correctAnswerAdvancesAndRestartsTheFifteenSecondClock() {
        val almostExpired = (1 until COMPETITION_SECONDS).fold(CompetitionRoundState()) { state, _ -> state.tick() }
        assertEquals(1, almostExpired.secondsRemaining)
        assertNull(almostExpired.outcome)

        val nextQuestion = almostExpired.answer(isCorrect = true, totalQuestions = 20)
        assertEquals(1, nextQuestion.currentQuestion)
        assertEquals(1, nextQuestion.correctAnswers)
        assertEquals(COMPETITION_SECONDS, nextQuestion.secondsRemaining)
        assertNull(nextQuestion.outcome)
    }

    @Test
    fun incorrectAnswerEndsTheRoundAndIncludesThatAttemptInPercentage() {
        val state = CompetitionRoundState(currentQuestion = 4, correctAnswers = 4)
            .answer(isCorrect = false, totalQuestions = 20)

        assertNotNull(state.outcome)
        assertEquals(4, state.outcome?.correctAnswers)
        assertEquals(5, state.outcome?.attemptedQuestions)
        assertEquals(80, state.outcome?.percentage)
        assertFalse(state.outcome?.timedOut ?: true)
        assertFalse(state.outcome?.completedAllQuestions ?: true)
        assertEquals(state, state.answer(isCorrect = true, totalQuestions = 20))
    }

    @Test
    fun fifteenTicksWithoutAnAnswerEndsTheRoundAsATimeout() {
        val state = (1..COMPETITION_SECONDS).fold(CompetitionRoundState(currentQuestion = 2, correctAnswers = 2)) { round, _ ->
            round.tick()
        }

        assertEquals(0, state.secondsRemaining)
        assertEquals(3, state.outcome?.attemptedQuestions)
        assertEquals(2, state.outcome?.correctAnswers)
        assertEquals(66, state.outcome?.percentage)
        assertTrue(state.outcome?.timedOut ?: false)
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
}
