package com.ganbaront.wechatlive.feature.chat.ui.info

sealed interface ChatInfoUiEvent {
    data object OnTemporaryChatEnd : ChatInfoUiEvent
}