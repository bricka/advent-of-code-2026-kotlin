package com.github.bricka.adventofcode.solution

import io.kotest.core.spec.style.FunSpec
import io.kotest.matchers.shouldBe

class Day08SolutionTest :
    FunSpec({
        test("Part 1") {
            val input =
                """
Seed: abcde
Password start: 60
Password length: 8
""".trim()

            Day08Solution().part1(input) shouldBe "dceacbed"
        }
    })
