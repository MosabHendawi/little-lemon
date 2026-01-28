package com.example.littlelemon

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun HomeScreen(navController: NavController, viewModel: MainViewModel) {

    var search by remember { mutableStateOf("") }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {

        // القسم الأول: وصف مختصر + شريط بحث
        Text("Little Lemon Restaurant", style = MaterialTheme.typography.headlineMedium)
        Text("أفضل الأطباق المتوسطية الطازجة", style = MaterialTheme.typography.bodyMedium)

        Spacer(Modifier.height(16.dp))

        OutlinedTextField(
            value = search,
            onValueChange = { search = it },
            label = { Text("ابحث عن طبق") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(20.dp))

        // القسم الثاني: قائمة الطعام
        Text("قائمة الطعام", style = MaterialTheme.typography.headlineSmall)

        LazyColumn {
            items(menuItems.filter { it.contains(search, ignoreCase = true) }) { item ->
                Text("- $item", style = MaterialTheme.typography.bodyLarge)
                Spacer(Modifier.height(8.dp))
            }
        }

        Spacer(Modifier.height(20.dp))

        // زر تسجيل الخروج
        Button(
            onClick = {
                viewModel.logout()
                navController.navigate("onboarding") {
                    popUpTo("home") { inclusive = true }
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("تسجيل الخروج")
        }
    }
}

val menuItems = listOf(
    "سلطة يونانية",
    "باستا ليمون",
    "دجاج مشوي",
    "سمك مشوي",
    "شوربة عدس",
    "بيتزا مارغريتا"
)