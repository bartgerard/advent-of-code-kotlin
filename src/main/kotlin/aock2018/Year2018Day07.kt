package aock2018

data class Year2018Day07(
    private val requirements: List<Pair<Char, Char>>
) {
    constructor(input: String) : this(
        input.lines()
            .map { line -> line[5] to line[36] }
    )

    private val steps = requirements.flatMap { it.toList() }.toSortedSet()
    private val prerequisites = requirements.groupBy({ it.second }, { it.first })

    fun partOne(): String {
        val done = linkedSetOf<Char>()
        while (done.size < steps.size) {
            done += available(done, emptySet()).first()
        }
        return done.joinToString("")
    }

    fun partTwo(
        workers: Int,
        baseDuration: Int
    ): Int {
        val done = mutableSetOf<Char>()
        val finishTimes = mutableMapOf<Char, Int>()
        var time = 0
        while (done.size < steps.size) {
            available(done, finishTimes.keys)
                .take(workers - finishTimes.size)
                .forEach { finishTimes[it] = time + duration(it, baseDuration) }
            time = finishTimes.values.min()
            val finished = finishTimes.filterValues { it == time }.keys
            done += finished
            finishTimes -= finished
        }
        return time
    }

    private fun duration(
        step: Char,
        baseDuration: Int
    ) = baseDuration + (step - 'A' + 1)

    private fun available(
        done: Set<Char>,
        inProgress: Set<Char>
    ) = steps.filter { step ->
        step !in done
                && step !in inProgress
                && prerequisites[step].orEmpty().all { it in done }
    }
}
