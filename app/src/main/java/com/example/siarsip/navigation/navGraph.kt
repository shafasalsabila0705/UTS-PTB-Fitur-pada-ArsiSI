package com.example.siarsip.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.siarsip.ui.screen.*

@Composable
fun NavGraph(navController: NavHostController) {
    NavHost(navController, startDestination = "home") {
        composable("home") { HomeScreen(navController) }
        composable("add") { AddTaskScreen(navController) }
        composable("detail/{taskId}") { backStack ->
            val id = backStack.arguments?.getString("taskId")?.toInt() ?: 0
            DetailScreen(navController, id)
        }
        composable("edit/{taskId}") { backStack ->
            val id = backStack.arguments?.getString("taskId")?.toInt() ?: 0
            EditTaskScreen(navController, id)
        }
    }
}