package com.example.littlelemon

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.NavHostController

@Composable
fun AppNavigation(navController: NavHostController, viewModel: MainViewModel) {

    NavHost(navController = navController, startDestination = viewModel.startDestination) {

        composable("Onboarding") {
            OnboardingScreen(navController, viewModel)
        }

        composable("home") {
            HomeScreen(navController, viewModel)
        }
    }
}