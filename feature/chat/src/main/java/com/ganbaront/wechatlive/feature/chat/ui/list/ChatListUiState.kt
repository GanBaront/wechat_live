package com.ganbaront.wechatlive.feature.chat.ui.list

import androidx.compose.runtime.Immutable
import com.ganbaront.wechatlive.core.data.model.ConnectionMode
import com.ganbaront.wechatlive.core.model.ChatSession

@Immutable
data class ChatListUiState(
    val chats: List<ChatSession> = emptyList(),
    val connectionMode: ConnectionMode = ConnectionMode.WiFiLan
)