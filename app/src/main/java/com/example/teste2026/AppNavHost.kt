package com.example.teste2026

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

@Composable
fun AppNavHost() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = ScreenRoutes.MainScreen.nameFlow
    ) {
        composable(ScreenRoutes.MainScreen.nameFlow) {
            CalculatorScreen(
                viewModel = viewModel(),
                onNavigateToHistory = {

                }
            )
        }
    }
}