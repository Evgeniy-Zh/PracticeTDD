package com.github.johnnysc.practicetdd.login.presentation

import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModel
import com.github.johnnysc.practicetdd.DispatchersList
import com.github.johnnysc.practicetdd.login.domain.LoginInteractor
import com.github.johnnysc.practicetdd.login.presentation.model.LoginState
import com.github.johnnysc.practicetdd.login.domain.UiValidator
import com.github.johnnysc.practicetdd.login.domain.model.WeatherItem
import com.github.johnnysc.practicetdd.login.domain.mapper.WeatherUiMapper
import com.github.johnnysc.practicetdd.login.presentation.model.WeatherUiModel
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.launch

interface LoginCommunication {
    fun map(source: LoginState)
    fun observe(owner: LifecycleOwner, observer: Observer<LoginState>)
}

class LoginViewModel(
    private val communication: LoginCommunication,
    private val interactor: LoginInteractor,
    private val mapper: WeatherUiMapper<WeatherUiModel>,
    private val validateEmail: UiValidator,
    private val validatePassword: UiValidator,
    private val dispatchers: DispatchersList
) : ViewModel() {

    //TODO: add the gradle dependency
    private val viewModelScope = CoroutineScope(SupervisorJob() + dispatchers.ui())

    fun login(email: String, password: String) = viewModelScope.launch {
        val emailIsValid = validateEmail.isValid(email)
        val passwordIsValid = validatePassword.isValid(password)

        val state = when {
            !emailIsValid && !passwordIsValid -> {
                LoginState.TwoErrors(
                    loginError = validateEmail.errorMessage(),
                    passwordError = validatePassword.errorMessage()
                )
            }

            !passwordIsValid -> {
                LoginState.PasswordError(validatePassword.errorMessage())
            }

            !emailIsValid -> {
                LoginState.EmailError(validateEmail.errorMessage())
            }

            else -> {
                when (val loginResult = interactor.login()) {
                    is WeatherItem.Basic -> {
                        val uiModel = mapper.map(
                            feelsLike = loginResult.feelsLike,
                            description = loginResult.description,
                            temp = loginResult.temp
                        )
                        LoginState.Success(uiModel)
                    }

                    is WeatherItem.Error -> {
                        val uiModel = mapper.map(loginResult.exceptionType)
                        LoginState.Error(uiModel)
                    }
                }
            }
        }

        communication.map(state)
    }


    override fun onCleared() {
        super.onCleared()
        viewModelScope.cancel()
    }
}