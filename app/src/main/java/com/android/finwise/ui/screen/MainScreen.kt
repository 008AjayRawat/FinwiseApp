package com.android.finwise.ui.screen

import android.annotation.SuppressLint
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.android.finwise.ui.components.AppBottomBar
import com.android.finwise.ui.navigation.NavRoutes
import com.android.finwise.ui.navigation.getCurrentTab
import com.android.finwise.ui.screen.analysis.AnalysisScreen
import com.android.finwise.ui.screen.home.HomeScreen
import com.android.finwise.ui.screen.transaction.TransactionScreen

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun MainScreen() {

    val navController = rememberNavController()

    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    Scaffold(
        bottomBar = {
            AppBottomBar(
                selectedTab = getCurrentTab(currentRoute),
                onTabSelected = { tab ->
                    navController.navigate(tab.route) {
                        launchSingleTop = true
                        restoreState = true
                        popUpTo(navController.graph.startDestinationId) { saveState = true }
                    }
                }
            )
        }
    ) { paddingValues ->

        NavHost(
            navController = navController,
            startDestination = NavRoutes.Home.route,
        ) {

            // Home Screen
            composable(route = NavRoutes.Home.route) {
                HomeScreen()
            }

            // AnalysisScreen()
            composable(route = NavRoutes.Analysis.route) {
                AnalysisScreen()
            }

            // Transaction Screen
            composable(route = NavRoutes.Transaction.route) {
                TransactionScreen()
            }

        }
    }
}