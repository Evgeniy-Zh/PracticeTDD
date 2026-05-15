package com.github.johnnysc.practicetdd.data

interface HandleError {
    fun handle(error: Exception): String
}