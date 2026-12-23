package com.ganbaront.wechatlive.feature.chat.ui.session.message

import androidx.compose.runtime.Composable
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.text.TextRange
import com.ganbaront.wechatlive.core.data.model.ChatMessage
import com.ganbaront.wechatlive.core.data.model.MessageContent
import com.ganbaront.wechatlive.feature.chat.ui.session.message.content.AlbumMediaContent
import com.ganbaront.wechatlive.feature.chat.ui.session.message.content.CallContent
import com.ganbaront.wechatlive.feature.chat.ui.session.message.content.ChatHistoryContent
import com.ganbaront.wechatlive.feature.chat.ui.session.message.content.ContactCardContent
import com.ganbaront.wechatlive.feature.chat.ui.session.message.content.FileContent
import com.ganbaront.wechatlive.feature.chat.ui.session.message.content.LiveLocationContent
import com.ganbaront.wechatlive.feature.chat.ui.session.message.content.LocationContent
import com.ganbaront.wechatlive.feature.chat.ui.session.message.content.MediaContent
import com.ganbaront.wechatlive.feature.chat.ui.session.message.content.MusicContent
import com.ganbaront.wechatlive.feature.chat.ui.session.message.content.StickerContent
import com.ganbaront.wechatlive.feature.chat.ui.session.message.content.TextContent
import com.ganbaront.wechatlive.feature.chat.ui.session.message.content.VoiceContent

/**
 * 消息内容渲染
 */
@Composable
fun MessageContent(
    message: ChatMessage,
    albumMessages: List<ChatMessage> = emptyList(),
    onAlbumMediaClick: (ChatMessage) -> Unit = {},
    textSelection: TextRange? = null,
    onTextSelectionChange: (TextRange) -> Unit = {},
    onTextSelectionDragChange: (Boolean) -> Unit = {},
    onTextSelectionBoundsChange: (Offset, Float) -> Unit = { _, _ -> }
) {
    when (val content = message.content) {
        is MessageContent.Text -> TextContent(
            message = message,
            selection = textSelection,
            onSelectionChange = onTextSelectionChange,
            onSelectionDragChange = onTextSelectionDragChange,
            onSelectionBoundsChange = onTextSelectionBoundsChange
        )
        is MessageContent.Voice -> VoiceContent(message)
        is MessageContent.Sticker -> StickerContent(content)
        is MessageContent.Image, is MessageContent.Video -> {
            if (albumMessages.size >= 3) {
                AlbumMediaContent(albumMessages, onAlbumMediaClick)
            } else {
                MediaContent(message)
            }
        }
        is MessageContent.Call -> CallContent(message)
        is MessageContent.Location -> LocationContent(content)
        is MessageContent.LiveLocation -> LiveLocationContent(message)
        is MessageContent.File -> FileContent(message)
        is MessageContent.ContactCard -> ContactCardContent(content)
        is MessageContent.Music -> MusicContent(content)
        is MessageContent.ChatHistory -> ChatHistoryContent(content)
        else -> Unit
    }
}
