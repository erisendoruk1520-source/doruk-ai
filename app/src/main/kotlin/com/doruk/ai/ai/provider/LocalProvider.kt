package com.doruk.ai.ai.provider

import com.doruk.ai.domain.model.ChatMessage
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class LocalProvider : AIProvider {
    override suspend fun generateResponse(
        messages: List<ChatMessage>,
        systemPrompt: String
    ): String = withContext(Dispatchers.Default) {
        return@withContext "Bu cihaz offline modda çalışıyor. Yerel modeller henüz mevcut değil."
    }

    override suspend fun analyzeImage(
        imageUrl: String,
        query: String
    ): String = withContext(Dispatchers.Default) {
        return@withContext "Offline modda görsel analiz desteklenmiyor."
    }

    override suspend fun generateTitle(firstMessage: String): String = withContext(Dispatchers.Default) {
        return@withContext firstMessage.take(30) + "..."
    }

    override fun isAvailable(): Boolean = true
}
