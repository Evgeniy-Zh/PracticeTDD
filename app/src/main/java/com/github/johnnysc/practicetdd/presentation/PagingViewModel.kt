package com.github.johnnysc.practicetdd.presentation

import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.Observer
import com.github.johnnysc.practicetdd.domain.Mapper
import com.github.johnnysc.practicetdd.domain.MessageDomain
import com.github.johnnysc.practicetdd.domain.PagingRepository


interface Communication {
    fun map(data: List<MessageUi>)
    fun observe(owner: LifecycleOwner, observer: Observer<List<MessageUi>>)
}

class PagingViewModel(
    private val repository: PagingRepository,
    private val communication: Communication,
    private val mapper: Mapper<List<MessageDomain>, List<MessageUi>> = MessageMapper()
) {

    fun init(isFirstRun: Boolean) {
        if (isFirstRun) {
            load(PagingRepository.Strategy.INIT)
        } else {
            load(PagingRepository.Strategy.NEXT)
        }
    }

    fun loadMore() {
        load(PagingRepository.Strategy.NEXT)
    }

    fun loadPrevious() {
        load(PagingRepository.Strategy.PREVIOUS)
    }

    fun load(strategy: PagingRepository.Strategy) {
        val list = repository.messages(strategy)
        communication.map(mapper.map(list))
    }
}