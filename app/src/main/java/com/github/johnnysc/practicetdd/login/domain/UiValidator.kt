package com.github.johnnysc.practicetdd.login.domain

interface UiValidator {
    fun errorMessage(): String
    fun isValid(text: String): Boolean
}