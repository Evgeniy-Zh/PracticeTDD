package com.github.johnnysc.practicetdd.factorial

interface Factorial<T: Number> {

    fun value(number: T): T

     class Factory(
        private val int: Factorial<kotlin.Int>,
        private val double: Factorial<kotlin.Double>,
        private val bigInteger: Factorial<java.math.BigInteger>
    ) : Factorial<Number> {

        override fun value(number: Number): Number {
            if (number.toDouble() < 0) throw IllegalArgumentException()
            if (number.toDouble() == 0.0) return 1

            return when  {
                number.toDouble() < 13 -> int.value(number.toInt())
                number.toDouble() <= 170.0 -> double.value(number.toDouble())
                number.toDouble() <= 11000.0 -> bigInteger.value(java.math.BigInteger.valueOf(number.toLong()))
                else -> throw IllegalStateException()
            }
        }
    }

     class Int : Factorial<kotlin.Int> {
        override fun value(number: kotlin.Int): kotlin.Int {
            var result = 1
            for (i in 1..number) {
                result *= i
                if(result < 0) return 0
            }
            return result
        }
    }

     class Double : Factorial<kotlin.Double> {
        override fun value(number: kotlin.Double): kotlin.Double {
            var result = 1.0
            for (i in 1..number.toInt()) {
                result *= i
                if(result.isInfinite()) return 0.0
            }
            return result
        }
    }

     class BigInteger : Factorial<java.math.BigInteger> {
        override fun value(number: java.math.BigInteger): java.math.BigInteger {
            var result = java.math.BigInteger.ONE
            for (i in 1..number.toInt()) {
                result = result.multiply(java.math.BigInteger.valueOf(i.toLong()))
            }
            return result
        }
    }
}