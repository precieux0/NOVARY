package com.rork.novary.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.rork.novary.data.model.Conversation
import com.rork.novary.data.model.Message
import com.rork.novary.data.remote.SupabaseService
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed class MessagesState {
    data object Idle : MessagesState()
    data object Loading : MessagesState()
    data class ConversationsSuccess(val conversations: List<Conversation>) : MessagesState()
    data class MessagesSuccess(val messages: List<Message>) : MessagesState()
    data class Error(val message: String) : MessagesState()
}

class MessagesViewModel(private val service: SupabaseService = SupabaseService()) : ViewModel() {

    private val _messagesState = MutableStateFlow<MessagesState>(MessagesState.Idle)
    val messagesState: StateFlow<MessagesState> = _messagesState.asStateFlow()

    private val _conversations = MutableStateFlow<List<Conversation>>(emptyList())
    val conversations: StateFlow<List<Conversation>> = _conversations.asStateFlow()

    private val _messages = MutableStateFlow<List<Message>>(emptyList())
    val messages: StateFlow<List<Message>> = _messages.asStateFlow()

    fun loadConversations(token: String, userId: String) {
        viewModelScope.launch {
            _messagesState.value = MessagesState.Loading
            val result = service.getConversations(token, userId)
            result.fold(
                onSuccess = { conversations ->
                    _conversations.value = conversations
                    _messagesState.value = MessagesState.ConversationsSuccess(conversations)
                },
                onFailure = { error ->
                    _messagesState.value = MessagesState.Error(error.message ?: "Erreur")
                }
            )
        }
    }

    fun loadMessages(token: String, conversationId: String) {
        viewModelScope.launch {
            _messagesState.value = MessagesState.Loading
            val result = service.getMessages(token, conversationId)
            result.fold(
                onSuccess = { messages ->
                    _messages.value = messages.reversed()
                    _messagesState.value = MessagesState.MessagesSuccess(messages)
                },
                onFailure = { error ->
                    _messagesState.value = MessagesState.Error(error.message ?: "Erreur")
                }
            )
        }
    }

    fun sendMessage(token: String, message: Message) {
        viewModelScope.launch {
            service.sendMessage(token, message)
            loadMessages(token, message.conversationId)
        }
    }
}
