package com.doruk.ai.domain.usecase

import com.doruk.ai.domain.repository.ChatRepository

class CreateChatSessionUseCase(private val chatRepository: ChatRepository) {
    suspend operator fun invoke(title: String): Long {
        return chatRepository.createSession(title)
    }
}
