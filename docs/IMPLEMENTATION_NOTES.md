# TabFix Pro — Android rebuild scaffold

- New package/application ID: `com.tabfixpro.app`.
- Approved TF Monogram identity and purple/eggplant/silver palette integrated.
- Samsung-only manufacturer gate.
- Device Owner diagnostics, ADB global-setting control, and factory-reset restriction control are implemented in Kotlin.

## Important
This is a source project, not a compiled APK. The supplied original APK's package/resources were inspected, but its DEX was not fully decompiled. This is therefore a clean reimplementation of identified core operations, not a verified recreation of every original screen or behavior. Device Owner enrollment must use an authorized Android Enterprise provisioning flow on a suitably prepared device; the app does not bypass Android/Samsung security controls. Test on target Samsung models and One UI versions before production.

## Build
Open in Android Studio with JDK 17, allow Gradle sync, then Build > Build Bundle(s) / APK(s) > Build APK(s). AGP 8.7.3, Kotlin 2.0.21, compile SDK 35.
