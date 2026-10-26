#!/usr/bin/env bash
# Copia bibliotecas e fontes para dentro do app (funciona sem internet).
set -euo pipefail
mkdir -p www/vendor/fonts
cp node_modules/html2canvas/dist/html2canvas.min.js www/vendor/
cp node_modules/jspdf/dist/jspdf.umd.min.js www/vendor/
for w in 400 500 600 700 800; do
  cp "node_modules/@fontsource/plus-jakarta-sans/files/plus-jakarta-sans-latin-${w}-normal.woff2" www/vendor/fonts/ || echo "fonte ${w} não encontrada"
done
ls -la www/vendor www/vendor/fonts
