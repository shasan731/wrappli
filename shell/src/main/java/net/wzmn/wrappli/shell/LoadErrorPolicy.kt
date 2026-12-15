package net.wzmn.wrappli.shell

private val ignoredLoadErrors = listOf(
    "ERR_ABORTED", "ERR_CERT", "ERR_SSL", "ERR_BAD_SSL", "ERR_UNKNOWN_URL_SCHEME",
    "ERR_BLOCKED_BY", "ERR_CLEARTEXT_NOT_PERMITTED", "ERR_FAILED",
)

/** The native error screen handles these failures; cancelled or delegated loads keep waiting. */
fun shouldEndLoadingForError(description: String?): Boolean =
    ignoredLoadErrors.none { description.orEmpty().contains(it) }
