package aock2025

import shared.memoization.memoize
import shared.product

data class Year2025Day11(
    private val reactor: Reactor
) {
    companion object {
        const val YOU = "you"
        const val OUT = "out"
        const val SVR = "svr" // server rack
        const val FFT = "fft" // fast Fourier transform
        const val DAC = "dac" // digital-to-analog converter

        val REQUIRED_DEVICES = setOf(FFT, DAC)
    }

    constructor(input: String) : this(Reactor(input.lines().map { Device.parse(it) }))

    fun partOne() = reactor.countAllPossiblePathsV2(OriginWithState(YOU), OUT)
    fun partTwo() = reactor.countAllPossiblePathsV2(OriginWithState(SVR), OUT, REQUIRED_DEVICES)

    fun partOneV1() = reactor.countAllPossiblePaths(YOU, OUT)

    fun partTwoV2() = listOf(
        listOf(
            reactor.countAllPossiblePaths(SVR, FFT),
            reactor.countAllPossiblePaths(FFT, DAC),
            reactor.countAllPossiblePaths(DAC, OUT)
        ),
        listOf(
            reactor.countAllPossiblePaths(SVR, DAC),
            reactor.countAllPossiblePaths(DAC, FFT),
            reactor.countAllPossiblePaths(FFT, OUT)
        )
    )
        .sumOf { it.product() }

    fun partTwoV1(): Int = reactor.findAllPossiblePaths(SVR, OUT)
        .count { path -> path.containsAll(REQUIRED_DEVICES) }
}

data class Reactor(
    val devices: Map<String, Set<String>>
) {

    constructor(devices: List<Device>) : this(devices.associate { it.id to it.outputs.toSet() })

    fun countAllPossiblePaths(fromId: String, toId: String): Long = memoize(fromId) { recurse, id ->
        if (id == toId) {
            1L
        } else {
            devices[id]
                ?.sumOf { output -> recurse(output) }
                ?: 0L
        }
    }

    fun findAllPossiblePaths(fromId: String, toId: String): Set<List<String>> =
        memoize(fromId) { recurse, id ->
            if (id == toId) {
                setOf(listOf(id))
            } else {
                devices[id]
                    ?.flatMap { output ->
                        recurse(output)
                            .filterNot { output.contains(id) }
                            .map {
                                buildList {
                                    add(id)
                                    addAll(it)
                                }
                            }
                    }
                    ?.toSet()
                    ?: emptySet()
            }
        }

    fun countAllPossiblePathsV2(
        from: OriginWithState,
        toId: String,
        required: Set<String> = emptySet(),
    ): Long = memoize(from) { recurse, origin ->
        if (origin.fromId == toId) {
            if (origin.visited == required) 1L else 0L
        } else {
            devices[origin.fromId]
                ?.sumOf { output -> recurse(origin.plus(output, required)) }
                ?: 0L
        }
    }
}

data class OriginWithState(
    val fromId: String,
    val visited: Set<String> = setOf(),
) {
    fun plus(
        toId: String,
        required: Set<String>
    ) = OriginWithState(
        toId,
        if (required.contains(toId)) visited + toId else visited
    )
}

data class Device(
    val id: String,
    val outputs: List<String>
) {
    companion object {
        val DEVICE_REGEX = "[a-z]+".toRegex()

        fun parse(line: String): Device {
            val deviceIds = DEVICE_REGEX.findAll(line)
                .map { it.value }
                .toList()

            return Device(
                deviceIds.first(),
                deviceIds.drop(1)
            )
        }
    }
}
