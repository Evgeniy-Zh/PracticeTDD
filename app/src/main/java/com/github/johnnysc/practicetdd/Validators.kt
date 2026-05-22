package com.github.johnnysc.practicetdd


interface Validator {
    fun validate(data: String)
}

interface ValidateLogin : Validator
class LoginInvalidException(message: String): Exception(message)

interface ValidatePassword : Validator
class PasswordInvalidException(message: String): Exception(message)
