#!/usr/bin/env python3
"""Validate JMT Music continuity records and retrieve verified lessons."""
from __future__ import annotations
import argparse, json, os, re, sys
from datetime import datetime, timezone
from pathlib import Path
from typing import Any
from urllib.error import HTTPError, URLError
from urllib.request import Request, urlopen

ROOT=Path(__file__).resolve().parents[1]
CAPSULE=ROOT/".jmt"/"task-capsule.json"
LEDGER=ROOT/".jmt"/"evidence-ledger.json"
LESSONS=ROOT/".jmt"/"lessons.json"
CANONICAL_REPOSITORY="hk1911369-eng/JMT-Music"
RENAMED_REPOSITORIES={"hk1911369-eng/BitChord":CANONICAL_REPOSITORY}
SHA_RE=re.compile(r"^[0-9a-f]{40}$")
REPOSITORY_RE=re.compile(r"^[A-Za-z0-9_.-]+/[A-Za-z0-9_.-]+$")
REQUIRED_RECORD=("evidence_id","claim_id","claim_type","repository","commit_sha","branch","environment","environment_id","evidence_class","observed_at","result","scope","limitations","verifier","evidence_ref")
REQUIRED_LESSON=("lesson_id","title","components","tags","symptoms","root_cause","lesson","confidence","source_incident","evidence_refs","verified_at")

def load_json(path: Path, errors: list[str]) -> dict[str,Any] | None:
    try: value=json.loads(path.read_text(encoding="utf-8"))
    except FileNotFoundError: errors.append(f"missing required file: {path.relative_to(ROOT)}"); return None
    except (UnicodeError,json.JSONDecodeError) as exc: errors.append(f"invalid JSON in {path.relative_to(ROOT)}: {exc}"); return None
    if not isinstance(value,dict): errors.append(f"{path.relative_to(ROOT)} must contain a JSON object"); return None
    return value

def parse_timestamp(value: Any) -> datetime | None:
    if not isinstance(value,str): return None
    try:
        parsed=datetime.fromisoformat(value.replace("Z","+00:00"))
        return parsed.astimezone(timezone.utc) if parsed.tzinfo else None
    except ValueError: return None

def validate() -> list[str]:
    errors=[]
    capsule=load_json(CAPSULE,errors); ledger=load_json(LEDGER,errors); lessons=load_json(LESSONS,errors)
    if capsule is not None:
        required=("version","task_id","objective","repository","scope","risk_level","acceptance_criteria","verification","recovery_plan")
        for key in required:
            if key not in capsule: errors.append(f"task capsule missing {key}")
        if capsule.get("version")!=1: errors.append("unsupported task capsule version (expected 1)")
        if not isinstance(capsule.get("task_id"),str) or not capsule["task_id"].strip(): errors.append("task_id must be a non-empty string")
        repo=capsule.get("repository")
        if not isinstance(repo,dict) or repo.get("full_name")!=CANONICAL_REPOSITORY:
            errors.append(f"repository.full_name must be {CANONICAL_REPOSITORY}")
        if isinstance(repo,dict) and not SHA_RE.fullmatch(str(repo.get("starting_commit",""))):
            errors.append("repository.starting_commit must be a 40-character lowercase SHA")
        scope=capsule.get("scope")
        if not isinstance(scope,dict): errors.append("scope must be an object")
        else:
            for key in ("allowed_paths","prohibited_paths"):
                if not isinstance(scope.get(key),list) or not all(isinstance(x,str) and x for x in scope[key]): errors.append(f"scope.{key} must be an array of non-empty strings")
        for key in ("acceptance_criteria","verification"):
            if not isinstance(capsule.get(key),list) or not capsule[key]: errors.append(f"{key} must be a non-empty array")
        if capsule.get("risk_level") not in ("low","medium","high","critical"): errors.append("risk_level must be low, medium, high or critical")
    if ledger is not None:
        if ledger.get("version")!=1: errors.append("unsupported evidence ledger version (expected 1)")
        records=ledger.get("records")
        if not isinstance(records,list): errors.append("evidence ledger records must be an array"); records=[]
        seen=set()
        for i,record in enumerate(records):
            p=f"evidence record [{i}]"
            if not isinstance(record,dict): errors.append(f"{p} must be an object"); continue
            for key in REQUIRED_RECORD:
                if key not in record: errors.append(f"{p} missing {key}")
            eid=record.get("evidence_id")
            if not isinstance(eid,str) or not eid.strip(): errors.append(f"{p} evidence_id must be non-empty")
            elif eid in seen: errors.append(f"duplicate evidence_id: {eid}")
            else: seen.add(eid)
            repository=record.get("repository")
            if not isinstance(repository,str) or not REPOSITORY_RE.fullmatch(repository):
                errors.append(f"{p} repository must be an owner/name identifier")
            if not SHA_RE.fullmatch(str(record.get("commit_sha",""))): errors.append(f"{p} commit_sha must be a 40-character lowercase SHA")
            if not isinstance(record.get("limitations"),list): errors.append(f"{p} limitations must be an array")
            if record.get("environment") not in ("source","local","ci","test","browser","real-device","production","review"): errors.append(f"{p} has unsupported environment class")
            if record.get("result") not in ("passed","failed","skipped","flaky","unavailable","inconclusive"): errors.append(f"{p} has unsupported result")
            observed=parse_timestamp(record.get("observed_at"))
            if observed is None: errors.append(f"{p} observed_at must be an ISO-8601 timestamp with timezone")
            elif observed>datetime.now(timezone.utc): errors.append(f"{p} observed_at is in the future")
            ref=record.get("evidence_ref")
            if not isinstance(ref,dict) or ref.get("kind") not in ("github_actions_run","url","local_artifact"): errors.append(f"{p} evidence_ref must identify github_actions_run, url or local_artifact")
            elif ref.get("kind")=="github_actions_run":
                run_id=str(ref.get("run_id",""))
                if not run_id.isdigit(): errors.append(f"{p} GitHub Actions evidence requires numeric run_id")
                expected_url=f"https://github.com/{repository}/actions/runs/{run_id}"
                if ref.get("url")!=expected_url:
                    errors.append(f"{p} repository does not match evidence URL")
                if record.get("environment")!="ci": errors.append(f"{p} GitHub Actions evidence must use environment=ci")
            elif ref.get("kind")=="url" and not str(ref.get("url","")).startswith(("https://","http://")): errors.append(f"{p} URL evidence requires an HTTP(S) URL")
            elif ref.get("kind")=="local_artifact" and not isinstance(ref.get("path"),str): errors.append(f"{p} local_artifact evidence requires path")
            status=record.get("record_status","active")
            if status not in ("active","archived"): errors.append(f"{p} record_status must be active or archived")
            if status=="archived":
                if not parse_timestamp(record.get("archived_at")): errors.append(f"{p} archived record requires archived_at")
                if not isinstance(record.get("archived_reason"),str) or not record["archived_reason"].strip(): errors.append(f"{p} archived record requires archived_reason")
            elif "archived_at" in record or "archived_reason" in record: errors.append(f"{p} active record must not contain archive metadata")
    if lessons is not None:
        if lessons.get("version")!=1: errors.append("unsupported lessons index version (expected 1)")
        items=lessons.get("lessons")
        if not isinstance(items,list): errors.append("lessons index lessons must be an array"); items=[]
        seen=set()
        for i,item in enumerate(items):
            p=f"lesson [{i}]"
            if not isinstance(item,dict): errors.append(f"{p} must be an object"); continue
            for key in REQUIRED_LESSON:
                if key not in item: errors.append(f"{p} missing {key}")
            lid=item.get("lesson_id")
            if not isinstance(lid,str) or not lid.strip(): errors.append(f"{p} lesson_id must be non-empty")
            elif lid in seen: errors.append(f"duplicate lesson_id: {lid}")
            else: seen.add(lid)
            for key in ("components","tags","symptoms","evidence_refs"):
                if not isinstance(item.get(key),list): errors.append(f"{p} {key} must be an array")
            for key in ("title","root_cause","lesson","source_incident"):
                if not isinstance(item.get(key),str) or not item[key].strip(): errors.append(f"{p} {key} must be a non-empty string")
            if item.get("confidence") not in ("low","medium","high"): errors.append(f"{p} confidence must be low, medium or high")
            if parse_timestamp(item.get("verified_at")) is None: errors.append(f"{p} verified_at must be an ISO-8601 timestamp with timezone")
    return errors

def search_lessons(query: str) -> list[dict[str,Any]]:
    data=json.loads(LESSONS.read_text(encoding="utf-8"))
    terms={x.lower() for x in re.findall(r"[a-zA-Z0-9_-]+",query) if len(x)>1}
    ranked=[]
    for item in data.get("lessons",[]):
        fields={k:" ".join(item.get(k,[])) if isinstance(item.get(k),list) else item.get(k,"") for k in ("title","components","tags","symptoms","root_cause","lesson")}
        score=sum(3 for t in terms if t in fields["title"].lower())
        score+=sum(2 for t in terms if t in fields["components"].lower())
        score+=sum(2 for t in terms if t in fields["tags"].lower())
        score+=sum(2 for t in terms if t in fields["symptoms"].lower())
        score+=sum(1 for t in terms if t in fields["root_cause"].lower())
        score+=sum(1 for t in terms if t in fields["lesson"].lower())
        if score: ranked.append((score,item))
    ranked.sort(key=lambda x:(-x[0],x[1]["lesson_id"]))
    return [x[1] for x in ranked]

def github_api_headers() -> dict[str,str]:
    headers={"Accept":"application/vnd.github+json","User-Agent":"JMT-Music-EIRS"}
    token=os.environ.get("GH_TOKEN") or os.environ.get("GITHUB_TOKEN")
    if token:
        headers["Authorization"]=f"Bearer {token}"
    return headers

def verify_live_evidence() -> list[str]:
    ledger=json.loads(LEDGER.read_text(encoding="utf-8")); failures=[]; checked=0
    expected={"passed":"success","failed":"failure","skipped":"skipped","flaky":"failure","unavailable":"cancelled","inconclusive":"neutral"}
    for record in ledger.get("records",[]):
        ref=record.get("evidence_ref",{})
        if ref.get("kind")!="github_actions_run": continue
        checked+=1; run_id=ref["run_id"]; repository=record["repository"]
        if not isinstance(repository,str) or not REPOSITORY_RE.fullmatch(repository):
            failures.append(f"{record.get('evidence_id')}: invalid repository identifier")
            continue
        url=f"https://api.github.com/repos/{repository}/actions/runs/{run_id}"
        req=Request(url,headers=github_api_headers())
        try:
            with urlopen(req,timeout=15) as response: run=json.loads(response.read().decode("utf-8"))
        except (HTTPError,URLError,TimeoutError,json.JSONDecodeError) as exc:
            failures.append(f"{record.get('evidence_id')}: could not verify run {run_id}: {exc}"); continue
        if run.get("head_sha")!=record.get("commit_sha"): failures.append(f"{record.get('evidence_id')}: run SHA does not match ledger commit_sha")
        returned_repository=run.get("repository",{}).get("full_name")
        expected_repositories={repository,RENAMED_REPOSITORIES.get(repository,repository)}
        if returned_repository not in expected_repositories:
            failures.append(f"{record.get('evidence_id')}: run belongs to an unexpected repository")
        if run.get("conclusion")!=expected.get(record.get("result")): failures.append(f"{record.get('evidence_id')}: run conclusion conflicts with recorded result")
        recorded=parse_timestamp(record.get("observed_at")); actual=parse_timestamp(run.get("updated_at"))
        if recorded and actual and abs((recorded-actual).total_seconds())>86400: failures.append(f"{record.get('evidence_id')}: observed_at differs from workflow updated_at by more than 24 hours")
    print(f"Live evidence references checked: {checked}")
    return failures

def main() -> int:
    parser=argparse.ArgumentParser(description=__doc__)
    parser.add_argument("--check",action="store_true",help="validate capsule, evidence ledger and lesson index")
    parser.add_argument("--verify-live",action="store_true",help="verify GitHub Actions evidence against GitHub API")
    parser.add_argument("--search-lessons",metavar="QUERY",help="retrieve matching reusable lessons")
    args=parser.parse_args(); errors=validate()
    if errors:
        for error in errors: print(f"ERROR: {error}")
        print(f"EIRS validation failed: {len(errors)} issue(s)"); return 1
    print("EIRS metadata validation passed: capsule, evidence ledger and lesson index are structurally consistent.")
    if args.search_lessons is not None:
        matches=search_lessons(args.search_lessons)
        if not matches: print("No matching verified lessons found.")
        for item in matches:
            print(f"\n[{item['lesson_id']}] {item['title']} (confidence: {item['confidence']})")
            print(f"Components: {', '.join(item['components']) or 'unspecified'}")
            print(f"Symptoms: {', '.join(item['symptoms']) or 'unspecified'}")
            print(f"Root cause: {item['root_cause']}")
            print(f"Reusable lesson: {item['lesson']}")
            print(f"Evidence: {', '.join(item['evidence_refs']) or 'none'}")
    if args.verify_live:
        failures=verify_live_evidence()
        if failures:
            for failure in failures: print(f"ERROR: {failure}")
            return 1
        print("Live GitHub Actions evidence verification passed.")
    print("Limit: structural validation does not prove app behavior.")
    return 0

if __name__=="__main__": sys.exit(main())
