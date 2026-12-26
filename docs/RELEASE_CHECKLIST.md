# Public open-source release checklist

**Status: not approved for public publication.** The developer reports personal use and a successful earlier GitHub Actions debug build. Those statements do not complete the pending device cases or verify the updated workflow. Record evidence, date, reviewer, and resulting decision for each item before checking it off. Do not include personal events or signing secrets in shared evidence.

## Rights and repository history

- [ ] Confirm the original generation service, terms, input rights, and redistribution permission for each alarm sound, logo, background, and design reference in [`ASSET_LICENSES.md`](../ASSET_LICENSES.md).
- [ ] Establish provenance and redistribution rights for all launcher and notification icons. Keep the Noto OFL notices with the font binaries and maintain the MIT license boundary.
- [ ] Approve the publication history approach in [`PUBLIC_HISTORY_PLAN.md`](PUBLIC_HISTORY_PLAN.md). Review a sanitized public candidate for old contact text, image content, commit metadata, and unintended files.
- [ ] Configure a repository-local GitHub noreply commit address before any future public commit. Confirm it without exposing the address in logs.

## Security and GitHub settings

- [ ] Review branch protection, minimal workflow token permissions, secret-scanning options, and repository security settings on the intended public repository.
- [ ] Provide a working private vulnerability reporting path. GitHub's private vulnerability reporting is a public-repository setting; enable and verify it as soon as a public candidate is created, before announcing the release.
- [ ] Run the **updated** Node.js 24 GitHub Actions workflow on a private branch or pull request and confirm analysis, all tests, debug APK build, artifact upload, and absence of Node.js 20 deprecation warnings.
- [ ] Repeat dependency advisory and secret scans immediately before publication; triage any new findings.

## Device behavior and existing data

- [ ] Record the app revision, Android version, model, result, and evidence for each case in [`DEVICE_TESTING.md`](DEVICE_TESTING.md). Personal use alone is not a completed test record.
- [ ] Verify day-before reminders, due alarms, all sounds, vibration, snooze, dismissal, reboot recovery, time/timezone changes, permissions, lock-screen privacy, offline use, all five languages, and RTL layouts on representative devices.
- [ ] Verify the installed app's signing certificate. If a new production key differs, approve and test a data-preserving path before installing a release APK over the developer's existing app. Do not uninstall or clear its data as a shortcut.
- [ ] Verify Android backup and device-transfer exclusions on a disposable device; confirm upgrade retention using synthetic data.

## Production artifact

- [ ] Decide the first public `versionName` and monotonically increasing `versionCode`; keep `com.shaif.calendar_alarm` unchanged.
- [ ] Generate or select a production signing key privately, store it securely with restricted backups, and confirm the four signing environment variables. See [`RELEASE_BUILD.md`](RELEASE_BUILD.md). Do not put keys in this repository or debug CI.
- [ ] Build a signed release APK in a private environment. Verify its signature, certificate, application ID, version, minimum SDK, and SHA-256 digest; install and test the exact artifact on a spare device.
- [ ] Capture and review **actual application screenshots** with synthetic events. Label them as real captures; keep AI-generated design mockups separately identified.

## Publication and follow-up

- [ ] Obtain explicit developer approval for the reviewed public source snapshot and asset inventory. Only then create or make a repository public; do not expose the original private history by accident.
- [ ] Write accurate GitHub release notes with tested features, device limitations, privacy behavior, asset-license status, version, and artifact digest. Do not claim a production release before the signed artifact is verified.
- [ ] After publication, collect **genuine** opt-in user feedback and adoption evidence. Do not invent download, user, or reliability statistics; use feedback to prioritize fixes.

The checklist records decisions to be made later. Creating this file does not authorize signing, publication, commits, pushes, or history changes.
