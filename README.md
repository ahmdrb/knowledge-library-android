# Knowledge Library — Native Android App

A local-first Android knowledge workspace for building a personally curated, deeply connected reference universe. The app is being developed from the product specification created in the design conversation.

## Current foundation

- Multiple fully isolated workspaces, each with its own local library data.
- Workspace names are unique; the workspace switcher lives in the top app bar.
- The previous single-library data store is migrated into an initial **My Universe** workspace on first launch.
- A global View/Edit Mode switch: browsing and search remain available in View Mode; creation, import, bulk selection, marking, and reordering are restricted to Edit Mode.
- Existing nested outline browsing, AI prompt copy/paste import, search, bulk actions, and JSON backup are retained as the starting feature set.
- Data remains on-device; no account or cloud service is required.

## Build

The project uses Kotlin, Android Gradle Plugin, and Jetpack Compose. GitHub Actions builds a debug APK on pushes to `main` and `build/**` branches, and on manual workflow dispatch.

## Development direction

The agreed product direction is a minimalist, offline-only universal library. Each knowledge item will gradually gain the shared item structure (title, optional subtitle, rich content, branches, and custom fields), with cross-links, relationships, reference management, and the other approved tools added in separate tested increments.

This repository is the implementation. The feature list above distinguishes the current foundation from planned work; it does not claim that the full specification is already implemented.
