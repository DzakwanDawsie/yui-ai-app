package com.zackone.yuiai.data

import com.zackone.yuiai.data.source.local.entity.HistoryChatEntity
import com.zackone.yuiai.data.source.local.room.HistoryChatDao
import com.zackone.yuiai.domain.repository.IHistoryChatRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class HistoryChatRepository private constructor(
    private val historyChatDao: HistoryChatDao
): IHistoryChatRepository {
    override suspend fun getHistories(): List<HistoryChatEntity> {
        return withContext(Dispatchers.IO) {
            historyChatDao.getHistories()
        }
    }

    override suspend fun insert(historyChat: HistoryChatEntity) {
        withContext(Dispatchers.IO) {
            historyChatDao.insert(historyChat)
        }
    }

    companion object {
        @Volatile
        private var instance: HistoryChatRepository? = null
        fun getInstance(
            historyChatDao: HistoryChatDao
        ): HistoryChatRepository =
            instance ?: synchronized(this) {
                instance ?: HistoryChatRepository(historyChatDao)
            }.also { instance = it }
    }
}