# JMT Music — CURRENT WORK STATE

Last refreshed: 23 December 2026 (Asia/Dhaka)  
Canonical repository: https://github.com/hk1911369-eng/BitChord  
Default branch: `main`; main SHA `7fea3d11b6e76d142ff78ce36fd24034c820cac0`.

## Live pull-request map

- PR #1 — rebrand + Liquid Glass: open, draft, unmerged; head `56789669ba5454e12fa0016372713a529c2c4cdb`, base main. Keep separate from this design task. Latest previously inspected candidate checks had Android tests and TV build failures; refresh before any decision.
- PR #2 — EIRS foundation: open, draft, unmerged; head `ba15b2a0dddf0388d52ec65bf37c0d0034dfe057`, base main. Exact-head workflow runs 51123124639 (EIRS) and 51123124952 (General Check) were both successful. These do not prove app/device behavior.
- PR #3 — local Smart Mix composer: open, draft, stacked on PR #2; head `6504b41e2196d75cc737af0ab443613b72b597e4`.
- PR #4 — long-range roadmap: open, draft, stacked on PR #2; head `7cef6c5bab9ca0ccd5803bb21fcc8e33673a75cb`.
- PR #5 — Gradle CI timeouts: open, draft, stacked on PR #2; head `d0909611dfdd2ae43153788df1088cab708fe8fb`.
- PR #6 — product expectations / GO-ON continuity: open, draft, stacked on PR #2; head `5b7f782045f7d74b5212c0aae813cf6e753b8217`.
- PR #7 — Smart Mix UI/queue: open, draft, stacked on PR #3; head `819070e751ab88c0306e48eeef6472c41ea20bb2`.
- PR #8 — [Analog Heritage design system](https://github.com/hk1911369-eng/BitChord/pull/8): open, draft, unmerged; branch `feat/jmt-music-analog-heritage-brand-system`; base PR #2 branch `feat/jmt-music-eirs-continuity`; current head is tracked by this handoff commit. PR #8 has four documentation/EIRS metadata paths only. It is intentionally stacked and must not merge before PR #2.

## Current task: JMT-MUSIC-ANALOG-HERITAGE-001

Direction: **Analog Heritage × Modern Hi-Fi**. Brand line: **Analog Soul. Digital Freedom.**

The experience draws from gramophones, musical instruments, shellac/vinyl records, reel-to-reel and cassette machines, vintage radios and classic hi-fi. Historical references shape materials, motion and control language; they do not override modern Android usability, accessibility, speed or playback reliability.

Logo concept: preserve the owner's supplied black hand-drawn waveform on muted sage. Its meaning is three equal founder voices—Jayed, Mohammad and Talha—forming one continuous musical signal. Do not force literal J/M/T letters or unequal hierarchy. The actual original image bytes must be used for a faithful vector master; no generic replacement logo is acceptable.

## Scope and implementation status

Completed on PR #8:
- `docs/JMT_MUSIC_ANALOG_HERITAGE_DESIGN_SYSTEM.md`: brand thesis, logo principles, historical vocabulary, tokens, core-screen intent, motion/accessibility, platform expression, implementation sequence and acceptance criteria.
- `.jmt/task-capsules/JMT-MUSIC-ANALOG-HERITAGE-001.json`: focused allowlist/denylist and acceptance/verification plan.
- `.jmt/task-capsule.json`: current task pointer.
- This handoff.

No app/runtime code, artwork, launcher assets, playback, dependencies, package ID, signing, provider integration or Liquid Glass implementation changed. No logo vectorization or UI prototype has been completed. No merge, signing, release or distribution occurred.

## EIRS and verification

Mandatory EIRS resume prompt, current state, problem-solving protocol, GO/NO-GO gate, root capsule, evidence ledger and lessons index were read from PR #2 head. Existing lessons concern CI command sequencing and authenticated Actions API access; neither is a direct design-task match.

All four PR #8 files were read back from GitHub after the first commit. PR #8's first commit was `5e653eaeb45669b62a31cccf41b38b398c365ddd`; its first workflow observation showed Android, Backend · Go and EIRS jobs queued, then in progress. Those checks do not verify a later handoff commit. No completed exact-head checks are claimed here.

## GO/NO-GO status

**NO-GO for merge/release at present.** Candidate is documentation-only, but exact-head checks are not yet complete and no human visual/device sign-off exists. Product listening journeys, audio correctness, accessibility rendering and platform behavior are not tested by this design document.

## Next action

Refresh PR #8's exact head and CI after this handoff update. If documentation checks pass, start a separate implementation capsule for (1) original-image-backed logo/vector proof and icon asset matrix, then (2) a Now Playing prototype. Keep runtime implementation isolated from PR #1's Liquid Glass work and preserve `com.music.bitchord`, GPL-3.0, attribution and signing/update continuity.


## Analog Heritage design-system task — 24 December 2026

- Active branch: feat/jmt-music-analog-heritage-brand-system; PR #8; base PR #6 head f109cf31a7f9753144076d9999aed731a3b9f6d4. The branch integrates PR #6 and transitively PR #11; root/task capsules identify the canonical JMT-Music repository.
- The design specification defines Analog Heritage × Modern Hi-Fi, brand line “Analog Soul. Digital Freedom.”, equal founder dignity in the supplied waveform concept, palette/material/type/motion/accessibility guidance and the intended Home, Now Playing, Library, Sound Studio and Discovery experience.
- This task remains documentation-only. No app/runtime, launcher/logo asset, playback, dependency, package ID, signing, provider, Liquid Glass or release files are changed. The original owner-supplied logo image bytes are not present in this branch, so vectorization and platform icon generation are not claimed.
- PR #8 changed paths are limited to the active root capsule, dedicated design task capsule, current handoff and design-system document. PR remains draft/unmerged.
- Next action: inspect the exact PR #8 diff relative to PR #6, run EIRS on the integrated head and keep the PR draft. The next implementation task is the Now Playing prototype on top of this design specification.
