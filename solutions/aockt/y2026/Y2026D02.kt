package aockt.y2026

import io.github.jadarma.aockt.Solution

object Y2026D02 : Solution {
    private val chars = "roygbv".mapIndexed { index, ch -> Pair(ch, if (index == 0) 6 else index) }.toMap()
    private val size = 6

    private fun parseInput(input: String): List<Char> = buildList {
        add('r')
        addAll(input.toCharArray().toList())
    }

    private fun distance(charA: Char, charB: Char): Int = when (charA == charB) {
        true -> size
        else -> (chars[charB]!! - chars[charA]!!).mod(size)
    }

    override fun partOne(input: String): Int =
        parseInput(input)
            .zipWithNext { a, b -> distance(a, b) }
            .sum()

    override fun partTwo(input: String) = parseInput(input)
            .sortedByDescending { char -> chars[char]!! }
//            .also { println(it) }
            .zipWithNext { a, b -> distance(a, b) }
            .sum()
}
