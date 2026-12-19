# Receptionist Ai (Android starter)

This repository contains the Android starter app source for Receptionist Ai. It is an MVP, not a production-ready phone answering service.

## Build
The GitHub Actions workflow builds a debug APK with Android SDK 35 and Java 17. Debug APKs are for testing and are not a Play Store release.

## Important limitations
- The app can request Android's call-screening role, but screening does not answer cellular calls or provide unrestricted call audio.
- Live AI call handling, a carrier/SIP number, speech services, outbound calling/SMS, and production signing are not configured.
- The included app is a starter UI and screening service scaffold. Do not rely on it to answer calls automatically.

See the Android source under `android/`.
