# Keep Found - Project README

## Overview
**Keep Found** is a production-ready Native Android application designed to help users remember where they stored their physical items. It uses a clean, minimal, privacy-first interface built with **Kotlin** and **Jetpack Compose**. It works fully offline using **Room Database**.

## Features
- **Add Items**: Save item name, exact location, capture photo, and record voice note.
- **Voice Search**: Search for items naturally using voice (e.g., "Where are my keys?").
- **Memory Vault**: View all saved items in a secure list.
- **Privacy First**: 100% offline, no data leaves the device.
- **Settings**: Dark/Light mode, Data management.

## Tech Stack
- **Language**: Kotlin
- **UI Framework**: Jetpack Compose (Material 3)
- **Architecture**: MVVM (Model-View-ViewModel)
- **Dependency Injection**: Hilt
- **Database**: Room (SQLite)
- **Async**: Coroutines & Flow
- **Hardware Integration**: CameraX, MediaRecorder (Audio), Android Speech Recognizer.

## Installation & Setup

### Prerequisites
- Android Studio Iguana or newer.
- JDK 17.
- Android SDK API 34.

### Steps to Run
1.  **Clone/Copy Project**: Ensure the project structure matches `com.keepfound.app`.
2.  **Open in Android Studio**: Select `File > Open` and choose the root `KeepFound` folder.
3.  **Sync Gradle**: Wait for dependencies to download.
4.  **Run on Device**:
    - Connect an Android device (Android 7.0+ / API 24+).
    - Ensure USB Debugging is enabled.
    - Click **Run 'app'** (Shift + F10).

### Permissions
The app requests the following permissions at runtime:
- `CAMERA`: To capture item photos.
- `RECORD_AUDIO`: To record voice notes.
- `READ_MEDIA_IMAGES` / `READ_EXTERNAL_STORAGE`: To access gallery (optional flow).

## Build for Release

### 1. Generate Keystore
If you don't have a keystore:
- Go to `Build > Generate Signed Bundle / APK`.
- Select `Android App Bundle` or `APK`.
- Click `Create new...` under Key store path.
- Fill in required details and save the `.jks` file secure location.

### 2. Configure Signing
In `app/build.gradle.kts`, configure the `release` build type with your keystore details.
*(Currently set to use debug key for simplicity in this generated project)*.

### 3. Build Artifact
- Run: `./gradlew assembleRelease` (for APK)
- Run: `./gradlew bundleRelease` (for AAB - Play Store)

## Project Structure
```
com.keepfound.app
├── data
│   ├── local         # Room Entity, DAO, Database
│   └── repository    # Single source of truth
├── di                # Hilt Modules
├── navigation        # Navigation Graph & Routes
├── ui
│   ├── components    # Reusable Composable widgets
│   ├── screens       # Feature screens (Home, Add, Detail, etc.)
│   └── theme         # Type, Color, Theme definition
├── utils             # Audio Player/Recorder helpers
├── viewmodel         # State management
└── MainActivity.kt   # Entry point
```

## Troubleshooting
- **Gradle Sync Failures**: Ensure you are using a compatible JDK (JDK 17 recommended for AGP 8.x).
- **Camera Crash**: Verify Camera permissions are granted in App Info settings if using an Emulator.
- **Voice Search not working**: Ensure the device/emulator has Google App installed or a valid Speech Recognition service.

---
**Keep Found**
*We remember, so you don’t have to.*
