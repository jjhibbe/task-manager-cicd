#!/usr/bin/env bash
set -euo pipefail
docker run -d --name task-manager-ci -p 127.0.0.1:8080:8080 task-manager-cicd:ci
url="http://127.0.0.1:8080/api/tasks"
for attempt in $(seq 1 30); do
  if curl --fail --silent --show-error --max-time 2 "$url" -o /tmp/tasks.json; then
    python3 -c 'import json; assert json.load(open("/tmp/tasks.json")) == []'
    echo "Application ready: HTTP 200, empty task list"
    exit 0
  fi
  echo "Waiting for readiness: $attempt/30"
  sleep 2
done
echo 'Readiness check failed' >&2
exit 1
