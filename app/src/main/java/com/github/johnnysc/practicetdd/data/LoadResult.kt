package com.github.johnnysc.practicetdd.data

sealed class LoadResult {
    data class Success(val data: List<Int>) : LoadResult()
    data class Error(val message: String) : LoadResult()
}