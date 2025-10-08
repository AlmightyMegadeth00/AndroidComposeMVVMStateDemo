package com.dkessler.composemvvmstatedemo.ui

import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.dkessler.composemvvmstatedemo.ui.presentation.ListItemScreen
import com.dkessler.composemvvmstatedemo.ui.presentation.MainScreen

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun NavigationStack(modifier: Modifier, navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = NavigationScreens.MainScreen.route
    ) {
        composable(route = NavigationScreens.MainScreen.route) {
            MainScreen(navHostController = navController, modifier = modifier)
        }
        composable(
            route = NavigationScreens.ListItemScreen.route + "/{demoItemId}",
            arguments = listOf(
                navArgument("demoItemId") {
                    type = NavType.IntType
                    nullable = false
                }
            )
        ) { backStackEntry ->
            val demoId = backStackEntry.arguments?.getInt("demoItemId") ?: 0
            ListItemScreen(navHostController = navController, modifier =modifier, demoId)
        }
    }
}