# Wallet login (Android, Kotlin)

A small Compose app that walks a user through pick, check and result, with the state held in one ViewModel.

## When to use this

- Signs a user into a mobile wallet with a live face check and asks for a second check on bigger transfers.
- You want everything on the phone, with no server round trip
- You are happy to read and change about a dozen small Kotlin files

## When not to

- You need to check ID documents as well. Use https://github.com/faceonlive/idv-agent instead.
- You need central matching across many sites. This keeps its data on one device.
- You need a security-certified product. This is example code.

## Setup

- **SDK:** The SDK is not in this repo. Get it from FaceOnLive (https://github.com/FaceOnLive/Face-Recognition-SDK-Android) and put the aar in `app/libs/`.
- **Licence:** Request a licence with your device's machine code (`FaceSdk.machineCode(context)`), then add `face.license=...` to `local.properties`.
- **Build:** Open the folder in Android Studio (Hedgehog or newer, JDK 17) and let Gradle sync.
- **Device:** Run it on a real arm64 phone. The emulator camera is not good enough for liveness.
- **Try it:** Pick a photo of someone already enrolled (enrol with the gallery project first, or add records another way).

## Under the hood

`CheckViewModel` exposes a `StateFlow<CheckState>` (Idle, Working, Passed, Failed). The Compose screen renders each state, and the engine call runs on `FaceEngine.worker`, posting back to the flow.

Uses the FaceOnLive Android SDK for detection, templates, liveness and the on-device gallery. SDK repo: https://github.com/FaceOnLive/Face-Recognition-SDK-Android
