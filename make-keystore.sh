#!/usr/bin/env sh
# Generates a release keystore + keystore.properties. KEEP BOTH FILES SAFE and backed up:
# losing the keystore means you can never ship an update over the same app.
set -eu
read -r -p "Keystore password (min 6 chars): " PW
keytool -genkeypair -v -keystore tabfixpro-release.jks -alias tabfixpro -keyalg RSA -keysize 2048 -validity 10000 \
  -storepass "$PW" -keypass "$PW" -dname "CN=TabFix Pro, O=TabFix, C=EG"
cat > keystore.properties <<EOP
storeFile=tabfixpro-release.jks
storePassword=$PW
keyAlias=tabfixpro
keyPassword=$PW
EOP
echo "Done. Now run: ./gradlew assembleRelease"
