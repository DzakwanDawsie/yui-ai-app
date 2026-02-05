package com.zackone.yuiai.ui.component

import android.provider.OpenableColumns
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.result.launch
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.zackone.yuiai.domain.model.Attachment
import com.zackone.yuiai.domain.model.PickerAction

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChatInput(
    onSendMessage: (String, String) -> Unit,
    modifier: Modifier = Modifier
) {
    var showSheet by remember { mutableStateOf(false) }
    var attachments by remember { mutableStateOf<List<Attachment>>(emptyList()) }

    val context = LocalContext.current

    val cameraLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.TakePicturePreview()
    ) { bitmap ->
        bitmap?.let {
            attachments = attachments + Attachment.Image(bitmap = it)
        }
    }

    val galleryLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.PickVisualMedia()
    ) { uri ->
        uri?.let {
            attachments = attachments + Attachment.Image(uri = it)
        }
    }

    val fileLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.OpenDocument()
    ) { uri ->
        uri?.let {
            val name = context.contentResolver.query(it, null, null, null, null)
                ?.use { c ->
                    val index = c.getColumnIndex(OpenableColumns.DISPLAY_NAME)
                    c.moveToFirst()
                    c.getString(index)
                } ?: "file"

            attachments = attachments + Attachment.File(it, name)
        }
    }

    val sheetState = rememberModalBottomSheetState(
        skipPartiallyExpanded = true
    )

    Box(
        modifier = modifier
    ) {
        // === YOUR EXISTING UI ===
        Column {
            if (attachments.isNotEmpty()) {
                AttachmentPreview(
                    attachments = attachments,
                    onRemove = { attachments = attachments - it }
                )
            }

            ChatInputBar(
                onSendMessage = onSendMessage,
                onAttachmentClick = { showSheet = true }
            )
        }

        // === CHATGPT POPUP ===
        if (showSheet) {
            ModalBottomSheet(
                onDismissRequest = { showSheet = false },
                sheetState = sheetState,
                dragHandle = null,
                shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp),
                containerColor = Color(0xFF09090D),
                scrimColor = Color.Black.copy(alpha = 0.55f)
            ) {
                AttachmentPicker { action ->
                    showSheet = false

                    when (action) {
                        PickerAction.CAMERA -> {
                            cameraLauncher.launch()
                        }

                        PickerAction.GALLERY -> {
                            galleryLauncher.launch(
                                PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
                            )
                        }

                        PickerAction.FILE -> {
                            fileLauncher.launch(arrayOf("*/*"))
                        }
                    }
                }

                Spacer(Modifier.height(24.dp))
            }
        }
    }
}

@Preview
@Composable
fun ChatInputPreview() {
    ChatInput({_, _ -> })
}

