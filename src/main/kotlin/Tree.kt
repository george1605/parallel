package org.example

import kotlin.concurrent.thread

data class Node (
    var left: Node? = null,
    var right: Node? = null,
    var info: Int = 0
)

fun classicDFS(root: Node?, value: Int): Boolean
{
    if(root == null) return false
    if(root.info == value) return true
    var x = false
    var y = false

    if(root.left != null)
        x = classicDFS(root.left, value)

    if(root.right != null)
        y = classicDFS(root.right, value)

    return x || y
}

fun twothreadDFS(root: Node?, value: Int) : Boolean
{
    if(root == null) return false
    if(root.info == value) return true

    var x = false;
    var y = false;

    val t1 = thread {
        x = classicDFS(root.left, value)
    }

    val t2 = thread {
        y = classicDFS(root.right, value)
    }

    t1.join()
    t2.join()
    return x || y
}