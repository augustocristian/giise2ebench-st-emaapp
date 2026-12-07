#!/usr/bin/env bash
# deploy.sh - Deploy the EmaApp SUT (auth + backend + client) with Docker Compose (Linux/macOS), from the repo root.
#
# Usage:   ./deploy.sh          build + start the SUT and wait until it answers
#          ./deploy.sh down     stop the SUT and delete its containers
# Ports:   client 80, backend 8080, auth 9000.
# Requires: Docker with the Compose plugin.

set -euo pipefail

ROOT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
COMPOSE=(docker compose -f "$ROOT_DIR/sut/docker-compose.yml" -p emaapp)

if [ ! -f "$ROOT_DIR/sut/docker-compose.yml" ]; then
    echo "ERROR: sut/docker-compose.yml not found." >&2
    exit 1
fi

if [ "${1:-}" = "down" ]; then
    exec "${COMPOSE[@]}" down -v
fi

"${COMPOSE[@]}" up -d --build

echo "==> Waiting for the SUT (backend :8080, auth :9000, client :80)"
for i in $(seq 1 60); do
    if curl -sf -o /dev/null http://localhost:8080/actuator/health \
        && curl -s -o /dev/null http://localhost:9000/ \
        && curl -sf -o /dev/null http://localhost/; then
        echo "SUT ready after ~$((i*5))s: http://localhost/"
        exit 0
    fi
    sleep 5
done
echo "ERROR: the SUT did not become ready within 5 minutes." >&2
"${COMPOSE[@]}" logs --tail 100 >&2
exit 1
