package com.github.bricka.adventofcode.solution

import java.math.BigInteger

class Day02Solution : Solution {
    override val day = 2

    override fun part1(input: String): String =
        input
            .trim()
            .toList()
            .map { Waypoint.fromCharacter(it) }
            .fold(Pair(Waypoint.Red, 0)) { (loc, distance), next ->
                Pair(next, distance + loc.distanceTo(next))
            }.second
            .toString()

    override fun part2(input: String): String {
        var current = Waypoint.Red
        var distance = BigInteger.ZERO
        val candidates =
            input
                .trim()
                .toList()
                .map { Waypoint.fromCharacter(it) }
                .toMutableList()

        while (candidates.isNotEmpty()) {
            val next = candidates.maxBy { current.distanceTo(it) }
            candidates.remove(next)

            distance += current.distanceTo(next).toBigInteger()
            current = next
        }

        return distance.toString()
    }

    enum class Waypoint(
        private val pos: Int,
    ) {
        Red(0),
        Orange(1),
        Yellow(2),
        Green(3),
        Blue(4),
        Violet(5),
        ;

        fun distanceTo(next: Waypoint): Int =
            if (this.pos < next.pos) {
                next.pos - this.pos
            } else {
                6 + (next.pos - this.pos)
            }

        companion object {
            fun fromCharacter(c: Char): Waypoint =
                when (c) {
                    'r' -> Waypoint.Red
                    'o' -> Waypoint.Orange
                    'y' -> Waypoint.Yellow
                    'g' -> Waypoint.Green
                    'b' -> Waypoint.Blue
                    'v' -> Waypoint.Violet
                    else -> throw IllegalArgumentException("Unknown waypoint char: $c")
                }
        }
    }
}
