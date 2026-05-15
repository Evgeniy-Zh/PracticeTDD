package com.github.johnnysc.practicetdd.data

interface CacheDataSource {
    suspend fun load(): List<Int>
    suspend fun save(data: List<Int>)
}
