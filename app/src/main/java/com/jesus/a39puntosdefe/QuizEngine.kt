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

data class CompetitionRoundState(
    val currentQuestion: Int = 0,
    val correctAnswers: Int = 0,
    val secondsRemaining: Int = COMPETITION_SECONDS,
    val outcome: CompetitionOutcome? = null
) {
    fun answer(
        isCorrect: Boolean,
        totalQuestions: Int,
        nextQuestionSeconds: Int = COMPETITION_SECONDS
    ): CompetitionRoundState {
        if (outcome != null || totalQuestions <= 0) return this
        val attempted = currentQuestion + 1
        if (!isCorrect) {
            return copy(outcome = CompetitionOutcome(correctAnswers, attempted, timedOut = false))
        }

        val nextCorrect = correctAnswers + 1
        return if (currentQuestion >= totalQuestions - 1) {
            copy(
                correctAnswers = nextCorrect,
                outcome = CompetitionOutcome(
                    correctAnswers = nextCorrect,
                    attemptedQuestions = attempted,
                    timedOut = false,
                    completedAllQuestions = true
                )
            )
        } else {
            copy(
                currentQuestion = currentQuestion + 1,
                correctAnswers = nextCorrect,
                secondsRemaining = nextQuestionSeconds.coerceAtLeast(COMPETITION_SECONDS)
            )
        }
    }

    fun tick(): CompetitionRoundState {
        if (outcome != null || secondsRemaining <= 0) return this
        val remaining = secondsRemaining - 1
        return if (remaining == 0) {
            copy(
                secondsRemaining = 0,
                outcome = CompetitionOutcome(correctAnswers, currentQuestion + 1, timedOut = true)
            )
        } else {
            copy(secondsRemaining = remaining)
        }
    }
}

val CompetitionRoundStateSaver: Saver<CompetitionRoundState, Any> = listSaver(
    save = { state ->
        listOf(
            state.currentQuestion,
            state.correctAnswers,
            state.secondsRemaining,
            state.outcome?.correctAnswers ?: -1,
            state.outcome?.attemptedQuestions ?: 0,
            state.outcome?.timedOut ?: false,
            state.outcome?.completedAllQuestions ?: false
        )
    },
    restore = { values ->
        val outcomeCorrect = values[3] as Int
        CompetitionRoundState(
            currentQuestion = values[0] as Int,
            correctAnswers = values[1] as Int,
            secondsRemaining = (values[2] as Int).coerceAtLeast(COMPETITION_SECONDS),
            outcome = if (outcomeCorrect < 0) null else CompetitionOutcome(
                correctAnswers = outcomeCorrect,
                attemptedQuestions = values[4] as Int,
                timedOut = values[5] as Boolean,
                completedAllQuestions = values[6] as Boolean
            )
        )
    }
)

const val COMPETITION_SECONDS = 15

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
