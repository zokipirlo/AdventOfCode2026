package aockt

inline fun <T> T.println(): T {
    println(this)
    return this
}

inline fun <T> T.printlnWithPrefix(additionalText: String = ""): T {
    println("$additionalText $this")
    return this
}