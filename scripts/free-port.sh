#!/usr/bin/env bash
set -u

PORT="${1:-8080}"
PID=$(ss -ltnp "sport = :$PORT" | grep -oP 'pid=\K[0-9]+' | head -n 1)

if [ -z "$PID" ]; then
    echo "Port $PORT is free"
    exit 0
fi

echo "Port $PORT is used by PID $PID"
kill "$PID"