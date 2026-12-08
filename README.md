# Vibe

Vibe is an independent short-video app prototype with a TikTok-inspired interaction pattern and its own branding. It is not affiliated with TikTok and does not use TikTok's proprietary code.

## Current Android prototype

- Native Android app written in Java.
- Light lavender interface and custom Vibe launcher icon.
- For You / Vibe Feed switch.
- Local demo like counter saved with Android SharedPreferences.
- No Firebase and no cloud account required.

## Important limitations

This build is an offline UI prototype. Likes and settings are stored only on the current device. User registration, cross-device profiles, video upload/hosting, real feed ranking, comments, and messaging need a backend service; without one, those features cannot sync between users or devices.

## Repository languages

- Java — Android app.
- C# — Windows companion prototype.
- C++ — native utility library.
- Python — optional API prototype (not required to run the Android app).

## Build

Open the Android project in Android Studio or run `gradle -p android assembleDebug`. The debug APK is produced at `android/app/build/outputs/apk/debug/app-debug.apk`.
