package com.github.bricka.adventofcode.solution

import com.github.bricka.adventofcode.Grid
import com.github.bricka.adventofcode.Point
import java.math.BigInteger

class Day05Solution : Solution {
    override val day = 5

    override fun part1(input: String): String {
        val actions = parseInputToActions(input)
        val frontier: MutableList<Pair<BigInteger, Int>> =
            mutableListOf(
                BigInteger.ZERO to 0,
            )
        val visited: MutableSet<BigInteger> = mutableSetOf()

        while (true) {
            val (value, buttonPressesSoFar) = frontier.removeFirstOrNull() ?: break
            visited.add(value)
            if (buttonPressesSoFar == 3) {
                continue
            }

            actions.forEach { action ->
                frontier.addLast(
                    Pair(action.apply(value, null), buttonPressesSoFar + 1),
                )
            }
        }

        return visited.fold(BigInteger.ZERO) { prev, curr -> prev + curr }.toString()
    }

    override fun part2(input: String): String {
        val actions = parseInputToActions(input)
        val frontier: MutableList<BigInteger> = mutableListOf(BigInteger.ZERO)
        val visited: MutableSet<BigInteger> = mutableSetOf()

        while (true) {
            val value = frontier.removeFirstOrNull() ?: break
            if (visited.contains(value)) {
                continue
            }
            visited.add(value)

            actions.forEach { action ->
                frontier.addLast(action.apply(value, 4))
            }
        }

        return visited.fold(BigInteger.ZERO) { prev, curr -> prev + curr }.toString()
    }

    private fun parseInputToActions(input: String): Set<Action> =
        input
            .trim()
            .split(" ")
            .map { s ->
                PARSER_HANDLERS.firstNotNullOfOrNull { (regex, handler) ->
                    regex.matchEntire(s)?.let(handler)
                } ?: error("No parser matches $s")
            }.toSet()

    sealed class Action {
        fun apply(
            current: BigInteger,
            maxDigits: Int?,
        ): BigInteger {
            val result = applyAction(current)
            return if (maxDigits != null && result.toString().length > maxDigits) {
                current
            } else {
                result
            }
        }

        protected abstract fun applyAction(current: BigInteger): BigInteger

        data class Append(
            val value: BigInteger,
        ) : Action() {
            override fun applyAction(current: BigInteger): BigInteger =
                if (current == BigInteger.ZERO) {
                    value
                } else {
                    (current.toString() + value.toString()).toBigInteger()
                }
        }

        data class Multiply(
            val value: BigInteger,
        ) : Action() {
            override fun applyAction(current: BigInteger): BigInteger = current * value
        }

        data class Divide(
            val value: BigInteger,
        ) : Action() {
            override fun applyAction(current: BigInteger): BigInteger = current / value
        }

        data class Replace(
            val from: BigInteger,
            val to: BigInteger,
        ) : Action() {
            override fun applyAction(current: BigInteger): BigInteger =
                current
                    .toString()
                    .replace(from.toString(), to.toString())
                    .toBigInteger()
        }

        object ToOctal : Action() {
            override fun applyAction(current: BigInteger): BigInteger = current.toString(8).toBigInteger()
        }

        object Backspace : Action() {
            override fun applyAction(current: BigInteger): BigInteger {
                val s = current.toString()
                return if (s.length == 1) {
                    BigInteger.ZERO
                } else {
                    s.substring(0, s.length - 1).toBigInteger()
                }
            }
        }
    }

    companion object {
        private val PARSER_HANDLERS: Collection<Pair<Regex, (MatchResult) -> Action>> =
            setOf(
                Regex("""\[(\d+)\]""") to { Action.Append(it.groups[1]!!.value.toBigInteger()) },
                Regex("""\[\*(\d+)\]""") to { Action.Multiply(it.groups[1]!!.value.toBigInteger()) },
                Regex("""\[/(\d+)\]""") to { Action.Divide(it.groups[1]!!.value.toBigInteger()) },
                Regex("""\[(\d+)->(\d+)\]""") to
                    { Action.Replace(it.groups[1]!!.value.toBigInteger(), it.groups[2]!!.value.toBigInteger()) },
                Regex("""\[oct\]""") to { Action.ToOctal },
                Regex("""\[bksp\]""") to { Action.Backspace },
            )
    }
}
