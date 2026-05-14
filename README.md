# Grama-Yatri (Mobility)

**Grama-Yatri** is a lightweight, community-powered rural bus tracking app for Karnataka villages.

## Tech

- Kotlin + XML (no Compose)
- MVVM + LiveData
- RecyclerView + Material Design
- Firebase Realtime Database (+ offline persistence)
- Firebase Cloud Messaging (FCM)
- Navigation Component + ViewBinding
- minSdk 24

## Project structure

Key packages (under `app/src/main/java/com/gramayatri/app/`):

- `ui/`: Activities + Fragments
- `viewmodel/`: ViewModels
- `repository/`: Firebase repositories
- `firebase/`: Database path helpers + FCM service
- `model/`: Data models
- `utils/`: ETA/time/prefs/theme helpers

## Run in Android Studio

1. Open the project folder in Android Studio.
2. Let Gradle sync.
3. Create a Firebase project and add an Android app with package name `com.gramayatri.app`.
4. Download `google-services.json` and place it at `app/google-services.json`.
5. Enable:
   - Realtime Database (start in test mode for local dev)
   - Cloud Messaging
6. Run the app on an emulator/device (API 24+).

## Firebase database structure (high level)

See `docs/firebase-structure.md` and `docs/sample-firebase-data.json`.

## Notes

- `gradlew` here is a lightweight placeholder. If you want the standard Gradle Wrapper, use Android Studio:
  - **File → New → New Project** (or) **Gradle → Generate Gradle Wrapper**

