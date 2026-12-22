# JMT Music — CURRENT WORK STATE

Last refreshed: 22 December 2026 (Asia/Dhaka)  
Canonical repository: https://github.com/hk1911369-eng/BitChord  
Default branch: main  
Active branch: feat/jmt-music-eirs-continuity  
Task: JMT-MUSIC-EIRS-FOUNDATION-001  
PR #2: https://github.com/hk1911369-eng/BitChord/pull/2 — open, draft, unmerged.  
PR #1: https://github.com/hk1911369-eng/BitChord/pull/1 — separate Liquid Glass/rebrand work; untouched.

## Mission and boundaries
Port JMT Academy's repository-backed handoff, problem-solving, evidence and learning discipline to JMT Music. This is workflow infrastructure, not an app feature or model retraining. No playback/runtime changes under this task.

## Foundation
- Session resume prompt, task capsule, GO/NO-GO release prompt and current handoff.
- Append-only incident/learning log and JSON evidence ledger.
- Standard-library metadata checker, tests and secret-free GitHub Actions workflow.
- PR #2 contains the foundation; no merge or production deployment authorized.

## Current extension
- Added .jmt/lessons.json, an initially empty structured index. Empty means no verified lessons have yet been promoted; do not invent seed lessons.
- Extended scripts/jmt_eirs.py to validate lesson records and evidence references, retrieve lessons by query, and verify GitHub Actions evidence references against GitHub's public API.
- Added lesson retrieval/evidence validation tests.
- Updated EIRS workflow to run structural validation, tests and live CI-evidence verification.
- Updated resume and problem-solving protocols to require lesson retrieval and evidence verification.

## Evidence semantics
- --check validates repository record structure and conservative consistency only.
- --verify-live checks GitHub Actions run ID, repository, exact head SHA and conclusion against public GitHub API. It does not establish test quality or product/device behavior.
- CI cannot prove physical DAC/bit-perfect output, listening quality, OEM rendering, accessibility or production readiness.
- No ledger entries have been fabricated. Promote evidence only after a completed run is tied to exact commit SHA and independently read back.

## Last verified state before this extension
- PR #2 head: 44616f14b6fff9d1a12dcfff0898901099dbde4a.
- EIRS run 51120867467 completed successfully on that exact SHA.
- General Check run 51120867425 was in progress on that exact SHA; prior runs were cancelled by newer commits.
- Android build/tests, Go checks on final candidate, device playback, audio output, UI rendering and production behavior were not yet verified.

## Extension commits
- Workflow live-evidence verification: 52440319756639568307d95025d0177109f8a377.
- Structured lesson index: c8d593193633018832d62bbc07d77be349348bcc.
- Evidence verifier and lesson retrieval: 7a9b2b032a534120b6a7ba841f6158f64b178508.
- Expanded tests: e5eb1cb414f893f906a24fd9af4b9de385a8a096.
- Documentation updates: being committed.

## Next action
Wait for EIRS and general Check workflows on final PR head. If EIRS fails, inspect logs and fix only EIRS scope. If Android/Go Check fails, classify baseline versus introduced before changing anything. Read back final diff and keep PR draft until all checks and review gates pass.
