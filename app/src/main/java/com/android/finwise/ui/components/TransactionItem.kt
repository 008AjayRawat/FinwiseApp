package com.android.finwise.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.android.finwise.R
import com.android.finwise.domain.model.Transaction
import com.android.finwise.ui.theme.LettersAndIcons
import com.android.finwise.ui.theme.MainGreen
import com.android.finwise.ui.theme.OceanBlue
import com.android.finwise.ui.theme.poppins

@Composable
fun TransactionItem(item: Transaction) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {

        // SECTION 1 (Icon + Title + Date)
        Row(
            modifier = Modifier.weight(1f),
            verticalAlignment = Alignment.CenterVertically
        ) {

            MultiColorIcon(
                resId = R.drawable.ic_salary_with_bkg,
                modifier = Modifier.size(48.dp),
                contentDescription = null
            )

            Spacer(modifier = Modifier.width(10.dp))

            Column {
                Text(
                    text = item.title,
                    fontFamily = poppins,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 13.sp,
                    maxLines = 1,
                    color = LettersAndIcons
                )

                Text(
                    text = item.date,
                    fontFamily = poppins,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 11.sp,
                    color = OceanBlue,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            }
        }

        // Divider
        VerticalDivider(
            thickness = 1.dp,
            color = MainGreen,
            modifier = Modifier
                .height(40.dp)
                .padding(horizontal = 12.dp)
        )

        // SECTION 2 (Type)
        Box(
            modifier = Modifier.weight(0.5f),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = item.type,
                fontFamily = poppins,
                fontWeight = FontWeight.Normal,
                fontSize = 12.sp,
                textAlign = TextAlign.Center,
                maxLines = 1,
                color = LettersAndIcons
            )
        }

        // Divider
        VerticalDivider(
            thickness = 1.dp,
            color = MainGreen,
            modifier = Modifier
                .height(40.dp)
                .padding(horizontal = 12.dp)
        )

        // SECTION 3 (Amount)
        Box(
            modifier = Modifier.weight(0.5f),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = item.amount,
                fontFamily = poppins,
                fontWeight = FontWeight.SemiBold,
                fontSize = 12.sp,
                textAlign = TextAlign.Center,
                maxLines = 1,
                color = if (item.isPositive) LettersAndIcons else OceanBlue
            )
        }
    }
}