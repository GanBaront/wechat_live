package com.ganbaront.wechatlive.feature.common.background

import android.Manifest
import android.content.Context
import android.net.Uri
import androidx.activity.compose.ManagedActivityResultLauncher
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalResources
import com.google.accompanist.permissions.ExperimentalPermissionsApi
import com.google.accompanist.permissions.PermissionState
import com.google.accompanist.permissions.isGranted
import com.google.accompanist.permissions.rememberPermissionState
import kotlinx.coroutines.launch
import com.ganbaront.wechatlive.core.designsystem.components.actionsheet.ActionSheetItem
import com.ganbaront.wechatlive.core.designsystem.components.actionsheet.ActionSheetManager
import com.ganbaront.wechatlive.core.designsystem.components.dialog.DialogManager
import com.ganbaront.wechatlive.core.designsystem.components.menu.WeSettingItem
import com.ganbaront.wechatlive.core.designsystem.theme.Red100
import com.ganbaront.wechatlive.core.file.createImageUri
import com.ganbaront.wechatlive.core.designsystem.R as DesignR
import com.ganbaront.wechatlive.feature.common.R as CommonFeatureR

@Composable
fun ChatBackgroundSetting(
    label: String,
    value: String?,
    onChange: (Uri?) -> Unit
) {
    val selectorState = rememberBackgroundSelectorState(onChange)
    val scope = rememberCoroutineScope()
    val resources = LocalResources.current

    val options = remember(value) {
        val list = mutableListOf(
            ActionSheetItem(DesignR.string.action_take_photo),
            ActionSheetItem(DesignR.string.action_select_from_gallery)
        )
        if (value != null) {
            list.add(
                ActionSheetItem(
                    labelRes = CommonFeatureR.string.chat_info_clear_background,
                    color = Red100
                )
            )
        }
        list
    }

    val handleShowMenu = {
        ActionSheetManager.show(options) { index ->
            when (index) {
                0 -> scope.launch { selectorState.handleCameraAction() }
                1 -> selectorState.pickVisualMedia()
                2 -> {
                    DialogManager.show(resources.getString(CommonFeatureR.string.chat_info_background_clear_title)) {
                        onChange(null)
                    }
                }
            }
        }
    }

    WeSettingItem(
        label = label,
        showDivider = false,
        onClick = handleShowMenu
    )
}

@OptIn(ExperimentalPermissionsApi::class)
private class BackgroundSelectorState(
    val context: Context,
    val cameraPermission: PermissionState,
    val cameraLauncher: ManagedActivityResultLauncher<Uri, Boolean>,
    val mediaPicker: ManagedActivityResultLauncher<PickVisualMediaRequest, Uri?>,
    val tempUri: MutableState<Uri?>
) {
    suspend fun takePicture() {
        context.createImageUri().let { uri ->
            tempUri.value = uri
            cameraLauncher.launch(uri)
        }
    }

    fun pickVisualMedia() {
        mediaPicker.launch(PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly))
    }

    suspend fun handleCameraAction() {
        if (cameraPermission.status.isGranted) {
            takePicture()
        } else {
            cameraPermission.launchPermissionRequest()
        }
    }
}

@OptIn(ExperimentalPermissionsApi::class)
@Composable
private fun rememberBackgroundSelectorState(
    onBackgroundSelect: (Uri?) -> Unit
): BackgroundSelectorState {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val tempUri = remember { mutableStateOf<Uri?>(null) }

    val cameraLauncher =
        rememberLauncherForActivityResult(ActivityResultContracts.TakePicture()) { success ->
            if (success) tempUri.value?.let { onBackgroundSelect(it) }
        }

    val mediaPicker =
        rememberLauncherForActivityResult(ActivityResultContracts.PickVisualMedia()) { uri ->
            uri?.let { onBackgroundSelect(it) }
        }

    val cameraPermission = rememberPermissionState(Manifest.permission.CAMERA) { granted ->
        if (granted) {
            scope.launch {
                val uri = context.createImageUri()
                tempUri.value = uri
                cameraLauncher.launch(uri)
            }
        }
    }

    return remember(cameraPermission) {
        BackgroundSelectorState(
            context,
            cameraPermission,
            cameraLauncher,
            mediaPicker,
            tempUri
        )
    }
}
