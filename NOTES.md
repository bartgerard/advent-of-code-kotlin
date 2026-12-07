# Notes

Just small things I should never forget (again).

## Kotlin

- ArrayDequeue is faster than MutableList for queue operations.

### Scope Functions

| Function | Object reference | Return value   | Typical use                                           |
|----------|------------------|----------------|-------------------------------------------------------|
| `let`    | `it`             | Lambda result  | Null checks, transformations                          |
| `run`    | `this`           | Lambda result  | Execute operations and compute a result               |
| `with`   | `this`           | Lambda result  | Group operations on an object                         |
| `apply`  | `this`           | Context object | Configure an object                                   |
| `also`   | `it`             | Context object | Perform additional actions (logging, debugging, etc.) |

#### Examples

```kotlin
val user = User()

// let: access through it, return lambda result
val name = user.let {
    it.name
}

// run: access through this, return lambda result
val name = user.run {
    name
}

// with: same receiver behavior as run
val name = with(user) {
    name
}

// apply: access through this, return user
val configuredUser = user.apply {
    name = "John"
}

// also: access through it, return user
val loggedUser = user.also {
    println(it.name)
}
```

### require() vs check() vs assert()

| Function    | Use when                                              | Exception                                         |
|-------------|-------------------------------------------------------|---------------------------------------------------|
| `require()` | Input or arguments are invalid                        | `IllegalArgumentException`                        |
| `check()`   | Object or application state is invalid                | `IllegalStateException`                           |
| `assert()`  | An internal assumption is violated                    | `AssertionError`                                  |
| `error()`   | An unrecoverable error or unexpected condition occurs | `IllegalStateException`                           |
| `TODO()`    | Functionality has not been implemented yet            | `NotImplementedError`                             |
| `fail()`    | A test should fail explicitly                         | Usually `AssertionError` (test-library dependent) |

**Recommendation:**

- `require()` for preconditions
- `check()` for runtime invariants
- `assert()` mainly for debugging.
- `error()` when execution cannot continue due to an unexpected condition.
- `TODO()` to mark unfinished implementations.
- `fail()` to explicitly fail a test (provided by testing libraries, not Kotlin standard library).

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

