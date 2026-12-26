# Calendar Alarm — Flutter/Android source

This is the locked forest-green, soft mint/sage, cream-CA-logo design. It is an offline, no-login, no-ads Android app source package; not a compiled APK. The six approved screen images are kept in `design_refs/` for comparison. UI is implemented with Flutter widgets, not flattened screenshots.

## Features

- One event is both the previous-evening reminder and the due-time alarm; no separate reminder switch.
- Create by validity (days/weeks/months/years, including 28/56 days) or choose a date/time; edit, delete, mark done, renew, and snooze 10 minutes.
- Silent, ongoing notification at the configured evening time **one calendar day before** a due date. Default: 6:00 PM. The event stays in the app until marked done. Android may still let users dismiss or hide an ongoing notification; an app cannot guarantee an undismissable notification.
- Due-time exact alarm when Android grants exact-alarm access; custom local looping sound, lock-screen alarm notification and full-screen intent where permitted. Four bundled WAV sounds. If exact-alarm access is denied, scheduling falls back to an inexact alarm and timing is not guaranteed. Full-screen display is OS-controlled, especially Android 14+.
- Local JSON in Android SharedPreferences. Re-schedules on reboot, time/timezone change, app upgrade, and exact-alarm grant. No server and no network permission.
- English default; Roman Hindi, Hindi, Urdu, and Arabic selectable. Urdu/Arabic are RTL. Core app text is translated; category/sound names and some generated time labels remain English in this v1 source.
- Home, Completed, Settings bottom navigation; welcome, add/edit, all reminders, detail, and alarm views. Settings has the creator card and contact links, no backup/restore.

## Build

Recommended toolchain: Flutter 3.50.x with its bundled Dart 3.14.x, JDK 17, Android SDK Platform 36 or newer and Build Tools 36.0.0 or newer, and an Android phone/emulator API 26+. The checked-in Android toolchain uses Gradle 9.9.4, Android Gradle Plugin 9.3.1, and Kotlin Gradle Plugin 2.4.20. Flutter's Android build-tool compatibility guidance requires AGP 9.1.1+, Gradle 9.3.1+, and KGP 2.4.10+ when KGP is used. The committed `pubspec.lock` requires at least Dart 3.11; Dart 3.5 alone is insufficient for a locked dependency install. The project includes the Gradle wrapper; `android/local.properties` is generated locally and must stay untracked.

1. Clone the repository and open a terminal at its root. Do not run `flutter create` over this project.
2. Run `flutter pub get` and `flutter analyze`.
3. Run `flutter test` if tests are present, then `flutter build apk --debug`.
4. Run `flutter run` on a real Android device; allow notifications and exact alarms in Android settings.

Release builds require a private signing key. Set `CALENDAR_ALARM_KEYSTORE_PATH`, `CALENDAR_ALARM_KEYSTORE_PASSWORD`, `CALENDAR_ALARM_KEY_ALIAS`, and `CALENDAR_ALARM_KEY_PASSWORD` in the build environment before running `flutter build apk --release`. The keystore path must point to a private file outside the repository. A release build fails when these values are absent; debug builds use Android's normal debug signing. Never commit a signing key or its passwords.

Build verification on 2026-12-26 succeeded with the available Flutter 3.47.1/Dart 3.13.1 SDK and JDK 17.0.21.1: `flutter pub get`, `flutter analyze`, and `flutter build apk --debug` completed, and a source-only temporary copy built a debug APK. No automated tests are present. The recommended Flutter 3.50/Dart 3.14 combination and a signed release build have not been tested.

Device behavior still needs validation: new 1-day event with notice time a few minutes ahead on the previous date; due alarm; snooze; mark done; reboot; edit/delete; permission denial; RTL UI; Android 13 and 14+ full-screen access. Testing previous-day notice may require changing test dates/settings carefully; avoid changing a personal phone's clock if other apps rely on it.

## Assets and structure

- `assets/images/ca_logo.png`: approved 4096×4096 transparent cream CA-with-clock logo, forest-green calendar tabs.
- `assets/fonts/`: bundled Noto Sans/Noto Sans Arabic fonts. Noto fonts are distributed under SIL Open Font License 1.1; keep the font license/attribution when redistributing. Platform font fallback renders Hindi and Urdu glyphs not in the chosen file.
- `android/app/src/main/res/raw/`: four local sounds. UI backgrounds/glass/blur-like orbs and icons are Flutter-drawn, so there are no missing external background URLs.
- `design_refs/`: welcome, home, add/edit, completed, alarm, revised settings mockups. These are reference images, not shipped into the app binary.
- `lib/`: screen widgets, app state, localization and date logic. `android/`: local storage, notification scheduling and sound playback.

## Important product constraints

The silent notification is scheduled only if its one-day-before evening time is still in the future when an event is created. On Android, a user can disable notifications/channels, battery-optimize an app, or deny exact alarms/full-screen intents. The persistent event card is the reliable in-app record; the OS owns notification presentation. Android backup and device transfer exclude app data, including saved events; this does not erase data already on a device. Local data will normally be lost when the app is uninstalled or its storage is cleared. For production, add database migration, accessibility review, notification action testing, and locale QA.

Creator: Designed & made by Shaif Ali Khan · shaifali789@gmail.com · [@shaifali890](https://www.instagram.com/shaifali890/?hl=en).
