# JMT Music — CURRENT WORK STATE

Last refreshed: 24 December 2026 (Asia/Dhaka).  
Canonical repository: https://github.com/hk1911369-eng/JMT-Music  
Former repository name: `hk1911369-eng/BitChord` (same repository, renamed).  
Default branch: `main`; latest recovered main SHA: `7fea3d11b6e76d142ff78ce36fd24034c820cac0`.

## Live project structure

- PR #2 — EIRS foundation: open, draft, unmerged; branch `feat/jmt-music-eirs-continuity`; head `ba15b2a0dddf0388d52ec65bf37c0d0034dfe057`; base `main`.
- PR #8 — Analog Heritage design system: open, draft, unmerged; branch `feat/jmt-music-analog-heritage-brand-system`; head `5e6b9c25ef538bb8f13312b2f709906ad78ae49c`; base PR #2 branch.
- PR #9 — Analog Heritage Now Playing prototype: open, draft, unmerged; branch `feat/jmt-music-analog-now-playing`; head `f8f1643dbefc826c4dc3e8d73d64ec44bb4cb8ce`; base PR #8 branch.
- PR #10 — EIRS canonical repository identity repair: open, draft, unmerged; branch `fix/eirs-canonical-identity`; base PR #9 at `f8f1643dbefc826c4dc3e8d73d64ec44bb4cb8ce`. Last known branch tip before this handoff update: `df4dfbeabc2907be9e10769ec1f1faa2029334ee`. Re-fetch the live PR head on every resume because this handoff itself is committed to the branch.

PR #1 Liquid Glass work remains separate. Do not merge any stacked PR independently of its prerequisites. `main`, PR #8 and PR #9 were not modified by this identity repair.

## Active task: JMT-MUSIC-EIRS-IDENTITY-001

Branch: `fix/eirs-canonical-identity`  
Starting SHA: `f8f1643dbefc826c4dc3e8d73d64ec44bb4cb8ce`  
Stacked on: `feat/jmt-music-analog-now-playing` (PR #9).  
Task capsule: `.jmt/task-capsules/JMT-MUSIC-EIRS-IDENTITY-001.json`.  
Plan: `docs/superpowers/plans/2026-12-24-eirs-canonical-identity.md`.

### Root cause confirmed

The repository was renamed from `hk1911369-eng/BitChord` to `hk1911369-eng/JMT-Music`, but EIRS still required the old name for the active capsule and historical evidence, hardcoded the old repository in API URLs, and compared every returned run against that old name. This made the green EIRS workflow misleading for the renamed repository.

### Implementation completed; exact-SHA verification pending

- `scripts/jmt_eirs.py` now requires `hk1911369-eng/JMT-Music` for the active capsule.
- Evidence records retain their original repository identity. Each GitHub Actions URL must match its evidence record's repository.
- Live verification constructs the API URL from each evidence record. It accepts the record's own repository or the one explicit known rename destination (`hk1911369-eng/BitChord` → `hk1911369-eng/JMT-Music`). Unrelated returned repositories are rejected.
- Added regression tests for stale active identity, historical evidence compatibility, evidence URL mismatch, current-repository URL construction, historical rename redirect acceptance and unrelated-repository rejection.
- The test-first commit preceded the implementation commit.
- Added a focused task capsule, updated the root task pointer, corrected the EIRS resume prompt and added an implementation plan.
- The historical `.jmt/evidence-ledger.json` has not been edited.

### Changed paths in this task

1. `docs/superpowers/plans/2026-12-24-eirs-canonical-identity.md`
2. `tests/test_jmt_eirs.py`
3. `scripts/jmt_eirs.py`
4. `.jmt/task-capsules/JMT-MUSIC-EIRS-IDENTITY-001.json`
5. `.jmt/task-capsule.json`
6. `docs/JMT_MUSIC_EIRS_RESUME_PROMPT.md`
7. `docs/CURRENT_WORK_STATE.md`

All are within the active capsule allowlist. No app runtime, backend, dependencies, Gradle, signing, package ID, provider, DSP or evidence-ledger paths are in scope.

### Verification status

- The verified lesson index was inspected. The CI contract-order and GitHub Actions token lessons were reviewed; neither changes the repository-identity fix. The token lesson remains relevant to preserving the existing `GH_TOKEN` behavior and least-privilege workflow permissions.
- GitHub confirmed historical run IDs `51122004853` and `51122131812` remain accessible under the renamed repository path. This motivated the explicit old-name-to-canonical redirect mapping; the ledger itself remains historical and unchanged.
- The EIRS workflow query immediately after PR creation returned no runs for the initial test-only head. Subsequent exact-head queries also returned no associated runs. No test/build result is claimed.
- No local Python or Gradle execution is claimed.
- The 12-test EIRS suite and both EIRS CLI checks still require execution on the final PR #10 head.
- No device, playback, audio-output, accessibility or release verification is part of this EIRS-only repair.

## PR #9 — Analog Heritage Now Playing

Candidate SHA: `f8f1643dbefc826c4dc3e8d73d64ec44bb4cb8ce`.  
PR #9 remains open, draft and unmerged, stacked on PR #8. Prior exact-SHA CI runs were Android/Go Check `51168215875`, EIRS `51168216264`, and TV `51168215851`. Those jobs passed, but the EIRS result was not trustworthy because of the repository identity defect. No reviews or inline review threads were present at the last live check.

The prototype remains a first-pass visual treatment, not a complete redesign or device-verified player. Slider contrast over varied album artwork, device rendering, TalkBack, large fonts, playback journeys and physical audio output remain unverified.

## Product and safety constraints

- Product: JMT Music, fork of BitChord; preserve GPL-3.0 and upstream attribution.
- Production application ID: `com.music.bitchord`; development ID: `com.dev.bitchord`.
- Preserve inherited playback, downloads, library, lyrics, integrations, accounts, audio routing, Android Auto, TV and Wear OS behavior.
- No DRM bypass, private API scraping, credential harvesting or unauthorized access.
- No paid APIs/services/dependencies without explicit approval.
- Do not change signing, merge, publish, deploy or distribute without separate explicit authorization.

## Logo dependency

The owner's black hand-drawn waveform on muted sage remains the required source. The upstream `Logo.png` is not the supplied JMT artwork. Do not invent a replacement or alter launcher assets without the original image bytes.

## Next action

Re-fetch PR #10's final exact head and workflow runs. Execute the 12-test EIRS suite, `python3 scripts/jmt_eirs.py --check` and `python3 scripts/jmt_eirs.py --verify-live` on that same SHA. Review the complete diff and read back all seven changed paths. Keep PR #10 draft and unmerged pending exact-SHA evidence and independent review.

## Latest continuation attempt — 24 December 2026

- Recovered live PR #10 head: `2d92c4dbec3b5c24e222f221b2e25bb3d98d8cdb`; base remains PR #9 SHA `f8f1643dbefc826c4dc3e8d73d64ec44bb4cb8ce`. PR #10 is still open, draft, unmerged and reported mergeable. Changed paths remain the seven paths listed above; no reviews, inline threads or comments were found.
- The candidate has zero associated `pull_request` and `push` workflow runs, zero branch-filtered runs, and no commit status contexts. The EIRS workflow source exists on `fix/eirs-canonical-identity` and declares `workflow_dispatch`, but the GitHub Actions web UI did not expose Run workflow. The GitHub contents API also returned 404 for `.github/workflows/jmt-eirs.yml` on `main`; the workflow dispatch attempt therefore did not occur. The Actions workflow metadata endpoint reports the workflow as active, which is not evidence of a run on this candidate.
- The browser automation reported that it clicked GitHub's re-enable-workflows confirmation during navigation. GitHub currently reports the workflow state as active. This was an unintended settings side effect of the dispatch attempt; no files, branches, PR state or merges were changed by that browser run.
- No EIRS tests, `--check`, `--verify-live`, Android tests or builds were executed on this candidate. Do not infer success from historical PR #9 runs; they are for a different SHA.
- Exact next action: obtain an authorized GitHub Actions `workflow_dispatch` path or a runner with Actions write access and dispatch `jmt-eirs.yml` for `fix/eirs-canonical-identity`; then verify the run's repository, exact head SHA, jobs and conclusion. Do not add the workflow to `main`, change the default branch, merge, or alter PR status merely to expose the UI control. If dispatch remains unavailable, leave PR #10 draft and report verification blocked.

## Subsequent exact-head CI recovery — 24 December 2026 (Asia/Dhaka)

The earlier zero-run observation above was accurate at that inspection time, but became stale. A later live query found the PR workflows for the handoff commit:

- PR #10 candidate head: `05dfaf11e11c05f498916d070b08ec93863f9f27`; base: PR #9 head `f8f1643dbefc826c4dc3e8d73d64ec44bb4cb8ce`.
- EIRS workflow run **51406280218** (job **158838439242**) completed **success**. Run metadata identifies repository `hk1911369-eng/JMT-Music`, branch `fix/eirs-canonical-identity`, and head SHA `05dfaf11e11c05f498916d070b08ec93863f9f27`. Job logs confirm `python scripts/jmt_eirs.py --check` passed, all **12** `test_jmt_eirs.py` tests passed, and `python scripts/jmt_eirs.py --verify-live` passed with **2** historical evidence references checked. The historical ledger remains unchanged.
- Important precision: the pull_request runner checked out GitHub's synthetic merge commit `ebd752c933cd65617a0d7b45f3ec2c67fad6bbc3` (PR #10 head merged into PR #9 base), while run metadata's `head_sha` is the exact PR head above. Thus this is a passing PR merge-candidate run, not a push-event run on the isolated head ref.
- General Check workflow run **51406280180** is still **in_progress** on the same PR head / merge candidate. Backend job **158838440004** completed successfully: `go build ./...`, `go vet ./...`, `go test ./...`. Android job **158838439225** remains in progress at `Shared UI JVM tests`; Android unit tests, dev APK build and artifact upload have not started. The current `.github/workflows/check.yml` has no job-level timeout; PR #5's separate timeout branch is not in this PR's base stack. No Android result or APK artifact is claimed.
- PR #10 remains open, draft and unmerged; no reviews or review threads were found. No source paths outside the seven-file task allowlist changed.
- Exact next action: monitor run 51406280180. If Android remains stalled, preserve the run as an incident/evidence and handle CI timeout work in its own task/PR rather than expanding this EIRS capsule. Keep PR #10 draft pending human review and the relevant CI outcome.

## Latest candidate verification — 24 December 2026 (Asia/Dhaka)

- PR #10 head at start of this handoff update: `fbde38dbf8feec42be432e6b0b7c455b94112b84`; base remains `f8f1643dbefc826c4dc3e8d73d64ec44bb4cb8ce`. PR #10 remains open/draft/unmerged. Seven changed paths still match the task capsule allowlist; no reviews or review threads were found.
- EIRS run **51406917895**, job **158840659002**, completed **success** for repository `hk1911369-eng/JMT-Music`, branch `fix/eirs-canonical-identity`, head SHA `fbde38dbf8feec42be432e6b0b7c455b94112b84`. Job logs confirm structural validation, all **12** EIRS tests, and live evidence verification passed; both historical ledger references were checked. This is the latest passing EIRS evidence.
- General Check run **51406917938** is still **in_progress** on the same PR head. Android job **158840864121** is in progress at `Shared UI JVM tests`; Android unit tests and dev APK build have not started. Backend job **158840865040** is in progress at Go setup; no Go result for this newer run is claimed yet.
- Earlier Check run **51406280180** remains in progress on previous head `05dfaf11e11c05f498916d070b08ec93863f9f27`; its Go job passed, but Android remained at `Shared UI JVM tests`. Do not treat that older run as evidence for the latest head.
- Important PR workflow nuance: GitHub run metadata records the PR head SHA, but `pull_request` jobs check out the synthetic PR merge ref. The prior EIRS run on head `05df...` checked out merge commit `ebd752c933cd65617a0d7b45f3ec2c67fad6bbc3`; inspect the corresponding merge SHA for each later run when recording what the runner actually tested.
- Exact next action: re-fetch PR #10's head after this handoff commit, then monitor the newly triggered EIRS and Check runs. If Android JVM tests remain stalled, create a separate scoped CI-timeout task rather than expanding the EIRS identity capsule. Keep PR #10 draft pending independent review; do not merge or release.
