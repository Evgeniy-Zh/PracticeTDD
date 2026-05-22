package com.github.johnnysc.practicetdd

class ConsumeErrorMessage {
    var errorMessage: String = ""
        private set

    fun consume(errorMessage: String) {
        this.errorMessage = errorMessage
    }
}