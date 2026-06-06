# Essentials

Offline-first screenshot intelligence for Android.

Essentials watches for new Android screenshots, extracts text on-device, classifies the content locally, and turns the screenshot into an organized item in the right list. The v1 product is deliberately simple: no account system, no paid AI dependency, no web app, and no sync until the local capture loop works reliably.

## Product Loop

```text
User takes screenshot
    -> MediaStore detects new image
    -> Foreground service enqueues work
    -> ML Kit OCR reads text on-device
    -> Local classifier chooses a list
    -> Room stores item and capture
    -> User gets a notification
```

## Current Scaffold

This repo currently contains the first engineering scaffold:

- Native Android app in `app/`
- Kotlin + Jetpack Compose starter UI
- Hilt dependency injection
- Room database schema for lists, items, captures, reminders, and corrections
- Foreground screenshot detection service
- MediaStore `ContentObserver`
- WorkManager OCR worker
- Google ML Kit Text Recognition dependency
- Offline rule-based classifier
- Boot receiver to restart detection after reboot
- Optional FastAPI backend in `backend/` for future free-API fallback
- Architecture and work-plan docs in `docs/`

## Repository Structure

```text
.
|-- app/
|   `-- src/main/java/com/akshat/essentials/
|       |-- data/
|       |   |-- local/          Room entities, DAO, database
|       |   `-- repository/     Screenshot persistence pipeline
|       |-- domain/
|       |   `-- classifier/     Local rule-based classification
|       |-- service/            Foreground service, boot receiver
|       |-- worker/             OCR processing worker
|       `-- ui/                 Compose UI
|-- backend/
|   `-- app/                    Optional FastAPI classifier proxy
|-- docs/
|   |-- architecture.md
|   `-- work-plan.md
`-- README.md
```

## Tech Stack

### Android

- Kotlin
- Jetpack Compose
- Hilt
- Room
- WorkManager
- ML Kit Text Recognition
- MediaStore `ContentObserver`
- Foreground Service

### Optional Backend

- FastAPI
- Pydantic
- Uvicorn

The backend is not required for the default v1 path. Essentials should work offline by default. The backend exists only as a future place for optional free-API fallback when local confidence is low.

## Setup

### Android App

1. Open this folder in Android Studio.
2. Run Gradle sync.
3. If Android Studio asks to create or refresh the Gradle wrapper, allow it.
4. Run the `app` configuration on an Android device or emulator.

Recommended test device setup:

- Android 13 or newer for `READ_MEDIA_IMAGES`
- Notification permission enabled
- Battery optimization disabled for Essentials during development

### Backend

From the repo root:

```powershell
cd backend
python -m venv .venv
.\.venv\Scripts\Activate.ps1
pip install -r requirements.txt
uvicorn app.main:app --reload
```

Health check:

```text
GET http://127.0.0.1:8000/health
```

Classifier endpoint:

```text
POST http://127.0.0.1:8000/classify
```

Example body:

```json
{
  "ocr_text": "Netflix Vinland Saga Season 2"
}
```

## Local Classification

The default classifier is intentionally simple and explainable. It scores OCR text against category keywords:

- `watchlist`
- `shopping`
- `places`
- `reminders`
- `research`
- `inbox`

If confidence is below the threshold, the item goes to `inbox`. This gives us a fast, private baseline and lets user corrections improve the product later.

## Development Milestones

### Milestone 1: Real Local Loop

Goal:

```text
Screenshot -> OCR -> local classification -> Room item
```

Next tasks:

- Add runtime permission flow.
- Filter MediaStore events to real screenshots only.
- Add duplicate screenshot detection.
- Seed the six default lists into Room.
- Bind Home UI to Room data.

### Milestone 2: Notifications

Goal:

```text
Classified screenshot -> useful notification within 3 seconds
```

Next tasks:

- Create capture notification channel.
- Show list/category and title.
- Add `View` and `Skip` actions.
- Log capture-to-notification timing.

### Milestone 3: Inbox And Corrections

Goal:

```text
Low-confidence item -> Inbox -> one-tap correction
```

Next tasks:

- Build Inbox screen.
- Store corrections in Room.
- Add classifier debug output.
- Use corrections to tune local keyword weights.

### Milestone 4: Optional Free Fallback

Goal:

```text
Only low-confidence items call optional free API fallback
```

Next tasks:

- Add offline-only setting.
- Keep offline-only enabled by default.
- Add free API proxy only if needed.
- Always fallback to Inbox on timeout or failure.

## Important Constraints

- Do not put paid API keys in the Android app.
- Do not make cloud classification required for v1.
- Do not process screenshots on the UI thread.
- Do not store large image copies unless needed.
- Do not add sync, accounts, web app, or browser extension before the Android v1 loop works.

## Verification Status

Backend Python files have been syntax-checked with `py_compile`.

Android build has not yet been run in this environment because global Gradle is not installed. Use Android Studio Gradle sync first, then run:

```powershell
.\gradlew.bat assembleDebug
```

after the wrapper is available.

