# JMT Music — CURRENT WORK STATE

Last refreshed: 23 December 2026 (Asia/Dhaka)  
Canonical repository: https://github.com/hk1911369-eng/BitChord  
Default branch: `main`  
Main SHA: `7fea3d11b6e76d142ff78ce36fd24034c820cac0`

## Live pull-request map

- PR #1 — [Start JMT Music rebrand and Liquid Glass transformation](https://github.com/hk1911369-eng/BitChord/pull/1): open, draft, unmerged; head `56789669ba5454e12fa0016372713a529c2c4cdb`; base main. It combines app-name/optical-glass/product-research changes and remains separate. Latest known workflow evidence from the earlier handoff had Android tests and TV build failing; re-fetch current runs before any decision. Do not treat this as a verified release candidate.
- PR #2 — [Add JMT Music EIRS continuity and problem-solving system](https://github.com/hk1911369-eng/BitChord/pull/2): open, draft, unmerged; head `ba15b2a0dddf0388d52ec65bf37c0d0034dfe057`; base main. Latest fetched PR workflows: EIRS run 51123124639 success and General Check run 51123124952 success on this exact SHA. This does not prove app/device behavior.
- PR #3 — Smart Mix composer: open, draft, stacked on PR #2; head `6504b41e2196d75cc737af0ab443613b72b597e4`.
- PR #4 — long-range roadmap: open, draft, stacked on PR #2; head `7cef6c5bab9ca0ccd5803bb21fcc8e33673a75cb`.
- PR #5 — Gradle CI timeouts: open, draft, stacked on PR #2; head `d0909611dfdd2ae43153788df1088cab708fe8fb`.
- PR #6 — product expectations / GO-ON continuity: open, draft, stacked on PR #2; head `5b7f782045f7d74b5212c0aae813cf6e753b8217`.
- PR #7 — Smart Mix UI/queue: open, draft, stacked on PR #3; head `819070e751ab88c0306e48eeef6472c41ea20bb2`.

No reviews or inline comments were returned for PR #2 in the latest inspection. Do not infer review status for other PRs.

## Current task: JMT-MUSIC-ANALOG-HERITAGE-001

Branch: `feat/jmt-music-analog-heritage-brand-system`  
Starting SHA: `ba15b2a0dddf0388d52ec65bf37c0d0034dfe057` (PR #2 head)  
Stacked on PR #2; keep the new design work isolated from PR #1's Liquid Glass implementation.

Owner-directed direction: **Analog Heritage × Modern Hi-Fi**. Brand line: **Analog Soul. Digital Freedom.** The app should draw from gramophones, musical instruments, shellac/vinyl, reel-to-reel and cassette machines, vintage radios and classic hi-fi. Keep modern Android usability, accessibility, performance and playback reliability.

Logo concept: preserve the supplied black hand-drawn waveform on muted sage. Its intended meaning is three equal founder voices—Jayed, Mohammad and Talha—forming one continuous musical signal. Do not force J/M/T letterforms or assign unequal visual hierarchy. Refine the original into a clean vector master only after working from the actual source image bytes; no replacement generic mark.

Design scope: design specification and EIRS records only. No runtime code, launcher assets, playback, dependencies, package ID, signing, provider integration or Liquid Glass changes in this phase.

## EIRS continuity

Mandatory docs read from PR #2 head: resume prompt, current state, problem-solving protocol, GO/NO-GO gate, root task capsule, evidence ledger and lessons index. Existing lessons cover CI command sequencing and authenticated GitHub Actions evidence retrieval; neither is directly applicable to this design-only work.

The root EIRS checker requires a version-1 capsule, exact 40-character starting SHA, allowed/prohibited path arrays, non-empty acceptance/verification arrays, and valid risk level. Do not add unobserved evidence or invent a lesson.

## Next action

Complete the isolated design-system specification and task capsule, create a focused draft PR stacked on PR #2, read back all changed files, and inspect the exact-SHA CI result. After the design is accepted, proceed to the source-image-backed vector logo proof and Now Playing prototype under a new implementation task capsule. Keep release status NO-GO until all applicable GO/NO-GO gates are evidenced.
