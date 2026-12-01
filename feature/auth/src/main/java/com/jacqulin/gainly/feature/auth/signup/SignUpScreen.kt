package com.jacqulin.gainly.feature.auth.signup

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Snackbar
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavController
import com.jacqulin.gainly.core.designsystem.R
import com.jacqulin.gainly.core.designsystem.theme.LightBlackTextColor
import com.jacqulin.gainly.core.designsystem.theme.ModalBottomSheetContainer
import com.jacqulin.gainly.core.designsystem.theme.VeryLightGrayColor
import com.jacqulin.gainly.core.designsystem.theme.type.LocalCustomAuthTypography
import com.jacqulin.gainly.core.util.auth.components.EmailTextField
import com.jacqulin.gainly.core.util.auth.components.GradientButton
import com.jacqulin.gainly.core.util.auth.components.PasswordTextField
import com.jacqulin.gainly.feature.auth.signin.navigation.SignInRoute
import com.jacqulin.gainly.feature.auth.signup.model.SignUpUiState
import com.jacqulin.gainly.feature.auth.signup.otp.OtpAction
import com.jacqulin.gainly.feature.auth.signup.otp.OtpScreenHost


@Composable
fun SignUpScreen(
    navController: NavController,
    viewModel: SignUpViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(Unit) {
        viewModel.effects.collect { effect ->
            when (effect) {
                is SignUpEffect.ShowSnackbar ->  {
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
        SignUpScreenContent(
            state = uiState,
            onEmailChange = viewModel::onEmailChange,
            onPasswordChange = viewModel::onPasswordChange,
            sendCodeToEmail = viewModel::sendCodeToEmail,
            onLoginClick = {
                navController.navigate(SignInRoute)
            },
            onDismissOtp = viewModel::onOtpDismiss,
            onOtpAction = viewModel::onOtpAction,
            modifier = Modifier.padding(innerPadding)
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SignUpScreenContent(
    state: SignUpUiState,
    onEmailChange: (String) -> Unit,
    onPasswordChange: (String) -> Unit,
    sendCodeToEmail: () -> Unit,
    onLoginClick: () -> Unit,
    onDismissOtp: () -> Unit,
    onOtpAction: (OtpAction) -> Unit,
    modifier: Modifier = Modifier
) {
    val modalBottomSheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    val focusRequesterEmailTextField = remember { FocusRequester() }
    val focusRequesterPasswordTextField = remember { FocusRequester() }

    Box(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Column(
            modifier = Modifier.align(Alignment.TopCenter),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(80.dp))

            Image(
                painter = painterResource(R.drawable.logo),
                contentDescription = null,
                modifier = Modifier.size(180.dp)
            )
        }

        Column(
            modifier = Modifier
                .align(Alignment.Center)
                .offset(y = 100.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            EmailTextField(
                email = state.email,
                onEmailChange = onEmailChange,
                focusRequester = focusRequesterEmailTextField,
                onNext = {
                    focusRequesterPasswordTextField.requestFocus()
                }
            )

            if (!state.isEmailValid) {
                Text(
                    text = "Используйте действительный адрес электронной почты",
                    style = LocalCustomAuthTypography.current.passwordInputHint,
                    modifier = Modifier.padding(top = 4.dp)
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            PasswordTextField(
                password = state.password,
                onPasswordChange = onPasswordChange,
                focusRequester = focusRequesterPasswordTextField
            )

            if (!state.isPasswordValid) {
                Text(
                    text = "Используйте алфавит и цифры",
                    style = LocalCustomAuthTypography.current.passwordInputHint,
                    modifier = Modifier.padding(top = 4.dp)
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            GradientButton(
                text = "Get code",
                onClick = { sendCodeToEmail() },
                modifier = Modifier.fillMaxWidth(),
                enabled = state.isFormValid && !state.isSendingCode,
                isLoading = state.isSendingCode
            )
        }

        Row(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .offset(y = (-30).dp)
                .padding(bottom = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Already have an account?",
                style = LocalCustomAuthTypography.current.text
            )

            Spacer(modifier = Modifier.width(4.dp))

            Text(
                text = "Login",
                style = LocalCustomAuthTypography.current.urlText,
                modifier = Modifier.clickable {
                    onLoginClick()
                }
            )
        }
    }

    if (state.isOtpVisible) {
        ModalBottomSheet(
            onDismissRequest = onDismissOtp,
            sheetState = modalBottomSheetState,
            containerColor = ModalBottomSheetContainer,
        ) {
            OtpScreenHost(
                otpState = state.otpState,
                onOtpAction = onOtpAction
            )
        }
    }
}