package org.example
import kotlin.concurrent.thread
import kotlin.random.Random
import org.example.Node
import org.example.twothreadDFS

fun subsort(arr: IntArray): Array<Int>
{
    var copy = arr.copyOf();
    copy.sort();
    return copy.toTypedArray();
}

fun mergeSortedArrays(a: IntArray, b: IntArray): IntArray {
    val result = IntArray(a.size + b.size)

    var i = 0
    var j = 0
    var k = 0

    while (i < a.size && j < b.size) {
        if (a[i] <= b[j]) {
            result[k++] = a[i++]
        } else {
            result[k++] = b[j++]
        }
    }

    while (i < a.size) {
        result[k++] = a[i++]
    }

    while (j < b.size) {
        result[k++] = b[j++]
    }

    return result
}

fun main() {
    var n = Random.nextInt(30, 100)
    var arr = Array(n) { Random.nextInt() }
    var arrs = Array(4) { Array(n / 4 + 1) { 0 } }
        // spawn 4 threads
    val t0 = thread {
            arrs[0] = subsort(arr.slice(IntRange(0, n / 4 + 1)).toIntArray());
    }

    val t1 = thread {
            arrs[1] = subsort(arr.slice(IntRange(n / 4 + 1, 2 * n / 4 + 1)).toIntArray());
    }

    val t2 = thread {
            arrs[2] = subsort(arr.slice(IntRange(2 * n / 4  + 1, 3 * n / 4 + 1)).toIntArray());
    }

    val t3 = thread {
            arrs[3] = subsort(arr.slice(IntRange(3 * n / 4 + 1, n - 1)).toIntArray());
    }

    t0.join()
    t1.join()
    t2.join()
    t3.join()

    var finalarr: IntArray = IntArray(0)
    arrs.forEach {it -> run { finalarr = mergeSortedArrays(finalarr, it.toIntArray()) } }
    println(finalarr.contentToString())
    println("\n")

    var node = Node(Node(null, null, 1), Node(null, null, 2), 3)
    print(twothreadDFS(node, 2))
}