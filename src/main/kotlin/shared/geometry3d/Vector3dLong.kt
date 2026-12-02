package shared.geometry3d

import shared.spatial.Axis
import kotlin.math.absoluteValue
import kotlin.math.sqrt

data class Vector3dLong(
    val x: Long,
    val y: Long,
    val z: Long = 0L
) {
    companion object {
        val ZERO = Vector3dLong(0L, 0L, 0L)

        val SURROUNDING = (-1L..1L).flatMap { x ->
            (-1L..1L).flatMap { y ->
                (-1L..1L).map { z -> Vector3dLong(x, y, z) }
            }
        } - ZERO

        val ORTHOGONAL_ADJACENT = SURROUNDING.filter { it.x.absoluteValue + it.y.absoluteValue + it.z.absoluteValue == 1L }
        val DIAGONAL_ADJACENT = SURROUNDING - ORTHOGONAL_ADJACENT.toSet()
    }

    constructor(values: List<Long>) : this(values[0], values[1], values[2])
    constructor(values: Map<Axis, Long>) : this(values[Axis.X] ?: 0L, values[Axis.Y] ?: 0L, values[Axis.Z] ?: 0L)

    operator fun plus(v: Vector3dLong) = Vector3dLong(x + v.x, y + v.y, z + v.z)
    operator fun minus(v: Vector3dLong) = Vector3dLong(x - v.x, y - v.y, z - v.z)
    operator fun unaryMinus() = Vector3dLong(-x, -y, -z)

    operator fun times(scalar: Int) = Vector3dLong(x * scalar, y * scalar, z * scalar)
    operator fun times(scalar: Long) = Vector3dLong(x * scalar, y * scalar, z * scalar)

    operator fun div(scalar: Int) = Vector3dLong(x / scalar, y / scalar, z / scalar)
    operator fun div(scalar: Long) = Vector3dLong(x / scalar, y / scalar, z / scalar)

    fun squaredLength() = x * x + y * y + z * z
    fun length() = sqrt(squaredLength().toDouble())

    infix fun dot(v: Vector3dLong) = x * v.x + y * v.y + z * v.z

    infix fun cross(v: Vector3dLong) = Vector3dLong(
        y * v.z - z * v.y,
        z * v.x - x * v.z,
        x * v.y - y * v.x
    )

    fun toDouble() = Vector3dDouble(x.toDouble(), y.toDouble(), z.toDouble())

    fun on(axis: Axis) = when (axis) {
        Axis.X -> x
        Axis.Y -> y
        Axis.Z -> z
    }

}
