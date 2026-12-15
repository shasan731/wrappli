# Graph Report - native-app-shell  (2026-12-15)

## Corpus Check
- 168 files · ~130,235 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 382 file(s) not represented in the graph (top: .xml 369, .properties 4, (none) 3)
- WARNING: 382 of 573 files seen (67%) have no supported extractor and are missing from this graph entirely. It may look complete while representing only part of the codebase.

## Summary
- 2557 nodes · 6215 edges · 128 communities (63 shown, 65 thin omitted)
- Extraction: 97% EXTRACTED · 3% INFERRED · 0% AMBIGUOUS · INFERRED: 208 edges (avg confidence: 0.86)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `c9b07537`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- WebPageReader.kt
- UserScriptsModel
- ManagerLink
- Downloads
- AppsWidget.kt
- Readability.js
- manager/MainActivity.kt
- PopupHost.kt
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
- Model.kt
- MainActivity
- MainActivity
- steps
- .read
- MenuTab
- AppSettingsActivity.kt
- LinkPattern
- net.wzmn.wrappli.yml
- android
- Reader.kt
- AdBlock.kt
- ConnectionProblems
- android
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
- .onCreate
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
- TinyWebSocket.kt
- .remember
- build
- .onCreate
- MetadataReporter
- ShellConfig
- SettingsPage
- SiteDataProvider
- .build
- .resolve
- .onNewIntent
- MediaWatch.kt
- ManagerBackupAgent.kt
- CopyShellTemplate
- HostPatterns
- SiteMetadata
- ApkEngineTest
- Parser
- LanguageSetting
- AppLock.kt
- HomeScreen.kt
- LinkHandler
- AppSiteData
- ScrollWatch.kt
- .chromeLike
- BackgroundRead.kt
- PackageNames
- intent
- assertequals
- AppOrder
- MozillaPush.kt
- .toJson
- Native feel for generated Android apps
- AdBlocker.kt
- Wrappli
- NotificationIcon.kt
- ApkEngine.kt
- Developing Wrappli
- Kind
- README.md
- dp
- Builds
- Callback
- Releasing Wrappli
- Review Focus
- .writeDemo
- Edge
- GitHub release design
- Licensing
- IconTintMode
- AGENTS.md
- run-emulator-tests.sh
- TextUnder
- install-released-apk.sh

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
- `Push notifications` --references--> `PushSetupActivity`  [INFERRED]
  docs/DEVELOPMENT.md → manager/src/main/java/net/wzmn/wrappli/manager/PushListenerService.kt
- `Ad blocking, reader view, zoom` --references--> `ShellLinkProvider`  [INFERRED]
  docs/DEVELOPMENT.md → manager/src/main/java/net/wzmn/wrappli/manager/ShellLinkProvider.kt
- `Ad blocking, reader view, zoom` --references--> `AdFilters`  [INFERRED]
  docs/DEVELOPMENT.md → webmanifest/src/main/kotlin/net/wzmn/wrappli/webmanifest/AdFilters.kt
- `Ad blocking, reader view, zoom` --references--> `DomainSet`  [INFERRED]
  docs/DEVELOPMENT.md → webmanifest/src/main/kotlin/net/wzmn/wrappli/webmanifest/DomainSet.kt
- `Push notifications` --references--> `PushDelivery`  [INFERRED]
  docs/DEVELOPMENT.md → shell/src/main/java/net/wzmn/wrappli/shell/PushReceiver.kt

## Import Cycles
- None detected.

## Communities (128 total, 65 thin omitted)

### Community 0 - "WebPageReader.kt"
Cohesion: 0.12
Nodes (3): WebIconRasterizer, WebViewClient, PageMarks

### Community 1 - "UserScriptsModel"
Cohesion: 0.08
Nodes (15): ScriptOffer, UserScriptsModel, NotAScript, TooBig, LinkDialog(), ScriptOfferDialog(), ScriptPage(), sitesText() (+7 more)

### Community 2 - "ManagerLink"
Cohesion: 0.20
Nodes (3): AdBlocker, Lists, ManagerLink

### Community 3 - "Downloads"
Cohesion: 0.12
Nodes (4): DownloadHooks, Downloads, WebMessageCallback, PendingFile

### Community 4 - "AppsWidget.kt"
Cohesion: 0.06
Nodes (13): AppsWidget, AppsWidgetService, Entry, Factory, OpenAppActivity, AppUsage, Installer, InstallEvent (+5 more)

### Community 5 - "Readability.js"
Cohesion: 0.09
Nodes (54): _clean(), _cleanClasses(), _cleanConditionally(), _cleanHeaders(), _cleanMatchedNodes(), _cleanStyles(), _everyNode(), _fixLazyImages() (+46 more)

### Community 7 - "PopupHost.kt"
Cohesion: 0.06
Nodes (9): Task 3: First paint, progress, and error loading, PageLoading, PopupHost, WebChromeClient, WebViewClient, WebViewClient, PageRefreshLayout, ShellWebView (+1 more)

### Community 9 - ".restore"
Cohesion: 0.20
Nodes (4): Backups, RestoreResult, KeyConflict, Restored

### Community 10 - "SiteFetcher.kt"
Cohesion: 0.09
Nodes (9): FetchedSite, SiteFetcher, NoAnswer, Read, Source, Step, LinkDomains, Statements (+1 more)

### Community 11 - "ManagerController"
Cohesion: 0.11
Nodes (3): EditState, ManagerController, UrlInput

### Community 12 - "Activity"
Cohesion: 0.17
Nodes (3): AppLock, ActivityLifecycleCallbacks, AuthenticationCallback

### Community 14 - ".parseObject"
Cohesion: 0.19
Nodes (4): AppStore, PendingUpdate, PendingCard(), PendingRow

### Community 16 - "AdBlockScreen.kt"
Cohesion: 0.11
Nodes (10): AdBlockNav, AdBlockScreen(), ago(), ListChoice(), packLabel(), Preset, AGGRESSIVE, EXTREME (+2 more)

### Community 17 - "AppRecord"
Cohesion: 0.14
Nodes (10): AppRecord, backgroundShows(), Field, IconCutout, IconShape, MenuStyle, PullAction, siteChanges() (+2 more)

### Community 18 - "AdFilters"
Cohesion: 0.13
Nodes (6): AdFilters, Address, Hide, NetRule, PageException, AdFiltersTest

### Community 19 - "ManagerController.kt"
Cohesion: 0.13
Nodes (3): SharedLinkDialog(), Shared, SharedLink

### Community 20 - "Model.kt"
Cohesion: 0.33
Nodes (8): IconRef, IconSource, APPLE_TOUCH, FAVICON, LINK, MANIFEST, ManifestShortcut, WebManifest

### Community 24 - "steps"
Cohesion: 0.06
Nodes (39): GH_TOKEN, TAG, tag, env, runs-on, steps, strategy, jobs (+31 more)

### Community 25 - ".read"
Cohesion: 0.27
Nodes (5): BackupFile, Contents, NotABackup, WrongPassword, BackupFileTest

### Community 29 - "net.wzmn.wrappli.yml"
Cohesion: 0.12
Nodes (15): AuthorName, AuthorWebSite, AutoName, AutoUpdateMode, Binaries, Categories, Changelog, CurrentVersion (+7 more)

### Community 30 - "android"
Cohesion: 0.16
Nodes (3): AppHosts, ShellClient, VideoPosters

### Community 32 - "AdBlock.kt"
Cohesion: 0.29
Nodes (10): catalogFile(), dir(), domainsFile(), Entry, filtersFile(), isOn(), load(), prefs() (+2 more)

### Community 33 - "ConnectionProblems"
Cohesion: 0.07
Nodes (11): ConnectionProblems, Trusted, LocalNetwork, SitePermissions, Kind, CAMERA, LOCATION, MICROPHONE (+3 more)

### Community 39 - "OtherAppLinks.kt"
Cohesion: 0.15
Nodes (6): Choice, choices(), mode(), prefs(), set(), setMode()

### Community 40 - "LinkChoices"
Cohesion: 0.13
Nodes (8): LinkApproval, State, NOT_IN_APP, OFF, ON, LinkChoices, TemplateNotes, Note

### Community 42 - ".onCreate"
Cohesion: 0.18
Nodes (4): Ad blocking, reader view, zoom, Reader, ReaderActivity, WebViewClient

### Community 43 - "HeaderBar"
Cohesion: 0.12
Nodes (5): HeaderBar, Toggle, PageMenu, Item, Quick

### Community 46 - "ManagerController.kt"
Cohesion: 0.15
Nodes (6): ColorField(), DraftScreen(), AppSettingsState, Draft, CssColor, CssColorTest

### Community 47 - "ShellInsets.kt"
Cohesion: 0.08
Nodes (23): Completion check, File map, Global Constraints, Native App Shell Implementation Plan, Review Focus, Task 1: Back behavior and shell CI, Task 2: Edge-to-edge, bars, and keyboard, Task 4: Compact chrome, transitions, and regression pass (+15 more)

### Community 48 - ".onCreate"
Cohesion: 0.16
Nodes (3): AppLauncher, appColors(), ThemeSetting

### Community 49 - "NotificationsScreen.kt"
Cohesion: 0.12
Nodes (8): ago(), AppPush, Choice(), Decision, NotificationsScreen(), SiteRow, statusLine(), SettingVersions

### Community 51 - ".parse"
Cohesion: 0.27
Nodes (3): Urls, Sizes, WebManifestParser

### Community 53 - "with"
Cohesion: 0.06
Nodes (37): runs-on, steps, needs, runs-on, steps, strategy, jobs, build (+29 more)

### Community 54 - "UserScriptsModel.kt"
Cohesion: 0.10
Nodes (5): UpdateState, CHECKING, FAILED, LATEST, UPDATED

### Community 55 - "steps"
Cohesion: 0.07
Nodes (26): concurrency, cancel-in-progress, group, GH_TOKEN, WRAPPLI_KEYSTORE_PASSWORD, jobs, publish, name (+18 more)

### Community 58 - "WebPush.kt"
Cohesion: 0.12
Nodes (5): Push notifications, PushBootReceiver, PushDistributorLegacyReceiver, PushDistributorReceiver, MediaService

### Community 59 - "steps"
Cohesion: 0.09
Nodes (22): concurrency, cancel-in-progress, group, if, runs-on, steps, WRAPPLI_KEYSTORE_PASSWORD, jobs (+14 more)

### Community 61 - ".remember"
Cohesion: 0.25
Nodes (12): ActionCard(), AppCard(), AppIcon(), AppMenu(), AppTile(), HomeScreen(), livePushApps(), NotificationsCard() (+4 more)

### Community 64 - ".onCreate"
Cohesion: 0.20
Nodes (4): PushSetupActivity, Step, ASK, BATTERY_REFUSED

### Community 66 - "ShellConfig"
Cohesion: 0.06
Nodes (11): PushDelivery, WebChromeClient, WebViewClient, PushReceiver, ShellConfig, WebPush, ServiceWorkerClient, Subscription (+3 more)

### Community 67 - "SettingsPage"
Cohesion: 0.15
Nodes (12): SettingsPage, ADVANCED, BEHAVIOR, DETAILS, ICON, LOOK, MAIN, MEDIA (+4 more)

### Community 68 - "SiteDataProvider"
Cohesion: 0.13
Nodes (3): SiteDataProvider, TextAndZoom, OnSeekBarChangeListener

### Community 70 - ".resolve"
Cohesion: 0.17
Nodes (5): HtmlPageReader, PageInfo, RawLink, SiteMetadataResolver, SiteMetadataResolverTest

### Community 72 - "MediaWatch.kt"
Cohesion: 0.15
Nodes (3): MediaWatch, WebMessageCallback, State

### Community 76 - "SiteMetadata"
Cohesion: 0.27
Nodes (3): SiteReports, Report, SiteMetadata

### Community 78 - "Parser"
Cohesion: 0.21
Nodes (3): Parser, JsonException, JsonTest

### Community 83 - "AppSiteData"
Cohesion: 0.37
Nodes (4): AppSiteData, Cert, Data, Permission

### Community 87 - "BackgroundRead.kt"
Cohesion: 0.24
Nodes (3): BackgroundRead, WebViewClient, ReadSiteReceiver

### Community 90 - "assertequals"
Cohesion: 0.05
Nodes (11): SettingVersionsTest, shouldEndLoadingForError(), resolveHeaderVisible(), LoadErrorPolicyTest, ShellChromeTest, DomainSet, Builder, DomainSetTest (+3 more)

### Community 92 - "MozillaPush.kt"
Cohesion: 0.11
Nodes (11): Connection, CONNECTED, CONNECTING, OFF, WAITING, Registration, IconRasterScript, Result (+3 more)

### Community 95 - "Native feel for generated Android apps"
Cohesion: 0.14
Nodes (13): Approaches, Goals and boundaries, Implementation areas, Insets, bars, and keyboard, Intent, Loading and errors, Native feel for generated Android apps, Navigation and Back (+5 more)

### Community 99 - "AdBlocker.kt"
Cohesion: 0.10
Nodes (4): Appearance, Identity, WorkerMessages, UserAgents

### Community 104 - "Wrappli"
Cohesion: 0.20
Nodes (10): Features, For developers, Install, License, Screenshots, The APK is built from this code, The signing key: back it up, What these apps are not (+2 more)

### Community 106 - "ApkEngine.kt"
Cohesion: 0.32
Nodes (3): ApkEngine, LauncherIcon, ShellSpec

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
  These have ≤1 connection - possible missing edges or undocumented components. (Counts symbols only; 497 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **65 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `MainActivity` connect `MainActivity` to `ManagerLink`, `Downloads`, `PopupHost.kt`, `ErrorScreen.kt`, `MenuTab`, `android`, `ConnectionProblems`, `android`, `AppUpdates`, `SiteActions`, `HeaderBar`, `FindInPage.kt`, `OtherApps.kt`, `ShellUiSmokeTest.kt`, `shell/MainActivity.kt`, `build`, `MetadataReporter`, `ShellConfig`, `.onNewIntent`, `MediaWatch.kt`, `ScrollWatch.kt`, `Native feel for generated Android apps`, `.onRequestPermissionsResult`?**
  _High betweenness centrality (0.123) - this node is a cross-community bridge._
- **Are the 5 inferred relationships involving `MainActivity` (e.g. with `ConnectionProblems` and `Downloads`) actually correct?**
  _`MainActivity` has 5 INFERRED edges - model-reasoned connections that need verification._
- **What connects `Failed`, `Pending`, `HTTP_404` to the rest of the system?**
  _58 weakly-connected nodes found - possible documentation gaps or missing edges._
- **Should `WebPageReader.kt` be split into smaller, more focused modules?**
  _Cohesion score 0.1225296442687747 - nodes in this community are weakly interconnected._
- **Why does `LinkHandler` connect `LinkHandler` to `ShellConfig`, `.build`, `manager/MainActivity.kt`, `MetadataReporter.kt`, `SiteMetadata`, `ManagerController.kt`, `AppRecord`, `ManagerController.kt`, `Model.kt`, `.parse`, `ApkEngineTest.kt`, `shell/MainActivity.kt`, `assertequals`, `LinkPattern`, `.toJson`?**
  _High betweenness centrality (0.063) - this node is a cross-community bridge._
- **Are the 3 inferred relationships involving `ManagerController` (e.g. with `.onCreate()` and `UserScriptsModel`) actually correct?**
  _`ManagerController` has 3 INFERRED edges - model-reasoned connections that need verification._
- **Should `UserScriptsModel` be split into smaller, more focused modules?**
  _Cohesion score 0.07688828584350972 - nodes in this community are weakly interconnected._