package com.example.firstjetcompose.ui.screens.login

import android.R
import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class LoginViewModel: ViewModel() {
    private val _uiState = MutableStateFlow(LoginModel())

    val uiState: StateFlow<LoginModel> = _uiState.asStateFlow()

    fun onEmailChange(newEmail: String) {
        _uiState.update { it.copy(email = newEmail) }
    }

    fun onPasswordChange(newPassword: String) {
        _uiState.update { it.copy(password = newPassword) }
    }

    fun handleLogin() {
        val  currentValue = _uiState.value
        _uiState.update { it.copy(isLoginSuccess = true) }

        Log.d("Login", "Email ${currentValue.email}, Password ${currentValue.password}")
    }

    fun resetLoginState() {
        _uiState.update {
            it.copy(isLoginSuccess = false)
        }
    }
}