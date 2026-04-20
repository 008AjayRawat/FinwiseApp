package com.android.finwise.ui.screen.launch

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.android.finwise.presentation.launch.effect.WelcomeEffect
import com.android.finwise.presentation.launch.intent.WelcomeIntent
import com.android.finwise.presentation.launch.viewmodel.WelcomeViewModel
import com.android.finwise.ui.components.FinWiseLogo
import com.android.finwise.ui.components.PrimaryButton
import com.android.finwise.ui.components.SecondaryButton
import com.android.finwise.ui.theme.LettersAndIcons
import com.android.finwise.ui.theme.PrimaryGreen
import com.android.finwise.ui.theme.lightGreenBackground

@Composable
fun WelcomeScreenRoute(
    viewModel: WelcomeViewModel = hiltViewModel(),
    onNavigateToLogIn: () -> Unit,
    onNavigateToSignUp: () -> Unit,
    onNavigateToForgotPassword: () -> Unit
) {

    LaunchedEffect(Unit) {
        viewModel.effect.collect { effect ->
            when (effect) {
                is WelcomeEffect.NavigateToLogin -> onNavigateToLogIn()

                is WelcomeEffect.NavigateToSignUp -> onNavigateToSignUp()

                is WelcomeEffect.NavigateToSignUpForgotPassword -> onNavigateToForgotPassword()

                is WelcomeEffect.ShowError -> {
                    // Handle error, e.g., show a Toast or Snackbar
                }

            }
        }
    }

    WelcomeScreen(
        onIntent = viewModel::onEvent
    )
}

@Composable
fun WelcomeScreen(
    onIntent: (WelcomeIntent) -> Unit
) {

    Box(
        modifier = Modifier.fillMaxSize()
    ) {
        // Start from center (Splash position)
        val logoOffsetY = remember { Animatable(200F) }

        LaunchedEffect(Unit) {
            logoOffsetY.animateTo(
                targetValue = 0F, // Move to top
                animationSpec = tween(
                    durationMillis = 1200,
                    easing = FastOutSlowInEasing
                ) // Add a slight delay to make the transition smoother
            )
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(lightGreenBackground)
                .padding(24.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            FinWiseLogo(
                iconTint = PrimaryGreen,
                iconSize = 120.dp,
                textColor = PrimaryGreen,
                textSize = 52.sp,
                modifier = Modifier.offset {
                    IntOffset(
                        x = 0,
                        y = logoOffsetY.value.toInt()
                    )
                }
            )

            Text(
                text = "Lorem ipsum dolor sit amet, consectetur adipiscing elit, sed do eiusmod.",
                color = LettersAndIcons,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .fillMaxWidth(0.9f)
            )

            Spacer(modifier = Modifier.height(42.dp))

            PrimaryButton(
                text = "Log In",
                onClick = { onIntent(WelcomeIntent.OnLoginClick) },
                modifier = Modifier
                    .width(210.dp)
                    .height(45.dp)
            )

            Spacer(modifier = Modifier.height(12.dp))

            SecondaryButton(
                text = "Sign Up",
                onClick = { onIntent(WelcomeIntent.OnSignUpClick) },
                modifier = Modifier
                    .width(210.dp)
                    .height(45.dp)
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = "Forget Password?",
                color = LettersAndIcons,
                textAlign = TextAlign.Center,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.clickable {
                    onIntent(WelcomeIntent.OnForgotPasswordClick)
                }
            )

        }

    }

}