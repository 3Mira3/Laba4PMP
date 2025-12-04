package com.example.laba4.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.laba4.data.repository.UniversityRepository
import com.example.laba4.ui.screen.UniversitiesListScreen
import com.example.laba4.ui.screen.UniversityDetailScreen
import com.example.laba4.ui.viewmodel.UniversitiesViewModel
import java.net.URLDecoder
import java.nio.charset.StandardCharsets

sealed class Screen(val route: String) {
    object List : Screen("list")
    object Detail : Screen("detail/{universityName}")
}

@Composable
fun NavGraph(
    navController: NavHostController,
    viewModel: UniversitiesViewModel,
    repository: UniversityRepository
) {
    NavHost(
        navController = navController,
        startDestination = Screen.List.route
    ) {
        composable(Screen.List.route) {
            UniversitiesListScreen(
                viewModel = viewModel,
                navController = navController
            )
        }
        composable(Screen.Detail.route) { backStackEntry ->
            val encodedName = backStackEntry.arguments?.getString("universityName") ?: ""
            val universityName = try {
                URLDecoder.decode(encodedName, StandardCharsets.UTF_8.toString())
            } catch (e: Exception) {
                encodedName
            }
            UniversityDetailScreen(
                universityName = universityName,
                repository = repository,
                navController = navController
            )
        }
    }
}

