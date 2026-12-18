package com.github.bricka.adventofcode

data class Point(
    val x: Int,
    val y: Int,
) {
    fun isAfter(other: Point): Boolean = this.y > other.y || (this.y == other.y && this.x > other.x)

    operator fun plus(vector: Pair<Int, Int>): Point = Point(this.x + vector.first, this.y + vector.second)

    /**
     * The midpoint between this point and [other]. When a coordinate's midpoint is not a whole number,
     * it is rounded down (towards negative infinity).
     */
    fun pointHalfwayTo(other: Point): Point = Point(Math.floorDiv(this.x + other.x, 2), Math.floorDiv(this.y + other.y, 2))
}
