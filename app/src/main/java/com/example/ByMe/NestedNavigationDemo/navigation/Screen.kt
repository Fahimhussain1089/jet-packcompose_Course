package com.example.ByMe.NestedNavigationDemo.navigation

const val DETAIL_ARGUMENT_KEY = "id"
const val DETAIL_ARGUMENT_KEY2 = "name"
const val ROOT_GRAPH_ROUTE = "root"
const val AUTH_GRAPH_ROUTE = "auth"
const val HOME_GRAPH_ROUTE = "home"
const val Texting = "Texting"

sealed class Screen(val route: String, val icDialogInfo: Int) {
    object Home : Screen(route = "home_screen", icDialogInfo = android.R.drawable.ic_dialog_info)
    object Detail : Screen(
        route = "detail_screen?id={id}&name={name}",
        icDialogInfo = android.R.drawable.ic_dialog_info
    ) {
        fun passNameAndId(
            id: Int = 0,
            name: String = "Stevdza-San"
        ): String {
            return "detail_screen?id=$id&name=$name"
        }
    }
    object Login : Screen(route = "login_screen", icDialogInfo = android.R.drawable.ic_dialog_info)
    object SignUp : Screen(route = "sign_up_screen", icDialogInfo = android.R.drawable.ic_dialog_info)
    object Texting : Screen("Texting_screen", icDialogInfo = android.R.drawable.ic_dialog_info)
    object Premium : Screen("Premium_screen", icDialogInfo = android.R.drawable.ic_dialog_email)
    object Sessions : Screen("Sessions_screen", icDialogInfo = android.R.drawable.ic_dialog_alert)
}