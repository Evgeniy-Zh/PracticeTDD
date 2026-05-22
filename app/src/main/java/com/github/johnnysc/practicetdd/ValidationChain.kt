package com.github.johnnysc.practicetdd

data class LoginData(
    val email: String,
    val password: String,
)

interface ValidationChain {

    suspend fun process(data: LoginData): LoginState

    fun updateState(state: LoginState)

    class Process(
        private val interactor: LoginInteractor,
        private val uiUpdate: LoginUpdate
    ) : ValidationChain {

        override suspend fun process(data: LoginData): LoginState {
            uiUpdate.update(LoginState.Loading)

            val loginResult = interactor.login(data.email, data.password)

            val state = when (loginResult) {
                is LoginResult.Failed -> LoginState.Failed(loginResult.message)
                LoginResult.Success -> LoginState.Success
            }

            return state
        }

        override fun updateState(state: LoginState) {
            uiUpdate.update(state)
        }

    }

    abstract class TextField(
        private val validationText: ValidationText,
        private val uiUpdate: LoginUpdate,
        private val next: ValidationChain
    ) : ValidationChain {

        override suspend fun process(data: LoginData): LoginState {
            val errorMessageConsumer = ConsumeErrorMessage()
            val result =
                validationText.isValid(getText(data), errorMessageConsumer)
            if (!result) {
                val state = errorState
                uiUpdate.update(state)
                return state
            }
            return next.process(data)
        }

        override fun updateState(state: LoginState) {
            uiUpdate.update(state)
        }

        abstract fun getText(data: LoginData): String

        abstract val errorState: LoginState

    }

    class Password(
        validationText: ValidationText,
        uiUpdate: LoginUpdate,
        next: ValidationChain
    ) : TextField(
        validationText, uiUpdate, next
    ) {
        override val errorState: LoginState = LoginState.PasswordError("Incorrect password")
        override fun getText(data: LoginData): String = data.password
    }

    class Login(
        validationText: ValidationText,
        uiUpdate: LoginUpdate,
        next: ValidationChain
    ) : TextField(
        validationText, uiUpdate, next
    ) {
        override val errorState: LoginState = LoginState.LoginError("Incorrect login")
        override fun getText(data: LoginData): String = data.email
    }

}
