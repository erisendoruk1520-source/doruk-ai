package com.doruk.ai.ai.memory

import com.doruk.ai.domain.model.UserMemory
import com.doruk.ai.domain.repository.MemoryRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class MemoryManager(private val memoryRepository: MemoryRepository) {
    private val _memories = MutableStateFlow<List<UserMemory>>(emptyList())
    val memories: StateFlow<List<UserMemory>> = _memories

    suspend fun loadMemories() {
        memoryRepository.getAllMemories().collect { memories ->
            _memories.value = memories
        }
    }

    suspend fun saveMemory(key: String, value: String) {
        memoryRepository.saveMemory(key, value)
        loadMemories()
    }

    suspend fun deleteMemory(key: String) {
        memoryRepository.deleteMemory(key)
        loadMemories()
    }

    fun buildMemoryContext(): String {
        return _memories.value.joinToString("\n") { memory ->
            "${memory.key}: ${memory.value}"
        }
    }
}
