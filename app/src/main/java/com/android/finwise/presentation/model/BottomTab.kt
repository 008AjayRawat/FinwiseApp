package com.android.finwise.presentation.model

import com.android.finwise.R

enum class BottomTab(
    val route: String,
    val icon: Int
) {
    Home("Home", R.drawable.ic_home),
    Analysis("Analysis", R.drawable.ic_analysis),
    Transaction("Transaction", R.drawable.ic_transactions),
    Category("Category", R.drawable.ic_category),
    Profile("Profile", R.drawable.ic_profile)
}