package com.example.androidchatbot.repository

import com.example.androidchatbot.network.OpenAIRepository
import com.example.androidchatbot.model.ChatMessage
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableFlow
import kotlinx.coroutines.flow.asFlow
import kotlinx.coroutines.flow.emit
import retrofit2.Response
import java.io.IOException

class ChatRepository(
    private val openAIRepo: OpenAIRepository
) {
    /**
     * Send a prompt to OpenAI and return the AI response as a flow.
     */
    suspend fun sendMessage(message: String): Flow<String> = flow {
        try {
            val response = openAIRepo.createChatCompletion(
                OpenAIRepository.CreateChatBody(
                    messages = listOf(ChatMessage("user", message))
                )
            )
            if (response.isSuccessful && response.body() != null) {
                val aiResponse = response.body()
                    .choices
                    .firstOrNull()
                    ?.message
                    ?.content
                if (aiResponse != null) {
                    emit(aiResponse)
                }
            }
        } catch (e: IOException) {
            emit("Error: Network issue - ${e.message}")
        } catch (e: Exception) {
            emit("Error: ${e.message}")
        }
    }
}