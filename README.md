# Car rental handover (threshold tuner)

![Kotlin](https://img.shields.io/badge/Kotlin-1.9-7F52FF) ![license](https://img.shields.io/badge/license-MIT-green)

Helps you pick a match threshold for the drivers from your own photos instead of guessing. At handover the desk compares the person collecting the car with the booking photo.

> Still being filled in. The roadmap below is what I intend to do next.

## Features

- Pairwise comparison across a batch
- FAR and FRR for every threshold
- Equal-error and strict-FAR suggestions
- Maths is unit tested without a phone

## Quick start

- [ ] The SDK is not in this repo. Get it from FaceOnLive (https://github.com/FaceOnLive/Face-Recognition-SDK-Android) and put the aar in `app/libs/`.
- [ ] You need a licence key. The machine code comes from `FaceSdk.machineCode(context)`; put the key you get back in `local.properties` as `face.license`.
- [ ] Open the folder in Android Studio (Hedgehog or newer, JDK 17) and let Gradle sync.
- [ ] Use a physical device; liveness needs a real camera.
- [ ] Select a folder's worth of photos named `person_1.jpg`, `person_2.jpg`... and read the table.

## Configuration

| Setting | Value | What it does |
|---|---|---|
| `Policy.MATCH` | 0.82 | similarity needed to count as the same driver |
| `Policy.LIVENESS` | 0.55 | liveness score needed before a match is even tried |
| `Policy.COOLDOWN_SEC` | 12 | seconds before the same driver can trigger again |
| `Policy.MAX_FAILS` | 3 | failed tries before it hands over to a person |

Tune these on photos from your own devices before trusting them.

## Project layout

- `(unit test) TunerMathTest.kt`
- `App.kt`
- `FaceSdk.kt`
- `MainActivity.kt`
- `Policy.kt`
- `Tuner.kt`
- `TunerMath.kt`
- `Ui.kt`

## Roadmap

- [x] Pairwise comparison across a batch
- [ ] CSV export of the sweep
- [ ] Plot FAR/FRR curves
- [ ] Separate runs per lighting condition
- [ ] Pick the threshold for a target FAR automatically

## Related

Built on the on-device FaceOnLive SDK ([Android SDK](https://github.com/FaceOnLive/Face-Recognition-SDK-Android), [liveness SDK](https://github.com/FaceOnLive/Face-Liveness-Detection-SDK-Android)). Nothing is uploaded for the check itself.

Part of a bigger KYC flow? There is a server-side agent for the whole thing: [FaceOnLive/idv-agent](https://github.com/faceonlive/idv-agent).

## License

MIT. See `LICENSE`.
