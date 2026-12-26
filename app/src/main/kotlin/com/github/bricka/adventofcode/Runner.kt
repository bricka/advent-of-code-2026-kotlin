package com.github.bricka.adventofcode

import com.github.bricka.adventofcode.solution.Day01Solution
import com.github.bricka.adventofcode.solution.Day02Solution
import com.github.bricka.adventofcode.solution.Day03Solution
import com.github.bricka.adventofcode.solution.Day05Solution
import com.github.bricka.adventofcode.solution.Day07Solution
import com.github.bricka.adventofcode.solution.Day08Solution
import com.github.bricka.adventofcode.solution.Day09Solution
import com.github.bricka.adventofcode.solution.Day10Solution
import com.github.bricka.adventofcode.solution.Solution
import java.io.File

object Runner {
    @JvmStatic
    fun main(args: Array<String>) {
        val (day, part, inputPathString) = args

        val input = File(inputPathString).readText()

        val solution = findSolutionForDay(day.toInt())
        val output =
            when (part) {
                "1" -> solution.part1(input)
                "2" -> solution.part2(input)
                else -> throw IllegalArgumentException("Invalid part: $part")
            }

        println(output)
    }

    private fun findSolutionForDay(day: Int): Solution =
        solutions.singleOrNull { it.day == day }
            ?: error("No single solution for day $day")

    private val solutions: Set<Solution> =
        setOf(
            Day01Solution(),
            Day02Solution(),
            Day03Solution(),
            Day05Solution(),
            Day07Solution(),
            Day08Solution(),
            Day09Solution(),
            Day10Solution(),
        )
}
