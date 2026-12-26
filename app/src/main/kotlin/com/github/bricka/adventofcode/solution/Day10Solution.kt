package com.github.bricka.adventofcode.solution

class Day10Solution : Solution {
    override val day = 10

    override fun part1(input: String): String {
        val instructions = parseInput(input)
        return runInstructions(2026, instructions).toString()
    }

    override fun part2(input: String): String = TODO()

    private tailrec fun runInstructions(
        value: Long,
        instructions: List<Instruction>,
    ): Long {
        val nextInstruction = instructions.firstOrNull() ?: return value
        return runInstructions(nextInstruction.execute(value), instructions.drop(1))
    }

    enum class ComparisonOperator {
        LessThan,
        GreaterThan,
        ;

        fun succeeds(
            accumulatorValue: Long,
            threshold: Long,
        ): Boolean =
            when (this) {
                LessThan -> accumulatorValue < threshold
                GreaterThan -> accumulatorValue > threshold
            }
    }

    sealed interface Operand {
        fun valueWithAccumulator(accumulatorValue: Long): Long

        data class Number(
            val value: Long,
        ) : Operand {
            override fun valueWithAccumulator(accumulatorValue: Long): Long = value
        }

        object Accumulator : Operand {
            override fun valueWithAccumulator(accumulatorValue: Long): Long = accumulatorValue
        }
    }

    sealed interface Instruction {
        fun execute(accumulatorValue: Long): Long

        data class Add(
            val op1: Operand,
            val op2: Operand,
        ) : Instruction {
            override fun execute(accumulatorValue: Long): Long =
                op1.valueWithAccumulator(accumulatorValue) + op2.valueWithAccumulator(accumulatorValue)
        }

        data class Subtract(
            val op1: Operand,
            val op2: Operand,
        ) : Instruction {
            override fun execute(accumulatorValue: Long): Long =
                op1.valueWithAccumulator(accumulatorValue) - op2.valueWithAccumulator(accumulatorValue)
        }

        data class IfAccumulator(
            val comparison: ComparisonOperator,
            val threshold: Long,
            val instruction: Instruction,
        ) : Instruction {
            override fun execute(accumulatorValue: Long): Long =
                if (comparison.succeeds(accumulatorValue, threshold)) {
                    instruction.execute(accumulatorValue)
                } else {
                    accumulatorValue
                }
        }
    }

    private fun parseInput(input: String): List<Instruction> = input.trim().lines().map(::parseLine)

    private fun parseLine(line: String): Instruction {
        val match = INSTRUCTION_REGEX.matchEntire(line) ?: error("Cannot parse instruction: $line")
        val (op1Str, operator, op2Str, comparisonStr, thresholdStr) = match.destructured

        val op1 = parseOperand(op1Str)
        val op2 = parseOperand(op2Str)
        val instruction =
            when (operator) {
                "+" -> Instruction.Add(op1, op2)
                "-" -> Instruction.Subtract(op1, op2)
                else -> error("Unknown operator: $operator")
            }

        // The condition groups are empty when the line has no "if" clause
        return when (comparisonStr) {
            "" -> instruction
            "<" -> Instruction.IfAccumulator(ComparisonOperator.LessThan, thresholdStr.toLong(), instruction)
            ">" -> Instruction.IfAccumulator(ComparisonOperator.GreaterThan, thresholdStr.toLong(), instruction)
            else -> error("Unknown comparison: $comparisonStr")
        }
    }

    private fun parseOperand(operand: String): Operand =
        when (operand) {
            "acc" -> Operand.Accumulator
            else -> Operand.Number(operand.toLong())
        }

    companion object {
        private val INSTRUCTION_REGEX =
            Regex("""acc = (acc|-?\d+) ([+-]) (acc|-?\d+)(?: if acc ([<>]) (-?\d+))?""")
    }
}
