# Graph Report - install-fix  (2026-12-15)

## Corpus Check
- 169 files · ~131,052 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 382 file(s) not represented in the graph (top: .xml 369, .properties 4, (none) 3)
- WARNING: 382 of 575 files seen (66%) have no supported extractor and are missing from this graph entirely. It may look complete while representing only part of the codebase.

## Summary
- 2571 nodes · 6229 edges · 142 communities (65 shown, 77 thin omitted)
- Extraction: 97% EXTRACTED · 3% INFERRED · 0% AMBIGUOUS · INFERRED: 204 edges (avg confidence: 0.86)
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
- MainActivity
- AdBlockScreen.kt
- AppRecord
- AdFilters
- ManagerController.kt
- ColorPicker.kt
- MainActivity
- ApkEngine.kt
- NotificationsScreen.kt
- with
- TinyWebSocket.kt
- MenuTab
- AppSettingsActivity.kt
- LinkPattern
- net.wzmn.wrappli.yml
- WebView
- AppLock.kt
- AdBlock.kt
- ConnectionProblems
- .parseObject
- SigningKey
- .forHost
- OtherAddresses.kt
- OtherAppLinks.kt
- LinkChoices
- SiteFetcher.kt
- Reader.kt
- HeaderBar
- android
- Icons
- .parse
- ShellInsets.kt
- OtherApps.kt
- FindInPage.kt
- AlignedZipWriter
- with
- PushListenerService.kt
- steps
- BaseAdapter
- ShellUiSmokeTest.kt
- MediaService
- steps
- NotificationIcon.kt
- .remember
- PushListenerService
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
- WebPageReader.kt
- AppLanguage.kt
- AppUpdates
- Model.kt
- .parse
- .parse
- .resolve
- BackgroundRead.kt
- DomainSet
- assertequals
- LinkHandler
- .onCreate
- Appearance.kt
- .write
- Native feel for generated Android apps
- HostPatterns
- Wrappli
- release.yml
- .startDraft
- Developing Wrappli
- with
- README.md
- dp
- Builds
- SiteMetadata
- HomeScreen.kt
- Releasing Wrappli
- Review Focus
- Downloads
- uri
- GitHub release design
- Licensing
- resolveHeaderVisible
- AGENTS.md
- run-emulator-tests.sh
- AdFiltersTest
- check.yml
- .filter
- .since
- emulator
- shouldEndLoadingForError
- steps
- DownloadHooks
- Edge
- .intercept
- HostPatternsTest
- IconTintMode
- intent
- on
- SettingVersionsTest.kt

## God Nodes (most connected - your core abstractions)
1. `MainActivity` - 99 edges
2. `ManagerController` - 77 edges
3. `AppRecord` - 46 edges
4. `ShellConfig` - 35 edges
5. `WebPush` - 32 edges
6. `AppStore` - 27 edges
7. `UserScriptsModel` - 24 edges
8. `LinkHandler` - 24 edges
9. `_grabArticle()` - 23 edges
10. `AdFilters` - 23 edges

## Surprising Connections (you probably didn't know these)
- `Push notifications` --references--> `PushSetupActivity`  [INFERRED]
  docs/DEVELOPMENT.md → manager/src/main/java/net/wzmn/wrappli/manager/PushListenerService.kt
- `Ad blocking, reader view, zoom` --references--> `ShellLinkProvider`  [INFERRED]
  docs/DEVELOPMENT.md → manager/src/main/java/net/wzmn/wrappli/manager/ShellLinkProvider.kt
- `Push notifications` --references--> `TinyWebSocket`  [INFERRED]
  docs/DEVELOPMENT.md → manager/src/main/java/net/wzmn/wrappli/manager/TinyWebSocket.kt
- `Ad blocking, reader view, zoom` --references--> `AdBlocker`  [INFERRED]
  docs/DEVELOPMENT.md → shell/src/main/java/net/wzmn/wrappli/shell/AdBlocker.kt
- `Task 3: First paint, progress, and error loading` --references--> `ErrorScreen`  [INFERRED]
  docs/superpowers/plans/2026-12-15-native-app-shell.md → shell/src/main/java/net/wzmn/wrappli/shell/ErrorScreen.kt

## Import Cycles
- None detected.

## Communities (142 total, 77 thin omitted)

### Community 1 - "UserScriptsModel"
Cohesion: 0.06
Nodes (20): ScriptOffer, UpdateState, CHECKING, FAILED, LATEST, UPDATED, UserScriptsModel, NotAScript (+12 more)

### Community 2 - "PushReceiver.kt"
Cohesion: 0.17
Nodes (4): PushDelivery, WebChromeClient, WebViewClient, PushReceiver

### Community 4 - "AppsWidget.kt"
Cohesion: 0.06
Nodes (13): AppsWidget, AppsWidgetService, Entry, Factory, OpenAppActivity, AppUsage, Installer, InstallEvent (+5 more)

### Community 5 - "Readability.js"
Cohesion: 0.09
Nodes (54): _clean(), _cleanClasses(), _cleanConditionally(), _cleanHeaders(), _cleanMatchedNodes(), _cleanStyles(), _everyNode(), _fixLazyImages() (+46 more)

### Community 7 - "PopupHost.kt"
Cohesion: 0.06
Nodes (9): Task 3: First paint, progress, and error loading, PageLoading, PopupHost, WebChromeClient, WebViewClient, WebViewClient, PageRefreshLayout, ShellWebView (+1 more)

### Community 8 - "ErrorScreen.kt"
Cohesion: 0.10
Nodes (12): ErrorScreen, Kind, HTTP_404, HTTP_4XX, HTTP_5XX, HTTP_DENIED, NOT_FOUND, OFFLINE (+4 more)

### Community 9 - ".restore"
Cohesion: 0.09
Nodes (10): AppOrder, AppSiteData, Cert, Data, Permission, Backups, RestoreResult, KeyConflict (+2 more)

### Community 11 - "ManagerController"
Cohesion: 0.09
Nodes (7): AppLauncher, AppCard(), AppMenu(), AppTile(), StatusLine(), EditState, ManagerController

### Community 12 - "Activity"
Cohesion: 0.18
Nodes (3): AppLock, ActivityLifecycleCallbacks, AuthenticationCallback

### Community 16 - "AdBlockScreen.kt"
Cohesion: 0.11
Nodes (10): AdBlockNav, AdBlockScreen(), ago(), ListChoice(), packLabel(), Preset, AGGRESSIVE, EXTREME (+2 more)

### Community 17 - "AppRecord"
Cohesion: 0.13
Nodes (10): AppRecord, backgroundShows(), Field, IconCutout, IconShape, MenuStyle, PullAction, siteChanges() (+2 more)

### Community 18 - "AdFilters"
Cohesion: 0.18
Nodes (5): AdFilters, Address, Hide, NetRule, PageException

### Community 19 - "ManagerController.kt"
Cohesion: 0.09
Nodes (12): AppIcon(), PendingCard(), SharedLinkDialog(), AppRow, PendingRow, Shared, SharedLink, AppPush (+4 more)

### Community 22 - "ApkEngine.kt"
Cohesion: 0.14
Nodes (4): ApkEngine, LauncherIcon, ShellSpec, DemoApk

### Community 23 - "NotificationsScreen.kt"
Cohesion: 0.13
Nodes (3): ago(), Choice(), statusLine()

### Community 24 - "with"
Cohesion: 0.05
Nodes (47): default, description, required, GH_TOKEN, TAG, api_levels, tag, env (+39 more)

### Community 29 - "net.wzmn.wrappli.yml"
Cohesion: 0.12
Nodes (15): AuthorName, AuthorWebSite, AutoName, AutoUpdateMode, Binaries, Categories, Changelog, CurrentVersion (+7 more)

### Community 32 - "AdBlock.kt"
Cohesion: 0.29
Nodes (10): catalogFile(), dir(), domainsFile(), Entry, filtersFile(), isOn(), load(), prefs() (+2 more)

### Community 33 - "ConnectionProblems"
Cohesion: 0.08
Nodes (5): ConnectionProblems, Trusted, SiteDataProvider, TextAndZoom, OnSeekBarChangeListener

### Community 34 - ".parseObject"
Cohesion: 0.15
Nodes (3): AppStore, PendingUpdate, AppRecordJsonTest

### Community 39 - "OtherAppLinks.kt"
Cohesion: 0.16
Nodes (6): Choice, choices(), mode(), prefs(), set(), setMode()

### Community 40 - "LinkChoices"
Cohesion: 0.19
Nodes (6): LinkApproval, State, NOT_IN_APP, OFF, ON, LinkChoices

### Community 41 - "SiteFetcher.kt"
Cohesion: 0.06
Nodes (13): FetchedSite, SiteFetcher, NoAnswer, Read, Source, Step, Identity, HtmlPageReader (+5 more)

### Community 42 - "Reader.kt"
Cohesion: 0.19
Nodes (4): Ad blocking, reader view, zoom, Reader, ReaderActivity, WebViewClient

### Community 43 - "HeaderBar"
Cohesion: 0.13
Nodes (5): HeaderBar, Toggle, PageMenu, Item, Quick

### Community 46 - ".parse"
Cohesion: 0.14
Nodes (5): DraftScreen(), Draft, appColors(), CssColor, CssColorTest

### Community 47 - "ShellInsets.kt"
Cohesion: 0.08
Nodes (23): Completion check, File map, Global Constraints, Native App Shell Implementation Plan, Review Focus, Task 1: Back behavior and shell CI, Task 2: Edge-to-edge, bars, and keyboard, Task 4: Compact chrome, transitions, and regression pass (+15 more)

### Community 53 - "with"
Cohesion: 0.15
Nodes (13): with, api-level, arch, disable-animations, distribution, if-no-files-found, java-version, key (+5 more)

### Community 54 - "PushListenerService.kt"
Cohesion: 0.15
Nodes (3): Push notifications, PushDistributorLegacyReceiver, PushDistributorReceiver

### Community 55 - "steps"
Cohesion: 0.17
Nodes (12): GH_TOKEN, WRAPPLI_KEYSTORE_PASSWORD, publish, env, if, runs-on, steps, env (+4 more)

### Community 59 - "steps"
Cohesion: 0.09
Nodes (22): concurrency, cancel-in-progress, group, if, runs-on, steps, WRAPPLI_KEYSTORE_PASSWORD, jobs (+14 more)

### Community 61 - ".remember"
Cohesion: 0.33
Nodes (6): ActionCard(), HomeScreen(), livePushApps(), NotificationsCard(), PasswordDialog(), PasswordField()

### Community 62 - "PushListenerService"
Cohesion: 0.18
Nodes (3): LegacyPushNames, PushBootReceiver, PushListenerService

### Community 64 - ".read"
Cohesion: 0.27
Nodes (5): BackupFile, Contents, NotABackup, WrongPassword, BackupFileTest

### Community 65 - "ManagerLink"
Cohesion: 0.12
Nodes (3): AdBlocker, Lists, ManagerLink

### Community 66 - "WebPushCrypto"
Cohesion: 0.24
Nodes (3): WebPushCrypto, Keys, WebPushCryptoTest

### Community 67 - "SettingsPage"
Cohesion: 0.15
Nodes (12): SettingsPage, ADVANCED, BEHAVIOR, DETAILS, ICON, LOOK, MAIN, MEDIA (+4 more)

### Community 71 - "MozillaPush.kt"
Cohesion: 0.20
Nodes (6): Connection, CONNECTED, CONNECTING, OFF, WAITING, Registration

### Community 72 - "MediaWatch.kt"
Cohesion: 0.21
Nodes (3): MediaWatch, WebMessageCallback, State

### Community 75 - "SitePermissions"
Cohesion: 0.14
Nodes (7): SitePermissions, Kind, CAMERA, LOCATION, MICROPHONE, NOTIFICATIONS, PROTECTED_MEDIA

### Community 78 - "WebPageReader.kt"
Cohesion: 0.06
Nodes (11): WebIconRasterizer, WebViewClient, IconRasterScript, Result, Failed, Pending, Png, Parser (+3 more)

### Community 81 - "Model.kt"
Cohesion: 0.33
Nodes (8): IconRef, IconSource, APPLE_TOUCH, FAVICON, LINK, MANIFEST, ManifestShortcut, WebManifest

### Community 82 - ".parse"
Cohesion: 0.25
Nodes (3): Urls, Sizes, WebManifestParser

### Community 85 - ".resolve"
Cohesion: 0.21
Nodes (4): PageInfo, RawLink, SiteMetadataResolver, SiteMetadataResolverTest

### Community 86 - "BackgroundRead.kt"
Cohesion: 0.24
Nodes (3): BackgroundRead, WebViewClient, ReadSiteReceiver

### Community 87 - "DomainSet"
Cohesion: 0.16
Nodes (3): DomainSet, Builder, DomainSetTest

### Community 90 - "LinkHandler"
Cohesion: 0.24
Nodes (3): AppSettingsState, AppLinks, LinkHandler

### Community 91 - ".onCreate"
Cohesion: 0.24
Nodes (4): PushSetupActivity, Step, ASK, BATTERY_REFUSED

### Community 95 - "Native feel for generated Android apps"
Cohesion: 0.14
Nodes (13): Approaches, Goals and boundaries, Implementation areas, Insets, bars, and keyboard, Intent, Loading and errors, Native feel for generated Android apps, Navigation and Back (+5 more)

### Community 104 - "Wrappli"
Cohesion: 0.20
Nodes (10): Features, For developers, Install, License, Screenshots, The APK is built from this code, The signing key: back it up, What these apps are not (+2 more)

### Community 105 - "release.yml"
Cohesion: 0.18
Nodes (10): concurrency, cancel-in-progress, group, jobs, name, on, workflow_dispatch, permissions (+2 more)

### Community 107 - "Developing Wrappli"
Cohesion: 0.22
Nodes (9): Build, Conventions, Developing Wrappli, How an app is made, Manager and apps talking, Modules, Tests, The idea (+1 more)

### Community 108 - "with"
Cohesion: 0.22
Nodes (9): with, api-level, arch, disable-animations, key, path, restore-keys, script (+1 more)

### Community 109 - "README.md"
Cohesion: 0.36
Nodes (3): Before your first pull request: the contributor agreement, Contributing, Practical notes

### Community 111 - "Builds"
Cohesion: 0.25
Nodes (8): Builds, commit, gradle, prebuild, subdir, sudo, versionCode, versionName

### Community 112 - "SiteMetadata"
Cohesion: 0.27
Nodes (3): SiteReports, Report, SiteMetadata

### Community 114 - "Releasing Wrappli"
Cohesion: 0.25
Nodes (8): Accrescent, Every release, F-Droid, Obtainium, One-time GitHub setup, Releasing Wrappli, This fork's package name, Why the signature matters more than usual

### Community 115 - "Review Focus"
Cohesion: 0.29
Nodes (6): GitHub Release Implementation Plan, Global Constraints, Review Focus, Task 1: Bootstrap the signing key, Task 2: Build and publish from Actions, Task 3: User instructions and final verification

### Community 118 - "GitHub release design"
Cohesion: 0.40
Nodes (4): GitHub release design, One-time setup, Releases, Risks and recovery

### Community 119 - "Licensing"
Cohesion: 0.40
Nodes (5): 1. GNU GPL v3.0 or later — free, 2. Commercial license — on request, Licensing, Third-party code, Why both

### Community 126 - "check.yml"
Cohesion: 0.18
Nodes (8): check-app-id.sh script, install-released-apk.sh script, runs-on, jobs, build, name, permissions, contents

### Community 129 - "emulator"
Cohesion: 0.29
Nodes (7): needs, runs-on, strategy, emulator, api-level, fail-fast, matrix

### Community 133 - "steps"
Cohesion: 0.53
Nodes (6): steps, steps, if, name, run, uses

### Community 135 - "Edge"
Cohesion: 0.40
Nodes (5): Edge, BOTTOM, LEFT, RIGHT, TOP

### Community 140 - "on"
Cohesion: 0.40
Nodes (5): on, pull_request, push, workflow_dispatch, branches

## Knowledge Gaps
- **58 isolated node(s):** `GRADLE_USER_HOME`, `RECOMMENDED`, `LIGHT`, `AGGRESSIVE`, `EXTREME` (+53 more)
  These have ≤1 connection - possible missing edges or undocumented components. (Counts symbols only; 509 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **77 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `MainActivity` connect `MainActivity` to `SiteActions`, `.onBackPressed`, `PopupHost.kt`, `ErrorScreen.kt`, `MenuTab`, `WebView`, `ConnectionProblems`, `OtherAddresses.kt`, `HeaderBar`, `android`, `OtherApps.kt`, `FindInPage.kt`, `ShellUiSmokeTest.kt`, `ManagerLink`, `MetadataReporter.kt`, `MediaWatch.kt`, `SitePermissions`, `ShellConfig`, `AppLanguage.kt`, `AppUpdates`, `shell/MainActivity.kt`, `.onNewIntent`, `Native feel for generated Android apps`, `HostPatterns`, `Downloads`, `uri`?**
  _High betweenness centrality (0.166) - this node is a cross-community bridge._
- **Are the 5 inferred relationships involving `MainActivity` (e.g. with `ConnectionProblems` and `Downloads`) actually correct?**
  _`MainActivity` has 5 INFERRED edges - model-reasoned connections that need verification._
- **What connects `GRADLE_USER_HOME`, `RECOMMENDED`, `LIGHT` to the rest of the system?**
  _58 weakly-connected nodes found - possible documentation gaps or missing edges._
- **Should `UserScriptsModel` be split into smaller, more focused modules?**
  _Cohesion score 0.05789009697325889 - nodes in this community are weakly interconnected._
- **Why does `Developing Wrappli` connect `Developing Wrappli` to `Reader.kt`, `README.md`, `PushListenerService.kt`?**
  _High betweenness centrality (0.057) - this node is a cross-community bridge._
- **Are the 3 inferred relationships involving `ManagerController` (e.g. with `.onCreate()` and `UserScriptsModel`) actually correct?**
  _`ManagerController` has 3 INFERRED edges - model-reasoned connections that need verification._
- **Should `AppsWidget.kt` be split into smaller, more focused modules?**
  _Cohesion score 0.05552617662612375 - nodes in this community are weakly interconnected._