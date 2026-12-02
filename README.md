# AI Caller

An Android app that puts Fo (the AI executive assistant from [wajo.ai](https://wajo.ai)) one tap away: call Fo or text Fo straight from your phone, with your request typed once and sent from your own number.

## What it does

- **Call Fo** - opens your phone dialer with Fo's number filled in, so the AI call goes out from your own line.
- **Text Fo** - opens your messaging app with your message ready to send to Fo.
- **Set Fo number** - paste the Fo number from your Wajo profile once; the app remembers it. Texts reach Fo only when your phone number is on your Wajo profile.

## Build it

Two ways to get the .apk:

1. **GitHub Actions (no local setup):** every push to `main` runs the Build APK workflow, which uploads `app-debug.apk` as an artifact on the workflow run page.
2. **Locally:** open the project in Android Studio and run `./gradlew assembleDebug` (Android Studio generates the wrapper on first open). The APK lands in `app/build/outputs/apk/debug/`.

## Project layout

```
app/src/main/java/com/tableboardstudios/aicaller/MainActivity.kt   # the whole app
app/src/main/res/                                                   # layout, strings, icon
app/src/main/AndroidManifest.xml
.github/workflows/build.yml                                         # builds the APK on push
```

## Credits

Built for Roblox Tableboard Studios. Powered by Fo on wajo.ai.
