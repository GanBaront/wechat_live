package com.ganbaront.wechatlive.core.data.repository

import androidx.paging.PagingData
import kotlinx.coroutines.flow.Flow
import com.ganbaront.wechatlive.core.data.model.ChatMessage
import com.ganbaront.wechatlive.core.data.model.ChatProtocol
import com.ganbaront.wechatlive.core.data.model.MessageContent
import com.ganbaront.wechatlive.core.data.model.MessageQuote
import com.ganbaront.wechatlive.core.database.entity.MessageEntity
import com.ganbaront.wechatlive.core.model.SendError
import com.ganbaront.wechatlive.core.model.SendStatus

interface MessageRepository {
    fun pager(
        sessionId: String,
        pageSize: Int,
        prefetchDistance: Int
    ): Flow<PagingData<ChatMessage>>

    suspend fun getMessage(messageId: String): ChatMessage?
    suspend fun sendMessage(
        sessionId: String,
        receiverId: String,
        messageId: String? = null,
        content: MessageContent,
        quote: MessageQuote? = null
    ): Result<Unit>

    suspend fun upsertLocalAssistantMessage(
        sessionId: String,
        messageId: String,
        senderId: String,
        receiverId: String,
        text: String,
        updateSessionPreview: Boolean = false
    )

    suspend fun retrySend(messageId: String): Result<Unit>
    suspend fun pauseTransfer(messageId: String): Result<Unit>
    suspend fun resumeTransfer(messageId: String): Result<Unit>
    suspend fun cancelTransfer(messageId: String): Result<Unit>
    suspend fun markAllAsRead(sessionId: String)
    suspend fun markVoiceAsPlayed(messageId: String)
    suspend fun deleteMessage(messageId: String)
    suspend fun recallMessage(messageId: String): Result<Unit>
    suspend fun deleteMessages(ids: Set<String>, sessionId: String)
    suspend fun forwardMessages(ids: Set<String>, targetChatIds: Set<String>)
    suspend fun forwardMergedMessages(
        ids: Set<String>,
        targetChatIds: Set<String>,
        historyTitle: String,
        myName: String,
        peerName: String
    )
    suspend fun handleIncomingMessage(
        protocol: ChatProtocol,
        entityBuilder: suspend () -> MessageEntity,
        onNotifyRequired: suspend (ChatMessage) -> Unit
    )

    suspend fun updateMessageStatus(
        messageId: String,
        status: SendStatus,
        failedReason: SendError? = null
    )
}
