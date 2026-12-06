package aock2021

data class Year2021Day24(
    private val instructions: List<Instruction>,
) {
    companion object {

        fun parse(input: String) = input.lines()
            .filter { it.isNotBlank() }
            .map { Instruction.parse(it) }

        private val DIGITS_LARGEST_FIRST = 9L downTo 1L
        private val DIGITS_SMALLEST_FIRST = 1L..9L
    }

    constructor(input: String) : this(parse(input))

    private val blocks: List<Block> = instructions.splitIntoBlocks()

    private val liveRegistersBeforeBlock: List<Set<Register>> = blocks
        .asReversed()
        .runningFold(setOf(Register.Z)) { liveAfter, block -> block.readBeforeWritten + (liveAfter - block.written) }
        .asReversed()

    fun partOne() = firstAcceptedModelNumber(DIGITS_LARGEST_FIRST)

    fun partTwo() = firstAcceptedModelNumber(DIGITS_SMALLEST_FIRST)

    fun execute(inputs: List<Long>): Alu {
        require(inputs.size == blocks.size) { "expected ${blocks.size} inputs but got ${inputs.size}" }
        return blocks
            .zip(inputs)
            .fold(Alu()) { alu, (block, input) -> block.execute(alu, input) }
    }

    private fun firstAcceptedModelNumber(
        digitOrder: LongProgression
    ): Long {
        val rejectedStates = hashSetOf<Pair<Int, Alu>>()

        fun search(
            blockIndex: Int,
            alu: Alu,
        ): List<Long>? {
            if (blockIndex == blocks.size) {
                return if (alu.z == 0L) {
                    emptyList()
                } else {
                    null
                }
            }

            if (blockIndex to alu in rejectedStates) {
                return null
            }

            return digitOrder
                .firstNotNullOfOrNull { digit ->
                    val nextAlu = blocks[blockIndex]
                        .execute(alu, digit)
                        .retaining(liveRegistersBeforeBlock[blockIndex + 1])
                    search(blockIndex + 1, nextAlu)?.let { listOf(digit) + it }
                }
                ?: null.also { rejectedStates += blockIndex to alu }
        }

        return search(0, Alu())
            ?.joinToString("")
            ?.toLong()
            ?: error("no model number is accepted by MONAD")
    }

    private fun List<Instruction>.splitIntoBlocks() = indices
        .filter { this[it] is Input }
        .plus(size)
        .zipWithNext { start, end ->
            Block(
                input = this[start] as Input,
                operations = subList(start + 1, end).filterIsInstance<Operation>(),
            )
        }

    data class Block(
        val input: Input,
        val operations: List<Operation>,
    ) {
        private val instructions: List<Instruction> = listOf(input) + operations

        val written: Set<Register> = instructions.map { it.target }.toSet()

        val readBeforeWritten: Set<Register> = instructions
            .fold(emptySet<Register>() to emptySet<Register>()) { (read, writtenSoFar), instruction ->
                (read + (instruction.reads() - writtenSoFar)) to (writtenSoFar + instruction.target)
            }
            .first

        fun execute(
            alu: Alu,
            value: Long,
        ): Alu = operations.fold(alu.with(input.target, value)) { state, operation -> operation.execute(state) }
    }

    enum class Register {
        W,
        X,
        Y,
        Z;

        companion object {
            fun parse(label: String) = valueOf(label.uppercase())
        }
    }

    data class Alu(
        val w: Long = 0L,
        val x: Long = 0L,
        val y: Long = 0L,
        val z: Long = 0L,
    ) {
        operator fun get(register: Register) = when (register) {
            Register.W -> w
            Register.X -> x
            Register.Y -> y
            Register.Z -> z
        }

        fun with(register: Register, value: Long) = when (register) {
            Register.W -> copy(w = value)
            Register.X -> copy(x = value)
            Register.Y -> copy(y = value)
            Register.Z -> copy(z = value)
        }

        fun retaining(registers: Set<Register>): Alu = registers.fold(Alu()) { alu, register -> alu.with(register, this[register]) }
    }

    sealed interface Operand {

        companion object {
            fun parse(label: String): Operand = label.toLongOrNull()
                ?.let { Literal(it) }
                ?: Variable(Register.parse(label))
        }

        fun valueIn(alu: Alu): Long

        data class Literal(
            val value: Long
        ) : Operand {
            override fun valueIn(alu: Alu) = value
        }

        data class Variable(
            val register: Register
        ) : Operand {
            override fun valueIn(alu: Alu) = alu[register]
        }
    }

    sealed interface Instruction {

        companion object {
            fun parse(line: String): Instruction {
                val parts = line.trim().split(" ")
                val target = Register.parse(parts[1])
                val operand by lazy { Operand.parse(parts[2]) }

                return when (parts[0]) {
                    "inp" -> Input(target)
                    "add" -> Add(target, operand)
                    "mul" -> Mul(target, operand)
                    "div" -> Div(target, operand)
                    "mod" -> Mod(target, operand)
                    "eql" -> Eql(target, operand)
                    else -> error("unknown instruction: $line")
                }
            }
        }

        val target: Register

        fun reads(): Set<Register>
    }

    data class Input(
        override val target: Register
    ) : Instruction {
        override fun reads() = emptySet<Register>()
    }

    sealed interface Operation : Instruction {
        val operand: Operand

        fun apply(a: Long, b: Long): Long

        fun execute(alu: Alu) = alu.with(target, apply(alu[target], operand.valueIn(alu)))

        override fun reads() = setOf(target) + listOfNotNull((operand as? Operand.Variable)?.register)
    }

    data class Add(
        override val target: Register,
        override val operand: Operand
    ) : Operation {
        override fun apply(a: Long, b: Long) = a + b
    }

    data class Mul(
        override val target: Register,
        override val operand: Operand
    ) : Operation {
        override fun apply(a: Long, b: Long) = a * b

        override fun reads() = if (operand == Operand.Literal(0L)) {
            emptySet()
        } else {
            super.reads()
        }
    }

    data class Div(
        override val target: Register,
        override val operand: Operand
    ) : Operation {
        override fun apply(a: Long, b: Long) = a / b
    }

    data class Mod(
        override val target: Register,
        override val operand: Operand
    ) : Operation {
        override fun apply(a: Long, b: Long) = a % b
    }

    data class Eql(
        override val target: Register,
        override val operand: Operand
    ) : Operation {
        override fun apply(a: Long, b: Long) = if (a == b) 1L else 0L
    }
}
