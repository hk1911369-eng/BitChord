# JMT Music — Problem-Solving and Learning Protocol

This is the operating method for debugging and improving JMT Music. It adapts JMT Academy's continuity, task-capsule and evidence-ledger approach to an Android/Kotlin/Compose, desktop, TV and Wear OS codebase.

## 1. Frame the problem before changing code

Create a concise problem record containing:
- **Observed behavior:** exact user-visible or system behavior, with reproduction steps.
- **Expected behavior:** contract and source of truth.
- **Scope:** app/module, device/API, build variant, provider/source and affected versions.
- **Impact and severity:** user impact, data/audio/security risk, frequency and workaround.
- **Evidence:** logs, stack trace, failing test, screenshot or trace; redact tokens and personal data.
- **Unknowns:** what is not yet established.

Do not label a symptom as the root cause.

## 2. Build a causal model

List plausible causes and rank them by evidence, not intuition. Trace the full path across UI → state/domain → repository/source → playback/service/platform where relevant. Identify boundaries, invariants, concurrency, lifecycle, caching, permissions and external-provider assumptions. For audio, trace the actual pipeline and distinguish app-visible format metadata from physical output.

Choose the smallest experiment that can falsify the leading hypothesis. Change one causal variable at a time where practical.

## 3. Reproduce and test first

- Add a focused regression test before the fix when the behavior is testable.
- Run the narrow test and capture its failing result.
- If reproduction is not possible, state why and mark the hypothesis unconfirmed.
- Do not weaken, delete or skip a test merely to obtain a green build.
- Preserve unrelated test failures as baseline evidence; do not attribute them to the patch without proof.

## 4. Fix, verify and review

Implement the smallest reversible change. Re-run the regression test, related module tests, `./gradlew testDevDebugUnitTest`, and `./gradlew assembleDevDebug` as appropriate. For shared/desktop code, run the actual corresponding Gradle tasks discovered from the current project. Inspect the diff for scope, lifecycle, security, privacy, performance, accessibility and licensing effects.

Hardware-dependent behavior requires real-device verification. Unit tests cannot establish actual playback, latency, bit-perfect output, Bluetooth/DAC behavior, Android Auto behavior or OEM-specific rendering.

## 5. Learn from failures without pretending to retrain the model

For each meaningful failed attempt, record:
- incident/task ID and date;
- exact failing command or reproduction;
- expected vs actual result;
- root cause (or explicitly "unknown");
- attempted changes and why they failed;
- final correction and regression test;
- reusable lesson, its scope and confidence;
- links to commit, PR, workflow or issue.

A lesson is reusable only when supported by evidence. Future sessions must search this log before repeating a known failed approach. Contradictory lessons must remain visible until reconciled. Never silently overwrite a failed attempt.

## 6. Handoff and task boundaries

Every non-trivial task gets a task capsule with exact starting SHA, allowed/prohibited paths, acceptance criteria, risk, verification commands and recovery plan. Keep work on an isolated branch and use focused PRs. Update the current handoff after each meaningful milestone.

## 7. Definition of resolved

A bug is resolved only when:
1. the expected behavior is specified;
2. the failure is reproduced or the reproduction limitation is documented;
3. a regression test or equivalent reproducible check exists;
4. the relevant tests pass on the exact candidate SHA;
5. the diff is reviewed for regressions;
6. remaining device/provider limitations are explicit.

A green build alone is not a product-quality sign-off.
