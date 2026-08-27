package com.doruk.ai.ai.provider

import android.content.Context
import com.google.ai.client.generativeai.GenerativeModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import com.doruk.ai.domain.model.ChatMessage

class GeminiProvider(context: Context, private val apiKey: String) : AIProvider {
    private val generativeModel = GenerativeModel(
        modelName = "gemini-pro",
        apiKey = apiKey
    )

    override suspend fun generateResponse(
        messages: List<ChatMessage>,
        systemPrompt: String
    ): String = withContext(Dispatchers.Default) {
        return@withContext try {
            val conversationHistory = messages
                .filter { it.role == "user" || it.role == "assistant" }
                .map { msg ->
                    if (msg.role == "user") {
                        com.google.ai.client.generativeai.type.content {
                            text(msg.content)
                        }
                    } else {
                        com.google.ai.client.generativeai.type.content {
                            text(msg.content)
                        }
                    }
                }

            val lastUserMessage = messages.lastOrNull { it.role == "user" }?.content ?: ""
            val response = generativeModel.generateContent(lastUserMessage)
            response.text ?: "Cevap oluşturulamadı."
        } catch (e: Exception) {
            "Hata oluştu: ${e.message}"
        }
    }

    override suspend fun analyzeImage(
        imageUrl: String,
        query: String
    ): String = withContext(Dispatchers.Default) {
        return@withContext try {
            val imageData = com.google.ai.client.generativeai.type.Content.Builder().apply {
                text(query)
            }.build()
            
            val response = generativeModel.generateContent(imageData)
            response.text ?: "Görsel analiz edilemedi."
        } catch (e: Exception) {
            "Görsel analiz hatası: ${e.message}"
        }
    }

    override suspend fun generateTitle(firstMessage: String): String = withContext(Dispatchers.Default) {
        return@withContext try {
            val prompt = "Bu mesajı temel alarak 5 kelimeden kısa bir başlık öner: $firstMessage"
            val response = generativeModel.generateContent(prompt)
            response.text?.take(50) ?: "Yeni Sohbet"
        } catch (e: Exception) {
            "Yeni Sohbet"
        }
    }

    override fun isAvailable(): Boolean = apiKey.isNotEmpty()
}
