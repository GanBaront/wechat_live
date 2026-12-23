package com.ganbaront.wechatlive.feature.chat.data.mapper

import androidx.core.net.toUri
import com.ganbaront.wechatlive.core.data.model.MessageContent
import com.ganbaront.wechatlive.core.media.model.MediaItem
import com.ganbaront.wechatlive.core.media.model.MediaType
import java.io.File

fun MessageContent.Media.toMediaItem() = MediaItem(
    uri = File(localPath).toUri(),
    filename = filename,
    mediaType = if (this is MessageContent.Video) MediaType.Video else MediaType.Image,
    mimeType = mimeType,
    width = width,
    height = height,
    duration = if (this is MessageContent.Video) duration else 0
)