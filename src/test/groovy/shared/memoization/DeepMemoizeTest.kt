package shared.memoization

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

class DeepMemoizeTest {

    @Test
    fun `survives recursion too deep for the stack`() {
        val countDown = deepMemoize<Int, Long> { n -> if (n == 0) 0L else 1L + recurse(n - 1) }

        assertEquals(1_000_000L, countDown(1_000_000))
    }

    @Test
    fun `computes each key once`() {
        var calls = 0
        val fibonacci = deepMemoize<Int, Long> { n ->
            calls++
            if (n < 2) n.toLong() else recurse(n - 1) + recurse(n - 2)
        }

        assertEquals(23416728348467685L, fibonacci(80))
        assertEquals(81, calls)
        assertEquals(81, fibonacci.size)
    }

    @Test
    fun `caches null results`() {
        var calls = 0
        val nothing = deepMemoize<String, Int?> { calls++; null }

        nothing("a")
        nothing("a")

        assertEquals(1, calls)
    }

    @Test
    fun `detects cycles`() {
        val cyclic = deepMemoize<Int, Int> { n -> recurse((n + 1) % 3) }

        val error = assertFailsWith<IllegalStateException> { cyclic(0) }

        assertEquals("cycle at 0", error.message)
        assertEquals("cycle at 1", assertFailsWith<IllegalStateException> { cyclic(1) }.message)
    }
}
