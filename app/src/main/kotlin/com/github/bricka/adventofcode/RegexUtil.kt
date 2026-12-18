package com.github.bricka.adventofcode

object RegexUtil {
    fun <T> tryParserHandlers(
        input: String,
        parserHandlers: Collection<Pair<Regex, (MatchResult) -> T>>,
    ): T? = parserHandlers.firstNotNullOfOrNull { (regex, handler) -> regex.matchEntire(input)?.let(handler) }
}
