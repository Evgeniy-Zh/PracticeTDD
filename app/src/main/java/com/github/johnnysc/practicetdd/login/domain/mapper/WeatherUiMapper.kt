package com.github.johnnysc.practicetdd.login.domain.mapper

import com.github.johnnysc.practicetdd.login.domain.model.ExceptionType
import com.github.johnnysc.practicetdd.login.presentation.model.WeatherUiModel

interface WeatherUiMapper<T> {
    fun map(feelsLike: Int, description: String, temp: Int): T
    fun map(exceptionType: ExceptionType): WeatherUiModel
}