package com.doruk.ai.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.doruk.ai.data.local.entity.UserMemoryEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface UserMemoryDao {
    @Insert
    suspend fun insert(memory: UserMemoryEntity)

    @Update
    suspend fun update(memory: UserMemoryEntity)

    @Delete
    suspend fun delete(memory: UserMemoryEntity)

    @Query("SELECT * FROM user_memory ORDER BY updatedAt DESC")
    fun getAllMemories(): Flow<List<UserMemoryEntity>>

    @Query("SELECT * FROM user_memory WHERE key = :key")
    suspend fun getMemoryByKey(key: String): UserMemoryEntity?

    @Query("DELETE FROM user_memory")
    suspend fun deleteAllMemories()
}
