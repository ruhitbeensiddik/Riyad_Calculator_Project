# Simple Calculator (Android — Java & XML)

Android calculator application developed in **Java** and **XML** (AndroidX + Material Components) for **CSE 3607L: Mobile Application Lab** (Teesta University).

## Problem Statement

> *"Simple Calculator Application. Develop an Android application that takes two numbers and performs addition and subtraction. (a) Design a screen with two number input fields, Add and Subtract buttons, and a TextView to display the result. (b) Write the code to calculate and display the sum when the Add button is pressed. (c) Write the code to calculate and display the difference when the Subtract button is pressed. Show a message if an input field is empty."*

## Features

- **Package Name:** `com.ruhit.calculator`
- **SDK Support:** `minSdk 24` (Android 7.0 Nougat) — `targetSdk 34` (Android 14)
- **Clean Material UI:** `ScrollView` + `MaterialCardView` with two outlined `EditText` fields (`numberDecimal|numberSigned`), side-by-side `Add (+)` and `Subtract (-)` buttons, and one highlighted result `TextView`.
- **Decimals & Negatives:** Parses inputs safely as `double` and guards against invalid partial symbols (`-`, `.`) using `try-catch (NumberFormatException)`.
- **Clean Whole-Number Output:** Displays integer results without trailing `.0` (e.g., `25.5 + 14.5` displays `Result: 40`).
- **Empty-Field Validation:** Displays a `Toast` (`"Please enter both numbers"`) and skips calculation if either field is empty.

## Screenshots (Captured on Android Emulator API 30)

| Initial Screen | Addition (`25.5 + 14.5 = 40`) | Subtraction (`12.5 - 28 = -15.5`) | Empty-Field Toast |
| :---: | :---: | :---: | :---: |
| ![Initial Screen](screenshots/01_initial_screen.png) | ![Addition Result](screenshots/02_addition_result.png) | ![Subtraction Result](screenshots/03_subtraction_result.png) | ![Empty Field Toast](screenshots/04_empty_field_toast.png) |

## Project Structure

```text
Riyad_Calculator_Project/
├── .github/workflows/
│   ├── build-apk.yml                 # Builds debug APK, uploads artifact, publishes Release
│   └── capture-screenshots.yml       # Boots Android emulator in CI and captures ADB screencaps
├── app/
│   ├── build.gradle                  # Module config, minSdk 24, targetSdk 34, dependencies
│   └── src/
│       ├── main/
│       │   ├── AndroidManifest.xml
│       │   ├── java/com/ruhit/calculator/MainActivity.java
│       │   └── res/
│       │       ├── drawable/         # Input & result box shapes + launcher vectors
│       │       ├── layout/activity_main.xml
│       │       ├── mipmap-*/         # App launcher icons
│       │       └── values/           # colors.xml, strings.xml, themes.xml
│       └── test/java/com/ruhit/calculator/CalculatorFormatTest.java
├── docs/
│   ├── Calculator_Guide.pdf          # Beginner-friendly Bangla guide (Noto Sans Bengali)
│   ├── Calculator_Lab_Report.docx    # Formal CSE 3607L lab report
│   └── screenshots/                  # Copies of verified emulator screenshots
├── screenshots/                      # Real emulator screenshots
├── gradle/wrapper/                   # Gradle 8.7 wrapper
├── build.gradle
├── settings.gradle
├── gradle.properties
├── gradlew / gradlew.bat
└── README.md
```

## Build & Run Steps

### 1. Open and Run in Android Studio
1. Clone this repository:
   ```bash
   git clone https://github.com/ruhitbeensiddik/Riyad_Calculator_Project.git
   ```
2. Open **Android Studio** -> **Open** -> select the cloned `Riyad_Calculator_Project` directory.
3. Wait for **Gradle Sync** to download dependencies and generate `local.properties`.
4. Select an Android Emulator (API 24+) or connect a physical Android device with **USB Debugging** enabled.
5. Click **Run 'app'** (`Shift + F10`).

### 2. Build via Command Line (Gradle Wrapper)
```bash
# Run JVM unit tests
./gradlew testDebugUnitTest

# Build debug APK (output: app/build/outputs/apk/debug/app-debug.apk)
./gradlew assembleDebug
```

### 3. Build & Download APK via GitHub Actions (No Local Setup Required)
1. Go to the **Actions** tab on GitHub and open **Build Android APK** (triggers automatically on push to `main`, or click **Run workflow** manually).
2. Download the APK directly from:
   - **GitHub Releases (Direct APK):** [Latest Release APK](https://github.com/ruhitbeensiddik/Riyad_Calculator_Project/releases/latest/download/app-debug.apk)
   - **Workflow Artifact:** Open the completed **Build Android APK** run -> **Artifacts** -> **`Calculator-APK`**.
3. On an Android phone, open `app-debug.apk`, allow installation from unknown sources if prompted, and tap **Install**.

## Documentation

- **Bangla Student Guide:** [docs/Calculator_Guide.pdf](docs/Calculator_Guide.pdf)
- **Lab Report (Word):** [docs/Calculator_Lab_Report.docx](docs/Calculator_Lab_Report.docx)
