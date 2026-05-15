package com.github.johnnysc.practicetdd

interface Now {
    fun now(): Long
    class Sys : Now {
        override fun now(): Long = System.currentTimeMillis()
    }
}