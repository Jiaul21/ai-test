#!/usr/bin/env bash
set -euo pipefail

LLAMA_SERVER="${LLAMA_SERVER:-$HOME/Applications/llama.cpp/build/bin/llama-server}"
MODEL="${MODEL:-$HOME/models/qwen2.5-coder-3b/Qwen2.5-Coder-3B-Instruct-Q4_K_M.gguf}"
HOST="${HOST:-0.0.0.0}"
PORT="${PORT:-8075}"
CTX_SIZE="${CTX_SIZE:-8192}"
THREADS="${THREADS:-$(nproc)}"

exec "$LLAMA_SERVER" \
  -m "$MODEL" \
  --host "$HOST" \
  --port "$PORT" \
  --ctx-size "$CTX_SIZE" \
  --threads "$THREADS" \
  --parallel 1 \
  --cache-prompt \
  --jinja
