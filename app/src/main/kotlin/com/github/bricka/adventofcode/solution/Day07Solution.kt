package com.github.bricka.adventofcode.solution

import com.github.bricka.adventofcode.Point
import com.github.bricka.adventofcode.RegexUtil

class Day07Solution : Solution {
    override val day = 7

    override fun part1(input: String): String {
        val definitionsOfPoints = parseInput(input)
        val concretePoints: MutableMap<LocationId, Point> = mutableMapOf()
        findLocation(definitionsOfPoints, concretePoints, LocationId("SHOVEL"))

        return concretePoints[LocationId("SHOVEL")]!!.let { "${it.x},${it.y}" }
    }

    private fun findLocation(
        definitionsOfPoints: Map<LocationId, Location>,
        concretePoints: MutableMap<LocationId, Point>,
        target: LocationId,
    ) {
        if (concretePoints.containsKey(target)) {
            return
        }

        val loc =
            when (val def = definitionsOfPoints[target]!!) {
                is Location.Concrete -> {
                    def.point
                }

                is Location.Relative -> {
                    findLocation(definitionsOfPoints, concretePoints, def.startingIdentifier)
                    concretePoints[def.startingIdentifier]!! + def.vector
                }

                is Location.Between -> {
                    findLocation(definitionsOfPoints, concretePoints, def.id1)
                    findLocation(definitionsOfPoints, concretePoints, def.id2)
                    concretePoints[def.id1]!!.pointHalfwayTo(concretePoints[def.id2]!!)
                }
            }

        concretePoints[target] = loc
    }

    override fun part2(input: String): String {
        val definitionsOfPoints = parseInput(input)
        val concretePoints: MutableMap<LocationId, Point> = mutableMapOf()
        findLocation(definitionsOfPoints, concretePoints, LocationId("X"))

        return concretePoints[LocationId("X")]!!.let { "${it.x},${it.y}" }
    }

    @JvmInline
    private value class LocationId(
        val id: String,
    )

    private fun parseInput(input: String): Map<LocationId, Location> =
        input
            .trim()
            .lines()
            .associate { RegexUtil.tryParserHandlers(it, PARSER_HANDLERS) ?: error("No parser for: $it") }

    private sealed interface Location {
        data class Concrete(
            val point: Point,
        ) : Location

        data class Relative(
            val startingIdentifier: LocationId,
            val vector: Pair<Int, Int>,
        ) : Location

        data class Between(
            val id1: LocationId,
            val id2: LocationId,
        ) : Location
    }

    companion object {
        private val PARSER_HANDLERS: Collection<Pair<Regex, (MatchResult) -> Pair<LocationId, Location>>> =
            setOf(
                Regex("""(\w+) is at (\d+),(\d+)""") to
                    {
                        Pair(
                            LocationId(it.groups[1]!!.value),
                            Location.Concrete(Point(it.groups[2]!!.value.toInt(), it.groups[3]!!.value.toInt())),
                        )
                    },
                Regex("""(\w+) is ([+-]\d+),([+-]\d+) from (\w+)""") to {
                    Pair(
                        LocationId(it.groups[1]!!.value),
                        Location.Relative(
                            LocationId(it.groups[4]!!.value),
                            Pair(it.groups[2]!!.value.toInt(), it.groups[3]!!.value.toInt()),
                        ),
                    )
                },
                Regex("""(\w+) is between (\w+) and (\w+)""") to {
                    Pair(
                        LocationId(it.groups[1]!!.value),
                        Location.Between(
                            LocationId(it.groups[2]!!.value),
                            LocationId(it.groups[3]!!.value),
                        ),
                    )
                },
            )
    }
}
