package com.zackone.yuiai.data

import com.zackone.yuiai.data.source.remote.network.ApiService
import com.zackone.yuiai.data.source.remote.request.ChatRequest
import com.zackone.yuiai.data.source.remote.response.ChatResponse
import com.zackone.yuiai.domain.repository.IChatRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class ChatRepository private constructor(private val apiService: ApiService): IChatRepository {
    override suspend fun chat(request: ChatRequest): ChatResponse {
        return withContext(Dispatchers.IO) {
            apiService.chat(request)
        }
    }

    companion object {
        @Volatile
        private var instance: ChatRepository? = null
        fun getInstance(
            apiService: ApiService,
        ): ChatRepository =
            instance ?: synchronized(this) {
                instance ?: ChatRepository(apiService)
            }.also { instance = it }
    }
}