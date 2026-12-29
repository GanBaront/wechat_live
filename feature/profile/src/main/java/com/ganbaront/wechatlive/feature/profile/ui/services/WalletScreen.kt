package com.ganbaront.wechatlive.feature.profile.ui.services

import androidx.annotation.DrawableRes
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.activity.compose.BackHandler
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ganbaront.wechatlive.core.designsystem.components.appbar.topbar.WeTopAppBar
import com.ganbaront.wechatlive.core.designsystem.theme.WeTheme
import com.ganbaront.wechatlive.feature.profile.R
import com.ganbaront.wechatlive.feature.profile.wallet.WalletViewModel
import com.ganbaront.wechatlive.core.designsystem.R as DesignR

@Composable
fun WalletScreen(
    onBack: () -> Unit,
    onBalance: () -> Unit,
    onCards: () -> Unit,
    onBills: () -> Unit
) {
    val viewModel: WalletViewModel = hiltViewModel()
    val state by viewModel.state.collectAsState()
    var showFund by remember { mutableStateOf(false) }
    LaunchedEffect(viewModel) { viewModel.refreshInterest() }
    BackHandler(enabled = showFund) { showFund = false }
    if (showFund) {
        FundScreen(onBack = { showFund = false }, onBills = onBills)
        return
    }
    Column(Modifier.fillMaxSize().background(WeTheme.colorScheme.background)) {
        WeTopAppBar(
            title = "钱包",
            onBack = onBack,
            actions = {
                Text(
                    "账单",
                    Modifier.clickable(onClick = onBills).padding(horizontal = 8.dp, vertical = 10.dp),
                    color = WeTheme.colorScheme.textPrimary,
                    fontSize = 16.sp
                )
            }
        )
        Column(Modifier.fillMaxWidth().verticalScroll(rememberScrollState())) {
            Column(Modifier.fillMaxWidth().background(WeTheme.colorScheme.surface)) {
                WalletListItem("零钱", R.drawable.ic_wallet_yuan,
                    detail = "¥" + formatWalletAmount(state.balance), onClick = onBalance)
                WalletDivider()
                WalletListItem("经营账户", R.drawable.ic_wallet_store)
                WalletDivider()
                WalletListItem("零钱通", R.drawable.ic_wallet_gem,
                    detail = "¥" + formatWalletAmount(state.fundBalance),
                    subtitle = "收益率 0.87%", onClick = { showFund = true })
                WalletDivider()
                WalletListItem("银行卡", R.drawable.ic_wallet_card, onClick = onCards)
                WalletDivider()
                WalletListItem("亲属卡", R.drawable.ic_wallet_family)
            }
            Spacer(Modifier.height(12.dp))
            Column(Modifier.fillMaxWidth().background(WeTheme.colorScheme.surface)) {
                WalletListItem("数字人民币", R.drawable.ic_wallet_digital)
            }
            Spacer(Modifier.height(12.dp))
            Column(Modifier.fillMaxWidth().background(WeTheme.colorScheme.surface)) {
                WalletListItem("支付分", R.drawable.ic_wallet_score)
                WalletDivider()
                WalletListItem("支付设置", R.drawable.ic_wallet_settings)
                WalletDivider()
                WalletListItem("身份信息", R.drawable.ic_wallet_identity)
                WalletDivider()
                WalletListItem("客服中心", R.drawable.ic_wallet_support)
            }
        }
    }
}

@Composable
private fun WalletListItem(
    title: String,
    @DrawableRes icon: Int,
    detail: String? = null,
    subtitle: String? = null,
    onClick: (() -> Unit)? = null
) {
    Row(
        Modifier.fillMaxWidth().height(56.dp)
            .then(if (onClick != null) Modifier.clickable(onClick = onClick) else Modifier)
            .padding(horizontal = 18.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(painterResource(icon), null, tint = Color.Unspecified, modifier = Modifier.size(24.dp))
        Spacer(Modifier.size(18.dp))
        Text(title, color = WeTheme.colorScheme.textPrimary, fontSize = 16.sp)
        if (subtitle != null) {
            Spacer(Modifier.size(10.dp))
            Text(subtitle, color = Color(0xFFE99A43), fontSize = 12.sp)
        }
        Spacer(Modifier.weight(1f))
        if (detail != null) {
            Text(detail, color = WeTheme.colorScheme.textSecondary, fontSize = 15.sp)
            Spacer(Modifier.size(6.dp))
        }
        Icon(painterResource(DesignR.drawable.ic_right_outlined), null,
            tint = WeTheme.colorScheme.textSecondary.copy(alpha = .6f), modifier = Modifier.size(18.dp))
    }
}

@Composable
private fun WalletDivider() {
    Spacer(Modifier.fillMaxWidth().padding(start = 60.dp).height(0.5.dp)
        .background(WeTheme.colorScheme.textSecondary.copy(alpha = .18f)))
}

@Composable
fun WalletSubScreen(
    title: String,
    description: String,
    onBack: () -> Unit
) {
    Column(Modifier
        .fillMaxSize()
        .background(WeTheme.colorScheme.background)) {
        WeTopAppBar(title = title, onBack = onBack)
        Column(
            Modifier
                .fillMaxWidth()
                .padding(12.dp)
                .clip(RoundedCornerShape(10.dp))
                .background(WeTheme.colorScheme.surface)
                .padding(28.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(
                painterResource(DesignR.drawable.ic_pay_logo_outlined), null,
                tint = Color(0xFF19A76F), modifier = Modifier.size(48.dp)
            )
            Spacer(Modifier.height(18.dp))
            Text(title, fontSize = 20.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(8.dp))
            Text(description, color = WeTheme.colorScheme.textSecondary, fontSize = 14.sp)
        }
    }
}
