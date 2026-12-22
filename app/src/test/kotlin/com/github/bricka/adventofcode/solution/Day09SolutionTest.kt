package com.github.bricka.adventofcode.solution

import io.kotest.core.spec.style.FunSpec
import io.kotest.matchers.shouldBe

class Day09SolutionTest :
    FunSpec({
        context("Part 1") {
            test("Example 1") {
                val input =
                    """
...#..
......
F...F.
L..7..
......
...#..
""".trim()

                Day09Solution().part1(input) shouldBe "290521"
            }

            test("Example 2") {
                val input =
                    """
F-7
|#|
L-J
""".trim()

                Day09Solution().part1(input) shouldBe "50104"
            }

            test("Example 3") {
                val input =
                    """
..........
.|.F..|...
..|....-..
...L.F-..J
L...#...-.
.....-...|
..7#L..|..
|.........
..||..-.-.
..........

""".trim()

                Day09Solution().part1(input) shouldBe "1853455"
            }
        }
    })
