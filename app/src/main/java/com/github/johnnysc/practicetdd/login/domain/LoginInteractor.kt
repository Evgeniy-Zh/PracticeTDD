package com.github.johnnysc.practicetdd.login.domain

import com.github.johnnysc.practicetdd.login.domain.model.WeatherItem

interface LoginInteractor {

    /**
     * Can be called from the main thread, because it is a suspend function and will be executed in a background thread.
     */
    suspend fun login(): WeatherItem
}