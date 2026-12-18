# TabFix Pro Android Project
Open this folder in Android Studio. See `docs/IMPLEMENTATION_NOTES.md` for scope and limitations.

## Build from the command line

The project includes `gradlew` (Linux/macOS) and `gradlew.bat` (Windows).
On first run they download Gradle 8.9; internet access is required. Android SDK
and a compatible JDK (17 or newer) must also be installed/configured.

Windows:

```bat
gradlew.bat assembleDebug
```

Linux/macOS:

```sh
./gradlew assembleDebug
```

APK output (if the Android build succeeds): `app/build/outputs/apk/debug/app-debug.apk`.

## Release APK (signed, ready to install)

1. `./make-keystore.sh` (once) — creates `tabfixpro-release.jks` and `keystore.properties`.
2. `./gradlew assembleRelease` (Windows: `gradlew.bat assembleRelease`).
3. Output: `app/build/outputs/apk/release/app-release.apk`.

Without `keystore.properties` the release build falls back to the debug key (installable, but not for store publishing).

## No Android Studio? Build in the cloud

Push this folder to a GitHub repo, open the Actions tab, run "Build APK", then download the `TabFixPro-apk` artifact.
