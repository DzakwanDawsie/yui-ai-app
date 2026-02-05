package com.zackone.yuiai.ui.screen.chat

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.zackone.yuiai.domain.model.ChatMessage
import com.zackone.yuiai.data.source.remote.request.ChatRequest
import com.zackone.yuiai.data.ChatRepository
import com.zackone.yuiai.data.HistoryChatRepository
import com.zackone.yuiai.data.source.local.entity.HistoryChatEntity
import com.zackone.yuiai.domain.model.ChatMessageType
import com.zackone.yuiai.util.DateUtil
import com.zackone.yuiai.util.toChatRequests
import com.zackone.yuiai.util.toDomain
import com.zackone.yuiai.util.toEntity
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class ChatViewModel(
    private val chatRepository: ChatRepository,
    private val historyChatRepository: HistoryChatRepository,
): ViewModel() {
    private val _chatMessages = MutableStateFlow<List<ChatMessage>>(listOf())
    val chatMessages: StateFlow<List<ChatMessage>> = _chatMessages

    private val _loading = MutableLiveData(false)
    val loading: LiveData<Boolean> = _loading

    private val _error = MutableLiveData<String>()
    val error: LiveData<String> = _error

    init {
        getChatHistories()
    }

    fun chat(chatMessages: List<ChatMessage>) {
        _loading.value = true
        _error.value = ""

        viewModelScope.launch {
            try {
                val userMessage = chatMessages.last()
                insertHistory(userMessage.toEntity())

                refreshChatMessages()

                val request = ChatRequest(
                    messages = chatMessages.toChatRequests()
                )
                val response = chatRepository.chat(request)

                when {
                    !response.success -> {
                        _error.value = response.message
                    }
                    else -> {
                        val assistantMessage = HistoryChatEntity(
                            id = null,
                            message = response.data.content,
                            type = ChatMessageType.TEXT,
                            mediaUrl = "",
                            isUser = false,
                            timestamp = DateUtil.getCurrentTimestamp()
                        )
                        insertHistory(assistantMessage)

                        refreshChatMessages()
                    }
                }
            } catch (t: Throwable) {
                _error.value = t.message.toString()
            } finally {
                _loading.value = false
            }
        }
    }

    private fun getChatHistories() {
        viewModelScope.launch {
            refreshChatMessages()
        }
    }

    private suspend fun refreshChatMessages() {
        val histories = historyChatRepository.getHistories()
            .sortedBy { it.id }
            .toDomain()
        _chatMessages.value = histories
    }

    private suspend fun insertHistory(historyChat: HistoryChatEntity) {
        historyChatRepository.insert(historyChat)
    }
}