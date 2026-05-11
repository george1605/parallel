import org.example.SemQueue
import org.junit.*;
import org.junit.jupiter.api.Assertions
import org.junit.jupiter.api.Test
import kotlin.concurrent.thread

class QueueTest {
    @Test
    fun test() {
        var queue = SemQueue(permits = 1)
        val t1 = thread {
            queue.push(1)
            queue.push(2)
            queue.push(3)
        }

        val t2 = thread {
            queue.push(4)
            queue.push(5)
            queue.push(6)
        }

        t1.join()
        t2.join()

        Assertions.assertTrue(queue.pop() != Int.MIN_VALUE) // at this point the threads finished
        Assertions.assertTrue(queue.push(100))
    }

    @Test
    fun test2() {
        val queue = SemQueue()
        queue.push(1)
        queue.push(2)
        queue.push(100)

        Assertions.assertFalse(queue.semaphore.hasQueuedThreads())

        repeat(3) {
            try {
                Assertions.assertTrue(queue.pop() != Int.MIN_VALUE)
            } catch(ex: IndexOutOfBoundsException) {
                Assertions.fail()
            }
        }
    }
}
