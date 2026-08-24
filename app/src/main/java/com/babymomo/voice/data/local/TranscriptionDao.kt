package com.babymomo.voice.data.local

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface TranscriptionDao {
    @Query("SELECT * FROM transcriptions ORDER BY createdAt DESC")
    fun getAll(): Flow<List<TranscriptionEntity>>

    @Query("SELECT * FROM transcriptions WHERE id = :id")
    suspend fun getById(id: Long): TranscriptionEntity?

    @Query("SELECT * FROM transcriptions WHERE rawText LIKE '%' || :query || '%' OR processedText LIKE '%' || :query || '%'")
    fun search(query: String): Flow<List<TranscriptionEntity>>

    @Query("SELECT * FROM transcriptions WHERE isFavorite = 1 ORDER BY createdAt DESC")
    fun getFavorites(): Flow<List<TranscriptionEntity>>

    @Insert
    suspend fun insert(transcription: TranscriptionEntity): Long

    @Update
    suspend fun update(transcription: TranscriptionEntity)

    @Query("DELETE FROM transcriptions WHERE id = :id")
    suspend fun delete(id: Long)

    @Query("DELETE FROM transcriptions")
    suspend fun deleteAll()
}
