package com.ganbaront.wechatlive.core.location.map

import android.content.Context
import kotlinx.coroutines.CoroutineScope
import com.ganbaront.wechatlive.core.location.map.amap.AMapController

fun createMapController(
    context: Context,
    isDarkTheme: Boolean,
    scope: CoroutineScope
): MapController {
    return AMapController(context, isDarkTheme, scope)
}