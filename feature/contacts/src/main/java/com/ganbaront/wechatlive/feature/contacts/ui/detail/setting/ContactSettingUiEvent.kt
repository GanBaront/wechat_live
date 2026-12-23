package com.ganbaront.wechatlive.feature.contacts.ui.detail.setting

sealed interface ContactSettingUiEvent {
    data object OnContactDeleted : ContactSettingUiEvent
}