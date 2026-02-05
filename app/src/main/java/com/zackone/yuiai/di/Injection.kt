package com.zackone.yuiai.di

import android.content.Context
import com.zackone.yuiai.data.source.remote.network.ApiConfig
import com.zackone.yuiai.data.ChatRepository
import com.zackone.yuiai.data.HistoryChatRepository
import com.zackone.yuiai.data.source.local.room.HistoryChatRoom

object Injection {
    fun provideChatRepository(): ChatRepository {
        val apiService = ApiConfig.getApiService()
        return ChatRepository.getInstance(apiService)
    }

    fun provideHistoryChatRepository(context: Context): HistoryChatRepository {
        val db = HistoryChatRoom.getDatabase(context)
        val historyChatDao = db.historyChatDao()
        return HistoryChatRepository.getInstance(historyChatDao)
    }
}