# Changelog

## 1.0.1 — technical security and build readiness

- Updated the Android build toolchain to Gradle 9.9.4, Android Gradle Plugin 9.3.1, and Kotlin Gradle Plugin 2.4.20. Added the published Gradle distribution checksum.
- Restored the Gradle wrapper JAR and launch scripts for clean-clone Android builds. Verified the wrapper JAR against Gradle's published SHA-256 checksum.
- Replaced debug signing for release variants with environment-based production signing. Release signing requires a private keystore and credentials; debug signing remains available for debug builds.
- Restricted system broadcast handling to the boot, app-upgrade, time, timezone, and exact-alarm-permission actions already declared in the manifest.
- Disabled Android backup and added explicit legacy and Android 12+ extraction rules that exclude app data from cloud backup and device transfer. Existing on-device data is not cleared.
- Updated build instructions and Git ignore rules. App UI, language text, assets, alarms, reminders, and storage format were not changed.
- Verified `flutter pub get`, `flutter analyze`, and a debug APK build with Flutter 3.47.1, Dart 3.13.1, and JDK 17.0.21.1. A source-only temporary copy also built a debug APK. No automated tests are present. The recommended Flutter 3.50/Dart 3.14 combination and device behavior remain untested.
- Confirmed that the release signing validation task fails when signing environment variables are absent. OSV returned no advisories for the eight locked hosted Dart packages, 50 resolved debug-runtime Maven coordinates, Gradle 9.9.4, AGP 9.3.1, or KGP 2.4.20 at the time of this check.

## 1.0.0 — first source handoff

- Locked the six approved forest-green/mint screens and bundled them as visual references.
- Bundled the selected 4K green-accent cream CA-with-clock logo, Noto fonts, and four generated local alarm sounds.
- Built Flutter welcome, home, add/edit, all reminders, detail, completed, alarm, and settings flows with an offline Android bridge.
- Added day-before silent notice, due alarm, snooze, completion, renewal, notification/alarm permissions, and boot/time-change rescheduling.
- Added English-first UI with Roman Hindi, Hindi, Urdu, Arabic and RTL layout; creator credit/contact; removed backup/restore and top-right duplicate settings gear.
- Package is source-only; Flutter/Android SDK build and device verification remain to be performed.
