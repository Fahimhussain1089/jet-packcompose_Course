package com.example.ByMe.AnimatedSplashScreenDemo.Navigation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.ByMe.AnimatedSplashScreenDemo.Screen.AnimatedSplashScreen
import com.example.ByMe.AnimatedSplashScreenDemo.Screen.Home
import com.example.ByMe.AnimatedSplashScreenDemo.Screen.Screen

@Composable
fun SetupNavGraph(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Screen.Splash.route
    ) {
        composable(route = Screen.Splash.route) {
            AnimatedSplashScreen(navController = navController)
        }
        composable(route = Screen.Home.route) {
            Box(modifier = Modifier.fillMaxSize())
        }
        composable(Screen.Home.route) {
            Home()
        }
    }
}