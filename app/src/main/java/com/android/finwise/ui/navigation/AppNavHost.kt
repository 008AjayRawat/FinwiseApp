package com.android.finwise.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.android.finwise.presentation.state.LaunchUiState
import com.android.finwise.ui.screen.auth.AuthScreen
import com.android.finwise.ui.screen.home.HomeScreen
import com.android.finwise.ui.screen.launch.WelcomScreen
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
                navController.navigate(NavRoutes.Welcome.route) {
                    popUpTo(NavRoutes.Splash.route) {
                        inclusive = true
                    }
                }
            }
        }

        //Welcome Screen
        composable(route = NavRoutes.Welcome.route) {
            WelcomScreen(state = LaunchUiState()) {
                navController.navigate(NavRoutes.Auth.route)
            }
        }

        //Auth Screen
        composable(route = NavRoutes.Auth.route) {
            AuthScreen(
                onLogInClick = {
                    navController.navigate(NavRoutes.Home.route)
                },
                onSignUpnClick = {
                    navController.navigate(NavRoutes.Home.route)
                }
            )
        }

        //Home Screen
        composable(route = NavRoutes.Home.route) {
            HomeScreen()
        }

    }

}