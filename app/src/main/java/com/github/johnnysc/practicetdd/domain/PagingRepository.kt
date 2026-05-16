package com.github.johnnysc.practicetdd.domain

interface PagingRepository {
    fun messages(strategy: PagingRepository.Strategy): List<MessageDomain>

    enum class Strategy {
        NEXT, PREVIOUS, INIT
    }
}