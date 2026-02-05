package com.zackone.yuiai.domain.model

import android.graphics.Bitmap
import android.net.Uri

sealed class Attachment {
    data class Image(val uri: Uri? = null, val bitmap: Bitmap? = null) : Attachment()
    data class File(val uri: Uri, val name: String) : Attachment()
}