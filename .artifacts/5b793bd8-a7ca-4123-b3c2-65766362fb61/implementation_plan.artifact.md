# Smart Geo-Tagged Landmarks - Implementation Plan

An Android application built with Kotlin, XML Layouts, MVVM Architecture, Room, Retrofit, WorkManager, and OSMDroid based on the CSE 489 Lab Exam specification.

## User Review Required

- **UI Framework**: Pure XML layouts, Material Design 3 components, and Bottom Navigation with 4 tabs (Map, Landmarks, Activity, Add/View). No Jetpack Compose.
- **Map Provider**: OpenStreetMap via OSMDroid centered on Bangladesh with score-based marker coloring (Red: Low, Orange: Medium, Green: High).
- **Asynchronous Visit Processing**: WorkManager-based polling for `get_job_status` and offline queue synchronization.

## Proposed Changes

### Project Setup & Configuration
- `build.gradle.kts` (Project & App level): Configure SDK 26+, Kotlin, Retrofit, Room, WorkManager, OSMDroid, Glide, Material components, Coroutines.
- `app/src/main/AndroidManifest.xml`: Configure Internet, Access Fine/Coarse Location permissions, and application settings.

### Data & Network Layer (`com.example.smartlandmarks.data`)
- `data/model/Landmark.kt`, `VisitRecord.kt`, `JobStatusResponse.kt`, etc.
- `data/api/ApiService.kt`: Retrofit interface defining all 6 API endpoints with query parameter `key=22301041`.
- `data/api/RetrofitClient.kt`: Singleton Retrofit instance provider.
- `data/local/AppDatabase.kt`: Room database configuration.
- `data/local/dao/`: LandmarkDao, VisitRecordDao, PendingQueueDao.
- `data/local/entity/`: LandmarkEntity, VisitRecordEntity, PendingQueueEntity.
- `data/repository/LandmarkRepository.kt`: Coordinates local Room cache and remote Retrofit API operations with offline fallback.

### Location & Background Processing (`com.example.smartlandmarks.location`, `worker`)
- `location/LocationHelper.kt`: Handles location permissions and GPS coordinate fetching.
- `worker/VisitWorker.kt`: WorkManager worker to submit visit requests, poll job status until `done`/`failed`, retrieve distance, and update Room database.
- `worker/SyncWorker.kt`: WorkManager worker to sync offline pending queue when network connectivity returns.

### UI & Presentation Layer (`com.example.smartlandmarks.ui`)
- `MainActivity.kt`: Host Activity managing BottomNavigationView and NavHostFragment / Fragment transactions for the 4 tabs.
- `ui/map/MapFragment.kt`: OSMDroid map screen displaying markers, custom info windows/bottom sheets, current location, and visit triggers.
- `ui/landmarks/`:
  - `LandmarksFragment.kt`: RecyclerView card list with search, sort, filter by score, and pull-to-refresh.
  - `LandmarkDetailActivity.kt` / Fragment: Detailed view of a landmark with visit button and management actions.
- `ui/activity/ActivityFragment.kt`: Visit history screen displaying past visits, calculated distances, and pending/completed/failed status.
- `ui/add/AddLandmarkFragment.kt`: Form to add new landmarks with GPS auto-fill, image picker (2MB limit, JPEG/PNG/WebP), and multipart upload. Management/restore UI included.

## Verification Plan

### Automated Tests
- Gradle build verification and compilation check.

### Manual Verification
- Verify Bottom Navigation switching between Map, Landmarks, Activity, and Add/View.
- Verify OSMDroid map loading, marker rendering, and tap interactions.
- Verify landmark search, sorting, and filtering.
- Verify GPS location retrieval and multipart landmark creation.
- Verify visit flow: clicking Visit Now -> sending request -> WorkManager background polling -> updating Room and Activity tab.
- Verify offline caching and sync behavior.
