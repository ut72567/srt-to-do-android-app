# SRT Todo

A clean, lightweight Android Todo app built with Kotlin and Material Design 3, featuring an **About** section dedicated to the developer, **Shivansh Ranjan Tripathi**.

[![Build Debug APK](https://github.com/ut72567/srt-to-do-android-app/actions/workflows/android-apk.yml/badge.svg)](https://github.com/ut72567/srt-to-do-android-app/actions/workflows/android-apk.yml)

---

## Features

- **Create Tasks**: Add new todo items with a required title and optional multi-line notes via a Material 3 dialog.
- **Complete & Track Progress**: Tap any task card or checkbox to toggle completion with strike-through text styling and live active/completed counts.
- **Filter Tasks**: Quickly switch between **All**, **Active**, and **Completed** tasks using filter chips.
- **Manage List**: Delete individual tasks or clear all completed tasks from the top app bar menu.
- **Offline Persistence**: Automatically saves tasks locally using `SharedPreferences` and JSON serialization—no account or internet connection required.
- **Light & Dark Theme**: Adaptive Material 3 day/night theme support.
- **About Screen**: Dedicated in-app **About** screen displaying app information, version, and developer credits for **Shivansh Ranjan Tripathi**.

---

## Download & Install

Grab the latest APK directly from the [GitHub Releases](https://github.com/ut72567/srt-to-do-android-app/releases/latest) page:

1. Download `app-debug.apk` on your Android device (Android 7.0 / API 24 or higher).
2. Open the downloaded file and allow installation from your browser/file manager if prompted.
3. Launch **SRT Todo**.

---

## Tech Stack

- **Language**: Kotlin (`1.9.24`)
- **UI**: Material Components 3 (`com.google.android.material:material:1.12.0`), ViewBinding, `RecyclerView` with `ListAdapter` & `DiffUtil`
- **Storage**: Local `SharedPreferences` + `org.json`
- **Build System**: Gradle `8.7`, Android Gradle Plugin `8.5.2`
- **SDK Targets**: `minSdk 24`, `targetSdk 35`, `compileSdk 35`, Java `17`

---

## Project Structure

```text
app/src/
├── main/
│   ├── AndroidManifest.xml
│   ├── java/com/srt/todo/
│   │   ├── MainActivity.kt      # Task list, filters, add dialog, menu navigation
│   │   ├── AboutActivity.kt     # About screen with developer details
│   │   ├── TodoAdapter.kt       # RecyclerView ListAdapter with DiffUtil
│   │   ├── TodoItem.kt          # Todo data model
│   │   └── TodoStorage.kt       # SharedPreferences + JSON persistence
│   └── res/
│       ├── drawable/            # Vector icons and adaptive launcher foreground
│       ├── layout/              # Activity, item card, and add-task dialog layouts
│       ├── menu/                # Toolbar menu (About & Clear Completed)
│       ├── mipmap-anydpi*/      # Adaptive launcher icons
│       └── values*/             # Strings, colors, and day/night Material 3 themes
└── test/java/com/srt/todo/
    └── TodoItemTest.kt          # Unit tests for TodoItem
```

---

## Building from Source

### Local Gradle Build
Requires JDK 17, Android SDK 35, and Gradle 8.7:

```bash
gradle testDebugUnitTest assembleDebug --no-daemon
```

The generated debug APK will be located at:
`app/build/outputs/apk/debug/app-debug.apk`

### GitHub Actions CI
Every push or pull request to `main` / `master` runs `.github/workflows/android-apk.yml` to execute unit tests, assemble the debug APK, and upload the `srt-todo-debug-apk` workflow artifact.

---

## Developer

**Shivansh Ranjan Tripathi**  
GitHub: [@ut72567](https://github.com/ut72567)
