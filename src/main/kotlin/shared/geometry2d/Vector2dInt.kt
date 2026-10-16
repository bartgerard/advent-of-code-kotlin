package shared.geometry2d

import shared.spatial.Direction
import kotlin.math.acos
import kotlin.math.atan2
import kotlin.math.sign
import kotlin.math.sqrt

data class Vector2dInt(
    val x: Int,
    val y: Int
) {
    companion object {
        val ZERO = Vector2dInt(0, 0)

        // indexed by Direction.ordinal, so the vectors are defined once, by Direction
        private val BY_DIRECTION = Direction.entries.map { Vector2dInt(it.dx, it.dy) }

        val NORTH_WEST = forDirection(Direction.NORTH_WEST)
        val NORTH = forDirection(Direction.NORTH)
        val NORTH_EAST = forDirection(Direction.NORTH_EAST)
        val EAST = forDirection(Direction.EAST)
        val SOUTH_EAST = forDirection(Direction.SOUTH_EAST)
        val SOUTH = forDirection(Direction.SOUTH)
        val SOUTH_WEST = forDirection(Direction.SOUTH_WEST)
        val WEST = forDirection(Direction.WEST)

        val HORIZONTAL_ADJACENT = Direction.HORIZONTAL.map(::forDirection)
        val VERTICAL_ADJACENT = Direction.VERTICAL.map(::forDirection)

        val ORTHOGONAL_ADJACENT = Direction.ORTHOGONAL.map(::forDirection)
        val DIAGONAL_ADJACENT = Direction.DIAGONAL.map(::forDirection)

        val SURROUNDING = ORTHOGONAL_ADJACENT + DIAGONAL_ADJACENT

        val KNIGHT_MOVES = listOf(
            Vector2dInt(-2, -1), Vector2dInt(-1, -2), // NW combinations
            Vector2dInt(1, -2), Vector2dInt(2, -1),   // NE combinations
            Vector2dInt(2, 1), Vector2dInt(1, 2),     // SE combinations
            Vector2dInt(-1, 2), Vector2dInt(-2, 1)    // SW combinations
        )

        fun forDirection(direction: Direction): Vector2dInt = BY_DIRECTION[direction.ordinal]
    }

    constructor(coordinates: List<Int>) : this(coordinates[0], coordinates[1])

    operator fun times(scalar: Int) = Vector2dInt(x * scalar, y * scalar)

    fun orthogonal() = buildSet {
        if (x != 0) add(Vector2dInt(x, 0))
        if (y != 0) add(Vector2dInt(0, y))
        if (x == 0 && y == 0) add(ZERO)
    }

    fun orthogonalOptions() = buildList {
        when {
            x != 0 && y != 0 -> {
                add(buildList {
                    add(Vector2dInt(x, 0))
                    add(Vector2dInt(0, y))
                })
                add(buildList {
                    add(Vector2dInt(0, y))
                    add(Vector2dInt(x, 0))
                })
            }

            x != 0 -> add(listOf(Vector2dInt(x, 0)))
            y != 0 -> add(listOf(Vector2dInt(0, y)))
            else -> add(listOf(ZERO))
        }
    }

    fun sign() = Vector2dInt(x.sign, y.sign)

    fun slope() = this.y.toDouble() / this.x.toDouble()

    fun side() = when {
        this.x < 0 -> "left"
        this.x > 0 -> "right"
        else -> when {
            this.y < 0 -> "top"
            this.y > 0 -> "bottom"
            else -> "center"
        }
    }

    fun length() = sqrt((this.x * this.x + this.y * this.y).toDouble())

    fun dot(v: Vector2dInt) = x * v.x + y * v.y
    fun cross(v: Vector2dInt) = x * v.y - y * v.x // fictional z

    fun angleTo(v: Vector2dInt): Angle {
        val lengths = this.length() * v.length()

        if (lengths == 0.0) {
            return Angle(0.0)
        }

        val cosTheta = (this.dot(v) / lengths).coerceIn(-1.0, 1.0)

        return Angle(acos(cosTheta))
    }

    fun signedAnleTo(v: Vector2dInt): Angle {
        val lengths = this.length() * v.length()

        if (lengths == 0.0) {
            return Angle(0.0)
        }

        val cosTheta = (this.dot(v) / lengths).coerceIn(-1.0, 1.0)
        val sinTheta = this.cross(v) / lengths

        return Angle(atan2(sinTheta, cosTheta))
    }
}