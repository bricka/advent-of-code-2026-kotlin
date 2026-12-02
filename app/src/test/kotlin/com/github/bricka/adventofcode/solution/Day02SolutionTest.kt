package com.github.bricka.adventofcode.solution

import com.github.bricka.adventofcode.solution.Day02Solution.Waypoint
import io.kotest.core.spec.style.FunSpec
import io.kotest.matchers.shouldBe
import java.io.File

class Day02SolutionTest :
    FunSpec({
        context("Waypoint") {
            context("distanceTo") {
                test("to next works") {
                    Waypoint.Red.distanceTo(Waypoint.Orange) shouldBe 1
                    Waypoint.Orange.distanceTo(Waypoint.Blue) shouldBe 3
                }

                test("to same works") {
                    Waypoint.Red.distanceTo(Waypoint.Red) shouldBe 6
                    Waypoint.Blue.distanceTo(Waypoint.Blue) shouldBe 6
                }

                test("to behind works") {
                    Waypoint.Violet.distanceTo(Waypoint.Blue) shouldBe 5
                }
            }
        }

        context("Part 1") {
            test("obbvb") {
                Day02Solution().part1("obbvb") shouldBe "16"
            }

            test("roygbv") {
                Day02Solution().part1("roygbv") shouldBe "11"
            }

            test("vbgyor") {
                Day02Solution().part1("vbgyor") shouldBe "30"
            }

            test("vvvvvv") {
                Day02Solution().part1("vvvvvv") shouldBe "35"
            }
        }

        context("Part 2") {
            test("rybryb") {
                Day02Solution().part2("rybryb") shouldBe "32"
            }

            test("vrvbvg") {
                Day02Solution().part2("vrvbvg") shouldBe "33"
            }

            test("groovyyoyo") {
                Day02Solution().part2("groovyyoyo") shouldBe "55"
            }

            test("roygbvroygbvroygbv") {
                Day02Solution().part2("roygbvroygbvroygbv") shouldBe "103"
            }
        }
    })
