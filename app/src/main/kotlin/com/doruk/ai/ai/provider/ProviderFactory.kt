package com.doruk.ai.ai.provider

import com.doruk.ai.domain.model.ChatMessage

class ProviderFactory {
    companion object {
        fun createProvider(
            type: AIProviderType,
            apiKey: String,
            context: android.content.Context
        ): AIProvider {
            return when (type) {
                is AIProviderType.Gemini -> GeminiProvider(context, apiKey)
                is AIProviderType.OpenAI -> LocalProvider() // TODO: Implement OpenAI
                is AIProviderType.Local -> LocalProvider()
            }
        }
    }
}
