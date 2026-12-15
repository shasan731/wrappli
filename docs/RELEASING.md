# Releasing Wrappli

Channels, in order: **GitHub Releases** (Obtainium) → **F-Droid** (with reproducible builds) →
**Accrescent**. All three should ship the *same* signed APK, so users can move between them.

## Why the signature matters more than usual

Users can only update Wrappli with an APK signed by the same key. On top of that, Wrappli keeps the
on-device key that signs all of the user's apps in its own private storage. If a user installs a
differently-signed Wrappli, they must uninstall the old one first — and with it goes that key, so
**none of their apps can be updated again**. Therefore:

- One release key, kept safe and backed up, used for every channel.
- F-Droid must publish *our* signed APK (reproducible build), not one signed with F-Droid's key.

## This fork's package name

This fork publishes Wrappli as `io.github.shasan731.wrappli`, not upstream's `net.wzmn.wrappli`.
Upstream's APKs with that name are signed with upstream's key; the same name under this fork's key
looks like a repackaged copy of that app, so Play Protect blocks it as harmful and phones refuse
it ("App not installed") even after "Install anyway". The emulators in CI have no Play Protect and
install it anyway, so `.github/scripts/check-app-id.sh` fails the check and release workflows if
the name ever goes back to upstream's. Generated apps find the manager through the `<queries>` in
`shell/src/main/AndroidManifest.xml`, which must list the same name.

## One-time GitHub setup

1. In this fork, open **Settings → Secrets and variables → Actions**. Add a repository secret named
   `WRAPPLI_KEYSTORE_PASSWORD` with at least 32 random characters. Back up this password privately;
   GitHub does not show it again.
2. On the default `master` branch, open **Actions → Create release signing key → Run workflow**.
   GitHub generates the signing key on its runner and commits only `signing/wrappli-release.p12.enc`,
   encrypted using the password secret. The plaintext key is never committed or uploaded. The run
   summary shows the signing certificate SHA-256. Back up the encrypted file separately from the
   password. The workflow refuses to create a second key over the first.

The password is necessary because GitHub Actions cannot automatically save its newly generated key
as a repository secret. The encrypted file and password together preserve the signing identity
for every future update.

## Every release

1. In code, increment `versionCode` and set `versionName` in `manager/build.gradle.kts`. Add
   `fastlane/metadata/android/en-US/changelogs/<versionCode>.txt` (at most 500 characters).
2. After GitHub Actions checks pass on `master`, open **Actions → Publish Wrappli APK → Run workflow**.
   The workflow decrypts the key only on its ephemeral runner, builds and signs the manager APK in
   the pinned container, checks its signature, and publishes `wrappli-<versionName>.apk` under
   [this fork's Releases](https://github.com/shasan731/wrappli/releases).
3. The workflow dispatches **Verify release**. This independently rebuilds the tag without the
   signing key, checks that the released APK is the same build plus its signature, and attests it.
   Check that run before sharing the APK. To inspect an attestation:

   ```
   gh attestation verify wrappli-<version>.apk --repo shasan731/wrappli
   ```

Keep separate backups of the password and encrypted key. If either is lost from GitHub and all
backups, installed Wrappli users cannot receive compatible updates; reinstalling under a new key
also loses the app-signing keys Wrappli keeps for their generated apps. The older local
`WRAPPLI_KEYSTORE` properties-file option remains for development; public releases use GitHub
Actions only.

## Obtainium

Users add `https://github.com/shasan731/wrappli`. Obtainium picks the APK from the latest release.

## F-Droid

1. The metadata F-Droid shows lives in this repository: `fastlane/metadata/android/` (title,
   descriptions, changelogs, icon; screenshots go in `images/phoneScreenshots/`).
2. Open a merge request to [fdroiddata](https://gitlab.com/fdroid/fdroiddata) adding
   `metadata/net.wzmn.wrappli.yml`; the draft is [`docs/fdroid/net.wzmn.wrappli.yml`](fdroid/net.wzmn.wrappli.yml).
3. Things F-Droid reviewers will check, and where we stand:
   - Free license (GPL-3.0-or-later) and free dependencies only: yes (see `LICENSING.md`).
   - No Google Play Services, Firebase, analytics, trackers: none.
   - Builds from source with Gradle: yes. The manager build first builds the `shell` template and
     embeds it; nothing prebuilt is committed.
   - `REQUEST_INSTALL_PACKAGES` / `REQUEST_DELETE_PACKAGES`: needed, it is the app's purpose (as in
     other F-Droid apps that install APKs).
   - Possible anti-feature discussion: none expected.
4. Reproducible builds settings already in place: pinned versions (`gradle/libs.versions.toml`,
   Gradle wrapper with checksum), `vcsInfo` off, dependency-info block off, fixed zip timestamps
   in the engine.

## Accrescent

Accrescent installs from APK sets made from an Android App Bundle (`bundleRelease` + bundletool),
signed with the same release key. To do when we get there:

```
scripts/gradle :manager:bundleRelease
```

then follow Accrescent's developer console instructions for uploading the APK set.
