package com.github.johnnysc.practicetdd.presentation

sealed interface MessageUi {

    data object LoadPrevious : MessageUi

    data class Base(
        val id: Int,
        val message: String
    ) : MessageUi {}


    data object LoadMore : MessageUi
}