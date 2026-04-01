package com.android.finwise.ui.screen.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Divider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.android.finwise.R
import com.android.finwise.domain.model.AppProgressBarUiState
import com.android.finwise.ui.components.AppProgressBar
import com.android.finwise.ui.components.MultiColorIcon
import com.android.finwise.ui.components.TotalBalanceOrExpenseView
import com.android.finwise.ui.theme.LettersAndIcons
import com.android.finwise.ui.theme.OceanBlue
import com.android.finwise.ui.theme.PrimaryGreen

@Preview
@Composable
fun HomeScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(color = PrimaryGreen)
            .padding(
                WindowInsets.statusBars.asPaddingValues()
            )
            .padding(start = 36.dp, end = 36.dp, top = 24.dp)

    ) {
        HomeScreenTopBar()

        Spacer(modifier = Modifier.height(40.dp))

        HomeScreenBalanceView()

        Spacer(modifier = Modifier.height(20.dp))

        AppProgressBar(
            AppProgressBarUiState(
                progress = 0.5f,
                amount = "$1,187.40",
            )
        )
    }
}

@Composable
fun HomeScreenTopBar() {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column {
            Text(
                text = "Hi, Welcome Back",
                color = LettersAndIcons,
                fontWeight = FontWeight.SemiBold,
                style = MaterialTheme.typography.headlineSmall
            )

            Text(
                text = "Good Morning",
                color = LettersAndIcons,
                fontWeight = FontWeight.SemiBold,
                style = MaterialTheme.typography.titleSmall
            )

        }

        MultiColorIcon(resId = R.drawable.ic_home_notification)
    }
}

@Composable
fun HomeScreenBalanceView() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 12.dp, end = 12.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically

    ) {
        TotalBalanceOrExpenseView(
            label = "Total Balance",
            value = "$7,783.00",
            valueColor = Color.White,
            resId = R.drawable.ic_total_balance
        )

        VerticalDivider(
            modifier = Modifier.height(42.dp),
            thickness = 1.dp,
            color = Color.White
        )

        TotalBalanceOrExpenseView(
            label = "Total Expense",
            value = "-$1.187.40",
            valueColor = OceanBlue,
            resId = R.drawable.ic_total_expense
        )
    }
}

