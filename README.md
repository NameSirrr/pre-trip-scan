# pre-trip-scan

![platform](https://img.shields.io/badge/platform-Android-3DDC84) ![language](https://img.shields.io/badge/Kotlin-1.9-7F52FF) ![minSdk](https://img.shields.io/badge/minSdk-24-blue) ![license](https://img.shields.io/badge/license-MIT-green)

## Contents

- [Overview](#overview)
- [Architecture](#architecture)
- [Policy reference](#policy-reference)
- [Build and run](#build-and-run)
- [See also](#see-also)

## Overview

Watches the live camera at the driver app and reports one decision per driver per cooldown window.

A CameraX `ImageAnalysis` analyzer throttles frames, converts each with `CameraFrameUtils.fromImageProxy`, and runs `FaceGallery.identify` on the engine worker with liveness on. A per-person cooldown stops one person triggering a stream of decisions.

## Architecture

```
  CameraX preview --> ImageAnalysis (throttled) --> FaceEngine.worker
                                                    |
                         FaceGallery.identify  <----+--> cooldown --> decision text
```

Files:

- `App.kt`
- `FaceSdk.kt`
- `GateController.kt`
- `MainActivity.kt`
- `Policy.kt`
- `Ui.kt`

## Policy reference

| Setting | Value | What it does |
|---|---|---|
| `Policy.MATCH` | 0.82 | similarity needed to count as the same driver |
| `Policy.LIVENESS` | 0.60 | liveness score needed before a match is even tried |
| `Policy.COOLDOWN_SEC` | 30 | seconds before the same driver can trigger again |
| `Policy.MAX_FAILS` | 3 | failed tries before it hands over to a person |

## Build and run

- **SDK:** `app/libs/` needs the FaceOnLive aar; it comes from https://github.com/FaceOnLive/Face-Recognition-SDK-Android.
- **Licence:** Request a licence with your device's machine code (`FaceSdk.machineCode(context)`), then add `face.license=...` to `local.properties`.
- **Build:** Android Studio Hedgehog or newer with JDK 17. Open the project and wait for the sync.
- **Device:** Use a physical device; liveness needs a real camera.
- **Try it:** Grant the camera permission and stand in front of the phone. The banner changes when someone is recognised.

## See also

- The biometric part is the FaceOnLive on-device SDK (https://github.com/FaceOnLive/Face-Recognition-SDK-Android); this repo is the app around it.
- For the server-side version of this whole flow, see https://github.com/faceonlive/idv-agent.
