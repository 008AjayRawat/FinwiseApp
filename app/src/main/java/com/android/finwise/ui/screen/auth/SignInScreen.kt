package com.android.finwise.ui.screen.auth

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.android.finwise.R
import com.android.finwise.presentation.auth.effect.SignInEffect
import com.android.finwise.presentation.auth.intent.SignInIntent
import com.android.finwise.presentation.auth.state.SignInUiState
import com.android.finwise.presentation.auth.viewmodel.SignInViewModel
import com.android.finwise.ui.components.AppScreenCurvedBackground
import com.android.finwise.ui.components.AppTextField
import com.android.finwise.ui.components.PasswordTextField
import com.android.finwise.ui.components.PrimaryButton
import com.android.finwise.ui.components.SecondaryButton
import com.android.finwise.ui.theme.LettersAndIcons
import com.android.finwise.ui.theme.OceanBlue
import com.android.finwise.ui.theme.PrimaryGreen
import com.android.finwise.ui.theme.poppins


@Composable
fun SignInScreenRoute(
    viewModel: SignInViewModel = hiltViewModel(),
    onNavigateToHome: () -> Unit,
    onNavigateToSignUp: () -> Unit,
    onNavigateToForgetPassword: () -> Unit
) {

    val state by viewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.effect.collect { effect ->
            when (effect) {
                is SignInEffect.NavigateToHome -> onNavigateToHome()

                is SignInEffect.NavigateToSignUp -> onNavigateToSignUp()

                is SignInEffect.NavigateToForgotPassword -> onNavigateToForgetPassword()

                is SignInEffect.ShowError -> {
                    // Handle error, e.g., show a Toast or Snackbar
                }
            }
        }
    }

    SignInScreen(
        state = state,
        onIntent = viewModel::onEvent,
    )
}

@Composable
fun SignInScreen(
    state: SignInUiState,
    onIntent: (event: SignInIntent) -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(color = PrimaryGreen)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(
            text = "Welcome",
            style = MaterialTheme.typography.headlineMedium,
            fontFamily = poppins,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.padding(top = 70.dp)
        )

        Spacer(modifier = Modifier.height(65.dp))

        AppScreenCurvedBackground(
            modifier = Modifier.weight(1f)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(start = 24.dp, end = 24.dp, top = 60.dp, bottom = 60.dp)
            ) {

                AppTextField(
                    label = "Username Or Email",
                    value = state.userNameOrEmail,
                    placeholder = "example@example.com",
                    onValueChange = {
                        onIntent(SignInIntent.OnUserNameOrEmailChange(it))
                    }
                )

                Spacer(modifier = Modifier.height(20.dp))

                PasswordTextField(
                    label = "Password",
                    value = state.password,
                    placeholder = "● ● ● ● ● ● ● ●",
                    isPasswordVisible = state.showPassword,
                    onValueChange = {
                        onIntent(SignInIntent.OnPasswordChange(it))
                    },
                    onTogglePasswordVisibility = {
                        onIntent(SignInIntent.OnShowPasswordToggle(state.showPassword.not()))
                    }
                )

                Spacer(modifier = Modifier.height(60.dp))

                PrimaryButton(
                    text = "Log In",
                    onClick = { onIntent(SignInIntent.OnLoginClick) },
                    modifier = Modifier
                        .width(210.dp)
                        .height(45.dp)
                        .align(Alignment.CenterHorizontally)
                )

                Spacer(modifier = Modifier.height(15.dp))

                Text(
                    text = "Forget Password?",
                    color = LettersAndIcons,
                    textAlign = TextAlign.Center,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier
                        .align(Alignment.CenterHorizontally)
                        .clickable {
                            onIntent(SignInIntent.OnForgotPasswordClick)
                        }
                )

                Spacer(modifier = Modifier.height(15.dp))

                SecondaryButton(
                    text = "Sign Up",
                    onClick = { onIntent(SignInIntent.OnSignUpClick) },
                    modifier = Modifier
                        .width(210.dp)
                        .height(45.dp)
                        .align(Alignment.CenterHorizontally)
                )

                Spacer(modifier = Modifier.height(24.dp))

                Text(
                    text = buildAnnotatedString {
                        append("Use ")

                        withStyle(
                            style = SpanStyle(
                                color = OceanBlue,
                                fontWeight = FontWeight.SemiBold
                            )
                        ) {
                            append("Fingerprint")
                        }

                        append(" to access")

                    },
                    color = LettersAndIcons,
                    textAlign = TextAlign.Center,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier
                        .align(Alignment.CenterHorizontally)
                        .clickable {}
                )

                Spacer(modifier = Modifier.height(24.dp))

                Text(
                    text = "or sign up with",
                    color = LettersAndIcons,
                    textAlign = TextAlign.Center,
                    fontWeight = FontWeight.Light,
                    modifier = Modifier.align(Alignment.CenterHorizontally)
                )

                Spacer(modifier = Modifier.height(15.dp))

                Row(
                    modifier = Modifier.align(Alignment.CenterHorizontally)
                ) {

                    Icon(
                        painter = painterResource(R.drawable.ic_facebook_signup),
                        contentDescription = null
                    )

                    Spacer(modifier = Modifier.width(15.dp))

                    Icon(
                        painter = painterResource(R.drawable.ic_google_sigup),
                        contentDescription = null
                    )
                }

                Spacer(modifier = Modifier.height(20.dp))

                Text(
                    text = buildAnnotatedString {
                        append("Don’t have an account? ")
                        withStyle(
                            style = SpanStyle(
                                color = OceanBlue
                            )
                        ) {
                            append("Sign Up")
                        }

                    },
                    color = LettersAndIcons,
                    fontWeight = FontWeight.Light,
                    fontSize = 13.sp,
                    modifier = Modifier.align(Alignment.CenterHorizontally)
                )

            }
        }
    }
}

