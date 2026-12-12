package aock2026

import shared.algorithm.dijkstra.Dijkstra
import shared.geometry2d.Point2dInt
import shared.grid2d.CharGrid
import shared.grid2d.neighbours
import shared.spatial.Direction
import shared.spatial.Direction.Companion.CARDINAL_DIRECTIONS
import shared.splitByEmptyLine

data class Year2026Day12(
    private val rooms: Map<Char, Room>,
) {
    constructor(input: String) : this(
        input.trim()
            .split("\n\n\n")
            .map { Room.parse(it) }
            .associateBy { it.name }
    )

    fun partOne() = fewestSteps(
        roomName = ENTRANCE,
        expansions = EXPANSIONS,
    )

    fun fewestSteps(
        roomName: Char,
        expansions: Int,
    ) = generateSequence(rooms.mapValues { (_, room) -> room.mundaneDistances }) { deployRecursiveTemplates(it) }
        .drop(1) // the initial recursive deployment of the entrance room
        .elementAt(expansions)
        .getValue(roomName)
        .getValue(Passage(from = Direction.WEST, to = Direction.EAST))

    private fun deployRecursiveTemplates(
        mundaneDistancesByRoom: DistancesByRoom,
    ) = rooms.mapValues { (_, room) ->
        room.recursiveDistances(mundaneDistancesByRoom = mundaneDistancesByRoom)
    }

    companion object {
        const val ENTRANCE = 'T'
        const val EXPANSIONS = 8
    }
}

data class Passage(
    val from: Direction,
    val to: Direction,
)

typealias DistancesBetweenDoorways = Map<Passage, Long>
typealias DistancesByRoom = Map<Char, DistancesBetweenDoorways>

data class Doorway(
    val position: Point2dInt,
    val side: Direction,
)

data class Room(
    val name: Char,
    val recursiveTemplate: CharGrid,
    val mundaneTemplate: CharGrid,
) {
    val mundaneDistances: DistancesBetweenDoorways = distancesBetweenDoorways(
        doorwayLocation = { mundaneTemplate.doorwayOn(side = it) },
        neighbors = { point ->
            mundaneTemplate
                .neighbours(point)
                .filter { mundaneTemplate.at(it) == FLOOR }
        },
    )

    fun recursiveDistances(
        mundaneDistancesByRoom: DistancesByRoom,
    ) = distancesBetweenDoorways(
        doorwayLocation = { Doorway(recursiveTemplate.doorwayOn(side = it), it) },
        neighbors = { doorway -> doorway.neighbors() },
        cost = { current, next -> current.costTo(next, mundaneDistancesByRoom) },
    )

    private fun Doorway.neighbors() = otherDoorwaysInRoom() + listOfNotNull(doorwayAcross())

    private fun Doorway.otherDoorwaysInRoom() = CARDINAL_DIRECTIONS
        .filter { it != side }
        .map { Doorway(position, it) }

    private fun Doorway.doorwayAcross(): Doorway? = Doorway(position + side, side.inverse())
        .takeIf { recursiveTemplate.contains(it.position) }

    private fun Doorway.costTo(
        next: Doorway,
        mundaneDistancesByRoom: DistancesByRoom,
    ): Long? = if (position == next.position) {
        mundaneDistancesByRoom.getValue(recursiveTemplate.at(position))[Passage(side, next.side)]
    } else {
        STEP_THROUGH_DOORWAY
    }

    private fun CharGrid.doorwayOn(
        side: Direction
    ): Point2dInt {
        val last = dimension().width - 1
        val middle = last / 2
        return when (side) {
            Direction.WEST -> Point2dInt(0, middle)
            Direction.EAST -> Point2dInt(last, middle)
            Direction.NORTH -> Point2dInt(middle, 0)
            Direction.SOUTH -> Point2dInt(middle, last)
            else -> error("$side has no doorway")
        }
    }

    companion object {
        const val WALL = '#'
        const val FLOOR = '.'
        const val STEP_THROUGH_DOORWAY = 1L

        fun parse(input: String) = input.splitByEmptyLine()
            .let { lines ->
                Room(
                    name = lines[0].substringAfter('"').first(),
                    recursiveTemplate = CharGrid(lines[1]),
                    mundaneTemplate = CharGrid(lines[2]),
                )
            }
    }
}

private fun <T> distancesBetweenDoorways(
    doorwayLocation: (Direction) -> T,
    neighbors: (T) -> List<T>,
    cost: (current: T, next: T) -> Long? = { _, _ -> 1L },
) = CARDINAL_DIRECTIONS
    .flatMap { from ->
        val path = Dijkstra.findShortestPath(
            start = doorwayLocation(from),
            isEnd = { false }, // calculate all paths at once
            neighbors = { _, current -> neighbors(current) },
            costFunction = cost,
        ).path

        CARDINAL_DIRECTIONS
            .filter { to -> to != from }
            .mapNotNull { to ->
                path[doorwayLocation(to)]
                    ?.let { Passage(from, to) to it.cost }
            }
    }
    .toMap()
