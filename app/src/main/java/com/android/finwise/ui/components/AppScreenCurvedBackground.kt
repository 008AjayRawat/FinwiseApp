package com.android.finwise.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.android.finwise.ui.theme.lightGreenBackground

@Composable
fun AppScreenCurvedBackground(
    content: @Composable () -> Unit
) {
    Surface(
        modifier = Modifier
            .fillMaxSize(),
        color = lightGreenBackground,
        shape = RoundedCornerShape(topStart = 50.dp, topEnd = 50.dp),
        shadowElevation = 4.dp
    ) {
        Column {
            content()
        }
    }
}