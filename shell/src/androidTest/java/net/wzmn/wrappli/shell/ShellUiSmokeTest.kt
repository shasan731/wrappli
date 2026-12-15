package net.wzmn.wrappli.shell

import android.graphics.Rect
import android.os.Build
import android.view.KeyEvent
import android.view.View
import android.view.ViewGroup
import android.view.WindowInsets
import android.webkit.WebView
import android.widget.FrameLayout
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
            loadPage(scenario, "https://example.org/one", "<input id='entry'><p>First page</p>")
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
                web(activity).evaluateJavascript("history.pushState({}, '', '/second')", null)
            }
            await(scenario) { web(it).url?.endsWith("/second") == true && web(it).canGoBack() }
            var historyIndex = -1
            scenario.onActivity { historyIndex = web(it).copyBackForwardList().currentIndex }
            instrumentation.sendKeyDownUpSync(KeyEvent.KEYCODE_BACK)
            await(scenario) { activity ->
                val page = web(activity)
                !activity.isFinishing && page.copyBackForwardList().currentIndex < historyIndex && page.canGoForward()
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

    private fun loadPage(scenario: ActivityScenario<MainActivity>, url: String, body: String) {
        scenario.onActivity { activity ->
            web(activity).stopLoading()
            web(activity).loadDataWithBaseURL(url, "<!doctype html><html><body>$body</body></html>", "text/html", "UTF-8", null)
        }
    }

    private fun await(scenario: ActivityScenario<MainActivity>, condition: (MainActivity) -> Boolean) {
        repeat(100) {
            var ready = false
            scenario.onActivity { ready = condition(it) }
            if (ready) return
            Thread.sleep(100)
        }
        scenario.onActivity { activity ->
            throw AssertionError("Timed out waiting for shell state; URL=${web(activity).url}, progress=${web(activity).progress}")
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
