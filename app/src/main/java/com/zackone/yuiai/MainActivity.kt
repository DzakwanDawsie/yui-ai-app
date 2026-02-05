package com.zackone.yuiai

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.zackone.yuiai.ui.screen.chat.ChatScreen
import com.zackone.yuiai.ui.screen.chat.ChatScreenPreview
import com.zackone.yuiai.ui.theme.YuiAITheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            YuiAITheme {
                ChatScreen()
            }
        }
    }
}

@Preview
@Composable
fun MainActivityPreview() {
    YuiAITheme {
        ChatScreenPreview()
    }
}