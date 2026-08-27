package com.doruk.ai.domain.usecase

import com.doruk.ai.domain.model.ChatMessage
import com.doruk.ai.domain.repository.ChatRepository

class SendMessageUseCase(private val chatRepository: ChatRepository) {
    suspend operator fun invoke(
        sessionId: Long,
        content: String,
        mediaUrls: List<String> = emptyList()
    ) {
        val message = ChatMessage(
            role = "user",
            content = content,
            mediaUrls = mediaUrls
        )
        chatRepository.addMessage(sessionId, message)
    }
}
