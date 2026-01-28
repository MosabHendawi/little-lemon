package com.example.littlelemon

import com.example.littlelemon.MainViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

class MainViewModel(private val prefs: UserPreferences) : ViewModel() {

    var startDestination = "onboarding"

    init {
        viewModelScope.launch {
            val logged = prefs.isLoggedFlow.first()
            startDestination = if (logged) "home" else "onboarding"
        }
    }

    fun saveUser(name: String) {
        viewModelScope.launch {
            prefs.saveUser(name)
        }
    }

    fun logout() {
        viewModelScope.launch {
            prefs.logout()
        }
    }
}
class MainViewModel {
}