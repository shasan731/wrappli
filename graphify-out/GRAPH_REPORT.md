# Graph Report - native-app-shell  (2026-12-15)

## Corpus Check
- 168 files · ~130,312 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 382 file(s) not represented in the graph (top: .xml 369, .properties 4, (none) 3)
- WARNING: 382 of 573 files seen (67%) have no supported extractor and are missing from this graph entirely. It may look complete while representing only part of the codebase.

## Summary
- 2562 nodes · 6220 edges · 134 communities (56 shown, 78 thin omitted)
- Extraction: 97% EXTRACTED · 3% INFERRED · 0% AMBIGUOUS · INFERRED: 208 edges (avg confidence: 0.86)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `95143f98`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- UserScriptsModel
- ManagerLink
- .onMessage
- AppsWidget.kt
- Readability.js
- manager/MainActivity.kt
- WebView
- ErrorScreen.kt
- .restore
- SiteFetcher.kt
- ManagerController
- Activity
- PushListenerService
- .parseObject
- AdBlockScreen.kt
- AppRecord
- AdFilters
- ManagerController.kt
- PushReceiver.kt
- MainActivity
- ApkEngineTest.kt
- .onCreate
- steps
- .read
- MenuTab
- AppSettingsActivity.kt
- LinkPattern
- net.wzmn.wrappli.yml
- android
- AdBlock.kt
- ConnectionProblems
- android
- SigningKey
- .forHost
- AppUpdates
- OtherAppLinks.kt
- LinkChoices
- WebPushCrypto
- .onCreate
- HeaderBar
- FindInPage.kt
- Icons
- ManagerController.kt
- ShellInsets.kt
- DomainSet
- NotificationsScreen.kt
- OtherApps.kt
- PopupHost.kt
- AlignedZipWriter
- with
- getvalue
- steps
- BaseAdapter
- ShellUiSmokeTest.kt
- WebPush.kt
- steps
- TinyWebSocket.kt
- .remember
- PageLoading
- .onCreate
- MetadataReporter
- WebPush
- SettingsPage
- SiteDataProvider
- .build
- .parse
- .onNewIntent
- MediaWatch.kt
- ManagerBackupAgent.kt
- CopyShellTemplate
- Fullscreen.kt
- SiteMetadata
- ApkEngineTest
- Parser
- LanguageSetting
- AppLock.kt
- HomeScreen.kt
- LinkHandler
- ShellConfig
- .rasterize
- BackgroundRead.kt
- ManagerLink
- intent
- assertequals
- Downloads
- base64
- Native feel for generated Android apps
- OtherAddresses
- Wrappli
- NotificationIcon.kt
- ApkEngine.kt
- Developing Wrappli
- Kind
- README.md
- dp
- Builds
- Releasing Wrappli
- Review Focus
- shouldEndLoadingForError
- Edge
- GitHub release design
- Licensing
- IconTintMode
- AGENTS.md
- run-emulator-tests.sh
- TextUnder
- install-released-apk.sh
- .since
- .show
- DownloadHooks
- .write
- PageMarks

## God Nodes (most connected - your core abstractions)
1. `MainActivity` - 93 edges
2. `ManagerController` - 77 edges
3. `AppRecord` - 46 edges
4. `ShellConfig` - 35 edges
5. `WebPush` - 32 edges
6. `AppStore` - 27 edges
7. `UserScriptsModel` - 24 edges
8. `LinkHandler` - 24 edges
9. `AdFilters` - 23 edges
10. `_grabArticle()` - 23 edges

## Surprising Connections (you probably didn't know these)
- `Ad blocking, reader view, zoom` --references--> `ShellLinkProvider`  [INFERRED]
  docs/DEVELOPMENT.md → manager/src/main/java/net/wzmn/wrappli/manager/ShellLinkProvider.kt
- `Ad blocking, reader view, zoom` --references--> `AdFilters`  [INFERRED]
  docs/DEVELOPMENT.md → webmanifest/src/main/kotlin/net/wzmn/wrappli/webmanifest/AdFilters.kt
- `Ad blocking, reader view, zoom` --references--> `AdBlocker`  [INFERRED]
  docs/DEVELOPMENT.md → shell/src/main/java/net/wzmn/wrappli/shell/AdBlocker.kt
- `Push notifications` --references--> `SitePermissions`  [INFERRED]
  docs/DEVELOPMENT.md → shell/src/main/java/net/wzmn/wrappli/shell/SitePermissions.kt
- `Task 2: Edge-to-edge, bars, and keyboard` --references--> `ShellInsetsTest`  [INFERRED]
  docs/superpowers/plans/2026-12-15-native-app-shell.md → shell/src/test/java/net/wzmn/wrappli/shell/ShellInsetsTest.kt

## Import Cycles
- None detected.

## Communities (134 total, 78 thin omitted)

### Community 1 - "UserScriptsModel"
Cohesion: 0.06
Nodes (20): ScriptOffer, UpdateState, CHECKING, FAILED, LATEST, UPDATED, UserScriptsModel, NotAScript (+12 more)

### Community 4 - "AppsWidget.kt"
Cohesion: 0.05
Nodes (13): AppsWidget, AppsWidgetService, Entry, Factory, OpenAppActivity, AppUsage, Installer, InstallEvent (+5 more)

### Community 5 - "Readability.js"
Cohesion: 0.09
Nodes (54): _clean(), _cleanClasses(), _cleanConditionally(), _cleanHeaders(), _cleanMatchedNodes(), _cleanStyles(), _everyNode(), _fixLazyImages() (+46 more)

### Community 9 - ".restore"
Cohesion: 0.10
Nodes (9): AppOrder, AppSiteData, Cert, Data, Permission, Backups, RestoreResult, KeyConflict (+1 more)

### Community 10 - "SiteFetcher.kt"
Cohesion: 0.05
Nodes (14): FetchedSite, SiteFetcher, NoAnswer, Read, Source, Step, Appearance, Identity (+6 more)

### Community 11 - "ManagerController"
Cohesion: 0.11
Nodes (3): EditState, ManagerController, SettingVersions

### Community 12 - "Activity"
Cohesion: 0.17
Nodes (3): AppLock, ActivityLifecycleCallbacks, AuthenticationCallback

### Community 16 - "AdBlockScreen.kt"
Cohesion: 0.08
Nodes (10): AdBlockNav, AdBlockScreen(), ago(), ListChoice(), packLabel(), Preset, AGGRESSIVE, EXTREME (+2 more)

### Community 17 - "AppRecord"
Cohesion: 0.17
Nodes (5): AppRecord, backgroundShows(), siteChanges(), SiteSnapshot, ShellLinkProvider

### Community 18 - "AdFilters"
Cohesion: 0.13
Nodes (6): AdFilters, Address, Hide, NetRule, PageException, AdFiltersTest

### Community 19 - "ManagerController.kt"
Cohesion: 0.15
Nodes (3): SharedLinkDialog(), Shared, SharedLink

### Community 20 - "PushReceiver.kt"
Cohesion: 0.13
Nodes (8): Push notifications, PushDistributorLegacyReceiver, PushDistributorReceiver, PushDelivery, WebChromeClient, WebViewClient, PushReceiver, ServiceWorkerClient

### Community 24 - "steps"
Cohesion: 0.06
Nodes (39): GH_TOKEN, TAG, tag, env, runs-on, steps, strategy, jobs (+31 more)

### Community 25 - ".read"
Cohesion: 0.27
Nodes (5): BackupFile, Contents, NotABackup, WrongPassword, BackupFileTest

### Community 27 - "AppSettingsActivity.kt"
Cohesion: 0.10
Nodes (3): AppSettingsActivity, PushBootReceiver, UpdateActivity

### Community 28 - "LinkPattern"
Cohesion: 0.10
Nodes (5): AppLauncher, ScrollWatch, WebMessageCallback, LinkPattern, LinkPatternTest

### Community 29 - "net.wzmn.wrappli.yml"
Cohesion: 0.12
Nodes (15): AuthorName, AuthorWebSite, AutoName, AutoUpdateMode, Binaries, Categories, Changelog, CurrentVersion (+7 more)

### Community 32 - "AdBlock.kt"
Cohesion: 0.08
Nodes (18): catalogFile(), dir(), domainsFile(), Entry, filtersFile(), isOn(), load(), prefs() (+10 more)

### Community 33 - "ConnectionProblems"
Cohesion: 0.08
Nodes (10): ConnectionProblems, Trusted, LocalNetwork, SitePermissions, Kind, CAMERA, LOCATION, MICROPHONE (+2 more)

### Community 39 - "OtherAppLinks.kt"
Cohesion: 0.15
Nodes (6): Choice, choices(), mode(), prefs(), set(), setMode()

### Community 40 - "LinkChoices"
Cohesion: 0.19
Nodes (6): LinkApproval, State, NOT_IN_APP, OFF, ON, LinkChoices

### Community 41 - "WebPushCrypto"
Cohesion: 0.24
Nodes (3): WebPushCrypto, Keys, WebPushCryptoTest

### Community 42 - ".onCreate"
Cohesion: 0.15
Nodes (4): Ad blocking, reader view, zoom, Reader, ReaderActivity, WebViewClient

### Community 43 - "HeaderBar"
Cohesion: 0.13
Nodes (5): HeaderBar, Toggle, PageMenu, Item, Quick

### Community 46 - "ManagerController.kt"
Cohesion: 0.16
Nodes (5): ColorField(), DraftScreen(), Draft, UrlInput, CssColor

### Community 47 - "ShellInsets.kt"
Cohesion: 0.08
Nodes (23): Completion check, File map, Global Constraints, Native App Shell Implementation Plan, Review Focus, Task 1: Back behavior and shell CI, Task 2: Edge-to-edge, bars, and keyboard, Task 4: Compact chrome, transitions, and regression pass (+15 more)

### Community 48 - "DomainSet"
Cohesion: 0.15
Nodes (3): DomainSet, Builder, DomainSetTest

### Community 49 - "NotificationsScreen.kt"
Cohesion: 0.15
Nodes (7): ago(), AppPush, Choice(), Decision, NotificationsScreen(), SiteRow, statusLine()

### Community 53 - "with"
Cohesion: 0.06
Nodes (37): runs-on, steps, needs, runs-on, steps, strategy, jobs, build (+29 more)

### Community 55 - "steps"
Cohesion: 0.06
Nodes (31): concurrency, cancel-in-progress, group, GH_TOKEN, WRAPPLI_KEYSTORE_PASSWORD, jobs, publish, name (+23 more)

### Community 59 - "steps"
Cohesion: 0.09
Nodes (22): concurrency, cancel-in-progress, group, if, runs-on, steps, WRAPPLI_KEYSTORE_PASSWORD, jobs (+14 more)

### Community 61 - ".remember"
Cohesion: 0.20
Nodes (14): ActionCard(), AppCard(), AppIcon(), AppMenu(), AppTile(), HomeScreen(), livePushApps(), NotificationsCard() (+6 more)

### Community 63 - "PageLoading"
Cohesion: 0.35
Nodes (3): Task 3: First paint, progress, and error loading, PageLoading, PageLoadingTest

### Community 64 - ".onCreate"
Cohesion: 0.20
Nodes (4): PushSetupActivity, Step, ASK, BATTERY_REFUSED

### Community 67 - "SettingsPage"
Cohesion: 0.15
Nodes (12): SettingsPage, ADVANCED, BEHAVIOR, DETAILS, ICON, LOOK, MAIN, MEDIA (+4 more)

### Community 68 - "SiteDataProvider"
Cohesion: 0.11
Nodes (3): SiteDataProvider, TextAndZoom, OnSeekBarChangeListener

### Community 70 - ".parse"
Cohesion: 0.06
Nodes (19): SiteActions, HtmlPageReader, IconRef, IconSource, APPLE_TOUCH, FAVICON, LINK, MANIFEST (+11 more)

### Community 72 - "MediaWatch.kt"
Cohesion: 0.19
Nodes (3): MediaWatch, WebMessageCallback, State

### Community 76 - "SiteMetadata"
Cohesion: 0.27
Nodes (3): SiteReports, Report, SiteMetadata

### Community 77 - "ApkEngineTest"
Cohesion: 0.25
Nodes (3): LauncherIcon, ShellSpec, ApkEngineTest

### Community 78 - "Parser"
Cohesion: 0.21
Nodes (3): Parser, JsonException, JsonTest

### Community 82 - "LinkHandler"
Cohesion: 0.09
Nodes (10): Field, IconCutout, IconShape, MenuStyle, PullAction, AppSettingsState, AppRecordJsonTest, AppLinks (+2 more)

### Community 87 - "BackgroundRead.kt"
Cohesion: 0.24
Nodes (3): BackgroundRead, WebViewClient, ReadSiteReceiver

### Community 90 - "assertequals"
Cohesion: 0.06
Nodes (9): SettingVersionsTest, resolveHeaderVisible(), ShellChromeTest, HostPatterns, CssColorTest, HostPatternsTest, IconRasterScriptTest, ManifestActionsTest (+1 more)

### Community 92 - "base64"
Cohesion: 0.22
Nodes (5): IconRasterScript, Result, Failed, Pending, Png

### Community 95 - "Native feel for generated Android apps"
Cohesion: 0.14
Nodes (13): Approaches, Goals and boundaries, Implementation areas, Insets, bars, and keyboard, Intent, Loading and errors, Native feel for generated Android apps, Navigation and Back (+5 more)

### Community 104 - "Wrappli"
Cohesion: 0.20
Nodes (10): Features, For developers, Install, License, Screenshots, The APK is built from this code, The signing key: back it up, What these apps are not (+2 more)

### Community 107 - "Developing Wrappli"
Cohesion: 0.22
Nodes (9): Build, Conventions, Developing Wrappli, How an app is made, Manager and apps talking, Modules, Tests, The idea (+1 more)

### Community 108 - "Kind"
Cohesion: 0.20
Nodes (10): Kind, HTTP_404, HTTP_4XX, HTTP_5XX, HTTP_DENIED, NOT_FOUND, OFFLINE, OTHER (+2 more)

### Community 109 - "README.md"
Cohesion: 0.36
Nodes (3): Before your first pull request: the contributor agreement, Contributing, Practical notes

### Community 111 - "Builds"
Cohesion: 0.25
Nodes (8): Builds, commit, gradle, prebuild, subdir, sudo, versionCode, versionName

### Community 114 - "Releasing Wrappli"
Cohesion: 0.29
Nodes (7): Accrescent, Every release, F-Droid, Obtainium, One-time GitHub setup, Releasing Wrappli, Why the signature matters more than usual

### Community 115 - "Review Focus"
Cohesion: 0.29
Nodes (6): GitHub Release Implementation Plan, Global Constraints, Review Focus, Task 1: Bootstrap the signing key, Task 2: Build and publish from Actions, Task 3: User instructions and final verification

### Community 117 - "Edge"
Cohesion: 0.40
Nodes (5): Edge, BOTTOM, LEFT, RIGHT, TOP

### Community 118 - "GitHub release design"
Cohesion: 0.40
Nodes (4): GitHub release design, One-time setup, Releases, Risks and recovery

### Community 119 - "Licensing"
Cohesion: 0.40
Nodes (5): 1. GNU GPL v3.0 or later — free, 2. Commercial license — on request, Licensing, Third-party code, Why both

## Knowledge Gaps
- **58 isolated node(s):** `Failed`, `Pending`, `HTTP_404`, `HTTP_4XX`, `HTTP_5XX` (+53 more)
  These have ≤1 connection - possible missing edges or undocumented components. (Counts symbols only; 502 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **78 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `MainActivity` connect `MainActivity` to `WebView`, `ErrorScreen.kt`, `MenuTab`, `LinkPattern`, `android`, `AdBlock.kt`, `ConnectionProblems`, `android`, `AppUpdates`, `HeaderBar`, `FindInPage.kt`, `OtherApps.kt`, `PopupHost.kt`, `shell/MainActivity.kt`, `PageLoading`, `MetadataReporter`, `.parse`, `.onNewIntent`, `MediaWatch.kt`, `Fullscreen.kt`, `LanguageSetting`, `ShellConfig`, `ManagerLink`, `Downloads`, `Native feel for generated Android apps`, `OtherAddresses`, `.onBackPressed`, `.onRequestPermissionsResult`?**
  _High betweenness centrality (0.152) - this node is a cross-community bridge._
- **Are the 5 inferred relationships involving `MainActivity` (e.g. with `ConnectionProblems` and `Downloads`) actually correct?**
  _`MainActivity` has 5 INFERRED edges - model-reasoned connections that need verification._
- **What connects `Failed`, `Pending`, `HTTP_404` to the rest of the system?**
  _58 weakly-connected nodes found - possible documentation gaps or missing edges._
- **Should `UserScriptsModel` be split into smaller, more focused modules?**
  _Cohesion score 0.05871725383920506 - nodes in this community are weakly interconnected._
- **Why does `LinkHandler` connect `LinkHandler` to `.build`, `manager/MainActivity.kt`, `MetadataReporter.kt`, `.parse`, `SiteMetadata`, `AppRecord`, `ManagerController.kt`, `ShellConfig`, `assertequals`, `LinkPattern`, `shell/MainActivity.kt`?**
  _High betweenness centrality (0.079) - this node is a cross-community bridge._
- **Are the 3 inferred relationships involving `ManagerController` (e.g. with `.onCreate()` and `UserScriptsModel`) actually correct?**
  _`ManagerController` has 3 INFERRED edges - model-reasoned connections that need verification._
- **Should `AppsWidget.kt` be split into smaller, more focused modules?**
  _Cohesion score 0.05427547363031234 - nodes in this community are weakly interconnected._