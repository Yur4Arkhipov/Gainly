package com.jacquin.gainly.feature.profile.presentation.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.TextButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Snackbar
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.jacquin.gainly.feature.profile.presentation.model.accountsettings.AccountSettingsEffect
import com.jacquin.gainly.feature.profile.presentation.model.accountsettings.AccountSettingsEvent
import com.jacquin.gainly.feature.profile.presentation.model.accountsettings.AccountSettingsUiState
import com.jacquin.gainly.feature.profile.presentation.viewmodel.AccountSettingsViewModel
import com.jacqulin.gainly.core.designsystem.theme.LightBlackTextColor
import com.jacqulin.gainly.core.designsystem.theme.VeryLightGrayColor

@Composable
fun AccountSettingsScreenRoute(
    viewModel: AccountSettingsViewModel = hiltViewModel(),
    onBackClick: () -> Unit,
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(Unit) {
        viewModel.effects.collect { effect ->
            when (effect) {
                is AccountSettingsEffect.NavigateBack -> {
                    onBackClick()
                }

                is AccountSettingsEffect.ShowSnackbar ->  {
                    snackbarHostState.showSnackbar(
                        message = effect.message
                    )
                }
            }
        }
    }

    Scaffold(
        snackbarHost = {
            SnackbarHost(hostState = snackbarHostState) { data ->
                Snackbar(
                    snackbarData = data,
                    containerColor = VeryLightGrayColor,
                    contentColor = LightBlackTextColor,
                    shape = RoundedCornerShape(16.dp)
                )
            }
        }
    ) { innerPadding ->
        AccountSettingsScreen(
            state = state,
            modifier = Modifier.padding(innerPadding),
            onEvent = viewModel::onEvent
        )
    }
}

@Composable
fun AccountSettingsScreen(
    state: AccountSettingsUiState,
    modifier: Modifier = Modifier,
    onEvent: (AccountSettingsEvent) -> Unit
) {
    var showDeleteConfirmation by remember { mutableStateOf(false) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Текущий email: ${state.email}",
            style = MaterialTheme.typography.bodyLarge
        )

        Text(
            text = "Текущий username: ${state.username}",
            style = MaterialTheme.typography.bodyLarge
        )

        OutlinedTextField(
            value = state.newUsername,
            onValueChange = { newText ->
                onEvent(AccountSettingsEvent.OnUsernameChanged(newText))
            },
            label = { Text("Новое имя") },
            singleLine = true,
            isError = state.usernameError != null,
            supportingText = {
                state.usernameError?.let { error ->
                    Text(text = error)
                }
            },
            modifier = Modifier.fillMaxWidth()
        )

        Button(
            onClick = {
                onEvent(AccountSettingsEvent.OnSaveNewUsernameClicked(state.newUsername))
            },
            enabled = state.canSaveUsername,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Сохранить изменения")
        }

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = { showDeleteConfirmation = true },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Удалить аккаунт")
        }
    }

    if (showDeleteConfirmation) {
        AlertDialog(
            onDismissRequest = { showDeleteConfirmation = false },
            title = { Text("Удалить аккаунт?") },
            text = {
                Text("Аккаунт и связанные с ним данные будут удалены.")
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        showDeleteConfirmation = false
                        onEvent(AccountSettingsEvent.OnDeleteAccountClicked)
                    }
                ) {
                    Text("Удалить")
                }
            },
            dismissButton = {
                TextButton(onClick = { showDeleteConfirmation = false }) {
                    Text("Отмена")
                }
            }
        )
    }
}
