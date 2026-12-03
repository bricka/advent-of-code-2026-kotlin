package com.github.bricka.adventofcode.solution

import com.github.bricka.adventofcode.Grid
import com.github.bricka.adventofcode.Point

class Day03Solution : Solution {
    override val day = 3

    override fun part1(input: String): String {
        val grid =
            Grid.fromString(input) { c ->
                when (c) {
                    '#' -> MapElement.Tree
                    '.' -> MapElement.Ground
                    else -> error("Invalid character: $c")
                }
            }

        var count = 0

        grid.forEachEntry { point, elem ->
            if (elem == MapElement.Tree) {
                count += treeCountRightOf(grid, point)
            }
        }

        return count.toString()
    }

    private fun treeCountRightOf(
        grid: Grid<MapElement>,
        point: Point,
    ): Int =
        grid
            .rowAt(point.y)
            .mapIndexed { i, elem -> Pair(Point(i, point.y), elem) }
            .filter { (p, _) -> p.x > point.x }
            .filter { (_, elem) -> elem == MapElement.Tree }
            .count { (p, _) ->
                val xDistance = p.x - point.x
                val vertPoint = Point(point.x, point.y + xDistance)
                val cornerPoint = Point(p.x, point.y + xDistance)

                grid.elementAt(vertPoint) == MapElement.Tree && grid.elementAt(cornerPoint) == MapElement.Tree
            }

    override fun part2(input: String): String = TODO()

    enum class MapElement {
        Tree,
        Ground,
    }
}
