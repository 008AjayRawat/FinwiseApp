package com.android.finwise.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.android.finwise.presentation.model.AppProgressBarUiState
import com.android.finwise.ui.theme.poppins

@Composable
fun AppProgressBar(
    state: AppProgressBarUiState,
    modifier: Modifier = Modifier
) {
    val backgroundColor = Color(0xFFF1FFF3) // light green/gray
    val progressColor = Color(0xFF052223)   // dark teal

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(30.dp)
            .clip(RoundedCornerShape(50))
            .background(backgroundColor)
    ) {

        // Progress layer
        Box(
            modifier = Modifier
                .fillMaxHeight()
                .fillMaxWidth(state.progress)
                .clip(RoundedCornerShape(50))
                .background(progressColor)
        )

        // Text layer
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            // Left text (inside progress)
            Text(
                text = "${(state.progress * 100).toInt()}%",
                color = Color.White,
                fontSize = 12.sp,
                fontFamily = poppins,
                fontWeight = FontWeight.Normal
            )

            Spacer(modifier = Modifier.weight(1f))

            // Right text
            Text(
                text = state.amount,
                color = Color(0xFF0B2E2A),
                fontSize = 13.sp,
                fontFamily = poppins,
                fontStyle = FontStyle.Italic,
                fontWeight = FontWeight.Medium
            )
        }
    }
}