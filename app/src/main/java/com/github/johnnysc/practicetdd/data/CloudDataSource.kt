package com.github.johnnysc.practicetdd.data

interface CloudDataSource {
    suspend fun load(): List<Int>
}
