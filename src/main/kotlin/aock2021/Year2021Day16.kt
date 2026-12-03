package aock2021

data class Year2021Day16(
    private val input: String
) {
    companion object {
        val BINARY_MAPPING = mapOf(
            '0' to "0000",
            '1' to "0001",
            '2' to "0010",
            '3' to "0011",
            '4' to "0100",
            '5' to "0101",
            '6' to "0110",
            '7' to "0111",
            '8' to "1000",
            '9' to "1001",
            'A' to "1010",
            'B' to "1011",
            'C' to "1100",
            'D' to "1101",
            'E' to "1110",
            'F' to "1111",
        )

        fun parse(
            input: String
        ): Packet = parsePacket(toBinary(input)).first

        private fun toBinary(
            input: String
        ): String = input
            .mapNotNull { BINARY_MAPPING[it] }
            .joinToString("")

        private fun parsePacket(
            binaryInput: String
        ): Pair<Packet, String> {
            val versionId = binaryInput.take(3).toInt(2)
            val typeId = binaryInput.substring(3, 6).toInt(2)
            val body = binaryInput.drop(6)

            return when (typeId) {
                4 -> parseLiteral(versionId, body)
                else -> parseOperator(versionId, typeId, body)
            }
        }

        private fun parseLiteral(
            versionId: Int,
            body: String,
        ): Pair<Packet, String> {
            val groups = body.chunked(5)
            val leadingGroups = groups.takeWhile { it[0] == '1' }
            val valueGroups = leadingGroups + groups[leadingGroups.size]
            val value = valueGroups.joinToString("") { it.drop(1) }.toLong(2)

            return Literal(versionId, value) to body.drop(valueGroups.size * 5)
        }

        private fun parseOperator(
            versionId: Int,
            typeId: Int,
            body: String,
        ): Pair<Packet, String> {
            val (subPackets, rest) = when (body[0]) {
                '0' -> parseByTotalLength(body.drop(1))
                else -> parseByCount(body.drop(1))
            }

            return Operator(versionId, typeId, subPackets) to rest
        }

        private fun parseByTotalLength(bits: String): Pair<List<Packet>, String> {
            val length = bits.take(15).toInt(2)
            val subPacketBits = bits.substring(15, 15 + length)
            val subPackets = generateSequence(parsePacket(subPacketBits)) { (_, rest) ->
                if (rest.isEmpty()) null else parsePacket(rest)
            }
                .map { it.first }
                .toList()

            return subPackets to bits.drop(15 + length)
        }

        private fun parseByCount(bits: String): Pair<List<Packet>, String> {
            val count = bits.take(11).toInt(2)
            val parsed = generateSequence(parsePacket(bits.drop(11))) { (_, rest) -> parsePacket(rest) }
                .take(count)
                .toList()

            return parsed.map { it.first } to parsed.last().second
        }
    }

    sealed interface Packet {
        val versionId: Int

        fun versionSum(): Long

        fun value(): Long
    }

    data class Literal(
        override val versionId: Int,
        val value: Long,
    ) : Packet {
        override fun versionSum() = versionId.toLong()

        override fun value() = value
    }

    data class Operator(
        override val versionId: Int,
        val typeId: Int,
        val subPackets: List<Packet>,
    ) : Packet {
        override fun versionSum(): Long = versionId + subPackets.sumOf { it.versionSum() }

        override fun value(): Long {
            val values = subPackets.map { it.value() }
            return when (typeId) {
                0 -> values.sum()
                1 -> values.fold(1L) { product, value -> product * value }
                2 -> values.min()
                3 -> values.max()
                5 -> if (values[0] > values[1]) 1L else 0L
                6 -> if (values[0] < values[1]) 1L else 0L
                7 -> if (values[0] == values[1]) 1L else 0L
                else -> error("Unknown operator type $typeId")
            }
        }
    }

    fun partOne() = parse(input).versionSum()

    fun partTwo() = parse(input).value()
}
