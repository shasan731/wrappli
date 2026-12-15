# GitHub Release Implementation Plan

> **For agentic workers:** REQUIRED SUB-SKILL: Use superpowers:executing-plans to implement this plan task-by-task.

**Goal:** Publish a signed, updateable Wrappli APK from `shasan731/wrappli` with a signing key created in GitHub Actions.

**Architecture:** A one-time manual workflow creates and encrypts a persistent key. A second manual workflow decrypts it, builds in the pinned container, and publishes a release. Existing verification is dispatched after publication.

**Tech Stack:** GitHub Actions, JDK 21 keytool, OpenSSL, Gradle, Android apksigner, GitHub CLI.

**Spec:** `docs/superpowers/specs/2026-12-15-github-release-design.md`

## Global Constraints

- Key generation and all builds, signing, and publishing run in GitHub Actions.
- The plaintext keystore is never committed or uploaded as an artifact.
- A single key must sign every release in this fork.
- Preserve the existing local properties-file build option and unsigned verification build.

## Review Focus

- A missing or weak password must stop bootstrap before key generation.
- A second bootstrap must not replace the original key.
- A missing or incorrect password must stop release before publication.
- A reused version must not replace a published release.
- Verification must run even when the release was created with `GITHUB_TOKEN`.

---

### Task 1: Bootstrap the signing key

**Files:** Create `.github/workflows/bootstrap-signing.yml`; update `.gitignore`.

- [ ] Add a manual workflow with `contents: write` limited to this fork and its default branch. Guard against an existing encrypted key, validate password length, generate a PKCS12 key with keytool, encrypt it with OpenSSL PBKDF2, and commit only the ciphertext.
- [ ] Check the workflow YAML and shell syntax. Push to GitHub and run only after the owner sets the password secret. Record the certificate fingerprint from the run.

### Task 2: Build and publish from Actions

**Files:** Create `.github/workflows/release.yml`; modify `manager/build.gradle.kts`, `.github/workflows/verify-release.yml`.

- [ ] Extend signing configuration to read a keystore file and password from environment variables, preserving the local properties fallback and unsigned builds.
- [ ] Add a manual release workflow that decrypts the key, builds in `docker/builder.Containerfile`, checks `apksigner`, publishes the versioned APK in this fork, and dispatches Verify release.
- [ ] Push, then inspect Actions build and release results. Do not publish until the key setup has succeeded.

### Task 3: User instructions and final verification

**Files:** Modify `README.md`, `docs/RELEASING.md`.

- [ ] Update install and release links to this fork, explain the one-time secret and GitHub workflow, and document backup/recovery.
- [ ] Confirm the published APK can be downloaded from the fork's Release page and Verify release passes. Record the SHA-256 and signing fingerprint.
