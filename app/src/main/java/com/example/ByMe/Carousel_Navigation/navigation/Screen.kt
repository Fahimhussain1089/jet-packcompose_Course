package com.example.ByMe.Carousel_Navigation.navigation


sealed class Screen(val route: String) {
    object Welcome : Screen(route = "welcome_screen")
    object Home : Screen(route = "home_screen")
}