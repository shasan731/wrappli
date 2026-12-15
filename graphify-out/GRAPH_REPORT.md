# Graph Report - native-app-shell  (2026-12-15)

## Corpus Check
- 168 files · ~130,386 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 382 file(s) not represented in the graph (top: .xml 369, .properties 4, (none) 3)
- WARNING: 382 of 573 files seen (67%) have no supported extractor and are missing from this graph entirely. It may look complete while representing only part of the codebase.

## Summary
- 2570 nodes · 6228 edges · 129 communities (60 shown, 69 thin omitted)
- Extraction: 97% EXTRACTED · 3% INFERRED · 0% AMBIGUOUS · INFERRED: 208 edges (avg confidence: 0.86)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `86a53080`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- SiteActions
- UserScriptsModel
- PushReceiver.kt
- .onMessage
- AppsWidget.kt
- Readability.js
- manager/MainActivity.kt
- PopupHost.kt
- ErrorScreen.kt
- .restore
- LanguageSetting
- ManagerController
- Activity
- ConfirmIdentity.kt
- .get
- AdBlockScreen.kt
- AppRecord
- AdFilters
- ManagerController.kt
- Kind
- MainActivity
- ApkEngine.kt
- NotificationsScreen.kt
- steps
- TinyWebSocket
- MenuTab
- AppSettingsActivity.kt
- LinkPattern
- net.wzmn.wrappli.yml
- android
- AppLock.kt
- AdBlock.kt
- ConnectionProblems
- AppStore
- SigningKey
- assertequals
- .onNewIntent
- OtherAppLinks.kt
- LinkChoices
- SiteFetcher.kt
- .onCreate
- HeaderBar
- android
- Icons
- ManagerController.kt
- ShellInsets.kt
- ApkEngineTest.kt
- .onCreate
- OtherApps.kt
- FindInPage.kt
- AlignedZipWriter
- with
- PageLoading
- steps
- BaseAdapter
- ShellUiSmokeTest.kt
- WebPush.kt
- steps
- Icons.kt
- .remember
- ShellWebView
- WebPush
- .read
- ManagerLink
- WebPushCrypto
- SettingsPage
- Test
- .build
- MetadataReporter.kt
- MozillaPush.kt
- MediaWatch.kt
- ManagerBackupAgent.kt
- CopyShellTemplate
- SitePermissions
- ShellConfig
- ApkEngineTest
- .parse
- AppLanguage.kt
- AppUpdates
- .resolve
- .parse
- NotificationsScreen
- .read
- BackgroundRead.kt
- DomainSet
- AppRecord
- LinkHandler
- PageMarks
- WebPageReader.kt
- .write
- Native feel for generated Android apps
- Wrappli
- .saveEdit
- Developing Wrappli
- README.md
- dp
- Builds
- SiteReports
- HomeScreen.kt
- Releasing Wrappli
- Review Focus
- ScrollWatch.kt
- GitHub release design
- Licensing
- AGENTS.md
- run-emulator-tests.sh
- AdFiltersTest
- install-released-apk.sh
- .toJson
- .since
- Edge
- IconTintMode
- IntentLinks.kt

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
- `Push notifications` --references--> `PushDelivery`  [INFERRED]
  docs/DEVELOPMENT.md → shell/src/main/java/net/wzmn/wrappli/shell/PushReceiver.kt
- `Push notifications` --references--> `PushReceiver`  [INFERRED]
  docs/DEVELOPMENT.md → shell/src/main/java/net/wzmn/wrappli/shell/PushReceiver.kt
- `Push notifications` --references--> `TinyWebSocket`  [INFERRED]
  docs/DEVELOPMENT.md → manager/src/main/java/net/wzmn/wrappli/manager/TinyWebSocket.kt

## Import Cycles
- None detected.

## Communities (129 total, 69 thin omitted)

### Community 1 - "UserScriptsModel"
Cohesion: 0.07
Nodes (15): ScriptOffer, UserScriptsModel, NotAScript, TooBig, LinkDialog(), ScriptOfferDialog(), ScriptPage(), sitesText() (+7 more)

### Community 2 - "PushReceiver.kt"
Cohesion: 0.17
Nodes (4): PushDelivery, WebChromeClient, WebViewClient, PushReceiver

### Community 3 - ".onMessage"
Cohesion: 0.09
Nodes (4): DownloadHooks, Downloads, WebMessageCallback, PendingFile

### Community 4 - "AppsWidget.kt"
Cohesion: 0.05
Nodes (13): AppsWidget, AppsWidgetService, Entry, Factory, OpenAppActivity, AppUsage, Installer, InstallEvent (+5 more)

### Community 5 - "Readability.js"
Cohesion: 0.09
Nodes (54): _clean(), _cleanClasses(), _cleanConditionally(), _cleanHeaders(), _cleanMatchedNodes(), _cleanStyles(), _everyNode(), _fixLazyImages() (+46 more)

### Community 7 - "PopupHost.kt"
Cohesion: 0.10
Nodes (4): PopupHost, WebChromeClient, WebViewClient, WebViewClient

### Community 9 - ".restore"
Cohesion: 0.10
Nodes (9): AppOrder, AppSiteData, Cert, Data, Permission, Backups, RestoreResult, KeyConflict (+1 more)

### Community 11 - "ManagerController"
Cohesion: 0.16
Nodes (3): AppMenu(), EditState, ManagerController

### Community 12 - "Activity"
Cohesion: 0.09
Nodes (6): AppHosts, AppLock, ActivityLifecycleCallbacks, AuthenticationCallback, HostPatterns, HostPatternsTest

### Community 16 - "AdBlockScreen.kt"
Cohesion: 0.08
Nodes (10): AdBlockNav, AdBlockScreen(), ago(), ListChoice(), packLabel(), Preset, AGGRESSIVE, EXTREME (+2 more)

### Community 18 - "AdFilters"
Cohesion: 0.19
Nodes (5): AdFilters, Address, Hide, NetRule, PageException

### Community 19 - "ManagerController.kt"
Cohesion: 0.12
Nodes (5): SharedLinkDialog(), AppRow, PendingRow, Shared, SharedLink

### Community 20 - "Kind"
Cohesion: 0.20
Nodes (10): Kind, HTTP_404, HTTP_4XX, HTTP_5XX, HTTP_DENIED, NOT_FOUND, OFFLINE, OTHER (+2 more)

### Community 22 - "ApkEngine.kt"
Cohesion: 0.19
Nodes (3): ApkEngine, LauncherIcon, ShellSpec

### Community 23 - "NotificationsScreen.kt"
Cohesion: 0.07
Nodes (7): ago(), statusLine(), UpdateState, CHECKING, FAILED, LATEST, UPDATED

### Community 24 - "steps"
Cohesion: 0.05
Nodes (47): default, description, required, GH_TOKEN, TAG, api_levels, tag, env (+39 more)

### Community 29 - "net.wzmn.wrappli.yml"
Cohesion: 0.12
Nodes (15): AuthorName, AuthorWebSite, AutoName, AutoUpdateMode, Binaries, Categories, Changelog, CurrentVersion (+7 more)

### Community 32 - "AdBlock.kt"
Cohesion: 0.29
Nodes (10): catalogFile(), dir(), domainsFile(), Entry, filtersFile(), isOn(), load(), prefs() (+2 more)

### Community 33 - "ConnectionProblems"
Cohesion: 0.07
Nodes (6): ConnectionProblems, Trusted, LocalNetwork, SiteDataProvider, TextAndZoom, OnSeekBarChangeListener

### Community 36 - "assertequals"
Cohesion: 0.05
Nodes (10): PackageNames, PackageNamesTest, SettingVersionsTest, shouldEndLoadingForError(), resolveHeaderVisible(), LoadErrorPolicyTest, ShellChromeTest, IconRasterScriptTest (+2 more)

### Community 39 - "OtherAppLinks.kt"
Cohesion: 0.14
Nodes (6): Choice, choices(), mode(), prefs(), set(), setMode()

### Community 40 - "LinkChoices"
Cohesion: 0.19
Nodes (6): LinkApproval, State, NOT_IN_APP, OFF, ON, LinkChoices

### Community 41 - "SiteFetcher.kt"
Cohesion: 0.06
Nodes (13): FetchedSite, SiteFetcher, NoAnswer, Read, Source, Step, Appearance, Identity (+5 more)

### Community 42 - ".onCreate"
Cohesion: 0.18
Nodes (4): Ad blocking, reader view, zoom, Reader, ReaderActivity, WebViewClient

### Community 43 - "HeaderBar"
Cohesion: 0.13
Nodes (5): HeaderBar, Toggle, PageMenu, Item, Quick

### Community 46 - "ManagerController.kt"
Cohesion: 0.16
Nodes (5): ColorField(), DraftScreen(), Draft, CssColor, CssColorTest

### Community 47 - "ShellInsets.kt"
Cohesion: 0.08
Nodes (23): Completion check, File map, Global Constraints, Native App Shell Implementation Plan, Review Focus, Task 1: Back behavior and shell CI, Task 2: Edge-to-edge, bars, and keyboard, Task 4: Compact chrome, transitions, and regression pass (+15 more)

### Community 53 - "with"
Cohesion: 0.06
Nodes (37): runs-on, steps, needs, runs-on, steps, strategy, jobs, build (+29 more)

### Community 54 - "PageLoading"
Cohesion: 0.35
Nodes (3): Task 3: First paint, progress, and error loading, PageLoading, PageLoadingTest

### Community 55 - "steps"
Cohesion: 0.06
Nodes (31): concurrency, cancel-in-progress, group, GH_TOKEN, WRAPPLI_KEYSTORE_PASSWORD, jobs, publish, name (+23 more)

### Community 59 - "steps"
Cohesion: 0.09
Nodes (22): concurrency, cancel-in-progress, group, if, runs-on, steps, WRAPPLI_KEYSTORE_PASSWORD, jobs (+14 more)

### Community 61 - ".remember"
Cohesion: 0.31
Nodes (11): ActionCard(), AppCard(), AppIcon(), AppTile(), HomeScreen(), livePushApps(), NotificationsCard(), PasswordDialog() (+3 more)

### Community 64 - ".read"
Cohesion: 0.27
Nodes (5): BackupFile, Contents, NotABackup, WrongPassword, BackupFileTest

### Community 66 - "WebPushCrypto"
Cohesion: 0.24
Nodes (3): WebPushCrypto, Keys, WebPushCryptoTest

### Community 67 - "SettingsPage"
Cohesion: 0.15
Nodes (12): SettingsPage, ADVANCED, BEHAVIOR, DETAILS, ICON, LOOK, MAIN, MEDIA (+4 more)

### Community 71 - "MozillaPush.kt"
Cohesion: 0.18
Nodes (6): Connection, CONNECTED, CONNECTING, OFF, WAITING, Registration

### Community 72 - "MediaWatch.kt"
Cohesion: 0.15
Nodes (4): MediaWatch, WebMessageCallback, State, Json

### Community 75 - "SitePermissions"
Cohesion: 0.05
Nodes (17): Push notifications, LegacyPushNames, PushBootReceiver, PushDistributorLegacyReceiver, PushDistributorReceiver, PushListenerService, PushSetupActivity, Step (+9 more)

### Community 78 - ".parse"
Cohesion: 0.15
Nodes (7): Result, Failed, Pending, Png, Parser, JsonException, JsonTest

### Community 81 - ".resolve"
Cohesion: 0.22
Nodes (9): IconRef, IconSource, APPLE_TOUCH, FAVICON, LINK, MANIFEST, ManifestShortcut, WebManifest (+1 more)

### Community 82 - ".parse"
Cohesion: 0.24
Nodes (3): Urls, Sizes, WebManifestParser

### Community 84 - "NotificationsScreen"
Cohesion: 0.28
Nodes (6): AppPush, Choice(), Decision, NotificationsScreen(), SiteRow, SettingVersions

### Community 85 - ".read"
Cohesion: 0.22
Nodes (4): HtmlPageReader, PageInfo, RawLink, SiteMetadataResolverTest

### Community 86 - "BackgroundRead.kt"
Cohesion: 0.22
Nodes (3): BackgroundRead, WebViewClient, ReadSiteReceiver

### Community 87 - "DomainSet"
Cohesion: 0.14
Nodes (4): Lists, DomainSet, Builder, DomainSetTest

### Community 88 - "AppRecord"
Cohesion: 0.23
Nodes (10): AppRecord, backgroundShows(), Field, IconCutout, IconShape, MenuStyle, PendingUpdate, PullAction (+2 more)

### Community 90 - "LinkHandler"
Cohesion: 0.24
Nodes (3): AppSettingsState, AppLinks, LinkHandler

### Community 92 - "WebPageReader.kt"
Cohesion: 0.12
Nodes (3): WebIconRasterizer, WebViewClient, IconRasterScript

### Community 95 - "Native feel for generated Android apps"
Cohesion: 0.14
Nodes (13): Approaches, Goals and boundaries, Implementation areas, Insets, bars, and keyboard, Intent, Loading and errors, Native feel for generated Android apps, Navigation and Back (+5 more)

### Community 104 - "Wrappli"
Cohesion: 0.20
Nodes (10): Features, For developers, Install, License, Screenshots, The APK is built from this code, The signing key: back it up, What these apps are not (+2 more)

### Community 107 - "Developing Wrappli"
Cohesion: 0.22
Nodes (9): Build, Conventions, Developing Wrappli, How an app is made, Manager and apps talking, Modules, Tests, The idea (+1 more)

### Community 109 - "README.md"
Cohesion: 0.36
Nodes (3): Before your first pull request: the contributor agreement, Contributing, Practical notes

### Community 111 - "Builds"
Cohesion: 0.25
Nodes (8): Builds, commit, gradle, prebuild, subdir, sudo, versionCode, versionName

### Community 112 - "SiteReports"
Cohesion: 0.27
Nodes (3): SiteReports, Report, SiteMetadata

### Community 114 - "Releasing Wrappli"
Cohesion: 0.29
Nodes (7): Accrescent, Every release, F-Droid, Obtainium, One-time GitHub setup, Releasing Wrappli, Why the signature matters more than usual

### Community 115 - "Review Focus"
Cohesion: 0.29
Nodes (6): GitHub Release Implementation Plan, Global Constraints, Review Focus, Task 1: Bootstrap the signing key, Task 2: Build and publish from Actions, Task 3: User instructions and final verification

### Community 117 - "ScrollWatch.kt"
Cohesion: 0.14
Nodes (3): AppLauncher, ScrollWatch, WebMessageCallback

### Community 118 - "GitHub release design"
Cohesion: 0.40
Nodes (4): GitHub release design, One-time setup, Releases, Risks and recovery

### Community 119 - "Licensing"
Cohesion: 0.40
Nodes (5): 1. GNU GPL v3.0 or later — free, 2. Commercial license — on request, Licensing, Third-party code, Why both

### Community 135 - "Edge"
Cohesion: 0.40
Nodes (5): Edge, BOTTOM, LEFT, RIGHT, TOP

## Knowledge Gaps
- **58 isolated node(s):** `Failed`, `Pending`, `GRADLE_USER_HOME`, `CHECKING`, `FAILED` (+53 more)
  These have ≤1 connection - possible missing edges or undocumented components. (Counts symbols only; 509 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **69 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `MainActivity` connect `MainActivity` to `SiteActions`, `.onMessage`, `.onBackPressed`, `PopupHost.kt`, `ErrorScreen.kt`, `Activity`, `MenuTab`, `android`, `ConnectionProblems`, `.onNewIntent`, `HeaderBar`, `android`, `OtherApps.kt`, `FindInPage.kt`, `PageLoading`, `ShellUiSmokeTest.kt`, `ShellWebView`, `ManagerLink`, `MetadataReporter.kt`, `MediaWatch.kt`, `SitePermissions`, `ShellConfig`, `AppLanguage.kt`, `AppUpdates`, `Native feel for generated Android apps`, `.onRequestPermissionsResult`, `ScrollWatch.kt`?**
  _High betweenness centrality (0.145) - this node is a cross-community bridge._
- **Are the 5 inferred relationships involving `MainActivity` (e.g. with `ConnectionProblems` and `Downloads`) actually correct?**
  _`MainActivity` has 5 INFERRED edges - model-reasoned connections that need verification._
- **What connects `Failed`, `Pending`, `GRADLE_USER_HOME` to the rest of the system?**
  _58 weakly-connected nodes found - possible documentation gaps or missing edges._
- **Should `UserScriptsModel` be split into smaller, more focused modules?**
  _Cohesion score 0.07082494969818913 - nodes in this community are weakly interconnected._
- **Why does `LinkHandler` connect `LinkHandler` to `assertequals`, `.build`, `manager/MainActivity.kt`, `MetadataReporter.kt`, `ShellConfig`, `SiteReports`, `.resolve`, `.parse`, `ManagerController.kt`, `ScrollWatch.kt`, `AppRecord`, `LinkPattern`, `android`, `.toJson`?**
  _High betweenness centrality (0.076) - this node is a cross-community bridge._
- **Are the 3 inferred relationships involving `ManagerController` (e.g. with `.onCreate()` and `UserScriptsModel`) actually correct?**
  _`ManagerController` has 3 INFERRED edges - model-reasoned connections that need verification._
- **Should `.onMessage` be split into smaller, more focused modules?**
  _Cohesion score 0.09365079365079365 - nodes in this community are weakly interconnected._