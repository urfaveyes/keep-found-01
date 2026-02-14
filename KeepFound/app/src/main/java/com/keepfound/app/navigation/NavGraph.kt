package com.keepfound.app.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.keepfound.app.ui.screens.*
import com.keepfound.app.viewmodel.KeepFoundViewModel

@Composable
fun KeepFoundNavGraph(
    navController: NavHostController,
    viewModel: KeepFoundViewModel,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = Screen.Home.route,
        modifier = modifier
    ) {
        composable(Screen.Home.route) {
            HomeScreen(navController = navController, viewModel = viewModel)
        }
        
        composable(Screen.AddItem.route) {
            AddItemScreen(navController = navController, viewModel = viewModel)
        }
        
        composable(Screen.Vault.route) {
            VaultScreen(navController = navController, viewModel = viewModel)
        }
        
        composable(Screen.Search.route) {
            SearchScreen(navController = navController, viewModel = viewModel)
        }
        
        composable(Screen.Settings.route) {
            SettingsScreen(navController = navController, viewModel = viewModel)
        }
        
        composable(
            route = Screen.Detail.route,
            arguments = listOf(navArgument("itemId") { type = NavType.IntType })
        ) { backStackEntry ->
            val itemId = backStackEntry.arguments?.getInt("itemId") ?: return@composable
            DetailScreen(itemId = itemId, navController = navController, viewModel = viewModel)
        }
    }
}
