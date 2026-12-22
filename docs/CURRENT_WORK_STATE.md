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
- EIRS checker and its tests: **passed** in GitHub Actions run `51120651132` on exact code/test SHA `65086af5d209b2ed6428f3d73863509debfdc8ae`. Both validation and unit-test steps completed successfully. The later `1dab7ac...` commit only updated this handoff document; it did not change checker/test code.
- Existing Android/Go Check workflow run `51120751216` was pending on handoff SHA `1dab7ac...` at last inspection; do not claim it passed.
- Android unit tests/build and Go checks have not yet been confirmed for the final handoff SHA.
- Device, playback, audio-output, visual, provider and production verification: not run.
- No deployment, release signing, merge, app code, dependencies, secrets or backend changes authorized or performed.

## Latest implementation handoff — 22 December 2026

- Ten files added: three operating prompts, task capsule, empty evidence ledger, append-only problem-solving log, current handoff, Python checker, Python unit tests and GitHub Actions workflow.
- All ten files were fetched back from GitHub after creation; stored contents and blob SHAs were confirmed.
- Draft PR #2: https://github.com/hk1911369-eng/BitChord/pull/2 — open, draft, unmerged; base `main` at `7fea3d11b6e76d142ff78ce36fd24034c820cac0`.
- EIRS workflow run `51120651132` completed successfully. GitHub's job readback confirms both `Validate task capsule and evidence ledger` and `Test EIRS validation rules` passed on SHA `65086af5...`.
- A later handoff-only commit advanced the PR head to `1dab7ac12467bb7265897fc8fc76441e3a0293bf`; its general Check workflow run `51120751216` was pending at last inspection.
- No evidence-ledger record was added: the current ledger remains empty until a fresh evidence record can be bound to the final candidate SHA and fully recorded.

## Next single action

Refresh Check run `51120751216` on the current PR head. If it fails, inspect the job logs and repair only this task's allowed files; if it passes, read back the final handoff and keep the evidence ledger tied to exact observed SHAs.
