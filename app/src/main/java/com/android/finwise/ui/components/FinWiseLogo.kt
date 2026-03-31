package com.android.finwise.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import com.android.finwise.R
import com.android.finwise.ui.theme.poppins

@Composable
fun FinWiseLogo(
    iconTint: Color,
    iconSize: Dp,
    textColor: Color,
    textSize: TextUnit,
    modifier: Modifier = Modifier
) {

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
    ) {

        Icon(
            painter = painterResource(R.drawable.ic_app_logo),
            contentDescription = null,
            tint = iconTint,
            modifier = Modifier.size(iconSize)
        )

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = "FinWise",
            style = MaterialTheme.typography.headlineLarge,
            color = textColor,
            fontSize = textSize,
            fontWeight = FontWeight.SemiBold,
            fontFamily = poppins,
        )


    }


}