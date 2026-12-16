#!/usr/bin/env bash
set -euo pipefail
if ! command -v gradle >/dev/null 2>&1; then
  echo "Gradle não encontrado. Abra o projeto no Android Studio ou instale Gradle."
  exit 1
fi
gradle :app:assembleDebug
echo "APK gerado em: app/build/outputs/apk/debug/app-debug.apk"
