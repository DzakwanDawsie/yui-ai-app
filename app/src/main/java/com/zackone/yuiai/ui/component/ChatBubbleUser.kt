package com.zackone.yuiai.ui.component

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.zackone.yuiai.R
import com.zackone.yuiai.domain.model.ChatMessageType
import com.zackone.yuiai.ui.theme.Black
import com.zackone.yuiai.ui.theme.White
import com.zackone.yuiai.ui.theme.WhiteAlpha10
import com.zackone.yuiai.ui.theme.WhiteAlpha50

@Composable
fun ChatBubbleUser(
    message: String,
    timestamp: String,
    type: String,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 4.dp),
        horizontalArrangement = Arrangement.End
    ) {
        Column(
            modifier = Modifier.widthIn(max = 280.dp),
            horizontalAlignment = Alignment.End
        ) {
            Surface(
                shape = RoundedCornerShape(24.dp),
                color = White,
                modifier = Modifier
                    .border(
                        width = 1.dp,
                        color = WhiteAlpha10,
                        shape = RoundedCornerShape(24.dp)
                    )
            ) {
                Column(
                    modifier = Modifier
                        .padding(horizontal = 20.dp, vertical = 16.dp)
                ) {
                    Text(
                        text = message,
                        color = Black,
                        fontSize = 15.sp,
                        lineHeight = 22.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = timestamp,
                color = WhiteAlpha50,
                fontSize = 12.sp,
                modifier = Modifier.padding(horizontal = 8.dp)
            )
        }
    }
}

@Preview
@Composable
fun ChatBubbleUserPreview() {
    val message = stringResource(R.string.lipsum)
    val timestamp = stringResource(R.string.time_sample)

    ChatBubbleUser(message, timestamp, ChatMessageType.TEXT)
}