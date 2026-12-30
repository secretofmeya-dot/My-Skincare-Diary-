# My Skincare Diary — Android project

A native Android WebView shell with an offline-first HTML/JavaScript app stored in app-private WebView local storage.

## Included
- Home dashboard and daily progress
- Editable morning/night routine steps and checklists
- Product collection: add, edit, delete, search, dates, PAO, usage time and notes
- Monthly calendar and routine completion history
- Weekly/monthly-style progress foundations (calendar monthly consistency)
- Skincare notes
- Profile, reminder times, sunscreen interval, JSON backup/restore, reset
- Android notification channel and scheduled morning/night/sunscreen notifications; alarm schedules are restored after reboot

## Build APK
1. Open this folder in Android Studio.
2. Allow Gradle sync (Android Gradle Plugin 8.7.3; JDK 17; Android SDK 35).
3. Use **Build > Build Bundle(s) / APK(s) > Build APK(s)**.
4. Install the resulting debug APK on your Android phone and allow notifications when prompted.

## Important implementation notes
- The app stores data locally in WebView localStorage. Clearing app storage or uninstalling the app removes local data; export a JSON backup regularly.
- Android's inexact repeating alarms may be delayed by battery optimization / Doze. Users should allow notifications and may need to exempt the app from battery restrictions for more reliable reminders.
- The first version does not sync across devices, upload images to cloud, or provide encrypted backup. Product photos are not yet implemented in this build.
- No skin-condition scoring or diagnosis is performed.

## Build APK automatically (without installing Android Studio)

The repository includes `.github/workflows/build-apk.yml`. Upload/push this project to a GitHub repository, then open **Actions → Build My Skincare Diary APK → Run workflow**. When the workflow succeeds, download the `MySkincareDiary-debug-apk` artifact and extract `app-debug.apk` to your Android phone.

This hosted build workflow has been prepared but has not been run from this workspace. The APK is therefore not yet compiled or tested on a device. The app is a debug build; do not distribute it publicly as a production release without signing and a full QA/security review.
