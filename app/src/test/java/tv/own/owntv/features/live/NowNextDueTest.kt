package tv.own.owntv.features.live

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import tv.own.owntv.core.live.EpgNowNext
import tv.own.owntv.core.parser.XtEpgEntry

class NowNextDueTest {

    private val minute = 60_000L
    private val show = XtEpgEntry("News", null, startMs = 0, stopMs = 30 * minute)
    private val later = XtEpgEntry("Film", null, startMs = 40 * minute, stopMs = 90 * minute)

    @Test
    fun `a programme on air is not read again until it ends`() {
        assertFalse(nowNextDue(EpgNowNext(show, later), hadGuide = true, nowMs = 29 * minute))
        assertTrue(nowNextDue(EpgNowNext(show, later), hadGuide = true, nowMs = 30 * minute))
    }

    @Test
    fun `in a guide gap the answer is read again when the next programme starts`() {
        assertFalse(nowNextDue(EpgNowNext(null, later), hadGuide = true, nowMs = 39 * minute))
        assertTrue(nowNextDue(EpgNowNext(null, later), hadGuide = true, nowMs = 40 * minute))
    }

    @Test
    fun `a channel that never had a guide is left alone`() {
        assertFalse(nowNextDue(null, hadGuide = false, nowMs = minute))
        assertFalse(nowNextDue(EpgNowNext(null, null), hadGuide = false, nowMs = minute))
    }

    @Test
    fun `an empty answer after a guide is read again`() {
        assertTrue(nowNextDue(null, hadGuide = true, nowMs = minute))
        assertTrue(nowNextDue(EpgNowNext(null, null), hadGuide = true, nowMs = minute))
    }
}
