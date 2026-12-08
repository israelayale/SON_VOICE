package com.example.ui.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.ShowChart
import androidx.compose.material.icons.filled.VideoCall
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.LessonsScreen
import com.example.ui.screens.PracticeScreen
import com.example.ui.screens.ProgressScreen
import com.example.ui.screens.SettingsScreen
import com.example.viewmodel.AiTutorViewModel

sealed class Screen(val route: String, val title: String, val icon: androidx.compose.ui.graphics.vector.ImageVector) {
  object Home : Screen("home", "Home", Icons.Default.Home)
  object Practice : Screen("practice", "Practice", Icons.Default.VideoCall)
  object Lessons : Screen("lessons", "Lessons", Icons.Default.School)
  object Progress : Screen("progress", "Progress", Icons.Default.ShowChart)
  object Settings : Screen("settings", "Settings", Icons.Default.Settings)
}

@Composable
fun SonVoiceNavGraph(viewModel: AiTutorViewModel) {
  val navController = rememberNavController()
  val items = listOf(Screen.Home, Screen.Practice, Screen.Lessons, Screen.Progress, Screen.Settings)

  Scaffold(
    bottomBar = {
      NavigationBar {
        val navBackStackEntry by navController.currentBackStackEntryAsState()
        val currentRoute = navBackStackEntry?.destination?.route
        items.forEach { screen ->
          NavigationBarItem(
            icon = { Icon(screen.icon, contentDescription = screen.title) },
            label = { Text(screen.title) },
            selected = currentRoute == screen.route,
            onClick = {
              if (currentRoute != screen.route) {
                navController.navigate(screen.route) {
                  popUpTo(navController.graph.findStartDestination().id) {
                    saveState = true
                  }
                  launchSingleTop = true
                  restoreState = true
                }
              }
            }
          )
        }
      }
    }
  ) { innerPadding ->
    NavHost(
      navController = navController,
      startDestination = Screen.Home.route,
      modifier = Modifier.padding(innerPadding)
    ) {
      composable(Screen.Home.route) { HomeScreen(navController, viewModel) }
      composable(Screen.Practice.route) { PracticeScreen(viewModel) }
      composable(Screen.Lessons.route) { LessonsScreen(viewModel) }
      composable(Screen.Progress.route) { ProgressScreen(viewModel) }
      composable(Screen.Settings.route) { SettingsScreen(viewModel) }
    }
  }
}
