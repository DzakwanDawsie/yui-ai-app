package com.zackone.yuiai.domain.repository

import com.zackone.yuiai.data.source.local.entity.HistoryChatEntity

interface IHistoryChatRepository {
    suspend fun getHistories(): List<HistoryChatEntity>

    suspend fun insert(historyChat: HistoryChatEntity)
}