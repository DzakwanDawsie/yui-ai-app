package com.zackone.yuiai.util

import com.zackone.yuiai.data.source.local.entity.HistoryChatEntity
import com.zackone.yuiai.domain.model.ChatMessage
import com.zackone.yuiai.domain.model.ChatMessageType
import com.zackone.yuiai.data.source.remote.request.ChatMessage as ChatMessageRequest

fun List<ChatMessage>.toChatRequests(): List<ChatMessageRequest> {
    return this.mapNotNull { chat ->

        val role = if (chat.isUser) "user" else "assistant"

        val content = when (chat.type) {
            ChatMessageType.TEXT -> chat.message

            ChatMessageType.IMAGE -> {
                chat.mediaUrl?.let { "User sent an image: $it" }
                    ?: chat.message
            }

            ChatMessageType.VIDEO -> {
                chat.mediaUrl?.let { "User sent a video: $it" }
                    ?: chat.message
            }

            ChatMessageType.VOICE -> {
                chat.message.ifBlank {
                    chat.mediaUrl?.let { "User sent a voice message: $it" } ?: ""
                }
            }

            else -> {
                chat.message.ifBlank {
                    chat.mediaUrl?.let { "User sent a voice message: $it" } ?: ""
                }
            }
        }

        if (content.isBlank()) return@mapNotNull null

        ChatMessageRequest(
            role = role,
            content = content
        )
    }
}

fun List<HistoryChatEntity>.toDomain(): List<ChatMessage> {
    return this.map {
        ChatMessage(
            id = it.id!!,
            type = it.type,
            message = it.message,
            isUser = it.isUser,
            mediaUrl = it.mediaUrl,
            timestamp = it.timestamp
        )
    }
}

fun ChatMessage.toEntity(): HistoryChatEntity {
    return HistoryChatEntity(
        id = this.id,
        type = this.type,
        mediaUrl = this.mediaUrl.toString(),
        isUser = this.isUser,
        message = this.message,
        timestamp = this.timestamp
    )
}

fun List<ChatMessage>.addFromExisting(chatMessage: ChatMessage): List<ChatMessage> {
    var chatMessages = this.map { it }
    chatMessages = chatMessages + chatMessage

    return chatMessages
}