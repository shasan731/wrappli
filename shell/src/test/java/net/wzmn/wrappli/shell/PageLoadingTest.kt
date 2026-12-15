package net.wzmn.wrappli.shell

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class PageLoadingTest {
    @Test fun coldStartCoverWaitsForFirstPaint() {
        val state = PageLoading()
        state.onStart()
        assertTrue(state.showCover)
        state.onProgress(25)
        assertFalse(state.showLine)
        state.onDelayElapsed()
        assertTrue(state.showLine)
        assertEquals(25, state.lineProgress)
        state.onPaint()
        assertFalse(state.showCover)
    }

    @Test fun warmNavigationKeepsPreviousContentVisible() {
        val state = PageLoading()
        state.onStart()
        state.onPaint()
        state.onFinish()
        state.onStart()
        assertFalse(state.showCover)
    }

    @Test fun fastLoadNeverFlashesProgressLine() {
        val state = PageLoading()
        state.onStart()
        state.onProgress(100)
        state.onDelayElapsed()
        assertFalse(state.showLine)
    }

    @Test fun redirectDoesNotResetVisibleProgress() {
        val state = PageLoading()
        state.onStart()
        state.onProgress(35)
        state.onDelayElapsed()
        state.onStart()
        assertTrue(state.showLine)
        assertEquals(35, state.lineProgress)
        assertTrue(state.showCover)
    }

    @Test fun errorBeforePaintRemovesLoadingUiAndRetryCanLoad() {
        val state = PageLoading()
        state.onStart()
        state.onDelayElapsed()
        state.onError()
        assertFalse(state.showCover)
        assertFalse(state.showLine)
        state.onFinish()
        state.onStart()
        assertTrue(state.showCover)
    }

    @Test fun finishWithoutPaintRemovesCover() {
        val state = PageLoading()
        state.onStart()
        state.onFinish()
        assertFalse(state.showCover)
        assertFalse(state.showLine)
    }
}
