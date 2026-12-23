package com.ganbaront.wechatlive.feature.contacts.ui.detail.setting

import androidx.compose.runtime.Immutable
import com.ganbaront.wechatlive.core.model.Contact

@Immutable
data class ContactSettingUiState(
    val contact: Contact? = null
)
