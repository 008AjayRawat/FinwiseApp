package com.android.finwise.ui.screen.auth

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.android.finwise.presentation.auth.effect.SignUpEffect
import com.android.finwise.presentation.auth.intent.SignUpIntent
import com.android.finwise.presentation.auth.state.SignUpUiState
import com.android.finwise.presentation.auth.viewmodel.SignUpViewModel
import com.android.finwise.ui.components.AppScreenCurvedBackground
import com.android.finwise.ui.components.AppTextField
import com.android.finwise.ui.components.PasswordTextField
import com.android.finwise.ui.components.PrimaryButton
import com.android.finwise.ui.theme.LettersAndIcons
import com.android.finwise.ui.theme.PrimaryGreen
import com.android.finwise.ui.theme.poppins


@Composable
fun SignUpScreenRoute(
    viewModel: SignUpViewModel = hiltViewModel(),
    onNavigateToHome: () -> Unit
) {

    val state by viewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.effect.collect { effect ->
            when (effect) {
                is SignUpEffect.NavigateToHome -> onNavigateToHome()
                is SignUpEffect.ShowError -> {
                    // Handle error, e.g., show a Toast or Snackbar
                }
            }
        }
    }

    SignUpScreen(
        state = state,
        onIntent = viewModel::onEvent
    )
}

@Composable
fun SignUpScreen(
    state: SignUpUiState,
    onIntent: (SignUpIntent) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(color = PrimaryGreen)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Create Account",
            style = MaterialTheme.typography.headlineMedium,
            fontFamily = poppins,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.padding(top = 70.dp)
        )

        Spacer(modifier = Modifier.height(65.dp))

        AppScreenCurvedBackground {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(start = 24.dp, end = 24.dp, top = 60.dp, bottom = 60.dp),
            ) {

                AppTextField(
                    label = "Full name",
                    value = state.fullName,
                    placeholder = "example@example.com",
                    onValueChange = {
                        onIntent(SignUpIntent.OnFullNameChange(it))
                    }
                )

                Spacer(modifier = Modifier.height(20.dp))

                AppTextField(
                    label = "Email",
                    value = state.email,
                    placeholder = "example@example.com",
                    onValueChange = {
                        onIntent(SignUpIntent.OnEmailChange(it))
                    }
                )

                Spacer(modifier = Modifier.height(20.dp))

                AppTextField(
                    label = "Mobile Number",
                    value = state.mobile,
                    placeholder = "+ 123 456 789",
                    onValueChange = {
                        onIntent(SignUpIntent.OnMobileChange(it))
                    }
                )

                Spacer(modifier = Modifier.height(20.dp))

                AppTextField(
                    label = "Date of birth",
                    value = state.dob,
                    placeholder = "DD / MM /YYY",
                    onValueChange = {
                        onIntent(SignUpIntent.OnDobChange(it))
                    }
                )

                Spacer(modifier = Modifier.height(20.dp))

                PasswordTextField(
                    label = "Password",
                    value = state.password,
                    placeholder = "● ● ● ● ● ● ● ●",
                    isPasswordVisible = state.showPassword,
                    onValueChange = {
                        onIntent(SignUpIntent.OnPasswordChange(it))
                    },
                    onTogglePasswordVisibility = {}
                )

                Spacer(modifier = Modifier.height(20.dp))

                PasswordTextField(
                    label = "Confirm Password",
                    value = state.confirmPassword,
                    placeholder = "● ● ● ● ● ● ● ●",
                    isPasswordVisible = state.showPassword,
                    onValueChange = {
                        onIntent(SignUpIntent.OnConfirmPasswordChange(it))
                    },
                    onTogglePasswordVisibility = {}
                )

                Spacer(modifier = Modifier.height(20.dp))

                Text(
                    text = buildAnnotatedString {
                        append("By continuing, you agree to ")
                        withStyle(
                            style = SpanStyle(
                                fontWeight = FontWeight.SemiBold
                            )
                        ) {
                            append("Terms of Use")
                        }

                        append(" and ")

                        withStyle(
                            style = SpanStyle(
                                fontWeight = FontWeight.SemiBold
                            )
                        ) {
                            append("Privacy Policy.")
                        }

                    },
                    color = LettersAndIcons,
                    textAlign = TextAlign.Center,
                    modifier = Modifier
                        .width(250.dp)
                        .align(Alignment.CenterHorizontally),
                    fontSize = 12.sp,
                    lineHeight = 14.sp
                )

                Spacer(modifier = Modifier.height(20.dp))

                PrimaryButton(
                    text = "Sign Up",
                    onClick = { onIntent.invoke(SignUpIntent.OnSignUpClick) },
                    modifier = Modifier
                        .width(210.dp)
                        .height(45.dp)
                        .align(Alignment.CenterHorizontally)
                )

            }
        }

    }
}