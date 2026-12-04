PROJECT OVERVIEW:
Smart Geo-Tagged Landmarks is a fully functional Android application built with Kotlin and pure XML layouts, following the CSE 489 Lab Exam v5 specification. It allows users to explore active landmarks on an OpenStreetMap interface, visit landmarks with GPS location tracking, view asynchronous job status updates via WorkManager, manage visit history locally with Room, and create new landmarks with multipart image uploads.

FEATURES IMPLEMENTED:
1. OpenStreetMap (OSMDroid) Integration:
   - Centered on Bangladesh.
   - Dynamic marker rendering with score-based coloring.
   - Interactive info windows and bottom sheets.
2. Landmarks Browsing & Filtering:
   - Card-based RecyclerView displaying images, titles, scores, and visit counts.
   - Real-time title search and score sorting (ascending/descending).
   - Pull-to-refresh and offline caching.
3. GPS & Asynchronous Visit Workflow:
   - GPS coordinate fetching.
   - POST visit request returning a job_id.
   - WorkManager background polling of job status until done/failed.
   - Distance calculation and local update.
4. Visit History & Offline Support:
   - Room database caching for landmarks and visit records.
   - Offline pending visit queue with automatic synchronization via WorkManager.
5. Landmark Management:
   - Form to add new landmarks with GPS auto-fill and 2MB image size limit (JPEG/PNG/WebP) via multipart/form-data.
   - Soft delete and restore controls.

API CONFIGURATION:
- Base URL: https://labs.anontech.info/cse489/exm3/api.php
- Student Key: 22301041

ARCHITECTURE:
- MVVM with Repository Pattern
- Retrofit & OkHttp for Networking
- Room Database for Local Storage
- WorkManager for Background Processing
- Pure XML Layouts and Material Design 3 Components
