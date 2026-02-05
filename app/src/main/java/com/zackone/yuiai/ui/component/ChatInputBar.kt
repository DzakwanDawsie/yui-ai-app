package com.zackone.yuiai.ui.component

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.zackone.yuiai.domain.model.ChatMessageType
import com.zackone.yuiai.ui.theme.White
import com.zackone.yuiai.ui.theme.WhiteAlpha20
import com.zackone.yuiai.ui.theme.WhiteAlpha30
import com.zackone.yuiai.ui.theme.WhiteAlpha50

@Composable
fun ChatInputBar(
    onSendMessage: (String, String) -> Unit,
    onAttachmentClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    var message by remember { mutableStateOf("") }

    Box(modifier = modifier
        .fillMaxWidth()
        .padding(bottom = 16.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(50))
            ) {
                Box(
                    modifier = Modifier
                        .matchParentSize()
                        .blur(36.dp)
                        .background(
                            Color.White.copy(alpha = 0.08f)
                        )
                )

                Box(
                    modifier = Modifier
                        .matchParentSize()
                        .border(
                            width = 1.dp,
                            color = WhiteAlpha20,
                            shape = RoundedCornerShape(50)
                        )
                )

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 12.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    IconButton(
                        onClick = onAttachmentClick,
                        modifier = Modifier
                            .size(36.dp)
                            .background(
                                color = WhiteAlpha30,
                                shape = CircleShape
                            )
                    ) {
                        Icon(
                            imageVector = Icons.Default.Add,
                            contentDescription = "Attachments",
                            tint = White,
                            modifier = Modifier
                                .size(20.dp)
                        )
                    }

                    BasicTextField(
                        value = message,
                        onValueChange = { message = it },
                        modifier = Modifier
                            .weight(1f)
                            .padding(horizontal = 8.dp),
                        textStyle = TextStyle(
                            color = White,
                            fontSize = 15.sp
                        ),
                        cursorBrush = SolidColor(White),
                        decorationBox = { innerTextField ->
                            Box {
                                if (message.isEmpty()) {
                                    Text(
                                        text = "Message AI...",
                                        color = WhiteAlpha50,
                                        fontSize = 15.sp
                                    )
                                }
                                innerTextField()
                            }
                        },
                        singleLine = false,
                        maxLines = 2
                    )

                    if (message.isNotBlank()) {
                        IconButton(
                            onClick = {
                                onSendMessage(message, ChatMessageType.TEXT)
                                message = ""
                            },
                            modifier = Modifier
                                .size(36.dp)
                                .background(
                                    color = WhiteAlpha30,
                                    shape = CircleShape
                                )
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.Send,
                                contentDescription = "Send Message",
                                tint = White,
                                modifier = Modifier
                                    .size(20.dp)
                            )
                        }
                    } else {
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier
                                .size(36.dp)
                                .background(
                                    color = WhiteAlpha20,
                                    shape = CircleShape
                                )
                                .clickable {

                                }
                        ) {
                            Icon(
                                imageVector = Icons.Default.Mic,
                                contentDescription = "Attachments",
                                tint = White,
                                modifier = Modifier
                                    .size(16.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}

@Preview
@Composable
fun ChatInputBarPreview() {
    ChatInputBar(
        onSendMessage = {_, _ -> },
        onAttachmentClick = {}
    )
}