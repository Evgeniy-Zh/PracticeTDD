package com.github.johnnysc.practicetdd.delay

import com.github.johnnysc.practicetdd.Now
import kotlinx.coroutines.delay

interface DelayResponse {

    suspend fun <T> delayAfter(delayInMillis: Long, block: suspend () -> T): T

     class Base(private val now: Now) : DelayResponse {
        override suspend fun <T> delayAfter(delayInMillis: Long, block: suspend () -> T): T {
            val start: Long = now.time()
            val result: T = block()
            val end: Long = now.time()
            val elapsed: Long = end - start
            if (elapsed < delayInMillis) {
                delay(delayInMillis - elapsed)
            }
            return result
        }
    }
}