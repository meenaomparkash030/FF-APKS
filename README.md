# FIRE AIM X

Android Studio project using Java, XML layouts, AndroidX and Material Components.

## Build
- JDK 17
- Android SDK with platform 34 and Build Tools installed
- Run `./gradlew clean assembleDebug` (Windows: `gradlew.bat clean assembleDebug`).

The debug APK is generated at `app/build/outputs/apk/debug/app-debug.apk`.
The GitHub Actions workflow builds and uploads this APK as an artifact.

## Scope
The app provides device information, local sensitivity/HUD/crosshair configuration,
an on-device aim trainer, touch testing, and locally stored statistics. It does not
modify third-party game files or bypass anti-cheat systems.
