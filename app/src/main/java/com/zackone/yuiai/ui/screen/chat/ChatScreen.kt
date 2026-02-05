package com.zackone.yuiai.ui.screen.chat

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.HorizontalDivider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.zackone.yuiai.R
import com.zackone.yuiai.domain.model.ChatMessage
import com.zackone.yuiai.domain.model.ChatMessageType
import com.zackone.yuiai.ui.component.ChatBubbleAssistant
import com.zackone.yuiai.ui.component.ChatBubbleUser
import com.zackone.yuiai.ui.component.ChatInput
import com.zackone.yuiai.util.DateUtil
import com.zackone.yuiai.util.ViewModelFactory
import com.zackone.yuiai.util.addFromExisting

@Composable
fun ChatScreen(
    viewModel: ChatViewModel = viewModel(
        factory = ViewModelFactory.getInstance(LocalContext.current)
    ),
) {
    val chatMessages by viewModel.chatMessages.collectAsState()
    val listState = rememberLazyListState()

    LaunchedEffect(chatMessages.size) {
        if (chatMessages.isNotEmpty()) {
            listState.animateScrollToItem(chatMessages.size - 1)
        }
    }

    ChatScreenBody {
        Column(
            modifier = Modifier.fillMaxSize()
        ) {
            LazyColumn(
                modifier = Modifier
                    .weight(1f),
                state = listState,
                contentPadding = PaddingValues(vertical = 16.dp)
            ) {
                items(chatMessages, key = { it.id!! }) { message ->
                    if (message.isUser) {
                        ChatBubbleUser(
                            message = message.message,
                            timestamp = DateUtil.timestampToTime(message.timestamp),
                            type = ChatMessageType.TEXT
                        )
                    } else {
                        ChatBubbleAssistant(
                            message = message.message,
                            timestamp = DateUtil.timestampToTime(message.timestamp)
                        )
                    }
                }
            }

            // Chat Input
            ChatInput(
                modifier = Modifier.navigationBarsPadding(),
                onSendMessage = { text, type ->
                    val newMessage = ChatMessage(
                        id = null,
                        message = text,
                        isUser = true,
                        timestamp = DateUtil.getCurrentTimestamp(),
                        type = type,
                    )

                    val newChatMessages = chatMessages.addFromExisting(newMessage)
                    viewModel.chat(newChatMessages)
                }
            )
        }
    }
}

@Composable
fun ChatScreenBody(
    content: @Composable () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFF1B1333),
                        Color(0xFF0E0E14),
                        Color(0xFF09090D)
                    )
                )
            )
            .imePadding()
    ) {
        // Purple Gradient (Top-Left)
        Box(
            modifier = Modifier
                .matchParentSize()
                .background(
                    Brush.radialGradient(
                        colors = listOf(
                            Color(0xFF7B5CFF).copy(alpha = 0.75f),
                            Color(0xFF7B5CFF).copy(alpha = 0.35f),
                            Color.Transparent
                        ),
                        center = androidx.compose.ui.geometry.Offset(
                            x = 0.15f,
                            y = 0.05f
                        ),
                        radius = 900f
                    )
                )
        )

        // Darkening Gradient Effect
        Box(
            modifier = Modifier
                .matchParentSize()
                .background(
                    Brush.radialGradient(
                        colors = listOf(
                            Color.Transparent,
                            Color.Black.copy(alpha = 0.55f)
                        ),
                        radius = 1200f
                    )
                )
        )

        Column(
            modifier = Modifier.fillMaxSize()
        ) {

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .statusBarsPadding(),
                horizontalArrangement = Arrangement.Center
            ){
                Image(
                    painter = painterResource(R.drawable.yui_icon_v2),
                    contentDescription = "Avatar",
                    modifier = Modifier.size(60.dp)
                )
            }

            HorizontalDivider(
                thickness = 0.15.dp,
                color = Color.LightGray
            )

            // Chat Bubbles
            Box (
                modifier = Modifier.weight(1f),
            ) {
                content()
            }
        }
    }
}

@Preview
@Composable
fun ChatScreenPreview() {
    val message = stringResource(R.string.lipsum)
    val timestamp = stringResource(R.string.time_sample)

    val chatMessages: List<ChatMessage> = listOf(
        ChatMessage(
            id = 1,
            type = ChatMessageType.TEXT,
            isUser = false,
            message = message,
            timestamp = timestamp
        ),
        ChatMessage(
            id = 2,
            type = ChatMessageType.TEXT,
            isUser = true,
            message = message,
            timestamp = timestamp
        )
    )

    ChatScreenBody {
        Column(
            modifier = Modifier.fillMaxSize()
        ) {
            LazyColumn(
                modifier = Modifier.weight(1f),
                contentPadding = PaddingValues(vertical = 16.dp)
            ) {
                items(chatMessages, key = { it.id!! }) { message ->
                    if (message.isUser) {
                        ChatBubbleUser(
                            message = message.message,
                            timestamp = DateUtil.timestampToTime(message.timestamp),
                            type = ChatMessageType.TEXT
                        )
                    } else {
                        ChatBubbleAssistant(
                            message = message.message,
                            timestamp = DateUtil.timestampToTime(message.timestamp)
                        )
                    }
                }
            }

            // Chat Input
            ChatInput(
                modifier = Modifier.navigationBarsPadding(),
                onSendMessage = { _, _ -> }
            )
        }
    }
}