#!/usr/bin/env bash
# Ajusta o projeto Android gerado pelo Capacitor.
set -euo pipefail

PKG_DIR=android/app/src/main/java/br/com/randomprints/financas
mkdir -p "$PKG_DIR"
cp native/MainActivity.java "$PKG_DIR/MainActivity.java"
cp native/FinNativePlugin.java "$PKG_DIR/FinNativePlugin.java"

mkdir -p android/app/src/main/res/xml android/app/src/main/res/drawable
cp native/file_paths.xml android/app/src/main/res/xml/file_paths.xml
cp native/ic_stat_notify.xml android/app/src/main/res/drawable/ic_stat_notify.xml

MAN=android/app/src/main/AndroidManifest.xml
add_perm () {
  if ! grep -q "$1" "$MAN"; then
    sed -i "s#<uses-permission android:name=\"android.permission.INTERNET\" />#<uses-permission android:name=\"android.permission.INTERNET\" />\n    <uses-permission android:name=\"$1\" $2/>#" "$MAN"
  fi
}
add_perm android.permission.WRITE_EXTERNAL_STORAGE 'android:maxSdkVersion="28" '
add_perm android.permission.POST_NOTIFICATIONS ''
add_perm android.permission.SCHEDULE_EXACT_ALARM ''
add_perm android.permission.RECEIVE_BOOT_COMPLETED ''
grep -n "uses-permission" "$MAN"

COLORS=android/app/src/main/res/values/colors.xml
if [ -f "$COLORS" ]; then
  sed -i 's#<color name="colorPrimary">[^<]*</color>#<color name="colorPrimary">\#1B3654</color>#' "$COLORS"
  sed -i 's#<color name="colorPrimaryDark">[^<]*</color>#<color name="colorPrimaryDark">\#1B3654</color>#' "$COLORS"
  sed -i 's#<color name="colorAccent">[^<]*</color>#<color name="colorAccent">\#2B5D93</color>#' "$COLORS"
fi

RUN="${GITHUB_RUN_NUMBER:-1}"
sed -i -E "s/versionCode [0-9]+/versionCode ${RUN}/" android/app/build.gradle
sed -i -E "s/versionName \"[^\"]*\"/versionName \"1.${RUN}\"/" android/app/build.gradle

# Mesma assinatura em todos os builds, para atualizar o app sem perder os dados
mkdir -p ~/.android
cp ../keystore/debug.keystore ~/.android/debug.keystore

echo "Projeto Android ajustado (versão 1.${RUN})."
