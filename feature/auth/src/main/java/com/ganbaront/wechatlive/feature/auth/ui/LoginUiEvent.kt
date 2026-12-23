package com.ganbaront.wechatlive.feature.auth.ui

sealed interface LoginUiEvent {
    data object NavigateToHome : LoginUiEvent
}