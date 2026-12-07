# Notes

Just small things I should never forget (again).

## Kotlin

- ArrayDequeue is faster than MutableList for queue operations.

### fold vs scan

```kotlin
val numbers = listOf(1, 2, 3, 4)

val folded = numbers.fold(0) { acc, n -> acc + n }
val scanned = numbers.scan(0) { acc, n -> acc + n }

println(folded)  // 10
println(scanned) // [0, 1, 3, 6, 10]
```

## Groovy

### Spread Operator (*.)

```groovy
def names = ["alice", "bob", "charlie"]

def result = names*.toUpperCase()

// result := [ALICE, BOB, CHARLIE]
println result
```

## Spock + Kotlin

- Use @JvmStatic so Spock can call static methods in Kotlin classes.

## Math

### Gaussian elimination / Gauss–Jordan elimination / Row Reduction / Stelsel van Vergelijkingen

