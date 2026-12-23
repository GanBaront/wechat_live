package com.ganbaront.wechatlive.feature.settings.ui.about

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ganbaront.wechatlive.core.designsystem.R as DesignR
import com.ganbaront.wechatlive.feature.settings.R
import com.ganbaront.wechatlive.core.designsystem.components.appbar.topbar.WeTopAppBar
import com.ganbaront.wechatlive.core.designsystem.components.divider.WeDivider
import com.ganbaront.wechatlive.core.designsystem.components.menu.WeSettingItem
import com.ganbaront.wechatlive.core.designsystem.overscroll.rememberBouncedOverscrollEffect
import com.ganbaront.wechatlive.core.designsystem.theme.WeTheme
import com.ganbaront.wechatlive.core.util.appVersionName
import java.time.Year

@Composable
fun AboutScreen(onBack: () -> Unit) {
    Scaffold(
        topBar = {
            WeTopAppBar(
                containerColor = WeTheme.colorScheme.surface,
                onBack = onBack
            )
        },
        containerColor = WeTheme.colorScheme.surface
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(
                    state = rememberScrollState(),
                    overscrollEffect = rememberBouncedOverscrollEffect()
                )
        ) {
            Column(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                AboutHeader()
                Spacer(modifier = Modifier.height(40.dp))
                AboutActionList()
            }

            Spacer(
                modifier = Modifier
                    .weight(1f)
            )
            Spacer(
                modifier = Modifier
                    .height(50.dp)
            )

            AboutFooter()
        }
    }
}

@Composable
private fun AboutHeader() {
    val context = LocalContext.current
    val versionName = remember { context.appVersionName }

    Spacer(modifier = Modifier.height(40.dp))
    Image(
        painter = painterResource(id = DesignR.drawable.img_logo),
        contentDescription = "Logo",
        modifier = Modifier.size(60.dp)
    )
    Spacer(modifier = Modifier.height(22.dp))
    Text(
        text = stringResource(DesignR.string.app_name),
        style = TextStyle(
            fontSize = 17.sp,
            fontWeight = FontWeight.Bold,
            color = WeTheme.colorScheme.textPrimary
        )
    )
    Spacer(modifier = Modifier.height(4.dp))
    Text(
        text = "Version $versionName",
        style = TextStyle(
            fontSize = 15.sp,
            color = WeTheme.colorScheme.textSecondary
        )
    )
}

@Composable
private fun AboutActionList() {
    Column(modifier = Modifier.padding(horizontal = 24.dp)) {
        WeDivider()
        WeSettingItem(
            label = stringResource(R.string.about_features),
            onClick = {}
        )
        WeSettingItem(
            label = stringResource(R.string.about_feedback),
            onClick = {}
        )
        WeSettingItem(
            label = stringResource(R.string.about_update),
            onClick = {},
            showDivider = false
        )
        WeDivider()
    }
}

@Composable
private fun AboutFooter() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        HintText("提示：请在法律允许的范围内合规使用。")

        Spacer(modifier = Modifier.height(4.dp))

        HintText("腾讯公司 版权所有")
        Text(
            text = "Copyright © 2011-${Year.now().value} Tencent. All Rights Reserved.",
            color = Color.LightGray,
            fontSize = 10.sp,
            textAlign = TextAlign.Center
        )
    }
}

@Composable
private fun HintText(text: String) {
    Text(
        text = text,
        color = WeTheme.colorScheme.textSecondary,
        fontSize = 12.sp,
        textAlign = TextAlign.Center
    )
}
