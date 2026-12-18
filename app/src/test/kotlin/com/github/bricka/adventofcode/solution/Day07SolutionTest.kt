package com.github.bricka.adventofcode.solution

import io.kotest.core.spec.style.FunSpec
import io.kotest.matchers.shouldBe

class Day07SolutionTest :
    FunSpec({
        test("Part 1") {
            val input =
                """
A is at 10606,13707
B is +17,-161 from A
C is -91,+60 from D
E is at 10379,13888
G is +0,-0 from H
SHOVEL is between F and C
F is at 9960,13817
D is between E and B
""".trim()
            Day07Solution().part1(input) shouldBe "10185,13797"
        }
    })
