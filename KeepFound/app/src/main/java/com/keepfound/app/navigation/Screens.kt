package com.keepfound.app.navigation

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object AddItem : Screen("add_item")
    object Detail : Screen("detail/{itemId}") {
        fun createRoute(itemId: Int) = "detail/$itemId"
    }
    object Vault : Screen("vault")
    object Search : Screen("search")
    object Settings : Screen("settings")
}
