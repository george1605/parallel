package org.example

import java.util.concurrent.Semaphore
import kotlin.concurrent.thread

class SemQueue(
    val queue: MutableList<Int> = mutableListOf(),
    val permits: Int = 1,
    val semaphore: Semaphore = Semaphore(permits),
) {
    fun push(element: Int): Boolean {
        if(semaphore.tryAcquire()) {
            queue.add(element)
            semaphore.release();
            return true;
        }
        return false;
    }

    fun pushBlocking(element: Int) {
        semaphore.acquire()
        queue.add(element)
    }

    fun popBlocking(): Int {
        semaphore.acquire()
        return queue.removeAt(0)
    }

    fun pop(): Int {
        if(semaphore.tryAcquire()) {
            val output: Int =  queue.removeAt(0)
            semaphore.release();
            return output
        } else {
            return Int.MIN_VALUE;
        }
    }
}