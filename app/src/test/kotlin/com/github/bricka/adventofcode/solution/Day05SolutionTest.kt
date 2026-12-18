package com.github.bricka.adventofcode.solution

import io.kotest.assertions.throwables.shouldThrow
import io.kotest.core.spec.style.FunSpec
import io.kotest.matchers.shouldBe
import java.math.BigInteger

class Day05SolutionTest :
    FunSpec({
        context("Actions") {
            context("No max digits") {
                context("Append") {
                    test("Handles zero") {
                        Day05Solution.Action.Append(BigInteger("3")).apply(BigInteger.ZERO, null) shouldBe BigInteger("3")
                    }

                    test("Appends correctly") {
                        Day05Solution.Action.Append(BigInteger("3")).apply(BigInteger("3"), null) shouldBe BigInteger("33")
                    }

                    test("Appends multi-digit value") {
                        Day05Solution.Action.Append(BigInteger("34")).apply(BigInteger("12"), null) shouldBe BigInteger("1234")
                    }

                    test("Appends zero") {
                        Day05Solution.Action.Append(BigInteger.ZERO).apply(BigInteger("5"), null) shouldBe BigInteger("50")
                    }

                    test("Appends zero to zero") {
                        Day05Solution.Action.Append(BigInteger.ZERO).apply(BigInteger.ZERO, null) shouldBe BigInteger.ZERO
                    }
                }

                context("Multiply") {
                    test("Handles zero") {
                        Day05Solution.Action.Multiply(BigInteger("11")).apply(BigInteger.ZERO, null) shouldBe BigInteger.ZERO
                    }

                    test("Multiplies correctly") {
                        Day05Solution.Action.Multiply(BigInteger("11")).apply(BigInteger("123"), null) shouldBe BigInteger("1353")
                    }

                    test("Multiplies by zero") {
                        Day05Solution.Action.Multiply(BigInteger.ZERO).apply(BigInteger("123"), null) shouldBe BigInteger.ZERO
                    }

                    test("Handles results larger than Long") {
                        Day05Solution.Action.Multiply(BigInteger("10")).apply(BigInteger("9223372036854775807"), null) shouldBe
                            BigInteger("92233720368547758070")
                    }
                }

                context("Divide") {
                    test("Divides exactly") {
                        Day05Solution.Action.Divide(BigInteger("2")).apply(BigInteger("40"), null) shouldBe BigInteger("20")
                    }

                    test("Truncates") {
                        Day05Solution.Action.Divide(BigInteger("2")).apply(BigInteger("81"), null) shouldBe BigInteger("40")
                    }

                    test("Handles zero") {
                        Day05Solution.Action.Divide(BigInteger("5")).apply(BigInteger.ZERO, null) shouldBe BigInteger.ZERO
                    }

                    test("Throws on divide by zero") {
                        shouldThrow<ArithmeticException> {
                            Day05Solution.Action.Divide(BigInteger.ZERO).apply(BigInteger("5"), null)
                        }
                    }
                }

                context("Replace") {
                    test("Replaces every match") {
                        Day05Solution.Action.Replace(BigInteger("1"), BigInteger("9")).apply(BigInteger("121"), null) shouldBe
                            BigInteger("929")
                    }

                    test("Leaves number unchanged when nothing matches") {
                        Day05Solution.Action.Replace(BigInteger("1"), BigInteger("9")).apply(BigInteger("40"), null) shouldBe
                            BigInteger("40")
                    }

                    test("Drops leading zeros") {
                        Day05Solution.Action.Replace(BigInteger("1"), BigInteger.ZERO).apply(BigInteger("10"), null) shouldBe
                            BigInteger.ZERO
                        Day05Solution.Action.Replace(BigInteger("1"), BigInteger.ZERO).apply(BigInteger("123"), null) shouldBe
                            BigInteger("23")
                    }

                    test("Handles single digit") {
                        Day05Solution.Action.Replace(BigInteger("5"), BigInteger("7")).apply(BigInteger("5"), null) shouldBe
                            BigInteger("7")
                    }

                    test("Replaces multi-digit sequences") {
                        Day05Solution.Action.Replace(BigInteger("12"), BigInteger("3")).apply(BigInteger("41212"), null) shouldBe
                            BigInteger("433")
                    }

                    test("Replaces with a longer sequence") {
                        Day05Solution.Action.Replace(BigInteger("2"), BigInteger("45")).apply(BigInteger("121"), null) shouldBe
                            BigInteger("1451")
                    }

                    test("Replaces non-overlapping matches left to right") {
                        Day05Solution.Action.Replace(BigInteger("11"), BigInteger("2")).apply(BigInteger("111"), null) shouldBe
                            BigInteger("21")
                    }
                }

                context("ToOctal") {
                    test("Handles zero") {
                        Day05Solution.Action.ToOctal.apply(BigInteger.ZERO, null) shouldBe BigInteger.ZERO
                    }

                    test("Leaves single octal digit unchanged") {
                        Day05Solution.Action.ToOctal.apply(BigInteger("7"), null) shouldBe BigInteger("7")
                    }

                    test("Converts eight") {
                        Day05Solution.Action.ToOctal.apply(BigInteger("8"), null) shouldBe BigInteger("10")
                    }

                    test("Converts multi-digit number") {
                        Day05Solution.Action.ToOctal.apply(BigInteger("40"), null) shouldBe BigInteger("50")
                    }
                }

                context("Backspace") {
                    test("Single digit becomes zero") {
                        Day05Solution.Action.Backspace.apply(BigInteger("7"), null) shouldBe BigInteger.ZERO
                    }

                    test("Removes last digit") {
                        Day05Solution.Action.Backspace.apply(BigInteger("1234"), null) shouldBe BigInteger("123")
                    }

                    test("Handles zero") {
                        Day05Solution.Action.Backspace.apply(BigInteger.ZERO, null) shouldBe BigInteger.ZERO
                    }

                    test("Removes trailing zero") {
                        Day05Solution.Action.Backspace.apply(BigInteger("10"), null) shouldBe BigInteger("1")
                    }
                }
            }

            context("Max digits") {
                context("Append") {
                    test("Returns input when result exceeds max digits") {
                        Day05Solution.Action.Append(BigInteger("34")).apply(BigInteger("12"), 3) shouldBe BigInteger("12")
                    }

                    test("Applies when result has exactly max digits") {
                        Day05Solution.Action.Append(BigInteger("34")).apply(BigInteger("12"), 4) shouldBe BigInteger("1234")
                    }
                }

                context("Multiply") {
                    test("Returns input when result exceeds max digits") {
                        Day05Solution.Action.Multiply(BigInteger("11")).apply(BigInteger("123"), 3) shouldBe BigInteger("123")
                    }

                    test("Applies when result has exactly max digits") {
                        Day05Solution.Action.Multiply(BigInteger("11")).apply(BigInteger("123"), 4) shouldBe BigInteger("1353")
                    }
                }

                context("Replace") {
                    test("Returns input when result exceeds max digits") {
                        Day05Solution.Action.Replace(BigInteger("2"), BigInteger("45")).apply(BigInteger("121"), 3) shouldBe
                            BigInteger("121")
                    }

                    test("Applies when result has exactly max digits") {
                        Day05Solution.Action.Replace(BigInteger("2"), BigInteger("45")).apply(BigInteger("121"), 4) shouldBe
                            BigInteger("1451")
                    }
                }

                context("ToOctal") {
                    test("Returns input when result exceeds max digits") {
                        Day05Solution.Action.ToOctal.apply(BigInteger("8"), 1) shouldBe BigInteger("8")
                    }

                    test("Applies when result has exactly max digits") {
                        Day05Solution.Action.ToOctal.apply(BigInteger("8"), 2) shouldBe BigInteger("10")
                    }
                }
            }
        }
        test("Part 1") {
            val input = "[9] [*9] [/2] [1->9] [oct] [bksp]"

            Day05Solution().part1(input) shouldBe "4268"
        }

        test("Part 2") {
            val input = "[9] [*9] [/2] [1->9] [oct] [bksp]"

            Day05Solution().part2(input) shouldBe "35332647"
        }
    })
