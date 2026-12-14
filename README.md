# Visitors and faces: guided enrolment

A guided capture screen that coaches the visitor into a good enrolment photo before saving them.

Usable as a starting point; not hardened for production.

## Recipes

### 1. Run it

- **SDK:** Download the Android SDK from the FaceOnLive repo (https://github.com/FaceOnLive/Face-Recognition-SDK-Android) and copy the aar files into `app/libs/` (plus the capture module for the guided screen).
- **Licence:** Licence: ask FaceOnLive for a key for your machine code, then set `face.license=` in `local.properties`.
- **Build:** Open the folder in Android Studio (Hedgehog or newer, JDK 17) and let Gradle sync.
- **Device:** Use a physical device; liveness needs a real camera.
- **Try it:** Tap *Start enrolment*, follow the oval, then fill in the name and the resident visited on the review panel.

### 2. Change the threshold

Edit `Policy.kt`. The match limit is 0.80 and liveness is 0.50. Move them in small steps and re-test with the same photos each time.

### 3. Adapt it to your own visitor flow

Records which approved visitors came and went without anyone writing in a book. Change the strings and the decision callback; the engine calls stay the same. Residents' families are not technical. Make the screen large, slow and forgiving.

### 4. Hook it up to something

The decision comes back as plain Kotlin, so wiring it to a door, a server or another screen is a few lines. For a complete verification service with documents, see https://github.com/faceonlive/idv-agent.

## Credit

FaceOnLive provides the engine ([Android](https://github.com/FaceOnLive/Face-Recognition-SDK-Android), [liveness](https://github.com/FaceOnLive/Face-Liveness-Detection-SDK-Android)); this project is the use-case code on top of it.
