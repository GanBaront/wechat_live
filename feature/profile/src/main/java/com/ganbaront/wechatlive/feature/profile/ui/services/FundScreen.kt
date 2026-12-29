package com.ganbaront.wechatlive.feature.profile.ui.services

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.ganbaront.wechatlive.core.designsystem.R as DesignR
import com.ganbaront.wechatlive.core.designsystem.components.appbar.topbar.WeTopAppBar
import com.ganbaront.wechatlive.feature.profile.R
import com.ganbaront.wechatlive.feature.profile.wallet.WalletViewModel
import com.ganbaront.wechatlive.feature.profile.wallet.WalletKind

private val Gold = Color(0xFFEAAF00)
private val Ink = Color(0xFF222222)
private val Muted = Color(0xFF858585)
private val Blue = Color(0xFF576D96)
private enum class FundAction(val title: String) {
    IN("转入零钱通"), OUT("转出零钱通"), SET("自定义零钱通余额")
}

@Composable
internal fun FundScreen(onBack: () -> Unit, onBills: () -> Unit) {
    val model: WalletViewModel = hiltViewModel()
    val state by model.state.collectAsState()
    var action by remember { mutableStateOf<FundAction?>(null) }
    var menu by remember { mutableStateOf(false) }
    var info by remember { mutableStateOf<String?>(null) }
    LaunchedEffect(model) { model.refreshInterest() }
    Column(Modifier.fillMaxSize().background(
        Brush.verticalGradient(listOf(Color(0xFFEAB600), Color(0xFFF5A900), Color(0xFFEAB600)))
    )) {
        WeTopAppBar(onBack = onBack, containerColor = Color.Transparent, contentColor = Color.White,
            actions = {
                Box {
                    Text("•••", Modifier.clickable { menu = true }.padding(12.dp), color = Color.White, fontSize = 20.sp)
                    DropdownMenu(expanded = menu, onDismissRequest = { menu = false }) {
                        DropdownMenuItem(text = { Text("自定义余额") }, onClick = { menu = false; action = FundAction.SET })
                        DropdownMenuItem(text = { Text("资金明细") }, onClick = { menu = false; onBills() })
                    }
                }
            })
        Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(horizontal = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally) {
            Spacer(Modifier.height(18.dp))
            Box(Modifier.size(42.dp).background(Color.White, CircleShape), contentAlignment = Alignment.Center) {
                Icon(painterResource(R.drawable.ic_wallet_gem), null, tint = Gold, modifier = Modifier.size(26.dp))
            }
            Spacer(Modifier.height(8.dp))
            Text("零钱通", color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.Bold)
            Text("♧  本地模拟收益  ›", Modifier.clickable { info = "本地演示采用固定年化收益率 0.87%，按完整自然日累计。" }
                .padding(12.dp), color = Color.White, fontSize = 14.sp)
            Spacer(Modifier.height(8.dp))
            Column(Modifier.fillMaxWidth().background(Color(0xFFFAFAFA), RoundedCornerShape(10.dp)),
                horizontalAlignment = Alignment.CenterHorizontally) {
                Text("收益与转出规则  ›", Modifier.fillMaxWidth().background(Color(0xFFF5F5F5))
                    .clickable { info = "转入从零钱扣除，转出退回零钱。收益按本地演示规则计算。" }
                    .padding(12.dp), color = Color(0xFFEF963B), fontSize = 14.sp,
                    textAlign = androidx.compose.ui.text.style.TextAlign.Center)
                Spacer(Modifier.height(32.dp))
                Text("账户余额", color = Ink, fontSize = 15.sp)
                Text("¥ ${formatWalletAmount(state.fundBalance)}",
                    Modifier.clickable { action = FundAction.SET }.padding(6.dp),
                    color = Ink, fontSize = 32.sp, fontWeight = FontWeight.Bold)
                Text("资金明细", Modifier.clickable(onClick = onBills).padding(6.dp), color = Blue, fontSize = 14.sp)
                Spacer(Modifier.height(24.dp))
                Row(Modifier.fillMaxWidth().padding(horizontal = 12.dp), horizontalArrangement = Arrangement.SpaceEvenly) {
                    FundMetric("7日年化收益率", "0.87%", "演示利率", Modifier.weight(1f))
                    Box(Modifier.width(1.dp).height(58.dp).background(Color(0xFFDDDDDD)))
                    FundMetric("累计收益", "¥${formatWalletAmount(state.totalInterest)}",
                        "昨日 ¥${formatWalletAmount(state.yesterdayInterest)}", Modifier.weight(1f))
                }
                Spacer(Modifier.height(28.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(14.dp)) {
                    FundButton("转出", Color(0xFFECECEC), Gold) { action = FundAction.OUT }
                    FundButton("转入", Gold, Color.White) { action = FundAction.IN }
                }
                Spacer(Modifier.height(20.dp))
                Text("◷  设置定时转入  ›", Modifier.clickable { info = "当前仅支持手动转入。" }.padding(10.dp),
                    color = Muted, fontSize = 14.sp)
                Spacer(Modifier.height(14.dp))
            }
            Spacer(Modifier.height(14.dp))
            Text("更多产品", Modifier.align(Alignment.Start), color = Color.White, fontSize = 15.sp)
            Spacer(Modifier.height(8.dp))
            Column(Modifier.fillMaxWidth().background(Color(0xFFFAFAFA), RoundedCornerShape(10.dp)).padding(16.dp)) {
                Text("◈  理财通", color = Ink, fontSize = 17.sp)
                FundProduct("活期理财", "转出最快秒到账", "收益率")
                FundProduct("定期理财", "追求更高收益", "最高收益率")
            }
            Text("了解零钱通   ›       常见问题   ›",
                Modifier.clickable { info = "零钱通为本地虚拟余额演示，不涉及真实投资。" }.padding(18.dp),
                color = Color.White, fontSize = 14.sp)
        }
    }
    action?.let { selected ->
        FundAmountDialog(selected, onDismiss = { action = null }) { amount ->
            val error = when (selected) {
                FundAction.IN -> model.moveFund(amount, true)
                FundAction.OUT -> model.moveFund(amount, false)
                FundAction.SET -> model.setFundBalance(amount)
            }
            if (error == null) action = null
            error
        }
    }
    info?.let { message ->
        AlertDialog(onDismissRequest = { info = null }, title = { Text("零钱通") }, text = { Text(message) },
            confirmButton = { TextButton(onClick = { info = null }) { Text("知道了") } })
    }
}

@Composable
private fun FundMetric(title: String, value: String, note: String, modifier: Modifier) {
    Column(modifier, horizontalAlignment = Alignment.CenterHorizontally) {
        Text(title, color = Muted, fontSize = 12.sp)
        Text(value, color = Ink, fontSize = 20.sp, fontWeight = FontWeight.Medium)
        Text(note, color = Muted, fontSize = 11.sp)
    }
}

@Composable
private fun FundButton(label: String, background: Color, foreground: Color, onClick: () -> Unit) {
    Box(Modifier.width(110.dp).height(46.dp).background(background, RoundedCornerShape(8.dp))
        .clickable(onClick = onClick), contentAlignment = Alignment.Center) {
        Text(label, color = foreground, fontSize = 17.sp, fontWeight = FontWeight.Medium)
    }
}

@Composable
private fun FundProduct(title: String, subtitle: String, rate: String) {
    Spacer(Modifier.height(10.dp))
    Spacer(Modifier.fillMaxWidth().height(0.5.dp).background(Color(0xFFDDDDDD)))
    Row(Modifier.fillMaxWidth().padding(top = 10.dp), horizontalArrangement = Arrangement.SpaceBetween) {
        Column {
            Text(title, color = Ink, fontSize = 15.sp)
            Text(subtitle, color = Muted, fontSize = 12.sp)
        }
        Column(horizontalAlignment = Alignment.End) {
            Text(rate, color = Muted, fontSize = 12.sp)
        }
    }
}

@Composable
private fun FundAmountDialog(action: FundAction, onDismiss: () -> Unit, submit: (String) -> String?) {
    var amount by remember { mutableStateOf("") }
    var error by remember { mutableStateOf<String?>(null) }
    AlertDialog(onDismissRequest = onDismiss, title = { Text(action.title) },
        text = {
            Column {
                DemoNotice()
                OutlinedTextField(amount, { amount = it }, label = { Text("金额（元）") },
                    singleLine = true, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal))
                error?.let { Text(it, color = Color.Red) }
            }
        },
        confirmButton = { TextButton(onClick = { error = submit(amount) }) { Text("确认") } },
        dismissButton = { TextButton(onClick = onDismiss) { Text("取消") } })
}
