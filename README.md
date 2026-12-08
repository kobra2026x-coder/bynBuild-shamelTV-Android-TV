# Shamel Project (Android starter)

A GitHub-ready Android Studio starter project with an Arabic RTL interface, navigation sections, and basic Android TV/remote focus support.

> This is a clean-room starter interface, not a verified full clone of Shamel.tv. The uploaded APK contains compiled application code and native libraries; its complete backend/content configuration was not available from the APK archive alone. Do not include proprietary APK assets, private APIs, credentials, or content unless you have permission.

## Build

1. Install Android Studio (current stable) and a JDK 17.
2. Open this repository folder in Android Studio.
3. Allow Gradle sync and install Android SDK Platform 35.
4. Run on an Android phone or Android TV emulator/device.
5. To generate APK: **Build → Build APK(s)**. Output typically appears under `app/build/outputs/apk/debug/`.

## GitHub

Create a new repository on GitHub, then from this folder run:

```bash
git init
git add .
git commit -m "Initial Android project"
git branch -M main
git remote add origin https://github.com/YOUR_USERNAME/YOUR_REPOSITORY.git
git push -u origin main
```

## Next development steps

- Connect a content source you own or are authorized to use.
- Implement catalog models and networking.
- Add a media playback module and error/loading states.
- Replace placeholder cards with actual catalog data.
- Test navigation with a TV remote and accessibility focus.
