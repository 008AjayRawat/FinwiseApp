package com.android.finwise.ui.navigation

sealed class AppNavGraph(val graph: String) {
    object Launch : AppNavGraph("launch")
//    object SignIn : AppNavGraph("auth")
    object Home : AppNavGraph("home")
}