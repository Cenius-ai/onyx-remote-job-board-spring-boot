#!/usr/bin/env bash
set -euo pipefail

cd "$(dirname "$0")"

echo "=== Onyx Job Board — Install ==="

# ---------- Fonts ----------
echo "Downloading Onest fonts..."
FONTS_DIR="src/main/resources/static/fonts"
mkdir -p "$FONTS_DIR"

FONT_CSS=$(curl -sS "https://fonts.googleapis.com/css2?family=Onest:wght@300;400;500;600;700&display=swap" \
  -H "User-Agent: Mozilla/5.0 (X11; Linux x86_64)")

# Extract URLs in order (each font-face block has one url)
URLS=$(echo "$FONT_CSS" | grep -oP 'url\(\K[^)]+' || true)
WEIGHTS=(300 400 500 600 700)
IDX=0

for url in $URLS; do
  if [ $IDX -ge ${#WEIGHTS[@]} ]; then break; fi
  WEIGHT="${WEIGHTS[$IDX]}"
  FONT_FILE="$FONTS_DIR/onest-${WEIGHT}.ttf"
  if [ ! -f "$FONT_FILE" ] || [ ! -s "$FONT_FILE" ]; then
    echo "  -> onest-${WEIGHT}.ttf"
    curl -sSL "$url" -o "$FONT_FILE" || echo "  (warning: download failed for weight $WEIGHT)"
  fi
  IDX=$((IDX + 1))
done

echo "Fonts ready."

# ---------- Build ----------
echo "Building application (this warms ~/.m2 and compiles)..."
sh mvnw -q -DskipTests package 2>&1

echo ""
echo "=== Install complete ==="
echo "Run: java -jar target/onyx-1.0.0.jar"
echo "Or:  sh mvnw -q spring-boot:run"
