package aockt.y2026

import aockt.println
import io.github.jadarma.aockt.Solution
import kodvent.collections.kLargestBy
import kodvent.input.ints

object Y2026D06 : Solution {

    private fun parseInput(input: String) =  input.lines()

    private val connections = mutableMapOf<Int, MutableSet<Int>>()

    private fun testEdgeConnection(line: Int, point: Int): Boolean {
        val edgeConnections = connections[point] ?: return false
        if (edgeConnections.size != 2) return false
        return edgeConnections.contains(line)
    }

    private fun testLineConnection(center: Int, point: Int): Boolean {
        val lineConnections = connections[point] ?: return false
        if (lineConnections.size != 3) return false
        return lineConnections.filterNot { it == center }.all { testEdgeConnection(point, it) }
    }

    private fun testCenterPoint(point: Int): Boolean {
        val centerConnections = connections[point] ?: return false
        if (centerConnections.size != 4) return false
        return centerConnections.all { testLineConnection(point, it) }
    }

    override fun partOne(input: String): Int {
        val lines = parseInput(input)
        lines.forEach { line ->
            val nums = line.ints()
            val from = nums.first()
            val to = nums.subList(1, nums.size)
            connections.getOrPut(from) { mutableSetOf() }.addAll(to)
            to.forEach {
                connections.getOrPut(it) { mutableSetOf() }.add(from)
            }
        }

        println("Edges: ")
        println(connections.filter { it.value.size == 3 }.size)

        return connections.println()
            .filter { testCenterPoint(it.key) }.println()
            .keys.first()
    }

    override fun partTwo(input: String): Int {
        var counts = 0
        return counts
    }
}
