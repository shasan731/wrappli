# Graph Report - native-app-shell  (2026-12-15)

## Corpus Check
- 168 files · ~130,384 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 382 file(s) not represented in the graph (top: .xml 369, .properties 4, (none) 3)
- WARNING: 382 of 573 files seen (67%) have no supported extractor and are missing from this graph entirely. It may look complete while representing only part of the codebase.

## Summary
- 2569 nodes · 6227 edges · 140 communities (54 shown, 86 thin omitted)
- Extraction: 97% EXTRACTED · 3% INFERRED · 0% AMBIGUOUS · INFERRED: 208 edges (avg confidence: 0.86)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `59ff98a9`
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
- ApkEngineTest.kt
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
- .forHost
- SiteFetcher.kt
- OtherAppLinks.kt
- LinkChoices
- LinkDomains
- .onCreate
- HeaderBar
- LinkDomains
- Icons
- ManagerController.kt
- ShellInsets.kt
- SiteFetcher
- .onCreate
- OtherApps.kt
- FindInPage.kt
- AlignedZipWriter
- with
- .parse
- steps
- BaseAdapter
- ShellUiSmokeTest.kt
- WebPush.kt
- steps
- Icons.kt
- .remember
- WebPush
- .read
- AdBlocker.kt
- WebPushCrypto
- SettingsPage
- .apply
- .build
- MetadataReporter.kt
- OtherAddresses
- MediaWatch.kt
- ManagerBackupAgent.kt
- CopyShellTemplate
- PushListenerService
- ShellConfig
- ApkEngineTest
- .parse
- AppLanguage.kt
- AppUpdates
- .resolve
- .parse
- .refresh
- HostPatterns
- .read
- BackgroundRead.kt
- DomainSet
- AppRecord
- .onCreate
- LinkHandler
- Downloads
- WebPageReader.kt
- .write
- Native feel for generated Android apps
- Parser
- Wrappli
- assertequals
- .saveEdit
- Developing Wrappli
- WebPush.kt
- README.md
- dp
- Builds
- SiteReports
- HomeScreen.kt
- Releasing Wrappli
- Review Focus
- ManagerLink
- ScrollWatch.kt
- GitHub release design
- Licensing
- resolveHeaderVisible
- AGENTS.md
- run-emulator-tests.sh
- AdFiltersTest
- install-released-apk.sh
- .toJson
- .since
- .filter
- shouldEndLoadingForError
- DownloadHooks
- UpdateState
- SettingVersionsTest.kt
- Edge
- IconRasterScriptTest.kt
- .attachBaseContext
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
- `Push notifications` --references--> `TinyWebSocket`  [INFERRED]
  docs/DEVELOPMENT.md → manager/src/main/java/net/wzmn/wrappli/manager/TinyWebSocket.kt
- `Push notifications` --references--> `SitePermissions`  [INFERRED]
  docs/DEVELOPMENT.md → shell/src/main/java/net/wzmn/wrappli/shell/SitePermissions.kt
- `Task 2: Edge-to-edge, bars, and keyboard` --references--> `ShellInsetsTest`  [INFERRED]
  docs/superpowers/plans/2026-12-15-native-app-shell.md → shell/src/test/java/net/wzmn/wrappli/shell/ShellInsetsTest.kt

## Import Cycles
- None detected.

## Communities (140 total, 86 thin omitted)

### Community 1 - "UserScriptsModel"
Cohesion: 0.07
Nodes (15): ScriptOffer, UserScriptsModel, NotAScript, TooBig, LinkDialog(), ScriptOfferDialog(), ScriptPage(), sitesText() (+7 more)

### Community 2 - "PushReceiver.kt"
Cohesion: 0.15
Nodes (7): Push notifications, PushDistributorLegacyReceiver, PushDistributorReceiver, PushDelivery, WebChromeClient, WebViewClient, PushReceiver

### Community 4 - "AppsWidget.kt"
Cohesion: 0.06
Nodes (13): AppsWidget, AppsWidgetService, Entry, Factory, OpenAppActivity, AppUsage, Installer, InstallEvent (+5 more)

### Community 5 - "Readability.js"
Cohesion: 0.09
Nodes (54): _clean(), _cleanClasses(), _cleanConditionally(), _cleanHeaders(), _cleanMatchedNodes(), _cleanStyles(), _everyNode(), _fixLazyImages() (+46 more)

### Community 7 - "PopupHost.kt"
Cohesion: 0.08
Nodes (7): Task 3: First paint, progress, and error loading, PageLoading, PopupHost, WebChromeClient, WebViewClient, WebViewClient, PageLoadingTest

### Community 9 - ".restore"
Cohesion: 0.08
Nodes (15): AppOrder, AppSiteData, Cert, Data, Permission, Backups, RestoreResult, KeyConflict (+7 more)

### Community 12 - "Activity"
Cohesion: 0.16
Nodes (3): AppLock, ActivityLifecycleCallbacks, AuthenticationCallback

### Community 16 - "AdBlockScreen.kt"
Cohesion: 0.07
Nodes (10): AdBlockNav, AdBlockScreen(), ago(), ListChoice(), packLabel(), Preset, AGGRESSIVE, EXTREME (+2 more)

### Community 18 - "AdFilters"
Cohesion: 0.19
Nodes (5): AdFilters, Address, Hide, NetRule, PageException

### Community 19 - "ManagerController.kt"
Cohesion: 0.15
Nodes (3): SharedLinkDialog(), Shared, SharedLink

### Community 20 - "Kind"
Cohesion: 0.20
Nodes (10): Kind, HTTP_404, HTTP_4XX, HTTP_5XX, HTTP_DENIED, NOT_FOUND, OFFLINE, OTHER (+2 more)

### Community 22 - "ApkEngineTest.kt"
Cohesion: 0.09
Nodes (4): ApkEngine, LauncherIcon, ShellSpec, DemoApk

### Community 24 - "steps"
Cohesion: 0.05
Nodes (46): default, description, required, GH_TOKEN, TAG, api_levels, tag, env (+38 more)

### Community 29 - "net.wzmn.wrappli.yml"
Cohesion: 0.12
Nodes (15): AuthorName, AuthorWebSite, AutoName, AutoUpdateMode, Binaries, Categories, Changelog, CurrentVersion (+7 more)

### Community 30 - "android"
Cohesion: 0.09
Nodes (3): WebChromeClient, ShellClient, VideoPosters

### Community 32 - "AdBlock.kt"
Cohesion: 0.08
Nodes (18): catalogFile(), dir(), domainsFile(), Entry, filtersFile(), isOn(), load(), prefs() (+10 more)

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

### Community 46 - "ManagerController.kt"
Cohesion: 0.12
Nodes (6): ColorField(), DraftScreen(), AppSettingsState, Draft, CssColor, CssColorTest

### Community 47 - "ShellInsets.kt"
Cohesion: 0.08
Nodes (23): Completion check, File map, Global Constraints, Native App Shell Implementation Plan, Review Focus, Task 1: Back behavior and shell CI, Task 2: Edge-to-edge, bars, and keyboard, Task 4: Compact chrome, transitions, and regression pass (+15 more)

### Community 48 - "SiteFetcher"
Cohesion: 0.34
Nodes (6): FetchedSite, SiteFetcher, NoAnswer, Read, Source, Step

### Community 49 - ".onCreate"
Cohesion: 0.17
Nodes (3): AppLauncher, appColors(), ThemeSetting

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
Cohesion: 0.26
Nodes (12): ActionCard(), AppCard(), AppIcon(), AppMenu(), AppTile(), HomeScreen(), livePushApps(), NotificationsCard() (+4 more)

### Community 64 - ".read"
Cohesion: 0.22
Nodes (5): BackupFile, Contents, NotABackup, WrongPassword, BackupFileTest

### Community 66 - "WebPushCrypto"
Cohesion: 0.22
Nodes (3): WebPushCrypto, Keys, WebPushCryptoTest

### Community 67 - "SettingsPage"
Cohesion: 0.15
Nodes (12): SettingsPage, ADVANCED, BEHAVIOR, DETAILS, ICON, LOOK, MAIN, MEDIA (+4 more)

### Community 68 - ".apply"
Cohesion: 0.21
Nodes (3): Identity, UserAgents, UserAgentsTest

### Community 72 - "MediaWatch.kt"
Cohesion: 0.11
Nodes (5): Appearance, MediaWatch, WebMessageCallback, State, WorkerMessages

### Community 78 - ".parse"
Cohesion: 0.22
Nodes (5): Result, Failed, Pending, Png, JsonTest

### Community 81 - ".resolve"
Cohesion: 0.18
Nodes (11): IconRef, IconSource, APPLE_TOUCH, FAVICON, LINK, MANIFEST, ManifestShortcut, PageInfo (+3 more)

### Community 82 - ".parse"
Cohesion: 0.25
Nodes (3): Urls, Sizes, WebManifestParser

### Community 84 - "HostPatterns"
Cohesion: 0.20
Nodes (3): AppHosts, HostPatterns, HostPatternsTest

### Community 86 - "BackgroundRead.kt"
Cohesion: 0.24
Nodes (3): BackgroundRead, WebViewClient, ReadSiteReceiver

### Community 88 - "AppRecord"
Cohesion: 0.23
Nodes (10): AppRecord, backgroundShows(), Field, IconCutout, IconShape, MenuStyle, PendingUpdate, PullAction (+2 more)

### Community 89 - ".onCreate"
Cohesion: 0.20
Nodes (4): PushSetupActivity, Step, ASK, BATTERY_REFUSED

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

### Community 118 - "GitHub release design"
Cohesion: 0.40
Nodes (4): GitHub release design, One-time setup, Releases, Risks and recovery

### Community 119 - "Licensing"
Cohesion: 0.40
Nodes (5): 1. GNU GPL v3.0 or later — free, 2. Commercial license — on request, Licensing, Third-party code, Why both

### Community 133 - "UpdateState"
Cohesion: 0.40
Nodes (5): UpdateState, CHECKING, FAILED, LATEST, UPDATED

### Community 135 - "Edge"
Cohesion: 0.40
Nodes (5): Edge, BOTTOM, LEFT, RIGHT, TOP

## Knowledge Gaps
- **58 isolated node(s):** `Failed`, `Pending`, `APPLE_TOUCH`, `FAVICON`, `LINK` (+53 more)
  These have ≤1 connection - possible missing edges or undocumented components. (Counts symbols only; 508 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **86 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `MainActivity` connect `MainActivity` to `SiteActions`, `.onBackPressed`, `PopupHost.kt`, `ErrorScreen.kt`, `MenuTab`, `android`, `AdBlock.kt`, `ConnectionProblems`, `.onCreate`, `HeaderBar`, `OtherApps.kt`, `FindInPage.kt`, `ShellUiSmokeTest.kt`, `shell/MainActivity.kt`, `AdBlocker.kt`, `MetadataReporter.kt`, `OtherAddresses`, `MediaWatch.kt`, `ShellConfig`, `AppUpdates`, `HostPatterns`, `Downloads`, `.write`, `Native feel for generated Android apps`, `ManagerLink`, `ScrollWatch.kt`?**
  _High betweenness centrality (0.162) - this node is a cross-community bridge._
- **Are the 5 inferred relationships involving `MainActivity` (e.g. with `ConnectionProblems` and `Downloads`) actually correct?**
  _`MainActivity` has 5 INFERRED edges - model-reasoned connections that need verification._
- **What connects `Failed`, `Pending`, `APPLE_TOUCH` to the rest of the system?**
  _58 weakly-connected nodes found - possible documentation gaps or missing edges._
- **Should `UserScriptsModel` be split into smaller, more focused modules?**
  _Cohesion score 0.06664198445020363 - nodes in this community are weakly interconnected._
- **Why does `LinkHandler` connect `LinkHandler` to `.build`, `manager/MainActivity.kt`, `SiteFetcher.kt`, `ShellConfig`, `ManagerController.kt`, `SiteReports`, `.resolve`, `.parse`, `ManagerController.kt`, `ApkEngineTest.kt`, `.parse`, `AppRecord`, `LinkPattern`, `shell/MainActivity.kt`, `.toJson`?**
  _High betweenness centrality (0.055) - this node is a cross-community bridge._
- **Are the 3 inferred relationships involving `ManagerController` (e.g. with `.onCreate()` and `UserScriptsModel`) actually correct?**
  _`ManagerController` has 3 INFERRED edges - model-reasoned connections that need verification._
- **Should `.onMessage` be split into smaller, more focused modules?**
  _Cohesion score 0.13450292397660818 - nodes in this community are weakly interconnected._