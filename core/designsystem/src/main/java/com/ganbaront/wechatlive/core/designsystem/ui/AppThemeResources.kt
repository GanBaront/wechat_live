package com.ganbaront.wechatlive.core.designsystem.ui

import androidx.annotation.StringRes
import com.ganbaront.wechatlive.core.designsystem.R
import com.ganbaront.wechatlive.core.model.AppTheme

@get:StringRes
val AppTheme.labelRes: Int
    get() = when (this) {
        AppTheme.FollowSystem -> R.string.settings_follow_system
        AppTheme.Light -> R.string.display_theme_light
        AppTheme.Dark -> R.string.display_theme_dark
    }
