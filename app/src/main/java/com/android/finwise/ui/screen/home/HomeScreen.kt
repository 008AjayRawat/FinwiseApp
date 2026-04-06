package com.android.finwise.ui.screen.home

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.android.finwise.R
import com.android.finwise.domain.model.Transaction
import com.android.finwise.presentation.model.AppProgressBarUiState
import com.android.finwise.presentation.model.TransactionFilter
import com.android.finwise.ui.components.AppProgressBar
import com.android.finwise.ui.components.AppScreenCurvedBackground
import com.android.finwise.ui.components.MultiColorIcon
import com.android.finwise.ui.components.SavingAndExpenseSummaryCard
import com.android.finwise.ui.components.TotalBalanceOrExpenseView
import com.android.finwise.ui.components.TransactionItem
import com.android.finwise.ui.theme.LettersAndIcons
import com.android.finwise.ui.theme.LightGreen
import com.android.finwise.ui.theme.MainGreen
import com.android.finwise.ui.theme.OceanBlue
import com.android.finwise.ui.theme.poppins

@Preview
@Composable
fun HomeScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(color = MainGreen)
            .padding(WindowInsets.statusBars.asPaddingValues())
    ) {

        HomeScreenTopBar(
            modifier = Modifier
                .padding(start = 28.dp, end = 28.dp, top = 24.dp)
        )

        LazyColumn {
            item {
                Column(
                    modifier = Modifier
                        .padding(start = 28.dp, end = 28.dp, top = 40.dp)
                ) {

                    HomeScreenBalanceView()

                    Spacer(modifier = Modifier.height(20.dp))

                    AppProgressBar(
                        AppProgressBarUiState(
                            progress = 0.3f,
                            amount = "$1,187.40",
                        )
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    HomeScreenExpenseSummaryInfo()

                }
            }

            item {
                Spacer(modifier = Modifier.height(30.dp))

                AppScreenCurvedBackground(
                    modifier = Modifier.fillParentMaxHeight()
                ) {

                    SavingAndExpenseSummaryCard(
                        modifier = Modifier.padding(20.dp)
                    )

                    HomeScreenTabs(
                        selectedTab = TransactionFilter.MONTHLY,
                        onSelectedTab = {},
                        modifier = Modifier.padding(
                            start = 20.dp,
                            end = 20.dp
                        )
                    )

                    Spacer(modifier = Modifier.height(20.dp))

                    dummyTransactions.forEach { item ->
                        Box(
                            modifier = Modifier.padding(
                                start = 20.dp, end = 20.dp, bottom = 20.dp
                            )
                        ) {
                            TransactionItem(item)
                        }
                    }

                    Spacer(modifier = Modifier.height(30.dp))

                }
            }

        }
    }
}

@Composable
fun HomeScreenTopBar(
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,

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

@Composable
fun HomeScreenExpenseSummaryInfo() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 5.dp, end = 5.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center
    ) {
        MultiColorIcon(
            resId = R.drawable.ic_home_expense_checkbox,
            contentDescription = null
        )

        Spacer(modifier = Modifier.width(10.dp))

        Text(
            text = "30% of your expenses, looks good.",
            fontFamily = poppins,
            fontWeight = FontWeight.Normal,
            fontSize = 14.sp,
            color = LettersAndIcons,
        )

    }
}

@Composable
fun HomeScreenTabs(
    selectedTab: TransactionFilter,
    onSelectedTab: (TransactionFilter) -> Unit,
    modifier: Modifier = Modifier
) {

    val tabs = listOf(
        TransactionFilter.DAILY,
        TransactionFilter.WEEKLY,
        TransactionFilter.MONTHLY
    )

    Row(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(24.dp))
            .background(LightGreen)
            .padding(8.dp),

        ) {

        tabs.forEach { tab ->

            val isSelected = tab == selectedTab

            Box(
                modifier = Modifier
                    .weight(1F)
                    .clip(RoundedCornerShape(24.dp))
                    .clickable { onSelectedTab(tab) }
                    .background(
                        if (isSelected) MainGreen
                        else Color.Transparent
                    )
                    .padding(vertical = 12.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = tab.name.lowercase().replaceFirstChar { it.uppercase() },
                    color = if (isSelected) Color.Black else Color.DarkGray,
                    fontFamily = poppins,
                    fontWeight = FontWeight.Normal,
                    fontSize = 14.sp
                )

            }
        }


    }

}

val dummyTransactions = listOf(
    Transaction(
        title = "Salary",
        amount = "$4.000,00",
        type = "Salary",
        date = "18:27 - April 30",
        isPositive = true
    ),
    Transaction(
        title = "Groceries",
        amount = "-$100,00",
        type = "Groceries",
        date = "18:27 - April 30",
        isPositive = false
    ),
    Transaction(
        title = "Rent",
        amount = "-$674,40",
        type = "Rent",
        date = "18:27 - April 30",
        isPositive = false
    )
)

