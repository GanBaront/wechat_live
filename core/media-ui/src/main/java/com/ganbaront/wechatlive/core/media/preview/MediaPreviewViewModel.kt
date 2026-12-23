package com.ganbaront.wechatlive.core.media.preview

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.launch
import com.ganbaront.wechatlive.core.file.PublicFileManager
import com.ganbaront.wechatlive.core.file.shareUri
import com.ganbaront.wechatlive.core.media.model.MediaItem
import com.ganbaront.wechatlive.core.model.MessageType
import com.ganbaront.wechatlive.core.util.showToast
import javax.inject.Inject
import com.ganbaront.wechatlive.core.designsystem.R as DesignR

@HiltViewModel
class MediaPreviewViewModel @Inject constructor(
    private val publicFileManager: PublicFileManager,
    @param:ApplicationContext private val context: Context
) : ViewModel() {

    /**
     * 保存媒体文件
     */
    fun saveMedia(media: MediaItem) {
        viewModelScope.launch {
            val res = publicFileManager.saveMedia(
                messageType = if (media.isImage) MessageType.Image else MessageType.Video,
                sourceUri = media.uri,
                filename = media.filename
            )
            if (res != null) {
                context.showToast(context.getString(DesignR.string.msg_save_success))
            } else {
                context.showToast(context.getString(DesignR.string.msg_save_failed))
            }
        }
    }

    /**
     * 分享媒体文件
     */
    fun shareMedia(media: MediaItem) {
        context.shareUri(media.uri, media.mimeType)
    }
}
