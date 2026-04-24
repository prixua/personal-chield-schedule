# Minha Agenda Pessoal

Personal app for schedule alignment between family members. Shows who is with whom on any given date, with ±2 days context.

---

## Technologies

- **Kotlin Multiplatform (KMP)** — shared logic and UI across Android and Desktop
- **Compose Multiplatform** — declarative UI for both targets
- **kotlinx.datetime** — date arithmetic and cycle calculation
- **kotlinx.serialization** — JSON config parsing
- **multiplatform-settings** — persistent user preferences (dark mode) via SharedPreferences on Android and Java Preferences on Desktop
- **Gradle 8.9** with Kotlin DSL

---

## Purpose

This app aligns the custody and work schedules of family members. Each person's schedule is defined as a cycle of behaviors (date ranges with presence/absence), and the app calculates the correct state for any date by cycling through that list indefinitely.

The app shows the selected date plus the two days before and after, making it easy to see context at a glance.

---

## Schedule Configuration

All schedule data lives in a single bundled JSON file:

```
composeApp/src/commonMain/composeResources/files/schedule_config.json
```

This file is shared between Android and Desktop — no duplicate configs.

### Structure

Each person has a `behaviors` array. The app cycles through it indefinitely using modulo arithmetic on the total duration.

```json
{
  "personKey": {
    "displayName": "Name shown in UI",
    "displayMode": "presence",
    "presenceLabel": "the children",
    "behaviors": [
      {
        "startDate": "2026-04-22",
        "endDate": "2026-04-23",
        "description": "Person with children",
        "isPresent": true
      }
    ]
  }
}
```

**`displayMode` values:**
- `"presence"` — renders as `"[displayName] está COM/SEM [presenceLabel]"` based on `isPresent`
- `"description"` — renders the `description` field directly

**Important:** The `behaviors` array must represent exactly **one complete cycle**. The app wraps around after the last entry. If the cycle is not clean (e.g., 1.5 cycles), the wrap will produce incorrect results.

To recalibrate after a schedule change, update `startDate` of the first behavior to a recent known correct date and adjust durations accordingly.

---

## Running Locally (Desktop)

No Android SDK required.

```powershell
.\gradlew.bat :composeApp:run
```

This builds and launches the app as a desktop window using the JVM already installed on your machine.

---

## Building the Android APK

### Prerequisites

1. Download [Android SDK Command Line Tools](https://developer.android.com/studio#command-tools)
2. Extract and place at:
   ```
   C:\Users\<YourUser>\AppData\Local\Android\Sdk\cmdline-tools\latest\
   ```
3. Install required SDK components:
   ```powershell
   .\sdkmanager.bat "platform-tools" "platforms;android-35" "build-tools;34.0.0"
   ```
4. Set the SDK path in `local.properties` (create if it does not exist):
   ```properties
   sdk.dir=C\:\\Users\\<YourUser>\\AppData\\Local\\Android\\Sdk
   ```

### Build

```powershell
.\gradlew.bat :composeApp:assembleDebug
```

### APK location

```
composeApp/build/outputs/apk/debug/composeApp-debug.apk
```

Install directly to a connected Android device (USB debugging enabled):

```powershell
adb install composeApp\build\outputs\apk\debug\composeApp-debug.apk
```

---

## License

Copyright (c) 2026 Eliéser Prichua

This software is provided for personal use only. Redistribution, modification, or commercial use is not permitted without explicit written permission from the author.
