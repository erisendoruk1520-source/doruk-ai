package com.doruk.ai.domain.repository

import com.doruk.ai.domain.model.UserMemory
import kotlinx.coroutines.flow.Flow

interface MemoryRepository {
    suspend fun saveMemory(key: String, value: String)
    suspend fun getMemory(key: String): UserMemory?
    fun getAllMemories(): Flow<List<UserMemory>>
    suspend fun deleteMemory(key: String)
    suspend fun deleteAllMemories()
}
