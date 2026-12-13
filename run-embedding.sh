#!/usr/bin/env bash
set -euo pipefail

LLAMA_SERVER="${LLAMA_SERVER:-$HOME/Applications/llama.cpp/build/bin/llama-server}"
MODEL="${MODEL:-$HOME/Applications/models/nomic-embed-text/nomic-embed-text-v1.5.Q4_K_M.gguf}"
HOST="${HOST:-0.0.0.0}"
PORT="${PORT:-8076}"
CTX_SIZE="${CTX_SIZE:-8192}"
THREADS="${THREADS:-$(nproc)}"

exec "$LLAMA_SERVER" \
  -m "$MODEL" \
  --embedding \
  --pooling mean \
  --host "$HOST" \
  --port "$PORT" \
  --ctx-size "$CTX_SIZE" \
  --ubatch-size 2048 \
  --threads "$THREADS"
