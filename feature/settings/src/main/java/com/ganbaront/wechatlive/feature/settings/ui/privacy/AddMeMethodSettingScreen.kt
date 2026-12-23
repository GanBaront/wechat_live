package com.ganbaront.wechatlive.feature.settings.ui.privacy

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.ganbaront.wechatlive.core.designsystem.R as DesignR
import com.ganbaront.wechatlive.feature.settings.R
import com.ganbaront.wechatlive.core.designsystem.components.appbar.topbar.WeTopAppBar
import com.ganbaront.wechatlive.core.designsystem.components.menu.WeSettingGroup
import com.ganbaront.wechatlive.core.designsystem.components.menu.WeSettingItem
import com.ganbaront.wechatlive.core.designsystem.components.switch.WeSwitch
import com.ganbaront.wechatlive.core.designsystem.theme.WeTheme

@Composable
fun AddMeMethodSettingScreen(onBack: () -> Unit) {
    Scaffold(
        topBar = {
            WeTopAppBar(
                title = stringResource(R.string.privacy_add_method),
                onBack = onBack
            )
        },
        containerColor = WeTheme.colorScheme.background
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            WeSettingGroup(stringResource(R.string.privacy_add_method_group)) {
                WeSettingItem(
                    label = stringResource(R.string.privacy_add_method_qrcode),
                    showArrow = false
                ) {
                    WeSwitch(checked = true)
                }
                WeSettingItem(
                    label = stringResource(R.string.privacy_add_method_bump),
                    showArrow = false
                ) {
                    WeSwitch(checked = true)
                }
                WeSettingItem(
                    label = stringResource(R.string.privacy_add_method_radar),
                    showArrow = false
                ) {
                    WeSwitch(checked = true)
                }
                WeSettingItem(
                    label = stringResource(R.string.privacy_add_method_card),
                    showArrow = false
                ) {
                    WeSwitch(checked = true)
                }
                WeSettingItem(
                    label = stringResource(R.string.privacy_add_method_other),
                    description = stringResource(R.string.privacy_add_method_other_desc),
                    showArrow = false,
                    showDivider = false,
                    height = 68.dp
                ) {
                    WeSwitch(checked = true)
                }
            }
            Spacer(modifier = Modifier.height(100.dp))
        }
    }
}
