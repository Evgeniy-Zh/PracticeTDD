package com.github.johnnysc.practicetdd.validation

interface Validation {

    fun isValid(text: String): Result

    sealed class Result {
        data object Valid : Result()
        data class MinLengthInsufficient(val minLength: Int) : Result()
        data class UpperCaseLettersCountInsufficient(val upperCaseLettersCount: Int) : Result()
        data class LowerCaseLettersCountInsufficient(val lowerCaseLettersCount: Int) : Result()
        data class NumbersCountInsufficient(val numbersCount: Int) : Result()
        data class SpecialSignsInsufficient(val specialSignsCount: Int) : Result()
    }

    class Password(
        private val minLength: Int = 1,
        private val upperCaseLettersCount: Int = 0,
        private val lowerCaseLettersCount: Int = 0,
        private val numbersCount: Int = 0,
        private val specialSignsCount: Int = 0,
    ): Validation {

        init {
            if(minLength < 1) throw IllegalStateException("minLength should be more than 0")
            if(upperCaseLettersCount < 0) throw IllegalStateException("upperCaseLettersCount should be more than 0")
            if(lowerCaseLettersCount < 0) throw IllegalStateException("lowerCaseLettersCount should be more than 0")
            if(numbersCount < 0) throw IllegalStateException("numbersCount should be more than 0")
            if(specialSignsCount < 0) throw IllegalStateException("specialSignsCount should be more than 0")
        }

        override fun isValid(text: String): Result {

            return when {
                text.count { it.isUpperCase() } < upperCaseLettersCount -> Result.UpperCaseLettersCountInsufficient(upperCaseLettersCount)
                text.length < minLength -> Result.MinLengthInsufficient(minLength)
                text.count { it.isLowerCase() } < lowerCaseLettersCount -> Result.LowerCaseLettersCountInsufficient(lowerCaseLettersCount)
                text.count { it.isDigit() } < numbersCount -> Result.NumbersCountInsufficient(numbersCount)
                text.count { !it.isLetterOrDigit() } < specialSignsCount -> Result.SpecialSignsInsufficient(specialSignsCount)
                else -> Result.Valid
            }
        }
    }
}