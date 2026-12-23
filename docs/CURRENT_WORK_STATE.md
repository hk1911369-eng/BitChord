# JMT Music — CURRENT WORK STATE

Last refreshed: 24 December 2026 (Asia/Dhaka).  
Canonical repository: https://github.com/hk1911369-eng/JMT-Music  
Former repository name: `hk1911369-eng/BitChord` (same repository, renamed).  
Default branch: `main`; latest recovered main SHA: `7fea3d11b6e76d142ff78ce36fd24034c820cac0`.

## Live project structure

- PR #2 — EIRS foundation: open, draft, unmerged; branch `feat/jmt-music-eirs-continuity`; head `ba15b2a0dddf0388d52ec65bf37c0d0034dfe057`; base `main`.
- PR #8 — Analog Heritage design system: open, draft, unmerged; branch `feat/jmt-music-analog-heritage-brand-system`; head `5e6b9c25ef538bb8f13312b2f709906ad78ae49c`; base PR #2 branch.
- PR #9 — Analog Heritage Now Playing prototype: open, draft, unmerged; branch `feat/jmt-music-analog-now-playing`; head `f8f1643dbefc826c4dc3e8d73d64ec44bb4cb8ce`; base PR #8 branch.
- PR #10 — EIRS canonical repository identity repair: open, draft, unmerged; branch `fix/eirs-canonical-identity`; base PR #9 at `f8f1643dbefc826c4dc3e8d73d64ec44bb4cb8ce`. Its head before this handoff update was `1f4cc8ffd30bbb3c56369cebdf9fc6bc391dc952`. Re-fetch the live PR head on every resume because this handoff itself is committed to the branch.

PR #1 Liquid Glass work remains separate. Do not merge any stacked PR independently of its prerequisites. `main`, PR #8 and PR #9 were not modified by this identity repair.

## Active task: JMT-MUSIC-EIRS-IDENTITY-001

Branch: `fix/eirs-canonical-identity`  
Starting SHA: `f8f1643dbefc826c4dc3e8d73d64ec44bb4cb8ce`  
Stacked on: `feat/jmt-music-analog-now-playing` (PR #9).  
Task capsule: `.jmt/task-capsules/JMT-MUSIC-EIRS-IDENTITY-001.json`.  
Plan: `docs/superpowers/plans/2026-12-24-eirs-canonical-identity.md`.

### Root cause confirmed

The repository was renamed from `hk1911369-eng/BitChord` to `hk1911369-eng/JMT-Music`, but EIRS still:
- Required the active capsule's `repository.full_name` to be the former name.
- Rejected evidence records not using the former name.
- Constructed every GitHub Actions API URL using the former repository.
- Compared every live run against the former repository.

This made the green EIRS workflow misleading for the renamed repository.

### Implementation in progress

- Added regression tests for rejecting a stale active capsule, preserving historical BitChord evidence, rejecting a GitHub Actions URL/repository mismatch, and constructing live API URLs from each evidence record's repository.
- Updated `scripts/jmt_eirs.py` to require `hk1911369-eng/JMT-Music` for the active capsule, validate historical evidence using its own `owner/name` and URL, and query/compare live runs against the record-specific repository.
- Added a focused task capsule and set the root task pointer to this identity-repair task.
- Corrected the EIRS resume prompt to distinguish the canonical repository from the former name.
- Added the implementation plan.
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

- The verified lesson index was inspected. The CI contract-order and GitHub Actions token lessons were reviewed; neither changes the repository-identity fix. The token lesson remains relevant to keeping the verifier's existing `GH_TOKEN` behavior and least-privilege workflow permissions.
- The test-first commit was pushed before the implementation commit. A workflow query immediately after opening PR #10 returned no runs for that initial test-only head; the branch has since advanced. Re-fetch Actions for the final live head.
- No local Python or Gradle execution is claimed.
- The new tests and implementation have not yet been confirmed by a completed workflow on the final candidate SHA.
- No device, playback, audio-output, accessibility or release verification is part of this EIRS-only repair.

## PR #9 — Analog Heritage Now Playing

Candidate SHA: `f8f1643dbefc826c4dc3e8d73d64ec44bb4cb8ce`.  
PR #9 remains open, draft and unmerged, stacked on PR #8. The prior exact-SHA CI runs were Android/Go Check `51168215875`, EIRS `51168216264`, and TV `51168215851`. Those jobs passed, but the EIRS result was not trustworthy because of the repository identity defect. No reviews or inline review threads were present at the last live check.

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

Re-fetch PR #10's final exact head and workflow runs. Confirm the EIRS tests first, then `--check` and `--verify-live` pass on that same SHA. Review the complete diff and read back all seven changed paths. Keep PR #10 draft and unmerged pending independent review.
