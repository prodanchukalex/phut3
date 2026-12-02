# PHUT.AI

Native Android app (Kotlin, Jetpack Compose) for football, school and discipline coaching.

## Easiest way to run: build the APK on GitHub (no Android Studio)

1. Push this project to your GitHub repository (main branch).
2. Open the repo's **Actions** tab and wait for **Build APK** to finish (about 3-5 minutes).
   You can also start it yourself: Actions > Build APK > Run workflow.
3. Open the finished run and download **PHUT-AI-debug-apk** under Artifacts. Unzip it.
4. Send `app-debug.apk` to your phone and tap it. Allow "Install unknown apps" if asked.

## Run with Android Studio (optional)

Open the folder, let Gradle sync, press Run. Needs JDK 17 and Android SDK 35.

## What works now

- Dark and orange dashboard, five tabs
- Coach chat (scripted prototype replies, not a real AI)
- Screens for training, discipline limits and health (sample data)

## Not built yet

Real AI coach, app-usage tracking and limits, Huawei Browser blocking, Huawei Health data,
academics, prayer reminders, break mode, reports, data storage.
