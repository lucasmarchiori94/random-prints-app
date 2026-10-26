#!/usr/bin/env bash
# Copia as fontes para dentro do app (funciona sem internet).
set -euo pipefail
mkdir -p www/vendor/fonts
for w in 400 500 600 700 800; do
  cp "node_modules/@fontsource/plus-jakarta-sans/files/plus-jakarta-sans-latin-${w}-normal.woff2" www/vendor/fonts/ || echo "fonte ${w} não encontrada"
done
ls -la www/vendor/fonts
