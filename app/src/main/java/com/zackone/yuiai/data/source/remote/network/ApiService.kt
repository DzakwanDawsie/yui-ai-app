package com.zackone.yuiai.data.source.remote.network

import com.zackone.yuiai.data.source.remote.request.ChatRequest
import com.zackone.yuiai.data.source.remote.response.ChatResponse
import retrofit2.http.Body
import retrofit2.http.Headers
import retrofit2.http.POST

interface ApiService {
    @Headers("Content-Type: application/json")
    @POST("chat")
    suspend fun chat(
        @Body request: ChatRequest
    ): ChatResponse
}