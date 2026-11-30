package com.jacqulin.gainly.feature.auth.signin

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
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Snackbar
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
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
import com.jacqulin.gainly.core.designsystem.theme.VeryLightGrayColor
import com.jacqulin.gainly.core.designsystem.theme.type.LocalCustomAuthTypography
import com.jacqulin.gainly.core.util.UiState
import com.jacqulin.gainly.core.util.auth.components.EmailTextField
import com.jacqulin.gainly.core.util.auth.components.GradientButton
import com.jacqulin.gainly.core.util.auth.components.PasswordTextField
import com.jacqulin.gainly.feature.auth.signin.model.SignInEffect
import com.jacqulin.gainly.feature.auth.signup.navigaion.SignUpRoute

@Composable
fun SignInScreen(
    navController: NavController,
    viewModel: SignInViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(Unit) {
        viewModel.effects.collect { effect ->
            when (effect) {
                is SignInEffect.ShowSnackbar ->  {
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
        SignInScreenContent(
            login = viewModel.login,
            password = viewModel.password,
            isLoading = uiState is UiState.Loading,
            onLoginChange = { viewModel.login = it },
            onPasswordChange = { viewModel.password = it },
            onSignInClick = {
                viewModel.signIn(
                    login = viewModel.login,
                    password = viewModel.password
                )
            },
            onRegisterClick = {
                navController.navigate(SignUpRoute)
            },
            modifier = Modifier.padding(innerPadding)
        )
    }
}

@Composable
fun SignInScreenContent(
    login: String,
    password: String,
    isLoading: Boolean,
    onLoginChange: (String) -> Unit,
    onPasswordChange: (String) -> Unit,
    onSignInClick: () -> Unit,
    onRegisterClick: () -> Unit,
    modifier: Modifier = Modifier
) {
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
                email = login,
                onEmailChange = onLoginChange,
                focusRequester = focusRequesterEmailTextField,
                onNext = {
                    focusRequesterPasswordTextField.requestFocus()
                }
            )

            Spacer(modifier = Modifier.height(8.dp))

            PasswordTextField(
                password = password,
                onPasswordChange = onPasswordChange,
                focusRequester = focusRequesterPasswordTextField
            )

            Spacer(modifier = Modifier.height(16.dp))

            GradientButton(
                text = "Login",
                onClick = onSignInClick,
                modifier = Modifier.fillMaxWidth(),
                enabled = !isLoading,
                isLoading = isLoading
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
                text = "Don't have an account?",
                style = LocalCustomAuthTypography.current.text
            )

            Spacer(modifier = Modifier.width(4.dp))

            Text(
                text = "Register",
                style = LocalCustomAuthTypography.current.urlText,
                modifier = Modifier.clickable {
                    onRegisterClick()
                }
            )
        }
    }
}
