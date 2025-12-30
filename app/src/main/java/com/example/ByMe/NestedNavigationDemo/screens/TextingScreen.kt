package com.example.ByMe.NestedNavigationDemo.screens

import android.annotation.SuppressLint
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.DrawerState
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.ByMe.NestedNavigationDemo.navigation.Screen
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch
import kotlinx.serialization.json.Json.Default.configuration
import kotlinx.serialization.json.JsonConfiguration


//@Composable
//fun BottomNavScreen() {
//    val navController = rememberNavController()
//    Scaffold(
//        bottomBar = {
//            val navBackStackEntry by navController.currentBackStackEntryAsState()
//            val currentRoute = navBackStackEntry?.destination?.route
//
//            val items = listOf(
//                Screen.Home,
//                Screen.Premium,
//                Screen.Sessions
//            )
//
//            NavigationBar {
//                items.forEach { screen ->
//                    NavigationBarItem(
//                        icon = { Icon(painterResource(id = screen.icDialogInfo), contentDescription = screen.route) },
//                        label = { Text(screen.route) },
//                        selected = currentRoute == screen.route,
//                        onClick = {
//                            navController.navigate(screen.route) {
//                                popUpTo(navController.graph.startDestinationId)
//                                launchSingleTop = true
//                            }
//                        }
//                    )
//                }
//            }
//        }
//    ) { padding ->
//        NavHost(navController, startDestination = Screen.Home.route) {
//            composable(Screen.Home.route) { TextingScreen(navController, padding) }
//            composable(Screen.Premium.route) { TextingScreen(navController, padding) }
//            composable(Screen.Sessions.route) { TextingScreen(navController, padding) }
//        }
//    }
//}
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BottomNavScreen() {
    val navController = rememberNavController()
    val drawerState = rememberDrawerState(DrawerValue.Closed)
    val scope = rememberCoroutineScope()

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            CraneDrawer()
        },
                scrimColor = Color.White.copy(alpha = 0.6f) // Set a semi-transparent black scrim
    ) {
        Scaffold(
            bottomBar = {
                val navBackStackEntry by navController.currentBackStackEntryAsState()
                val currentRoute = navBackStackEntry?.destination?.route

                val items = listOf(
                    Screen.Home,
                    Screen.Premium,
                    Screen.Sessions
                )

                NavigationBar {
                    items.forEach { screen ->
                        NavigationBarItem(
                            icon = {
                                Icon(
                                    painter = painterResource(id = screen.icDialogInfo),
                                    contentDescription = screen.route
                                )
                            },
                            label = { Text(screen.route) },
                            selected = currentRoute == screen.route,
                            onClick = {
                                navController.navigate(screen.route) {
                                    popUpTo(navController.graph.startDestinationId) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            }
                        )
                    }
                }
            }
        ) { padding ->
            NavHost(navController = navController, startDestination = Screen.Home.route) {
                composable(Screen.Home.route) {
                    TextingScreen(navController, padding, drawerState, scope)
                }
                composable(Screen.Premium.route) {
                    TextingScreen(navController, padding, drawerState, scope)
                }
                composable(Screen.Sessions.route) {
                    TextingScreen(navController, padding, drawerState, scope)
                }
            }
        }
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun TextingScreen(
    navController: NavController,
    padding: PaddingValues,
    drawerState: DrawerState,
    scope: CoroutineScope
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Jetpack Drawer Example") },
                navigationIcon = {
                    IconButton(onClick = {
                        scope.launch {
                            drawerState.open()
                        }
                    }) {
                        Icon(Icons.Filled.Menu, contentDescription = "Menu")
                    }
                }
            )
        },
        content = {
            Box(
                modifier = Modifier
                    .padding(padding)
                    .fillMaxSize()
            ) {
                Text("Main Content", modifier = Modifier.padding(16.dp))
            }
        }
    )
}

//
//@Composable
//fun TextingScreen(navController: NavController, padding: PaddingValues) {
//    val scaffoldState = rememberScaffoldState()
//    val scope = rememberCoroutineScope()
//
//    val drawerState = rememberDrawerState(DrawerValue.Closed)
//
//    ModalDrawer(
//        drawerState = drawerState,
//        drawerContent = {
//            Column {
//                CraneDrawer()
//            }
//        },
//    ) {
//        Scaffold(
//            scaffoldState = scaffoldState,
//            topBar = {
//                TopAppBar(
//                    title = { Text("Jetpack Drawer Example") },
//                    navigationIcon = {
//                        IconButton(onClick = {
//                            scope.launch {
//                                scaffoldState.drawerState.open() // ✅ suspend function inside coroutine
//                            }
//                        }) {
//                            Icon(Icons.Filled.Menu, contentDescription = "Menu")
//                        }
//                    }
//                )
//            },
//            content = { padding ->
//                Box(
//                    modifier = Modifier
//                        .padding(padding)
//                        .fillMaxSize()
//                ) {
//                    Text("Main Content", modifier = Modifier.padding(16.dp))
//                }
//            }
//        )
//    }
//}

@Composable
fun TextingScreen(navController: NavController) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text(
            modifier = Modifier.clickable {
                navController.navigate(Screen.Home.route) {
                    popUpTo(Screen.Home.route) {
                        inclusive = true
                    }
                }
            },
            text = "TextingScreen",
            color = Color.Red,
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
@Preview(showBackground = true)
fun BottomNavScreenPreview() {
    BottomNavScreen()
}
//====================================================
@Composable
fun CraneDrawer(modifier: Modifier = Modifier) {
    val scrollState = rememberScrollState()
    val configuration = LocalConfiguration.current
    val drawerWidth = (configuration.screenWidthDp * 0.8f).dp // Set drawer width to ~30% of screen

    Column(
        modifier = modifier
            .width(drawerWidth) // Constrain width to 30% of screen
            .background(Color.White) // Visible background
            .verticalScroll(scrollState)
            .padding(16.dp)
    ) {
        Text(text = "Navigation Drawer")
        Spacer(modifier = Modifier.height(40.dp))
        Text(text = "Option 1")
        Spacer(modifier = Modifier.height(40.dp))
        Text(text = "Option 2")
        Text(text = "Option 3")
        Spacer(modifier = Modifier.height(40.dp))
        Text(text = "Option 4")
        Text(text = "Option 5")
        Spacer(modifier = Modifier.height(40.dp))
        Text(text = "Option 6")
        Text(text = "Option 7")
        Spacer(modifier = Modifier.height(40.dp))
        Text(text = "Option 8")
        Text(text = "Option 9")
        Spacer(modifier = Modifier.height(40.dp))
        Text(text = "Option 10")
        Text(text = "Option 11")
        Spacer(modifier = Modifier.height(40.dp))
        Text(text = "Option 12")
        Text(text = "Option 13")
        Spacer(modifier = Modifier.height(40.dp))
        Text(text = "Option 14")
        Text(text = "Option 15")
        Spacer(modifier = Modifier.height(40.dp))
        Text(text = "Option 16")
        Text(text = "Option 17")
        Spacer(modifier = Modifier.height(40.dp))
        Text(text = "Option 18")
        Text(text = "Option 19")
        Spacer(modifier = Modifier.height(40.dp))
        Text(text = "Option 20")
        Text(text = "Option 21")
        Spacer(modifier = Modifier.height(40.dp))
        Text(text = "Option 22")
        Text(text = "Option 23")
        Spacer(modifier = Modifier.height(40.dp))
        Text(text = "Option 24")
        Text(text = "Option 25")
        Spacer(modifier = Modifier.height(40.dp))
        Text(text = "Option 26")
        Text(text = "Option 27")
        Spacer(modifier = Modifier.height(40.dp))
        Text(text = "Option 28")
        Text(text = "Option 29")
        Spacer(modifier = Modifier.height(40.dp))
        Text(text = "Option 30")
        Text(text = "Option 31")
        Spacer(modifier = Modifier.height(40.dp))
        Text(text = "Option 32")
        Text(text = "Option 33")
        Spacer(modifier = Modifier.height(40.dp))
        Text(text = "Option 34")
        Text(text = "Option 35")
        Spacer(modifier = Modifier.height(40.dp))
        Text(text = "Option 36")
    }
}