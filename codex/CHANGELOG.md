# Changelog

## 1.0.2 — privacy and open-source preparation (unreleased)

- Added a five-language **Show Event Title on Lock Screen** setting, off by default and saved in existing local app state. Day-before and due-time notifications use translated generic text when off; the alarm view hides event details when off. Visible reminders and active alarm notifications refresh in place when the setting changes. Scheduled alarm identities and event records are preserved.
- Removed global lock-screen display flags from the activity. A due alarm can request the full-screen view only with an active local alarm token. Dismissing or snoozing clears that state before the app returns to event pages.
- Removed developer email and social links/actions from the app, README, and settings design reference. The developer name remains. Earlier Git history still contains contact information in source text, a design image, and commit email metadata; no history was rewritten.
- Added `PRIVACY.md`, standard MIT `LICENSE` for materials the developer has rights to license, `ASSET_LICENSES.md`, and complete SIL Open Font License 1.1 notices with original Noto copyright lines in `LICENSES/`. AI-generated and launcher asset redistribution rights remain pending developer confirmation.
- Updated README privacy, licensing, and toolchain guidance. Filled three previously missing `tomorrow` translations. Verified matching translation keys across all five languages.
- Verified `flutter pub get`, `flutter analyze` (no issues), and `flutter build apk --debug` with Flutter 3.47.1, Dart 3.13.1, and JDK 17.0.21.1. A source-only temporary copy also resolved dependencies and built a debug APK. No automated tests are present. No real-device alarm or lock-screen behavior was tested.
- Current text-file scans found no personal contact values, private system paths, or credential assignments; all tracked asset paths were found in the license inventory. Sensitive local build/signing files remain ignored and the Gradle wrapper remains tracked. The production manifest has no internet permission; Flutter debug/profile manifests retain their development-only permission.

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
