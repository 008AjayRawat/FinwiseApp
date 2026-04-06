package com.android.finwise.ui.screen

import android.annotation.SuppressLint
import androidx.compose.material3.Scaffold
import androidx.compose.material3.ScaffoldDefaults
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.android.finwise.presentation.model.BottomTab
import com.android.finwise.ui.components.AppBottomBar
import com.android.finwise.ui.navigation.NavRoutes
import com.android.finwise.ui.screen.home.HomeScreen

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun MainScreen() {

    val navController = rememberNavController()

    Scaffold(
        bottomBar = {
            AppBottomBar(
                selectedTab = BottomTab.Home,
                onTabSelected = {}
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

        }
    }
}