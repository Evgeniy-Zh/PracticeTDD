package com.github.johnnysc.practicetdd.range

interface RangeLimits {

    fun pair(number: Int): RangePair

    class Base(private val list: List<Int>) : RangeLimits {

        override fun pair(number: Int): RangePair {
            if (list.isEmpty()) return RangePair(Int.MIN_VALUE, Int.MAX_VALUE)
            var left = Int.MIN_VALUE
            var right = Int.MAX_VALUE
            for (item in list) {
                if (item < number) left = item
                if (item > number) {
                    right = item
                    break
                }

            }
            return RangePair(left, right)
        }
    }
}