package com.github.bricka.adventofcode

data class Point(
    val x: Int,
    val y: Int,
)

class Grid<T : Any>(
    private val rows: List<List<T>>,
) {
    fun forEachEntry(action: (Point, T) -> Unit) {
        rows.forEachIndexed { y, row ->
            row.forEachIndexed { x, elem ->
                action(Point(x, y), elem)
            }
        }
    }

    fun rowAt(index: Int): List<T> = rows[index]

    fun elementAt(point: Point): T? = rows.getOrNull(point.y)?.getOrNull(point.x)

    companion object {
        fun <T : Any> fromString(
            input: String,
            charToElement: (Char) -> T,
        ): Grid<T> =
            Grid(
                input
                    .trim()
                    .lines()
                    .map { line -> line.toList().map { charToElement(it) } },
            )
    }
}
