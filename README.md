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

## Build an APK locally

1. Install Android Studio with Android SDK Platform 35 and JDK 17.
2. Open this `quickcalc` folder in Android Studio.
3. Allow Gradle sync to complete.
4. Select **Build → Build Bundle(s) / APK(s) → Build APK(s)**.
5. The debug APK is normally generated at `app/build/outputs/apk/debug/app-debug.apk`.

## Build APKs with GitHub Actions

The included workflow is `.github/workflows/android.yml`.

1. Create a GitHub repository and push the **contents** of this project folder to its `main` branch.
2. On GitHub, open the repository's **Actions** tab. The workflow runs automatically after a push to `main`.
3. Open the completed workflow run and download **QuickCalc-APK** under **Artifacts**. The artifact is a ZIP containing `app-debug.apk`.
4. You can also start a build manually from **Actions → Build and Release QuickCalc APK → Run workflow**.

### Publish an APK under GitHub Releases

Push a version tag beginning with `v` to trigger a build and create a GitHub Release with the APK attached. For example:

```bash
git tag v1.0.0
git push origin v1.0.0
```

When the tagged workflow succeeds, open the repository's **Releases** page to download `app-debug.apk` directly. This is a debug-signed APK intended for testing and personal installation. For a public production release, configure a private Android signing key with GitHub Actions secrets and build a signed release APK.

## App details

- App name: QuickCalc
- Application ID: `com.activex.quickcalc`
- Minimum Android version: Android 6.0 (API 23)
- Target SDK: 35
- Version: 1.0.0
