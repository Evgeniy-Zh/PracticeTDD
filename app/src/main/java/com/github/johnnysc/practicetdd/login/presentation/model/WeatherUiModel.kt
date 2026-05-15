package com.github.johnnysc.practicetdd.login.presentation.model

data class WeatherUiModel (
    val description: String,
    val isError: Boolean = false,
)