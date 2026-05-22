package com.github.johnnysc.practicetdd

sealed class LoginState {
    data class LoginError(val message: String) : LoginState()
    data class PasswordError(val message: String) : LoginState()
    data object Loading : LoginState()
    data class Failed(val message: String) : LoginState()
    data object Success : LoginState()
}