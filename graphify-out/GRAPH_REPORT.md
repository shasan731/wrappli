# Graph Report - native-app-shell  (2026-12-15)

## Corpus Check
- 167 files · ~130,117 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 381 file(s) not represented in the graph (top: .xml 369, .properties 4, (none) 3)
- WARNING: 381 of 571 files seen (67%) have no supported extractor and are missing from this graph entirely. It may look complete while representing only part of the codebase.

## Summary
- 2542 nodes · 6195 edges · 120 communities (60 shown, 60 thin omitted)
- Extraction: 97% EXTRACTED · 3% INFERRED · 0% AMBIGUOUS · INFERRED: 208 edges (avg confidence: 0.86)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `471bd8e7`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- WebPageReader.kt
- UserScriptsModel
- ManagerLink
- Json
- AppsWidget.kt
- Readability.js
- manager/MainActivity.kt
- PopupHost.kt
- .restore
- LinkDomainsTest
- ManagerController
- Activity
- .onCreate
- .parseObject
- AdBlockScreen.kt
- AppRecord
- AdFilters
- PushReceiver.kt
- android
- MainActivity
- ApkEngineTest.kt
- MainActivity
- steps
- MenuTab
- AppSettingsActivity.kt
- WebPushCrypto
- net.wzmn.wrappli.yml
- android
- Reader.kt
- AdBlock.kt
- ConnectionProblems
- SigningKey
- .forHost
- AppUpdates
- MetadataReporter.kt
- OtherAppLinks.kt
- LinkChoices
- SiteActions
- .onCreate
- HeaderBar
- FindInPage.kt
- Icons
- ManagerController.kt
- ShellInsets.kt
- DomainSet
- NotificationsScreen.kt
- OtherApps.kt
- .parse
- AlignedZipWriter
- with
- UserScriptsModel.kt
- steps
- BaseAdapter
- ShellUiSmokeTest.kt
- WebPush.kt
- steps
- SitePermissions
- .remember
- build
- WebPush.kt
- MetadataReporter
- WebPush
- SettingsPage
- SiteFetcher
- .build
- .read
- .onNewIntent
- MediaWatch.kt
- ManagerBackupAgent.kt
- CopyShellTemplate
- SharedLinkDialog
- SiteMetadata
- ApkEngineTest
- Parser
- ShellConfig
- AppLock.kt
- ManagerController.kt
- LinkHandler
- ScrollWatch.kt
- uri
- LanguageSetting
- BackgroundRead.kt
- .since
- intent
- assertequals
- .parse
- base64
- .write
- Native feel for generated Android apps
- AdFiltersTest
- Wrappli
- .apply
- ApkEngine
- Developing Wrappli
- README.md
- TinyWebSocket.kt
- Builds
- Releasing Wrappli
- Review Focus
- GitHub release design
- Licensing
- AGENTS.md
- run-emulator-tests.sh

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
- `Push notifications` --references--> `TinyWebSocket`  [INFERRED]
  docs/DEVELOPMENT.md → manager/src/main/java/net/wzmn/wrappli/manager/TinyWebSocket.kt
- `Push notifications` --references--> `PushSetupActivity`  [INFERRED]
  docs/DEVELOPMENT.md → manager/src/main/java/net/wzmn/wrappli/manager/PushListenerService.kt
- `Ad blocking, reader view, zoom` --references--> `ShellLinkProvider`  [INFERRED]
  docs/DEVELOPMENT.md → manager/src/main/java/net/wzmn/wrappli/manager/ShellLinkProvider.kt
- `Ad blocking, reader view, zoom` --references--> `AdFilters`  [INFERRED]
  docs/DEVELOPMENT.md → webmanifest/src/main/kotlin/net/wzmn/wrappli/webmanifest/AdFilters.kt
- `Ad blocking, reader view, zoom` --references--> `AdBlocker`  [INFERRED]
  docs/DEVELOPMENT.md → shell/src/main/java/net/wzmn/wrappli/shell/AdBlocker.kt

## Import Cycles
- None detected.

## Communities (120 total, 60 thin omitted)

### Community 0 - "WebPageReader.kt"
Cohesion: 0.11
Nodes (3): WebIconRasterizer, WebViewClient, PageMarks

### Community 1 - "UserScriptsModel"
Cohesion: 0.07
Nodes (15): ScriptOffer, UserScriptsModel, NotAScript, TooBig, LinkDialog(), ScriptOfferDialog(), ScriptPage(), sitesText() (+7 more)

### Community 2 - "ManagerLink"
Cohesion: 0.22
Nodes (3): AdBlocker, Lists, ManagerLink

### Community 3 - "Json"
Cohesion: 0.09
Nodes (4): DownloadHooks, Downloads, WebMessageCallback, PendingFile

### Community 4 - "AppsWidget.kt"
Cohesion: 0.05
Nodes (13): AppsWidget, AppsWidgetService, Entry, Factory, OpenAppActivity, AppUsage, Installer, InstallEvent (+5 more)

### Community 5 - "Readability.js"
Cohesion: 0.09
Nodes (54): _clean(), _cleanClasses(), _cleanConditionally(), _cleanHeaders(), _cleanMatchedNodes(), _cleanStyles(), _everyNode(), _fixLazyImages() (+46 more)

### Community 7 - "PopupHost.kt"
Cohesion: 0.06
Nodes (10): Task 3: First paint, progress, and error loading, PageLoading, PopupHost, WebChromeClient, WebViewClient, WebViewClient, PageRefreshLayout, ShellWebView (+2 more)

### Community 9 - ".restore"
Cohesion: 0.07
Nodes (15): BackupFile, Contents, NotABackup, WrongPassword, BackupFileTest, AppOrder, AppSiteData, Cert (+7 more)

### Community 10 - "LinkDomainsTest"
Cohesion: 0.21
Nodes (3): LinkDomains, Statements, LinkDomainsTest

### Community 12 - "Activity"
Cohesion: 0.17
Nodes (3): AppLock, ActivityLifecycleCallbacks, AuthenticationCallback

### Community 13 - ".onCreate"
Cohesion: 0.10
Nodes (6): LegacyPushNames, PushListenerService, PushSetupActivity, Step, ASK, BATTERY_REFUSED

### Community 16 - "AdBlockScreen.kt"
Cohesion: 0.11
Nodes (10): AdBlockNav, AdBlockScreen(), ago(), ListChoice(), packLabel(), Preset, AGGRESSIVE, EXTREME (+2 more)

### Community 17 - "AppRecord"
Cohesion: 0.12
Nodes (11): AppRecord, backgroundShows(), Field, IconCutout, IconShape, IconTintMode, MenuStyle, PullAction (+3 more)

### Community 18 - "AdFilters"
Cohesion: 0.19
Nodes (5): AdFilters, Address, Hide, NetRule, PageException

### Community 19 - "PushReceiver.kt"
Cohesion: 0.16
Nodes (7): Push notifications, PushDistributorLegacyReceiver, PushDistributorReceiver, PushDelivery, WebChromeClient, WebViewClient, PushReceiver

### Community 23 - "MainActivity"
Cohesion: 0.11
Nodes (3): AppLauncher, MainActivity, appColors()

### Community 24 - "steps"
Cohesion: 0.07
Nodes (26): GH_TOKEN, TAG, tag, jobs, verify, name, on, release (+18 more)

### Community 26 - "MenuTab"
Cohesion: 0.06
Nodes (9): HomeScreen, MenuTab, Drag, Edge, BOTTOM, LEFT, RIGHT, TOP (+1 more)

### Community 27 - "AppSettingsActivity.kt"
Cohesion: 0.11
Nodes (3): AppSettingsActivity, PushBootReceiver, UpdateActivity

### Community 28 - "WebPushCrypto"
Cohesion: 0.24
Nodes (3): WebPushCrypto, Keys, WebPushCryptoTest

### Community 29 - "net.wzmn.wrappli.yml"
Cohesion: 0.12
Nodes (15): AuthorName, AuthorWebSite, AutoName, AutoUpdateMode, Binaries, Categories, Changelog, CurrentVersion (+7 more)

### Community 32 - "AdBlock.kt"
Cohesion: 0.06
Nodes (28): catalogFile(), dir(), domainsFile(), Entry, filtersFile(), isOn(), load(), prefs() (+20 more)

### Community 33 - "ConnectionProblems"
Cohesion: 0.05
Nodes (8): Appearance, ConnectionProblems, Trusted, LocalNetwork, SiteDataProvider, TextAndZoom, OnSeekBarChangeListener, WorkerMessages

### Community 39 - "OtherAppLinks.kt"
Cohesion: 0.16
Nodes (6): Choice, choices(), mode(), prefs(), set(), setMode()

### Community 40 - "LinkChoices"
Cohesion: 0.19
Nodes (6): LinkApproval, State, NOT_IN_APP, OFF, ON, LinkChoices

### Community 41 - "SiteActions"
Cohesion: 0.14
Nodes (10): SiteActions, IconRef, IconSource, APPLE_TOUCH, FAVICON, LINK, MANIFEST, ManifestShortcut (+2 more)

### Community 42 - ".onCreate"
Cohesion: 0.11
Nodes (5): Ad blocking, reader view, zoom, UiIcons, Reader, ReaderActivity, WebViewClient

### Community 43 - "HeaderBar"
Cohesion: 0.13
Nodes (5): HeaderBar, Toggle, PageMenu, Item, Quick

### Community 46 - "ManagerController.kt"
Cohesion: 0.16
Nodes (5): DraftScreen(), Draft, UrlInput, CssColor, CssColorTest

### Community 47 - "ShellInsets.kt"
Cohesion: 0.08
Nodes (23): Completion check, File map, Global Constraints, Native App Shell Implementation Plan, Review Focus, Task 1: Back behavior and shell CI, Task 2: Edge-to-edge, bars, and keyboard, Task 4: Compact chrome, transitions, and regression pass (+15 more)

### Community 48 - "DomainSet"
Cohesion: 0.15
Nodes (3): DomainSet, Builder, DomainSetTest

### Community 49 - "NotificationsScreen.kt"
Cohesion: 0.13
Nodes (8): ago(), AppPush, Choice(), Decision, NotificationsScreen(), SiteRow, statusLine(), SettingVersions

### Community 51 - ".parse"
Cohesion: 0.24
Nodes (3): Urls, Sizes, WebManifestParser

### Community 53 - "with"
Cohesion: 0.06
Nodes (37): runs-on, steps, needs, runs-on, steps, strategy, jobs, build (+29 more)

### Community 54 - "UserScriptsModel.kt"
Cohesion: 0.12
Nodes (5): UpdateState, CHECKING, FAILED, LATEST, UPDATED

### Community 55 - "steps"
Cohesion: 0.07
Nodes (26): concurrency, cancel-in-progress, group, GH_TOKEN, WRAPPLI_KEYSTORE_PASSWORD, jobs, publish, name (+18 more)

### Community 59 - "steps"
Cohesion: 0.09
Nodes (22): concurrency, cancel-in-progress, group, if, runs-on, steps, WRAPPLI_KEYSTORE_PASSWORD, jobs (+14 more)

### Community 60 - "SitePermissions"
Cohesion: 0.18
Nodes (7): SitePermissions, Kind, CAMERA, LOCATION, MICROPHONE, NOTIFICATIONS, PROTECTED_MEDIA

### Community 61 - ".remember"
Cohesion: 0.19
Nodes (14): ActionCard(), AppCard(), AppIcon(), AppMenu(), AppTile(), HomeScreen(), livePushApps(), NotificationsCard() (+6 more)

### Community 67 - "SettingsPage"
Cohesion: 0.15
Nodes (12): SettingsPage, ADVANCED, BEHAVIOR, DETAILS, ICON, LOOK, MAIN, MEDIA (+4 more)

### Community 68 - "SiteFetcher"
Cohesion: 0.28
Nodes (6): FetchedSite, SiteFetcher, NoAnswer, Read, Source, Step

### Community 70 - ".read"
Cohesion: 0.17
Nodes (5): PageInfo, RawLink, SiteMetadataResolver, SiteMetadataResolverTest, PageNameTest

### Community 72 - "MediaWatch.kt"
Cohesion: 0.19
Nodes (3): MediaWatch, WebMessageCallback, State

### Community 75 - "SharedLinkDialog"
Cohesion: 0.24
Nodes (3): SharedLinkDialog(), Shared, SharedLink

### Community 76 - "SiteMetadata"
Cohesion: 0.27
Nodes (3): SiteReports, Report, SiteMetadata

### Community 77 - "ApkEngineTest"
Cohesion: 0.25
Nodes (3): LauncherIcon, ShellSpec, ApkEngineTest

### Community 82 - "LinkHandler"
Cohesion: 0.22
Nodes (3): AppSettingsState, AppLinks, LinkHandler

### Community 87 - "BackgroundRead.kt"
Cohesion: 0.24
Nodes (3): BackgroundRead, WebViewClient, ReadSiteReceiver

### Community 90 - "assertequals"
Cohesion: 0.05
Nodes (11): AppRecordJsonTest, SettingVersionsTest, shouldEndLoadingForError(), resolveHeaderVisible(), LoadErrorPolicyTest, ShellChromeTest, LinkPattern, IconRasterScriptTest (+3 more)

### Community 92 - "base64"
Cohesion: 0.25
Nodes (5): IconRasterScript, Result, Failed, Pending, Png

### Community 95 - "Native feel for generated Android apps"
Cohesion: 0.14
Nodes (13): Approaches, Goals and boundaries, Implementation areas, Insets, bars, and keyboard, Intent, Loading and errors, Native feel for generated Android apps, Navigation and Back (+5 more)

### Community 104 - "Wrappli"
Cohesion: 0.20
Nodes (10): Features, For developers, Install, License, Screenshots, The APK is built from this code, The signing key: back it up, What these apps are not (+2 more)

### Community 105 - ".apply"
Cohesion: 0.24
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
- **58 isolated node(s):** `Failed`, `Pending`, `GRADLE_USER_HOME`, `ASK`, `BATTERY_REFUSED` (+53 more)
  These have ≤1 connection - possible missing edges or undocumented components. (Counts symbols only; 492 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **60 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `MainActivity` connect `MainActivity` to `ManagerLink`, `Json`, `PopupHost.kt`, `android`, `MainActivity`, `MenuTab`, `android`, `AdBlock.kt`, `ConnectionProblems`, `AppUpdates`, `MetadataReporter.kt`, `SiteActions`, `HeaderBar`, `FindInPage.kt`, `OtherApps.kt`, `ShellUiSmokeTest.kt`, `SitePermissions`, `shell/MainActivity.kt`, `build`, `MetadataReporter`, `.onNewIntent`, `MediaWatch.kt`, `ShellConfig`, `.close`, `ScrollWatch.kt`, `Native feel for generated Android apps`?**
  _High betweenness centrality (0.135) - this node is a cross-community bridge._
- **Are the 5 inferred relationships involving `MainActivity` (e.g. with `ConnectionProblems` and `Downloads`) actually correct?**
  _`MainActivity` has 5 INFERRED edges - model-reasoned connections that need verification._
- **What connects `Failed`, `Pending`, `GRADLE_USER_HOME` to the rest of the system?**
  _58 weakly-connected nodes found - possible documentation gaps or missing edges._
- **Should `WebPageReader.kt` be split into smaller, more focused modules?**
  _Cohesion score 0.11384615384615385 - nodes in this community are weakly interconnected._
- **Why does `LinkHandler` connect `LinkHandler` to `.build`, `manager/MainActivity.kt`, `MetadataReporter.kt`, `SiteActions`, `SiteMetadata`, `ShellConfig`, `ManagerController.kt`, `AppRecord`, `.parse`, `assertequals`, `shell/MainActivity.kt`?**
  _High betweenness centrality (0.054) - this node is a cross-community bridge._
- **Are the 3 inferred relationships involving `ManagerController` (e.g. with `.onCreate()` and `UserScriptsModel`) actually correct?**
  _`ManagerController` has 3 INFERRED edges - model-reasoned connections that need verification._
- **Should `UserScriptsModel` be split into smaller, more focused modules?**
  _Cohesion score 0.07081377151799687 - nodes in this community are weakly interconnected._