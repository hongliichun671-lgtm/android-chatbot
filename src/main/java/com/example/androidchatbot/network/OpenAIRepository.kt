package com.example.androidchatbot.network

import com.example.androidchatbot.model.OpenAIChatResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.Headers
import retrofit2.http.POST

interface OpenAIRepository {
    @Headers(
        "Content-Type: application/json",
        "Authorization: Bearer YOUR_OPENAI_API_KEY"
    )
    @POST("chat/completions")
    suspend fun createChatCompletion(
        @Body body: CreateChatBody
    ): Response<OpenAIChatResponse>

    data class CreateChatBody(
        val model: String = "gpt-3.5-turbo",
        val messages: List<ChatMessage>
    )

    data class ChatMessage(
        @SerializedName("role") val role: String,
        @SerializedName("content") val content: String
    )
}

@Serializable
data class OpenAIChatResponse(
    @SerializedName("choices") val choices: List<Choice>
)

@Serializable
data class Choice(
    @SerializedName("message") val message: MessageContent
)

@Serializable
data class MessageContent(
    @SerializedName("content") val content: String
)