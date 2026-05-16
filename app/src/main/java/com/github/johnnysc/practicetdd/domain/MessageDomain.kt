package com.github.johnnysc.practicetdd.domain

sealed interface MessageDomain {

    data object LoadPrevious : MessageDomain

    data class Base(
        val id: Int,
        val text: String
    ) : MessageDomain {}

    data object LoadMore : MessageDomain
}