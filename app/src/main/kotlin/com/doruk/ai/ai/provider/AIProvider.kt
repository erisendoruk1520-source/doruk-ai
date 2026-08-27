package com.doruk.ai.ai.provider

import com.doruk.ai.domain.model.ChatMessage

interface AIProvider {
    suspend fun generateResponse(
        messages: List<ChatMessage>,
        systemPrompt: String = ""
    ): String
    
    suspend fun analyzeImage(
        imageUrl: String,
        query: String
    ): String
    
    suspend fun generateTitle(firstMessage: String): String
    
    fun isAvailable(): Boolean
}

sealed class AIProviderType {
    object Gemini : AIProviderType()
    object OpenAI : AIProviderType()
    object Local : AIProviderType()
}
