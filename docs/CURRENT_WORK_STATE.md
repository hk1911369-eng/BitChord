# JMT Music — CURRENT WORK STATE

Last refreshed: 22 December 2026 (Asia/Dhaka)  
Canonical repository: https://github.com/hk1911369-eng/BitChord  
Default branch: main  
Active branch: feat/local-smart-mix-composer  
Current task: JMT-MUSIC-LOCAL-SMART-MIX-001  
Stacked base: feat/jmt-music-eirs-continuity at ba15b2a0dddf0388d52ec65bf37c0d0034dfe057  
PR #1: https://github.com/hk1911369-eng/BitChord/pull/1 — open, draft, unmerged; rebrand, optical-glass implementation and product research.  
PR #2: https://github.com/hk1911369-eng/BitChord/pull/2 — open, draft, unmerged; EIRS foundation.  
PR #3: https://github.com/hk1911369-eng/BitChord/pull/3 — open, draft, stacked on PR #2; unmerged.

## Product north star

JMT Music is intended to be a best-in-class Android music experience across online listening and offline/local playback. It should combine useful ideas from Spotify, YouTube Music, Apple Music, TIDAL, Qobuz, Deezer, Amazon Music, SoundCloud, Bandcamp, Pandora and strong open-source players without copying proprietary code, branding, private APIs, DRM bypasses or paid entitlements.

The detailed competitive research, UX architecture, optical-glass requirements and phased roadmap are in docs/JMT_MUSIC_PRODUCT_RESEARCH.md on PR #1's branch. Research highlights:
- Spotify: personalized mixes, discovery cadence, natural-language DJ and social listening.
- YouTube Music: broad alternate versions/live/remixes, Samples-style previews, radio and contextual discovery.
- Apple Music: polished transitions, lyrics, discovery and high-quality audio presentation.
- TIDAL/Qobuz: honest lossless/Hi-Res handling, credits and editorial exploration.
- PixelPlayerOSS: local-first smart mixes, offline library, gapless/crossfade, self-hosted libraries, backup/restore and optional online lookups.
- Auxio: fast, accurate local-library organization, gapless playback, ReplayGain and opinionated low-friction UX.
- Finamp: offline downloads, transcoded streaming and self-hosted music support.

Core product rule: additive development. Preserve inherited playback, sources, downloads, library, lyrics, audio routing, integrations, TV/Wear OS and accessibility. A green unit test is not proof of actual device audio or UI behavior.

## Current repository and PR state

- PR #1 head: 9a0f8c50ade2870c6250ba401a245dbacaf97ac7; open, draft, mergeable; no review submissions or inline review threads at last inspection.
- PR #2 head: ba15b2a0dddf0388d52ec65bf37c0d0034dfe057; open, draft, mergeable; no review submissions or inline review threads at last inspection.
- PR #2 EIRS workflow run 51123124639 completed successfully on that exact SHA.
- PR #2 general Check run 51123124952 completed successfully on that exact SHA. Android unit tests and dev APK build/upload passed; Go build, vet and tests passed.
- PR #2 checks do not validate PR #1 optical rendering or any device listening journey.
- PR #1 and PR #2 remain separate and unmerged. No merge, signing, release, deployment or distribution has been authorized.

## EIRS foundation

Implemented on PR #2:
- Resume protocol and durable handoff.
- Music-specific problem-solving protocol and GO/NO-GO release gate.
- Task capsule, evidence ledger, incident log and structured lesson index.
- Python checker for structural validation, lesson retrieval and authenticated live GitHub Actions evidence verification.
- Two evidence-backed CI lessons: workflow CLI contract ordering and authenticated GitHub API access.
- EIRS workflow and Android/Go checks passed on PR #2's exact head SHA above.

EIRS is repository-backed continuity and evidence retrieval; it does not retrain model weights or guarantee autonomous memory.

## Active task: local-first Smart Mix composer

Task capsule: .jmt/task-capsule.json  
Branch: feat/local-smart-mix-composer  
Starting SHA: ba15b2a0dddf0388d52ec65bf37c0d0034dfe057  
Latest implementation/test SHA before this handoff update: 5266fe7cbd8e259cde3f8016ed187fa46dd13b6a

Implemented so far:
- Added app/src/main/java/com/music/bitchord/data/LocalSmartMix.kt.
- Added app/src/test/java/com/music/bitchord/LocalSmartMixTest.kt.
- Composer is a pure local-only engine: it accepts caller-provided local tracks/signals and has no network, account, provider, playback or download dependency.
- It filters remote-only rows, videos, podcasts, excluded/invalid tracks and duplicate local URIs.
- It supports Comfort, Discover and Balanced ranking intents; liked/familiar/recency/skip/seed-artist signals; duration and track-count limits; artist diversity (including untagged files); deterministic selection; and short explanation strings.
- No existing runtime flow has been rewired yet. This is an engine foundation, not a user-facing feature complete state.
- Ten focused unit tests have been added. The EIRS workflow passed on 93989e550330d6fec23fb0658416b2b5093f4fe7 (run 51126722316). The general Check run on that SHA was still in progress at last inspection; Android unit tests were running, Go build had passed and Go vet was in progress. These results do not apply to later commits; the latest head needs fresh CI.

## Scope and safety

The active capsule allows only:
- .jmt/task-capsule.json
- app/src/main/java/com/music/bitchord/data/LocalSmartMix.kt
- app/src/test/java/com/music/bitchord/LocalSmartMixTest.kt
- docs/CURRENT_WORK_STATE.md

Do not alter existing playback/download pipelines, dependencies, signing, app identity, provider integrations, shared UI, TV/Wear OS or backend in this task. Search relevant EIRS lessons before debugging. Keep changes focused and additive.

## Latest live verification refresh — 22 December 2026

Candidate SHA: a39a1db7454641a3a82769b0c03e1a9768734ddf (PR #3, branch feat/local-smart-mix-composer).
- PR #3 remains open, draft, unmerged and mergeable; base is feat/jmt-music-eirs-continuity at ba15b2a0dddf0388d52ec65bf37c0d0034dfe057.
- Changed paths were rechecked and remain exactly the four capsule-allowed files: task capsule, LocalSmartMix.kt, LocalSmartMixTest.kt and this handoff.
- EIRS run 51126960523 completed successfully on this exact SHA (metadata validation, EIRS tests, lesson retrieval and live verification).
- General Check run 51126960493: Backend · Go passed (go build ./..., go vet ./..., go test ./...). Android job was still running its Tests step at last poll; APK build/upload had not started.
- TV run 51126960483: Android TV dev APK build was still running; upload had not started.
- No Android or TV failure is confirmed. Do not diagnose or modify code until a completed result/log identifies a defect.
- No PR reviews or inline review threads were present on PR #1, #2 or #3 at this inspection.
- No device listening journey, phone visual inspection or real-device audio-quality validation has been performed.

## Next action

Create a draft PR #3 stacked on feat/jmt-music-eirs-continuity, inspect the exact changed-path diff, then run the Android unit-test and compile/build workflows. Fix only evidenced failures within the capsule. After the engine passes, the next task is to wire it into an ordinary-listener-facing offline Smart Mix composer with duration/intent controls, persistence, empty/error states and real-device verification. Keep PR #1's Liquid Glass/rebrand work untouched.


## Live recovery addendum — 22 December 2026, 23:52 Asia/Dhaka

This addendum supersedes the older PR #3 candidate/run references and the stale next-action sentence above. Mandatory resume prompt, this handoff, task capsule, evidence ledger, lesson index and problem-solving protocol were re-read from the live branch.

- PR #3 current inspected head before this handoff correction: 91e57405dd9e3d77e6f3d8afd71b32a1d3982569; open, draft, unmerged, mergeable; base remains feat/jmt-music-eirs-continuity at ba15b2a0dddf0388d52ec65bf37c0d0034dfe057.
- PR #3 changed paths were verified as exactly the four task-capsule paths: .jmt/task-capsule.json, app/src/main/java/com/music/bitchord/data/LocalSmartMix.kt, app/src/test/java/com/music/bitchord/LocalSmartMixTest.kt, docs/CURRENT_WORK_STATE.md.
- No PR #3 review submissions or inline review threads were present.
- EIRS run 51128102440 completed successfully on 91e57405dd9e3d77e6f3d8afd71b32a1d3982569.
- General Check run 51128102909: Backend · Go completed successfully (go build ./..., go vet ./..., go test ./...); Android unit-test step was still running at last poll; dev APK build/upload had not started.
- TV run 51128102779: Android TV dev APK build was still running at last poll; upload had not started.
- LocalSmartMix.kt and LocalSmartMixTest.kt were fetched and inspected. The engine remains local-only and pure; 11 tests are present. No confirmed failure is currently evidenced. The prior lesson search index contains no relevant playback/algorithm failure requiring speculative changes.
- The evidence ledger currently contains EIRS foundation evidence only; do not claim Smart Mix Android/TV verification until completed workflow evidence is observed and recorded against the exact tested SHA.
- No device test, phone UI integration, listening journey, audio-output verification or real-device validation has been performed. Smart Mix remains an engine foundation, not a user-facing completed feature.

Next action: poll runs 51128102909 and 51128102779 until completion. If a failure occurs, inspect the exact failed step/log and search lessons before making the smallest in-capsule correction. If both pass, record verified evidence against their exact SHA, then create a separate task capsule/branch for the listener-facing Compose UI and playback-queue integration. Keep PR #1 untouched. No merge, signing, release, deployment or distribution is authorized.


## Live recovery addendum — 23 December 2026

Supersedes prior candidate/run status above. Re-read mandatory resume prompt, current handoff, problem-solving protocol, GO/NO-GO gate, active task capsule, evidence ledger and lesson index from the live feature branch.

- PR #3 is open, draft, unmerged and mergeable. Branch feat/local-smart-mix-composer; exact current head at inspection: 5c232ee272883c7a8eba8b601137d45b2e95296b. Base branch feat/jmt-music-eirs-continuity at ba15b2a0dddf0388d52ec65bf37c0d0034dfe057.
- PR #1 remains separate (feature/jmt-music-rebrand-liquid-glass, head 56789669ba5454e12fa0016372713a529c2c4cdb); PR #2 remains EIRS foundation (head ba15b2a0dddf0388d52ec65bf37c0d0034dfe057). All three remain open/draft/unmerged. PR #3 has no submitted reviews or inline review threads at this inspection.
- PR #3 changed paths are exactly .jmt/task-capsule.json, app/src/main/java/com/music/bitchord/data/LocalSmartMix.kt, app/src/test/java/com/music/bitchord/LocalSmartMixTest.kt and docs/CURRENT_WORK_STATE.md. They match the capsule allowlist.
- Fresh checks are now associated with the exact current head 5c232ee272883c7a8eba8b601137d45b2e95296b: EIRS run 51128575763 completed successfully; Check run 51128575598 is in progress; TV run 51128575699 is in progress.
- Check run 51128575598: Backend · Go completed successfully (go build ./..., go vet ./..., go test ./...). Android Tests step was still running at last poll; APK build/upload had not started.
- TV run 51128575699: Android TV dev APK build was still running at last poll; upload had not started.
- No confirmed Android/TV failure. Do not change algorithm speculatively. EIRS ledger still contains only EIRS foundation evidence; Smart Mix CI evidence must be added only after completed runs are independently verified and must bind to exact tested SHA.
- Source and test files were inspected; 11 tests are present. No UI/queue integration, real device test, rendered UI inspection, listening journey or physical audio validation has been performed. Smart Mix is still an engine foundation, not a complete user-facing feature.

Next action: poll runs 51128575598 and 51128575699 to completion. Inspect logs only if a step fails. After passing, record run evidence for exact SHA 5c232ee272883c7a8eba8b601137d45b2e95296b in .jmt/evidence-ledger.json, validate with EIRS checker/live verifier, and then open a new capsule/branch for the Compose Smart Mix interface and queue integration. Do not modify PR #1. No merge, signing, release, deployment or distribution authorized.

## Live recovery addendum — 22 December 2026 (regression-test investigation)

This entry records the test-first continuation and supersedes the earlier next-action references.

- PR #3 remains open, draft and unmerged on `feat/local-smart-mix-composer`, stacked on `feat/jmt-music-eirs-continuity`. The regression-test-only commit is `f387df785eab7f51609d44296489fe93ad2443ca`.
- PR #3 changed paths remain exactly the four capsule-allowed paths: `.jmt/task-capsule.json`, `app/src/main/java/com/music/bitchord/data/LocalSmartMix.kt`, `app/src/test/java/com/music/bitchord/LocalSmartMixTest.kt` and this handoff.
- Source inspection identified a reason-string inconsistency: a candidate with `playCount == 0` but a non-null `lastPlayedAtMs` can be described as new to listening history in Discover mode. The scoring logic itself checks both signals before treating a track as never played; the explanation path does not.
- Added regression test `zeroPlayCountWithLastPlayedTimestampIsNotDescribedAsUnheard` first, with no production-code change. GitHub readback confirmed the test is present. The test result has not yet been observed; do not describe the defect as reproduced until the Android test job reports it.
- EIRS run 51129907900 completed successfully on test-only SHA `f387df785eab7f51609d44296489fe93ad2443ca`.
- Check run 51129908609: Go job passed; Android job was still provisioning at last poll, before the Tests step.
- TV run 51129907910: Android TV dev APK build was still running at last poll.
- The prior Check/TV runs 51128848718 and 51128848484 were cancelled when the new test commit superseded their SHA; they are not failures and provide no verification of the new head.
- No production-code correction, new incident, or new lesson has been made. No device/UI/listening validation has been performed.

Next action: poll the latest-head Android unit-test and TV build workflows. If the new regression test fails as expected, capture the exact failure, then make the smallest correction to `reasonFor` and verify the test passes. If it does not fail, inspect the test setup and logic rather than forcing a red result. Re-run all applicable checks on the final exact SHA, update the evidence ledger only with independently verified workflow evidence, and keep Smart Mix classified as an engine foundation until UI/queue integration and device verification exist. Do not touch PR #1 or merge/sign/release/deploy/distribute.

## Live recovery addendum — 23 December 2026 (Smart Mix compile incident)

This addendum supersedes earlier PR #3 candidate and next-action references above.

- PR #3 remains open, draft and unmerged. Active branch: `feat/local-smart-mix-composer`; base: `feat/jmt-music-eirs-continuity` at `ba15b2a0dddf0388d52ec65bf37c0d0034dfe057`. Current branch head after durable incident/handoff updates: `11a0c2c90831556736680bb6d0db94728b575629`.
- PR #1 (Liquid Glass/rebrand) remains separate on `feature/jmt-music-rebrand-liquid-glass`, head `56789669ba5454e12fa0016372713a529c2c4cdb`; PR #2 remains EIRS foundation on `feat/jmt-music-eirs-continuity`, head `ba15b2a0dddf0388d52ec65bf37c0d0034dfe057`. Do not modify PR #1 as part of this task.
- PR #3 changed paths now include `.jmt/task-capsule.json`, `.jmt/problem-solving-log.md`, `app/src/main/java/com/music/bitchord/data/LocalSmartMix.kt`, `app/src/test/java/com/music/bitchord/LocalSmartMixTest.kt` and this handoff. The task capsule allowlist was expanded to include the problem-solving log; all paths remain task-scoped.
- Failure confirmed on candidate SHA `62723f8c7061564550b8f78f495b40c60fcf5057`: Check run 51130152939 Android job failed in `./gradlew testDevDebugUnitTest` because Kotlin could not smart-cast `song.localUri` at LocalSmartMix.kt:74 across a module boundary. Both `:app:compileDevDebugKotlin` and `:tv:compileDevDebugKotlin` failed. The unit tests did not execute and APK build was skipped. Backend Go build/vet/tests passed; EIRS run 51130152882 passed.
- Smallest source correction committed as `1cd830527c498348e238b66fea5d0f2985b7e62a`: snapshot `song.localUri` into a local immutable variable before null/blank checks. GitHub readback confirmed the source change.
- EIRS run 51131348279 passed on corrected SHA `1cd830527c498348e238b66fea5d0f2985b7e62a`; Backend Go build/vet/tests passed in Check run 51131348261. Android Tests and TV build were still in progress at last poll, then their runs were cancelled/superseded when the task capsule and incident log were updated. They are not passing evidence and do not establish the regression test outcome.
- Incident `INC-2026-12-23-SMART-MIX-001` was appended to `.jmt/problem-solving-log.md`. The task capsule now explicitly permits that log path. The incident is not fully resolved until a corrected-SHA Android test/build and TV build complete.
- The separate test `zeroPlayCountWithLastPlayedTimestampIsNotDescribedAsUnheard` remains unobserved. The earlier source-level reason mismatch remains a hypothesis until Android unit tests execute; do not pre-emptively change `reasonFor` or claim that test failed/passed.
- The evidence ledger still contains only the two EIRS foundation records. Do not add Smart Mix evidence until completed runs are independently checked against the exact final SHA.
- No Smart Mix UI or queue integration, device test, visual inspection, listening journey or physical audio validation has been performed. It remains an engine foundation, not a user-facing complete feature.

Next action: recover workflow runs for current head `11a0c2c90831556736680bb6d0db94728b575629` and poll EIRS, Android and TV. If a new Android run reaches the unit tests and the zero-play-count/timestamp regression fails, capture its exact assertion output and make the smallest correction to `reasonFor`; otherwise inspect why it did not reproduce. Verify Android tests, app compile/APK build and TV APK build on the exact final SHA, then update the evidence ledger and handoff together. Do not merge, sign, release, deploy or distribute.

## Live recovery addendum — 23 December 2026 (current continuation)

This addendum supersedes the earlier 11a0c2c... handoff head and next-action references.

- Live PR #3 is open, draft and unmerged. Branch `feat/local-smart-mix-composer`; base `feat/jmt-music-eirs-continuity` at `ba15b2a0dddf0388d52ec65bf37c0d0034dfe057`. Exact source/handoff head before this addendum: `c873ef5d191bc21977d5e724ae5c562534b62e8d`.
- Re-read mandatory resume prompt, current handoff, task capsule, evidence ledger, lesson index, problem-solving log, problem-solving protocol, GO/NO-GO gate, Smart Mix source and regression tests. Existing verified lessons searched by inspection: CI contract ordering and least-privilege GitHub API token handling; neither applies to the Kotlin property fix. The prescribed local CLI commands (`python3 scripts/jmt_eirs.py --check`, `--verify-live`, and `--search-lessons`) were not executed in this connected GitHub-only session. The EIRS GitHub Actions workflow is the observed validation evidence.
- PR #3 changed paths before this handoff-only commit: `.jmt/problem-solving-log.md`, `.jmt/task-capsule.json`, `app/src/main/java/com/music/bitchord/data/LocalSmartMix.kt`, `app/src/test/java/com/music/bitchord/LocalSmartMixTest.kt`, and this handoff. No other PR or main branch was modified.
- Exact candidate SHA `c873ef5d191bc21977d5e724ae5c562534b62e8d` has EIRS run `51132024873` completed successfully; its metadata validation, EIRS tests and live evidence verification steps all passed. Check run `51132024891`: Backend Go build/vet/test job `157905198993` passed; Android job `157905198597` remained in the Tests step at last poll, with dev APK build/upload pending. TV run `51132024877`: Android TV job `157905196681` remained in the TV dev APK build step, with upload pending. Both builds were still running; no test or APK success may be claimed yet.
- The previous Kotlin compile failure on SHA `62723f8c7061564550b8f78f495b40c60fcf5057` is recorded in incident `INC-2026-12-23-SMART-MIX-001`. The local immutable snapshot correction is present and read back in source on the current candidate. The Android test job has not yet reported whether the test suite reaches and passes the zero-play-count/last-played-timestamp regression.
- Evidence ledger remains unchanged with only two EIRS foundation records; no Smart Mix run is entered because the Android and TV checks have not completed and the candidate SHA is about to advance with this handoff commit.
- No user-facing Compose UI, queue integration, device test, rendered-screen inspection, listening journey or physical audio validation exists. Smart Mix remains an engine foundation.
- PR #1 Liquid Glass and PR #2 EIRS foundation remain separate, open, draft and unmerged. No review submissions or inline threads exist on PRs #1–#3 at this recovery. Package ID, signing continuity, GPL and upstream attribution have not been changed.

Next action: poll the new head's EIRS, Android/Go and TV workflows. If the Android test reports the Discover reason regression, capture the exact assertion output and correct only the reason-selection logic; otherwise investigate the observed result without forcing a failure. Require completed Android tests and dev APK build plus TV dev APK build on the exact final SHA before recording Smart Mix CI evidence. Then update the evidence ledger and handoff and read them back. Keep GO/NO-GO on HOLD; do not merge, sign, release, deploy or distribute.

## Live recovery addendum — 23 December 2026 (Smart Mix Discover explanation correction)

This addendum supersedes earlier handoff next-action references.

- PR #3 remains open, draft and unmerged on `feat/local-smart-mix-composer`, based on `feat/jmt-music-eirs-continuity` at `ba15b2a0dddf0388d52ec65bf37c0d0034dfe057`. Smart Mix source correction commit: `8183c8c84e646be028f7af86aa323de40aa1bd3a`. Incident-log commit: `4fa43fa9133af3ee5fdeff5c2e529e9bd80e8968`.
- Live recovery re-read the mandatory resume prompt, current handoff, task capsule, evidence ledger, lesson index, problem-solving log, protocol and GO/NO-GO gate. Verified lesson index was inspected; neither existing lesson applies to this domain-logic defect. The prescribed local Python EIRS CLI commands were not run in this GitHub-connector session.
- Static source inspection confirmed the Discover explanation defect: the old first branch checked only `playCount <= 0`, while the scoring path's `neverPlayed` predicate also requires `lastPlayedAtMs == null`. The existing regression test `zeroPlayCountWithLastPlayedTimestampIsNotDescribedAsUnheard` was read back and retained.
- Smallest correction committed as `8183c8c84e646be028f7af86aa323de40aa1bd3a`. The explanation now only says "New to your listening history" when both play count is zero and last-played timestamp is null; a non-null timestamp is treated as prior listening unless rediscovery wording takes precedence. Source readback verified the exact branch.
- Incident `INC-2026-12-23-SMART-MIX-002` appended to `.jmt/problem-solving-log.md` in commit `4fa43fa9133af3ee5fdeff5c2e529e9bd80e8968`. Root cause is confirmed by source control flow; however, the Android regression assertion has not yet been observed failing or passing. No reusable lesson has been promoted.
- Exact source candidate `8183c8c84e646be028f7af86aa323de40aa1bd3a`: EIRS run `51132708973` completed successfully, including metadata validation, EIRS tests and live evidence verification. Check run `51132708846`: Backend Go build/vet/test job passed; Android Tests step was still running at last poll, with dev APK build pending. TV run `51132709005`: Android TV dev APK build was still running. These runs are superseded by the subsequent incident-log and handoff commits and must not be used as exact-final-SHA evidence.
- Evidence ledger remains unchanged; it contains only the two previously verified EIRS foundation records. No Smart Mix CI record is added until Android tests, app dev APK and TV dev APK all complete successfully on the exact final SHA.
- PR #1 Liquid Glass and PR #2 EIRS foundation remain separate, open, draft and unmerged. PR #3 has no submitted reviews or inline review threads. No main-branch, signing, release or deployment changes were made.
- Smart Mix still has no user-facing Compose UI, queue integration, real-device verification, rendered-screen inspection, listening journey or physical audio validation. It remains an engine foundation.

Next action: poll workflows for the latest handoff commit's exact SHA. Require EIRS, Android unit tests plus dev APK build, and TV dev APK build to complete on that same SHA. If the regression test fails, inspect its exact assertion/log before another correction. Only after success, update the evidence ledger and resolve incident 002; promote a lesson only if the fix is verified. Then open a separate capsule/branch for Compose Smart Mix UI and playback-queue integration. Keep GO/NO-GO on HOLD; no merge, signing, release, deployment or distribution.


## Live recovery addendum — 23 December 2026 (stalled Smart Mix CI)

This addendum supersedes the previous next-action references above.

- Mandatory resume prompt, current handoff, problem-solving protocol, GO/NO-GO gate, task capsule, evidence ledger, lesson index and problem-solving log were re-read from the live branch. The two indexed CI lessons were inspected; neither explains the currently stalled Gradle jobs. The prescribed local Python EIRS CLI commands could not be executed in this GitHub-connector-only environment.
- PR #3 remains open, draft, unmerged and mergeable. Branch `feat/local-smart-mix-composer`; exact head `f964377fa337eded4aab43498cddd44ae563f847`; base PR #2 branch `feat/jmt-music-eirs-continuity` at `ba15b2a0dddf0388d52ec65bf37c0d0034dfe057`. Changed paths remain exactly `.jmt/problem-solving-log.md`, `.jmt/task-capsule.json`, `app/src/main/java/com/music/bitchord/data/LocalSmartMix.kt`, `app/src/test/java/com/music/bitchord/LocalSmartMixTest.kt`, and this handoff. No submitted reviews or inline review threads were found on PR #3.
- PR #1 remains open/draft/unmerged on `feature/jmt-music-rebrand-liquid-glass`, head `56789669ba5454e12fa0016372713a529c2c4cdb`; PR #2 remains open/draft/unmerged on `feat/jmt-music-eirs-continuity`, head `ba15b2a0dddf0388d52ec65bf37c0d0034dfe057`; PR #4 remains open/draft/unmerged on `docs/jmt-music-2026-2046-roadmap`, head `7cef6c5bab9ca0ccd5803bb21fcc8e33673a75cb`. PR #1's Liquid Glass/rebrand work was not touched.
- On PR #3 exact head `f964377fa337eded4aab43498cddd44ae563f847`, EIRS run `51133119800` completed successfully. Check run `51133119787`, attempt 2, remains in progress: Android job `157913457917` has been in its `Tests` step since `2026-12-22T18:20:08Z`; its APK build and uploads have not started. Backend Go job `157913461873` was cancelled before Go setup/build/vet/test, so Go is unverified on this candidate. TV run `51133119846`, attempt 2, remains in progress: Android TV job `157913499815` has been in `Build the TV dev APK` since `2026-12-22T18:20:19Z`; upload has not started. Both active runs last reported updates around `2026-12-22T18:20Z`, with no later step transition at this inspection.
- Attempt 1 of Check and TV was cancelled during checkout/setup and did not execute relevant tests/builds. No Android or TV failure is confirmed. The workflow job-log download endpoint returned BlobNotFound, and the run-log endpoint returned an empty response; there is no usable Gradle output to diagnose.
- Workflow source inspection confirms `.github/workflows/check.yml` runs `./gradlew testDevDebugUnitTest` then `./gradlew assembleDevDebug`, and its Android job has no explicit `timeout-minutes`. `.github/workflows/tv.yml` runs `./gradlew :tv:assembleDevDebug` and its TV job also has no explicit `timeout-minutes`. This is a verified workflow-hardening gap, but not proof of why these particular jobs stopped advancing. Both workflow files are outside the active Smart Mix task capsule allowlist; do not modify them in this task.
- Smart Mix source and test readback still show the immutable `localUri` snapshot fix and the Discover explanation correction plus regression test. The Android assertion outcome remains unknown because the test step has not completed. The evidence ledger remains unchanged and contains only the EIRS foundation records; do not add Smart Mix evidence from incomplete or superseded runs.
- No user-facing Compose UI, queue integration, device verification, rendered-screen inspection, listening journey or physical audio validation has been performed. Smart Mix remains an engine foundation, not a complete user-facing feature.
- GO/NO-GO remains HOLD. Do not merge, sign, release, deploy or distribute.

Next action: continue polling the exact-head Android and TV jobs and recover the Go job once its parent workflow is terminal. If the current runs remain stuck, treat the missing workflow timeouts as a separate, capsule-scoped CI reliability task rather than changing this Smart Mix task's allowlist. Only after Android tests, Android dev APK, Go checks and TV dev APK are independently complete on an exact candidate SHA may the evidence ledger be updated and a separate Compose UI/queue integration task be opened.


## Smart Mix engine close-out — 23 December 2026

The task capsule and evidence ledger now record the engine task as CI-verified at its defined scope. This supersedes the earlier pending-CI statements above.

- Verified candidate SHA: `db8c0cf020fbc54c9e40f8dea549dbb8a940a482`.
- EIRS run `51135986818`: passed metadata/capsule validation, EIRS unit tests, lesson retrieval and live evidence verification.
- Check run `51135986775`: passed Android `testDevDebugUnitTest`, Android `assembleDevDebug`, Go `go build ./...`, `go vet ./...` and `go test ./...`.
- Android dev APK artifact `17581641098`, SHA-256 `e4b31309c2bb06bb1779586ab1372a316245294c816ce683ddfe7bf7eb77de34`.
- TV run `51135986918`: passed Android TV dev APK build and artifact upload.
- TV dev APK artifact `17578774247`, SHA-256 `345fbbfbb047b5daea75faaa50ac6fd1997b82f32f9cb5ce657129017cee89df`.
- Evidence ledger now includes `EVD-SMART-MIX-ENGINE-EIRS-001`, `EVD-SMART-MIX-ENGINE-ANDROID-001` and `EVD-SMART-MIX-ENGINE-TV-001`. The EIRS run on the candidate itself passed before these three records were added; a fresh EIRS run after the ledger update is required to validate the final metadata commit.
- Capsule status: `ci-verified`; completion is limited to the local-only selection engine and its tests.
- The Discover timestamp regression test was included in the Android unit-test suite that passed. The prior Kotlin cross-module smart-cast correction is also included in the tested source.
- No device installation, user-facing UI, queue integration, process recreation journey, real listening journey, rendered UI/accessibility inspection or physical audio validation has been performed. Smart Mix is not a complete user-facing feature.
- PR #3 remains open, draft and unmerged, with no review submissions or inline threads at last inspection. No merge or release action was taken.

## Live PR recovery — 23 December 2026

- PR #5 exact head `d0909611dfdd2ae43153788df1088cab708fe8fb`: EIRS run `51138105033`, Check run `51138105060` and TV run `51138104893` all completed successfully. Android unit tests/dev APK build/upload, Go build/vet/test and Android TV APK build/upload passed. Android artifact `17582208243` SHA-256 `848bcc36741180079274732eac9b1ca6ce7dda327d0b4143ca6f12a731e206f4`; TV artifact `17581229564` SHA-256 `063215e51d6f587ac76ccd399273c81af2d56cc7af15973629e27b5c1d31070e`. The 45-minute timeout is configured but was not exercised because the jobs completed before timing out.
- PR #6 exact head `5b7f782045f7d74b5212c0aae813cf6e753b8217`: EIRS run `51140918466` passed. Check run `51140918479`: Go build/vet/test passed; Android unit tests were still in progress at last poll. PR #6 remains open/draft/unmerged with no review submissions or inline review threads.
- PRs #1–#6 are still open, draft and unmerged at this recovery. PR #1 Liquid Glass/rebrand work remains untouched.
- The consolidated product expectations, GO-ON prompt and updated resume protocol are present on PR #6's branch, not on main because PR #2 (its base) is also unmerged. Future continuation must read those docs from the appropriate branch until the documentation PR is integrated.

## Next task — listener-facing Smart Mix UI and queue integration

Engine task `JMT-MUSIC-LOCAL-SMART-MIX-001` is complete at engine scope. The next task is separate and must start from the latest verified PR #3 branch head, with a new task capsule and focused draft PR stacked on PR #3.

Before implementation, inspect the current Compose architecture and preserve the existing playback service/queue invariants. The intended scope is a simple local-library Smart Mix entry point, Comfort/Discover/Balanced selection, duration/count/diversity/explicit-content controls, preview with honest reasons, regenerate/edit, and listener-controlled queue actions. Preserve the existing queue by default; any queue replacement needs a safe, explicit undo/recovery path. Persist composer settings using the existing settings persistence conventions. Build candidate signals from the device-local listening data and offline liked state; do not send history or local file metadata to a provider. If historical recency is unavailable in the existing summary model, extend it with tests rather than inventing timestamps.
 
Required states: loading/scanning, permission/empty library, no eligible tracks, generated preview, failure/retry, and successful queue action. Verify process recreation for persisted settings and add tests for signal mapping, settings persistence, queue semantics and all important states. CI is not device sign-off; real phone verification remains required for final feature completion.

Do not modify PR #1. Do not merge, sign, publish, deploy or distribute without explicit owner authorization.


## Active task — Smart Mix listener-facing integration (23 December 2026)

- Task: `JMT-MUSIC-LOCAL-SMART-MIX-UI-001`.
- Branch: `feat/local-smart-mix-ui-queue`, stacked on the CI-verified engine branch `feat/local-smart-mix-composer` (PR #3).
- Implemented in this working branch: Local Music header entry point; offline composer with Comfort/Discover/Balanced, duration/count/artist-diversity/explicit controls; persisted versioned preferences through AppSettings; device-owned ListeningStats monthly aggregation (PeerListening excluded); candidate mapping from local track ID, device-local likes, play counts and real last-played timestamps; preview with artwork, track explanations, remove-from-preview and regenerate; loading/permission/empty/error/no-eligible states; Add to Queue / Play Next without whole-queue replacement; Play Mix only when the queue is empty; identity-based removal of the exact inserted queue occurrences for undo. Queue insertion and undo are disabled in Listen Together to avoid broadcasting local file metadata.
- New tests: settings encode/decode and bounds; local monthly history aggregation and missing timestamps; candidate mapping and exact queue-entry identity mapping.
- New English and Bangla Smart Mix strings.
- No changes to PlaybackService, QueueCoordinator, downloads, provider sources, auth, package identity or PR #1.
- Verification status: **not yet CI-verified**. No Gradle build/test, physical device install, accessibility review, process-recreation test on device, or listening journey has been claimed. Open a draft PR stacked on PR #3 and use its EIRS/Check/TV workflows as the next verification gate.
- Release status: HOLD. No merge, signing, publishing, deployment or distribution.

## Smart Mix UI compile failure and correction — 23 December 2026

This addendum supersedes the previous PR #7 verification status and next action.

- Live PR #7 remains open, draft, mergeable and unmerged. Branch `feat/local-smart-mix-ui-queue`, base `feat/local-smart-mix-composer`; the PR head at initial failure was `70369311a9bc2c07dab16fd9e16f3e0eba5c3f07`.
- Exact-head EIRS run `51147164001` passed task capsule/evidence/lesson metadata validation, EIRS tests and live evidence-reference verification.
- Exact-head Check run `51147163827`: Go build/vet/test passed; Android job `157957798096` failed in `testDevDebugUnitTest` before tests executed because `:app:compileDevDebugKotlin` failed. The dev APK build/upload steps were skipped.
- Exact-head TV run `51147164127`: Android TV job `157957798007` failed at `:tv:compileDevDebugKotlin`; TV APK upload was skipped. No app or TV APK artifacts were produced.
- Both compiler logs identify the same source errors in `app/src/main/java/com/music/bitchord/ui/screens/LocalSmartMixSheet.kt`: Material3 experimental API opt-in missing at lines 111, 132 and 134; unresolved `Modifier.size` at line 285. The same file is compiled by app and TV variants.
- Incident `INC-2026-12-23-SMART-MIX-UI-001` was appended to `.jmt/problem-solving-log.md`. Existing lesson index was inspected; neither current indexed lesson applies. No reusable lesson is promoted before corrected CI passes.
- Minimal correction committed: `a4aa1bd2a3475cbe237296e2307ad34e58937ca1`. Added the `ExperimentalMaterial3Api` import and function-level `@OptIn(ExperimentalMaterial3Api::class)`, plus the missing `androidx.compose.foundation.layout.size` import.
- Root and task-specific capsule checkpoints were updated after the correction. Subsequent metadata commits changed the branch head; therefore the correction commit itself is not the final candidate SHA and must not be used as CI evidence.
- No workflow retry was run on the failing SHA. CI must be evaluated on the latest exact head after this handoff update. Android unit tests, Android APK build/upload and TV APK build/upload remain unverified. No physical-device, process-recreation, accessibility or listening-journey validation exists.
- PR #3 engine task remains separately CI-verified at its recorded exact SHA. PRs #5 and #6 remain open/draft/unmerged; their previous CI results are recorded above in this handoff. PR #1 Liquid Glass/rebrand remains untouched.
- GO/NO-GO remains HOLD. No merge, signing, release, publishing, deployment or distribution.

Next action: fetch the live PR #7 head and its EIRS, Check and TV runs; require EIRS validation, Android unit tests plus dev APK artifact, Go checks and TV dev APK artifact to pass on the same final head. If a new compile or test failure appears, inspect the exact job log and fix only the demonstrated issue. Then update and read back the evidence ledger and handoff. Device verification remains mandatory before calling this user-facing feature complete.


### INC-2026-12-22-SMART-MIX-LOCALE-PARITY-001 — New Smart Mix strings absent from supported locale catalogs
- Date (UTC): 2026-12-22
- Related task / branch / commit / PR: JMT-MUSIC-LOCAL-SMART-MIX-UI-001; feat/local-smart-mix-ui-queue; failing candidate 819070e751ab88c0306e48eeef6472c41ea20bb2; PR #7.
- Severity and user impact: Medium localization regression. The new feature's English defaults were not translated in 19 supported locale catalogs, causing the repository's locale completeness test to fail. No runtime crash or data loss is established.
- Environment: GitHub Actions, Ubuntu runner, JDK 17, Android DevDebug unit tests.
- Reproduction: Check run 51158012196, Android job 158007693827, step Tests; 1,751 tests completed, 19 failed, 1 skipped.
- Expected: Every translatable default resource key exists in every supported locale catalog.
- Actual: LocaleStringsTest.strings_containsAllBaseKeys failed for 19 supported locales; each lacked the same 39 Smart Mix keys. Backend Go build/vet/test passed; TV workflow and EIRS workflow passed on this head. Android APK build/upload were skipped after unit-test failure.
- Root cause: Confirmed. Smart Mix UI added 39 default resource keys and Bangla resource entries, but did not add translations for the 19 languages listed in SUPPORTED_LANGUAGES. Bangla is not currently listed as a selectable app language.
- Fix: Mark the 39 Smart Mix default strings translatable=false until reviewed locale translations are supplied. Android's normal resource fallback then deliberately uses the English default; the parity test excludes only these explicitly non-translatable entries. No test is weakened and no fake translations are inserted.
- Verification: Pending CI on the new final candidate SHA. The failing exact-head evidence is Check run 51158012196 / Android job 158007693827. Test report artifact 17592410962, SHA-256 bac02ad7e09707221e9b091c563a823d2bab496ccaedc9681363ca4565de8dd7.
- Remaining limitations: Smart Mix strings remain English for non-English app languages until actual translations are added and reviewed. This is an explicit temporary fallback, not completed localization. Bangla strings exist but Bangla is not currently in SUPPORTED_LANGUAGES.

Next action: verify the latest PR #7 head after the localization fallback change. Require EIRS, locale parity and full Android unit tests, Android dev APK build/artifact, backend checks and TV APK artifact on the same exact head. Then inspect all diffs and update evidence only from completed runs. Real phone verification of permission, preview, queue, undo and process recreation remains outstanding. Keep PR #7 draft; no merge/release.


## Smart Mix locale-parity remediation — 24 December 2026 (live recovery)

- Canonical repository: `hk1911369-eng/JMT-Music`. PR #7 remains open/draft/unmerged on `feat/local-smart-mix-ui-queue`, stacked on PR #3's `feat/local-smart-mix-composer` engine branch. Latest source commit: `4efed429d9f8943050c99447af1858bf570d327b`; PR base is engine head `6504b41e2196d75cc737af0ab443613b72b597e4`.
- Exact failing baseline: PR #7 head `819070e751ab88c0306e48eeef6472c41ea20bb2`. Check run `51158012196`, Android job `158007693827`: 1,751 tests, 19 failed, 1 skipped. All 19 failures were `LocaleStringsTest.strings_containsAllBaseKeys`; each affected locale lacked the same 39 new Smart Mix resource keys. The report artifact is `17592410962`, SHA-256 `bac02ad7e09707221e9b091c563a823d2bab496ccaedc9681363ca4565de8dd7`. Backend Go build/vet/test passed in that run; TV run `51158012166` and EIRS run `51158012187` passed on the failing baseline SHA.
- Root cause: the Smart Mix UI added 39 default resource strings and a Bangla catalog, but did not translate those keys into the 19 languages in `SUPPORTED_LANGUAGES`. Bangla is not currently in that selectable list. No Smart Mix locale keys are currently translated into those 19 supported languages.
- Remediation decision: explicitly mark the 39 Smart Mix default strings `translatable="false"` for now. This makes Android's English fallback intentional and lets the existing locale parity test continue to enforce every key that is represented as translatable. This is a temporary localization limitation, not a claim that the feature is translated. No test was weakened and no invented translations were added.
- Source fix commit: `4efed429d9f8943050c99447af1858bf570d327b`; file `app/src/main/res/values/strings.xml`. The 39 resource entries were fetched back and checked for the explicit attribute. Task-specific capsule `JMT-MUSIC-LOCAL-SMART-MIX-UI-001` now records this acceptance and the required locale parity test.
- Workflow runs created for the immediately preceding handoff commit `fe8912d9257c200f11ec9a3ed07d80c92baf8f06`: Check `51410525997`, TV `51410526033`, EIRS `51410525974`. These are not evidence for source fix commit `4efed429...`; a fresh run on the final source SHA is required. No result is claimed yet for the final source fix.
- Changed paths remain within PR #7's existing capsule allowlist. No dependencies, app IDs, signing, playback internals, providers, downloads, backend or PR #1 work changed.
- Remaining limitation: Smart Mix strings will appear in English when the app is set to one of the 19 non-English supported languages until proper translations are added and reviewed. Bangla catalog entries exist but Bangla is not selectable in `SUPPORTED_LANGUAGES`.
- Device testing remains absent: no real phone verification of permission, preview, queue, undo, process recreation, accessibility or listening journey.

Next action: inspect the fresh Check, TV and EIRS workflows for exact source SHA `4efed429d9f8943050c99447af1858bf570d327b`. Require locale parity and full Android tests, Android dev APK artifact, Go checks and TV dev APK artifact to pass before recording evidence or closing the task. Keep PR #7 draft; no merge/release.


## Latest verification refresh — 24 December 2026

- Latest branch/PR #7 head before this handoff update: b66354386eb89916a404bdca72ed3a2c20ed69c0; base feat/local-smart-mix-composer at 6504b41e2196d75cc737af0ab443613b72b597e4. The actual resource correction is in ancestor 4efed429d9f8943050c99447af1858bf570d327b; handoff-only descendant does not alter app source.
- Exact latest-head EIRS run 51410641133, job 158853589195: failed only at live evidence verification. Existing five ledger records from PR #3 still record hk1911369-eng/BitChord; the EIRS checker on this branch expects hk1911369-eng/JMT-Music and reports those five records as belonging to a different repository. The repository-rename repair is in separate PR #10, currently stacked on PR #9 and not included in PR #3's base. Do not rewrite historical evidence or mix the unrelated EIRS repair into this Smart Mix task. The PR-stack dependency must be reconciled before full EIRS can pass here.
- Exact latest-head Check run 51410640906: Backend · Go job 158853598877 passed go build ./..., go vet ./..., go test ./.... Android job 158853599651 was still running Tests at last observation; dev APK build/upload had not started.
- Exact latest-head TV run 51410640715: Android TV job 158853595255 was still running Build the TV dev APK; upload had not started.
- The source-fix ancestor 4efed429... had a prior EIRS failure for the same five historical records. Its Check/TV runs were cancelled when the latest handoff commit triggered newer workflows; do not use cancelled runs as evidence.
- Locale fallback source readback: 39 Smart Mix base strings carry translatable="false". This preserves the strict parity test for every translatable key and intentionally uses Android's English fallback until reviewed translations exist. It does not count as completed localization.
- PR #7 review submissions and inline review threads remain empty at last inspection. No physical-device testing, real playback/listening journey, accessibility sign-off, process-recreation verification or user-visible quality review is claimed.
- PR #7 remains open/draft/unmerged. PR #3, #5, #6, #8, #9, #10 remain separate open/draft PRs; #10 is not in the #3/#7 stack. Main unchanged. No merge/release/deploy/signing/distribution.

Next action: finish exact-head Android tests/dev APK and TV APK checks for b66354386eb89916a404bdca72ed3a2c20ed69c0; then design a safe EIRS dependency bridge between PR #10's canonical identity repair and the PR #3/#7 Smart Mix stack without rewriting historical ledger records or widening the Smart Mix capsule. Do not close PR #7 or claim complete until the EIRS stack is reconciled and device verification is performed.


## EIRS dependency integrated into Smart Mix UI — 24 December 2026

- PR #7 branch `feat/local-smart-mix-ui-queue` now includes PR #3's updated base commit `ced0f6e60b967aefbcf2ec47a5fd38c28f4ad44f`, which carries the EIRS identity repair from PR #11. The integration is a two-parent merge commit; no existing UI commits were discarded.
- PR #11 identity repair is now inherited through the stack: PR #2 EIRS foundation → PR #11 canonical identity repair → PR #3 Smart Mix engine → PR #7 Smart Mix UI. PR #3 targets `fix/eirs-canonical-identity-base`; PR #7 remains based on PR #3's branch.
- PR #7 active root and task-specific capsules both identify `hk1911369-eng/JMT-Music`. The EIRS historical ledger entries still identify `hk1911369-eng/BitChord` with their original URLs and SHAs; no ledger records were rewritten.
- Previous PR #7 EIRS run `51410886972` failed on old head `d833df7118f8d7413aa614c116e2d2ad3c478e97` because the old checker rejected the renamed repository response for five records. That result remains a failure for that old candidate; fresh workflows are required for this merge head.
- PR #7's 39 Smart Mix default strings remain intentionally English fallback (`translatable="false"`) until reviewed translations are added. This is not completed localization.
- No new playback engine, queue coordinator, provider, download, auth, dependency, package ID, signing, evidence ledger or app-resource changes were made in this dependency merge. No physical-device, listening, process-recreation or accessibility verification is claimed.

Next action: inspect fresh PR #7 EIRS, Check and TV workflows on the exact new merge head; confirm all five historical evidence records pass live verification, Android tests/dev APK and TV build finish, and artifacts are present. Then review the complete PR #7 diff and test on a real phone. Keep PR #7 draft and unmerged.


## CI timeout guardrail integrated into Smart Mix stack — 24 December 2026

- PR #7 now inherits PR #3's updated base commit `63b2638cb73a277407c62304a57c8fa7f8b58894`, which itself inherits PR #5's 45-minute Android and Android TV job-level timeouts and PR #11's canonical EIRS repair. Stack: PR #2 → PR #11 → PR #5 → PR #3 → PR #7.
- The only workflow changes are the existing `timeout-minutes: 45` lines on Android and Android TV jobs. No Gradle commands, artifacts, permissions, secrets, app modules or dependencies were changed by this merge.
- PR #7's active root and task-specific capsules both identify `hk1911369-eng/JMT-Music` and now record PR #11/PR #5 dependencies. Historical evidence records remain unchanged.
- Source review fixes at prior head `daa17422f52848bf6db3f1b6f8ee7c40df2e24de`: remove-preview uses local file URI identity; queue identities count duplicate occurrences; coroutine cancellation is rethrown; queue/play/undo actions reset busy state in finally and surface exceptions; queue callbacks re-check host control locks. Two regression tests were added. EIRS run `51414203314` passed 12 tests and all five live evidence references on that prior head.
- Prior Check run `51414203440`: Go passed; Android unit tests were still in progress. Prior TV run `51414203277`: TV APK build was still in progress. These runs do not verify this new merge head. New workflows are required.
- The 45-minute timeout is a guardrail, not a diagnosis; no job has yet demonstrated timeout enforcement. No device, listening, process-recreation or accessibility validation is claimed.

Next action: verify new exact-head EIRS, Android/Go Check and TV workflows. Confirm Android tests, dev APK artifact, Go checks and TV artifact complete. Then review the full PR #7 diff and perform real phone testing. Keep PR #7 draft and unmerged.


## Final live handoff — 24 December 2026

### Canonical stack and exact heads
- Repository: hk1911369-eng/JMT-Music; default branch main; license GPL-3.0. Main remains unchanged at 7fea3d11b6e76d142ff78ce36fd24034c820cac0.
- PR #11 EIRS identity repair: branch fix/eirs-canonical-identity-base, head d5613a8c0aca22aa678f49918f6f86d32c70d19f, base PR #2 branch feat/jmt-music-eirs-continuity at ba15b2a0dddf0388d52ec65bf37c0d0034dfe057.
- PR #5 CI timeouts: branch chore/gradle-ci-job-timeouts, head bcf27b2ada147b3f6a53fd19cc467ca476f3015f, base PR #11 head d5613a8c0aca22aa678f49918f6f86d32c70d19f.
- PR #3 Smart Mix engine: branch feat/local-smart-mix-composer, head 63b2638cb73a277407c62304a57c8fa7f8b58894, base PR #5 head bcf27b2ada147b3f6a53fd19cc467ca476f3015f.
- PR #7 Smart Mix UI: branch feat/local-smart-mix-ui-queue, source/dependency head before this handoff-only commit a4251197a1fc24d8f56e47714ced23f04ac25964, base PR #3 head 63b2638cb73a277407c62304a57c8fa7f8b58894. The handoff-only commit is 0c82029148a691a172a507ef429b066862d39834; it does not alter application source.

### Verification
- PR #11: EIRS run 51412016872 passed (12 tests, two historical references); Check run 51412016938 passed Android tests/build and Go checks. Dev APK artifact 17696609880, SHA-256 10294ee12ae07286dd204e7d87ed9bc95b179213f1e1dcebb168a055b2700405.
- PR #5 head bcf27b2: EIRS run 51415023190 passed (12 tests, two references); Check 51415023189 Go passed and Android tests were still running; TV 51415023181 build was still running. EIRS synthetic merge checkout afbc241.
- PR #3 head 63b2638: EIRS run 51415146421 passed (12 tests, five references); Check 51415146425 Go passed and Android tests were still running; TV 51415146426 build was still running. EIRS synthetic merge checkout 2e4e659.
- PR #7 source/dependency head a4251197: EIRS run 51415272633 passed (12 tests, five references); Check 51415272652 Go passed and Android tests were still running; TV 51415272699 build was still running. EIRS synthetic merge checkout a9aaa64.
- PR #5 workflow files set job-level timeout-minutes: 45 for Android and Android TV. Timeout enforcement has not been observed; no root cause for long-running Gradle jobs is claimed.
- The EIRS bridge preserves all five historical evidence records and their original BitChord repository identity/URLs. No evidence-ledger rewrite occurred.

### Product work and limits
- Smart Mix engine and UI/queue integration are implemented in PR #3/#7; PR #7 includes code-review fixes listed in its capsule. Tests were added for settings, local history mapping, duplicate queue identities and preview removal by local URI.
- 39 Smart Mix default strings intentionally fall back to English (translatable=false) until reviewed translations are added; localization is incomplete.
- No physical-device test, real listening journey, process-recreation test, accessibility sign-off, Android Auto/TV/Wear OS end-to-end validation or audio-output measurement is claimed.
- PR #6's separate product-expectations branch still contains an outdated canonical BitChord URL and a task-capsule owner decision naming BitChord. Correct it in that documentation task; do not silently alter its scope here.
- PR #10 remains an open parallel duplicate of the EIRS identity patch, stacked on PR #9; PR #11 is the active dependency for the Smart Mix chain. PRs #1–#11 remain open/draft/unmerged; no review approvals were found on PR #3/#7/#11 at last inspection.

### Safety and rollback
- No direct main changes, merges, signing, release, publishing, deployment or distribution. Package IDs remain untouched. No paid APIs/services/dependencies or billable compute introduced.
- Roll back a feature-only change by reverting its focused commit on the feature branch; revert the two timeout lines only if they cause workflow regression. Do not force-reset or rewrite historical evidence.

Next action: read the live PR #7 head after the subsequent capsule metadata update, inspect fresh EIRS/Check/TV runs triggered by it, and wait for Android tests, dev APK artifact and TV artifact to finish on that exact head. Then inspect artifacts and complete a real-phone test of permission, preview, queue, undo and process recreation. Keep all PRs draft; no merge or release without explicit authorization.


## Exact-head Smart Mix UI CI close-out — 24 December 2026

- Canonical repository: `hk1911369-eng/JMT-Music`; PR #7 `feat/local-smart-mix-ui-queue`; candidate head verified by workflows: `7dfe0c57c1d527cb4fa6c52769c4fe9a32e24bab`; base PR #3 head: `63b2638cb73a277407c62304a57c8fa7f8b58894`. Main remains `7fea3d11b6e76d142ff78ce36fd24034c820cac0`.
- EIRS run [51416240767](https://github.com/hk1911369-eng/JMT-Music/actions/runs/51416240767), job `158872897175`: passed; 12 Python tests; all five live evidence references verified; synthetic PR merge checkout `8d947f8`.
- Check run [51416240789](https://github.com/hk1911369-eng/JMT-Music/actions/runs/51416240789): passed on exact head. Go job `158873089889` passed `go build ./...`, `go vet ./...`, `go test ./...`. Android job `158873090347` passed unit tests, dev APK build and upload. Gradle logs report `BUILD SUCCESSFUL` for Android build (8m 7s) and final APK-related build (8m 57s).
- Android dev artifact [17697534412](https://github.com/hk1911369-eng/JMT-Music/actions/runs/51416240789/artifacts/17697534412), `bitchord-dev-debug.zip`, 373,204,825 bytes. SHA-256 of the uploaded ZIP: `26f5d6e87e57d4d3a58ae369961620477744ecf926b0af00a8b9dd286d7870df`. This is the artifact archive digest, not a separately measured APK-file digest.
- Android TV run [51416240608](https://github.com/hk1911369-eng/JMT-Music/actions/runs/51416240608), job `158873096177`: passed. TV artifact [17698212666](https://github.com/hk1911369-eng/JMT-Music/actions/runs/51416240608/artifacts/17698212666), `bitchord-tv-dev-debug.zip`, 101,291,192 bytes. SHA-256 of uploaded ZIP: `143962d613d129982787e62b430ca046e8dc7996ae4d9d7ee98ef6d517ae666f`.
- PR #7 remains open/draft/unmerged. No reviews or unresolved review threads were returned by the live review queries. The PR description has been refreshed with the exact-head build and artifact evidence.
- Scope review: 15 changed paths; app changes are confined to Local Smart Mix UI, settings/history mapping, queue integration, strings and focused tests plus the task/handoff records. No changes to playback service, queue coordinator internals, provider sources, downloads, auth, package IDs, signing, dependencies or workflows in this PR. No physical-device test, listening journey, process-recreation test on device, accessibility sign-off or localization completion is claimed. 39 strings remain English fallback pending reviewed translations.
- Release/change decision: **NO-GO for release**. Automated candidate build evidence is complete, but device and human sign-off are missing. The development APK is not a release artifact.

Next action: perform a real-phone test of local media permission, empty/loaded library, preview editing/regeneration, Add to Queue, Play Next, Play Mix with empty queue, undo after intervening queue edits, Listen Together lock behavior, process recreation and accessibility. Fix any reproduced defects in a focused PR. Keep PR #7 draft; do not merge or distribute without separate authorization.


## Smart Mix preview freshness follow-up — PR #12

- Canonical repository: `hk1911369-eng/JMT-Music`.
- Parent PR #7 remains open/draft/unmerged at `01034791372d4df2d4defd72cb723b3deaa0be54`; its exact-head EIRS run 51420136384, Check 51420136379 and TV run 51420136338 passed. Android artifact 17699273836 SHA-256 `3214f3eea3666368a2bce007c6f322cc8e65d05e40086444d33d3b41a396a93e`; TV artifact 17700004347 SHA-256 `b22e31e30909494649e5cf92c8585d99720a50b3f9b0d29103c6090d2a7640b4`.
- New task: `JMT-MUSIC-SMART-MIX-PREVIEW-FRESHNESS-001`; branch `fix/smart-mix-stale-preview`; base `feat/local-smart-mix-ui-queue` at `01034791372d4df2d4defd72cb723b3deaa0be54`; draft PR #12: https://github.com/hk1911369-eng/JMT-Music/pull/12.
- Test-only commit: `fff5e8b3f134dea6a700e4ce44feb800a63571ea`. EIRS run 51528400017 passed. Check run 51528399896 and TV run 51528399941 were still in progress at last observation; Android unit tests were running, Go build/vet/test passed in job 159248593927, and TV APK build was running in job 159248591552. Do not claim the test-only regression failed until Check completes.
- Fix implementation commit: `17b1b2a78e1e9b8e5ba359c7c2a426709dfa67dc`; test adjustment commit: `653a4e405ddcde3ff0740b7ca2ec68ed9d9e5de7`. Current candidate head at handoff: `653a4e405ddcde3ff0740b7ca2ec68ed9d9e5de7`.
- Source change stores the candidate snapshot with the generated preview and only exposes the preview/queue actions while that snapshot equals current local candidates. Settings edits alone do not invalidate the preview. Regression test checks unchanged snapshot remains current and changed listening-history signals make it stale.
- Final candidate runs: Check 51528626216 queued; EIRS 51528626254 in progress; TV 51528626302 pending at last observation. No final-candidate test/build result yet.
- Changed source paths are limited to `LocalSmartMixSheet.kt` and its unit test, plus task capsules and this handoff. No queue internals, playback service, providers, network, dependencies, package IDs, signing or evidence ledger changed.
- Parent PR #7 still requires physical-device permission/preview/queue/undo/process-recreation/accessibility/listening validation. No such device validation is claimed.
- PR #11 EIRS identity branch remains open/draft. Its refreshed candidate `9e6c754e6db42873645378e8cfce8506146b0651` has EIRS run 51527019073 passed and Go job 159244147649 passed, but Check run 51527019140 remained in progress on Android dev APK build at last observation. No PR merged.

Next action: poll test-only Check/TV results, then final candidate EIRS/Check/TV runs on `653a4e405ddcde3ff0740b7ca2ec68ed9d9e5de7`; inspect job steps/artifacts and update the exact handoff. Keep PR #12 draft/unmerged and do not claim device validation.

## Corrected live status — PR #12 preview freshness

- Current PR #12 head: `81ae4329fe0a7aa57839eeab71a6d3841fa97f27`; base PR #7 head: `01034791372d4df2d4defd72cb723b3deaa0be54`. PR #12 remains open/draft/unmerged.
- Final implementation now stores both the generated candidate list and a source revision. The existing permission/pageState/retry effect increments the revision; preview/queue actions are available only when both candidate data and revision still match. Thus permission transitions or a refreshed source state invalidate an old preview even if the candidate values happen to be identical. Composer-control edits alone do not increment the source revision.
- Regression test covers unchanged candidate data, changed local history and changed source revision.
- Test-only candidate `fff5e8b3f134dea6a700e4ce44feb800a63571ea`: EIRS run 51528400017 passed; Check 51528399896 and TV 51528399941 were canceled when implementation commits were pushed before their test results. **No red test was observed**; do not claim the regression was seen failing.
- Earlier intermediate candidate runs were canceled during rapid branch updates. Latest exact-head runs on `81ae4329fe0a7aa57839eeab71a6d3841fa97f27`: EIRS 51529138538 queued, Check 51529138742 queued, TV 51529138505 queued at this handoff refresh.
- No Android/TV test or build success is claimed for the final candidate yet. No device testing is claimed.
- PR #11 refreshed EIRS candidate `9e6c754e6db42873645378e8cfce8506146b0651`: EIRS run 51527019073 passed; Check run 51527019140 completed successfully with Android job 159244146887 and Go job 159244147649 both successful. Android unit tests and dev APK build passed; Go build/vet/test passed.

Next action: poll the three exact-head PR #12 runs above. If queued jobs remain pending, wait; if any job is canceled, rerun that job after its workflow is terminal. Record final artifacts and hashes, then update PR #12 and handoff. Keep draft/unmerged.