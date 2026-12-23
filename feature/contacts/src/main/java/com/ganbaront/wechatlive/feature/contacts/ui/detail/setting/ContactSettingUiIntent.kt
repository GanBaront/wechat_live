package com.ganbaront.wechatlive.feature.contacts.ui.detail.setting

import com.ganbaront.wechatlive.core.navigation.ScreenRoute

sealed interface ContactSettingUiIntent {
    data object Back : ContactSettingUiIntent
    data class NavigateTo(val route: ScreenRoute) : ContactSettingUiIntent

    data object ToggleBlock : ContactSettingUiIntent
    data object ToggleStar : ContactSettingUiIntent
    data object DeleteContact : ContactSettingUiIntent
    data class ShareContact(val targetContactId: String) : ContactSettingUiIntent
}