package com.android.finwise.ui.screen.launch

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.android.finwise.ui.components.FinWiseLogo
import com.android.finwise.ui.theme.DarkGreenBlack
import com.android.finwise.ui.theme.PrimaryGreen
import com.android.finwise.ui.theme.White
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(
    onNavigateToAuth: () -> Unit
) {

    LaunchedEffect(Unit) {
        delay(2000)
        onNavigateToAuth()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(PrimaryGreen),
        contentAlignment = Alignment.Center
    ) {
        FinWiseLogo(
            iconTint = DarkGreenBlack,
            iconSize = 120.dp,
            textColor = White,
            textSize = 52.sp
        )
    }
}