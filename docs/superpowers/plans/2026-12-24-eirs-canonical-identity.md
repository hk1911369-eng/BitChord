# EIRS Canonical Repository Identity Implementation Plan

> **Execution:** Implemented on the PR #11 branch; exact candidate verification observed on 24 December 2026.

**Goal:** Repair EIRS so the active project capsule requires `hk1911369-eng/JMT-Music`, while historical evidence retains and verifies its original repository identity.

**Architecture:** Keep one explicit canonical repository constant for the active capsule. Treat evidence records as historical facts: validate each record's repository syntax and its GitHub Actions URL, then construct live API requests from that record. GitHub may redirect the former repository URL after a rename; accept only the explicit known rename mapping when validating the returned repository identity.

**Tech Stack:** Python 3 standard library, unittest, GitHub Actions, JSON task capsules.

**Spec:** `docs/JMT_MUSIC_EIRS_RESUME_PROMPT.md`; `docs/JMT_MUSIC_PROBLEM_SOLVING_PROTOCOL.md`.

## Global Constraints

- Canonical repository: `hk1911369-eng/JMT-Music`.
- Former repository name: `hk1911369-eng/BitChord`.
- Preserve historical evidence records exactly.
- Do not modify `main`, signing, application IDs, runtime code or dependencies.
- Work only on `fix/eirs-canonical-identity-base`, based on `ba15b2a0dddf0388d52ec65bf37c0d0034dfe057`.
- No merge, signing, publishing, deployment or distribution.

## Review Focus

- A stale active capsule must fail validation.
- A historical BitChord evidence record with a matching BitChord Actions URL must remain valid.
- A malformed or mismatched evidence repository/URL must fail validation.
- Live verification must request the URL from each record's repository.
- A GitHub rename redirect from the recorded former name to the one explicit canonical name must be accepted; unrelated repositories must be rejected.
- HTTP/API failures must remain visible and must not be converted into success.

---

### Task 1: Canonical identity validation and historical evidence compatibility

**Files:**
- Modify: `scripts/jmt_eirs.py`
- Modify: `tests/test_jmt_eirs.py`

- [x] Add regression tests for stale active identity, preserved historical BitChord evidence and mismatched evidence URL.
- [x] Implement canonical active-capsule validation and record-specific evidence validation.

### Task 2: Record-specific live verification and rename redirects

**Files:**
- Modify: `scripts/jmt_eirs.py`
- Modify: `tests/test_jmt_eirs.py`

- [x] Add mocked tests for current-repository URL construction, former-name redirect acceptance and unrelated-repository rejection.
- [x] Implement record-specific URL construction, returned-repository validation and the explicit rename mapping.

### Task 3: Durable handoff and task capsule

**Files:**
- Modify: `docs/JMT_MUSIC_EIRS_RESUME_PROMPT.md`
- Modify: `docs/CURRENT_WORK_STATE.md`
- Modify: `.jmt/task-capsule.json`
- Create: `.jmt/task-capsules/JMT-MUSIC-EIRS-IDENTITY-001.json`
- Create: `docs/superpowers/plans/2026-12-24-eirs-canonical-identity.md`

- [x] Record the canonical repository and former-name history without rewriting evidence.
- [x] Record the active task scope and recovery plan.
- [x] Read back changed files from GitHub.
- [x] Correct stale recovery/next-action references after checking the live PR stack.

### Task 4: Exact-SHA CI verification and PR

Candidate `d5613a8c0aca22aa678f49918f6f86d32c70d19f` (PR #11 head):

- [x] EIRS workflow run `51412016872`, job `158858354327`: passed; structural validation, lesson retrieval tests and live evidence verification all passed.
- [x] Check workflow run `51412016938`: Android job `158858352692` passed unit tests and dev APK build; Backend · Go job `158858353355` passed build, vet and tests.
- [x] Verify both runs belong to `hk1911369-eng/JMT-Music` and name the exact candidate SHA.
- [x] Review all seven PR #11 changed paths and complete patches; no review comments or submitted reviews were present at inspection.
- [x] Open focused draft PR #11 targeting PR #2's EIRS foundation branch.
- [x] Confirm downstream PR #3 and PR #7 exact head SHAs each have successful EIRS, Check and TV runs (PR #3: `51415146421`, `51415146425`, `51415146426`; PR #7: `51420136384`, `51420136379`, `51420136338`).

## Current status and limitation

Implementation and exact-SHA CI verification are complete for candidate `d5613a8c0aca22aa678f49918f6f86d32c70d19f`. The durable handoff was refreshed after this verification; that documentation-only update creates a new candidate SHA and requires a fresh workflow run before the updated branch tip can be called verified. No merge or release is authorized.
