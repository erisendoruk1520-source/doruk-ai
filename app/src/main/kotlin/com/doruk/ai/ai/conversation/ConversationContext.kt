package com.doruk.ai.ai.conversation

import com.doruk.ai.domain.model.ChatMessage
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class ConversationContext {
    private val _messages = MutableStateFlow<List<ChatMessage>>(emptyList())
    val messages: StateFlow<List<ChatMessage>> = _messages

    private val _systemPrompt = MutableStateFlow(
        """Sen Doruk adlı bir AI asistanısın. 
        Yardımsever, doğal, hafif komik, ve anlayışlısın.
        Kullanıcıyla doğal bir sohbet halinde et.
        Cevaplarını kısa ve öz tut, ama gerekirse detaylı ol."""
    )
    val systemPrompt: StateFlow<String> = _systemPrompt

    fun addMessage(message: ChatMessage) {
        _messages.value = _messages.value + message
    }

    fun updateSystemPrompt(prompt: String) {
        _systemPrompt.value = prompt
    }

    fun clear() {
        _messages.value = emptyList()
    }

    fun getContextWindow(windowSize: Int = 10): List<ChatMessage> {
        return _messages.value.takeLast(windowSize)
    }
}
