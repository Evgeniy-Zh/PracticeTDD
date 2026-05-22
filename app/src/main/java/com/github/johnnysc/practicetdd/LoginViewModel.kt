package com.github.johnnysc.practicetdd

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers

class LoginViewModel(
    private val validationChain: ValidationChain,
    private val runAsync: RunAsync,
) {
    private val viewModelScope = CoroutineScope(Dispatchers.Main)

    fun login(email: String, password: String) {
        runAsync.handleAsync(
            viewModelScope,
            backgroundBlock = {
                val loginData = LoginData(email, password)
                validationChain.process(loginData)
            },
            uiBlock = { state ->
                validationChain.updateState(state)
            }
        )
    }
}