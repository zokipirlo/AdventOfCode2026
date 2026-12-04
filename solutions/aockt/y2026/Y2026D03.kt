package aockt.y2026

import aockt.println
import io.github.jadarma.aockt.Solution
import kodvent.grid.Direction
import kodvent.grid.Position
import kodvent.grid.forEachIndexed
import kodvent.grid.ray
import kodvent.grid.rotatedClockwise
import kodvent.grid.toGrid

object Y2026D03 : Solution {

    private fun parseInput(input: String) =  input.lines().toGrid()

    override fun partOne(input: String): Int {
        val map = parseInput(input)
        var counts = 0
        map.forEachIndexed { position, value ->
            if (value != '#') return@forEachIndexed
//            println("Candidate $position")
            val line = map.ray(position, Direction.RIGHT)
            counts += line
                .filter { map[it] == value }//.println()
                .filter { position2 ->
                    val y = position.y + (position2.x - position.x)
                    val posY1 = Position(position.x, y)
                    val posY2 = Position(position2.x, y)
                    val candidateY1 = map.getOrNull(posY1)
                    val candidateY2 = map.getOrNull(posY2)
//                    println("Testing: x1=$position, x2=$position2 1=$posY1 $candidateY1 - y2=$posY2 $candidateY2")
                    candidateY1 == value && candidateY2 == value
                }//.println()
                .count()
        }
        return counts
    }

    override fun partTwo(input: String): Int {
        val map = parseInput(input)
        var counts = 0
        return counts
    }
}
