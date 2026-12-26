# Calendar Alarm — Flutter/Android source

Calendar Alarm is an offline Android app for local event reminders and alarms. It has no login, ads, or analytics. The production manifest has no internet permission; Flutter debug/profile variants include it for development tooling. It uses the forest-green, soft mint/sage, cream-CA-logo design. This repository is a source package, not a compiled APK. The six screen images in `design_refs/` are visual references; the UI uses Flutter widgets.

## Features

- One event is both the previous-evening reminder and the due-time alarm; no separate reminder switch.
- Create by validity (days/weeks/months/years, including 28/56 days) or choose a date/time; edit, delete, mark done, renew, and snooze 10 minutes.
- Silent, ongoing notification at the configured evening time **one calendar day before** a due date. Default: 6:00 PM. The event stays in the app until marked done. Android may still let users dismiss or hide an ongoing notification; an app cannot guarantee an undismissable notification.
- Due-time exact alarm when Android grants exact-alarm access; custom local looping sound, lock-screen alarm notification and full-screen intent where permitted. Four bundled WAV sounds. If exact-alarm access is denied, scheduling falls back to an inexact alarm and timing is not guaranteed. Full-screen display is OS-controlled, especially Android 14+.
- Local JSON in Android SharedPreferences. Re-schedules on reboot, time/timezone change, app upgrade, and exact-alarm grant. No server and no network permission.
- English default; Roman Hindi, Hindi, Urdu, and Arabic selectable. Urdu/Arabic are RTL. Core app text is translated; category/sound names and some generated time labels remain English in this v1 source.
- Home, Completed, Settings bottom navigation; welcome, add/edit, all reminders, detail, and alarm views. Settings has the creator card, no backup/restore.
- The Settings toggle **Show Event Title on Lock Screen** is off by default. When off, reminder and due-alarm notifications show generic text, and the alarm view hides event details. When on, notification titles and the alarm view can show the event title. Android controls final lock-screen presentation.

## Build

Verified local toolchain: Flutter 3.47.1 with bundled Dart 3.13.1, JDK 17.0.21.1, Android SDK Platform 36 and Build Tools 36.0.0. The committed `pubspec.lock` requires Dart 3.11 or newer; `pubspec.yaml` allows Dart 3.5 or newer for dependency resolution, but a locked install on an older Dart may fail. Use Flutter 3.47.1 or newer with Dart 3.11 or newer and a compatible JDK 17/Android SDK. The checked-in Android toolchain uses Gradle 9.9.4, Android Gradle Plugin 9.3.1, and Kotlin Gradle Plugin 2.4.20. The project includes the Gradle wrapper; `android/local.properties` is generated locally and must stay untracked. Android min SDK is API 26.

1. Clone the repository and open a terminal at its root. Do not run `flutter create` over this project.
2. Run `flutter pub get` and `flutter analyze`.
3. Run `flutter test` if tests are present, then `flutter build apk --debug`.
4. Run `flutter run` on a real Android device; allow notifications and exact alarms in Android settings.

Release builds require a private signing key. Set `CALENDAR_ALARM_KEYSTORE_PATH`, `CALENDAR_ALARM_KEYSTORE_PASSWORD`, `CALENDAR_ALARM_KEY_ALIAS`, and `CALENDAR_ALARM_KEY_PASSWORD` in the build environment before running `flutter build apk --release`. The keystore path must point to a private file outside the repository. A release build fails when these values are absent; debug builds use Android's normal debug signing. Never commit a signing key or its passwords.

Phase 2 build results are recorded in `codex/CHANGELOG.md`. A signed release build and device behavior have not been tested.

Device behavior still needs validation: new 1-day event with notice time a few minutes ahead on the previous date; due alarm; snooze; mark done; reboot; edit/delete; permission denial; RTL UI; Android 13 and 14+ full-screen access. Testing previous-day notice may require changing test dates/settings carefully; avoid changing a personal phone's clock if other apps rely on it.

## Assets and structure

- `assets/images/ca_logo.png`: approved 4096×4096 transparent cream CA-with-clock logo, forest-green calendar tabs.
- `assets/fonts/`: bundled Noto Sans/Noto Sans Arabic fonts under SIL Open Font License 1.1, with original notices in [`LICENSES/`](LICENSES/). Platform font fallback renders Hindi and Urdu glyphs not in the chosen file.
- `android/app/src/main/res/raw/`: four local sounds. UI backgrounds/glass/blur-like orbs and icons are Flutter-drawn, so there are no missing external background URLs.
- `design_refs/`: welcome, home, add/edit, completed, alarm, revised settings mockups. These are reference images, not shipped into the app binary.
- `lib/`: screen widgets, app state, localization and date logic. `android/`: local storage, notification scheduling and sound playback.

## Important product constraints

The silent notification is scheduled only if its one-day-before evening time is still in the future when an event is created. On Android, a user can disable notifications/channels, battery-optimize an app, or deny exact alarms/full-screen intents. The persistent event card is the reliable in-app record; the OS owns notification presentation. Android backup and device transfer exclude app data, including saved events; this does not erase data already on a device. Local data will normally be lost when the app is uninstalled or its storage is cleared. For production, add database migration, accessibility review, notification action testing, and locale QA.

## Privacy and licensing

The app keeps event data in Android app-private local storage. Android backup and device transfer are disabled for app data. See [`PRIVACY.md`](PRIVACY.md) for storage, permissions, retention, and lock-screen behavior.

The project's [`LICENSE`](LICENSE) contains the MIT License for code and documentation that the developer has the right to license, copyright (c) 2026 Shaif Ali Khan. The third-party Noto fonts remain under their own SIL Open Font License notices in [`LICENSES/`](LICENSES/). Redistribution rights for AI-generated and launcher assets remain unresolved; see [`ASSET_LICENSES.md`](ASSET_LICENSES.md) before publishing or redistributing the complete repository.

Creator: Designed & made by Shaif Ali Khan.
