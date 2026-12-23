# JMT Music — CURRENT WORK STATE

Last refreshed: 23 December 2026 (Asia/Dhaka)  
Canonical repository: https://github.com/hk1911369-eng/JMT-Music  
Default branch: `main`; main SHA `7fea3d11b6e76d142ff78ce36fd24034c820cac0`.

## Live repository and pull requests

Repository metadata confirms public fork `hk1911369-eng/BitChord`, default branch `main`, GPL-3.0, and owner/admin access through the primary GitHub connection.

Open pull requests recovered from GitHub:
- PR #1 — rebrand + Liquid Glass: open, draft, unmerged; head `56789669ba5454e12fa0016372713a529c2c4cdb`, base main. Keep separate; do not alter during Analog Heritage work.
- PR #2 — EIRS foundation: open, draft, unmerged; head `ba15b2a0dddf0388d52ec65bf37c0d0034dfe057`, base main.
- PR #3 — local Smart Mix composer: open, draft, stacked on PR #2; head `6504b41e2196d75cc737af0ab443613b72b597e4`.
- PR #4 — long-range roadmap: open, draft, stacked on PR #2; head `7cef6c5bab9ca0ccd5803bb21fcc8e33673a75cb`.
- PR #5 — Gradle CI timeouts: open, draft, stacked on PR #2; head `d0909611dfdd2ae43153788df1088cab708fe8fb`.
- PR #6 — product expectations / GO-ON continuity: open, draft, stacked on PR #2; head `5b7f782045f7d74b5212c0aae813cf6e753b8217`.
- PR #7 — Smart Mix UI/queue: open, draft, stacked on PR #3; head `819070e751ab88c0306e48eeef6472c41ea20bb2`.
- PR #8 — [Analog Heritage design system](https://github.com/hk1911369-eng/BitChord/pull/8): open, draft, unmerged; branch `feat/jmt-music-analog-heritage-brand-system`; exact head `5e6b9c25ef538bb8f13312b2f709906ad78ae49c`; base PR #2 branch at `ba15b2a0dddf0388d52ec65bf37c0d0034dfe057`. Four documentation/EIRS files only. No reviews or inline threads. It must not be merged independently of PR #2.
- PR #9 — [Analog Heritage Now Playing prototype](https://github.com/hk1911369-eng/BitChord/pull/9): open, draft, unmerged; branch `feat/jmt-music-analog-now-playing`; exact head at PR creation `8c0b5e27d116bd194852912d484ca9ce8eb7c8a7`; base PR #8 branch at `5e6b9c25ef538bb8f13312b2f709906ad78ae49c`. Ten changed paths, all within the task capsule. It is stacked on PR #8 and transitively PR #2. GitHub reported mergeable true; no reviews or inline threads.

## Current implementation task

Task: `JMT-MUSIC-ANALOG-NOW-PLAYING-001`  
Branch: `feat/jmt-music-analog-now-playing`  
Starting SHA: `5e6b9c25ef538bb8f13312b2f709906ad78ae49c`.

Objective: implement a focused Analog Heritage × Modern Hi-Fi Now Playing prototype in the existing shared Compose player, preserving transport/session behavior. Logo vectorization is explicitly blocked until the original owner-supplied image bytes are available; do not redraw it from description or substitute upstream `Logo.png`.

Task capsule: `.jmt/task-capsules/JMT-MUSIC-ANALOG-NOW-PLAYING-001.json`. Root `.jmt/task-capsule.json` points to this task. Allowed paths include the shared player screen/controls/chrome, one style helper, a focused JVM test, `.github/workflows/check.yml`, implementation note, EIRS capsule/ledger and this handoff. No dependency, Gradle, backend, provider, playback engine, DSP, signing, launcher, package ID or Liquid Glass runtime changes are authorized.

## Architecture recovered

- Android and desktop share the main player implementation in `sharedUi/src/jvmSharedMain/kotlin/com/music/bitchord/ui/player/NowPlayingScreen.kt` (4,834 lines at the initial inspection; source blob SHA before this task `0860b2788af114fa47009b817d5df2f05a4cd78e`).
- `PlayerHost.kt` provides platform boundaries for settings, artwork, audio output, video/canvas, party, messages and audio pipeline.
- `PlayerControls.kt` owns scrubber, transport and action-row components.
- `PlayerChrome.kt` owns backdrop blending helpers.
- `PlayerState.kt` owns artwork and seek state.
- `sharedUi/build.gradle.kts` defines Android and JVM targets, with `jvmSharedMain` shared by both. Existing test source set is `sharedUi/src/jvmTest`.
- The existing Now Playing implementation is feature-rich and deeply stateful (queue, lyrics, output, casting, party, canvas/video, orientation, seek, gestures). This task does not replace it or modify its playback state/callback paths.

## Implementation completed in this pass

- Added `AnalogHeritagePlayerStyle.kt` with warm ivory, muted sage, aged brass and charcoal tokens.
- Applied brass progress and ivory track colors to seek and volume sliders.
- Changed the player canvas fallback to charcoal.
- Changed the track-title display moment to a restrained serif; artist metadata retains its existing sans-serif treatment.
- Changed the no-art placeholder accent to muted sage.
- Added `AnalogHeritagePlayerStyleTest.kt`, checking ivory/brass/sage contrast against charcoal.
- Added `docs/JMT_MUSIC_ANALOG_NOW_PLAYING_IMPLEMENTATION.md` documenting scope and limitations.
- Added a `Shared UI JVM tests` step (`./gradlew :sharedUi:jvmTest`) to the general Check workflow so the new shared-module regression test is actually run in CI. The task capsule was amended to allow only this one workflow file.
- The changes are visual-only. No playback engine, queue, lyrics, output routing, provider, account, media session, Canvas/video, DSP or platform host behavior was intentionally changed.

## EIRS lessons and problem-solving

Read the resume prompt, current state, problem-solving protocol, GO/NO-GO gate, root capsule, evidence ledger and lessons index. The two verified lessons are:
1. `LESSON-CI-CONTRACT-ORDER-001`: implement/test CLI contract before wiring CI callers.
2. `LESSON-GITHUB-API-TOKEN-001`: use least-privilege workflow token for GitHub REST evidence checks.
Neither is directly applicable to this Compose visual task. No debugging incident has been observed in this new task; do not invent one.

## Latest exact-SHA CI observation for PR #8

Candidate SHA: `5e6b9c25ef538bb8f13312b2f709906ad78ae49c`.
- EIRS run `51166307951`: completed SUCCESS. This proves EIRS metadata validation, tests and live evidence verification only.
- General Check run `51166308165`:
  - Backend Go job `158024570787`: completed SUCCESS; `go build ./...`, `go vet ./...`, `go test ./...` all passed.
  - Android job `158024571133`: still IN PROGRESS at latest observation. Setup steps passed; `Tests` step still running; APK build/upload pending.
- Recheck Android job before using this result. No local Gradle/Python execution, APK installation, device playback, UI rendering or accessibility checks are claimed.

## Current verification status for this implementation

- PR #9 candidate at creation: `8c0b5e27d116bd194852912d484ca9ce8eb7c8a7`.
- GitHub compare from task starting SHA confirms exactly these 10 changed paths: `.github/workflows/check.yml`, two task-capsule records, this handoff, implementation note, style helper, NowPlayingScreen, PlayerChrome, PlayerControls and the JVM style test.
- No local checkout or Gradle runtime was available; no tests or build are claimed as run locally.
- PR #9 was opened as a draft against PR #8. No workflow runs were returned for its head in the first immediate query; re-fetch Actions because workflow creation may be asynchronous. Inspect exact-SHA EIRS, sharedUi JVM tests, Android unit tests and APK build before considering the implementation verified.
- No device rendering, TalkBack, large-font, playback journey or audio output checks have been performed.

## Product and safety constraints

- Product: JMT Music, fork of BitChord; preserve GPL-3.0 and upstream attribution.
- Keep package/application ID `com.music.bitchord`.
- Preserve inherited playback, downloads, library, lyrics, integrations, accounts, audio routing, Auto, TV and Wear OS behavior.
- No DRM bypass, private API scraping, credential harvesting or unauthorized access.
- No paid APIs/services/dependencies without explicit approval.
- No merge, signing, publishing, deployment or distribution without separate explicit authorization.

## Logo dependency

The owner's black hand-drawn waveform on muted sage remains the required source. The repository's upstream `Logo.png` is not that supplied JMT artwork. Do not create a replacement mark or alter launcher assets without the original image bytes.

## Next action

Re-fetch PR #9's exact head and Actions runs. Inspect EIRS, `:sharedUi:jvmTest`, Android unit tests and `assembleDevDebug`; fix only verified failures. Then review the visual prototype on a real Android device and obtain the original waveform image before beginning logo vectorization.


## Analog Heritage Now Playing implementation task — 24 December 2026

- Active branch: feat/jmt-music-analog-now-playing; PR #9; base PR #8 at 81b8af56a45de71f8dc7432d5d19bd0dade58db8. This branch integrates PR #8, PR #6 and PR #11; root/task capsules now identify hk1911369-eng/JMT-Music.
- Existing implementation retains the shared NowPlayingScreen architecture, transport/session callbacks, queue, lyrics, output routing, party/Listen Together, Canvas/video and platform host contracts. Visual changes are limited to palette tokens, title typography, fallback canvas, placeholder and slider styling.
- Code review found the first prototype had replaced adaptive album-art slider chrome with fixed brass sliders in all contexts. This could reduce legibility over album artwork. The current correction preserves the original adaptive color-dodge slider palette when LocalPlayerChrome is active, and uses aged brass/ivory only on the charcoal fallback canvas. Regression tests cover both paths.
- Owner-supplied waveform source bytes are still unavailable in this branch. Do not vectorize from description or substitute upstream Logo.png.
- Prior candidate f8f1643dbefc826c4dc3e8d73d64ec44bb4cb8ce had EIRS run 51168216264, Check 51168215875 and TV 51168215851 successful; these runs predate PR #8/PR #11 integration and do not verify the new merge head.
- Next action: run EIRS, sharedUi JVM tests, Android unit tests/dev APK and TV build on the integrated candidate; inspect the complete diff. Then perform real-device visual, font-scale, TalkBack and transport regression checks. Keep PR #9 draft/unmerged.


## PR #9 shared UI test compile incident — 24 December 2026

- Exact candidate: 2bc95413f43bdacd7e2b14eaa30557727d981a59; Check run 51422444011, Android job 158894206560.
- Failure: Shared UI JVM test compilation stopped at AnalogHeritagePlayerStyleTest.kt lines 30 and 33 with unresolved reference Color. No test assertions ran; this is a test-source import error, not a player runtime defect.
- Fix: add the explicit androidx.compose.ui.graphics.Color import. Keep both new slider palette regression tests intact. Append the incident to .jmt/problem-solving-log.md and allowlist the log in the task capsule.
- Next action: verify sharedUi:jvmTest, Android unit tests/build and TV build on the corrected exact head. No physical-device validation is claimed.
