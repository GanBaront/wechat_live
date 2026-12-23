package com.ganbaront.wechatlive.home

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.PagerState
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import kotlinx.coroutines.launch
import com.ganbaront.wechatlive.core.designsystem.components.appbar.bottombar.WeNavigationBottomBar
import com.ganbaront.wechatlive.core.designsystem.components.loading.LoadingDialog
import com.ganbaront.wechatlive.core.designsystem.theme.WeTheme
import com.ganbaront.wechatlive.core.model.LocalAiAssistant
import com.ganbaront.wechatlive.core.navigation.LocalAppNavigator
import com.ganbaront.wechatlive.core.navigation.ScreenRoute
import com.ganbaront.wechatlive.core.qrcode.scanner.rememberQrCodeScannerLauncher
import com.ganbaront.wechatlive.feature.chat.theme.ChatTheme
import com.ganbaront.wechatlive.feature.chat.ui.list.ChatListRoute
import com.ganbaront.wechatlive.feature.chat.ui.list.ChatListScreen
import com.ganbaront.wechatlive.feature.chat.ui.session.ChatRoute
import com.ganbaront.wechatlive.feature.contacts.ui.list.ContactListRoute
import com.ganbaront.wechatlive.feature.contacts.ui.list.ContactListScreen
import com.ganbaront.wechatlive.feature.discovery.DiscoverRoute
import com.ganbaront.wechatlive.feature.discovery.DiscoverScreen
import com.ganbaront.wechatlive.feature.profile.ui.MeRoute
import com.ganbaront.wechatlive.feature.profile.ui.MeScreen
import com.ganbaront.wechatlive.feature.profile.ui.profile.HandleProfileNavigationEvents
import com.ganbaront.wechatlive.feature.profile.ui.profile.ProfileViewModel

@Composable
fun HomeRoute(
    viewModel: HomeViewModel = hiltViewModel(),
    profileViewModel: ProfileViewModel = hiltViewModel(),
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val navigator = LocalAppNavigator.current
    val containerPagerState = rememberPagerState(1) { 2 }
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    val qrCodeScanner = rememberQrCodeScannerLauncher { qrCodes ->
        qrCodes.firstOrNull()?.let(profileViewModel::handleScannedQRCode)
    }

    val actions = remember(navigator) {
        HomeActions(
            onQuickActionClick = { type ->
                when (type) {
                    QuickActionType.ScanCode -> {
                        qrCodeScanner.launch()
                    }

                    QuickActionType.AddFriend -> {
                        navigator.navigateTo(ScreenRoute.AddFriend)
                    }

                    QuickActionType.Money -> {
                        navigator.navigateTo(ScreenRoute.Money)
                    }

                    else -> Unit
                }
            },
            onTabSelected = viewModel::onTabSelected,
            onChatWithAI = {
                scope.launch {
                    containerPagerState.animateScrollToPage(0)
                }
            }
        )
    }

    HomeScreen(
        state = state,
        actions = actions,
        containerPagerState = containerPagerState,
        snackbarHostState = snackbarHostState,
        chatsTab = { ChatListRoute() },
        contactsTab = { ContactListRoute() },
        discoverTab = { DiscoverRoute() },
        meTab = { MeRoute() }
    )

    ProfileLoadingOverlay(profileViewModel)

    HandleProfileNavigationEvents(
        viewModel = profileViewModel,
        snackbarHostState = snackbarHostState,
        onContactDetail = { navigator.navigateTo(ScreenRoute.ContactDetail(it)) },
        onPlainText = { navigator.navigateTo(ScreenRoute.PlainText(it)) },
        onWebView = { navigator.navigateTo(ScreenRoute.WebView(it)) }
    )
}

@Composable
fun HomeScreen(
    state: HomeUiState = HomeUiState(),
    actions: HomeActions = HomeActions(),
    containerPagerState: PagerState = rememberPagerState(1) { 2 },
    snackbarHostState: SnackbarHostState = remember { SnackbarHostState() },
    chatsTab: @Composable () -> Unit,
    contactsTab: @Composable () -> Unit,
    discoverTab: @Composable () -> Unit,
    meTab: @Composable () -> Unit,
) {
    val pagerState = rememberPagerState(initialPage = 0, pageCount = { HomeTab.entries.size })
    val selectedTabPosition by remember {
        derivedStateOf {
            pagerState.currentPage + pagerState.currentPageOffsetFraction
        }
    }
    val scope = rememberCoroutineScope()

    LaunchedEffect(pagerState.currentPage) {
        actions.onTabSelected(HomeTab.entries[pagerState.currentPage])
    }

    HorizontalPager(containerPagerState) { page ->
        when (page) {
            1 -> {
                Scaffold(
                    topBar = {
                        HomeTopBar(
                            currentTab = state.currentTab,
                            unreadMap = state.unreadMap,
                            actions = actions
                        )
                    },
                    bottomBar = {
                        WeNavigationBottomBar(
                            tabs = HomeTab.entries,
                            currentTabIndex = pagerState.currentPage,
                            selectedTabPosition = selectedTabPosition,
                            badgeMap = state.unreadMap,
                            onTabSelected = { index ->
                                if (index != pagerState.currentPage) {
                                    scope.launch { pagerState.scrollToPage(index) }
                                }
                            }
                        )
                    },
                    snackbarHost = { SnackbarHost(snackbarHostState) },
                    containerColor = WeTheme.colorScheme.background
                ) { innerPadding ->
                    HorizontalPager(
                        state = pagerState,
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding),
                        beyondViewportPageCount = 1
                    ) { page ->
                        when (HomeTab.entries[page]) {
                            HomeTab.Chats -> chatsTab()
                            HomeTab.Contacts -> contactsTab()
                            HomeTab.Discover -> discoverTab()
                            HomeTab.Me -> meTab()
                        }
                    }
                }
            }

            0 -> {
                AiChat(containerPagerState)
            }
        }
    }
}

@Composable
private fun AiChat(
    containerPagerState: PagerState
) {
    val chatId = LocalAiAssistant.ID
    val scope = rememberCoroutineScope()

    BackHandler(containerPagerState.currentPage == 0) {
        scope.launch {
            containerPagerState.animateScrollToPage(1)
        }
    }

    ChatTheme {
        ChatRoute(
            chatId = chatId,
            isSpecialPage = true,
            onBack = {
                scope.launch {
                    containerPagerState.animateScrollToPage(1)
                }
            }
        )
    }
}

@Composable
private fun ProfileLoadingOverlay(viewModel: ProfileViewModel) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    LoadingDialog(uiState.isLoading)
}

@Preview
@Composable
private fun HomePreview() {
    WeTheme {
        HomeScreen(
            chatsTab = { ChatListScreen() },
            contactsTab = { ContactListScreen() },
            discoverTab = { DiscoverScreen() },
            meTab = { MeScreen() },
        )
    }
}
