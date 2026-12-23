package com.ganbaront.wechatlive.core.notification

import androidx.annotation.StringRes
import com.ganbaront.wechatlive.core.designsystem.R as DesignR

enum class NotificationDisplay(
    @get:StringRes val descriptionRes: Int
) {
    HiddenAll(DesignR.string.notification_display_hidden_all),
    SenderOnly(DesignR.string.notification_display_sender_only),
    SenderAndContent(DesignR.string.notification_display_sender_and_content);
}
