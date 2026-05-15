package com.github.johnnysc.practicetdd.contains

import com.github.johnnysc.practicetdd.For

interface Contains {

    fun <T> contains(collection: List<T>, item: T): Boolean

    class Base(private val forWrapper: For) : Contains {

        override fun <T> contains(collection: List<T>, item: T): Boolean {
            var result = false
            forWrapper.repeat(collection.size) {
                val contains = collection[it] == item
                result = contains
                contains
            }
            return result
        }
    }
}