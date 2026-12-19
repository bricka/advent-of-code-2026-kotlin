package com.github.bricka.adventofcode.solution

class Day08Solution : Solution {
    override val day = 8

    override fun part1(input: String): String {
        val (seed, passwordStart, passwordLength) = parseInput(input)
        val neededLength = passwordStart + passwordLength

        val expandedSeed = expandUntil(seed, 1, neededLength)
        val startIndex = passwordStart - 1
        val endIndex = startIndex + passwordLength
        return expandedSeed.substring(startIndex, endIndex)
    }

    /**
     * @param step 1-based step
     */
    private tailrec fun expandUntil(
        seed: String,
        step: Int,
        neededLength: Int,
    ): String {
        if (seed.length >= neededLength) {
            return seed
        }

        val startIndex = step - 1
        val endIndex = startIndex + step
        val snippet = seed.substring(startIndex, endIndex)
        val nextSeed = seed + snippet.reversed()

        println("Step: $step, input: $seed, output: $nextSeed")

        return expandUntil(nextSeed, step + 1, neededLength)
    }

    override fun part2(input: String): String {
        TODO()
    }

    private fun parseInput(input: String): Triple<String, Int, Int> {
        val (seed, startStr, lengthStr) = input.trim().lines().map { it.split(Regex(": "))[1] }
        return Triple(seed, startStr.toInt(), lengthStr.toInt())
    }
}
