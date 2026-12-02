package com.github.bricka.adventofcode.solution

import com.github.bricka.adventofcode.Grid
import com.github.bricka.adventofcode.Point

class Day03Solution : Solution {
    override val day = 3

    override fun part1(input: String): String {
        val grid = buildGrid(input)
        return grid
            .mapEntries { point, elem ->
                if (elem == MapElement.Tree) {
                    treeCountRightOf(grid, point)
                } else {
                    null
                }
            }.flatten()
            .filterNotNull()
            .sum()
            .toString()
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

    override fun part2(input: String): String {
        val grid = buildGrid(input)
        return grid
            .mapEntries { point, elem ->
                if (elem == MapElement.Tree) {
                    treeCountAfter(grid, point)
                } else {
                    null
                }
            }.flatten()
            .filterNotNull()
            .sum()
            .toString()
    }

    private fun treeCountAfter(
        grid: Grid<MapElement>,
        startingPoint: Point,
    ): Int =
        grid
            .toEntries()
            .filter { (point, elem) -> point.isAfter(startingPoint) }
            .filter { (_, elem) -> elem == MapElement.Tree }
            .count { (point, _) ->
                val vector = Pair(point.x - startingPoint.x, point.y - startingPoint.y)
                val corner3 = startingPoint + Pair(0 - vector.second, vector.first)
                val corner4 = point + vector

                grid.elementAt(corner3) == MapElement.Tree && grid.elementAt(corner4) == MapElement.Tree
            }

    private fun buildGrid(input: String): Grid<MapElement> =
        Grid.fromString(input) { c ->
            when (c) {
                '#' -> MapElement.Tree
                '.' -> MapElement.Ground
                else -> error("Invalid character: $c")
            }
        }

    enum class MapElement {
        Tree,
        Ground,
    }
}
