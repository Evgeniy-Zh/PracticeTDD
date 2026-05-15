package com.github.johnnysc.practicetdd.validator

interface NewInt {

    fun isValid(number: Int): Boolean

    class Positive(private val validation: NewInt = AlwaysTrue) : NewInt {
        override fun isValid(number: Int) = validation.isValid(number) && number > 0
    }

    class Negative(private val validation: NewInt = AlwaysTrue) : NewInt {
        override fun isValid(number: Int) = validation.isValid(number) && number < 0
    }

    class Odd(private val validation: NewInt = AlwaysTrue) : NewInt {
        override fun isValid(number: Int): Boolean {
            return validation.isValid(number) && number % 2 != 0
        }
    }

    class Less(private val limit: Int) : NewInt {
        override fun isValid(number: Int) = number < limit
    }

    object AlwaysTrue : NewInt {
        override fun isValid(number: Int) = true
    }

}