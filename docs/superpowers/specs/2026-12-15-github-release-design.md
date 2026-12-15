# GitHub release design

Wrappli's first public APK comes from `shasan731/wrappli` and every later update uses the same release signing key. The owner will never create or handle the key on a local machine. GitHub Actions will build, sign, publish, and verify the APK.

## One-time setup

The owner stores a long random password in the repository Actions secret `WRAPPLI_KEYSTORE_PASSWORD` and keeps a backup of that password. A manually dispatched bootstrap workflow on the default branch checks the secret, generates a PKCS12 Android key on a GitHub runner, encrypts the key with AES-256 and PBKDF2, and commits only the encrypted file. It reports the certificate fingerprint. The plaintext key exists only on the ephemeral runner. The workflow refuses to replace an existing encrypted key.

## Releases

A manually dispatched release workflow checks out the default branch, decrypts the committed key into temporary runner storage, builds the manager APK in the pinned builder container, verifies its signature, and publishes `wrappli-<versionName>.apk` as a GitHub Release in this fork. It rejects an absent key, absent password, or reused version tag. The workflow then dispatches the existing independent release verification workflow for the new tag. The manager's on-device key for generated website apps remains separate and unchanged.

README and release instructions point users to this fork. No release APK is built or signed locally. The first public release requires the secret to be present before bootstrap and release can run.

## Risks and recovery

The encrypted key is public, so the password must be high entropy. Losing both the password backup and GitHub's secret makes future compatible updates impossible. Keep a copy of the encrypted file and the password separately. Rotation of the release key after publication is outside this first-release flow.
