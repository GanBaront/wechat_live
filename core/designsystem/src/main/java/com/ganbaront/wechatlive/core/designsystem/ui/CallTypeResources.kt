package com.ganbaront.wechatlive.core.designsystem.ui

import androidx.annotation.StringRes
import com.ganbaront.wechatlive.core.designsystem.R
import com.ganbaront.wechatlive.core.model.CallType

@get:StringRes
val CallType.labelRes: Int
    get() = when (this) {
        CallType.Voice -> R.string.call_type_voice
        CallType.Video -> R.string.call_type_video
    }
