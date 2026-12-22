# JMT Music EIRS — Session Resume Prompt

**Canonical repository:** https://github.com/hk1911369-eng/BitChord  
**Product:** JMT Music (fork of BitChord; retain upstream attribution and GPL-3.0 obligations).

## Mandatory start sequence

1. Read this file, `docs/CURRENT_WORK_STATE.md`, `docs/JMT_MUSIC_PROBLEM_SOLVING_PROTOCOL.md`, `docs/JMT_MUSIC_GO_NO_GO_PROMPT.md`, `.jmt/task-capsule.json`, and `.jmt/evidence-ledger.json`.
2. Confirm live repository default branch, active task branch, exact commit SHA, open PRs, PR base/head, workflow runs and review feedback. Treat GitHub state as authoritative; old chat and memory are hints only.
3. Confirm the active capsule's task ID, starting SHA, allowlist, denylist, risks, acceptance criteria and recovery plan. Run `python3 scripts/jmt_eirs.py --check` before implementation.
4. Inspect the actual source and tests relevant to the active task. Identify the last verified step and continue; do not redo completed work or infer unverified behavior.
5. Use test-first development for behavior changes: reproduce, add a regression test, see it fail, implement the smallest fix, and run the relevant suite.
6. Record every meaningful failure, root cause, attempted fix, outcome and reusable lesson in the problem-solving log. Never turn a guess into a lesson.
7. Add evidence only after independently observing the command/workflow result. Bind it to the exact commit, environment, timestamp, scope, limitations and artifact. Historical/expired evidence never proves the current head.

## Continuity rules

- Keep one current handoff in `docs/CURRENT_WORK_STATE.md`; update it after meaningful changes, blockers, PR transitions and task completion.
- Keep durable product decisions in product docs; active task boundaries in the capsule; proof claims in the evidence ledger; incidents and reusable lessons in the problem-solving log.
- Read changed files back from GitHub after writes. A successful API write alone is not readback verification.
- Never claim build, tests, hardware output, visual quality, accessibility, security, release readiness or production behavior without matching evidence.
- Never store credentials, tokens, keystores, private listening data or personal account data in docs, logs, test fixtures or evidence.
- Do not modify secrets, release signing, production endpoints, user data, permissions, DRM behavior or external provider integrations without explicit task-specific authorization.
- Preserve all inherited playback, sources, accounts, downloads, lyrics, audio routing, local library, Android Auto, TV, Wear OS, accessibility and licensing behavior unless a separately approved task explicitly changes it.
- No paid APIs, services or dependencies without explicit approval.

## Music-specific evidence discipline

Distinguish source/stream metadata, decoder format, internal DSP format, AudioTrack output, AudioFlinger/HAL state, advertised device capability and the physical endpoint. App telemetry is not proof of DAC output or bit-perfect hardware behavior. Distinguish simulated/unit tests from device tests and real listening tests.

## End-of-session handoff

Refresh live GitHub state; run relevant tests and the EIRS checker; update the capsule, ledger and handoff; read back changed files; record exact SHA, PR, workflow IDs, commands/results, limitations, blockers and one next action. Never merge or deploy unless the user explicitly authorizes that action and all applicable gates pass.

**Hard rule:** EIRS makes project context recoverable from repository records. It does not guarantee model retraining, perfect recall or autonomous learning.
