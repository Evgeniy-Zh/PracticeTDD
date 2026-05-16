package com.github.johnnysc.practicetdd.domain

interface Mapper<T, R> {
    fun map(data: T): R
}