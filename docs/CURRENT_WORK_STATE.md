# JMT Music — CURRENT WORK STATE

Last refreshed: 24 December 2026 (Asia/Dhaka)  
Canonical repository: https://github.com/hk1911369-eng/JMT-Music  
Default branch: main  
Active branch: feat/jmt-music-analog-heritage-brand-system  
Task: JMT-MUSIC-ANALOG-HERITAGE-001  
Task base: docs/jmt-music-product-expectations at f109cf31a7f9753144076d9999aed731a3b9f6d4  
Current task objective: establish the Analog Heritage × Modern Hi-Fi design system while preserving the user-supplied waveform concept and equal representation. Documentation-only; no app/runtime changes.

## Canonical durable project memory

- Product expectations index: docs/JMT_MUSIC_PRODUCT_EXPECTATIONS.md
- Owner's GO-ON continuation prompt: docs/JMT_MUSIC_GO_ON_PROMPT.md
- Mandatory session resume: docs/JMT_MUSIC_EIRS_RESUME_PROMPT.md
- Current handoff: this file
- Release/change gate: docs/JMT_MUSIC_GO_NO_GO_PROMPT.md
- Supporting research: docs/JMT_MUSIC_2026_2046_FUTURE_PROOF_ROADMAP.md
- Problem-solving protocol: docs/JMT_MUSIC_PROBLEM_SOLVING_PROTOCOL.md
- Task capsules: .jmt/task-capsule.json and .jmt/task-capsules/
- Incident log: .jmt/problem-solving-log.md
- Verified lessons: .jmt/lessons.json
- Exact-SHA evidence: .jmt/evidence-ledger.json

Future sessions must read the product expectations and GO-ON prompt as part of the mandatory resume sequence. This repository documentation is the durable project record; chat memory is not a substitute. The requirements index distinguishes owner-established requirements, research-derived opportunities, inherited-but-unverified capabilities and verified implementation. It does not imply that every planned feature exists.

## Live pull-request state recovered 23 December 2026

| PR | Branch / head | State | Current verified notes |
|---|---|---|---|
| #1 | feature/jmt-music-rebrand-liquid-glass / 56789669ba5454e12fa0016372713a529c2c4cdb | Open, draft, unmerged | Separate optical-glass/rebrand work. Not modified by this task. No reviews or inline threads at latest check. Build and real-device visual validation not established. |
| #2 | feat/jmt-music-eirs-continuity / ba15b2a0dddf0388d52ec65bf37c0d0034dfe057 | Open, draft, unmerged | EIRS foundation. EIRS run 51123124639 passed; Check run 51123124952 passed both Android and Go jobs and uploaded Android dev APK artifact 17574552798. No reviews or inline threads at latest check. |
| #3 | feat/local-smart-mix-composer / db8c0cf020fbc54c9e40f8dea549dbb8a940a482 | Open, draft, unmerged | Local Smart Mix engine only; UI/queue integration not done. EIRS 51135986818, Check 51135986775 and TV 51135986918 all completed successfully. Android unit tests and dev APK build/upload passed; Go build/vet/test passed; TV APK build/upload passed. Android artifact 17581641098 (SHA-256 e4b31309c2bb06bb1779586ab1372a316245294c816ce683ddfe7bf7eb77de34); TV artifact 17578774247 (SHA-256 345fbbfbb047b5daea75faaa50ac6fd1997b82f32f9cb5ce657129017cee89df). No reviews or inline threads at latest check. This is CI evidence only, not device/user-journey validation. |
| #4 | docs/jmt-music-2026-2046-roadmap / 7cef6c5bab9ca0ccd5803bb21fcc8e33673a75cb | Open, draft, unmerged | Long-term research roadmap; source-backed direction, not proof of implementation. |
| #5 | chore/gradle-ci-job-timeouts / d0909611dfdd2ae43153788df1088cab708fe8fb | Open, draft, unmerged | Adds job-level 45-minute timeouts to Android and Android TV CI jobs. EIRS 51138105033 passed; TV 51138104893 passed and uploaded artifact 17581229564 (SHA-256 063215e51d6f587ac76ccd399273c81af2d56cc7af15973629e27b5c1d31070e). Check 51138105060: Go build/vet/test passed; Android tests passed; dev APK build was still in progress at last inspection, upload pending. No reviews or inline threads at latest check. Timeout enforcement has not been demonstrated. |

All listed PRs were open, draft and unmerged at recovery. No merge, signing, publishing, deployment or distribution was performed. PR #1 was not changed. PR #4 review feedback was not separately inspected during this recovery.

## Current documentation-consolidation task

Created branch: docs/jmt-music-product-expectations  
Base SHA: ba15b2a0dddf0388d52ec65bf37c0d0034dfe057  
Task capsule: .jmt/task-capsules/JMT-MUSIC-PRODUCT-EXPECTATIONS-001.json

Files added:
- docs/JMT_MUSIC_PRODUCT_EXPECTATIONS.md — consolidated product direction and requirements.
- docs/JMT_MUSIC_GO_ON_PROMPT.md — owner's supplied GO-ON prompt, preserved and extended with canonical docs to read.

File updated:
- docs/JMT_MUSIC_EIRS_RESUME_PROMPT.md — now mandates reading the product expectations and GO-ON prompt and clarifies requirement/opportunity/verification distinctions.

Acceptance boundaries:
- Documentation-only. No app/runtime source, dependencies, workflows, signing, release or deployment files are in scope.
- The requirements document is a durable index, not a claim that all requirements are implemented.
- Open questions remain open until owner approval; research-derived opportunities are not silently promoted to commitments.
- Every changed file must be fetched back from GitHub and the final PR diff must be checked against the task capsule allowlist.
- EIRS CI must pass on the exact final PR head SHA.

## EIRS foundation and verified lessons

The EIRS repository system includes session recovery, problem-solving protocol, task capsules, append-only incident log, structured lesson retrieval, exact-SHA evidence ledger and GO/NO-GO gate.

Verified lessons:
1. LESSON-CI-CONTRACT-ORDER-001 — implement and test a CLI contract before changing workflow callers.
2. LESSON-GITHUB-API-TOKEN-001 — use the workflow-provided least-privilege token for GitHub REST evidence checks.

The Smart Mix and CI timeout work are separate tasks. Do not conflate their evidence or change their candidate SHAs while their workflows are active.

## Next action

1. Fetch/read back the two new docs, updated resume prompt, task capsule and this handoff from docs/jmt-music-product-expectations.
2. Verify all changed paths against the capsule allowlist and inspect the complete diff.
3. Open a draft PR against feat/jmt-music-eirs-continuity; do not merge.
4. Verify fresh EIRS/Check workflows on the exact documentation PR head SHA. No Android app tests are applicable to this documentation-only change.
5. Continue PR #5 CI observation without moving its candidate SHA. If Android dev APK build/upload finishes, record the exact outcome; the 45-minute timeout remains unexercised unless a job actually reaches it.
6. Smart Mix PR #3's CI gates have now passed on its exact SHA, but do not begin UI integration until the engine task's capsule/evidence/handoff are formally updated and the task is closed. Then create a separate capsule and PR for Compose UI and playback-queue integration.
7. Keep all release decisions on GO/NO-GO evidence. Never merge, sign, publish, deploy or distribute without explicit owner authorization.


## Live addendum — PR #6 opened, 23 December 2026

- Draft PR #6: https://github.com/hk1911369-eng/JMT-Music/pull/6
- Title: docs: consolidate JMT Music product expectations and GO-ON continuity
- Base: `feat/jmt-music-eirs-continuity` at `ba15b2a0dddf0388d52ec65bf37c0d0034dfe057`.
- Branch: `docs/jmt-music-product-expectations`. PR head at creation: `6bd52e2091fcfe33845a8da0c9ee25379ce3859b`. The handoff update below will advance the branch; always recover the live head from GitHub before relying on a SHA.
- PR #6 is open, draft and unmerged. No submitted reviews or inline review threads at the latest check. GitHub reports mergeable after its initial calculation.
- Exact changed paths: `.jmt/task-capsules/JMT-MUSIC-PRODUCT-EXPECTATIONS-001.json`, `docs/CURRENT_WORK_STATE.md`, `docs/JMT_MUSIC_EIRS_RESUME_PROMPT.md`, `docs/JMT_MUSIC_GO_ON_PROMPT.md`, `docs/JMT_MUSIC_PRODUCT_EXPECTATIONS.md`. All five are within the capsule allowlist.
- All five files were fetched back from GitHub after writes. Readback confirmed expected sections and continuation rules. The complete PR diff was inspected; no app/runtime, dependency, workflow, signing, release or deployment paths are changed.
- No workflow runs were present yet for the PR creation SHA at the time of inspection. Fresh EIRS/Check workflows must pass on the live final PR head after this handoff commit.
- No merge or release action was taken.

**Superseding next action:** recover PR #6's current live head after this handoff update; inspect its exact changed paths and run EIRS/Check workflows. If this documentation-only PR passes on its exact head and receives review, retain it as a draft until owner authorization. Continue monitoring PR #5 without moving its SHA. PR #3's EIRS, Android/Go Check and TV CI all passed on exact head `db8c0cf020fbc54c9e40f8dea549dbb8a940a482`; next, formally update its task capsule, evidence ledger and handoff, then close the engine task before opening a separate Smart Mix UI/queue integration task.


## Canonical repository identity correction — 24 December 2026

- PR #6 task capsule and product/continuation documents previously repeated the pre-rename BitChord repository as canonical. Corrected the active repository identity to `hk1911369-eng/JMT-Music`; the former `hk1911369-eng/BitChord` name is explicitly described as the same renamed repository.
- Updated the task capsule's canonical repository field and owner decision. Updated canonical repository links in the product expectations, GO-ON prompt, resume prompt and current-state header/PR links.
- Historical evidence references and historical BitChord run URLs are intentionally unchanged. No runtime source, workflow, dependency, signing or release files changed.
- PR #6 remains a documentation-only draft stacked on PR #2; candidate before this identity-only correction: `5b7f782045f7d74b5212c0aae813cf6e753b8217`. Next action: verify EIRS and Check workflows on the new exact head, then review the updated diff and keep the PR draft/unmerged.


## Product expectations documentation task — 24 December 2026

- Active branch: docs/jmt-music-product-expectations; PR #6; candidate commit before dependency integration: 7452773b13b46f5eda4c806f0ff3b27709f7a0a0.
- PR #6's first canonical-identity correction updated the product expectations, GO-ON prompt, resume prompt, task capsule and handoff to hk1911369-eng/JMT-Music, retaining hk1911369-eng/BitChord as the former repository name. Historical evidence URLs were not rewritten.
- EIRS run 51420429384 failed on the PR #6 candidate because its old PR #2 base contained the pre-rename verifier, which reported EVD-EIRS-001 and EVD-EIRS-002 as belonging to a different repository after GitHub's rename redirect. This failure is documented, not hidden.
- PR #6 was retargeted to PR #11 (fix/eirs-canonical-identity-base). Its branch is now integrated with PR #11 as the first parent and its own documentation changes as the second parent. The merged tree retains PR #11's canonical root capsule, repository-aware verifier and regression tests, while adding the product expectations and GO-ON docs.
- The active resume prompt now requires reading the product expectations and GO-ON prompt. The product task capsule explicitly depends on PR #11.
- Next action: verify EIRS and Check on the integrated exact head; inspect PR #6's diff relative to PR #11 and ensure only the five allowlisted documentation/task files are changed. Keep PR #6 draft and unmerged.


## Integrated product-expectations candidate verification — 24 December 2026

- PR #6 current integrated candidate: 62a491e5e6c08c91e4d196f0fa862bebdff8503f; base PR #11 head d5613a8c0aca22aa678f49918f6f86d32c70d19f. The merge commit has PR #11 as first parent and the product-doc branch candidate 7452773b13b46f5eda4c806f0ff3b27709f7a0a0 as second parent.
- PR #6 changed paths relative to PR #11 are exactly five allowlisted files: task capsule, current work state, EIRS resume prompt, GO-ON prompt and product expectations.
- EIRS run 51420870672, job 158888823681, passed on the integrated candidate: metadata validation passed, 12 unit tests passed and both historical evidence references passed live verification. The earlier EIRS failure 51420429384 belongs to the pre-integration PR #2-based candidate and remains recorded as a superseded failure.
- Android/Go Check did not run for this documentation-only PR update; no runtime source or build configuration changed. PR #6 remains draft, unmerged and dependent on PR #11.
- Next action: inspect PR #6's full diff relative to PR #11, confirm the five-file allowlist and maintain the dependency order. No app/device validation is relevant to this documentation-only task.


## Analog Heritage design-system task — 24 December 2026

- Active branch: feat/jmt-music-analog-heritage-brand-system; PR #8; integrated candidate before this handoff commit: 09e8bc503cfa7ec6a54217c6d73bae77f5e070ea; base PR #6 at f109cf31a7f9753144076d9999aed731a3b9f6d4. The branch integrates PR #6 and transitively PR #11; root/task capsules identify the canonical JMT-Music repository.
- The design specification defines Analog Heritage × Modern Hi-Fi, brand line “Analog Soul. Digital Freedom.”, equal founder dignity in the supplied waveform concept, palette/material/type/motion/accessibility guidance and intended Home, Now Playing, Library, Sound Studio and Discovery experiences.
- This task remains documentation-only. No app/runtime, launcher/logo asset, playback, dependency, package ID, signing, provider, Liquid Glass or release files are changed. The original owner-supplied logo image bytes are not present in this branch, so vectorization and platform icon generation are not claimed.
- PR #8 changed paths relative to PR #6 are limited to the active root capsule, dedicated design task capsule, current handoff and design-system document. PR remains draft/unmerged.
- Next action: verify EIRS on the current exact head, inspect the PR #8 diff relative to PR #6 and keep the PR draft. The next implementation task is the Now Playing prototype on top of this design specification.
