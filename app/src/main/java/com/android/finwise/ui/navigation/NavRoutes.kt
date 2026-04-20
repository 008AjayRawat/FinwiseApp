package com.android.finwise.ui.navigation

sealed class NavRoutes(val route: String) {
    object Splash : NavRoutes("splash")
    object Welcome : NavRoutes("welcome")
    object SignIn : NavRoutes("signin")
    object SignUp : NavRoutes("signup")
    object Home : NavRoutes("home")
    object Analysis : NavRoutes("analysis")
    object Transaction : NavRoutes("transaction")
    object Category : NavRoutes("category")
    object Profile : NavRoutes("profile")
}