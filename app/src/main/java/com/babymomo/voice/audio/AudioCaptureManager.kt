package com.babymomo.voice.audio

import android.content.Intent
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.StateFlow

/**
 * Audio capture state machine states.
 */
enum class AudioState {
    IDLE,
    REQUEST_PERMISSION,
    READY,
    LISTENING,
    PROCESSING,
    COMPLETE,
    PERMISSION_DENIED,
    MICROPHONE_UNAVAILABLE,
    AUDIO_ERROR,
    CANCELLED,
    OUT_OF_MEMORY
}

/**
 * Manages native Android audio capture.
 * Handles microphone permission, PCM audio at 16kHz, buffering, streaming chunks,
 * cancellation, silence handling, audio focus, lifecycle, and Bluetooth/headset.
 */
interface AudioCaptureManager {

    /** Current audio capture state */
    val state: StateFlow<AudioState>

    /** Stream of PCM audio chunks (16-bit, 16kHz mono) */
    val audioStream: Flow<ByteArray>

    /**
     * Request microphone permission and prepare audio capture.
     */
    suspend fun prepare()

    /**
     * Start listening / recording audio.
     */
    suspend fun startListening()

    /**
     * Stop listening and return the final audio data.
     */
    suspend fun stopListening(): ByteArray?

    /**
     * Cancel the current recording.
     */
    fun cancel()

    /**
     * Release all audio resources.
     */
    fun release()

    /**
     * Check if the device has a usable microphone.
     */
    fun isMicrophoneAvailable(): Boolean
}
