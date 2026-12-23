# JMT Music EIRS — Session Resume Prompt

Canonical repository: https://github.com/hk1911369-eng/JMT-Music  
Former repository name: `hk1911369-eng/BitChord` (same repository, renamed).
Product: JMT Music (fork of BitChord; retain upstream attribution and GPL-3.0 obligations).

## Mandatory start sequence
1. Read this file, docs/CURRENT_WORK_STATE.md, docs/JMT_MUSIC_PRODUCT_EXPECTATIONS.md, docs/JMT_MUSIC_GO_ON_PROMPT.md, docs/JMT_MUSIC_PROBLEM_SOLVING_PROTOCOL.md, docs/JMT_MUSIC_GO_NO_GO_PROMPT.md, .jmt/task-capsule.json, .jmt/evidence-ledger.json and .jmt/lessons.json. If the active task has a dedicated capsule, read it too.
2. Confirm live default/active branches, exact SHAs, open PRs, base/head, workflow runs and review feedback. GitHub state is authoritative; chat memory is only a pointer.
3. Run python3 scripts/jmt_eirs.py --check and python3 scripts/jmt_eirs.py --verify-live. Search prior lessons with --search-lessons "symptom component".
4. Inspect actual source and tests relevant to the active task. Confirm capsule allowlist, denylist, acceptance criteria and recovery plan.
5. Continue from the last verified step. For behavior changes: reproduce, add a failing regression test, make the smallest fix, rerun the test and broader relevant checks.
6. Append real failures to the incident log. Promote only evidence-backed reusable lessons into .jmt/lessons.json.
7. Add evidence only after independently observing the result. Bind it to exact commit, environment, timestamp, scope, limitations and artifact. Run live verification for GitHub Actions references.

## Continuity and safety
- Keep one current handoff in docs/CURRENT_WORK_STATE.md; update it after milestones, blockers and PR transitions.
- Product decisions belong in docs/JMT_MUSIC_PRODUCT_EXPECTATIONS.md; supporting research belongs in the future-proof roadmap; task boundaries in the capsule; claims in the evidence ledger; incidents in the append-only log; reusable lessons in the structured lesson index.
- Treat the product expectations document as the consolidated index, but preserve the distinction between owner-established requirements, research-derived opportunities, inherited-but-unverified capabilities, and verified implementation. Do not turn a research idea into an owner-approved commitment without authorization.
- The owner's copyable continuation contract is docs/JMT_MUSIC_GO_ON_PROMPT.md.
- Fetch changed files back from GitHub after writes. API success is not readback verification.
- Never claim build, tests, hardware output, visual quality, accessibility, security, release readiness or production behavior without matching evidence on exact candidate SHA.
- Never store credentials, tokens, keystores, private listening data or personal account data in repository records.
- Preserve inherited playback, sources, accounts, downloads, lyrics, audio routing, local library, Android Auto, TV, Wear OS, accessibility and licensing behavior.
- No paid APIs, services or dependencies without explicit approval. Do not modify release signing, production endpoints, user data, DRM behavior or external provider integrations without task-specific authorization.

## Music-specific evidence discipline
App-visible stream metadata is not proof of decoder output, DSP format, AudioTrack output, AudioFlinger/HAL state, advertised device capability or physical endpoint. Unit tests are not device tests; simulated output is not listening evidence.

## End-of-session handoff
Refresh live GitHub state; run relevant tests and EIRS checks; update capsule, ledger, lesson index and handoff; read back changed files; record exact SHA, PR, workflow IDs, commands/results, limitations, blockers and one next action. Never merge or deploy without explicit authorization and passing gates.

Hard rule: EIRS makes project context recoverable and lessons searchable from repository records. It does not retrain the model, guarantee perfect recall or make AI autonomously self-improving.
