package aock2018

import shared.frequencies
import shared.geometry2d.Rectangle2dInt

data class Year2018Day03(
    private val claims: List<Claim>
) {
    constructor(input: String) : this(
        input.lines()
            .map(Claim::parse)
    )

    private val coverage by lazy {
        claims.asSequence()
            .flatMap { it.area.points() }
            .frequencies()
    }

    fun partOne() = coverage.count { it.value >= 2 }

    fun partTwo() = claims.single { claim ->
        claim.area.points()
            .all { coverage[it] == 1 }
    }.id
}

data class Claim(val id: Int, val area: Rectangle2dInt) {
    companion object {
        private val regex = """#(\d+) @ (\d+),(\d+): (\d+)x(\d+)""".toRegex()

        fun parse(line: String): Claim {
            val (id, left, top, width, height) = regex.matchEntire(line)!!.destructured
                .toList()
                .map(String::toInt)
            return Claim(id, Rectangle2dInt(left..<left + width, top..<top + height))
        }
    }
}