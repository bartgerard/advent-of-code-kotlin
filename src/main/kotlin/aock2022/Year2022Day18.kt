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

    fun partTwo() = 0L
}