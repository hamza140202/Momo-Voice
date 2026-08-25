package com.babymomo.voice.data.local

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface DictionaryDao {
    @Query("SELECT * FROM dictionary ORDER BY term ASC")
    fun getAll(): Flow<List<DictionaryEntryEntity>>

    @Query("SELECT * FROM dictionary WHERE isEnabled = 1")
    fun getEnabled(): Flow<List<DictionaryEntryEntity>>

    @Query("SELECT * FROM dictionary WHERE term LIKE '%' || :query || '%'")
    fun search(query: String): Flow<List<DictionaryEntryEntity>>

    @Insert
    suspend fun insert(entry: DictionaryEntryEntity): Long

    @Update
    suspend fun update(entry: DictionaryEntryEntity)

    @Query("DELETE FROM dictionary WHERE id = :id")
    suspend fun delete(id: Long)

    @Query("DELETE FROM dictionary")
    suspend fun deleteAll()
}