package com.ganbaront.wechatlive.feature.settings.ui.chat

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.ganbaront.wechatlive.core.designsystem.R as DesignR
import com.ganbaront.wechatlive.feature.settings.R
import com.ganbaront.wechatlive.core.designsystem.components.appbar.topbar.WeTopAppBar
import com.ganbaront.wechatlive.core.designsystem.components.menu.WeSettingGroup
import com.ganbaront.wechatlive.core.designsystem.components.menu.WeSettingItem
import com.ganbaront.wechatlive.core.designsystem.components.switch.WeSwitch
import com.ganbaront.wechatlive.core.designsystem.theme.WeTheme
import com.ganbaront.wechatlive.feature.common.background.ChatBackgroundSetting

@Composable
fun ChatSettingsScreen(
    onBack: () -> Unit,
    viewModel: ChatSettingsViewModel = hiltViewModel()
) {
    val speakerEnabled by viewModel.speakerEnabled.collectAsStateWithLifecycle()
    val sendButtonEnabled by viewModel.sendButtonEnabled.collectAsStateWithLifecycle()
    val e2eEnabled by viewModel.e2eEnabled.collectAsStateWithLifecycle()
    val temporaryChatEnabled by viewModel.temporaryChatEnabled.collectAsStateWithLifecycle()
    val chatBackground by viewModel.chatBackground.collectAsStateWithLifecycle()

    Scaffold(
        topBar = {
            WeTopAppBar(
                title = stringResource(R.string.settings_chat),
                onBack = onBack
            )
        },
        containerColor = WeTheme.colorScheme.background
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            ChatBackgroundSetting(
                label = stringResource(R.string.chat_settings_background),
                value = chatBackground,
            ) {
                viewModel.setChatBackground(it)
            }
            WeSettingGroup {
                WeSettingItem(
                    label = stringResource(R.string.chat_settings_earpiece),
                    showArrow = false
                ) {
                    WeSwitch(
                        checked = !speakerEnabled,
                        onChange = viewModel::toggleSpeaker
                    )
                }
                WeSettingItem(
                    label = stringResource(R.string.chat_settings_send_button),
                    showArrow = false,
                    showDivider = false,
                ) {
                    WeSwitch(
                        checked = sendButtonEnabled,
                        onChange = viewModel::toggleSendButton
                    )
                }
            }
            WeSettingItem(
                label = stringResource(R.string.chat_settings_temporary_chat),
                description = stringResource(R.string.chat_settings_temporary_chat_desc),
                showArrow = false,
                showDivider = false,
                height = 68.dp
            ) {
                WeSwitch(
                    checked = temporaryChatEnabled,
                    onChange = viewModel::toggleTemporaryChat
                )
            }
            WeSettingItem(
                label = stringResource(R.string.chat_settings_e2e),
                description = stringResource(R.string.chat_settings_e2e_desc),
                showArrow = false,
                showDivider = false,
                height = 68.dp
            ) {
                WeSwitch(
                    checked = e2eEnabled,
                    onChange = viewModel::toggleE2e
                )
            }
        }
    }
}
