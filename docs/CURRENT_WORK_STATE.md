# JMT Music — CURRENT WORK STATE

Last refreshed: 23 December 2026 (Asia/Dhaka)  
Canonical repository: https://github.com/hk1911369-eng/BitChord  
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
- New implementation branch `feat/jmt-music-analog-now-playing`: created from PR #8 head `5e6b9c25ef538bb8f13312b2f709906ad78ae49c`. Task capsule commit `69081db2a05583ff039c5e079c8bf4ed0e3b973e`; root capsule pointer commit `1ac8fb10c1a9f46f8cbf8495510d470f7d9a3351`. No PR opened yet. It is intentionally stacked on PR #8 and therefore transitively PR #2.

## Current implementation task

Task: `JMT-MUSIC-ANALOG-NOW-PLAYING-001`  
Branch: `feat/jmt-music-analog-now-playing`  
Starting SHA: `5e6b9c25ef538bb8f13312b2f709906ad78ae49c`.

Objective: implement a focused Analog Heritage × Modern Hi-Fi Now Playing prototype in the existing shared Compose player, preserving transport/session behavior. Logo vectorization is explicitly blocked until the original owner-supplied image bytes are available; do not redraw it from description or substitute upstream `Logo.png`.

Task capsule: `.jmt/task-capsules/JMT-MUSIC-ANALOG-NOW-PLAYING-001.json`. Root `.jmt/task-capsule.json` now points to this task. Allowed files are narrowly scoped to the shared player screen/controls/chrome, one style helper, a focused JVM test, implementation note, EIRS capsule/ledger and this handoff. No dependency, Gradle, backend, provider, playback engine, DSP, signing, launcher, package ID or Liquid Glass runtime changes are authorized.

## Architecture recovered

- Android and desktop share the main player implementation in `sharedUi/src/jvmSharedMain/kotlin/com/music/bitchord/ui/player/NowPlayingScreen.kt` (4,834 lines; current blob SHA `0860b2788af114fa47009b817d5df2f05a4cd78e`).
- `PlayerHost.kt` provides platform boundaries for settings, artwork, audio output, video/canvas, party, messages and audio pipeline.
- `PlayerControls.kt` owns scrubber, transport and action-row components.
- `PlayerChrome.kt` owns backdrop blending helpers.
- `PlayerState.kt` owns artwork and seek state.
- `sharedUi/build.gradle.kts` defines Android and JVM targets, with `jvmSharedMain` shared by both. Existing test source set is `sharedUi/src/jvmTest`.
- The current Now Playing implementation is feature-rich and deeply stateful (queue, lyrics, output, casting, party, canvas/video, orientation, seek, gestures). Do not replace or broadly rewrite it. Make a minimal additive visual change and preserve every callback and state path.
- Existing root `Logo.png` is an upstream repository asset, not proof of the owner's supplied waveform artwork. Do not repurpose it as the new JMT logo.

## EIRS lessons and problem-solving

Read the resume prompt, current state, problem-solving protocol, GO/NO-GO gate, root capsule, evidence ledger and lessons index. The two verified lessons are:
1. `LESSON-CI-CONTRACT-ORDER-001`: implement/test CLI contract before wiring CI callers.
2. `LESSON-GITHUB-API-TOKEN-001`: use least-privilege workflow token for GitHub REST evidence checks.
Neither is directly applicable to the current Compose visual task. No debugging incident has been observed in this new task; do not invent one.

## Latest exact-SHA CI observation for PR #8

Candidate SHA: `5e6b9c25ef538bb8f13312b2f709906ad78ae49c`.
- EIRS run `51166307951`: completed SUCCESS. This proves EIRS metadata validation, tests and live evidence verification only.
- General Check run `51166308165`:
  - Backend Go job `158024570787`: completed SUCCESS; `go build ./...`, `go vet ./...`, `go test ./...` all passed.
  - Android job `158024571133`: still IN PROGRESS at latest observation. Setup steps passed; `Tests` step still running; APK build/upload pending.
- Recheck Android job before using this result. No local Gradle/Python execution, APK installation, device playback, UI rendering or accessibility checks are claimed.

## Product and safety constraints

- Product: JMT Music, fork of BitChord; preserve GPL-3.0 and upstream attribution.
- Keep package/application ID `com.music.bitchord`.
- Preserve inherited playback, downloads, library, lyrics, integrations, accounts, audio routing, Auto, TV and Wear OS behavior.
- No DRM bypass, private API scraping, credential harvesting or unauthorized access.
- No paid APIs/services/dependencies without explicit approval.
- No merge, signing, publishing, deployment or distribution without separate explicit authorization.

## Work completed in this continuation

- Recovered live repository metadata, default branch, all eight open PRs, PR #8 exact head/base, review state and exact-SHA workflow status.
- Read all mandatory EIRS continuity documents and records.
- Inspected current player architecture and confirmed the Now Playing implementation is shared across Android and desktop.
- Created isolated branch `feat/jmt-music-analog-now-playing`.
- Added implementation task capsule and pointed root capsule to it.
- No runtime code or logo assets have been changed yet.

## Next action

Continue architecture inspection around the existing NowPlayingScreen's artwork stage, background and transport composition, then implement the smallest additive Analog Heritage visual treatment with focused tests. Keep the logo work blocked until the actual source image bytes are available. Recheck PR #8 Android CI separately; do not wait for or alter PR #1 Liquid Glass work. Update this handoff and evidence ledger after implementation and exact-SHA CI.
