package com.github.bricka.adventofcode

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

    fun set(
        point: Point,
        item: T,
    ): Grid<T> {
        val newRows = this.rows.map { it.toMutableList() }
        newRows[point.y][point.x] = item
        return Grid(newRows)
    }

    fun display(displayElement: (T) -> String): String =
        this
            .mapEntries { _, e -> displayElement(e) }
            .joinToString("\n") { it.joinToString("") }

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
