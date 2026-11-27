package com.github.bricka.adventofcode.solution

class Day01Solution : Solution {
    override val day = 1

    override fun part1(input: String): String =
        getCountsById(input)
            .entries
            .sortedByDescending { (_, v) -> v }
            .take(3)
            .also {
                println("Candidates: $it")
            }.map { (k, _) -> k }
            .reduce { prev, curr -> prev * curr }
            .toString()

    override fun part2(input: String): String =
        getCountsById(input)
            .entries
            .sortedBy { (_, v) -> v }
            .take(3)
            .also {
                println("Candidates: $it")
            }.map { (k, _) -> k }
            .reduce { prev, curr -> prev * curr }
            .toString()

    private fun getCountsById(input: String): Map<Long, Long> {
        val countById = mutableMapOf<Long, Long>()
        input
            .trim()
            .lines()
            .map { it.toLong() }
            .forEach { id ->
                val currentCount = countById.getOrDefault(id, 0)
                countById[id] = currentCount + 1
            }
        return countById
    }
}
