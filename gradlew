#!/usr/bin/env sh
# TabFix Pro Gradle bootstrap launcher (downloads Gradle 8.9 on first run).
set -eu
VERSION=8.9
if [ -n "${GRADLE_USER_HOME:-}" ]; then GH="$GRADLE_USER_HOME"; else GH="$HOME/.gradle"; fi
DIST="$GH/wrapper/dists/gradle-$VERSION-bin/tabfixpro-bootstrap"
GRADLE="$DIST/gradle-$VERSION/bin/gradle"
if [ ! -x "$GRADLE" ]; then
  mkdir -p "$DIST"
  ZIP="$DIST/gradle-$VERSION-bin.zip"
  echo "Downloading Gradle $VERSION..."
  if command -v curl >/dev/null 2>&1; then curl -fL --retry 3 "https://services.gradle.org/distributions/gradle-$VERSION-bin.zip" -o "$ZIP"
  elif command -v wget >/dev/null 2>&1; then wget -O "$ZIP" "https://services.gradle.org/distributions/gradle-$VERSION-bin.zip"
  else echo "Install curl or wget to download Gradle." >&2; exit 1; fi
  unzip -q -o "$ZIP" -d "$DIST"
  rm -f "$ZIP"
fi
exec "$GRADLE" "$@"
