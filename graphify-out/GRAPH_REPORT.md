# Graph Report - native-app-shell  (2026-12-15)

## Corpus Check
- 168 files · ~130,628 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 382 file(s) not represented in the graph (top: .xml 369, .properties 4, (none) 3)
- WARNING: 382 of 573 files seen (67%) have no supported extractor and are missing from this graph entirely. It may look complete while representing only part of the codebase.

## Summary
- 2571 nodes · 6229 edges · 136 communities (59 shown, 77 thin omitted)
- Extraction: 97% EXTRACTED · 3% INFERRED · 0% AMBIGUOUS · INFERRED: 208 edges (avg confidence: 0.86)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `56d52322`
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
- PopupHost.kt
- AdBlockScreen.kt
- AppRecord
- AdFilters
- ManagerController.kt
- MainActivity
- ApkEngine
- NotificationsScreen.kt
- steps
- TinyWebSocket
- MenuTab
- AppSettingsActivity.kt
- LinkPattern
- net.wzmn.wrappli.yml
- android
- AdBlock.kt
- ConnectionProblems
- AppStore
- SigningKey
- .forHost
- .onNewIntent
- .parse
- LinkChoices
- SiteFetcher.kt
- .onCreate
- HeaderBar
- android
- Icons
- .parse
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
- assertequals
- .remember
- ShellWebView
- WebPush
- .read
- ManagerLink
- WebPushCrypto
- SettingsPage
- .apply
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
- LinkDomains
- .resolve
- .read
- Fullscreen.kt
- DomainSet
- Appearance.kt
- HostPatterns
- LinkHandler
- PageMarks
- WebPageReader.kt
- LinkDomainsTest
- Native feel for generated Android apps
- Wrappli
- base64
- Downloads
- Developing Wrappli
- resolveHeaderVisible
- README.md
- dp
- Builds
- SiteReports
- .filter
- Releasing Wrappli
- Review Focus
- shouldEndLoadingForError
- uri
- GitHub release design
- Licensing
- CssColorTest
- AGENTS.md
- run-emulator-tests.sh
- AdFiltersTest
- install-released-apk.sh
- HostPatternsTest.kt
- .since
- DownloadHooks
- SettingVersionsTest.kt
- .show
- Callback
- .write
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
- `Ad blocking, reader view, zoom` --references--> `TextAndZoom`  [INFERRED]
  docs/DEVELOPMENT.md → shell/src/main/java/net/wzmn/wrappli/shell/TextAndZoom.kt
- `Task 2: Edge-to-edge, bars, and keyboard` --references--> `ShellInsetsTest`  [INFERRED]
  docs/superpowers/plans/2026-12-15-native-app-shell.md → shell/src/test/java/net/wzmn/wrappli/shell/ShellInsetsTest.kt

## Import Cycles
- None detected.

## Communities (136 total, 77 thin omitted)

### Community 1 - "UserScriptsModel"
Cohesion: 0.06
Nodes (20): ScriptOffer, UpdateState, CHECKING, FAILED, LATEST, UPDATED, UserScriptsModel, NotAScript (+12 more)

### Community 2 - "PushReceiver.kt"
Cohesion: 0.15
Nodes (5): Push notifications, PushDelivery, WebChromeClient, WebViewClient, PushReceiver

### Community 4 - "AppsWidget.kt"
Cohesion: 0.06
Nodes (13): AppsWidget, AppsWidgetService, Entry, Factory, OpenAppActivity, AppUsage, Installer, InstallEvent (+5 more)

### Community 5 - "Readability.js"
Cohesion: 0.09
Nodes (54): _clean(), _cleanClasses(), _cleanConditionally(), _cleanHeaders(), _cleanMatchedNodes(), _cleanStyles(), _everyNode(), _fixLazyImages() (+46 more)

### Community 8 - "ErrorScreen.kt"
Cohesion: 0.10
Nodes (12): ErrorScreen, Kind, HTTP_404, HTTP_4XX, HTTP_5XX, HTTP_DENIED, NOT_FOUND, OFFLINE (+4 more)

### Community 9 - ".restore"
Cohesion: 0.10
Nodes (9): AppOrder, AppSiteData, Cert, Data, Permission, Backups, RestoreResult, KeyConflict (+1 more)

### Community 11 - "ManagerController"
Cohesion: 0.12
Nodes (4): PendingCard(), EditState, ManagerController, PendingRow

### Community 12 - "Activity"
Cohesion: 0.18
Nodes (3): AppLock, ActivityLifecycleCallbacks, AuthenticationCallback

### Community 16 - "AdBlockScreen.kt"
Cohesion: 0.06
Nodes (10): AdBlockNav, AdBlockScreen(), ago(), ListChoice(), packLabel(), Preset, AGGRESSIVE, EXTREME (+2 more)

### Community 17 - "AppRecord"
Cohesion: 0.17
Nodes (5): AppRecord, backgroundShows(), siteChanges(), SiteSnapshot, ShellLinkProvider

### Community 18 - "AdFilters"
Cohesion: 0.18
Nodes (5): AdFilters, Address, Hide, NetRule, PageException

### Community 19 - "ManagerController.kt"
Cohesion: 0.11
Nodes (4): MainActivity, SharedLinkDialog(), Shared, SharedLink

### Community 23 - "NotificationsScreen.kt"
Cohesion: 0.10
Nodes (8): ago(), AppPush, Choice(), Decision, NotificationsScreen(), SiteRow, statusLine(), SettingVersions

### Community 24 - "steps"
Cohesion: 0.05
Nodes (48): default, description, required, GH_TOKEN, TAG, api_levels, tag, env (+40 more)

### Community 26 - "MenuTab"
Cohesion: 0.10
Nodes (7): MenuTab, Drag, Edge, BOTTOM, LEFT, RIGHT, TOP

### Community 27 - "AppSettingsActivity.kt"
Cohesion: 0.10
Nodes (8): AppSettingsActivity, Choice, choices(), mode(), prefs(), set(), setMode(), UpdateActivity

### Community 29 - "net.wzmn.wrappli.yml"
Cohesion: 0.12
Nodes (15): AuthorName, AuthorWebSite, AutoName, AutoUpdateMode, Binaries, Categories, Changelog, CurrentVersion (+7 more)

### Community 32 - "AdBlock.kt"
Cohesion: 0.29
Nodes (10): catalogFile(), dir(), domainsFile(), Entry, filtersFile(), isOn(), load(), prefs() (+2 more)

### Community 33 - "ConnectionProblems"
Cohesion: 0.05
Nodes (12): ConnectionProblems, Trusted, SiteDataProvider, SitePermissions, Kind, CAMERA, LOCATION, MICROPHONE (+4 more)

### Community 34 - "AppStore"
Cohesion: 0.15
Nodes (6): AppStore, Field, IconShape, MenuStyle, PendingUpdate, PullAction

### Community 40 - "LinkChoices"
Cohesion: 0.19
Nodes (6): LinkApproval, State, NOT_IN_APP, OFF, ON, LinkChoices

### Community 41 - "SiteFetcher.kt"
Cohesion: 0.25
Nodes (6): FetchedSite, SiteFetcher, NoAnswer, Read, Source, Step

### Community 42 - ".onCreate"
Cohesion: 0.14
Nodes (4): Ad blocking, reader view, zoom, Reader, ReaderActivity, WebViewClient

### Community 43 - "HeaderBar"
Cohesion: 0.13
Nodes (5): HeaderBar, Toggle, PageMenu, Item, Quick

### Community 45 - "Icons"
Cohesion: 0.08
Nodes (6): IconCutout, IconTintMode, HomeScreen, Icons, PickerLayers, NotificationIcon

### Community 46 - ".parse"
Cohesion: 0.11
Nodes (6): ColorField(), DraftScreen(), Draft, UrlInput, CssColor, PlainHttp

### Community 47 - "ShellInsets.kt"
Cohesion: 0.08
Nodes (23): Completion check, File map, Global Constraints, Native App Shell Implementation Plan, Review Focus, Task 1: Back behavior and shell CI, Task 2: Edge-to-edge, bars, and keyboard, Task 4: Compact chrome, transitions, and regression pass (+15 more)

### Community 53 - "with"
Cohesion: 0.06
Nodes (37): runs-on, steps, needs, runs-on, steps, strategy, jobs, build (+29 more)

### Community 54 - "PageLoading"
Cohesion: 0.33
Nodes (3): Task 3: First paint, progress, and error loading, PageLoading, PageLoadingTest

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
Cohesion: 0.27
Nodes (5): BackupFile, Contents, NotABackup, WrongPassword, BackupFileTest

### Community 65 - "ManagerLink"
Cohesion: 0.14
Nodes (3): AdBlocker, Lists, ManagerLink

### Community 66 - "WebPushCrypto"
Cohesion: 0.24
Nodes (3): WebPushCrypto, Keys, WebPushCryptoTest

### Community 67 - "SettingsPage"
Cohesion: 0.15
Nodes (12): SettingsPage, ADVANCED, BEHAVIOR, DETAILS, ICON, LOOK, MAIN, MEDIA (+4 more)

### Community 68 - ".apply"
Cohesion: 0.19
Nodes (3): Identity, UserAgents, UserAgentsTest

### Community 71 - "MozillaPush.kt"
Cohesion: 0.20
Nodes (6): Connection, CONNECTED, CONNECTING, OFF, WAITING, Registration

### Community 72 - "MediaWatch.kt"
Cohesion: 0.21
Nodes (3): MediaWatch, WebMessageCallback, State

### Community 75 - "SitePermissions"
Cohesion: 0.09
Nodes (9): LegacyPushNames, PushBootReceiver, PushDistributorLegacyReceiver, PushDistributorReceiver, PushListenerService, PushSetupActivity, Step, ASK (+1 more)

### Community 77 - "ApkEngineTest"
Cohesion: 0.25
Nodes (3): LauncherIcon, ShellSpec, ApkEngineTest

### Community 78 - ".parse"
Cohesion: 0.21
Nodes (3): Parser, JsonException, JsonTest

### Community 81 - ".resolve"
Cohesion: 0.33
Nodes (8): IconRef, IconSource, APPLE_TOUCH, FAVICON, LINK, MANIFEST, ManifestShortcut, WebManifest

### Community 84 - ".resolve"
Cohesion: 0.17
Nodes (4): PageInfo, RawLink, SiteMetadataResolver, Sizes

### Community 85 - ".read"
Cohesion: 0.20
Nodes (3): HtmlPageReader, SiteMetadataResolverTest, PageNameTest

### Community 87 - "DomainSet"
Cohesion: 0.15
Nodes (3): DomainSet, Builder, DomainSetTest

### Community 90 - "LinkHandler"
Cohesion: 0.17
Nodes (4): AppSettingsState, AppRecordJsonTest, AppLinks, LinkHandler

### Community 95 - "Native feel for generated Android apps"
Cohesion: 0.14
Nodes (13): Approaches, Goals and boundaries, Implementation areas, Insets, bars, and keyboard, Intent, Loading and errors, Native feel for generated Android apps, Navigation and Back (+5 more)

### Community 104 - "Wrappli"
Cohesion: 0.20
Nodes (10): Features, For developers, Install, License, Screenshots, The APK is built from this code, The signing key: back it up, What these apps are not (+2 more)

### Community 105 - "base64"
Cohesion: 0.22
Nodes (5): IconRasterScript, Result, Failed, Pending, Png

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

### Community 117 - "uri"
Cohesion: 0.09
Nodes (6): AppLauncher, BackgroundRead, WebViewClient, ReadSiteReceiver, ScrollWatch, WebMessageCallback

### Community 118 - "GitHub release design"
Cohesion: 0.40
Nodes (4): GitHub release design, One-time setup, Releases, Risks and recovery

### Community 119 - "Licensing"
Cohesion: 0.40
Nodes (5): 1. GNU GPL v3.0 or later — free, 2. Commercial license — on request, Licensing, Third-party code, Why both

## Knowledge Gaps
- **58 isolated node(s):** `Failed`, `Pending`, `GRADLE_USER_HOME`, `BOTTOM`, `LEFT` (+53 more)
  These have ≤1 connection - possible missing edges or undocumented components. (Counts symbols only; 510 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **77 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `MainActivity` connect `MainActivity` to `SiteActions`, `.onBackPressed`, `ErrorScreen.kt`, `PopupHost.kt`, `shell/MainActivity.kt`, `MenuTab`, `android`, `ConnectionProblems`, `.onNewIntent`, `HeaderBar`, `android`, `OtherApps.kt`, `FindInPage.kt`, `PageLoading`, `ShellWebView`, `ManagerLink`, `MetadataReporter.kt`, `MediaWatch.kt`, `ShellConfig`, `AppLanguage.kt`, `AppUpdates`, `Fullscreen.kt`, `HostPatterns`, `Native feel for generated Android apps`, `.onRequestPermissionsResult`, `Downloads`, `uri`?**
  _High betweenness centrality (0.143) - this node is a cross-community bridge._
- **Are the 5 inferred relationships involving `MainActivity` (e.g. with `ConnectionProblems` and `Downloads`) actually correct?**
  _`MainActivity` has 5 INFERRED edges - model-reasoned connections that need verification._
- **What connects `Failed`, `Pending`, `GRADLE_USER_HOME` to the rest of the system?**
  _58 weakly-connected nodes found - possible documentation gaps or missing edges._
- **Should `UserScriptsModel` be split into smaller, more focused modules?**
  _Cohesion score 0.05847781369379959 - nodes in this community are weakly interconnected._
- **Why does `LinkHandler` connect `LinkHandler` to `AppStore`, `.build`, `manager/MainActivity.kt`, `MetadataReporter.kt`, `.parse`, `ShellConfig`, `SiteReports`, `AppRecord`, `.resolve`, `ManagerController.kt`, `shell/MainActivity.kt`, `uri`, `.parse`, `LinkPattern`?**
  _High betweenness centrality (0.050) - this node is a cross-community bridge._
- **Are the 3 inferred relationships involving `ManagerController` (e.g. with `.onCreate()` and `UserScriptsModel`) actually correct?**
  _`ManagerController` has 3 INFERRED edges - model-reasoned connections that need verification._
- **Should `PushReceiver.kt` be split into smaller, more focused modules?**
  _Cohesion score 0.1471861471861472 - nodes in this community are weakly interconnected._