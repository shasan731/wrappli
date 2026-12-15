package net.wzmn.wrappli.shell

import android.graphics.Rect
import android.os.Build
import android.os.SystemClock
import android.view.KeyEvent
import android.view.MotionEvent
import android.view.View
import android.view.ViewGroup
import android.view.WindowInsets
import android.webkit.WebView
import android.widget.FrameLayout
import android.widget.TextView
import android.widget.Toolbar
import androidx.test.core.app.ActivityScenario
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith

/** Device checks for the native shell. Every page is synthetic, so site/network state cannot affect it. */
@RunWith(AndroidJUnit4::class)
class ShellUiSmokeTest {
    private val instrumentation get() = InstrumentationRegistry.getInstrumentation()

    @Before fun clearSavedChromeChoice() {
        instrumentation.targetContext.getSharedPreferences("wrappli", 0).edit().clear().commit()
    }

    @Test fun pagePaintHistoryAndNativeBack() {
        ActivityScenario.launch(MainActivity::class.java).use { scenario ->
            loadPage(scenario, "https://example.org/one", "<title>First page</title><p>First page</p>")
            await(scenario) { activity ->
                val web = web(activity)
                val cover = MainActivity::class.java.getDeclaredField("firstPaintCover").apply { isAccessible = true }
                    .get(activity) as FrameLayout
                web.progress == 100 && cover.visibility == View.GONE
            }
            scenario.onActivity { activity ->
                val toolbar = find<Toolbar>(activity.window.decorView)
                assertNotNull("new apps show the native app bar", toolbar)
                assertEquals(View.VISIBLE, toolbar!!.visibility)
                val visible = Rect()
                assertTrue(web(activity).getGlobalVisibleRect(visible))
                assertTrue("page has visible height", visible.height() > 100)
                if (Build.VERSION.SDK_INT >= 30) {
                    val insets = activity.window.decorView.rootWindowInsets
                    val bottom = insets?.getInsets(WindowInsets.Type.navigationBars())?.bottom ?: 0
                    assertTrue("page stays above the navigation bar", visible.bottom <= activity.window.decorView.height - bottom + 2)
                }
                web(activity).clearHistory()
            }
            loadPage(scenario, "https://example.org/second", "<title>Second page</title><p>Second page</p>")
            await(scenario) { web(it).title == "Second page" && web(it).canGoBack() }
            instrumentation.sendKeyDownUpSync(KeyEvent.KEYCODE_BACK)
            await(scenario, "page navigation after Back") { activity ->
                !activity.isFinishing && web(activity).copyBackForwardList().currentIndex == 0
            }
        }
    }

    @Test fun savedFloatingChoiceAndExternalOrigin() {
        instrumentation.targetContext.getSharedPreferences("wrappli", 0).edit().putBoolean("headerShown", false).commit()
        ActivityScenario.launch(MainActivity::class.java).use { scenario ->
            loadPage(scenario, "https://example.org/", "<p>Local page</p>")
            scenario.onActivity { activity ->
                assertEquals(View.GONE, find<Toolbar>(activity.window.decorView)!!.visibility)
                val menu = findView(activity.window.decorView) {
                    it.contentDescription == activity.getString(R.string.page_menu) && it.visibility == View.VISIBLE
                }
                assertNotNull("saved floating menu remains reachable", menu)
            }
            loadPage(scenario, "https://accounts.example.net/sign-in", "<title>Sign in</title><p>External site</p>")
            await(scenario) { web(it).progress == 100 }
            // The origin cue is tested in the bar presentation; the floating choice stays intact.
            scenario.onActivity { assertEquals(View.GONE, find<Toolbar>(it.window.decorView)!!.visibility) }
        }
    }

    @Test fun externalOriginAppearsInCompactBar() {
        ActivityScenario.launch(MainActivity::class.java).use { scenario ->
            loadPage(scenario, "https://accounts.example.net/sign-in", "<title>Sign in</title><p>External site</p>")
            await(scenario) { activity ->
                find<Toolbar>(activity.window.decorView)?.subtitle?.contains("accounts.example.net") == true
            }
        }
    }

    @Test fun signInPopupKeepsItsOriginAndBackReturnsToThePage() {
        ActivityScenario.launch(MainActivity::class.java).use { scenario ->
            loadPage(scenario, "https://example.org/", "<a href='https://accounts.example.net/sign-in' target='_blank' style='display:block;height:150px;font-size:30px'>Sign in</a>")
            await(scenario) { web(it).progress == 100 }
            var underlyingUrl: String? = null
            scenario.onActivity { activity ->
                underlyingUrl = web(activity).url
                web(activity).clearHistory()
            }
            tapPage(scenario)
            await(scenario, "sign-in popup open") { popup(it).isOpen }
            scenario.onActivity { activity ->
                val child = popup(activity).webView!!
                child.stopLoading()
                child.loadDataWithBaseURL("https://accounts.example.net/sign-in", "<html><head><title>Account sign in</title></head><body>Form</body></html>", "text/html", "UTF-8", "https://accounts.example.net/sign-in")
            }
            await(scenario, "popup title and origin") { activity ->
                findView(activity.window.decorView) { it is TextView && it.text == "accounts.example.net" && it.isShown } != null &&
                    findView(activity.window.decorView) { it is TextView && it.text == "Account sign in" && it.isShown } != null
            }
            scenario.onActivity { activity ->
                val child = popup(activity).webView!!
                child.clearHistory()
                child.loadDataWithBaseURL("https://accounts.example.net/popup-second", "<html><head><title>Account step 2</title></head><body>More</body></html>", "text/html", "UTF-8", "https://accounts.example.net/popup-second")
            }
            await(scenario, "popup page history") { activity ->
                popup(activity).webView?.title == "Account step 2" && popup(activity).webView?.canGoBack() == true
            }
            instrumentation.sendKeyDownUpSync(KeyEvent.KEYCODE_BACK)
            await(scenario, "popup history after first Back") { activity ->
                popup(activity).isOpen && popup(activity).webView?.copyBackForwardList()?.currentIndex == 0
            }
            instrumentation.sendKeyDownUpSync(KeyEvent.KEYCODE_BACK)
            await(scenario, "underlying page after popup Back") { activity ->
                !popup(activity).isOpen && !activity.isFinishing && web(activity).url == underlyingUrl
            }
        }
    }

    @Test fun firstBackDismissesKeyboardWithoutLeavingThePage() {
        ActivityScenario.launch(MainActivity::class.java).use { scenario ->
            loadPage(scenario, "https://example.org/start", "<title>Start page</title><p>Start page</p>")
            await(scenario) { web(it).progress == 100 }
            scenario.onActivity { web(it).clearHistory() }
            loadPage(scenario, "https://example.org/form-step", "<title>Form step</title><input id='entry' style='display:block;width:90%;height:90px'><div style='position:fixed;bottom:0;height:48px'>Continue</div>")
            await(scenario, "form page history") { activity ->
                web(activity).title == "Form step" && web(activity).canGoBack()
            }
            tapPage(scenario)
            await(scenario, "keyboard visible") { keyboardVisible(it) }
            instrumentation.sendKeyDownUpSync(KeyEvent.KEYCODE_BACK)
            await(scenario, "keyboard dismissed by Back") { activity ->
                !keyboardVisible(activity) && !activity.isFinishing && web(activity).title == "Form step"
            }
            scenario.onActivity { activity ->
                val visible = Rect()
                assertTrue(web(activity).getGlobalVisibleRect(visible))
                assertTrue("page remains visible after keyboard closes", visible.height() > 100)
            }
            instrumentation.sendKeyDownUpSync(KeyEvent.KEYCODE_BACK)
            await(scenario, "form history after second Back") { activity ->
                !activity.isFinishing && web(activity).copyBackForwardList().currentIndex == 0
            }
        }
    }

    private fun loadPage(scenario: ActivityScenario<MainActivity>, url: String, body: String) {
        scenario.onActivity { activity ->
            web(activity).stopLoading()
            web(activity).loadDataWithBaseURL(url, "<!doctype html><html>$body</html>", "text/html", "UTF-8", url)
        }
    }

    private fun popup(activity: MainActivity): PopupHost = MainActivity::class.java.getDeclaredField("popups")
        .apply { isAccessible = true }.get(activity) as PopupHost

    private fun keyboardVisible(activity: MainActivity): Boolean {
        if (Build.VERSION.SDK_INT >= 30) {
            return activity.window.decorView.rootWindowInsets?.isVisible(WindowInsets.Type.ime()) == true
        }
        val frame = Rect()
        activity.window.decorView.getWindowVisibleDisplayFrame(frame)
        return activity.window.decorView.rootView.height - frame.bottom > 200 * activity.resources.displayMetrics.density
    }

    private fun tapPage(scenario: ActivityScenario<MainActivity>) {
        var x = 0f
        var y = 0f
        scenario.onActivity { activity ->
            val location = IntArray(2)
            web(activity).getLocationOnScreen(location)
            x = location[0] + 50f
            y = location[1] + 50f
        }
        val down = SystemClock.uptimeMillis()
        instrumentation.sendPointerSync(MotionEvent.obtain(down, down, MotionEvent.ACTION_DOWN, x, y, 0))
        instrumentation.sendPointerSync(MotionEvent.obtain(down, down + 80, MotionEvent.ACTION_UP, x, y, 0))
        instrumentation.waitForIdleSync()
    }

    private fun await(scenario: ActivityScenario<MainActivity>, label: String = "shell state", condition: (MainActivity) -> Boolean) {
        repeat(100) {
            var ready = false
            scenario.onActivity { ready = condition(it) }
            if (ready) return
            Thread.sleep(100)
        }
        scenario.onActivity { activity ->
            val main = web(activity)
            val child = popup(activity).webView
            throw AssertionError("Timed out waiting for $label; URL=${main.url}, title=${main.title}, history=${main.copyBackForwardList().size}, canGoBack=${main.canGoBack()}, progress=${main.progress}, popup=${popup(activity).isOpen}, popupTitle=${child?.title}, popupHistory=${child?.copyBackForwardList()?.size}, popupCanGoBack=${child?.canGoBack()}, keyboard=${keyboardVisible(activity)}")
        }
    }

    private fun web(activity: MainActivity): WebView = find<WebView>(activity.window.decorView)!!

    private inline fun <reified T : View> find(root: View): T? = findView(root) { it is T } as? T

    private fun findView(root: View, predicate: (View) -> Boolean): View? {
        if (predicate(root)) return root
        if (root is ViewGroup) for (index in 0 until root.childCount) {
            findView(root.getChildAt(index), predicate)?.let { return it }
        }
        return null
    }
}
