# Graph Report - native-app-shell  (2026-12-15)

## Corpus Check
- 167 files · ~129,866 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 381 file(s) not represented in the graph (top: .xml 369, .properties 4, (none) 3)
- WARNING: 381 of 571 files seen (67%) have no supported extractor and are missing from this graph entirely. It may look complete while representing only part of the codebase.

## Summary
- 2540 nodes · 6189 edges · 118 communities (56 shown, 62 thin omitted)
- Extraction: 97% EXTRACTED · 3% INFERRED · 0% AMBIGUOUS · INFERRED: 206 edges (avg confidence: 0.86)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `7570d693`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- WebPageReader.kt
- UserScriptsModel
- ColorPicker.kt
- .parse
- AppsWidget.kt
- Readability.js
- manager/MainActivity.kt
- PopupHost.kt
- PageLoading
- .restore
- LinkDomainsTest
- ManagerController
- Activity
- .onCreate
- .parseObject
- AdBlockScreen.kt
- AppRecord
- AdFilters
- .read
- Fullscreen.kt
- LinkDomains
- ApkEngine.kt
- ManagerController.kt
- steps
- MainActivity
- MenuTab
- AppSettingsActivity.kt
- net.wzmn.wrappli.yml
- android
- ErrorScreen.kt
- ConnectionProblems
- SigningKey
- .forHost
- AdBlocker.kt
- OtherAppLinks.kt
- LinkChoices
- SiteActions
- .onCreate
- HeaderBar
- FindInPage.kt
- Icons
- ManagerController.kt
- ShellInsets.kt
- .read
- NotificationsScreen.kt
- OtherApps.kt
- .parse
- AlignedZipWriter
- with
- .onCreate
- steps
- BaseAdapter
- ShellUiSmokeTest.kt
- MediaService.kt
- steps
- Downloads.kt
- .remember
- build
- ShellWebView
- MetadataReporter
- WebPush.kt
- SettingsPage
- SiteFetcher
- .build
- Test
- .onNewIntent
- .applySettings
- ManagerBackupAgent.kt
- CopyShellTemplate
- .write
- SiteMetadata
- ApkEngineTest
- Connection
- .show
- AppLock.kt
- .install
- LinkHandler
- Kind
- ScrollWatch.kt
- Model.kt
- color
- AppUpdates
- .since
- intent
- assertequals
- Native feel for generated Android apps
- AdBlock.kt
- Wrappli
- .apply
- Developing Wrappli
- README.md
- TinyWebSocket.kt
- Builds
- ShellConfig
- Releasing Wrappli
- Review Focus
- GitHub release design
- Licensing
- AGENTS.md
- run-emulator-tests.sh
- HtmlPageReader

## God Nodes (most connected - your core abstractions)
1. `MainActivity` - 99 edges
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
- `Task 3: First paint, progress, and error loading` --references--> `ErrorScreen`  [INFERRED]
  docs/superpowers/plans/2026-12-15-native-app-shell.md → shell/src/main/java/net/wzmn/wrappli/shell/ErrorScreen.kt
- `Push notifications` --references--> `PushSetupActivity`  [INFERRED]
  docs/DEVELOPMENT.md → manager/src/main/java/net/wzmn/wrappli/manager/PushListenerService.kt
- `Push notifications` --references--> `TinyWebSocket`  [INFERRED]
  docs/DEVELOPMENT.md → manager/src/main/java/net/wzmn/wrappli/manager/TinyWebSocket.kt
- `Ad blocking, reader view, zoom` --references--> `ShellLinkProvider`  [INFERRED]
  docs/DEVELOPMENT.md → manager/src/main/java/net/wzmn/wrappli/manager/ShellLinkProvider.kt
- `Ad blocking, reader view, zoom` --references--> `AdFilters`  [INFERRED]
  docs/DEVELOPMENT.md → webmanifest/src/main/kotlin/net/wzmn/wrappli/webmanifest/AdFilters.kt

## Import Cycles
- None detected.

## Communities (118 total, 62 thin omitted)

### Community 0 - "WebPageReader.kt"
Cohesion: 0.10
Nodes (3): WebIconRasterizer, WebViewClient, IconRasterScript

### Community 1 - "UserScriptsModel"
Cohesion: 0.06
Nodes (20): ScriptOffer, UpdateState, CHECKING, FAILED, LATEST, UPDATED, UserScriptsModel, NotAScript (+12 more)

### Community 3 - ".parse"
Cohesion: 0.15
Nodes (7): Result, Failed, Pending, Png, Parser, JsonException, JsonTest

### Community 4 - "AppsWidget.kt"
Cohesion: 0.05
Nodes (13): AppsWidget, AppsWidgetService, Entry, Factory, OpenAppActivity, AppUsage, Installer, InstallEvent (+5 more)

### Community 5 - "Readability.js"
Cohesion: 0.09
Nodes (54): _clean(), _cleanClasses(), _cleanConditionally(), _cleanHeaders(), _cleanMatchedNodes(), _cleanStyles(), _everyNode(), _fixLazyImages() (+46 more)

### Community 7 - "PopupHost.kt"
Cohesion: 0.10
Nodes (4): PopupHost, WebChromeClient, WebViewClient, WebViewClient

### Community 8 - "PageLoading"
Cohesion: 0.35
Nodes (3): Task 3: First paint, progress, and error loading, PageLoading, PageLoadingTest

### Community 9 - ".restore"
Cohesion: 0.08
Nodes (15): AppOrder, AppSiteData, Cert, Data, Permission, Backups, RestoreResult, KeyConflict (+7 more)

### Community 12 - "Activity"
Cohesion: 0.09
Nodes (6): AppHosts, AppLock, ActivityLifecycleCallbacks, AuthenticationCallback, HostPatterns, HostPatternsTest

### Community 13 - ".onCreate"
Cohesion: 0.06
Nodes (9): LanguageSetting, LegacyPushNames, PushBootReceiver, PushListenerService, PushSetupActivity, Step, ASK, BATTERY_REFUSED (+1 more)

### Community 14 - ".parseObject"
Cohesion: 0.16
Nodes (3): AppStore, PendingUpdate, AppRecordJsonTest

### Community 16 - "AdBlockScreen.kt"
Cohesion: 0.11
Nodes (10): AdBlockNav, AdBlockScreen(), ago(), ListChoice(), packLabel(), Preset, AGGRESSIVE, EXTREME (+2 more)

### Community 17 - "AppRecord"
Cohesion: 0.17
Nodes (5): AppRecord, backgroundShows(), siteChanges(), SiteSnapshot, ShellLinkProvider

### Community 18 - "AdFilters"
Cohesion: 0.07
Nodes (10): Lists, AdFilters, Address, Hide, NetRule, PageException, DomainSet, Builder (+2 more)

### Community 19 - ".read"
Cohesion: 0.22
Nodes (4): PageInfo, RawLink, SiteMetadataResolver, SiteMetadataResolverTest

### Community 22 - "ApkEngine.kt"
Cohesion: 0.13
Nodes (4): ApkEngine, LauncherIcon, ShellSpec, DemoApk

### Community 23 - "ManagerController.kt"
Cohesion: 0.12
Nodes (5): MainActivity, SharedLinkDialog(), Shared, SharedLink, UrlInput

### Community 24 - "steps"
Cohesion: 0.07
Nodes (26): GH_TOKEN, TAG, tag, jobs, verify, name, on, release (+18 more)

### Community 26 - "MenuTab"
Cohesion: 0.06
Nodes (9): HomeScreen, MenuTab, Drag, Edge, BOTTOM, LEFT, RIGHT, TOP (+1 more)

### Community 29 - "net.wzmn.wrappli.yml"
Cohesion: 0.12
Nodes (16): AllowedAPKSigningKeys, AuthorName, AuthorWebSite, AutoName, AutoUpdateMode, Binaries, Categories, Changelog (+8 more)

### Community 33 - "ConnectionProblems"
Cohesion: 0.05
Nodes (12): ConnectionProblems, Trusted, SiteDataProvider, SitePermissions, Kind, CAMERA, LOCATION, MICROPHONE (+4 more)

### Community 39 - "OtherAppLinks.kt"
Cohesion: 0.16
Nodes (6): Choice, choices(), mode(), prefs(), set(), setMode()

### Community 40 - "LinkChoices"
Cohesion: 0.19
Nodes (6): LinkApproval, State, NOT_IN_APP, OFF, ON, LinkChoices

### Community 42 - ".onCreate"
Cohesion: 0.14
Nodes (4): Ad blocking, reader view, zoom, Reader, ReaderActivity, WebViewClient

### Community 43 - "HeaderBar"
Cohesion: 0.12
Nodes (5): HeaderBar, Toggle, PageMenu, Item, Quick

### Community 45 - "Icons"
Cohesion: 0.19
Nodes (3): IconTintMode, Icons, PickerLayers

### Community 46 - "ManagerController.kt"
Cohesion: 0.12
Nodes (5): DraftScreen(), AppSettingsState, Draft, CssColor, CssColorTest

### Community 47 - "ShellInsets.kt"
Cohesion: 0.08
Nodes (23): Completion check, File map, Global Constraints, Native App Shell Implementation Plan, Review Focus, Task 1: Back behavior and shell CI, Task 2: Edge-to-edge, bars, and keyboard, Task 4: Compact chrome, transitions, and regression pass (+15 more)

### Community 48 - ".read"
Cohesion: 0.27
Nodes (5): BackupFile, Contents, NotABackup, WrongPassword, BackupFileTest

### Community 51 - ".parse"
Cohesion: 0.25
Nodes (3): Urls, Sizes, WebManifestParser

### Community 53 - "with"
Cohesion: 0.06
Nodes (35): runs-on, steps, runs-on, steps, strategy, jobs, build, emulator (+27 more)

### Community 55 - "steps"
Cohesion: 0.07
Nodes (26): concurrency, cancel-in-progress, group, GH_TOKEN, WRAPPLI_KEYSTORE_PASSWORD, jobs, publish, name (+18 more)

### Community 59 - "steps"
Cohesion: 0.09
Nodes (22): concurrency, cancel-in-progress, group, if, runs-on, steps, WRAPPLI_KEYSTORE_PASSWORD, jobs (+14 more)

### Community 60 - "Downloads.kt"
Cohesion: 0.06
Nodes (7): BackgroundRead, WebViewClient, ReadSiteReceiver, DownloadHooks, Downloads, WebMessageCallback, PendingFile

### Community 61 - ".remember"
Cohesion: 0.20
Nodes (14): ActionCard(), AppCard(), AppIcon(), AppMenu(), AppTile(), HomeScreen(), livePushApps(), NotificationsCard() (+6 more)

### Community 66 - "WebPush.kt"
Cohesion: 0.05
Nodes (15): Push notifications, PushDistributorLegacyReceiver, PushDistributorReceiver, LocalNetwork, PushDelivery, WebChromeClient, WebViewClient, PushReceiver (+7 more)

### Community 67 - "SettingsPage"
Cohesion: 0.15
Nodes (12): SettingsPage, ADVANCED, BEHAVIOR, DETAILS, ICON, LOOK, MAIN, MEDIA (+4 more)

### Community 68 - "SiteFetcher"
Cohesion: 0.34
Nodes (6): FetchedSite, SiteFetcher, NoAnswer, Read, Source, Step

### Community 72 - ".applySettings"
Cohesion: 0.11
Nodes (5): Appearance, MediaWatch, WebMessageCallback, State, WorkerMessages

### Community 75 - ".write"
Cohesion: 0.18
Nodes (7): Field, IconCutout, IconShape, MenuStyle, PullAction, Registration, Json

### Community 76 - "SiteMetadata"
Cohesion: 0.27
Nodes (3): SiteReports, Report, SiteMetadata

### Community 78 - "Connection"
Cohesion: 0.40
Nodes (5): Connection, CONNECTED, CONNECTING, OFF, WAITING

### Community 83 - "Kind"
Cohesion: 0.20
Nodes (10): Kind, HTTP_404, HTTP_4XX, HTTP_5XX, HTTP_DENIED, NOT_FOUND, OFFLINE, OTHER (+2 more)

### Community 85 - "Model.kt"
Cohesion: 0.33
Nodes (8): IconRef, IconSource, APPLE_TOUCH, FAVICON, LINK, MANIFEST, ManifestShortcut, WebManifest

### Community 90 - "assertequals"
Cohesion: 0.06
Nodes (10): SettingVersionsTest, shouldEndLoadingForError(), resolveHeaderVisible(), LoadErrorPolicyTest, ShellChromeTest, LinkPattern, IconRasterScriptTest, LinkPatternTest (+2 more)

### Community 95 - "Native feel for generated Android apps"
Cohesion: 0.14
Nodes (13): Approaches, Goals and boundaries, Implementation areas, Insets, bars, and keyboard, Intent, Loading and errors, Native feel for generated Android apps, Navigation and Back (+5 more)

### Community 99 - "AdBlock.kt"
Cohesion: 0.29
Nodes (10): catalogFile(), dir(), domainsFile(), Entry, filtersFile(), isOn(), load(), prefs() (+2 more)

### Community 104 - "Wrappli"
Cohesion: 0.20
Nodes (10): Features, For developers, Install, License, Screenshots, The APK is built from this code, The signing key: back it up, What these apps are not (+2 more)

### Community 105 - ".apply"
Cohesion: 0.19
Nodes (3): Identity, UserAgents, UserAgentsTest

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
- **57 isolated node(s):** `OFFLINE`, `NOT_FOUND`, `TIMEOUT`, `REFUSED`, `OTHER` (+52 more)
  These have ≤1 connection - possible missing edges or undocumented components. (Counts symbols only; 493 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **62 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `MainActivity` connect `MainActivity` to `PopupHost.kt`, `PageLoading`, `Activity`, `Fullscreen.kt`, `MenuTab`, `android`, `ErrorScreen.kt`, `ConnectionProblems`, `AdBlocker.kt`, `SiteActions`, `HeaderBar`, `FindInPage.kt`, `OtherApps.kt`, `ShellUiSmokeTest.kt`, `Downloads.kt`, `shell/MainActivity.kt`, `build`, `ShellWebView`, `MetadataReporter`, `.onNewIntent`, `.applySettings`, `ScrollWatch.kt`, `AppUpdates`, `Native feel for generated Android apps`, `ShellConfig`?**
  _High betweenness centrality (0.169) - this node is a cross-community bridge._
- **Are the 5 inferred relationships involving `MainActivity` (e.g. with `ConnectionProblems` and `Downloads`) actually correct?**
  _`MainActivity` has 5 INFERRED edges - model-reasoned connections that need verification._
- **What connects `OFFLINE`, `NOT_FOUND`, `TIMEOUT` to the rest of the system?**
  _57 weakly-connected nodes found - possible documentation gaps or missing edges._
- **Should `WebPageReader.kt` be split into smaller, more focused modules?**
  _Cohesion score 0.10114942528735632 - nodes in this community are weakly interconnected._
- **Why does `LinkHandler` connect `LinkHandler` to `manager/MainActivity.kt`, `OtherAddresses.kt`, `.write`, `SiteMetadata`, `ManagerController.kt`, `.parseObject`, `ShellConfig`, `AppRecord`, `.parse`, `Model.kt`, `ApkEngine.kt`, `assertequals`, `shell/MainActivity.kt`?**
  _High betweenness centrality (0.071) - this node is a cross-community bridge._
- **Are the 3 inferred relationships involving `ManagerController` (e.g. with `.onCreate()` and `UserScriptsModel`) actually correct?**
  _`ManagerController` has 3 INFERRED edges - model-reasoned connections that need verification._
- **Should `UserScriptsModel` be split into smaller, more focused modules?**
  _Cohesion score 0.05679862306368331 - nodes in this community are weakly interconnected._