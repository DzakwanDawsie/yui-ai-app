package com.zackone.yuiai.ui.component

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AttachFile
import androidx.compose.material.icons.filled.Camera
import androidx.compose.material.icons.filled.Image
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.zackone.yuiai.domain.model.PickerAction
import com.zackone.yuiai.ui.theme.WhiteAlpha10

@Composable
fun AttachmentPicker(
    onPick: (PickerAction) -> Unit
) {
    Column(
        Modifier
            .fillMaxWidth()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        PickerItem(Icons.Default.Camera, "Camera") {
            onPick(PickerAction.CAMERA)
        }

        PickerItem(Icons.Default.Image, "Photos") {
            onPick(PickerAction.GALLERY)
        }

        PickerItem(Icons.Default.AttachFile, "Files") {
            onPick(PickerAction.FILE)
        }
    }
}

@Composable
fun PickerItem(
    icon: ImageVector, text: String,
    onClick: () -> Unit
) {
    Box(Modifier
        .fillMaxWidth()
        .clip(RoundedCornerShape(18.dp))
    ) {
        Box(
            modifier = Modifier
                .matchParentSize()
                .blur(36.dp)
                .background(Color.White.copy(alpha = 0.08f))
        )

        Box(
            modifier = Modifier
                .matchParentSize()
                .border(
                    width = 1.dp,
                    color = WhiteAlpha10,
                    shape = RoundedCornerShape(18.dp)
                )
        )

        Row(
            Modifier
                .fillMaxWidth()
                .clickable { onClick() }
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(icon, null, tint = Color.White)
            Spacer(Modifier.width(16.dp))
            Text(text, color = Color.White, fontSize = 16.sp)
        }
    }
}