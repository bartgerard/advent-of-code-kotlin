package shared.binary

/**
 * An immutable set of indices 0..63, stored as the bits of a [Long]: cheap to copy, hash and compare.
 * Use [BitMaskUniverse] to store elements instead of indices.
 */
data class BitMask(
    val bits: Long = 0L
) {
    companion object {
        const val CAPACITY = Long.SIZE_BITS

        @JvmStatic
        fun of(indices: Iterable<Int>) = indices.fold(BitMask()) { mask, index -> mask + index }

        // Every subset of the indices 0 until [size]: 2^[size] masks.
        @JvmStatic
        fun allSubsets(size: Int): Sequence<BitMask> {
            require(size in 0 until CAPACITY) { "size $size out of range 0 until $CAPACITY" }
            return (0L until (1L shl size)).asSequence().map { BitMask(it) }
        }

        private fun bit(index: Int): Long {
            require(index in 0 until CAPACITY) { "index $index out of range 0 until $CAPACITY" }
            return 1L shl index
        }
    }

    val size: Int get() = bits.countOneBits()

    fun isEmpty() = bits == 0L

    operator fun contains(index: Int) = bits and bit(index) != 0L

    operator fun plus(index: Int) = BitMask(bits or bit(index))

    operator fun minus(index: Int) = BitMask(bits and bit(index).inv())

    infix fun union(other: BitMask) = BitMask(bits or other.bits)

    infix fun intersect(other: BitMask) = BitMask(bits and other.bits)

    infix fun isDisjointWith(other: BitMask) = bits and other.bits == 0L

    fun indices(): List<Int> = (0 until CAPACITY).filter { it in this }

    override fun toString(): String = indices().toString()
}

/**
 * Maps a fixed collection of (at most 64) distinct elements to bit indices, to store sets of them as a [BitMask].
 */
class BitMaskUniverse<E>(
    elements: Collection<E>
) {
    private val elements: List<E> = elements.distinct()
    private val indices: Map<E, Int> = this.elements.withIndex().associate { (index, element) -> element to index }

    init {
        require(this.elements.size <= BitMask.CAPACITY) { "at most ${BitMask.CAPACITY} elements, got ${this.elements.size}" }
    }

    val size: Int get() = elements.size

    val all: BitMask get() = maskOf(elements)

    fun indexOf(element: E): Int = indices[element] ?: throw IllegalArgumentException("unknown element $element")

    fun maskOf(elements: Iterable<E>): BitMask = elements.fold(BitMask()) { mask, element -> mask + indexOf(element) }

    fun elementsOf(mask: BitMask): List<E> = mask.indices().map { elements[it] }

    fun contains(mask: BitMask, element: E) = indexOf(element) in mask

    fun add(mask: BitMask, element: E) = mask + indexOf(element)

    fun allSubsets(): Sequence<BitMask> = BitMask.allSubsets(size)
}
