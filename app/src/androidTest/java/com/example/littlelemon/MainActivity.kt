package com.example.littlelemon

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.rememberNavController

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val prefs = UserPreferences(this)

        setContent {
            val navController = rememberNavController()
            val viewModel: MainViewModel = viewModel(factory = ViewModelFactory(prefs))

            AppNavigation(navController, viewModel)
        }
    }
}