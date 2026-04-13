package com.android.finwise.presentation.model

import com.android.finwise.R
import com.android.finwise.ui.navigation.NavRoutes

enum class BottomTab(
    val route: String,
    val icon: Int
) {
    Home(NavRoutes.Home.route, R.drawable.ic_home),
    Analysis(NavRoutes.Analysis.route, R.drawable.ic_analysis),
    Transaction(NavRoutes.Transaction.route, R.drawable.ic_transactions),
    Category(NavRoutes.Category.route, R.drawable.ic_category),
    Profile(NavRoutes.Profile.route, R.drawable.ic_profile)
}