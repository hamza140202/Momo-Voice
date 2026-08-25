package com.babymomo.voice.data.local

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface ShortcutDao {
    @Query("SELECT * FROM shortcuts ORDER BY phrase ASC")
    fun getAll(): Flow<List<ShortcutEntity>>

    @Query("SELECT * FROM shortcuts WHERE isEnabled = 1")
    fun getEnabled(): Flow<List<ShortcutEntity>>

    @Query("SELECT * FROM shortcuts WHERE phrase = :phrase LIMIT 1")
    suspend fun findByPhrase(phrase: String): ShortcutEntity?

    @Insert
    suspend fun insert(shortcut: ShortcutEntity): Long

    @Update
    suspend fun update(shortcut: ShortcutEntity)

    @Query("DELETE FROM shortcuts WHERE id = :id")
    suspend fun delete(id: Long)

    @Query("DELETE FROM shortcuts")
    suspend fun deleteAll()
}