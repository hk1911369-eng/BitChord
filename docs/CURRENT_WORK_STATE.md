# JMT Music — CURRENT WORK STATE

**Last refreshed:** 22 December 2026 (Asia/Dhaka)  
**Canonical repository:** https://github.com/hk1911369-eng/BitChord  
**Default branch:** `main`  
**Active branch:** `feat/jmt-music-eirs-continuity`  
**Starting SHA:** `7fea3d11b6e76d142ff78ce36fd24034c820cac0`  
**Task:** `JMT-MUSIC-EIRS-FOUNDATION-001`  
**Related existing PR:** [#1 — JMT Music rebrand and Liquid Glass](https://github.com/hk1911369-eng/BitChord/pull/1), open/draft/unmerged; do not modify it.

## Objective

Port JMT Academy's repository-backed continuity and problem-solving discipline to JMT Music: resumable handoffs, task boundaries, evidence records, failure analysis and GO/NO-GO gates. This is repository workflow infrastructure, not a self-training model and not an app feature.

## Initial repository facts verified

- Live default branch is `main`, at `7fea3d11b6e76d142ff78ce36fd24034c820cac0`.
- Existing Liquid Glass branch is `feature/jmt-music-rebrand-liquid-glass`, at `9a0f8c50ade2870c6250ba401a245dbacaf97ac7`.
- PR #1 remains open, draft and unmerged. Its own description says build and on-device optical validation have not been run.
- Existing CI workflow `.github/workflows/check.yml` runs Android unit tests and a dev APK build, plus backend Go build/vet/tests on PRs. The signed production release workflow is separate and must not be used as a routine PR check.
- Contributor guidance specifies JDK 17, `./gradlew testDevDebugUnitTest` and `./gradlew assembleDevDebug`.
- No JMT Music EIRS capsule, evidence ledger or problem-solving handoff existed on `main` when this task began.

## Changes planned in this task

- Resume protocol, problem-solving/learning protocol and music-specific GO/NO-GO release gate.
- Task capsule and append-only incident/lesson log.
- Evidence ledger and standard-library validation tooling.
- Secret-free pull-request workflow to validate repository EIRS metadata.
- No application/runtime changes.

## Verification status

- Live repository and branch state inspected.
- EIRS checker and its tests: pending until files are committed and executed in a trusted checkout/CI.
- Android unit tests/build: not run for this documentation/tooling-only task.
- Device, playback, audio-output, visual, provider and production verification: not run.
- No deployment, release signing, merge, app code, dependencies, secrets or backend changes authorized or performed.

## Next single action

Implement and run the EIRS metadata checker plus unit tests, then verify its GitHub Actions run against the exact task commit and read back all handoff files.
