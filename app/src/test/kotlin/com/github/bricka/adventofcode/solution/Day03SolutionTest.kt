package com.github.bricka.adventofcode.solution

import io.kotest.core.spec.style.FunSpec
import io.kotest.matchers.shouldBe

class Day03SolutionTest :
    FunSpec({
        context("Part 1") {
            context("one square") {
                test("large square in corners") {
                    val input =
                        """
                        #...#
                        .....
                        .....
                        .....
                        #...#
                        """.trimIndent()
                    Day03Solution().part1(input) shouldBe "1"
                }

                test("offset square") {
                    val input =
                        """
                        .#..#
                        .....
                        .....
                        .#..#
                        .....
                        """.trimIndent()
                    Day03Solution().part1(input) shouldBe "1"
                }

                test("size-1 square") {
                    val input =
                        """
                        .....
                        .....
                        .##..
                        .##..
                        .....
                        """.trimIndent()
                    Day03Solution().part1(input) shouldBe "1"
                }

                test("noisy grid") {
                    val input =
                        """
                        #.###
                        .##.#
                        ##.##
                        .#.#.
                        .##.#
                        """.trimIndent()
                    Day03Solution().part1(input) shouldBe "1"
                }
            }

            context("two squares") {
                test("nested squares") {
                    val input =
                        """
                        #..#
                        .##.
                        .##.
                        #..#
                        """.trimIndent()
                    Day03Solution().part1(input) shouldBe "2"
                }

                test("squares sharing a corner") {
                    val input =
                        """
                        #...#
                        .....
                        ..#.#
                        .....
                        #.#.#
                        """.trimIndent()
                    Day03Solution().part1(input) shouldBe "2"
                }

                test("overlapping squares") {
                    val input =
                        """
                        #...#..
                        .......
                        ..#...#
                        .......
                        #...#..
                        .......
                        ..#...#
                        """.trimIndent()
                    Day03Solution().part1(input) shouldBe "2"
                }

                test("separate squares") {
                    val input =
                        """
                        .##..
                        .##.#
                        .....
                        #.##.
                        ..##.
                        """.trimIndent()
                    Day03Solution().part1(input) shouldBe "2"
                }
            }

            test("five squares") {
                val input =
                    """
                    #.#.#
                    .....
                    #.#.#
                    .....
                    #.#.#
                    """.trimIndent()
                Day03Solution().part1(input) shouldBe "5"
            }

            test("all trees") {
                val input =
                    """
                    #####
                    #####
                    #####
                    #####
                    #####
                    """.trimIndent()
                Day03Solution().part1(input) shouldBe "30"
            }
        }

        context("Part 2") {
            context("one square") {
                test("axis-aligned square") {
                    val input =
                        """
                        #...#
                        .....
                        .....
                        .....
                        #...#
                        """.trimIndent()
                    Day03Solution().part2(input) shouldBe "1"
                }

                test("tilted square") {
                    val input =
                        """
                        .#...
                        ....#
                        .....
                        #....
                        ...#.
                        """.trimIndent()
                    Day03Solution().part2(input) shouldBe "1"
                }

                test("diamond") {
                    val input =
                        """
                        ..#..
                        .....
                        #...#
                        .....
                        ..#..
                        """.trimIndent()
                    Day03Solution().part2(input) shouldBe "1"
                }

                test("large tilted square") {
                    val input =
                        """
                        ....#..
                        .......
                        #......
                        .......
                        ......#
                        .......
                        ..#....
                        """.trimIndent()
                    Day03Solution().part2(input) shouldBe "1"
                }
            }

            context("six squares") {
                test("axis-aligned lattice") {
                    val input =
                        """
                        #..#..#
                        .......
                        .......
                        #..#..#
                        .......
                        .......
                        #..#..#
                        """.trimIndent()
                    Day03Solution().part2(input) shouldBe "6"
                }

                test("tilted lattice") {
                    val input =
                        """
                        ..#....
                        ....#..
                        .#....#
                        ...#...
                        #....#.
                        ..#....
                        ....#..
                        """.trimIndent()
                    Day03Solution().part2(input) shouldBe "6"
                }
            }

            test("noisy grid") {
                val input =
                    """
                    #.###
                    .##.#
                    ##.##
                    .#.#.
                    .##.#
                    """.trimIndent()
                Day03Solution().part2(input) shouldBe "5"
            }

            test("all trees") {
                val input =
                    """
                    #######
                    #######
                    #######
                    #######
                    #######
                    #######
                    #######
                    """.trimIndent()
                Day03Solution().part2(input) shouldBe "196"
            }
        }
    })
