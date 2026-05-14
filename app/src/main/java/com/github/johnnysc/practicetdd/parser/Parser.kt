package com.github.johnnysc.practicetdd.parser


interface Parser {

    fun parse(raw: String): List<Any>

    class Base(private val delimiter: String) : Parser {

        init {
            if (delimiter.isEmpty()) throw IllegalStateException("Delimiter can't be empty")
        }

        override fun parse(raw: String): List<Any> {
            if (raw.isEmpty()) return emptyList()

            return raw.split(delimiter).mapNotNull { str ->

                if (str.isEmpty()) return@mapNotNull null

                return@mapNotNull str.singleOrNull()?.takeIf { !it.isDigit() }
                    ?: str.toBooleanStrictOrNull()
                    ?: str.toByteOrNull()
                    ?: str.toShortOrNull()
                    ?: str.toIntOrNull()
                    ?: str.toLongOrNull()
                    ?: str.toFloatOrNull()?.takeIf { it.isFinite() }
                    ?: str.toDoubleOrNull()?.takeIf { it.isFinite() }
                    ?: str
            }
        }
    }

}