package com.babymomo.voice.transcription

import kotlinx.coroutines.flow.Flow

/**
 * Options for a transcription request.
 */
data class TranscriptionOptions(
    val language: String? = null,          // null = auto-detect
    val modelPath: String = "",
    val translate: Boolean = false,
    val noTimestamps: Boolean = false,
    val beamSize: Int = 5,
    val temperature: Float = 0.0f
)

/**
 * Result of a transcription.
 */
data class TranscriptionResult(
    val text: String,
    val language: String,
    val segments: List<TranscriptSegment> = emptyList(),
    val processingTimeMs: Long = 0
)

/**
 * A single transcript segment with timing.
 */
data class TranscriptSegment(
    val text: String,
    val startMs: Long,
    val endMs: Long,
    val isFinal: Boolean = false
)

/**
 * Streaming update during live transcription.
 */
sealed class TranscriptUpdate {
    data class Partial(val text: String) : TranscriptUpdate()
    data class SegmentFinal(val segment: TranscriptSegment) : TranscriptUpdate()
    data class Final(val result: TranscriptionResult) : TranscriptUpdate()
    data class Error(val message: String) : TranscriptUpdate()
}

/**
 * Audio input wrapper.
 */
sealed class AudioInput {
    data class File(val path: String) : AudioInput()
    data class Bytes(val data: ByteArray, val sampleRate: Int) : AudioInput()
}

/**
 * Abstract transcription engine backed by Whisper.cpp via JNI.
 *
 * Architecture: Kotlin -> JNI -> C++ -> Whisper.cpp -> Whisper model
 */
interface TranscriptionEngine {

    /**
     * Transcribe audio data.
     */
    suspend fun transcribe(
        audio: AudioInput,
        options: TranscriptionOptions
    ): TranscriptionResult

    /**
     * Stream transcription results for live audio.
     */
    fun transcribeStreaming(
        audioStream: Flow<ByteArray>,
        options: TranscriptionOptions
    ): Flow<TranscriptUpdate>

    /**
     * Cancel an in-progress transcription.
     */
    fun cancel()

    /**
     * Get information about the loaded model.
     */
    fun getModelInfo(): ModelInfo?
}

/**
 * Information about the currently loaded Whisper model.
 */
data class ModelInfo(
    val id: String,
    val name: String,
    val languages: List<String>,
    val sizeBytes: Long
)