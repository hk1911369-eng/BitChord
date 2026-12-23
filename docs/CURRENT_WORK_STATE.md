# JMT Music — CURRENT WORK STATE

Last refreshed: 23 December 2026 (Asia/Dhaka)  
Canonical repository: https://github.com/hk1911369-eng/BitChord  
Default branch: main  
Active task branch: chore/gradle-ci-job-timeouts  
Task: JMT-MUSIC-CI-GRADLE-TIMEOUTS-001  
Base: feat/jmt-music-eirs-continuity at ba15b2a0dddf0388d52ec65bf37c0d0034dfe057  
PR #5: https://github.com/hk1911369-eng/BitChord/pull/5 — open, draft, unmerged; head aaf4a17478bd4045013e5f6117785159b70d7361.  
PR #1: open/draft/unmerged Liquid Glass/rebrand work; untouched.  
PR #2: open/draft/unmerged EIRS foundation.  
PR #3: open/draft/unmerged Local Smart Mix engine; do not merge or modify from this task.  
PR #4: open/draft/unmerged 2026–2046 roadmap.

## Current CI reliability task

Observed on PR #3 candidate SHA db8c0cf020fbc54c9e40f8dea549dbb8a940a482:
- EIRS run 51135986818 completed successfully.
- Check run 51135986775: Backend · Go job 157919081237 passed go build ./..., go vet ./..., and go test ./.... Android job 157919081917 remained in ./gradlew testDevDebugUnitTest; APK build and upload were pending.
- TV run 51135986918: Android TV job 157918927512 remained in ./gradlew :tv:assembleDevDebug; upload was pending.
- Repeated inspections did not produce terminal status or downloadable artifacts. Job-log retrieval returned BlobNotFound. No Gradle failure or root cause is confirmed.
- Workflow source inspection showed the Android and TV jobs had no explicit job-level timeout. This is a missing reliability guardrail, not proof of the cause of those stalls.

A separate, low-risk task capsule JMT-MUSIC-CI-GRADLE-TIMEOUTS-001 was created on chore/gradle-ci-job-timeouts. PR #5 is open as a draft against feat/jmt-music-eirs-continuity; it is mergeable at the current head and has no review submissions or inline review threads. It adds timeout-minutes: 45 to the Android job in .github/workflows/check.yml and the Android TV job in .github/workflows/tv.yml. Existing test/build commands, artifact names/paths, permissions, secrets handling and concurrency settings are intended to remain unchanged. The incident is documented as INC-2026-12-23-CI-001; root cause remains unknown and no reusable high-confidence lesson has been promoted.

## Smart Mix engine task — PR #3

- PR #3 remains open, draft and unmerged on feat/local-smart-mix-composer, head db8c0cf020fbc54c9e40f8dea549dbb8a940a482, base feat/jmt-music-eirs-continuity at ba15b2a0dddf0388d52ec65bf37c0d0034dfe057.
- The immutable localUri snapshot correction and Discover explanation correction plus regression test are present in source. Android test outcome for the current candidate remains unknown because the test job has not completed.
- Smart Mix remains a local engine foundation only. No Compose UI/queue integration, device verification, rendered-screen inspection, listening journey or physical audio validation has been completed.
- Do not add Smart Mix CI evidence until all required checks complete on the exact final candidate SHA. Do not begin UI integration until the engine task is verified.

## EIRS foundation and verified lessons

The repository-backed EIRS system is established: resume protocol, problem-solving protocol, music-specific GO/NO-GO gate, task capsules, append-only incident log, structured lesson index, evidence ledger and standard-library checker.

Verified lessons:
1. LESSON-CI-CONTRACT-ORDER-001 — implement/test a CLI contract before changing workflow callers.
2. LESSON-GITHUB-API-TOKEN-001 — use the workflow-provided least-privilege token for GitHub REST evidence checks.

Neither lesson establishes a Gradle root cause for the stalled Smart Mix jobs. The new CI timeout incident remains provisional until fresh workflows exercise the changed job definitions.

## Product and safety boundaries

- Preserve package com.music.bitchord, GPL-3.0 obligations, upstream attribution and signing/update continuity.
- PR #1 Liquid Glass/rebrand work remains separate and untouched.
- No direct main pushes, merge, signing, publishing, deployment or distribution without explicit owner authorization.
- No app/runtime code, playback behavior, dependency, backend, production endpoint or signing changes are in the CI timeout task.
- EIRS is repository-backed retrieval/process improvement, not model retraining or guaranteed autonomous learning.

## Next action

Create/inspect the focused PR for chore/gradle-ci-job-timeouts. Verify the exact changed paths and read back both workflow files and the task capsule. Then inspect fresh EIRS, Check and TV workflow results on the exact PR head SHA. Confirm both jobs contain the 45-minute bound; do not claim the timeout has been exercised unless a run actually reaches the limit. Keep PR #3's Smart Mix GO/NO-GO on HOLD until its own exact-SHA Android tests, Android APK build, Go checks and TV APK build finish successfully.

## Live recovery addendum — 23 December 2026 (exact-head CI progress)

- Live PR recovery confirms PR #5 remains open, draft and unmerged on `chore/gradle-ci-job-timeouts`, exact head `f74a99b337066e9d0d412d6f12f124854d79e85e`, base PR #2 at `ba15b2a0dddf0388d52ec65bf37c0d0034dfe057`. Its changed paths are exactly the two workflow files, this handoff, the CI task capsule and the append-only problem-solving log. No submitted reviews or inline review threads.
- Readback of both workflow files confirms job-level `timeout-minutes: 45` on Android and Android TV. Diff inspection confirms the only workflow changes are those two timeout lines; existing Gradle commands, artifact names/paths, permissions, secrets handling and concurrency are unchanged.
- PR #5 exact-head EIRS run `51136958654` completed successfully. Check run `51136958444`: Backend Go job `157922433118` passed `go build ./...`, `go vet ./...` and `go test ./...`; Android job `157922432148` remained in `Tests`, with APK build/upload pending at last inspection. TV run `51136958422`: Android TV job `157922431036` remained in `Build the TV dev APK`, upload pending. Neither job had reached a terminal state; no artifacts were listed. The configured timeout has not yet been demonstrated as enforced.
- PR #3 remains open, draft and unmerged at exact head `db8c0cf020fbc54c9e40f8dea549dbb8a940a482`, with no submitted reviews or inline review threads. Its EIRS run `51135986818` passed. Check run `51135986775`: Go build/vet/test passed; Android unit-test step completed successfully and the Android dev APK build remained in progress. TV run `51135986918` completed successfully and uploaded artifact `bitchord-tv-dev-debug` (artifact ID `17578774247`, SHA-256 `345fbbfbb047b5daea75faaa50ac6fd1997b82f32f9cb5ce657129017cee89df`). The Android APK artifact is not yet available.
- Smart Mix source and test files were read back on PR #3. The regression `zeroPlayCountWithLastPlayedTimestampIsNotDescribedAsUnheard` is present, but only the Android unit-test step completion is confirmed; do not claim the entire Check workflow or APK build has passed.
- Job-log downloads for the two active PR #5 jobs returned `BlobNotFound`; no Gradle failure or root cause is established. The 45-minute timeout is a guardrail, not a diagnosis.
- The exact workflow runs above began at `2026-12-22T18:26:59Z` (PR #3) and `2026-12-22T18:31:27Z` (PR #5). At local observation `2026-12-23T00:35:59+06:00`, they were still within the configured 45-minute window; therefore timeout enforcement is not yet testable from these observations.
- Mandatory EIRS resume prompt, problem-solving protocol, GO/NO-GO gate, task capsule, evidence ledger, lesson index and incident log were inspected. Existing verified lessons concern CI CLI contract ordering and authenticated GitHub API calls; neither explains Gradle build duration. The prescribed local Python EIRS commands could not be executed in this GitHub-connector-only environment.
- PR #1 Liquid Glass/rebrand remains untouched. No merge, signing, release, deployment or distribution was performed.

Next action: continue polling the exact PR #5 and PR #3 workflows without moving either candidate SHA. Require PR #5 Android tests/dev APK and TV APK build to finish before evaluating the timeout task; if they finish before 45 minutes, record the timeout as configured but unexercised. For PR #3, require the Android dev APK build/upload to finish on exact SHA `db8c0cf020fbc54c9e40f8dea549dbb8a940a482`. Only after the complete required checks pass on that exact SHA may the evidence ledger be updated and the Smart Mix engine task be closed. Then open a separate task capsule for Compose Smart Mix UI and playback-queue integration. Keep GO/NO-GO on HOLD; do not merge or release.


## EIRS + CI timeout dependency bridge — 24 December 2026

- PR #5 is now stacked on PR #11's canonical EIRS repair branch. The merge preserves the existing 45-minute job-level timeouts in `.github/workflows/check.yml` and `.github/workflows/tv.yml`; no test/build commands, artifact names, permissions or secrets handling changed.
- PR #11 head `d5613a8c0aca22aa678f49918f6f86d32c70d19f` is the second parent of this merge. The EIRS script/tests, canonical resume prompt, identity task capsule and plan are inherited from PR #11. PR #5's active root capsule remains the CI-timeout task and now uses `hk1911369-eng/JMT-Music`.
- Earlier PR #5 candidate `d0909611dfdd2ae43153788df1088cab708fe8fb` had EIRS run `51138105033`, Check run `51138105060` and TV run `51138104893` all successful; these are prior-candidate evidence, not verification of this merged head. The 45-minute timeout has not been observed firing.
- Intended downstream stack is now PR #2 → PR #11 (EIRS) → PR #5 (CI timeouts) → PR #3 (Smart Mix engine) → PR #7 (Smart Mix UI). No main changes or merges.

Next action: retarget PR #5 to PR #11, retarget PR #3 to PR #5, and merge this base into PR #3 and PR #7 while preserving their task capsules and source diffs. Verify fresh workflows on exact heads.
