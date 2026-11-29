# QuickCalc for Android

A lightweight, native Android calculator rebuilt from the supplied Python/Tkinter calculator. It uses Kotlin and Android's built-in UI components; there are no third-party runtime libraries, network calls, or internet permission.

## Features

- Live result preview while typing
- Addition, subtraction, multiplication and division
- Parentheses, decimal numbers and percentage
- Square root (`√`), powers (`^`) and square (`x²`)
- Clear and backspace
- Dark gradient interface with large, touch-friendly keys
- Safe arithmetic expression parser (does not use `eval`)

## Build an APK

1. Install Android Studio (with Android SDK Platform 35 and JDK 17).
2. Open this `quickcalc` folder in Android Studio.
3. Allow Gradle sync to complete.
4. Select **Build → Build Bundle(s) / APK(s) → Build APK(s)**.
5. Android Studio will show the generated APK location, normally `app/build/outputs/apk/debug/app-debug.apk`.

You can also connect an Android phone with USB debugging enabled and press **Run** in Android Studio.

## App details

- App name: QuickCalc
- Application ID: `com.activex.quickcalc`
- Minimum Android version: Android 6.0 (API 23)
- Target SDK: 35
- Version: 1.0.0
