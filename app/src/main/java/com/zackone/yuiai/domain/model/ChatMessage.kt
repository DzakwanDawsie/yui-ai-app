package com.zackone.yuiai.domain.model

data class ChatMessage(
    val id: Int?,
    val message: String,
    val isUser: Boolean,
    val timestamp: String,
    val type: String = ChatMessageType.TEXT,
    val mediaUrl: String? = null,
)