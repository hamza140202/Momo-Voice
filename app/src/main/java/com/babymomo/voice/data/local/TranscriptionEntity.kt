package com.babymomo.voice.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Stored transcription history entry.
 * Raw audio is NOT stored by default — only text metadata.
 */
@Entity(tableName = "transcriptions")
data class TranscriptionEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val createdAt: Long = System.currentTimeMillis(),
    val title: String = "",
    val rawText: String = "",
    val processedText: String = "",
    val mode: String = "",       // Instant, Smart, Ask Momo
    val language: String = "",
    val modelId: String = "",
    val sourceType: String = "",   // microphone, file
    val isFavorite: Boolean = false
)