package com.babymomo.voice.model

import kotlinx.coroutines.flow.StateFlow

/**
 * States a model can be in.
 */
enum class ModelState {
    NOT_INSTALLED,
    DOWNLOADING,
    PAUSED,
    VERIFYING,
    INSTALLING,
    INSTALLED,
    CORRUPTED,
    FAILED,
    UPDATE_AVAILABLE
}

/**
 * Model manifest entry from the model catalog.
 */
data class ModelManifest(
    val id: String,
    val name: String,
    val version: String,
    val sizeBytes: Long,
    val sha256: String,
    val downloadUrl: String,
    val license: String,
    val minimumRamMb: Int,
    val languages: List<String>,
    val type: ModelType
)

enum class ModelType {
    WHISPER,
    FAST_LLM,
    ADVANCED_LLM
}

/**
 * Progress of a model download.
 */
data class DownloadProgress(
    val bytesDownloaded: Long,
    val totalBytes: Long,
    val percent: Float
)

/**
 * Manages model lifecycle: catalog, download, pause, resume, cancel,
 * retry, checksum verification, installation, deletion, storage/RAM validation.
 */
interface ModelManager {

    /** All known models and their states */
    val models: StateFlow<Map<String, ModelState>>

    /** Download progress for active downloads */
    val downloadProgress: StateFlow<Map<String, DownloadProgress>>

    /** Load the model catalog */
    suspend fun loadCatalog()

    /** Start downloading a model */
    suspend fun download(modelId: String)

    /** Pause a download */
    fun pause(modelId: String)

    /** Resume a paused download */
    suspend fun resume(modelId: String)

    /** Cancel a download */
    fun cancelDownload(modelId: String)

    /** Retry a failed download */
    suspend fun retry(modelId: String)

    /** Delete an installed model */
    fun delete(modelId: String)

    /** Get model manifest */
    fun getManifest(modelId: String): ModelManifest?

    /** Get installed model file path */
    fun getModelPath(modelId: String): String?

    /** Check if model is compatible with current device */
    fun isCompatible(modelId: String): Boolean

    /** Get available storage in bytes */
    fun getAvailableStorage(): Long
}