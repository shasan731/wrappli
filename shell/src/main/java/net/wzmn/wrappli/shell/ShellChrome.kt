package net.wzmn.wrappli.shell

/** Manager choice, then this app's saved choice, then its creation style. */
fun resolveHeaderVisible(
    configHeader: Boolean?,
    savedHeader: Boolean?,
    menuStyle: String,
    fullScreen: Boolean,
): Boolean = !fullScreen && (configHeader ?: savedHeader ?: (menuStyle == "header"))
