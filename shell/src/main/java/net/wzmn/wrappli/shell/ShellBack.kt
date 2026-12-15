package net.wzmn.wrappli.shell

/** The native surface that should receive the next Back action. */
enum class BackTarget { FULLSCREEN, FIND, POPUP, PAGE, SYSTEM }

fun backTarget(fullscreen: Boolean, find: Boolean, popup: Boolean, pageHistory: Boolean, imeVisible: Boolean): BackTarget = when {
    imeVisible -> BackTarget.SYSTEM
    fullscreen -> BackTarget.FULLSCREEN
    find -> BackTarget.FIND
    popup -> BackTarget.POPUP
    pageHistory -> BackTarget.PAGE
    else -> BackTarget.SYSTEM
}
