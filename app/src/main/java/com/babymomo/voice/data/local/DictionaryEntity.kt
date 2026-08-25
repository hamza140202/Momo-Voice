package com.babymomo.voice.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Personal dictionary entry for correcting custom terms.
 */
@Entity(tableName = "dictionary")
data class DictionaryEntryEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val term: String = "",
    val spokenAs: String = "",
    val category: String = "",
    val isEnabled: Boolean = true,
    val createdAt: Long = System.currentTimeMillis()
)