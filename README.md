# Momo Voice

> Speak naturally. Momo writes it.

**Momo Voice** is a fast, private, offline-first speech-to-text app with optional local AI writing assistance. All processing happens on your device — no voice data leaves your phone.

## Features

- **Instant Mode** — Real-time speech-to-text via Whisper.cpp (maximum speed, minimum RAM)
- **Smart Mode** — AI-powered text cleanup: punctuation, capitalization, filler removal (~0.5B local LLM)
- **Ask Momo** — Local AI assistant for questions and transformations (~1.5B local LLM)
- **Privacy-first** — No cloud, no account, no data collection
- **Offline** — Core features work without internet
- **Personal Dictionary** — Custom term corrections (Babymomo, technical terms, names)
- **Shortcuts** — Spoken phrases that expand to full text
- **Audio File Import** — Transcribe local audio files
- **Clipboard Mode** — Auto-copy transcriptions for pasting anywhere
- **Android Sharesheet** — Share results to any app
- **History** — Search, favorite, and manage past transcriptions
- **Device-Adaptive** — Automatic model selection based on hardware capabilities

## Tech Stack

| Layer | Technology |
|-------|-----------|
| Language | Kotlin |
| UI | Jetpack Compose + Material 3 |
| DI | Hilt |
| Database | Room |
| Preferences | DataStore |
| Navigation | Navigation Compose |
| Background | WorkManager |
| Speech | Whisper.cpp (via JNI/NDK) |
| Local AI | llama.cpp / LiteRT / ExecuTorch (TBD by benchmark) |
| CI/CD | GitHub Actions |
| Release | GitHub Releases + Telegram |

## Architecture

```
Microphone
    ↓
AudioCaptureManager (PCM 16kHz)
    ↓
TranscriptionEngine (Whisper.cpp via JNI)
    ↓
IntentRouter
    ├── DICTATION → Text output
    ├── CLEAN → 0.5B LLM → Text output
    └── QUESTION → 1.5B LLM → Answer
    ↓
TextNormalizer + Dictionary + Shortcuts
    ↓
Output (Text Area / Clipboard / Share)
```

## Getting Started

### Prerequisites

- Android Studio Hedgehog or later
- Android SDK 34
- NDK 26.1.10909125
- Gradle 8.7
- Kotlin 2.1.0

### Build

```bash
# Clone
 git clone https://github.com/ansaribilal14/Momo-Voice.git
 cd Momo-Voice

# Build debug APK
 ./gradlew assembleDebug

# Run tests
 ./gradlew test
 ./gradlew connectedAndroidTest
```

### Release

```bash
# Build release (requires signing secrets)
./gradlew assembleRelease
```

Or trigger via GitHub Actions:
- **Debug Build**: Actions → Debug Build → Run workflow
- **Release**: Push a version tag (e.g., `v1.0.0`) or use Actions → Release → Run workflow

## Privacy

- All voice processing is on-device
- No mandatory account or cloud service
- No voice or transcript upload
- Microphone permission is requested only when recording
- Clipboard behavior is transparent and user-controlled
- Model downloads use HTTPS with SHA-256 verification

## License

This project is licensed under the MIT License. See [LICENSE](LICENSE) for details.

AI model licenses are documented in `docs/licenses/`.

---

**Babymomo** — Building private, fast, offline-first AI tools.