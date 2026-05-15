package com.github.johnnysc.practicetdd.filter

interface Good {

    interface Mapper<W> {
        fun map(
            ram: Int,
            os: OS,
            displaySize: Double,
            processor: ProcessorType,
            price: Double
        ): W
    }

    fun <T> map(mapper: Mapper<T>): T

    fun match(filter: GoodFilter): Boolean
}

enum class OS {
    WINDOWS, MAC, LINUX
}

enum class ProcessorType {
    INTEL, AMD, M1
}
