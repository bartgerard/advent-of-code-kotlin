package aock2022

import shared.geometry3d.Point3dLong
import shared.toLongs

data class Year2022Day18(
    private val cubes: Set<Point3dLong>,
) {
    constructor(input: String) : this(
        input.lines()
            .map { it.toLongs() }
            .map { Point3dLong(it) }
            .toSet()
    )

    fun partOne() = cubes.sumOf { cube ->
        cube.neighbours().count { it !in cubes }
    }

    fun partTwo() = exteriorAir().let { exterior ->
        cubes.sumOf { cube ->
            cube.neighbours().count { it in exterior }
        }
    }

    private fun exteriorAir(): Set<Point3dLong> {
        val xs = paddedRange { it.x }
        val ys = paddedRange { it.y }
        val zs = paddedRange { it.z }

        // ##
        // #. <- air
        // ##
        fun Point3dLong.isOpenAir() = x in xs && y in ys && z in zs && this !in cubes

        tailrec fun fill(
            frontier: Set<Point3dLong>,
            visited: Set<Point3dLong>
        ): Set<Point3dLong> =
            if (frontier.isEmpty()) {
                visited
            } else {
                val next = frontier
                    .flatMap { it.neighbours() }
                    .filter { it.isOpenAir() && it !in visited }
                    .toSet()
                fill(next, visited + next)
            }

        val start = setOf(Point3dLong(xs.first, ys.first, zs.first))
        return fill(start, start)
    }

    private fun paddedRange(selector: (Point3dLong) -> Long) = (cubes.minOf(selector) - 1)..(cubes.maxOf(selector) + 1)
}
