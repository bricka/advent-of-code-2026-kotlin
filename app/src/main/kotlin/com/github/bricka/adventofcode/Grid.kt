package com.github.bricka.adventofcode

data class Point(
    val x: Int,
    val y: Int,
) {
    fun isAfter(other: Point): Boolean = this.y > other.y || (this.y == other.y && this.x > other.x)

    operator fun plus(vector: Pair<Int, Int>): Point = Point(this.x + vector.first, this.y + vector.second)
}

class Grid<T : Any>(
    private val rows: List<List<T>>,
) {
    fun <R> mapEntries(action: (Point, T) -> R): List<List<R>> =
        rows.mapIndexed { y, row ->
            row.mapIndexed { x, elem ->
                action(Point(x, y), elem)
            }
        }

    fun forEachEntry(action: (Point, T) -> Unit) {
        this.mapEntries(action)
    }

    fun rowAt(index: Int): List<T> = rows[index]

    fun elementAt(point: Point): T? = rows.getOrNull(point.y)?.getOrNull(point.x)

    fun toEntries(): List<Pair<Point, T>> =
        this.rows
            .flatMapIndexed { y, row ->
                row.mapIndexed { x, elem -> Pair(Point(x, y), elem) }
            }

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
