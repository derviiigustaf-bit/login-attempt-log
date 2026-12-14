# Audit trail for the login screen

Logs every decision for the users to an append-only file, with no images, and can purge by age.

## Decisions

**Everything runs on the device.** Signs a user into a mobile wallet with a live face check and asks for a second check on bigger transfers. A phone at the login screen should keep working when the network does not, and biometric images should not travel for a simple check.

**Liveness before the match.** A spoof should never get a similarity score to argue about.

**One thing per project.** `AuditLog` appends one JSON line per decision (time, person id, similarity, liveness, outcome) to the app's private storage, rotates the file by size, and offers `purgeOlderThan(days)`. Images are never written; the log stores numbers and ids only.

**Thresholds live in one file.** `Policy.kt`, because the right numbers depend on your cameras: 0.85 for matching and 0.65 for liveness are where I started.

**A login that fails twice in a row should fall back to the PIN. People will uninstall rather than fight a camera.**

## Setup

1. Download the Android SDK from the FaceOnLive repo (https://github.com/FaceOnLive/Face-Recognition-SDK-Android) and copy the aar files into `app/libs/`.
2. Request a licence with your device's machine code (`FaceSdk.machineCode(context)`), then add `face.license=...` to `local.properties`.
3. Android Studio Hedgehog or newer with JDK 17. Open the project and wait for the sync.
4. Deploy to a phone, not an emulator.
5. Identify a few photos, then watch the history fill. *Purge* removes old entries.

## Credit and related

The biometric part is the FaceOnLive on-device SDK (https://github.com/FaceOnLive/Face-Recognition-SDK-Android); this repo is the app around it.

For the server-side version of this whole flow, see https://github.com/faceonlive/idv-agent.
