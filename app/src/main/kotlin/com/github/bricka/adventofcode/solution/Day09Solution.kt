package com.github.bricka.adventofcode.solution

import com.github.bricka.adventofcode.Direction
import com.github.bricka.adventofcode.Grid
import com.github.bricka.adventofcode.OrthogonalDirection
import com.github.bricka.adventofcode.Point

class Day09Solution : Solution {
    override val day = 9

    override fun part1(input: String): String {
        var grid: Grid<MainboardItem> = inputToGrid(input)
        var anotherRun = true

        while (anotherRun) {
            println("Grid currently looks like:")
            println(grid.display { it.character.toString() })
            anotherRun = false

            grid
                .toEntries()
                .filter { (_, mi) -> mi == MainboardItem.Damaged }
                .forEach { (p, _) ->
                    val changes =
                        setOf(
                            ::couldBeVertical to MainboardItem.Vertical,
                            ::couldBeHorizontal to MainboardItem.Horizontal,
                            ::couldBeF to MainboardItem.F,
                            ::couldBeSeven to MainboardItem.Seven,
                            ::couldBeL to MainboardItem.L,
                            ::couldBeJ to MainboardItem.J,
                        )
                    changes
                        .firstOrNull { (pred, item) -> pred(grid, p) }
                        ?.let { (_, item) ->
                            anotherRun = true
                            grid = grid.set(p, item)
                        }
                }
        }

        return grid
            .toEntries()
            .sumOf { (point, item) -> timeForTrace(item, point) }
            .toString()
    }

    override fun part2(input: String): String {
        TODO()
    }

    private fun couldBeVertical(
        grid: Grid<MainboardItem>,
        point: Point,
    ): Boolean = canOnlyConnect(grid, point, setOf(Direction.Up, Direction.Down))

    private fun couldBeHorizontal(
        grid: Grid<MainboardItem>,
        point: Point,
    ): Boolean = canOnlyConnect(grid, point, setOf(Direction.Left, Direction.Right))

    private fun couldBeF(
        grid: Grid<MainboardItem>,
        point: Point,
    ): Boolean = canOnlyConnect(grid, point, setOf(Direction.Right, Direction.Down))

    private fun couldBeSeven(
        grid: Grid<MainboardItem>,
        point: Point,
    ): Boolean = canOnlyConnect(grid, point, setOf(Direction.Left, Direction.Down))

    private fun couldBeL(
        grid: Grid<MainboardItem>,
        point: Point,
    ): Boolean = canOnlyConnect(grid, point, setOf(Direction.Up, Direction.Right))

    private fun couldBeJ(
        grid: Grid<MainboardItem>,
        point: Point,
    ): Boolean = canOnlyConnect(grid, point, setOf(Direction.Up, Direction.Left))

    // We check that these directions connect, and no others
    private fun canOnlyConnect(
        grid: Grid<MainboardItem>,
        point: Point,
        directions: Set<OrthogonalDirection>,
    ): Boolean {
        val givenDirectionsConnect =
            directions.all { direction ->
                val nextPoint = point.inDirection(direction)
                val element = grid.elementAt(nextPoint)
                if (element == null) {
                    false
                } else {
                    when (direction) {
                        Direction.Up -> element.openBelow
                        Direction.Right -> element.openLeft
                        Direction.Down -> element.openAbove
                        Direction.Left -> element.openRight
                    }
                }
            }
        val otherDirectionsDoNotConnect =
            OrthogonalDirection
                .all()
                .minus(directions)
                .all { direction ->
                    val nextPoint = point.inDirection(direction)
                    val element = grid.elementAt(nextPoint)
                    if (element == null) {
                        true
                    } else {
                        when (direction) {
                            Direction.Up -> !element.openBelow
                            Direction.Right -> !element.openLeft
                            Direction.Down -> !element.openAbove
                            Direction.Left -> !element.openRight
                        }
                    }
                }

        return givenDirectionsConnect && otherDirectionsDoNotConnect
    }

    private fun timeForTrace(
        item: MainboardItem,
        point: Point,
    ): Long = (item.microseconds * (1 + point.y + (point.x * 1000))).toLong()

    private fun inputToGrid(input: String): Grid<MainboardItem> = Grid.fromString(input) { MainboardItem.fromChar(it) }

    enum class MainboardItem(
        val character: Char,
        val microseconds: Int,
        val openAbove: Boolean,
        val openRight: Boolean,
        val openBelow: Boolean,
        val openLeft: Boolean,
    ) {
        Obstruction('#', 0, false, false, false, false),
        Damaged('.', 0, true, true, true, true),
        Vertical('|', 2, true, false, true, false),
        Horizontal('-', 3, false, true, false, true),
        F('F', 5, false, true, true, false),
        Seven('7', 7, false, false, true, true),
        L('L', 11, true, true, false, false),
        J('J', 13, true, false, false, true),
        ;

        fun canBeConnected(): Boolean = this != MainboardItem.Obstruction

        companion object {
            fun fromChar(c: Char): MainboardItem =
                enumValues<MainboardItem>()
                    .first { it.character == c }
        }
    }
}
