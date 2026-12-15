package net.wzmn.wrappli.shell

import org.junit.Assert.assertEquals
import org.junit.Test

class ShellInsetsTest {
    private val none = InsetEdges(0, 0, 0, 0)

    @Test fun portraitBarsKeepPageBelowStatusAndAboveNavigation() {
        assertEquals(InsetEdges(0, 28, 0, 24), contentInsets(InsetEdges(0, 28, 0, 24), none, none, false, false))
    }

    @Test fun landscapeCutoutAndSideNavigationKeepControlsReachable() {
        assertEquals(InsetEdges(40, 0, 24, 0), contentInsets(InsetEdges(0, 0, 24, 0), InsetEdges(40, 0, 0, 0), none, false, false))
    }

    @Test fun keyboardReplacesRatherThanAddsToBottomNavigationInset() {
        assertEquals(InsetEdges(0, 28, 0, 300), contentInsets(InsetEdges(0, 28, 0, 24), none, InsetEdges(0, 0, 0, 300), false, false))
    }

    @Test fun immersiveScreenUsesEntireDisplay() {
        assertEquals(none, contentInsets(InsetEdges(0, 28, 0, 24), InsetEdges(40, 0, 0, 0), none, true, false))
    }

    @Test fun immersiveScreenWithNavigationKeepsBottomNavigationClear() {
        assertEquals(InsetEdges(0, 0, 0, 24), contentInsets(InsetEdges(0, 28, 0, 24), none, none, true, true))
    }
}
