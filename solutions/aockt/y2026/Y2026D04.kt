package aockt.y2026

import aockt.println
import io.github.jadarma.aockt.Solution
import kodvent.grid.Direction
import kodvent.grid.Position
import kodvent.grid.forEachIndexed
import kodvent.grid.ray
import kodvent.grid.rotatedClockwise
import kodvent.grid.toGrid

object Y2026D04 : Solution {

    private fun parseInput(input: String) =  input.lines()

    private fun calcOptions(line: String): Int {
        line.toPattern()
        return 0
    }

    override fun partOne(input: String): Int {
        val lines = parseInput(input)
        return lines.sumOf { calcOptions(it) }
    }

    override fun partTwo(input: String): Int {
        var counts = 0
        return counts
    }
}
