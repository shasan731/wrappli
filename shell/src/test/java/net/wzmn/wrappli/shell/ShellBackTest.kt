package net.wzmn.wrappli.shell

import org.junit.Assert.assertEquals
import org.junit.Test

class ShellBackTest {
    @Test fun fullscreenLeavesBeforeAnyPageOrPopup() {
        assertEquals(BackTarget.FULLSCREEN, backTarget(true, true, true, true, false))
    }

    @Test fun findClosesBeforePopupOrPageHistory() {
        assertEquals(BackTarget.FIND, backTarget(false, true, true, true, false))
    }

    @Test fun popupConsumesBackBeforeMainPageHistory() {
        assertEquals(BackTarget.POPUP, backTarget(false, false, true, true, false))
    }

    @Test fun pageHistoryConsumesBackWithoutOverlay() {
        assertEquals(BackTarget.PAGE, backTarget(false, false, false, true, false))
    }

    @Test fun emptyScreenLeavesBackToAndroid() {
        assertEquals(BackTarget.SYSTEM, backTarget(false, false, false, false, false))
    }

    @Test fun keyboardDismissesWithoutNavigatingHistory() {
        assertEquals(BackTarget.SYSTEM, backTarget(false, false, false, true, true))
    }
}
