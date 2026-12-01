package shared.grid2d

import shared.geometry2d.Dimension2d
import shared.geometry2d.Point2dInt
import shared.geometry2d.Vector2dInt

data class CharGrid(
    val grid: List<MutableList<Char>>
) : MutableGrid<Char> {
    companion object {
        // Use for grids with variable row lengths
        //
        // ..###
        // ..###
        // ###
        // ###
        fun padded(
            input: String,
            padding: Char = ' ',
        ): CharGrid {
            val lines = input.lines()
            val width = lines.maxOf { it.length }
            return CharGrid(lines.map {
                it.padEnd(width, padding)
                    .toMutableList()
            })
        }
    }

    constructor(
        dimension: Dimension2d,
        defaultValue: Char
    ) : this(MutableList(dimension.height) { MutableList(dimension.width) { defaultValue } })

    constructor(input: String) : this(input.lines().map { it.toMutableList() }.toMutableList())

    fun deepCopy() = CharGrid(grid.map { it.toMutableList() }.toMutableList())

    override fun grid(): List<List<Char>> = grid

    // computed once
    private val dimension = Dimension2d(grid.firstOrNull()?.size ?: 0, grid.size)

    override fun dimension(): Dimension2d = dimension

    override fun set(point: Point2dInt, value: Char) {
        grid[point.y][point.x] = value
    }

    fun frequenciesExcluding(blacklist: Set<Char>): Map<Char, List<Point2dInt>> = points()
        .map { point -> at(point) to point }
        .filter { !blacklist.contains(it.first) }
        .groupBy({ it.first }, { it.second })

    fun countOccurrences(word: String, directions: Collection<Vector2dInt>) = findAll(word[0]).sumOf { point ->
        directions.count { vector ->
            word.indices.map { index -> point + vector * index to word[index] }
                .all { (point, character) -> contains(point) && character == at(point) }
        }
    }

    override fun toString() = grid.joinToString("\n") { it.joinToString("") }
}