package com.ganbaront.wechatlive.feature.profile.ui.services

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.ui.graphics.Color
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.ganbaront.wechatlive.core.designsystem.components.appbar.topbar.WeTopAppBar
import com.ganbaront.wechatlive.core.designsystem.theme.WeTheme
import com.ganbaront.wechatlive.feature.profile.wallet.WalletEntry
import com.ganbaront.wechatlive.feature.profile.wallet.WalletKind
import com.ganbaront.wechatlive.feature.profile.wallet.WalletViewModel
import java.time.Instant
import java.time.ZoneId
import java.time.format.DateTimeFormatter

internal fun formatWalletAmount(cents: Long): String {
    val magnitude = kotlin.math.abs(cents)
    return "${magnitude / 100}.${(magnitude % 100).toString().padStart(2, '0')}"
}

private val WalletKind.label: String
    get() = when (this) {
        WalletKind.FUND_IN -> "零钱转入零钱通"
        WalletKind.FUND_OUT -> "零钱通转出"
        WalletKind.FUND_ADJUSTMENT -> "调整零钱通余额"
        WalletKind.FUND_INTEREST -> "零钱通演示收益"
            WalletKind.ADJUSTMENT -> "调整模拟余额"
        WalletKind.TRANSFER_OUT -> "模拟转账"
        WalletKind.TRANSFER_IN -> "模拟收款"
        WalletKind.RED_PACKET_OUT -> "发出模拟红包"
        WalletKind.RED_PACKET_IN -> "收到模拟红包"
    }

private enum class WalletAction(val label: String, val kind: WalletKind? = null) {
    SET_BALANCE("自定义模拟余额"),
    RECHARGE("模拟充值"),
    WITHDRAW("模拟提现"),
    SEND("模拟转账", WalletKind.TRANSFER_OUT),
    RECEIVE("模拟收款", WalletKind.TRANSFER_IN),
    SEND_RED("发出模拟红包", WalletKind.RED_PACKET_OUT),
    RECEIVE_RED("模拟收到红包", WalletKind.RED_PACKET_IN)
}

@Composable
internal fun WalletBalanceScreen(onBack: () -> Unit, onBills: () -> Unit) {
    val viewModel: WalletViewModel = hiltViewModel()
    val state by viewModel.state.collectAsState()
    var action by remember { mutableStateOf<WalletAction?>(null) }
    var showHelp by remember { mutableStateOf(false) }

    Column(Modifier.fillMaxSize().background(WeTheme.colorScheme.surface)) {
        WeTopAppBar(onBack = onBack, containerColor = WeTheme.colorScheme.surface, actions = {
            Text("零钱明细", Modifier.clickable(onClick = onBills).padding(8.dp),
                color = WeTheme.colorScheme.textPrimary, fontSize = 16.sp)
        })
        BoxWithConstraints(Modifier.fillMaxSize()) {
            val compact = maxHeight < 480.dp
            Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(horizontal = 20.dp),
                horizontalAlignment = Alignment.CenterHorizontally) {
                Spacer(Modifier.height(if (compact) 24.dp else 48.dp))
                Box(Modifier.size(54.dp).background(Color(0xFFF8BE00), CircleShape),
                    contentAlignment = Alignment.Center) {
                    Text("¥", color = Color.White, fontSize = 30.sp, fontWeight = FontWeight.Bold)
                }
                Spacer(Modifier.height(36.dp))
                Text("我的零钱", fontSize = 16.sp, color = WeTheme.colorScheme.textPrimary)
                Spacer(Modifier.height(18.dp))
                Text("¥ ${formatWalletAmount(state.balance)}", Modifier.clickable { action = WalletAction.SET_BALANCE },
                    fontSize = 38.sp, fontWeight = FontWeight.Bold, color = WeTheme.colorScheme.textPrimary)
                Spacer(Modifier.height(18.dp))
                Text("转入零钱通，能赚又能花 ›", color = Color(0xFFEF963B), fontSize = 15.sp)
                Spacer(Modifier.height(if (compact) 36.dp else 260.dp))
                WalletBalanceButton("充值", Color(0xFF00BC61), Color.White) { action = WalletAction.RECHARGE }
                Spacer(Modifier.height(16.dp))
                WalletBalanceButton("提现", Color(0xFFEBEBEB), Color(0xFF171717)) { action = WalletAction.WITHDRAW }
                Spacer(Modifier.height(48.dp))
                Text("常见问题", Modifier.clickable { showHelp = true }.padding(12.dp),
                    color = Color(0xFF576D96), fontSize = 14.sp)
                Spacer(Modifier.height(20.dp))
            }
        }
    }
    action?.let { selected ->
        WalletActionDialog(selected, onDismiss = { action = null }) { amount, counterparty ->
            val error = when (selected) {
                WalletAction.RECHARGE -> viewModel.adjustBalance(amount, true)
                WalletAction.WITHDRAW -> viewModel.adjustBalance(amount, false)
                WalletAction.SET_BALANCE -> viewModel.setBalance(amount)
                else -> viewModel.record(requireNotNull(selected.kind), amount, counterparty)
            }
            if (error == null) action = null
            error
        }
    }
    if (showHelp) {
        AlertDialog(onDismissRequest = { showHelp = false }, title = { Text("常见问题") },
            text = {
                Column {
                    DemoNotice()
                    Text("点击余额可设置本地虚拟余额。")
                    TextButton(onClick = { showHelp = false; action = WalletAction.SET_BALANCE }) { Text("自定义余额") }
                    WalletAction.entries.filter { it.kind != null }.forEach { item ->
                        TextButton(onClick = { showHelp = false; action = item }) { Text(item.label) }
                    }
                }
            },
            confirmButton = { TextButton(onClick = { showHelp = false }) { Text("关闭") } })
    }
}

@Composable
private fun WalletBalanceButton(label: String, background: Color, foreground: Color, onClick: () -> Unit) {
    Box(Modifier.width(184.dp).height(48.dp).background(background, RoundedCornerShape(8.dp))
        .clickable(onClick = onClick), contentAlignment = Alignment.Center) {
        Text(label, color = foreground, fontSize = 16.sp, fontWeight = FontWeight.Medium)
    }
}

@Composable
private fun WalletMenuItem(label: String, onClick: () -> Unit) {
    Text(
        label,
        Modifier.fillMaxWidth().clickable(onClick = onClick).padding(horizontal = 18.dp, vertical = 15.dp),
        color = WeTheme.colorScheme.textPrimary,
        fontSize = 16.sp
    )
}

@Composable
private fun WalletActionDialog(
    action: WalletAction,
    onDismiss: () -> Unit,
    onSubmit: (String, String) -> String?
) {
    var amount by remember { mutableStateOf("") }
    var counterparty by remember { mutableStateOf("") }
    var error by remember { mutableStateOf<String?>(null) }
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(action.label) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                DemoNotice()
                OutlinedTextField(
                    value = amount, onValueChange = { amount = it }, label = { Text("金额（元）") },
                    singleLine = true, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal)
                )
                if (action.kind != null) {
                    OutlinedTextField(
                        value = counterparty, onValueChange = { counterparty = it },
                        label = { Text("模拟对方名称") }, singleLine = true
                    )
                }
                error?.let { Text(it, color = androidx.compose.material3.MaterialTheme.colorScheme.error) }
            }
        },
        confirmButton = { TextButton(onClick = { error = onSubmit(amount, counterparty) }) { Text("确认演示") } },
        dismissButton = { TextButton(onClick = onDismiss) { Text("取消") } }
    )
}

@Composable
internal fun DemoNotice() {
    Text("模拟演示 · 仅本地虚拟金额，不涉及真实支付", fontSize = 13.sp,
        color = WeTheme.colorScheme.textSecondary)
}

@Composable
internal fun WalletBillsScreen(onBack: () -> Unit) {
    val viewModel: WalletViewModel = hiltViewModel()
    val state by viewModel.state.collectAsState()
    Column(Modifier.fillMaxSize().background(WeTheme.colorScheme.background)) {
        WeTopAppBar(title = "本地模拟账单", onBack = onBack)
        Column(
            Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            DemoNotice()
            if (state.entries.isEmpty()) {
                Text("暂无模拟账单", color = WeTheme.colorScheme.textSecondary)
            }
            state.entries.forEach { entry -> WalletBillRow(entry) }
        }
    }
}

@Composable
private fun WalletBillRow(entry: WalletEntry) {
    val pending = entry.kind == WalletKind.RED_PACKET_IN && !entry.claimed
    val outgoing = entry.kind == WalletKind.TRANSFER_OUT || entry.kind == WalletKind.RED_PACKET_OUT ||
        (entry.kind == WalletKind.ADJUSTMENT && entry.amount < 0)
    val sign = if (pending) "" else if (outgoing) "−" else "+"
    val date = remember(entry.timestamp) {
        DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm").withZone(ZoneId.systemDefault())
            .format(Instant.ofEpochMilli(entry.timestamp))
    }
    Row(
        Modifier.fillMaxWidth().background(WeTheme.colorScheme.surface, RoundedCornerShape(10.dp)).padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(Modifier.weight(1f)) {
            Text(entry.kind.label, fontWeight = FontWeight.Medium, color = WeTheme.colorScheme.textPrimary)
            Text(listOf(entry.counterparty, date, if (pending) "待领取" else "已记账")
                .filter { it.isNotBlank() }.joinToString(" · "), fontSize = 12.sp,
                color = WeTheme.colorScheme.textSecondary)
        }
        Text("${sign}¥${formatWalletAmount(entry.amount)}", color = WeTheme.colorScheme.textPrimary)
    }
}
