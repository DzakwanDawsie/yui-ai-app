package com.zackone.yuiai.data.source.local.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "chat_histories")
data class HistoryChatEntity(
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "id")
    val id: Int? = null,

    @ColumnInfo(name = "message")
    val message: String,

    @ColumnInfo(name = "type")
    val type: String,

    @ColumnInfo(name = "isUser")
    val isUser: Boolean,

    @ColumnInfo(name = "mediaUrl")
    val mediaUrl: String,

    @ColumnInfo(name = "timestamp")
    val timestamp: String,
)