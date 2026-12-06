package aockt.y2026

import aockt.println
import aockt.printlnWithPrefix
import io.github.jadarma.aockt.Solution
import kodvent.grid.Direction
import kodvent.grid.Direction8
import kodvent.grid.Grid
import kodvent.grid.Position
import kodvent.grid.forEachIndexed
import kodvent.grid.ray
import kodvent.grid.rotatedClockwise
import kodvent.grid.toGrid

object Y2026D03 : Solution {

    private fun parseInput(input: String) = input.lines().toGrid()

    context(map: Grid<Char>, value: Char)
    private fun checkTopRight(lt: Position, rt: Position): Boolean {
        val xDiff = rt.y - lt.y
        val yDiff = rt.x - lt.x
        val posY1 = Position(lt.x - xDiff, lt.y + yDiff)
        val posY2 = Position(rt.x - xDiff, rt.y + yDiff)
        val candidateY1 = map.getOrNull(posY1)
        val candidateY2 = map.getOrNull(posY2)
//        println("Testing top right: x1=$lt, x2=$rt y1=$posY1 $candidateY1 - y2=$posY2 $candidateY2")
        return candidateY1 == value && candidateY2 == value
    }

    override fun partOne(input: String): Int {
        val map = parseInput(input)
        var counts = 0
        map.forEachIndexed { position, value ->
            if (value != '#') return@forEachIndexed
//            println("Candidate $position")
            val line = map.ray(position, Direction.RIGHT)
            counts += line
                .filter { map[it] == value }
                .count { position2 ->
                    context(map, value) {
                        checkTopRight(position, position2)
                    }
                }
        }
        return counts
    }

    context(map: Grid<Char>, value: Char)
    private fun checkBottomRight(lt: Position, rb: Position): Boolean {
        val centerX = (lt.x + rb.x) / 2
        val centerY = (lt.y + rb.y) / 2
        val xDiff = rb.x - centerX
        val yDiff = rb.y - centerY
        val rt = Position(centerX + yDiff, centerY - xDiff)
        val lb = Position(centerX - yDiff, centerY + xDiff)
        val candidateRt = map.getOrNull(rt)
        val candidateLb = map.getOrNull(lb)
//        println("Testing bottom right: x1=$lt, x2=$rt $candidateRt y1=$lb $candidateLb y2=$rb")
        return candidateRt == value && candidateLb == value
    }

    override fun partTwo(input: String): Int {
        val map = parseInput(input)
        var counts = 0
        map.forEachIndexed { position, value ->
            if (value != '#') return@forEachIndexed
//            println("Candidate $position")
            val positions = map.ray(position, Direction.RIGHT) + map.ray(position, Direction.DOWN).flatMap { map.ray(it, Direction.RIGHT) }
            counts += positions
                .filter { map[it] == value }//.printlnWithPrefix("All candidates: ")
                .count { position2 ->
                    context(map, value) {
                        checkTopRight(position, position2) //|| checkBottomRight(position, position2)
                    }
                }//.printlnWithPrefix("Found: ")
        }
        return counts
    }
}
