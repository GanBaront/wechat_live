package com.ganbaront.wechatlive.feature.settings.navigation

import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavKey
import com.ganbaront.wechatlive.core.navigation.ScreenRoute
import com.ganbaront.wechatlive.feature.settings.ui.SettingsScreen
import com.ganbaront.wechatlive.feature.settings.ui.about.AboutScreen
import com.ganbaront.wechatlive.feature.settings.ui.chat.ChatManagementScreen
import com.ganbaront.wechatlive.feature.settings.ui.chat.ChatSettingsScreen
import com.ganbaront.wechatlive.feature.settings.ui.connection.ConnectionModeSettingScreen
import com.ganbaront.wechatlive.feature.settings.ui.display.AppIconSettingScreen
import com.ganbaront.wechatlive.feature.settings.ui.display.DarkModeSettingScreen
import com.ganbaront.wechatlive.feature.settings.ui.display.DisplaySettingsScreen
import com.ganbaront.wechatlive.feature.settings.ui.display.FontScaleSettingScreen
import com.ganbaront.wechatlive.feature.settings.ui.display.LanguageSettingScreen
import com.ganbaront.wechatlive.feature.settings.ui.more.MoreSettingsScreen
import com.ganbaront.wechatlive.feature.settings.ui.more.SystemPermissionSettingsScreen
import com.ganbaront.wechatlive.feature.settings.ui.notification.InChatNotificationSettingsScreen
import com.ganbaront.wechatlive.feature.settings.ui.notification.NotificationDisplaySettingScreen
import com.ganbaront.wechatlive.feature.settings.ui.notification.NotificationSettingsScreen
import com.ganbaront.wechatlive.feature.settings.ui.notification.NotificationSoundSettingScreen
import com.ganbaront.wechatlive.feature.settings.ui.notification.RingtoneSettingScreen
import com.ganbaront.wechatlive.feature.settings.ui.privacy.AddMeMethodSettingScreen
import com.ganbaront.wechatlive.feature.settings.ui.privacy.ContactBlacklistScreen
import com.ganbaront.wechatlive.feature.settings.ui.privacy.PrivacySettingsScreen
import com.ganbaront.wechatlive.feature.settings.ui.security.AccountSecurityScreen
import com.ganbaront.wechatlive.feature.settings.ui.security.AppLockSettingsScreen
import com.ganbaront.wechatlive.feature.settings.ui.storage.StorageSettingsScreen

fun EntryProviderScope<NavKey>.settingsNavEntries(
    backStack: NavBackStack<NavKey>,
    onBack: () -> Unit
) {
    entry<ScreenRoute.Settings> { SettingsScreen(backStack, onBack) }
    entry<ScreenRoute.AccountSecuritySettings> { AccountSecurityScreen(backStack, onBack) }
    entry<ScreenRoute.AppLockSettings> { AppLockSettingsScreen(onBack) }
    entry<ScreenRoute.ConnectionModeSettings> { ConnectionModeSettingScreen(onBack) }
    entry<ScreenRoute.ChatSettings> { ChatSettingsScreen(onBack) }
    entry<ScreenRoute.ChatManagement> { ChatManagementScreen(onBack) }
    entry<ScreenRoute.About> { AboutScreen(onBack) }
    entry<ScreenRoute.StorageSettings> { StorageSettingsScreen(onBack) }

    notificationNavEntries(backStack, onBack)
    displayNavEntries(backStack, onBack)
    privacyNavEntries(backStack, onBack)
    moreNavEntries(backStack, onBack)
}

private fun EntryProviderScope<NavKey>.notificationNavEntries(
    backStack: NavBackStack<NavKey>,
    onBack: () -> Unit
) {
    entry<ScreenRoute.NotificationSettings> { NotificationSettingsScreen(backStack, onBack) }
    entry<ScreenRoute.NotificationDisplaySettings> { NotificationDisplaySettingScreen(onBack) }
    entry<ScreenRoute.InChatNotificationSettings> { InChatNotificationSettingsScreen(onBack) }
    entry<ScreenRoute.NotificationSoundSettings> { NotificationSoundSettingScreen(onBack) }
    entry<ScreenRoute.RingtoneSettings> { RingtoneSettingScreen(onBack) }
}

private fun EntryProviderScope<NavKey>.displayNavEntries(
    backStack: NavBackStack<NavKey>,
    onBack: () -> Unit
) {
    entry<ScreenRoute.DisplaySettings> { DisplaySettingsScreen(backStack, onBack) }
    entry<ScreenRoute.AppIconSettings> { AppIconSettingScreen(onBack) }
    entry<ScreenRoute.ThemeSettings> { DarkModeSettingScreen(onBack) }
    entry<ScreenRoute.LanguageSettings> { LanguageSettingScreen(onBack) }
    entry<ScreenRoute.FontScaleSettings> { FontScaleSettingScreen(onBack) }
}

private fun EntryProviderScope<NavKey>.privacyNavEntries(
    backStack: NavBackStack<NavKey>,
    onBack: () -> Unit
) {
    entry<ScreenRoute.PrivacySettings> { PrivacySettingsScreen(backStack, onBack) }
    entry<ScreenRoute.AddMeMethodSettings> { AddMeMethodSettingScreen(onBack) }
    entry<ScreenRoute.ContactBlacklist> {
        ContactBlacklistScreen(
            onBack = onBack,
            onContactDetail = { backStack.add(ScreenRoute.ContactDetail(it)) }
        )
    }
}

private fun EntryProviderScope<NavKey>.moreNavEntries(
    backStack: NavBackStack<NavKey>,
    onBack: () -> Unit
) {
    entry<ScreenRoute.MoreSettings> { MoreSettingsScreen(backStack, onBack) }
    entry<ScreenRoute.SystemPermission> { SystemPermissionSettingsScreen(onBack) }
}
