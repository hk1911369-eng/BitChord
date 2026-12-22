#!/usr/bin/env python3
"""Validate JMT Music's repository-backed task capsule and evidence ledger.

Standard-library only. This checks structure and conservative consistency;
it does not authenticate evidence or prove product behavior.
"""
from __future__ import annotations

import argparse
import json
import re
import sys
from datetime import datetime, timezone
from pathlib import Path
from typing import Any

ROOT = Path(__file__).resolve().parents[1]
CAPSULE = ROOT / ".jmt" / "task-capsule.json"
LEDGER = ROOT / ".jmt" / "evidence-ledger.json"
SHA_RE = re.compile(r"^[0-9a-f]{40}$")
REQUIRED_CAPSULE = ("version", "task_id", "objective", "repository", "scope",
                    "risk_level", "acceptance_criteria", "verification", "recovery_plan")
REQUIRED_RECORD = ("evidence_id", "claim_id", "claim_type", "repository",
                   "commit_sha", "branch", "environment", "environment_id",
                   "evidence_class", "observed_at", "result", "scope",
                   "limitations", "verifier")


def load_json(path: Path, errors: list[str]) -> dict[str, Any] | None:
    try:
        value = json.loads(path.read_text(encoding="utf-8"))
    except FileNotFoundError:
        errors.append(f"missing required file: {path.relative_to(ROOT)}")
        return None
    except (UnicodeError, json.JSONDecodeError) as exc:
        errors.append(f"invalid JSON in {path.relative_to(ROOT)}: {exc}")
        return None
    if not isinstance(value, dict):
        errors.append(f"{path.relative_to(ROOT)} must contain a JSON object")
        return None
    return value


def parse_timestamp(value: Any) -> datetime | None:
    if not isinstance(value, str):
        return None
    try:
        parsed = datetime.fromisoformat(value.replace("Z", "+00:00"))
        if parsed.tzinfo is None:
            return None
        return parsed.astimezone(timezone.utc)
    except ValueError:
        return None


def validate() -> list[str]:
    errors: list[str] = []
    capsule = load_json(CAPSULE, errors)
    ledger = load_json(LEDGER, errors)

    if capsule is not None:
        for key in REQUIRED_CAPSULE:
            if key not in capsule:
                errors.append(f"task capsule missing {key}")
        if capsule.get("version") != 1:
            errors.append("unsupported task capsule version (expected 1)")
        if not isinstance(capsule.get("task_id"), str) or not capsule["task_id"].strip():
            errors.append("task_id must be a non-empty string")
        repo = capsule.get("repository")
        if not isinstance(repo, dict) or not isinstance(repo.get("full_name"), str):
            errors.append("repository.full_name must be present")
        elif repo["full_name"] != "hk1911369-eng/BitChord":
            errors.append("capsule repository must be hk1911369-eng/BitChord")
        if isinstance(repo, dict) and not SHA_RE.fullmatch(str(repo.get("starting_commit", ""))):
            errors.append("repository.starting_commit must be a 40-character lowercase SHA")
        scope = capsule.get("scope")
        if not isinstance(scope, dict):
            errors.append("scope must be an object")
        else:
            for key in ("allowed_paths", "prohibited_paths"):
                if not isinstance(scope.get(key), list) or not all(isinstance(x, str) and x for x in scope[key]):
                    errors.append(f"scope.{key} must be an array of non-empty strings")
        for key in ("acceptance_criteria", "verification"):
            if not isinstance(capsule.get(key), list) or not capsule[key]:
                errors.append(f"{key} must be a non-empty array")
        if capsule.get("risk_level") not in ("low", "medium", "high", "critical"):
            errors.append("risk_level must be low, medium, high or critical")

    if ledger is not None:
        if ledger.get("version") != 1:
            errors.append("unsupported evidence ledger version (expected 1)")
        records = ledger.get("records")
        if not isinstance(records, list):
            errors.append("evidence ledger records must be an array")
            records = []
        seen: set[str] = set()
        for index, record in enumerate(records):
            prefix = f"evidence record [{index}]"
            if not isinstance(record, dict):
                errors.append(f"{prefix} must be an object")
                continue
            for key in REQUIRED_RECORD:
                if key not in record:
                    errors.append(f"{prefix} missing {key}")
            evidence_id = record.get("evidence_id")
            if not isinstance(evidence_id, str) or not evidence_id.strip():
                errors.append(f"{prefix} evidence_id must be non-empty")
            elif evidence_id in seen:
                errors.append(f"duplicate evidence_id: {evidence_id}")
            else:
                seen.add(evidence_id)
            if record.get("repository") != "hk1911369-eng/BitChord":
                errors.append(f"{prefix} repository must be hk1911369-eng/BitChord")
            if not SHA_RE.fullmatch(str(record.get("commit_sha", ""))):
                errors.append(f"{prefix} commit_sha must be a 40-character lowercase SHA")
            if not isinstance(record.get("limitations"), list):
                errors.append(f"{prefix} limitations must be an array")
            if record.get("environment") not in ("source", "local", "ci", "test", "browser", "real-device", "production", "review"):
                errors.append(f"{prefix} has unsupported environment class")
            if record.get("result") not in ("passed", "failed", "skipped", "flaky", "unavailable", "inconclusive"):
                errors.append(f"{prefix} has unsupported result")
            observed = parse_timestamp(record.get("observed_at"))
            if observed is None:
                errors.append(f"{prefix} observed_at must be an ISO-8601 timestamp with timezone")
            elif observed > datetime.now(timezone.utc):
                errors.append(f"{prefix} observed_at is in the future")
            status = record.get("record_status", "active")
            if status not in ("active", "archived"):
                errors.append(f"{prefix} record_status must be active or archived")
            if status == "archived":
                if not parse_timestamp(record.get("archived_at")):
                    errors.append(f"{prefix} archived record requires archived_at")
                if not isinstance(record.get("archived_reason"), str) or not record["archived_reason"].strip():
                    errors.append(f"{prefix} archived record requires archived_reason")
            elif "archived_at" in record or "archived_reason" in record:
                errors.append(f"{prefix} active record must not contain archive metadata")

    return errors


def main() -> int:
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("--check", action="store_true", help="validate capsule and evidence ledger")
    args = parser.parse_args()
    errors = validate()
    if errors:
        for error in errors:
            print(f"ERROR: {error}")
        print(f"EIRS validation failed: {len(errors)} issue(s)")
        return 1
    print("EIRS metadata validation passed: task capsule and evidence ledger are structurally consistent.")
    print("Limit: this checker does not authenticate evidence or verify app behavior.")
    return 0


if __name__ == "__main__":
    sys.exit(main())
