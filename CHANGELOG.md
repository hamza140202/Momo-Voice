# Changelog

All notable changes to Momo Voice will be documented in this file.

## [0.1.0-dev] - 2025-07-09

### Added
- Initial project structure (Kotlin + Jetpack Compose + Material 3)
- Navigation graph with all screens (Home, Recording, Result, History, Settings, Dictionary, Shortcuts, Model Manager, Diagnostics, Onboarding)
- Core interfaces: TranscriptionEngine, LocalLanguageModel, AudioCaptureManager
- Model management system (ModelManager, ModelState, ModelManifest)
- Room database schema (Transcriptions, Dictionary, Shortcuts)
- Clipboard output manager interface
- Intent router and device performance router
- JNI bridge stubs for Whisper.cpp native integration
- CMakeLists.txt for native build
- Privacy info data class
- GitHub Actions CI, Debug, and Release workflows
- Telegram release notification automation
- Material 3 theming with Babymomo brand colors

### TODO (next milestones)
- Implement AudioCaptureManager
- Integrate Whisper.cpp native library
- Implement TranscriptionEngine with JNI
- Implement LocalLanguageModel with llama.cpp/LiteRT
- Implement ModelManager with download/verify/install
- Build ViewModels for all screens
- Implement Smart Mode prompting
- Implement Ask Momo mode
- Implement text normalization pipeline
- Implement dictionary replacement engine
- Implement shortcut expansion engine
- Implement clipboard manager
- Build and test on physical devices
- Benchmark models across device tiers