package com.example.littlelemon

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun OnboardingScreen(navController: NavController, viewModel: MainViewModel) {

    var name by remember { mutableStateOf("") }

    Column(
        modifier = Modifier.fillMaxSize().padding(20.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Text("مرحباً بك في Little Lemon", style = MaterialTheme.typography.headlineMedium)
        Spacer(Modifier.height(20.dp))

        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("اسم المستخدم") }
        )

        Spacer(Modifier.height(20.dp))

        Button(
            onClick = {
                viewModel.saveUser(name)
                navController.navigate("home") {
                    popUpTo("onboarding") { inclusive = true }
                }
            },
            enabled = name.isNotEmpty()
        ) {
            Text("متابعة")
        }
    }
}