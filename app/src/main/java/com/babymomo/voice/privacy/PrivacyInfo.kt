package com.babymomo.voice.privacy

/**
 * Privacy information for the app.
 * All claims here must match actual implementation.
 */
data class PrivacyInfo(
    val microphoneUse: String = "Momo Voice uses your microphone only when you tap the record button.",
    val transcriptionLocation: String = "All transcription happens on your device. No audio leaves your phone.",
    val aiProcessing: String = "AI processing uses local models running on your device. No data is sent to the cloud.",
    val modelDownloads: String = "Models are downloaded over HTTPS and verified with SHA-256 checksums.",
    val historyStorage: String = "Transcription history is stored locally on your device using an encrypted database.",
    val clipboardBehavior: String = "When enabled, Momo Voice copies your transcription to the Android clipboard so you can paste it into another application.",
    val dataCollection: String = "Momo Voice does not collect, transmit, or share any personal data.",
    val networkUse: String = "Internet is used only for downloading models. Core features work fully offline.",
    val permissions: List<String> = listOf(
        "RECORD_AUDIO - Required for voice capture",
        "INTERNET - Required for model downloads",
        "POST_NOTIFICATIONS - For download progress notifications",
        "FOREGROUND_SERVICE - To keep recording active"
    )
)