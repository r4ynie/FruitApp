package com.example.firstjetcompose.ui.screens.login

import android.R

data class LoginModel(
    val email: String = "",
    val password: String = "",
    val isLoginSuccess: Boolean = false
) {
    val isLoginEnable: Boolean
        get() = email.isNotBlank() && password.length > 6
}