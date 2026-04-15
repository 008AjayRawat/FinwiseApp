package com.android.finwise.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.navigation
import androidx.navigation.compose.rememberNavController
import com.android.finwise.presentation.launch.state.LaunchUiState
import com.android.finwise.ui.screen.MainScreen
import com.android.finwise.ui.screen.auth.AuthScreen
import com.android.finwise.ui.screen.auth.SignUpScreenRoute
import com.android.finwise.ui.screen.launch.WelcomScreen
import com.android.finwise.ui.screen.launch.SplashScreen


@Composable
fun RootNavGraph() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = AppNavGraph.Launch.graph
    ) {

        //Root Graph for Launch related screens (Splash, Welcome, Auth)
        navigation(
            route = AppNavGraph.Launch.graph,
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

            composable(route = NavRoutes.Welcome.route) {
                WelcomScreen(state = LaunchUiState()) {
                    navController.navigate(NavRoutes.Auth.route) {
                        popUpTo(NavRoutes.Welcome.route) {
                            inclusive = true
                        }
                    }
                }
            }

            composable(route = NavRoutes.Auth.route) {
                AuthScreen(
                    onLogInClick = {
                        navController.navigate(NavRoutes.Home.route) {
                            popUpTo(AppNavGraph.Launch.graph) {
                                inclusive = true
                            }
                        }
                    },
                    onSignUpClick = {
                        navController.navigate(NavRoutes.SignUp.route)
                    }
                )
            }

            composable(route = NavRoutes.SignUp.route) {
                SignUpScreenRoute(
                    onSignUpSuccess = {
                        navController.navigate(NavRoutes.Home.route) {
                            popUpTo(AppNavGraph.Launch.graph) {
                                inclusive = true
                            }
                        }
                    }
                )
            }
        }


        //Root Graph for Home related screens
        composable(route = AppNavGraph.Home.graph) {
            MainScreen()
        }
    }
}