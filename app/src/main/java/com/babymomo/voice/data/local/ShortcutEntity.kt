package com.babymomo.voice.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Spoken phrase shortcut that expands to longer text.
 */
@Entity(tableName = "shortcuts")
data class ShortcutEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val phrase: String = "",
    val expansion: String = "",
    val isEnabled: Boolean = true,
    val createdAt: Long = System.currentTimeMillis()
)