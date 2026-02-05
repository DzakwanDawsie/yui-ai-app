package com.zackone.yuiai.util

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.zackone.yuiai.data.ChatRepository
import com.zackone.yuiai.data.HistoryChatRepository
import com.zackone.yuiai.di.Injection
import com.zackone.yuiai.ui.screen.chat.ChatViewModel

class ViewModelFactory(
    private val chatRepository: ChatRepository,
    private val historyChatRepository: HistoryChatRepository
): ViewModelProvider.NewInstanceFactory() {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return when {
            modelClass.isAssignableFrom(ChatViewModel::class.java) -> {
                ChatViewModel(chatRepository, historyChatRepository) as T
            }

            else -> throw IllegalArgumentException("Unknown ViewModel class: " + modelClass.name)
        }
    }

    companion object {
        @Volatile
        var instance: ViewModelFactory? = null
        fun getInstance(context: Context): ViewModelFactory =
            instance ?: synchronized(this) {
                instance ?: ViewModelFactory(
                    Injection.provideChatRepository(),
                    Injection.provideHistoryChatRepository(context)
                )
            }.also { instance = it }
    }
}