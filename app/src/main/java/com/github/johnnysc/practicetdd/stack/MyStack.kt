package com.github.johnnysc.practicetdd.stack

import java.util.LinkedList

interface MyStack {

    class LIFO<T>(private val maxCount: Int) : MyStack {

        private val linkedList = LinkedList<T>()

        init {
            if (maxCount <= 0) {
                throw IllegalStateException("Max count must be more than 0")
            }
        }

        fun push(item: T) {
            if (linkedList.size == maxCount) {
                throw IllegalStateException("Stack overflow exception, maximum is $maxCount")
            }
            linkedList.add(item)
        }

        fun pop(): T {
            if (linkedList.isEmpty()) {
                throw IllegalStateException("Stack is empty")
            }
            return linkedList.removeLast()
        }
    }

    class FIFO<T>(private val maxCount: Int) : MyStack {

        private val linkedList = LinkedList<T>()

        init {
            if (maxCount <= 0) {
                throw IllegalStateException("Max count must be more than 0")
            }
        }

        fun push(item: T) {
            if (linkedList.size == maxCount) {
                throw IllegalStateException("Stack overflow exception, maximum is $maxCount")
            }
            linkedList.add(item)
        }

        fun pop(): T {
            if (linkedList.isEmpty()) {
                throw IllegalStateException("Stack is empty")
            }
            return linkedList.removeFirst()
        }
    }
}