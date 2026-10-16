package shared.geometry2d

import shared.spatial.Direction

data class Area2dInt(
    val points: Set<Point2dInt>
) {
    companion object {
        fun areas(points: List<Point2dInt>): List<Area2dInt> {
            val remaining = points.toMutableSet()
            val areas = mutableListOf<Area2dInt>()

            while (remaining.isNotEmpty()) {
                val region = remaining.first()
                    .allDirectAndIndirectNeighbours(Vector2dInt.ORTHOGONAL_ADJACENT) { it in remaining }
                    .toSet()

                remaining -= region
                areas += Area2dInt(region)
            }

            return areas
        }
    }

    val area get() = points.size
    val perimeter get() = sides().sum()

    fun sides(): List<Int> {
        val borders: Map<Point2dInt, MutableSet<Direction>> = points.associateWith { point ->
            Direction.ORTHOGONAL.filter { !points.contains(point + it) }.toMutableSet()
        }

        return points.flatMap { point ->
            borders.getValue(point)
                .toList()
                .map { direction ->
                    val visited = point.allDirectAndIndirectNeighbours(Vector2dInt.ORTHOGONAL_ADJACENT) {
                        points.contains(it) && borders.getValue(it).contains(direction)
                    }
                    visited.forEach { borders.getValue(it).remove(direction) }
                    visited.size
                }
        }
    }

}