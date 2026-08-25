package com.babymomo.voice.ai

/**
 * Detected intent from a transcription.
 * Normal dictation bypasses the LLM — this is a core performance optimization.
 */
enum class TranscriptionIntent {
    DICTATION,
    CLEAN,
    REWRITE,
    SUMMARIZE,
    QUESTION,
    SHORTCUT
}

/**
 * Routes transcription to the appropriate processing path.
 */
interface IntentRouter {
    /**
     * Detect the intent of the transcribed text.
     */
    fun detectIntent(text: String, activeMode: String): TranscriptionIntent
}
