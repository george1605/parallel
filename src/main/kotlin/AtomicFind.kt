package org.example

import kotlin.concurrent.atomics.AtomicBoolean
import kotlin.concurrent.atomics.AtomicInt
import kotlin.concurrent.atomics.ExperimentalAtomicApi
import kotlin.concurrent.thread

@ExperimentalAtomicApi
var x: AtomicBoolean = AtomicBoolean(false)

@ExperimentalAtomicApi
fun main()
{
    val list = mutableListOf<Long>()
    list.addAll(listOf(1, 2, 3, 4, 5, 6, 7, 8, 9, 10))

    val t1 = thread {
        var f1 = list.binarySearch(11, 0, list.size / 2)
        if(f1 > -1)
            x.store(true)
    }

    val t2 = thread {
        var f2 = list.binarySearch(11, list.size / 2 + 1, list.size)
        if(f2 > -1)
            x.store(true)
    }

    t1.join()
    t2.join()

    println(x.load())
}