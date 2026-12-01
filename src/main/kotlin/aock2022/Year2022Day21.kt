package aock2022

private const val ROOT = "root"
private const val HUMAN = "humn"

data class Year2022Day21(
    private val jobs: Map<String, Job>,
) {
    constructor(input: String) : this(
        input.lines()
            .filter { it.isNotBlank() }
            .associate { line ->
                val (name, job) = line.split(": ")
                name to Job.parse(job.trim())
            }
    )

    fun partOne() = yell(ROOT)

    fun partTwo(): Long {
        val root = jobs.getValue(ROOT) as Job.Operation
        return if (dependsOnHuman(root.left)) {
            solve(root.left, yell(root.right))
        } else {
            solve(root.right, yell(root.left))
        }
    }

    private fun dependsOnHuman(
        name: String,
    ): Boolean = name == HUMAN || when (val job = jobs.getValue(name)) {
        is Job.Number -> false
        is Job.Operation -> dependsOnHuman(job.left) || dependsOnHuman(job.right)
    }

    private fun solve(
        name: String,
        target: Long,
    ): Long {
        if (name == HUMAN) {
            return target
        }
        val job = jobs.getValue(name) as Job.Operation
        return if (dependsOnHuman(job.left)) {
            val right = yell(job.right)
            solve(
                job.left,
                when (job.operator) {
                    '+' -> target - right
                    '-' -> target + right
                    '*' -> target / right
                    '/' -> target * right
                    else -> error("Unknown operator ${job.operator}")
                },
            )
        } else {
            val left = yell(job.left)
            solve(
                job.right,
                when (job.operator) {
                    '+' -> target - left
                    '-' -> left - target
                    '*' -> target / left
                    '/' -> left / target
                    else -> error("Unknown operator ${job.operator}")
                },
            )
        }
    }

    private fun yell(
        name: String,
    ): Long = when (val job = jobs.getValue(name)) {
        is Job.Number -> job.value
        is Job.Operation -> job.apply(
            yell(job.left),
            yell(job.right),
        )
    }

    sealed interface Job {
        data class Number(
            val value: Long,
        ) : Job

        data class Operation(
            val left: String,
            val operator: Char,
            val right: String,
        ) : Job {
            fun apply(
                a: Long,
                b: Long,
            ): Long = when (operator) {
                '+' -> a + b
                '-' -> a - b
                '*' -> a * b
                '/' -> a / b
                else -> error("Unknown operator $operator")
            }
        }

        companion object {
            fun parse(
                job: String,
            ): Job {
                val parts = job.split(" ")

                if (parts.size == 1) {
                    return Number(parts.single().toLong())
                }

                val (left, operator, right) = parts
                return Operation(
                    left,
                    operator.single(),
                    right,
                )
            }
        }
    }
}
