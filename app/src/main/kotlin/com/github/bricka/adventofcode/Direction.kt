package com.github.bricka.adventofcode

sealed interface OrthogonalDirection : Direction {
    companion object {
        fun all(): Set<OrthogonalDirection> = setOf(Direction.Up, Direction.Right, Direction.Down, Direction.Left)
    }
}

sealed interface Direction {
    object Up : OrthogonalDirection

    object Right : OrthogonalDirection

    object Down : OrthogonalDirection

    object Left : OrthogonalDirection
}
