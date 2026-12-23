# EIRS Canonical Repository Identity Implementation Plan

> **Execution:** Native implementation in this session. Steps use checkbox syntax for tracking.

**Goal:** Repair EIRS so the active project capsule requires `hk1911369-eng/JMT-Music`, while historical evidence retains and verifies its original repository identity.

**Architecture:** Keep one explicit canonical repository constant for the active capsule. Treat evidence records as historical facts: validate each record's repository syntax and its GitHub Actions URL, then construct live API requests and compare returned repository identity using that record's repository.

**Tech Stack:** Python 3 standard library, unittest, GitHub Actions, JSON task capsules.

**Spec:** `docs/JMT_MUSIC_EIRS_RESUME_PROMPT.md`; `docs/JMT_MUSIC_PROBLEM_SOLVING_PROTOCOL.md`.

## Global Constraints

- Canonical repository: `hk1911369-eng/JMT-Music`.
- Former repository name: `hk1911369-eng/BitChord`.
- Preserve historical evidence records exactly.
- Do not modify `main`, PR #9, PR #8, signing, application IDs, runtime code or dependencies.
- Work only on `fix/eirs-canonical-identity`, based on `f8f1643dbefc826c4dc3e8d73d64ec44bb4cb8ce`.
- No merge, signing, publishing, deployment or distribution.

## Review Focus

- A stale active capsule must fail validation.
- A historical BitChord evidence record with a matching BitChord Actions URL must remain valid.
- A malformed or mismatched evidence repository/URL must fail validation.
- Live verification must use each record's repository for API URL and returned repository comparison.
- HTTP/API failures must remain visible and must not be converted into success.

---

### Task 1: Canonical identity validation and historical evidence compatibility

**Files:**
- Modify: `scripts/jmt_eirs.py`
- Modify: `tests/test_jmt_eirs.py`

**Interfaces:**
- Active capsule canonical identity constant: `CANONICAL_REPOSITORY = "hk1911369-eng/JMT-Music"`.
- Evidence repository validation remains record-specific.

- [ ] Add regression tests for stale active identity, preserved historical BitChord evidence and mismatched evidence URL.
- [ ] Run the focused EIRS tests and confirm the new tests fail before implementation.
- [ ] Implement canonical active-capsule validation and record-specific evidence validation.
- [ ] Run the focused tests and confirm they pass.

### Task 2: Record-specific live verification

**Files:**
- Modify: `scripts/jmt_eirs.py`
- Modify: `tests/test_jmt_eirs.py`

**Interfaces:**
- Live verifier constructs `https://api.github.com/repos/{record.repository}/actions/runs/{run_id}`.
- Returned `run.repository.full_name` must equal `record.repository`.

- [ ] Add a mocked live-verifier regression test proving a historical BitChord record requests the BitChord API URL.
- [ ] Confirm the test fails against the current hardcoded implementation.
- [ ] Implement record-specific URL construction and repository comparison.
- [ ] Run all EIRS unit tests.

### Task 3: Durable handoff and task capsule

**Files:**
- Modify: `docs/JMT_MUSIC_EIRS_RESUME_PROMPT.md`
- Modify: `docs/CURRENT_WORK_STATE.md`
- Modify: `.jmt/task-capsule.json`
- Create: `.jmt/task-capsules/JMT-MUSIC-EIRS-IDENTITY-001.json`
- Create: `docs/superpowers/plans/2026-12-24-eirs-canonical-identity.md`

- [ ] Record the canonical repository and former-name history without rewriting evidence.
- [ ] Record exact branch/base/candidate state, changed paths, checks and limitations.
- [ ] Read back all changed files from GitHub.

### Task 4: Exact-SHA CI verification and PR

- [ ] Run EIRS structural validation, live verification and unit tests on the candidate SHA.
- [ ] Verify the workflow run repository, head SHA and conclusion.
- [ ] Review the complete diff and exact changed-path allowlist.
- [ ] Open a focused draft PR targeting `feat/jmt-music-analog-now-playing`.
- [ ] Do not merge.
