package com.zackone.yuiai.domain.repository

import com.zackone.yuiai.data.source.remote.request.ChatRequest
import com.zackone.yuiai.data.source.remote.response.ChatResponse

interface IChatRepository {
    suspend fun chat(request: ChatRequest): ChatResponse
}