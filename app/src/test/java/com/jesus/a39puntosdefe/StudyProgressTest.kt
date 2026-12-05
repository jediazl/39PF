package com.jesus.a39puntosdefe

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class StudyProgressTest {
    @Test
    fun codecRoundTripsValidPointIdsAndIgnoresJunk() {
        val encoded = StudyProgressCodec.encodeIds(listOf(3, 1, 3, 40, 0, 12))
        assertEquals("1,3,12", encoded)
        assertEquals(setOf(1, 3, 12), StudyProgressCodec.decodeIds(encoded))
        assertEquals(emptySet<Int>(), StudyProgressCodec.decodeIds(" ,abc, ,"))
    }

    @Test
    fun decodePrefersPassedOverFailedAndClampsScore() {
        val progress = StudyProgressCodec.decode("2,5", "5,8,abc", "140", "4,12")
        assertEquals(setOf(2, 5), progress.passedIds)
        assertEquals(setOf(8), progress.failedIds)
        assertEquals(100, progress.bestScorePercent)
        assertEquals(setOf(4, 12), progress.bookmarkedIds)
    }

    @Test
    fun quizResultPersistsPassAndClearsFailure() {
        val afterFail = StudyProgress().withQuizResult(7, passed = false, scorePercent = 40)
        assertEquals(setOf(7), afterFail.failedIds)
        assertEquals(40, afterFail.bestScorePercent)

        val afterPass = afterFail.withQuizResult(7, passed = true, scorePercent = 90)
        assertTrue(7 in afterPass.passedIds)
        assertFalse(7 in afterPass.failedIds)
        assertEquals(90, afterPass.bestScorePercent)
    }

    @Test
    fun bookmarkToggleAddsAndRemovesBookmarks() {
        val initial = StudyProgress()
        val bookmarked = initial.withBookmarkToggle(15)
        assertTrue(15 in bookmarked.bookmarkedIds)

        val unbookmarked = bookmarked.withBookmarkToggle(15)
        assertFalse(15 in unbookmarked.bookmarkedIds)
    }

    @Test
    fun bookmarkToggleIgnoresReviewAndOutOfRangeIds() {
        val initial = StudyProgress(bookmarkedIds = setOf(3))

        assertEquals(initial, initial.withBookmarkToggle(REVIEW_ID))
        assertEquals(initial, initial.withBookmarkToggle(0))
        assertEquals(initial, initial.withBookmarkToggle(40))
    }

    @Test
    fun reviewQuizDoesNotMarkADoctrinalPoint() {
        val progress = StudyProgress().withQuizResult(REVIEW_ID, passed = true, scorePercent = 100)
        assertTrue(progress.passedIds.isEmpty())
        assertEquals(100, progress.bestScorePercent)
    }

    @Test
    fun overallProgressIsShownAsAClampedPercentage() {
        assertEquals(0, studyProgressPercent(0))
        assertEquals(2, studyProgressPercent(1))
        assertEquals(51, studyProgressPercent(20))
        assertEquals(100, studyProgressPercent(39))
        assertEquals(100, studyProgressPercent(100))
        assertEquals(0, studyProgressPercent(-3))
    }
}
