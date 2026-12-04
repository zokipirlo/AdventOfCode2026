package aockt.y2026

import io.github.jadarma.aockt.Solution
import kodvent.collections.counts
import kodvent.collections.kLargestBy
import kodvent.collections.kSmallestBy

/** A solution to a fictitious puzzle used for testing. */
object Y2026D01 : Solution {

    private fun parseInput(input: String): List<Int> =
        input
            .lineSequence()
//            .splitToSequence(',')
            .map(String::toInt)
            .toList()

    override fun partOne(input: String): Int =
        parseInput(input)
            .counts()
//            .also { println(it) }
            .toList()
            .kLargestBy(3) { it.second }
//            .also { println(it) }
            .fold(1) { acc, e -> acc * e.first }

    override fun partTwo(input: String) =
        parseInput(input)
            .counts()
//            .also { println(it) }
            .toList()
            .kSmallestBy(3) { it.second }
//            .also { println(it) }
            .fold(1) { acc, e -> acc * e.first }
}
