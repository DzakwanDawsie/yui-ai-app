package com.zackone.yuiai.data.source.local.room

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.zackone.yuiai.data.source.local.entity.HistoryChatEntity

@Dao
interface HistoryChatDao {
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insert(historyChat: HistoryChatEntity)

    @Update
    suspend fun update(historyChat: HistoryChatEntity)

    @Delete
    suspend fun delete(historyChat: HistoryChatEntity)

    @Query("SELECT * FROM chat_histories ORDER BY timestamp DESC")
    suspend fun getHistories(): List<HistoryChatEntity>
}