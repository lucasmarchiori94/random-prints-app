#!/usr/bin/env bash
# Ajusta o projeto Android gerado pelo Capacitor.
set -euo pipefail

PKG_DIR=android/app/src/main/java/br/com/randomprints/gestao2
mkdir -p "$PKG_DIR"
cp native/MainActivity.java "$PKG_DIR/MainActivity.java"
cp native/RPNativePlugin.java "$PKG_DIR/RPNativePlugin.java"

mkdir -p android/app/src/main/res/xml
cp native/file_paths.xml android/app/src/main/res/xml/file_paths.xml

MAN=android/app/src/main/AndroidManifest.xml
if ! grep -q WRITE_EXTERNAL_STORAGE "$MAN"; then
  sed -i 's#<uses-permission android:name="android.permission.INTERNET" />#<uses-permission android:name="android.permission.INTERNET" />\n    <uses-permission android:name="android.permission.WRITE_EXTERNAL_STORAGE" android:maxSdkVersion="28" />#' "$MAN"
fi

# Permite ao app enxergar o WhatsApp e o WhatsApp Business (Android 11+)
if ! grep -q "com.whatsapp.w4b" "$MAN"; then
  sed -i 's#</manifest>#    <queries>\n        <package android:name="com.whatsapp" />\n        <package android:name="com.whatsapp.w4b" />\n    </queries>\n</manifest>#' "$MAN"
fi

# Notificações (Android 13+) e ícone pequeno das notificações
if ! grep -q POST_NOTIFICATIONS "$MAN"; then
  sed -i 's#<uses-permission android:name="android.permission.INTERNET" />#<uses-permission android:name="android.permission.INTERNET" />\n    <uses-permission android:name="android.permission.POST_NOTIFICATIONS" />#' "$MAN"
fi
cp -r native/res/. android/app/src/main/res/

# Cores da barra de status (verde da marca)
COLORS=android/app/src/main/res/values/colors.xml
if [ -f "$COLORS" ]; then
  sed -i 's#<color name="colorPrimary">[^<]*</color>#<color name="colorPrimary">\#24433F</color>#' "$COLORS"
  sed -i 's#<color name="colorPrimaryDark">[^<]*</color>#<color name="colorPrimaryDark">\#24433F</color>#' "$COLORS"
  sed -i 's#<color name="colorAccent">[^<]*</color>#<color name="colorAccent">\#3E6A64</color>#' "$COLORS"
fi

# Versão do app = número do build
RUN="${GITHUB_RUN_NUMBER:-1}"
sed -i -E "s/versionCode [0-9]+/versionCode ${RUN}/" android/app/build.gradle
sed -i -E "s/versionName \"[^\"]*\"/versionName \"$(cat VERSION)\"/" android/app/build.gradle

# Mesma assinatura em todos os builds, para atualizar o app sem perder os dados
mkdir -p ~/.android
cp keystore/debug.keystore ~/.android/debug.keystore

echo "Projeto Android ajustado (versão 1.${RUN})."
