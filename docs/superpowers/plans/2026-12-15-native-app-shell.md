# Native App Shell Implementation Plan

> **For agentic workers:** REQUIRED SUB-SKILL: Use superpowers:subagent-driven-development (recommended) or superpowers:executing-plans to implement this plan task-by-task. Steps use checkbox (`- [ ]`) syntax for tracking.

**Goal:** Make every newly generated Wrappli app feel like a polished Android app through consistent native navigation, insets, keyboard, loading, and chrome while preserving existing site behavior.

**Architecture:** Improve the common `shell` template so every generated APK inherits the behavior. Keep website routing in WebView and preserve the existing per-app settings. Extract only small, testable state decisions from `MainActivity`; keep Android view code in focused shell helpers.

**Tech Stack:** Kotlin, Android Views/WebView (min SDK 29, target SDK 36), Gradle, JUnit 4, GitHub Actions.

**Spec:** `docs/superpowers/specs/2026-12-15-native-app-shell-design.md`

## Global Constraints

- New apps default to a compact app bar; existing generated apps retain their saved header or floating-menu choice.
- No persistent address field, back/reload buttons, or browser toolbar; retain external-site origin and sign-in popup identity.
- Preserve full-screen modes, site navigation, authentication popups, ad blocking, permissions, file upload, downloads, custom schemes, and WebView state.
- Do not inject layout-changing JavaScript into websites or migrate the shell configuration format.
- Builds and checks run in GitHub Actions. Release signing and publication from `shasan731/wrappli` are a separate plan; do not change the released signing flow here.
- After changing source, run `graphify update .` per `AGENTS.md` and commit the updated graph if tracked.

## Review Focus

1. A cross-site sign-in popup with history should go back within the popup, then close, without changing the main page; Task 1 pins the Back priority.
2. Back with the software keyboard open should dismiss the keyboard once without also navigating the page; Task 1 pins the decision and Task 2 verifies the integration.
3. A fast redirect followed by a main-frame error should leave no stuck loading cover or line; Task 3 pins terminal states.
4. Three-button navigation, landscape cutouts, and an IME transition should keep native targets reachable and avoid double/ghost WebView padding; Task 2 verifies the inset policy.
5. A saved floating-menu or full-screen setting should survive the new compact default; Task 4 pins default-versus-saved selection.

---

## File map

- `shell/src/main/java/net/wzmn/wrappli/shell/MainActivity.kt`: wire navigation, insets, loading, chrome, and transitions into the existing Activity.
- `shell/src/main/java/net/wzmn/wrappli/shell/ShellBack.kt` (new): pure Back target selection for both pre-13 and Android 13+ dispatch.
- `shell/src/main/java/net/wzmn/wrappli/shell/ShellInsets.kt` (new): native root/window inset and system bar policy, including IME state callback.
- `shell/src/main/java/net/wzmn/wrappli/shell/PageLoading.kt` (new): page load state and delayed progress/first-paint decisions.
- `shell/src/main/java/net/wzmn/wrappli/shell/ShellChrome.kt` (new): pure selection of new-app versus saved header mode.
- `shell/src/main/java/net/wzmn/wrappli/shell/HeaderBar.kt`, `MenuTab.kt`, `PopupHost.kt`: compact title, keyboard-safe menu, shared loading visual and animation behavior.
- `shell/src/main/res/values/themes.xml`, `shell/src/main/AndroidManifest.xml`: window and soft-input configuration.
- `shell/src/main/res/anim/shell_window_enter.xml`, `shell_window_exit.xml` (new): short same-site window transitions.
- `shell/src/test/java/net/wzmn/wrappli/shell/{ShellBackTest,ShellInsetsTest,PageLoadingTest,ShellChromeTest}.kt` (new): decisions without an Android UI runtime.
- `shell/src/androidTest/java/net/wzmn/wrappli/shell/ShellUiSmokeTest.kt` (new): real WebView, IME, insets, and overlays on GitHub emulators with synthetic HTML.
- `shell/build.gradle.kts`, `gradle/libs.versions.toml`, `.github/workflows/check.yml` (new): JUnit, instrumentation dependencies, and Actions checks.

### Task 1: Back behavior and shell CI

**Files:** Create `ShellBack.kt`, `ShellBackTest.kt`, `.github/workflows/check.yml`; modify `MainActivity.kt`, `shell/build.gradle.kts`.

**Interfaces:**
- Produces `enum class BackTarget { FULLSCREEN, FIND, POPUP, PAGE, SYSTEM }` and `fun backTarget(fullscreen: Boolean, find: Boolean, popup: Boolean, pageHistory: Boolean, imeVisible: Boolean): BackTarget` in `ShellBack.kt`.
- `SYSTEM` means the Activity must not register an app Back callback; when IME is visible, the system gets Back first.

- [ ] **Step 1: Add failing JUnit tests** in `ShellBackTest.kt` for all priorities: fullscreen over popup/history; find over popup/history; popup over main history; page history; empty state `SYSTEM`; keyboard plus page history `SYSTEM`.
- [ ] **Step 2: Add `testImplementation(libs.junit)` and `.github/workflows/check.yml`**, triggered on branch push, pull request, and manual dispatch. Use `docker/builder.Containerfile`; run `./gradlew --console=plain --no-daemon :shell:testDebugUnitTest :shell:assembleRelease :manager:assembleRelease`. Upload Gradle test reports on failure. Push the test-only commit to the task branch and confirm Actions fails on the missing `backTarget` interface.
- [ ] **Step 3: Implement `backTarget(...)` and use it** from `updateBackCallback`, `goBack`, and pre-13 `onBackPressed`. Track IME visibility from Task 2's callback when available; until then use `false`. Keep popup and full-screen behavior intact; let Android handle task exit and predictive Back when target is `SYSTEM`.
- [ ] **Step 4: Commit and push the navigation implementation**, then confirm Actions is green for `:shell:testDebugUnitTest`, `:shell:assembleRelease`, and `:manager:assembleRelease`.

### Task 2: Edge-to-edge, bars, and keyboard

**Files:** Create `ShellInsets.kt`, `ShellInsetsTest.kt`; modify `MainActivity.kt`, `MenuTab.kt`, `shell/src/main/res/values/themes.xml`, `shell/src/main/AndroidManifest.xml`.

**Interfaces:**
- Produces `data class InsetEdges(val left: Int, val top: Int, val right: Int, val bottom: Int)` and `fun contentInsets(bars: InsetEdges, cutout: InsetEdges, ime: InsetEdges, fullScreen: Boolean, keepNavigationBar: Boolean): InsetEdges` for testable geometry.
- Produces `fun applyShellInsets(root: View, window: Window, fullScreen: Boolean, keepNavigationBar: Boolean, surfaceColor: Int, onImeVisible: (Boolean) -> Unit)`; called by `MainActivity`. The helper returns zeroed handled inset types to children on API 30+, and follows the same geometry with legacy insets on API 29.
- `MenuTab.setImeVisible(Boolean)` temporarily moves a bottom edge tab to a safe upper edge while the IME is shown, without overwriting the saved edge/position.

- [ ] **Step 1: Add failing `ShellInsetsTest` cases** for portrait bottom nav, landscape side nav/cutout, IME taller than nav (bottom uses the larger inset, not their sum), full screen without nav, and full screen that keeps nav.
- [ ] **Step 2: Push the failing tests and inspect Actions**, confirming only the intended missing interface failure.
- [ ] **Step 3: Implement the inset policy and window setup.** Keep an app-colored status-bar backdrop and legible icons, use theme fallback if no site color, avoid double padding, and pass updated zeroed insets through to WebView rather than `WindowInsets.CONSUMED`. Set resize behavior for IME, observe visibility, update Back registration, and reposition the floating menu. Keep full-screen video and user full-screen exceptions. Do not alter site HTML/CSS/JS.
- [ ] **Step 4: Commit and push the inset implementation**, then confirm unit/build Actions is green. The emulator integration checks are in Task 5.

### Task 3: First paint, progress, and error loading

**Files:** Create `PageLoading.kt`, `PageLoadingTest.kt`; modify `MainActivity.kt`, `PopupHost.kt`.

**Interfaces:**
- `PageLoading` exposes `onStart()`, `onProgress(Int)`, `onPaint()`, `onFinish()`, `onError()`, and read-only `showCover`, `showLine`, `lineProgress`; it starts with a cover only for an unpainted cold screen. `onFinish` is a fallback when no paint callback arrives.
- The Activity delays showing the thin progress line by 150 ms and cancels the pending show on finish/error; a visible line completes/fades out rather than disappearing at 99%.

- [ ] **Step 1: Add failing tests** for cold start through first paint, warm navigation retaining content, 0→100 fast load (no line), redirect/start repeated while loading (no new cover), error before paint (no stuck cover/line), and finish without paint.
- [ ] **Step 2: Push the failing tests and inspect Actions** for the intended failure.
- [ ] **Step 3: Implement state and views.** Add a theme-matched first-paint cover with a small native progress cue on the main page; drive it from WebView callbacks and fade it once. Reuse the same progress timing/color policy for popups while preserving their existing sign-in routing and spinner. Leave `ErrorScreen` as the error UI.
- [ ] **Step 4: Commit and push the loading implementation**, then confirm unit/build Actions is green. The emulator integration checks are in Task 5.

### Task 4: Compact chrome, transitions, and regression pass

**Files:** Create `ShellChrome.kt`, `ShellChromeTest.kt`, `shell_window_enter.xml`, `shell_window_exit.xml`; modify `HeaderBar.kt`, `MenuTab.kt`, `PopupHost.kt`, `MainActivity.kt`, `shell/src/main/res/values/themes.xml`.

**Interfaces:** Produce `fun resolveHeaderVisible(configHeader: Boolean?, savedHeader: Boolean?, menuStyle: String, fullScreen: Boolean): Boolean` in `ShellChrome.kt`, preserving precedence (`config.headerShown`, per-app preference, then `menuStyle`) and full-screen override. Header height becomes 56 dp, with app name, contextual subtitle, and one 48 dp overflow target. External-site origin remains visible; popup title/host remains visible.

- [ ] **Step 1: Add a regression test** for explicit `headerShown=false`, saved floating choice, and new-app default header when `menuStyle=header`; push and confirm it fails before extracting the selection function.
- [ ] **Step 2: Implement compact chrome and transitions.** Keep menu actions and accessibility labels, make the header 56 dp, preserve out-of-scope address visibility, use a short native transition for same-site window open/close and the existing popup slide, cancel obsolete animations, and skip custom animation when Android animator duration is disabled. Do not resize the WebView while scrolling.
- [ ] **Step 3: Commit and push**, then confirm unit/build Actions is green.

### Task 5: GitHub emulator regression checks

**Files:** Create `ShellUiSmokeTest.kt`; modify `shell/build.gradle.kts`, `gradle/libs.versions.toml`, `.github/workflows/check.yml`.

**Interfaces:** Instrumented tests launch `MainActivity` with the template's `wrapp.json`, find its WebView, and load synthetic HTML through `loadDataWithBaseURL` so network/site availability cannot make assertions flaky. Use AndroidX Test Core 1.7.0, Runner 1.7.0, and JUnit extension 1.3.0 from the version catalog; set `androidx.test.runner.AndroidJUnitRunner`.

- [ ] **Step 1: Add instrumentation tests** for: page history and Back; a focused input whose keyboard opens and first Back dismisses it; fixed bottom control visible after IME hide; first-paint cover gone after synthetic page paint; popup close returns to underlying page; header/floating toggle and external-site address. Assert view bounds against the window's visible insets and capture screenshots for failed cases.
- [ ] **Step 2: Add an emulator job to `check.yml`**, with `actions/setup-java@v4` JDK 21, SDK platform 37.1/build-tools 36.0.0, KVM enabled, and `reactivecircus/android-emulator-runner@v2` matrix for API 29 and 35. Run `./gradlew --console=plain --no-daemon :shell:connectedDebugAndroidTest`; upload instrumentation reports and screenshots on failure. Commit and push; inspect Actions and fix real failures.
- [ ] **Step 3: Inspect the Actions artifacts** for gesture and three-button navigation, portrait and landscape, light and dark site colors, form/file picker, popup sign-in, same-site new window, full-screen video, offline page, and each display choice. Record a concise matrix in the PR and clearly mark any case not automated or observed.
- [ ] **Step 4: Run `graphify update .`, commit source and tracked graph changes**, and request a whole-branch code review. Resolve concrete review issues and confirm all Actions checks remain green before merging.

## Completion check

The PR should contain the design and plan, shell changes, tests, and GitHub Actions results. It should explain visible behavior, preserved settings and site features, emulator findings, and any remaining limitations. Do not publish an APK from a local machine; release automation for the fork follows its separate plan.
