package com.android.finwise.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.android.finwise.presentation.state.LaunchUiState
import com.android.finwise.ui.screen.launch.AuthScreen
import com.android.finwise.ui.screen.launch.SplashScreen

@Composable
fun AppNavHost() {

    // Initialize the NavController to manage navigation between different screens in the app
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = NavRoutes.Splash.route
    ) {

        //Splash Screen
        composable(route = NavRoutes.Splash.route) {
            SplashScreen {
                navController.navigate(NavRoutes.Auth.route) {
                    popUpTo(NavRoutes.Splash.route) {
                        inclusive = true
                    }
                }
            }
        }

        //Auth Screen
        composable(route = NavRoutes.Auth.route) {
            AuthScreen(state = LaunchUiState()) { }
        }
    }

}