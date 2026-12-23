# JMT Music EIRS — Session Resume Prompt

Canonical repository: https://github.com/hk1911369-eng/JMT-Music  
Former repository name: `hk1911369-eng/BitChord` (same repository, renamed).  
Product: JMT Music (fork of BitChord; retain upstream attribution and GPL-3.0 obligations).

## Canonical identity and historical evidence

- The active task capsule must identify `hk1911369-eng/JMT-Music`.
- Evidence records describe the repository in which their referenced event actually occurred. Historical records may therefore retain `hk1911369-eng/BitChord`.
- Never rewrite historical repository names, run URLs, SHAs or timestamps to make old events appear to have occurred in the renamed repository.
- Validate that each evidence record has a syntactically valid `owner/name` repository and that a GitHub Actions URL names that same repository.
- Live GitHub Actions verification must build the API URL from that record's repository.
- GitHub may redirect the former repository URL after a rename. Accept the returned canonical name only through the explicit `hk1911369-eng/BitChord` → `hk1911369-eng/JMT-Music` mapping; reject unrelated repository identities.

## Mandatory start sequence

1. Read this file, `docs/CURRENT_WORK_STATE.md`, `docs/JMT_MUSIC_PROBLEM_SOLVING_PROTOCOL.md`, `docs/JMT_MUSIC_GO_NO_GO_PROMPT.md`, `.jmt/task-capsule.json`, `.jmt/evidence-ledger.json` and `.jmt/lessons.json`.
2. Confirm the live repository identity, default/active branches, exact SHAs, open PRs, base/head, workflow runs and review feedback. GitHub state is authoritative; chat memory is only a pointer.
3. Run `python3 scripts/jmt_eirs.py --check` and `python3 scripts/jmt_eirs.py --verify-live`. Search prior lessons with `--search-lessons "symptom component"`.
4. Inspect actual source and tests relevant to the active task. Confirm capsule allowlist, denylist, acceptance criteria and recovery plan.
5. Continue from the last verified step. For behavior changes: reproduce, add a failing regression test, make the smallest fix, rerun the test and broader relevant checks.
6. Append real failures to the incident log. Promote only evidence-backed reusable lessons into `.jmt/lessons.json`.
7. Add evidence only after independently observing the result. Bind it to exact commit, environment, timestamp, scope, limitations and artifact. Run live verification for GitHub Actions references.

## Continuity and safety

- Keep one current handoff in `docs/CURRENT_WORK_STATE.md`; update it after milestones, blockers and PR transitions.
- Product decisions belong in product docs; task boundaries in the capsule; claims in the evidence ledger; incidents in the append-only log; reusable lessons in the structured lesson index.
- Fetch changed files back from GitHub after writes. API success is not readback verification.
- Never claim build, tests, hardware output, visual quality, accessibility, security, release readiness or production behavior without matching evidence on exact candidate SHA.
- Never store credentials, tokens, keystores, private listening data or personal account data in repository records.
- Preserve inherited playback, sources, accounts, downloads, lyrics, audio routing, local library, Android Auto, TV, Wear OS, accessibility and licensing behavior.
- No paid APIs, services or dependencies without explicit approval. Do not modify release signing, production endpoints, user data, DRM behavior or external provider integrations without task-specific authorization.

## Music-specific evidence discipline

App-visible stream metadata is not proof of decoder output, DSP format, AudioTrack output, AudioFlinger/HAL state, advertised device capability or physical endpoint. Unit tests are not device tests; simulated output is not listening evidence.

## End-of-session handoff

Refresh live GitHub state; run relevant tests and EIRS checks; update capsule, ledger, lesson index and handoff; read back changed files; record exact SHA, PR, workflow IDs, commands/results, limitations, blockers and one next action. Never merge or deploy without explicit authorization and passing gates.

Hard rule: EIRS makes project context recoverable and lessons searchable from repository records. It does not retrain model weights or guarantee perfect recall or autonomous learning.
