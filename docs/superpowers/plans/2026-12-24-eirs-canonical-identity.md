# EIRS Canonical Repository Identity Implementation Plan

> **Execution:** Native implementation in this session. Steps use checkbox syntax for tracking.

**Goal:** Repair EIRS so the active project capsule requires `hk1911369-eng/JMT-Music`, while historical evidence retains and verifies its original repository identity.

**Architecture:** Keep one explicit canonical repository constant for the active capsule. Treat evidence records as historical facts: validate each record's repository syntax and its GitHub Actions URL, then construct live API requests from that record. GitHub may redirect the former repository URL after a rename; accept only the explicit known rename mapping when validating the returned repository identity.

**Tech Stack:** Python 3 standard library, unittest, GitHub Actions, JSON task capsules.

**Spec:** `docs/JMT_MUSIC_EIRS_RESUME_PROMPT.md`; `docs/JMT_MUSIC_PROBLEM_SOLVING_PROTOCOL.md`.

## Global Constraints

- Canonical repository: `hk1911369-eng/JMT-Music`.
- Former repository name: `hk1911369-eng/BitChord`.
- Preserve historical evidence records exactly.
- Do not modify `main`, PR #1, PR #8, PR #9, signing, application IDs, runtime code or dependencies.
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

**Interfaces:**
- Active capsule canonical identity constant: `CANONICAL_REPOSITORY = "hk1911369-eng/JMT-Music"`.
- Evidence repository validation remains record-specific.

- [x] Add regression tests for stale active identity, preserved historical BitChord evidence and mismatched evidence URL.
- [x] Implement canonical active-capsule validation and record-specific evidence validation.

### Task 2: Record-specific live verification and rename redirects

**Files:**
- Modify: `scripts/jmt_eirs.py`
- Modify: `tests/test_jmt_eirs.py`

**Interfaces:**
- Live verifier constructs `https://api.github.com/repos/{record.repository}/actions/runs/{run_id}`.
- A response repository must equal the record repository or the explicit canonical rename target for that recorded former repository.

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

### Task 4: Exact-SHA CI verification and PR

- [ ] Run EIRS structural validation, live verification and unit tests on the candidate SHA.
- [ ] Verify the workflow run repository, head SHA and conclusion.
- [ ] Review the complete diff and exact changed-path allowlist.
- [x] Open focused draft PR #11 targeting PR #2's branch.
- [ ] Keep PR #10 unmerged pending exact-SHA CI and review.
