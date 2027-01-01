# SIMSIM AI

Independent Android application foundation for business messaging and automation.

## Modules
- `:app` — Android entry point and initial Compose dashboard
- `:core:common` — shared primitives (reserved for Phase 1 follow-up)
- `:core:model` — domain-level account and connection models
- `:feature:dashboard` — initial dashboard UI
- `:connection:api` — provider abstraction contract

## Open
Open this directory in Android Studio and sync Gradle. Use JDK 17 and install Android SDK Platform 35.

## Current status
Phase 1 scaffold only. No real WhatsApp connection or message sending is implemented. See `docs/ENGINEERING-DESIGN.md`.
