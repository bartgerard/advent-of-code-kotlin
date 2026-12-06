package shared.geometry2d

import shared.spatial.Axis
import shared.spatial.Direction
import shared.toIntegers
import kotlin.math.absoluteValue

data class Point2dInt(
    val x: Int,
    val y: Int
) {
    companion object {
        val ZERO = Point2dInt(0, 0)

        fun parse(coordinate: String) = Point2dInt(coordinate.toIntegers())

        fun regionsFor(points: Collection<Point2dInt>): List<Rectangle2dInt> {
            val remaining = points.sortedWith(compareBy({ it.x }, { it.y })).toMutableSet()
            val regions = mutableListOf<Rectangle2dInt>()

            while (remaining.isNotEmpty()) {
                val point = remaining.first()

                val columns = (0..Int.MAX_VALUE).asSequence()
                    .map { i -> point + (Vector2dInt.EAST * i) }
                    .takeWhile { remaining.contains(it) }
                    .toList()
                val rows = (0..Int.MAX_VALUE).asSequence()
                    .map { i -> columns.map { it + Vector2dInt.SOUTH * i } }
                    .takeWhile { points -> points.all { remaining.contains(it) } }
                    .toList()

                remaining -= rows.flatten().toSet()
                regions += Rectangle2dInt(point.x..<(point.x + columns.size), point.y..<(point.y + rows.size))
            }

            return regions
        }
    }

    constructor(coordinates: List<Int>) : this(coordinates[0], coordinates[1])

    operator fun plus(p: Point2dInt) = Point2dInt(x + p.x, y + p.y)
    operator fun times(p: Point2dInt) = Point2dInt(x * p.x, y * p.y)

    fun manhattan(p: Point2dInt) = (x - p.x).absoluteValue + (y - p.y).absoluteValue

    // . . x . .      . . x . .      . . 2 . .
    // . x . x .      . x . x .      . 1 . 3 .
    // x . p . x  ->  s . p . x  ->  0 . p . 4
    // . x . x .      . x . x .      . 7 . 5 .
    // . . x . .      . . x . .      . . 6 . .
    fun pointsAtDistance(
        distance: Int
    ): List<Point2dInt> {
        // start was chosen in function of ORDINAL_DIRECTIONS order (first NE, SE, SW, NW)
        val start = this + Vector2dInt.WEST * distance
        val stepsAroundDiamond = Direction.ORDINAL_DIRECTIONS
            .flatMap { direction -> List(distance) { direction } }

        return stepsAroundDiamond
            .runningFold(start) { point, step -> point + step }
            .distinct()
    }

    operator fun minus(p: Point2dInt) = Vector2dInt(x - p.x, y - p.y)

    operator fun plus(v: Vector2dInt) = Point2dInt(x + v.x, y + v.y)

    @JvmName("plusVectors")
    operator fun plus(directions: Collection<Vector2dInt>) = directions.map { this + it }

    operator fun minus(v: Vector2dInt) = Point2dInt(x - v.x, y - v.y)

    operator fun plus(direction: Direction) = this + Vector2dInt.forDirection(direction)

    @JvmName("plusDirections")
    operator fun plus(directions: Collection<Direction>) = directions.map { this + it }

    operator fun minus(direction: Direction) = this - Vector2dInt.forDirection(direction)

    fun on(axis: Axis) = when (axis) {
        Axis.X -> x
        Axis.Y -> y
        Axis.Z -> error("Unsupported axis $axis")
    }

    fun mod(d: Dimension2d) = Point2dInt(x.mod(d.width), y.mod(d.height))

    fun modWidth(width: Int) = Point2dInt(x.mod(width), y)
    fun modX(d: Dimension2d) = modWidth(d.width)

    fun modHeight(height: Int) = Point2dInt(x, y.mod(height))
    fun modY(d: Dimension2d) = modHeight(d.height)

    fun neighbours(
        directions: List<Vector2dInt> = Vector2dInt.ORTHOGONAL_ADJACENT
    ) = directions.map { this + it }

    fun allDirectAndIndirectNeighbours(
        directions: List<Vector2dInt> = Vector2dInt.ORTHOGONAL_ADJACENT,
        predicate: (Point2dInt) -> Boolean
    ): List<Point2dInt> = allDirectAndIndirectNeighbours(directions) { _, next -> predicate(next) }

    /**
     * Breadth-first flood fill from this point; [predicate] decides whether a step from the current point to a
     * neighbouring, not yet seen point is allowed. Returns the reached points in visiting order, starting with this.
     */
    fun allDirectAndIndirectNeighbours(
        directions: List<Vector2dInt> = Vector2dInt.ORTHOGONAL_ADJACENT,
        predicate: (Point2dInt, Point2dInt) -> Boolean
    ): List<Point2dInt> {
        val nextPoints = ArrayDeque(listOf(this))
        val seen = hashSetOf(this)
        val visited = mutableListOf<Point2dInt>()

        while (nextPoints.isNotEmpty()) {
            val current = nextPoints.removeFirst()
            visited += current

            for (direction in directions) {
                val next = current + direction

                if (next !in seen && predicate(current, next)) {
                    seen += next
                    nextPoints += next
                }
            }
        }

        return visited
    }

    fun towards(p: Point2dInt): Vector2dInt = Vector2dInt(p.x - x, p.y - y)

    operator fun rangeTo(direction: Direction): Sequence<Point2dInt> = rangeTo(Vector2dInt.forDirection(direction))
    operator fun rangeTo(v: Vector2dInt): Sequence<Point2dInt> = generateSequence(0) { it + 1 }
        .map { this + v * it }

}