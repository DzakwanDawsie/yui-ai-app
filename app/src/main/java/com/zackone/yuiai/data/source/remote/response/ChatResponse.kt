package com.zackone.yuiai.data.source.remote.response

import com.google.gson.annotations.SerializedName

data class ChatResponse(
    @field:SerializedName("success")
    val success: Boolean,

    @field:SerializedName("message")
    val message: String,

    @field:SerializedName("data")
    val data: ChatData
)

data class ChatData(
    @field:SerializedName("role")
    val role: String,

    @field:SerializedName("content")
    val content: String
)