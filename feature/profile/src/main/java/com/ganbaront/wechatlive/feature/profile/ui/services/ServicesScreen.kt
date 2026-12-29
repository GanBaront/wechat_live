package com.ganbaront.wechatlive.feature.profile.ui.services

import androidx.annotation.DrawableRes
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.Composable
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.ganbaront.wechatlive.feature.profile.wallet.WalletViewModel
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ganbaront.wechatlive.core.designsystem.components.appbar.topbar.WeTopAppBar
import com.ganbaront.wechatlive.core.designsystem.theme.WeTheme
import com.ganbaront.wechatlive.feature.profile.R
import com.ganbaront.wechatlive.core.designsystem.R as DesignR

@Composable
fun ServicesScreen(
    onBack: () -> Unit,
    onPaymentCode: () -> Unit,
    onWallet: () -> Unit,
    onBills: () -> Unit
) {
    val wallet: WalletViewModel = hiltViewModel()
    val state by wallet.state.collectAsState()
    Scaffold(
        topBar = {
            WeTopAppBar(
                title = stringResource(R.string.services_title),
                onBack = onBack,
                actions = {
                    IconButton(
                        DesignR.drawable.ic_more_outlined,
                        description = stringResource(R.string.services_more)
                    )
                }
            )
        },
        containerColor = WeTheme.colorScheme.background
    ) { innerPadding ->
        Column(
            Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 8.dp, vertical = 10.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                Modifier
                    .fillMaxWidth()
                    .height(140.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(Color(0xFF26AA68))
                    .padding(vertical = 6.dp),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                HeroService(
                    title = stringResource(R.string.services_payments),
                    icon = R.drawable.ic_pay_vendor,
                    onClick = onPaymentCode
                )
                HeroService(
                    title = stringResource(R.string.services_wallet),
                    subtitle = "¥" + formatWalletAmount(state.balance),
                    icon = R.drawable.ic_wallet,
                    onClick = onWallet
                )
            }

            ServiceCard(stringResource(R.string.service_category_finance)) {
                SmallService(stringResource(R.string.service_category_credit), R.drawable.ic_service_credit)
            }
            ServiceCard(stringResource(R.string.services_life)) {
                SmallService(stringResource(R.string.service_category_city), R.drawable.ic_service_city)
                SmallService(stringResource(R.string.service_category_health), R.drawable.ic_service_health)
            }
            ServiceCard(stringResource(R.string.services_transport)) {
                SmallService(stringResource(R.string.service_category_ride), R.drawable.ic_service_ride)
                SmallService(stringResource(R.string.services_tickets), R.drawable.ic_services_travel)
                SmallService(stringResource(R.string.service_category_discount), R.drawable.ic_service_discount)
                SmallService(stringResource(R.string.services_hotels), R.drawable.ic_services_hotel)
            }
            ServiceCard(stringResource(R.string.service_category_shopping)) {
                SmallService(stringResource(R.string.service_category_food), R.drawable.ic_service_food)
                SmallService(stringResource(R.string.service_category_movie), R.drawable.ic_service_movie)
            }
        }
    }
}

@Composable
private fun HeroService(
    title: String,
    subtitle: String? = null,
    @DrawableRes icon: Int,
    onClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxHeight()
            .aspectRatio(1f)
            .clip(RoundedCornerShape(8.dp))
            .clickable(
                role = Role.Button,
                onClickLabel = title,
                onClick = onClick
            ),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Spacer(Modifier.height(20.dp))
        Icon(
            painter = painterResource(icon),
            contentDescription = null,
            tint = Color.White,
            modifier = Modifier.size(36.dp)
        )
        Spacer(Modifier.height(8.dp))
        Text(
            text = title,
            color = Color.White,
            fontSize = 17.sp
        )
        Text(
            text = subtitle ?: "",
            color = Color.White.copy(alpha = .42f),
            fontSize = 12.sp,
            letterSpacing = 1.sp
        )
    }
}

@Composable
private fun ServiceCard(
    title: String,
    content: @Composable RowScope.() -> Unit
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .height(156.dp),
        shape = RoundedCornerShape(8.dp),
        color = WeTheme.colorScheme.surface
    ) {
        Column(
            modifier = Modifier.padding(start = 10.dp, top = 14.dp, end = 10.dp)
        ) {
            Text(
                text = title,
                modifier = Modifier.padding(start = 5.dp),
                color = WeTheme.colorScheme.textSecondary,
                fontSize = 15.sp
            )
            Spacer(Modifier.height(10.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Start,
                verticalAlignment = Alignment.CenterVertically,
                content = content
            )
        }
    }
}

@Composable
private fun SmallService(
    title: String,
    @DrawableRes icon: Int,
    onClick: (() -> Unit)? = null
) {
    Column(
        modifier = Modifier
            .width(74.dp)
            .height(103.dp)
            .clip(RoundedCornerShape(8.dp))
            .then(if (onClick != null) Modifier.clickable(role = Role.Button, onClick = onClick) else Modifier)
            .padding(horizontal = 4.dp, vertical = 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Icon(
            painter = painterResource(icon),
            contentDescription = null,
            tint = if (icon == R.drawable.ic_services_travel || icon == R.drawable.ic_services_hotel) Color(0xFF00B956) else Color.Unspecified,
            modifier = Modifier.size(28.dp)
        )
        Spacer(Modifier.height(12.dp))
        Text(
            text = title,
            color = WeTheme.colorScheme.textPrimary,
            fontSize = 14.sp,
            lineHeight = 18.sp,
            textAlign = TextAlign.Center,
            maxLines = 2
        )
    }
}
