package com.babymomo.voice.data.local

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
    entities = [
        TranscriptionEntity::class,
        DictionaryEntryEntity::class,
        ShortcutEntity::class
    ],
    version = 1,
    exportSchema = true
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun transcriptionDao(): TranscriptionDao
    abstract fun dictionaryDao(): DictionaryDao
    abstract fun shortcutDao(): ShortcutDao
}
