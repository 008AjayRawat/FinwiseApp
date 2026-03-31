package com.android.finwise.ui.navigation

sealed class NavRoutes(val route: String) {
    object Splash : NavRoutes("splash")
    object Auth : NavRoutes("auth")
}