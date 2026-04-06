package com.android.finwise.ui.components

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PaintingStyle.Companion.Stroke
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.android.finwise.R
import com.android.finwise.presentation.model.SavingInfo
import com.android.finwise.presentation.model.SummaryItem
import com.android.finwise.ui.theme.LettersAndIcons
import com.android.finwise.ui.theme.MainGreen
import com.android.finwise.ui.theme.OceanBlue
import com.android.finwise.ui.theme.White
import com.android.finwise.ui.theme.poppins

@Preview
@Composable
fun SavingAndExpenseSummaryCard(
//    savingInfo: SavingInfo,
//    expenseInfo: SummaryItem,
//    revenue: SummaryItem,
    modifier: Modifier = Modifier
) {

    Card(
        modifier = modifier
            .fillMaxWidth()
            .height(150.dp),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(
            containerColor = MainGreen
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            SavingSection(
                savingsInfo = SavingInfo(
                    title = "Savings on goals",
                    progress = 0.5f
                )
            )

            VerticalDivider(
                modifier = Modifier.padding(start = 10.dp, end = 10.dp),
                thickness = 2.dp,
                color = White
            )

            SummarySection()

        }
    }
}

@Composable
fun SavingSection(
    savingsInfo: SavingInfo
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            contentAlignment = Alignment.Center
        ) {

            // Background Circle
            Canvas(modifier = Modifier.size(70.dp)) {
                drawArc(
                    color = White,
                    startAngle = 0f,
                    sweepAngle = 360f,
                    useCenter = false,
                    style = Stroke(width = 4.dp.toPx(), cap = StrokeCap.Round)
                )
            }

            // Progress Arc
            Canvas(modifier = Modifier.size(70.dp)) {
                drawArc(
                    color = OceanBlue, // blue progress
                    startAngle = -90f,
                    sweepAngle = 360 * savingsInfo.progress,
                    useCenter = false,
                    style = Stroke(width = 4.dp.toPx(), cap = StrokeCap.Round)
                )
            }

            // Center Icon
            MultiColorIcon(
                resId = R.drawable.ic_car,
                contentDescription = null
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = savingsInfo.title,
            textAlign = TextAlign.Center,
            fontFamily = poppins,
            fontWeight = FontWeight.Normal,
            fontSize = 12.sp,
            color = LettersAndIcons

        )
    }
}

@Composable
fun SummarySection() {
    Column {

        SummaryItem(
            label = "Revenue Last Week",
            value = "$4.000.00",
            valueColor = LettersAndIcons,
            icon = R.drawable.ic_salary
        )

        HorizontalDivider(
            modifier = Modifier.padding(top = 10.dp, bottom = 10.dp),
            thickness = 2.dp,
            color = White
        )

        SummaryItem(
            label = "Food Last Week",
            value = "-$100.00",
            valueColor = OceanBlue,
            icon = R.drawable.ic_food
        )

    }
}

@Composable
fun SummaryItem(
    label: String,
    value: String,
    valueColor: Color,
    @DrawableRes icon: Int
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        MultiColorIcon(
            resId = icon,
            modifier = Modifier.size(28.dp),
            contentDescription = null
        )

        Spacer(modifier = Modifier.width(10.dp))

        Column {

            Text(
                text = label,
                color = LettersAndIcons,
                fontFamily = poppins,
                fontWeight = FontWeight.Normal,
                fontSize = 12.sp
            )

            Text(
                text = value,
                color = valueColor,
                fontFamily = poppins,
                fontWeight = FontWeight.SemiBold,
                fontSize = 14.sp
            )

        }


    }
}