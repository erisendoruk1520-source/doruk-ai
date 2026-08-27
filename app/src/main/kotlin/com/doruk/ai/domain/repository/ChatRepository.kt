package com.doruk.ai.domain.repository

import com.doruk.ai.domain.model.ChatMessage
import com.doruk.ai.domain.model.ChatSession
import kotlinx.coroutines.flow.Flow

interface ChatRepository {
    suspend fun createSession(title: String): Long
    suspend fun updateSessionTitle(sessionId: Long, title: String)
    suspend fun deleteSession(sessionId: Long)
    fun getAllSessions(): Flow<List<ChatSession>>
    suspend fun getSessionById(sessionId: Long): ChatSession?
    
    suspend fun addMessage(sessionId: Long, message: ChatMessage)
    fun getMessagesForSession(sessionId: Long): Flow<List<ChatMessage>>
}
