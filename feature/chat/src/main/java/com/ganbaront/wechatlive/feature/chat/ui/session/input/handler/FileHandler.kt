package com.ganbaront.wechatlive.feature.chat.ui.session.input.handler

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.platform.LocalContext
import kotlinx.coroutines.launch
import com.ganbaront.wechatlive.core.apppicker.AppPickerRequest
import com.ganbaront.wechatlive.core.apppicker.rememberAppPickerLauncher
import com.ganbaront.wechatlive.core.data.handler.FileHandler
import com.ganbaront.wechatlive.core.data.model.MessageContent
import com.ganbaront.wechatlive.core.file.PrivateFileManager
import com.ganbaront.wechatlive.feature.chat.ui.file.rememberFilePickerLauncher

@Composable
fun rememberFileHandler(
    privateFileManager: PrivateFileManager,
    onSendMessage: (MessageContent) -> Unit,
): FileHandler {
    return remember(privateFileManager, onSendMessage) {
        FileHandler(privateFileManager, onSendMessage)
    }
}

@Composable
fun rememberFileLauncher(
    fileHandler: FileHandler
): FileLauncher {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()

    val filePicker = rememberFilePickerLauncher { uris ->
        scope.launch {
            fileHandler.handleFileSelection(uris, context)
        }
    }

    val appPicker = rememberAppPickerLauncher { apps ->
        scope.launch {
            fileHandler.handleAppSelection(apps.toTypedArray())
        }
    }

    return remember(filePicker, appPicker) {
        FileLauncher(
            pickFile = { filePicker.launch() },
            pickApk = { appPicker.launch(AppPickerRequest(maxSelection = 99)) }
        )
    }
}

data class FileLauncher(
    val pickFile: () -> Unit,
    val pickApk: () -> Unit
)
