package shared.geometry3d

import shared.spatial.Axis
import kotlin.math.absoluteValue
import kotlin.math.sqrt

data class Point3dLong(
    val x: Long,
    val y: Long,
    val z: Long = 0L
) {
    companion object {
        val ZERO = Point3dLong(0L, 0L, 0L)
    }

    constructor(values: List<Long>) : this(values[0], values[1], values[2])

    operator fun plus(p: Point3dLong) = Point3dLong(x + p.x, y + p.y, z + p.z)
    operator fun plus(v: Vector3dLong) = Point3dLong(x + v.x, y + v.y, z + v.z)

    operator fun minus(p: Point3dLong) = Vector3dLong(x - p.x, y - p.y, z - p.z)
    operator fun minus(v: Vector3dLong) = Point3dLong(x - v.x, y - v.y, z - v.z)

    operator fun times(p: Point3dLong) = Point3dLong(x * p.x, y * p.y, z * p.z)

    fun manhattanDistanceTo(p: Point3dLong) = (x - p.x).absoluteValue + (y - p.y).absoluteValue + (z - p.z).absoluteValue
    fun squaredEuclideanDistanceTo(p: Point3dLong) = (x - p.x) * (x - p.x) + (y - p.y) * (y - p.y) + (z - p.z) * (z - p.z)
    fun euclideanDistanceTo(p: Point3dLong) = sqrt(squaredEuclideanDistanceTo(p).toDouble())

    fun toDouble() = Point3dDouble(x.toDouble(), y.toDouble(), z.toDouble())

    fun on(axis: Axis) = when (axis) {
        Axis.X -> x
        Axis.Y -> y
        Axis.Z -> z
    }

    fun neighbours(
        directions: List<Vector3dLong> = Vector3dLong.ORTHOGONAL_ADJACENT
    ) = directions.map { this + it }

    override fun toString() = "p($x, $y, $z)"
}
