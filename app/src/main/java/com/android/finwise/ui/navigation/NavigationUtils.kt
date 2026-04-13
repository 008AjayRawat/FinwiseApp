package com.android.finwise.ui.navigation

import com.android.finwise.presentation.model.BottomTab

fun getCurrentTab(route: String?): BottomTab {
    return when (route) {
        BottomTab.Home.route -> BottomTab.Home
        BottomTab.Analysis.route -> BottomTab.Analysis
        BottomTab.Transaction.route -> BottomTab.Transaction
        BottomTab.Category.route -> BottomTab.Category
        BottomTab.Profile.route -> BottomTab.Profile
        else -> BottomTab.Home
    }
}