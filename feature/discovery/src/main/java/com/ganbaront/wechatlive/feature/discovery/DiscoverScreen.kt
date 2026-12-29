package com.ganbaront.wechatlive.feature.discovery

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.ganbaront.wechatlive.core.designsystem.R
import com.ganbaront.wechatlive.core.designsystem.components.menu.WeMenuListItem
import com.ganbaront.wechatlive.core.designsystem.theme.Red100
import com.ganbaront.wechatlive.core.designsystem.theme.WeTheme
import com.ganbaront.wechatlive.core.navigation.LocalAppNavigator
import com.ganbaront.wechatlive.core.navigation.ScreenRoute
import com.ganbaront.wechatlive.feature.discovery.R as FeatureR

@Composable
fun DiscoverRoute() {
    val navigator = LocalAppNavigator.current

    DiscoverScreen(
        onNavigate = navigator::navigateTo
    )
}

@Composable
fun DiscoverScreen(
    onNavigate: (ScreenRoute) -> Unit = {}
) {
    var page by rememberSaveable { mutableStateOf<DiscoverPage?>(null) }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(WeTheme.colorScheme.background),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        WeMenuListItem(
            label = stringResource(FeatureR.string.discover_menu_moments),
            icon = R.drawable.ic_moments_outlined_colorful,
            onClick = {
                onNavigate(ScreenRoute.Moments)
            }
        )
        WeMenuListItem(
            label = stringResource(FeatureR.string.discover_menu_channels),
            icon = FeatureR.drawable.ic_discover_channels,
            onClick = { page = DiscoverPage.CHANNELS }
        )
        WeMenuListItem(
            label = stringResource(FeatureR.string.discover_menu_search),
            icon = R.drawable.ic_search_logo_outlined,
            iconColor = Red100,
            onClick = { page = DiscoverPage.SEARCH }
        )
        WeMenuListItem(
            label = stringResource(FeatureR.string.discover_menu_games),
            icon = FeatureR.drawable.ic_discover_games,
            onClick = { page = DiscoverPage.GAMES }
        )
        WeMenuListItem(
            label = stringResource(FeatureR.string.discover_menu_intercom),
            icon = R.drawable.ic_mic2_filled,
            iconColor = WeTheme.colorScheme.primary,
            onClick = {
                onNavigate(ScreenRoute.IntercomLobby)
            }
        )
    }
    page?.let {
        Dialog(
            onDismissRequest = { page = null },
            properties = DialogProperties(usePlatformDefaultWidth = false, decorFitsSystemWindows = false)
        ) {
            DiscoverLocalScreen(it) { page = null }
        }
    }
}

@Preview
@Composable
private fun DiscoverPreview() {
    WeTheme {
        DiscoverScreen()
    }
}
