package com.github.johnnysc.practicetdd

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers

class LoginViewModel(
    private val uiUpdate: LoginUpdate,
    private val validateLogin: ValidateLogin,
    private val validatePassword: ValidatePassword,
    private val interactor: LoginInteractor,
    private val runAsync: RunAsync,
) {
    private val viewModelScope = CoroutineScope(Dispatchers.Main)

    fun login(login: String, password: String) {

        try {
            validateLogin.validate(login)
        } catch (_: LoginInvalidException) {
            uiUpdate.update(LoginState.LoginError("Incorrect login"))
            return
        }

        try {
            validatePassword.validate(password)
        } catch (_: PasswordInvalidException) {
            uiUpdate.update(LoginState.PasswordError("Incorrect password"))
            return
        }

        uiUpdate.update(LoginState.Loading)

        runAsync.handleAsync(
            viewModelScope,
            backgroundBlock = {
                interactor.login(login, password)
            },
            uiBlock = { result ->
                val state = when (result) {
                    is LoginResult.Success -> LoginState.Success
                    is LoginResult.Failed -> LoginState.Failed(result.message)
                }
                uiUpdate.update(state)
            }
        )
    }
}