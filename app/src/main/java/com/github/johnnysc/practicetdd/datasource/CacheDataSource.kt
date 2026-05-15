package com.github.johnnysc.practicetdd.datasource

import com.github.johnnysc.practicetdd.Now
import com.github.johnnysc.practicetdd.SimpleData
import java.util.LinkedList

interface CacheDataSource {
    fun add(item: SimpleData)
    fun data(): List<SimpleData>

    class Timed(
        private val now: Now,
        private val lifeTimeMillis: Long
    ) : CacheDataSource {

        private val cache = LinkedList<Pair<SimpleData, Long>>()

        override fun add(item: SimpleData) {
            cache.addFirst(Pair(item, now.now()))
        }

        override fun data(): List<SimpleData> {
            val currentTime = now.now()
            return buildList {
                val listIterator = cache.listIterator()
                while (listIterator.hasNext()) {
                    val item = listIterator.next()
                    if (currentTime - item.second > lifeTimeMillis) {
                        listIterator.remove()
                    } else {
                        add(0, item.first)
                    }
                }
            }
        }
    }
}