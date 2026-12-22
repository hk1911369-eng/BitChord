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
