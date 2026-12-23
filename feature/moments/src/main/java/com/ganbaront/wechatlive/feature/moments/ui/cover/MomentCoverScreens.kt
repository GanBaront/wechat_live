package com.ganbaront.wechatlive.feature.moments.ui.cover

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.ganbaront.wechatlive.core.camera.rememberCameraLauncher
import com.ganbaront.wechatlive.core.designsystem.components.appbar.topbar.WeTopAppBar
import com.ganbaront.wechatlive.core.designsystem.components.menu.WeSettingGroup
import com.ganbaront.wechatlive.core.designsystem.components.menu.WeSettingItem
import com.ganbaront.wechatlive.core.designsystem.theme.WeTheme
import com.ganbaront.wechatlive.core.media.model.VisualMediaType
import com.ganbaront.wechatlive.core.media.picker.MediaPickerRequest
import com.ganbaront.wechatlive.core.media.picker.rememberMediaPickerLauncher
import com.ganbaront.wechatlive.feature.moments.ui.list.MomentsViewModel

@Composable
fun ChangeMomentCoverScreen(
    onBack: () -> Unit,
    onPhotographerWorks: () -> Unit,
    viewModel: MomentsViewModel = hiltViewModel()
) {
    val mediaPicker = rememberMediaPickerLauncher { result ->
        viewModel.setCover(result.items.first().uri)
        onBack()
    }
    val cameraLauncher = rememberCameraLauncher { result ->
        viewModel.setCover(result.uri)
        onBack()
    }

    Scaffold(
        topBar = { WeTopAppBar(title = "更换相册封面", onBack = onBack) },
        containerColor = WeTheme.colorScheme.background
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            WeSettingGroup {
                WeSettingItem(
                    label = "从手机相册选择",
                    height = 56.dp,
                    onClick = { mediaPicker.launch(MediaPickerRequest.singleImage()) }
                )
                WeSettingItem(
                    label = "拍一个",
                    showDivider = false,
                    height = 56.dp,
                    onClick = {
                        cameraLauncher.launch(VisualMediaType.Image)
                    }
                )
            }
            WeSettingGroup {
                WeSettingItem(
                    label = "摄影师作品",
                    description = "从摄影师的作品中挑选图片",
                    showDivider = false,
                    height = 62.dp,
                    onClick = onPhotographerWorks
                )
            }
        }
    }
}
