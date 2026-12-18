package com.github.bricka.adventofcode

import io.kotest.core.spec.style.FunSpec
import io.kotest.matchers.shouldBe

class PointTest :
    FunSpec({
        context("isAfter") {
            test("a point on a later row is after, regardless of x") {
                Point(0, 2).isAfter(Point(5, 1)) shouldBe true
            }

            test("a point on an earlier row is not after, regardless of x") {
                Point(5, 1).isAfter(Point(0, 2)) shouldBe false
            }

            test("on the same row, a point with a larger x is after") {
                Point(3, 1).isAfter(Point(2, 1)) shouldBe true
            }

            test("on the same row, a point with a smaller x is not after") {
                Point(2, 1).isAfter(Point(3, 1)) shouldBe false
            }

            test("a point is not after itself") {
                Point(2, 1).isAfter(Point(2, 1)) shouldBe false
            }
        }

        context("plus") {
            test("adds a positive vector") {
                Point(1, 2) + Pair(3, 4) shouldBe Point(4, 6)
            }

            test("adds a negative vector") {
                Point(1, 2) + Pair(-3, -4) shouldBe Point(-2, -2)
            }

            test("adding a zero vector returns an equal point") {
                Point(1, 2) + Pair(0, 0) shouldBe Point(1, 2)
            }
        }

        context("pointHalfwayTo") {
            test("finds the midpoint when it is a whole number") {
                Point(2, 4).pointHalfwayTo(Point(6, 10)) shouldBe Point(4, 7)
            }

            test("is symmetric") {
                Point(6, 10).pointHalfwayTo(Point(2, 4)) shouldBe Point(4, 7)
            }

            test("the midpoint of a point with itself is that point") {
                Point(3, 5).pointHalfwayTo(Point(3, 5)) shouldBe Point(3, 5)
            }

            test("rounds down when the midpoint is not a whole number") {
                Point(0, 0).pointHalfwayTo(Point(3, 5)) shouldBe Point(1, 2)
            }

            test("rounds down towards negative infinity for negative coordinates") {
                Point(0, 0).pointHalfwayTo(Point(-3, -5)) shouldBe Point(-2, -3)
            }

            test("works with points in different quadrants") {
                Point(-4, 6).pointHalfwayTo(Point(8, -2)) shouldBe Point(2, 2)
            }
        }
    })
