package com.zackone.yuiai.data.source.remote.request

data class ChatRequest(
    val messages: List<ChatMessage>
)

data class ChatMessage(
    val role: String,
    val content: String
)
