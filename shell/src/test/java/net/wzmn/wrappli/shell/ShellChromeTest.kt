package net.wzmn.wrappli.shell

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ShellChromeTest {
    @Test fun explicitManagerChoiceOverridesSavedChoice() {
        assertFalse(resolveHeaderVisible(false, true, "header", false))
        assertTrue(resolveHeaderVisible(true, false, "tabBottom", false))
    }

    @Test fun savedFloatingChoiceSurvivesNewDefault() {
        assertFalse(resolveHeaderVisible(null, false, "header", false))
    }

    @Test fun newAppUsesCompactHeader() {
        assertTrue(resolveHeaderVisible(null, null, "header", false))
    }

    @Test fun olderFloatingStyleStillUsesFloatingMenu() {
        assertFalse(resolveHeaderVisible(null, null, "tabBottom", false))
    }

    @Test fun fullscreenKeepsItsFloatingMenu() {
        assertFalse(resolveHeaderVisible(true, true, "header", true))
    }
}
