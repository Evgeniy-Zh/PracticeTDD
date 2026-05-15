package com.github.johnnysc.practicetdd

import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.Observer
import com.github.johnnysc.practicetdd.filter.Good
import com.github.johnnysc.practicetdd.filter.GoodFilter

interface Communication<T> {

    fun map(source: T)

    fun observe(owner: LifecycleOwner, observer: Observer<T>)
}

class MainViewModel(
    private val filters: List<GoodFilter>,
    private val products: List<Good>,
    private val communication: Communication<List<Good>>,
    private val filtersCommunication: Communication<List<GoodFilter>>
) {

    private val selectedFilters = mutableListOf<GoodFilter>()

    init {
        filtersCommunication.map(selectedFilters)
        communication.map(products)
    }

    fun change(filter: GoodFilter) {
        if(selectedFilters.contains(filter)) {
            selectedFilters.remove(filter)
        } else {
            selectedFilters.add(filter)
        }

        filtersCommunication.map(selectedFilters)

        val newList = products.filter { good ->
            selectedFilters.all { filter -> good.match(filter) }
        }

        communication.map(newList)
    }


}