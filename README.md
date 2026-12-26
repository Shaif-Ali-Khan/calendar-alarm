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

Prerequisites: Flutter stable with Dart 3.5+, Android SDK/API 35+, JDK 17, Android phone/emulator API 26+. The project contains customized Android source and Gradle configuration. A Gradle wrapper, `android/local.properties`, and Flutter-generated platform metadata are machine-specific and are deliberately not included.

1. Unzip, open a terminal inside `calendar_alarm/`.
2. Run `flutter create . --platforms android --org com.shaif` to generate the missing runner/wrapper files. **Do not use `--overwrite`.** Verify that the custom `MainActivity.kt`, `AlarmCore.kt`, manifest, and Gradle files are still present. If your Flutter version replaces them, copy those files back from the ZIP.
3. Run `flutter pub get` and `flutter analyze`; address any version-specific warnings before release.
4. Run `flutter run` on a real Android device; allow notifications and exact alarms in Android settings. To build: `flutter build apk --release` (signing configuration is needed for Play distribution).

No SDK is available in the environment where this package was prepared, so **no successful compile, runtime test, or APK is claimed**. The recommended validation on device: new 1-day event with notice time a few minutes ahead on the previous date; due alarm; snooze; mark done; reboot; edit/delete; permission denial; RTL UI; Android 13 and 14+ full-screen access. Testing previous-day notice may require changing test dates/settings carefully; avoid changing a personal phone's clock if other apps rely on it.

## Assets and structure

- `assets/images/ca_logo.png`: approved 4096×4096 transparent cream CA-with-clock logo, forest-green calendar tabs.
- `assets/fonts/`: bundled Noto Sans/Noto Sans Arabic fonts. Noto fonts are distributed under SIL Open Font License 1.1; keep the font license/attribution when redistributing. Platform font fallback renders Hindi and Urdu glyphs not in the chosen file.
- `android/app/src/main/res/raw/`: four local sounds. UI backgrounds/glass/blur-like orbs and icons are Flutter-drawn, so there are no missing external background URLs.
- `design_refs/`: welcome, home, add/edit, completed, alarm, revised settings mockups. These are reference images, not shipped into the app binary.
- `lib/`: screen widgets, app state, localization and date logic. `android/`: local storage, notification scheduling and sound playback.

## Important product constraints

The silent notification is scheduled only if its one-day-before evening time is still in the future when an event is created. On Android, a user can disable notifications/channels, battery-optimize an app, or deny exact alarms/full-screen intents. The persistent event card is the reliable in-app record; the OS owns notification presentation. There is no cloud backup because no account/sync has been built. Local data will normally be lost when the app is uninstalled or its storage is cleared. For production, add database migration, accessibility review, notification action testing, and locale QA.

Creator: Designed & made by Shaif Ali Khan · shaifali789@gmail.com · [@shaifali890](https://www.instagram.com/shaifali890/?hl=en).
