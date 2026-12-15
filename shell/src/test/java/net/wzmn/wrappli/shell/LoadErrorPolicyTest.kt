package net.wzmn.wrappli.shell

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class LoadErrorPolicyTest {
    @Test fun navigationCancellationKeepsThePageCovered() {
        assertFalse(shouldEndLoadingForError("net::ERR_ABORTED"))
        assertFalse(shouldEndLoadingForError("net::ERR_CERT_AUTHORITY_INVALID"))
        assertFalse(shouldEndLoadingForError("net::ERR_BLOCKED_BY_CLIENT"))
    }

    @Test fun realMainFrameFailureCanShowNativeErrorScreen() {
        assertTrue(shouldEndLoadingForError("net::ERR_NAME_NOT_RESOLVED"))
        assertTrue(shouldEndLoadingForError("net::ERR_TIMED_OUT"))
    }
}
