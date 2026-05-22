package com.github.johnnysc.practicetdd

sealed class LoginResult {
    data object Success : LoginResult()
    data class Failed(val message: String) : LoginResult()
}