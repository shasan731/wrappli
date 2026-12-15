# Graph Report - native-app-shell  (2026-12-15)

## Corpus Check
- 168 files · ~130,322 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 382 file(s) not represented in the graph (top: .xml 369, .properties 4, (none) 3)
- WARNING: 382 of 573 files seen (67%) have no supported extractor and are missing from this graph entirely. It may look complete while representing only part of the codebase.

## Summary
- 2564 nodes · 6222 edges · 130 communities (62 shown, 68 thin omitted)
- Extraction: 97% EXTRACTED · 3% INFERRED · 0% AMBIGUOUS · INFERRED: 208 edges (avg confidence: 0.86)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `81f7faaf`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- SiteActions
- UserScriptsModel
- ManagerLink
- .onMessage
- Installer.kt
- Readability.js
- manager/MainActivity.kt
- PopupHost.kt
- ErrorScreen.kt
- .restore
- .apply
- ManagerController
- Activity
- .parse
- .get
- AdBlockScreen.kt
- AppRecord
- AdFilters
- ManagerController.kt
- PushReceiver.kt
- MainActivity
- ApkEngineTest.kt
- .load
- steps
- .read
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
- .forHost
- AppUpdates
- OtherAppLinks.kt
- LinkChoices
- WebPushCrypto
- .onCreate
- HeaderBar
- LinkDomains
- Icons
- ManagerController.kt
- ShellInsets.kt
- SiteFetcher
- NotificationsScreen.kt
- OtherApps.kt
- FindInPage.kt
- AlignedZipWriter
- with
- steps
- BaseAdapter
- ShellUiSmokeTest.kt
- WebPush.kt
- steps
- TinyWebSocket.kt
- .remember
- PageLoading
- Model.kt
- MetadataReporter
- WebPush
- SettingsPage
- SiteDataProvider
- .build
- .resolve
- .onNewIntent
- MediaWatch.kt
- ManagerBackupAgent.kt
- CopyShellTemplate
- PushListenerService
- Test
- ApkEngineTest
- .parse
- AppLanguage.kt
- BackgroundRead.kt
- .parse
- LinkHandler
- AppStore.kt
- ShellConfig
- .onCreate
- .takesLive
- Factory
- .write
- AppsWidget.kt
- DomainSet
- Downloads
- WebPageReader.kt
- resolveHeaderVisible
- Native feel for generated Android apps
- .onCreateContextMenu
- Wrappli
- ScrollWatch.kt
- AppsWidget
- Developing Wrappli
- AppUsage
- README.md
- dp
- Builds
- SiteReports
- Releasing Wrappli
- Review Focus
- ShareChosen.kt
- shouldEndLoadingForError
- GitHub release design
- Licensing
- SettingVersionsTest.kt
- AGENTS.md
- run-emulator-tests.sh
- IconRasterScriptTest
- install-released-apk.sh
- .since
- WebPush.kt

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
- `Push notifications` --references--> `PushSetupActivity`  [INFERRED]
  docs/DEVELOPMENT.md → manager/src/main/java/net/wzmn/wrappli/manager/PushListenerService.kt
- `Push notifications` --references--> `SitePermissions`  [INFERRED]
  docs/DEVELOPMENT.md → shell/src/main/java/net/wzmn/wrappli/shell/SitePermissions.kt

## Import Cycles
- None detected.

## Communities (130 total, 68 thin omitted)

### Community 1 - "UserScriptsModel"
Cohesion: 0.07
Nodes (15): ScriptOffer, UserScriptsModel, NotAScript, TooBig, LinkDialog(), ScriptOfferDialog(), ScriptPage(), sitesText() (+7 more)

### Community 4 - "Installer.kt"
Cohesion: 0.21
Nodes (6): Installer, InstallEvent, Failure, NeedsConfirmation, Success, InstallReceiver

### Community 5 - "Readability.js"
Cohesion: 0.09
Nodes (54): _clean(), _cleanClasses(), _cleanConditionally(), _cleanHeaders(), _cleanMatchedNodes(), _cleanStyles(), _everyNode(), _fixLazyImages() (+46 more)

### Community 7 - "PopupHost.kt"
Cohesion: 0.11
Nodes (4): PopupHost, WebChromeClient, WebViewClient, WebViewClient

### Community 8 - "ErrorScreen.kt"
Cohesion: 0.10
Nodes (12): ErrorScreen, Kind, HTTP_404, HTTP_4XX, HTTP_5XX, HTTP_DENIED, NOT_FOUND, OFFLINE (+4 more)

### Community 9 - ".restore"
Cohesion: 0.11
Nodes (9): AppOrder, AppSiteData, Cert, Data, Permission, Backups, RestoreResult, KeyConflict (+1 more)

### Community 10 - ".apply"
Cohesion: 0.11
Nodes (4): Appearance, Identity, WorkerMessages, UserAgents

### Community 11 - "ManagerController"
Cohesion: 0.10
Nodes (3): AppLauncher, EditState, ManagerController

### Community 12 - "Activity"
Cohesion: 0.08
Nodes (6): AppHosts, AppLock, ActivityLifecycleCallbacks, AuthenticationCallback, HostPatterns, HostPatternsTest

### Community 13 - ".parse"
Cohesion: 0.25
Nodes (3): Urls, Sizes, WebManifestParser

### Community 16 - "AdBlockScreen.kt"
Cohesion: 0.07
Nodes (10): AdBlockNav, AdBlockScreen(), ago(), ListChoice(), packLabel(), Preset, AGGRESSIVE, EXTREME (+2 more)

### Community 18 - "AdFilters"
Cohesion: 0.13
Nodes (6): AdFilters, Address, Hide, NetRule, PageException, AdFiltersTest

### Community 19 - "ManagerController.kt"
Cohesion: 0.12
Nodes (4): SharedLinkDialog(), Draft, Shared, SharedLink

### Community 20 - "PushReceiver.kt"
Cohesion: 0.15
Nodes (7): Push notifications, PushDistributorLegacyReceiver, PushDistributorReceiver, PushDelivery, WebChromeClient, WebViewClient, PushReceiver

### Community 22 - "ApkEngineTest.kt"
Cohesion: 0.13
Nodes (4): ApkEngine, LauncherIcon, ShellSpec, DemoApk

### Community 24 - "steps"
Cohesion: 0.05
Nodes (41): GH_TOKEN, TAG, tag, env, runs-on, steps, strategy, jobs (+33 more)

### Community 25 - ".read"
Cohesion: 0.27
Nodes (5): BackupFile, Contents, NotABackup, WrongPassword, BackupFileTest

### Community 26 - "MenuTab"
Cohesion: 0.06
Nodes (9): HomeScreen, MenuTab, Drag, Edge, BOTTOM, LEFT, RIGHT, TOP (+1 more)

### Community 27 - "AppSettingsActivity.kt"
Cohesion: 0.11
Nodes (3): AppSettingsActivity, PushBootReceiver, UpdateActivity

### Community 29 - "net.wzmn.wrappli.yml"
Cohesion: 0.12
Nodes (15): AuthorName, AuthorWebSite, AutoName, AutoUpdateMode, Binaries, Categories, Changelog, CurrentVersion (+7 more)

### Community 30 - "android"
Cohesion: 0.09
Nodes (3): WebChromeClient, ShellClient, VideoPosters

### Community 31 - "AppLock.kt"
Cohesion: 0.11
Nodes (4): ConfirmIdentity, AuthenticationCallback, ChoiceDialog, Choice

### Community 32 - "AdBlock.kt"
Cohesion: 0.08
Nodes (18): catalogFile(), dir(), domainsFile(), Entry, filtersFile(), isOn(), load(), prefs() (+10 more)

### Community 33 - "ConnectionProblems"
Cohesion: 0.07
Nodes (10): ConnectionProblems, Trusted, LocalNetwork, SitePermissions, Kind, CAMERA, LOCATION, MICROPHONE (+2 more)

### Community 39 - "OtherAppLinks.kt"
Cohesion: 0.14
Nodes (6): Choice, choices(), mode(), prefs(), set(), setMode()

### Community 40 - "LinkChoices"
Cohesion: 0.19
Nodes (6): LinkApproval, State, NOT_IN_APP, OFF, ON, LinkChoices

### Community 41 - "WebPushCrypto"
Cohesion: 0.24
Nodes (3): WebPushCrypto, Keys, WebPushCryptoTest

### Community 42 - ".onCreate"
Cohesion: 0.16
Nodes (4): Ad blocking, reader view, zoom, Reader, ReaderActivity, WebViewClient

### Community 43 - "HeaderBar"
Cohesion: 0.13
Nodes (5): HeaderBar, Toggle, PageMenu, Item, Quick

### Community 44 - "LinkDomains"
Cohesion: 0.18
Nodes (3): LinkDomains, Statements, LinkDomainsTest

### Community 45 - "Icons"
Cohesion: 0.19
Nodes (3): IconTintMode, Icons, PickerLayers

### Community 46 - "ManagerController.kt"
Cohesion: 0.12
Nodes (5): ColorField(), DraftScreen(), appColors(), CssColor, CssColorTest

### Community 47 - "ShellInsets.kt"
Cohesion: 0.08
Nodes (23): Completion check, File map, Global Constraints, Native App Shell Implementation Plan, Review Focus, Task 1: Back behavior and shell CI, Task 2: Edge-to-edge, bars, and keyboard, Task 4: Compact chrome, transitions, and regression pass (+15 more)

### Community 48 - "SiteFetcher"
Cohesion: 0.22
Nodes (7): FetchedSite, SiteFetcher, NoAnswer, Read, Source, Step, HtmlPageReader

### Community 49 - "NotificationsScreen.kt"
Cohesion: 0.09
Nodes (12): ago(), AppPush, Choice(), Decision, NotificationsScreen(), SiteRow, statusLine(), UpdateState (+4 more)

### Community 50 - "OtherApps.kt"
Cohesion: 0.16
Nodes (3): IntentLinks, OtherApps, App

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

### Community 64 - "Model.kt"
Cohesion: 0.24
Nodes (9): IconRef, IconSource, APPLE_TOUCH, FAVICON, LINK, MANIFEST, ManifestShortcut, SiteMetadata (+1 more)

### Community 67 - "SettingsPage"
Cohesion: 0.15
Nodes (12): SettingsPage, ADVANCED, BEHAVIOR, DETAILS, ICON, LOOK, MAIN, MEDIA (+4 more)

### Community 68 - "SiteDataProvider"
Cohesion: 0.12
Nodes (3): SiteDataProvider, TextAndZoom, OnSeekBarChangeListener

### Community 70 - ".resolve"
Cohesion: 0.22
Nodes (4): PageInfo, RawLink, SiteMetadataResolver, SiteMetadataResolverTest

### Community 78 - ".parse"
Cohesion: 0.15
Nodes (7): Result, Failed, Pending, Png, Parser, JsonException, JsonTest

### Community 80 - "BackgroundRead.kt"
Cohesion: 0.24
Nodes (3): BackgroundRead, WebViewClient, ReadSiteReceiver

### Community 82 - "LinkHandler"
Cohesion: 0.24
Nodes (3): AppSettingsState, AppLinks, LinkHandler

### Community 83 - "AppStore.kt"
Cohesion: 0.18
Nodes (9): backgroundShows(), Field, IconCutout, IconShape, MenuStyle, PullAction, siteChanges(), SiteSnapshot (+1 more)

### Community 85 - ".onCreate"
Cohesion: 0.20
Nodes (4): PushSetupActivity, Step, ASK, BATTERY_REFUSED

### Community 89 - "AppsWidget.kt"
Cohesion: 0.29
Nodes (3): AppsWidgetService, Entry, OpenAppActivity

### Community 90 - "DomainSet"
Cohesion: 0.14
Nodes (4): Lists, DomainSet, Builder, DomainSetTest

### Community 92 - "WebPageReader.kt"
Cohesion: 0.09
Nodes (4): WebIconRasterizer, WebViewClient, IconRasterScript, PageMarks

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

### Community 114 - "Releasing Wrappli"
Cohesion: 0.29
Nodes (7): Accrescent, Every release, F-Droid, Obtainium, One-time GitHub setup, Releasing Wrappli, Why the signature matters more than usual

### Community 115 - "Review Focus"
Cohesion: 0.29
Nodes (6): GitHub Release Implementation Plan, Global Constraints, Review Focus, Task 1: Bootstrap the signing key, Task 2: Build and publish from Actions, Task 3: User instructions and final verification

### Community 118 - "GitHub release design"
Cohesion: 0.40
Nodes (4): GitHub release design, One-time setup, Releases, Risks and recovery

### Community 119 - "Licensing"
Cohesion: 0.40
Nodes (5): 1. GNU GPL v3.0 or later — free, 2. Commercial license — on request, Licensing, Third-party code, Why both

## Knowledge Gaps
- **58 isolated node(s):** `GRADLE_USER_HOME`, `Failed`, `Pending`, `CHECKING`, `FAILED` (+53 more)
  These have ≤1 connection - possible missing edges or undocumented components. (Counts symbols only; 504 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **68 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `MainActivity` connect `MainActivity` to `SiteActions`, `ManagerLink`, `PopupHost.kt`, `ErrorScreen.kt`, `Activity`, `MenuTab`, `android`, `AdBlock.kt`, `ConnectionProblems`, `AppUpdates`, `HeaderBar`, `OtherApps.kt`, `FindInPage.kt`, `ShellUiSmokeTest.kt`, `shell/MainActivity.kt`, `PageLoading`, `MetadataReporter`, `.onNewIntent`, `MediaWatch.kt`, `ShellConfig`, `Downloads`, `Native feel for generated Android apps`, `.onCreateContextMenu`, `ScrollWatch.kt`, `.close`, `.onRequestPermissionsResult`?**
  _High betweenness centrality (0.158) - this node is a cross-community bridge._
- **Are the 5 inferred relationships involving `MainActivity` (e.g. with `ConnectionProblems` and `Downloads`) actually correct?**
  _`MainActivity` has 5 INFERRED edges - model-reasoned connections that need verification._
- **What connects `GRADLE_USER_HOME`, `Failed`, `Pending` to the rest of the system?**
  _58 weakly-connected nodes found - possible documentation gaps or missing edges._
- **Should `SiteActions` be split into smaller, more focused modules?**
  _Cohesion score 0.1452991452991453 - nodes in this community are weakly interconnected._
- **Why does `LinkHandler` connect `LinkHandler` to `Model.kt`, `.build`, `manager/MainActivity.kt`, `MetadataReporter.kt`, `.parse`, `AppRecord`, `.parse`, `ManagerController.kt`, `AppStore.kt`, `ShellConfig`, `ApkEngineTest.kt`, `LinkPattern`, `shell/MainActivity.kt`?**
  _High betweenness centrality (0.073) - this node is a cross-community bridge._
- **Are the 3 inferred relationships involving `ManagerController` (e.g. with `.onCreate()` and `UserScriptsModel`) actually correct?**
  _`ManagerController` has 3 INFERRED edges - model-reasoned connections that need verification._
- **Should `UserScriptsModel` be split into smaller, more focused modules?**
  _Cohesion score 0.07204968944099378 - nodes in this community are weakly interconnected._