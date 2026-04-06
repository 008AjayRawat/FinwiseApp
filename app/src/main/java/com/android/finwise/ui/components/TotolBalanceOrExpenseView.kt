package com.android.finwise.ui.components

import androidx.annotation.DrawableRes
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.android.finwise.ui.theme.LettersAndIcons
import com.android.finwise.ui.theme.poppins

@Composable
fun TotalBalanceOrExpenseView(
    label: String,
    value: String,
    valueColor: Color,
    @DrawableRes resId: Int,
    modifier: Modifier = Modifier
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            MultiColorIcon(
                resId = resId,
                contentDescription = null
            )

            Spacer(modifier = Modifier.width(4.dp))

            Text(
                text = label,
                fontFamily = poppins,
                fontWeight = FontWeight.Normal,
                fontSize = 12.sp,
                color = LettersAndIcons,
            )
        }


        Text(
            text = value,
            fontFamily = poppins,
            fontWeight = FontWeight.SemiBold,
            color = valueColor,
            style = MaterialTheme.typography.titleLarge
        )


    }
}