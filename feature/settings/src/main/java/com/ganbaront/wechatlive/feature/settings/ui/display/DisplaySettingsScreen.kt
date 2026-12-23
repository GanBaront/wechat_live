package com.ganbaront.wechatlive.feature.settings.ui.display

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
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavKey
import com.ganbaront.wechatlive.core.designsystem.components.appbar.topbar.WeTopAppBar
import com.ganbaront.wechatlive.core.designsystem.components.menu.WeSettingGroup
import com.ganbaront.wechatlive.core.designsystem.components.menu.WeSettingItem
import com.ganbaront.wechatlive.core.designsystem.components.menu.WeSettingValue
import com.ganbaront.wechatlive.core.designsystem.theme.WeTheme
import com.ganbaront.wechatlive.core.designsystem.ui.labelRes
import com.ganbaront.wechatlive.core.navigation.ScreenRoute
import com.ganbaront.wechatlive.feature.settings.R

@Composable
fun DisplaySettingsScreen(
    backStack: NavBackStack<NavKey>,
    onBack: () -> Unit,
    viewModel: DisplaySettingsViewModel = hiltViewModel()
) {
    val settings by viewModel.settings.collectAsStateWithLifecycle()

    Scaffold(
        topBar = {
            WeTopAppBar(
                title = stringResource(R.string.settings_display),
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
            WeSettingItem(
                label = stringResource(R.string.display_theme),
                showDivider = false,
                onClick = {
                    backStack.add(ScreenRoute.ThemeSettings)
                }
            ) {
                WeSettingValue(stringResource(settings.theme.labelRes))
            }
            WeSettingGroup {
                WeSettingItem(
                    label = stringResource(R.string.display_font_scale),
                    onClick = {
                        backStack.add(ScreenRoute.FontScaleSettings)
                    }
                )
                WeSettingItem(
                    label = stringResource(R.string.display_language),
                    onClick = {
                        backStack.add(ScreenRoute.LanguageSettings)
                    }
                ) {
                    WeSettingValue(stringResource(settings.language.labelRes))
                }
                WeSettingItem(
                    label = stringResource(R.string.display_app_icon),
                    showDivider = false,
                    onClick = {
                        backStack.add(ScreenRoute.AppIconSettings)
                    }
                )
            }
        }
    }
}
