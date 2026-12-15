#!/usr/bin/env bash
set -euo pipefail

DOCS_DIR="${DOCS_DIR:-$(cd "$(dirname "$0")" && pwd)/docs}"
FORMAT="${1:-pdf}"

if [[ "$FORMAT" != "pdf" && "$FORMAT" != "docx" && "$FORMAT" != "both" ]]; then
  echo "Usage: $0 [pdf|docx|both]" >&2
  exit 1
fi

if ! command -v libreoffice >/dev/null 2>&1; then
  echo "Error: libreoffice is required but not installed." >&2
  exit 1
fi

if [[ ! -d "$DOCS_DIR" ]]; then
  echo "Error: docs directory not found at $DOCS_DIR" >&2
  exit 1
fi

convert_file() {
  local md_file="$1"
  local target_format="$2"
  local out_dir
  out_dir="$(dirname "$md_file")"

  libreoffice --headless --convert-to "$target_format" --outdir "$out_dir" "$md_file" >/dev/null
  echo "Converted: $md_file -> ${md_file%.md}.$target_format"
}

count=0
while IFS= read -r -d '' md_file; do
  if [[ "$FORMAT" == "pdf" || "$FORMAT" == "both" ]]; then
    convert_file "$md_file" "pdf"
  fi
  if [[ "$FORMAT" == "docx" || "$FORMAT" == "both" ]]; then
    convert_file "$md_file" "docx"
  fi
  count=$((count + 1))
done < <(find "$DOCS_DIR" -type f -name "*.md" -print0 | sort -z)

echo "Done. Processed $count markdown file(s)."
