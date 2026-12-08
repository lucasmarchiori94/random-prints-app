#!/usr/bin/env bash
# Copia bibliotecas e fontes para dentro do app (funciona sem internet).
set -euo pipefail
mkdir -p www/vendor/fonts
cp node_modules/html2canvas/dist/html2canvas.min.js www/vendor/
cp node_modules/jspdf/dist/jspdf.umd.min.js www/vendor/
for f in firebase-app-compat.js firebase-auth-compat.js firebase-firestore-compat.js; do cp "node_modules/firebase/$f" www/vendor/; done
for w in 400 500 600 700 800; do
  cp "node_modules/@fontsource/plus-jakarta-sans/files/plus-jakarta-sans-latin-${w}-normal.woff2" www/vendor/fonts/ || echo "fonte ${w} não encontrada"
done
for f in "pixelify-sans/files/pixelify-sans-latin-400-normal.woff2" "pixelify-sans/files/pixelify-sans-latin-600-normal.woff2" "pixelify-sans/files/pixelify-sans-latin-700-normal.woff2" "press-start-2p/files/press-start-2p-latin-400-normal.woff2"; do
  cp "node_modules/@fontsource/$f" www/vendor/fonts/ || echo "fonte $f não encontrada"
done
ls -la www/vendor www/vendor/fonts
