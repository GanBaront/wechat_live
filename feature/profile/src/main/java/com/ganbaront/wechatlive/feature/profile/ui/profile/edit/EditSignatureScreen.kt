package com.ganbaront.wechatlive.feature.profile.ui.profile.edit

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.ganbaront.wechatlive.core.designsystem.R as DesignR
import com.ganbaront.wechatlive.feature.profile.R
import com.ganbaront.wechatlive.core.designsystem.components.appbar.topbar.WeTopAppBar
import com.ganbaront.wechatlive.core.designsystem.components.button.ButtonSize
import com.ganbaront.wechatlive.core.designsystem.components.button.WeButton
import com.ganbaront.wechatlive.core.designsystem.components.input.WeInput
import com.ganbaront.wechatlive.core.designsystem.theme.WeTheme
import com.ganbaront.wechatlive.feature.profile.ui.profile.ProfileEventEffect
import com.ganbaront.wechatlive.feature.profile.ui.profile.ProfileField
import com.ganbaront.wechatlive.feature.profile.ui.profile.ProfileViewModel

@Composable
fun EditSignatureScreen(
    onBack: () -> Unit,
    viewModel: ProfileViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    var signature by remember { mutableStateOf("") }
    LaunchedEffect(uiState.profile) {
        uiState.profile?.signature?.let { signature = it }
    }

    ProfileEventEffect(viewModel, onBack)

    Scaffold(
        topBar = {
            WeTopAppBar(
                title = stringResource(R.string.me_edit_bio),
                onBack = onBack
            ) {
                WeButton(
                    text = stringResource(DesignR.string.action_save),
                    size = ButtonSize.Small,
                    enabled = signature != uiState.profile?.signature
                ) {
                    viewModel.updateField(ProfileField.Signature(signature))
                }
            }
        },
        containerColor = WeTheme.colorScheme.background
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .padding(horizontal = 16.dp, vertical = 8.dp)
        ) {
            WeInput(
                value = signature,
                maxLength = 30,
                singleLine = false
            ) {
                signature = it
            }
        }
    }
}
