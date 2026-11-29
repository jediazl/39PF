package com.jesus.a39puntosdefe

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class FaithPointCatalogTest {
    @Test
    fun catalogContainsEveryFaithPointWithReadingAndReferences() {
        assertEquals((1..39).toList(), faithPointCatalog.map { it.id })
        assertEquals(39, faithPointCatalog.map { it.title }.distinct().size)

        faithPointCatalog.forEach { point ->
            assertTrue("Point ${point.id} has a title", point.title.isNotBlank())
            assertTrue("Point ${point.id} has a belief", point.belief.isNotBlank())
            assertTrue("Point ${point.id} has Bible references", point.references.isNotBlank())
            assertNotNull("Point ${point.id} can be opened", faithPointReading(point.id))
        }
    }

    @Test
    fun allPointsHaveUsableQuestionsThatStandAlone() {
        (1..39).forEach { pointId ->
            val questions = questionsForFaithPoint(pointId)
            assertTrue("Point $pointId has enough questions for its teaching length", questions.size >= expectedQuestionCount(pointId))
            assertTrue("Point $pointId needs more than nine questions", expectedQuestionCount(pointId) > 9)
            assertEquals("Point $pointId questions are distinct", questions.size, questions.map { it.text }.distinct().size)
            questions.forEach { question ->
                assertTrue("Question has text", question.text.isNotBlank())
                assertEquals("Question has four options", 4, question.options.size)
                assertEquals("Options are distinct", 4, question.options.distinct().size)
                assertTrue("Correct option index is valid", question.correctIndex in question.options.indices)
                assertFalse("Question must not require the reading", question.text.contains("según la lectura", ignoreCase = true))
                assertFalse("Question must not require the reading", question.text.contains("según el texto", ignoreCase = true))
                assertFalse("Question must not refer to the reading", question.text.contains("en esta enseñanza", ignoreCase = true))
                assertFalse("Question must not refer to the reading", question.text.contains("este punto", ignoreCase = true))
                assertFalse("Question must not refer to the reading", question.text.contains("descrito", ignoreCase = true))
                assertFalse("Question must not refer to the reading", question.text.contains("mencionadas", ignoreCase = true))
            }

            val selected = prepareQuizQuestions(pointId, seed = pointId * 13)
            assertEquals(expectedQuestionCount(pointId), selected.size)
            selected.forEach { displayQuestion ->
                val sourceQuestion = questions.single { it.text == displayQuestion.text }
                val correctOption = displayQuestion.options.single { it.id == displayQuestion.correctId }
                assertEquals(sourceQuestion.options[sourceQuestion.correctIndex], correctOption.text)
            }
        }
    }

    @Test
    fun shuffledQuestionsKeepTheCorrectAnswerAndGeneralReviewIsReal() {
        (1..39).forEach { pointId ->
            val displayQuestions = prepareQuizQuestions(pointId, seed = pointId * 13)
            assertEquals(expectedQuestionCount(pointId), displayQuestions.size)
            displayQuestions.forEachIndexed { index, displayQuestion ->
                assertTrue("Selected question belongs to the source bank", questionsForFaithPoint(pointId).any { it.text == displayQuestion.text })
                val correctOption = displayQuestion.options.single { it.id == displayQuestion.correctId }
                assertTrue(questionsForFaithPoint(pointId).any { source ->
                    source.text == displayQuestion.text && source.options[source.correctIndex] == correctOption.text
                })
                assertEquals(4, displayQuestion.options.map { it.id }.distinct().size)
            }
        }

        assertEquals("Repaso general", faithPointTitle(40))
        assertTrue(faithPointReading(40).orEmpty().isNotBlank())
        assertTrue(questionsForFaithPoint(40).size >= expectedQuestionCount(40))
        assertEquals(expectedQuestionCount(40), prepareQuizQuestions(40, seed = 18).size)
        assertTrue(prepareQuizQuestions(40).all { question -> question.options.any { it.id == question.correctId } })
    }

    @Test
    fun titleLookupNeverCrashesOutsideOneToForty() {
        assertEquals("Palabra de Dios", faithPointTitle(1))
        assertEquals("Festividades Divinas", faithPointTitle(39))
        assertEquals("Repaso general", faithPointTitle(40))
        assertEquals("Punto de fe", faithPointTitle(0))
        assertEquals("Punto de fe", faithPointTitle(-1))
        assertEquals("Punto de fe", faithPointTitle(41))
        assertNull(faithPointReading(0))
        assertNull(faithPointReading(41))
    }

    @Test
    fun longerTeachingsReceiveLargerQuestionSets() {
        assertEquals(10, expectedQuestionCount(2))
        assertEquals(11, expectedQuestionCount(7))
        assertEquals(12, expectedQuestionCount(3))
        assertEquals(13, expectedQuestionCount(24))
        assertEquals(0, expectedQuestionCount(41))
    }

    @Test
    fun advancedModeBuildsLongerIntegratedQuestionsForEveryPoint() {
        (1..39).forEach { pointId ->
            val advancedPool = advancedQuestionsForFaithPoint(pointId)
            assertTrue("Point $pointId has enough advanced questions", advancedPool.size >= expectedQuestionCount(pointId))
            assertTrue("Point $pointId questions combine two assertions", advancedPool.all { it.text.startsWith("I.") && it.text.contains("II.") })
            val sourceByText = questionsForFaithPoint(pointId).associateBy { it.text }
            advancedPool.forEach { question ->
                val statementLines = question.text.lineSequence().take(2).toList()
                val firstFact = sourceByText.getValue(statementLines[0].removePrefix("I. "))
                val secondFact = sourceByText.getValue(statementLines[1].removePrefix("II. "))
                val expectedAnswer = "${firstFact.options[firstFact.correctIndex]}  ·  ${secondFact.options[secondFact.correctIndex]}"
                assertEquals(expectedAnswer, question.options[question.correctIndex])
            }

            val selected = prepareQuizQuestions(pointId, seed = pointId * 31, difficulty = QuizDifficulty.Advanced)
            assertEquals(expectedQuestionCount(pointId), selected.size)
            selected.forEach { question ->
                assertEquals(4, question.options.size)
                assertEquals(4, question.options.map { it.text }.distinct().size)
                assertTrue(question.options.any { it.id == question.correctId })
            }
        }
    }

    @Test
    fun eachNewSeedCanProduceANewQuestionOrderAndAnswerOrder() {
        val firstRun = prepareQuizQuestions(24, seed = 100)
        val sameRun = prepareQuizQuestions(24, seed = 100)
        val secondRun = prepareQuizQuestions(24, seed = 101)

        assertEquals(firstRun, sameRun)
        assertTrue(firstRun != secondRun)
    }

    @Test
    fun competitionPoolCoversAllTeachingsAndMixesDifficulty() {
        val firstRun = buildCompetitionQuestionPool(seed = 505)
        val sameRun = buildCompetitionQuestionPool(seed = 505)
        val secondRun = buildCompetitionQuestionPool(seed = 506)

        assertEquals(39 * 5, firstRun.size)
        assertEquals(firstRun, sameRun)
        assertTrue(firstRun != secondRun)
        assertEquals((1..39).toSet(), firstRun.map { it.pointId }.toSet())
        assertEquals(setOf(QuizDifficulty.Normal, QuizDifficulty.Advanced), firstRun.map { it.difficulty }.toSet())
        (1..39).forEach { pointId ->
            assertEquals(3, firstRun.count { it.pointId == pointId && it.difficulty == QuizDifficulty.Normal })
            assertEquals(2, firstRun.count { it.pointId == pointId && it.difficulty == QuizDifficulty.Advanced })
        }
    }
}
