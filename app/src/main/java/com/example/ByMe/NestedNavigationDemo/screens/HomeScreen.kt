package com.example.ByMe.NestedNavigationDemo.screens


import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text


import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.ByMe.NestedNavigationDemo.navigation.AUTH_GRAPH_ROUTE
import com.example.ByMe.NestedNavigationDemo.navigation.Screen
import com.example.ByMe.NestedNavigationDemo.navigation.Texting


@Composable
fun HomeScreen(
    navController: NavController
) {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            modifier = Modifier.clickable {
                navController.navigate(
                    route = Screen.Detail.passNameAndId(
                        id = 11,
                        name = "John"
                    )
                )
            },
            text = "Home",
            color = MaterialTheme.colorScheme.primary, // Use a specific color from ColorScheme
            style = MaterialTheme.typography.bodySmall, // Apply the bodySmall TextStyle
            fontWeight = FontWeight.Bold
        )
        Text(
            modifier = Modifier
                .padding(top = 150.dp)
                .clickable {
                    navController.navigate(AUTH_GRAPH_ROUTE)
                },
            text = "Login/Sign Up",
            color = MaterialTheme.colorScheme.primary,
            style = MaterialTheme.typography.bodySmall,
            fontWeight = FontWeight.Medium
        )
        Text(
            modifier = Modifier
                .padding(top = 50.dp)
                .clickable{
          //      navController.navigate(Texting)
                    navController.navigate(Screen.Texting.route)

                },
            color = MaterialTheme.colorScheme.primary ,
            style = MaterialTheme.typography.bodySmall,
            text = "Texting for screen change"
        )
    }
}

@Composable
@Preview(showBackground = true)
fun HomeScreenPreview() {
    HomeScreen(
        navController = rememberNavController()
    )
}