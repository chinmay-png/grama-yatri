# Firebase setup guide (Realtime DB + FCM)

## 1) Create Firebase project

1. In Firebase Console, create a project.
2. Add an Android app:
   - **Package name**: `com.gramayatri.app`

## 2) Add `google-services.json`

1. Download `google-services.json`.
2. Place it at `app/google-services.json`.

## 3) Enable Realtime Database

1. Firebase Console → Realtime Database → Create Database.
2. For development, start in test mode (lock it down later).

## 4) Enable FCM

1. Firebase Console → Cloud Messaging (enabled by default for most projects).
2. For sending test notifications:
   - Use Firebase Console “Send test message”
   - Or send via FCM HTTP v1 API (recommended for server side later)

## 5) Seed sample data

- Copy/paste `docs/sample-firebase-data.json` into the Realtime Database JSON editor, or write your own nodes with the same shape.

## 6) Verify offline persistence

Offline persistence is enabled in `GramaYatriApp`.

