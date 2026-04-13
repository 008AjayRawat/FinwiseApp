package com.android.finwise.ui.navigation

sealed class NavRoutes(val route: String) {
    object Splash : NavRoutes("splash")
    object Welcome : NavRoutes("welcome")
    object Auth : NavRoutes("auth")
    object SignUp : NavRoutes("signup")
    object Home : NavRoutes("home")
    object Analysis : NavRoutes("analysis")
    object Transaction : NavRoutes("transaction")
    object Category : NavRoutes("category")
    object Profile : NavRoutes("profile")
}