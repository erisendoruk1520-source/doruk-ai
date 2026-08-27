package com.doruk.ai.domain.usecase

import com.doruk.ai.domain.model.UserMemory
import com.doruk.ai.domain.repository.MemoryRepository

class SaveUserMemoryUseCase(private val memoryRepository: MemoryRepository) {
    suspend operator fun invoke(key: String, value: String) {
        memoryRepository.saveMemory(key, value)
    }
}

class GetUserMemoriesUseCase(private val memoryRepository: MemoryRepository) {
    operator fun invoke() = memoryRepository.getAllMemories()
}
