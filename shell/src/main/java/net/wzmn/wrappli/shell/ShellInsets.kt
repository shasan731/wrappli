package net.wzmn.wrappli.shell

import android.graphics.Color
import android.graphics.Insets
import android.os.Build
import android.view.View
import android.view.Window
import android.view.WindowInsets

data class InsetEdges(val left: Int, val top: Int, val right: Int, val bottom: Int)

/** Space reserved for native controls; an inset used here is zeroed before reaching WebView. */
fun contentInsets(bars: InsetEdges, cutout: InsetEdges, ime: InsetEdges, fullScreen: Boolean, keepNavigationBar: Boolean): InsetEdges {
    if (fullScreen) return InsetEdges(
        if (keepNavigationBar) bars.left else 0,
        0,
        if (keepNavigationBar) bars.right else 0,
        maxOf(if (keepNavigationBar) bars.bottom else 0, ime.bottom),
    )
    return InsetEdges(
        maxOf(bars.left, cutout.left, ime.left),
        maxOf(bars.top, cutout.top),
        maxOf(bars.right, cutout.right, ime.right),
        maxOf(bars.bottom, cutout.bottom, ime.bottom),
    )
}

/** Edge-to-edge window with one native inset owner and continuing inset updates for WebView. */
@Suppress("DEPRECATION")
fun applyShellInsets(root: View, window: Window, fullScreen: Boolean, keepNavigationBar: Boolean, surfaceColor: Int, onImeVisible: (Boolean) -> Unit) {
    window.statusBarColor = Color.TRANSPARENT
    window.navigationBarColor = Color.TRANSPARENT
    window.isNavigationBarContrastEnforced = true
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) window.setDecorFitsSystemWindows(false)
    val light = isLightSurface(surfaceColor)
    val iconMask = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R)
        android.view.WindowInsetsController.APPEARANCE_LIGHT_STATUS_BARS or android.view.WindowInsetsController.APPEARANCE_LIGHT_NAVIGATION_BARS else 0
    var wasImeVisible: Boolean? = null
    root.setOnApplyWindowInsetsListener { v, insets ->
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            window.insetsController?.setSystemBarsAppearance(if (light) iconMask else 0, iconMask)
            val bars = insets.getInsets(WindowInsets.Type.systemBars()).toEdges()
            val cutout = insets.getInsets(WindowInsets.Type.displayCutout()).toEdges()
            val ime = insets.getInsets(WindowInsets.Type.ime()).toEdges()
            val visible = insets.isVisible(WindowInsets.Type.ime()) && ime.bottom > 0
            val space = contentInsets(bars, cutout, ime, fullScreen, keepNavigationBar)
            v.setPadding(space.left, space.top, space.right, space.bottom)
            if (wasImeVisible != visible) { wasImeVisible = visible; onImeVisible(visible) }
            WindowInsets.Builder(insets)
                .setInsets(WindowInsets.Type.systemBars() or WindowInsets.Type.displayCutout() or WindowInsets.Type.ime(), Insets.NONE)
                .build()
        } else {
            val flags = View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR or View.SYSTEM_UI_FLAG_LIGHT_NAVIGATION_BAR
            window.decorView.systemUiVisibility = if (light) window.decorView.systemUiVisibility or flags else window.decorView.systemUiVisibility and flags.inv()
            val bars = InsetEdges(insets.systemWindowInsetLeft, insets.systemWindowInsetTop, insets.systemWindowInsetRight, insets.stableInsetBottom)
            val ime = InsetEdges(0, 0, 0, (insets.systemWindowInsetBottom - insets.stableInsetBottom).coerceAtLeast(0))
            val visible = ime.bottom > (80 * v.resources.displayMetrics.density).toInt()
            val space = contentInsets(bars, InsetEdges(0, 0, 0, 0), if (visible) InsetEdges(0, 0, 0, insets.systemWindowInsetBottom) else InsetEdges(0, 0, 0, 0), fullScreen, keepNavigationBar)
            v.setPadding(space.left, space.top, space.right, space.bottom)
            if (wasImeVisible != visible) { wasImeVisible = visible; onImeVisible(visible) }
            insets.consumeSystemWindowInsets()
        }
    }
    root.requestApplyInsets()
}

private fun Insets.toEdges() = InsetEdges(left, top, right, bottom)

private fun isLightSurface(color: Int): Boolean {
    val r = (color shr 16) and 0xff
    val g = (color shr 8) and 0xff
    val b = color and 0xff
    return 0.299 * r + 0.587 * g + 0.114 * b > 160
}
