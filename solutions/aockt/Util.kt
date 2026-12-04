package aockt

inline fun <T> T.println(): T {
    println(this)
    return this
}