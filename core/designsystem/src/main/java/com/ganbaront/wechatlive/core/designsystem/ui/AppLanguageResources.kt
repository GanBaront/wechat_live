package com.ganbaront.wechatlive.core.designsystem.ui

import androidx.annotation.StringRes
import com.ganbaront.wechatlive.core.designsystem.R
import com.ganbaront.wechatlive.core.model.AppLanguage

@get:StringRes
val AppLanguage.labelRes: Int
    get() = when (this) {
        AppLanguage.FollowSystem -> R.string.settings_follow_system
        AppLanguage.Chinese -> R.string.display_language_chinese
        AppLanguage.English -> R.string.display_language_english
    }
