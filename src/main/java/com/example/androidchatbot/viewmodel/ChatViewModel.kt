package com.example.androidchatbot.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.androidchatbot.repository.ChatRepository
import com.example.androidchatbot.model.ChatMessage
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject
import dagger.hilt.android.lifecycle.HiltViewModel

@HiltViewModel
class ChatViewModel @Inject constructor(
    private val chatRepository: ChatRepository
) : ViewModel() {

    private val _uiState = MutableFlow<String>("")
    val uiState: Flow<String> = _uiState.asStateFlow()

    /**
     * Send a user prompt to the AI and update the UI state.
     */
    suspend fun sendPrompt(text: String) {
        viewModelScope.launch {
            val responseFlow = chatRepository.sendMessage(text)
            responseFlow.collect { aiResponse ->
                _uiState.value = aiResponse
            }
        }
    }
}