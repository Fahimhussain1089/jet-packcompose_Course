package com.example.ByMe.NestedNavigationDemo.navigation


import androidx.compose.ui.unit.dp
import androidx.navigation.*
import androidx.navigation.compose.composable
import com.example.ByMe.NestedNavigationDemo.screens.BottomNavScreen
import com.example.ByMe.NestedNavigationDemo.screens.DetailScreen
import com.example.ByMe.NestedNavigationDemo.screens.HomeScreen
import com.example.ByMe.NestedNavigationDemo.screens.TextingScreen


fun NavGraphBuilder.homeNavGraph(
    navController: NavHostController
) {
    navigation(
        startDestination = Screen.Home.route,
        route = HOME_GRAPH_ROUTE
    ) {
        composable(
            route = Screen.Home.route
        ) {
            HomeScreen(navController = navController)
        }
        composable(
            route = Screen.Detail.route,
            arguments = listOf(
                navArgument(DETAIL_ARGUMENT_KEY) {
                    type = NavType.IntType
                    defaultValue = 0
                },
                navArgument(DETAIL_ARGUMENT_KEY2) {
                    type = NavType.StringType
                    defaultValue = "Stevdza-San"
                }
            )
        ) {
            DetailScreen(navController = navController)
        }

        composable(
            route = Screen.Texting.route
        ) {
            TextingScreen(navController = navController) // Removed padding parameter
           // BottomNavScreen()
        }
    }
}