package com.jesus.a39puntosdefe

import android.content.Context

const val PASS_PERCENT = 80
const val DOCTRINAL_POINTS = 39
const val REVIEW_ID = 40

fun studyProgressPercent(passedCount: Int): Int =
    (passedCount.coerceIn(0, DOCTRINAL_POINTS) * 100) / DOCTRINAL_POINTS

data class StudyProgress(
    val passedIds: Set<Int> = emptySet(),
    val failedIds: Set<Int> = emptySet(),
    val bestScorePercent: Int = 0,
    val bookmarkedIds: Set<Int> = emptySet()
)

object StudyProgressCodec {
    const val KEY_PASSED = "passed_ids"
    const val KEY_FAILED = "failed_ids"
    const val KEY_BEST = "best_score"
    const val KEY_BOOKMARKED = "bookmarked_ids"

    fun encodeIds(ids: Collection<Int>): String =
        ids.filter { it in 1..DOCTRINAL_POINTS }.toSortedSet().joinToString(",")

    fun decodeIds(raw: String?): Set<Int> =
        raw.orEmpty()
            .split(',')
            .mapNotNull { it.trim().toIntOrNull() }
            .filter { it in 1..DOCTRINAL_POINTS }
            .toSet()

    fun decode(passed: String?, failed: String?, best: String?, bookmarked: String? = null): StudyProgress {
        val passedIds = decodeIds(passed)
        val failedIds = decodeIds(failed) - passedIds
        val bestScore = best?.toIntOrNull()?.coerceIn(0, 100) ?: 0
        val bookmarkedIds = decodeIds(bookmarked)
        return StudyProgress(passedIds, failedIds, bestScore, bookmarkedIds)
    }
}

fun StudyProgress.withQuizResult(pointId: Int, passed: Boolean, scorePercent: Int): StudyProgress {
    val clampedScore = scorePercent.coerceIn(0, 100)
    val nextBest = maxOf(bestScorePercent, clampedScore)
    if (pointId !in 1..DOCTRINAL_POINTS) {
        return copy(bestScorePercent = nextBest)
    }
    return if (passed) {
        copy(
            passedIds = passedIds + pointId,
            failedIds = failedIds - pointId,
            bestScorePercent = nextBest
        )
    } else {
        copy(
            passedIds = passedIds - pointId,
            failedIds = failedIds + pointId,
            bestScorePercent = nextBest
        )
    }
}

fun StudyProgress.withBookmarkToggle(pointId: Int): StudyProgress {
    if (pointId !in 1..DOCTRINAL_POINTS) return this
    val nextBookmarks = if (pointId in bookmarkedIds) {
        bookmarkedIds - pointId
    } else {
        bookmarkedIds + pointId
    }
    return copy(bookmarkedIds = nextBookmarks)
}

class StudyProgressStore(context: Context) {
    private val prefs = context.applicationContext.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    fun load(): StudyProgress = StudyProgressCodec.decode(
        prefs.getString(StudyProgressCodec.KEY_PASSED, ""),
        prefs.getString(StudyProgressCodec.KEY_FAILED, ""),
        prefs.getInt(StudyProgressCodec.KEY_BEST, 0).toString(),
        prefs.getString(StudyProgressCodec.KEY_BOOKMARKED, "")
    )

    fun save(progress: StudyProgress) {
        prefs.edit()
            .putString(StudyProgressCodec.KEY_PASSED, StudyProgressCodec.encodeIds(progress.passedIds))
            .putString(StudyProgressCodec.KEY_FAILED, StudyProgressCodec.encodeIds(progress.failedIds))
            .putInt(StudyProgressCodec.KEY_BEST, progress.bestScorePercent.coerceIn(0, 100))
            .putString(StudyProgressCodec.KEY_BOOKMARKED, StudyProgressCodec.encodeIds(progress.bookmarkedIds))
            .apply()
    }

    companion object {
        const val PREFS_NAME = "study_progress"
    }
}
