package com.ganbaront.wechatlive.feature.settings.domain.model

import com.ganbaront.wechatlive.core.data.model.ConnectionMode
import com.ganbaront.wechatlive.core.designsystem.R as DesignR
import com.ganbaront.wechatlive.feature.settings.R

val ConnectionMode.labelRes: Int
    get() = when (this) {
        ConnectionMode.WiFiLan -> R.string.connection_wifi_lan
        ConnectionMode.WiFiDirect -> R.string.connection_wifi_direct
        ConnectionMode.Bluetooth -> R.string.connection_bluetooth
    }

val ConnectionMode.descriptionRes: Int
    get() = when (this) {
        ConnectionMode.WiFiLan -> R.string.connection_wifi_lan_desc
        ConnectionMode.WiFiDirect -> R.string.connection_wifi_direct_desc
        ConnectionMode.Bluetooth -> R.string.connection_bluetooth_desc
    }
