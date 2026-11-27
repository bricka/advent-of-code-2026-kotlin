package com.github.bricka.adventofcode.solution

import io.kotest.core.spec.style.FunSpec
import io.kotest.matchers.shouldBe
import java.io.File

class Day01SolutionTest :
    FunSpec({
        context("Part 1") {
            test("it works with test data") {
                val input = File("../input/test/01-test").readText()

                Day01Solution().part1(input) shouldBe "186276"
            }
        }

        context("Part 2") {
            test("it works with test data") {
                val input = File("../input/test/01-test").readText()

                Day01Solution().part2(input) shouldBe "193050"
            }
        }
    })
