package com.android.finwise.ui.navigation

sealed class AppNavGraph(val graph: String) {
    object Launch : AppNavGraph("launch")
//    object Auth : AppNavGraph("auth")
    object Home : AppNavGraph("home")
}