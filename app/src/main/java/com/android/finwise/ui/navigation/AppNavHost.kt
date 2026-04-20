package com.android.finwise.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.navigation
import androidx.navigation.compose.rememberNavController
import com.android.finwise.ui.screen.MainScreen
import com.android.finwise.ui.screen.auth.SignInScreenRoute
import com.android.finwise.ui.screen.auth.SignUpScreenRoute
import com.android.finwise.ui.screen.launch.SplashScreen
import com.android.finwise.ui.screen.launch.WelcomeScreenRoute


@Composable
fun RootNavGraph() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = AppNavGraph.Launch.graph
    ) {

        //Root Graph for Launch related screens (Splash, Welcome, SignIn, Signup)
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
                WelcomeScreenRoute(
                    onNavigateToLogIn = {
                        navController.navigate(NavRoutes.SignIn.route) {
                            popUpTo(NavRoutes.Welcome.route) {
                                inclusive = true
                            }
                        }
                    },
                    onNavigateToSignUp = {
                        navController.navigate(NavRoutes.SignUp.route) {
                            popUpTo(NavRoutes.Welcome.route) {
                                inclusive = true
                            }
                        }
                    },
                    onNavigateToForgotPassword = {
                        // Handle forgot password navigation
                    },
                )

            }

            composable(route = NavRoutes.SignIn.route) {
                SignInScreenRoute(
                    onNavigateToHome = {
                        navController.navigate(NavRoutes.Home.route) {
                            popUpTo(AppNavGraph.Launch.graph) {
                                inclusive = true
                            }
                        }
                    },
                    onNavigateToSignUp = {
                        navController.navigate(NavRoutes.SignUp.route)
                    },
                    onNavigateToForgetPassword = {}
                )
            }

            composable(route = NavRoutes.SignUp.route) {
                SignUpScreenRoute(
                    onNavigateToHome = {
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