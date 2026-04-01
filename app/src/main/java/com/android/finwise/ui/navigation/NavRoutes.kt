package com.android.finwise.ui.navigation

sealed class NavRoutes(val route: String) {
    object Splash : NavRoutes("splash")
    object Welcome : NavRoutes("welcome")
    object Auth : NavRoutes("auth")
    object Home: NavRoutes("home")
}