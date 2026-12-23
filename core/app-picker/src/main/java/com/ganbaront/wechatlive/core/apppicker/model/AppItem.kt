package com.ganbaront.wechatlive.core.apppicker.model

import androidx.compose.runtime.Immutable

@Immutable
data class AppItem(
    val name: String,
    val packageName: String,
    val versionName: String,
    val lastModified: Long,
    val apkPath: String,
    val hasSplit: Boolean = false
)
