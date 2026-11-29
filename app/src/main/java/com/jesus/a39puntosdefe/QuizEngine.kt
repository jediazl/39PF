package com.jesus.a39puntosdefe

import kotlin.random.Random
import androidx.compose.runtime.saveable.Saver
import androidx.compose.runtime.saveable.listSaver

enum class QuizDifficulty {
    Normal,
    Advanced
}

data class CompetitionQuestion(
    val pointId: Int,
    val difficulty: QuizDifficulty,
    val question: DisplayQuestion
)

data class CompetitionOutcome(
    val correctAnswers: Int,
    val attemptedQuestions: Int,
    val timedOut: Boolean,
    val completedAllQuestions: Boolean = false
) {
    val percentage: Int
        get() = competitionPercentage(correctAnswers, attemptedQuestions)
}

/**
 * Estado de una ronda de competencia. Es la única fuente de verdad de la
 * ronda: la UI lo observa y lo avanza, nunca lleva su propio índice,
 * puntaje, contador de errores ni temporizador.
 *
 * Reglas (las mismas que muestra la UI):
 * - Cada pregunta tiene el tiempo que devuelve [competitionSecondsFor].
 * - Responder bien avanza a la siguiente pregunta; responder mal o agotar el
 *   tiempo cuenta un error.
 * - Con [MAX_COMPETITION_ERRORS] errores la ronda termina.
 * - [answer] solo registra la respuesta; la UI muestra la retroalimentación
 *   y [advance] pasa a la siguiente pregunta. Así la pregunta contestada
 *   sigue visible mientras se muestra si fue correcta o no.
 */
data class CompetitionRoundState(
    val currentQuestion: Int = 0,
    val correctAnswers: Int = 0,
    val wrongAnswers: Int = 0,
    val secondsRemaining: Int = COMPETITION_SECONDS,
    val answeredCorrectly: Boolean? = null,
    val outcome: CompetitionOutcome? = null
) {
    fun answer(
        isCorrect: Boolean,
        totalQuestions: Int
    ): CompetitionRoundState {
        if (outcome != null || answeredCorrectly != null || totalQuestions <= 0) return this
        val attempted = currentQuestion + 1
        if (isCorrect) {
            val nextCorrect = correctAnswers + 1
            return if (currentQuestion >= totalQuestions - 1) {
                copy(
                    correctAnswers = nextCorrect,
                    answeredCorrectly = true,
                    outcome = CompetitionOutcome(
                        correctAnswers = nextCorrect,
                        attemptedQuestions = attempted,
                        timedOut = false,
                        completedAllQuestions = true
                    )
                )
            } else {
                copy(correctAnswers = nextCorrect, answeredCorrectly = true)
            }
        }

        val nextWrong = wrongAnswers + 1
        return if (nextWrong >= MAX_COMPETITION_ERRORS || currentQuestion >= totalQuestions - 1) {
            copy(
                wrongAnswers = nextWrong,
                answeredCorrectly = false,
                outcome = CompetitionOutcome(correctAnswers, attempted, timedOut = false)
            )
        } else {
            copy(wrongAnswers = nextWrong, answeredCorrectly = false)
        }
    }

    /** Pasa a la siguiente pregunta después de mostrar la retroalimentación. */
    fun advance(nextQuestionSeconds: Int = COMPETITION_SECONDS): CompetitionRoundState {
        if (outcome != null || answeredCorrectly == null) return this
        return copy(
            currentQuestion = currentQuestion + 1,
            answeredCorrectly = null,
            secondsRemaining = nextQuestionSeconds.coerceAtLeast(COMPETITION_SECONDS)
        )
    }

    /**
     * Descuenta un segundo. Al llegar a cero, el tiempo agotado cuenta como
     * un error (igual que una respuesta incorrecta) y la ronda termina si
     * era el último error permitido o la última pregunta.
     */
    fun tick(totalQuestions: Int): CompetitionRoundState {
        if (outcome != null || answeredCorrectly != null || secondsRemaining <= 0 || totalQuestions <= 0) return this
        val remaining = secondsRemaining - 1
        if (remaining > 0) return copy(secondsRemaining = remaining)
        val nextWrong = wrongAnswers + 1
        val attempted = currentQuestion + 1
        return if (nextWrong >= MAX_COMPETITION_ERRORS || currentQuestion >= totalQuestions - 1) {
            copy(
                secondsRemaining = 0,
                wrongAnswers = nextWrong,
                answeredCorrectly = false,
                outcome = CompetitionOutcome(correctAnswers, attempted, timedOut = true)
            )
        } else {
            copy(secondsRemaining = 0, wrongAnswers = nextWrong, answeredCorrectly = false)
        }
    }
}

val CompetitionRoundStateSaver: Saver<CompetitionRoundState, Any> = listSaver(
    save = { state ->
        listOf(
            state.currentQuestion,
            state.correctAnswers,
            state.wrongAnswers,
            state.secondsRemaining,
            when (state.answeredCorrectly) {
                true -> 1
                false -> 0
                null -> -1
            },
            state.outcome?.correctAnswers ?: -1,
            state.outcome?.attemptedQuestions ?: 0,
            state.outcome?.timedOut ?: false,
            state.outcome?.completedAllQuestions ?: false
        )
    },
    restore = { values ->
        if (values.size < 9) {
            // Estado guardado por una versión anterior del estado de ronda.
            CompetitionRoundState()
        } else {
            val outcomeCorrect = values[5] as Int
            val answeredCode = values[4] as Int
            CompetitionRoundState(
                currentQuestion = values[0] as Int,
                correctAnswers = values[1] as Int,
                wrongAnswers = values[2] as Int,
                secondsRemaining = (values[3] as Int).coerceIn(0, 45),
                answeredCorrectly = when (answeredCode) {
                    1 -> true
                    0 -> false
                    else -> null
                },
                outcome = if (outcomeCorrect < 0) null else CompetitionOutcome(
                    correctAnswers = outcomeCorrect,
                    attemptedQuestions = values[6] as Int,
                    timedOut = values[7] as Boolean,
                    completedAllQuestions = values[8] as Boolean
                )
            )
        }
    }
)

const val COMPETITION_SECONDS = 15

/** Número de errores que termina una ronda de competencia. */
const val MAX_COMPETITION_ERRORS = 2

/** Gives longer questions and answer choices extra reading time. */
fun competitionSecondsFor(question: DisplayQuestion): Int {
    val wordsToRead = (listOf(question.text) + question.options.map { it.text })
        .sumOf { text -> text.trim().split(Regex("\\s+")).count { it.isNotBlank() } }
    val extraSeconds = (wordsToRead + 11) / 12
    return (COMPETITION_SECONDS + extraSeconds).coerceAtMost(45)
}

fun competitionPercentage(correctAnswers: Int, attemptedQuestions: Int): Int =
    if (attemptedQuestions <= 0) 0
    else (correctAnswers.coerceIn(0, attemptedQuestions) * 100) / attemptedQuestions

fun prepareQuizQuestions(
    pointId: Int,
    seed: Int = Random.nextInt(),
    difficulty: QuizDifficulty = QuizDifficulty.Normal
): List<DisplayQuestion> {
    val random = Random(seed)
    val pool = when (difficulty) {
        QuizDifficulty.Normal -> questionsForFaithPoint(pointId)
        QuizDifficulty.Advanced -> advancedQuestionsForFaithPoint(pointId)
    }
    return pool.shuffled(random)
        .take(expectedQuestionCount(pointId))
        .map { question -> question.toDisplayQuestion(random) }
}

/** Every advanced item asks the learner to join two separate facts from the same teaching. */
fun advancedQuestionsForFaithPoint(pointId: Int): List<QuizQuestion> {
    val facts = questionsForFaithPoint(pointId)
    if (facts.size < 2) return emptyList()

    return buildList {
        for (firstIndex in 0 until facts.lastIndex) {
            for (secondIndex in firstIndex + 1 until facts.size) {
                val first = facts[firstIndex]
                val second = facts[secondIndex]
                val correctFirst = first.options[first.correctIndex]
                val correctSecond = second.options[second.correctIndex]
                val correctPair = "$correctFirst  ·  $correctSecond"

                val distractors = buildList {
                    first.options.indices.filter { it != first.correctIndex }.forEach { firstWrong ->
                        second.options.indices.filter { it != second.correctIndex }.forEach { secondWrong ->
                            add("${first.options[firstWrong]}  ·  ${second.options[secondWrong]}")
                        }
                    }
                    first.options.indices.filter { it != first.correctIndex }.forEach { firstWrong ->
                        add("${first.options[firstWrong]}  ·  $correctSecond")
                    }
                    second.options.indices.filter { it != second.correctIndex }.forEach { secondWrong ->
                        add("$correctFirst  ·  ${second.options[secondWrong]}")
                    }
                }.filter { it != correctPair }.distinct().take(3)

                if (distractors.size == 3) {
                    add(
                        QuizQuestion(
                            text = "I. ${first.text}\nII. ${second.text}\n\n¿Cuál opción responde correctamente ambas, en ese orden?",
                            options = listOf(correctPair) + distractors,
                            correctIndex = 0
                        )
                    )
                }
            }
        }
    }
}

/** Builds a fresh mixed pool on each run: three recall items and two advanced items per point. */
fun buildCompetitionQuestionPool(seed: Int = Random.nextInt()): List<CompetitionQuestion> {
    val random = Random(seed)
    return (1..DOCTRINAL_POINTS).flatMap { pointId ->
        val normal = questionsForFaithPoint(pointId)
            .shuffled(random)
            .take(COMPETITION_NORMAL_QUESTIONS_PER_POINT)
            .map { question ->
                CompetitionQuestion(pointId, QuizDifficulty.Normal, question.toDisplayQuestion(random))
            }
        val advanced = advancedQuestionsForFaithPoint(pointId)
            .shuffled(random)
            .take(COMPETITION_ADVANCED_QUESTIONS_PER_POINT)
            .map { question ->
                CompetitionQuestion(pointId, QuizDifficulty.Advanced, question.toDisplayQuestion(random))
            }
        normal + advanced
    }.shuffled(random)
}

private fun QuizQuestion.toDisplayQuestion(random: Random): DisplayQuestion {
    val indexedOptions = options.mapIndexed { index, text -> index to text }.shuffled(random)
    val displayOptions = indexedOptions.mapIndexed { index, (_, text) ->
        QuizOption(('A' + index).toString(), text)
    }
    val correctOptionId = ('A' + indexedOptions.indexOfFirst { it.first == correctIndex }).toString()
    return DisplayQuestion(text, displayOptions, correctOptionId)
}

private const val COMPETITION_NORMAL_QUESTIONS_PER_POINT = 3
private const val COMPETITION_ADVANCED_QUESTIONS_PER_POINT = 2
