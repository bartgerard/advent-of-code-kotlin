package shared

import shared.geometry2d.Point2dInt
import shared.geometry2d.Rectangle2dInt
import shared.geometry3d.Box
import java.math.BigInteger
import java.net.URI
import java.net.http.HttpClient
import java.net.http.HttpRequest
import java.net.http.HttpResponse.BodyHandlers
import java.nio.charset.Charset.defaultCharset
import java.security.MessageDigest
import kotlin.io.path.Path
import kotlin.io.path.createParentDirectories
import kotlin.io.path.exists
import kotlin.io.path.writeText

// @JvmOverloads so Spock can call readFile(year, day) without the default filename
@JvmOverloads
fun readFile(year: Int, day: Int, filename: String = "input") = readFile("$year/day$day/$filename.txt")

/**
 * Reads a resource, with Windows line endings removed and trailing whitespace trimmed.
 */
fun readFile(filename: String = "input"): String {
    val resource = checkNotNull(Thread.currentThread().contextClassLoader.getResource(filename)) {
        "resource $filename not found"
    }
    return resource.readText(defaultCharset()).sanitize().trimEnd()
}

/**
 * Downloads the puzzle input, unless it was downloaded before (pass [force] to download it again).
 * Fails instead of writing the error page to the input file when the response is not 200 OK
 * (e.g. an expired session cookie or a puzzle that is not unlocked yet).
 */
fun downloadInputFile(
    year: Int,
    day: Int,
    force: Boolean = false,
) {
    val destination = Path("src/test/resources/$year/day$day/input.txt")

    if (destination.exists() && !force) {
        return
    }

    val session = readFile("session.private")
    val request = HttpRequest.newBuilder(URI("https://adventofcode.com/$year/day/$day/input"))
        .header("Cookie", "session=$session")
        .header("accept", "text/plain")
        .header("User-Agent", USER_AGENT)
        .GET()
        .build()

    val response = HttpClient.newHttpClient()
        .send(request, BodyHandlers.ofString())

    check(response.statusCode() == 200) {
        "Downloading $year day $day failed with status ${response.statusCode()}: ${response.body().trim()}"
    }

    destination.createParentDirectories()
    destination.writeText(response.body())
}

// https://www.reddit.com/r/adventofcode/wiki/faqs/automation (add your contact details)
private const val USER_AGENT = "https://github.com/bartgerard/advent-of-code-kotlin by bart.gerard@gmail.com"

fun String.sanitize() = this.replace("\r", "")

fun String.splitByEmptyLine() = this.split("\n\n")

fun String.table(separator: String) = this.lines().map { it.split(separator) }

val NUMBER_PATTERN = "-?\\d+".toRegex()

fun String.toIntegers() = NUMBER_PATTERN.findAll(this)
    .map { it.value.toInt() }
    .toList()

fun String.toLongs() = NUMBER_PATTERN.findAll(this)
    .map { it.value.toLong() }
    .toList()

val DECIMAL_NUMBER_PATTERN = "-?\\d+(\\.\\d+)?".toRegex()

fun String.toDoubles() = DECIMAL_NUMBER_PATTERN.findAll(this)
    .map { it.value.toDouble() }
    .toList()

val RANGE_PATTERN = "(\\d+)-(\\d+)".toRegex()

fun String.toLongRanges() = RANGE_PATTERN.findAll(this)
    .map { it.destructured }
    .map { (start, end) -> start.toLong()..end.toLong() }
    .toList()

fun List<Long>.toBox() = Box(this[0], this[1], this[2])

fun String.toRectangle() = toIntegers().let { (x1, y1, x2, y2) ->
    Rectangle2dInt.of(
        Point2dInt(x1, y1),
        Point2dInt(x2, y2)
    )
}

fun parseInt(s: String) = when (s) {
    "one" -> 1
    "two" -> 2
    "three" -> 3
    "four" -> 4
    "five" -> 5
    "six" -> 6
    "seven" -> 7
    "eight" -> 8
    "nine" -> 9
    else -> s.toInt()
}

fun parseLong(s: String) = when (s) {
    "one" -> 1
    "two" -> 2
    "three" -> 3
    "four" -> 4
    "five" -> 5
    "six" -> 6
    "seven" -> 7
    "eight" -> 8
    "nine" -> 9
    else -> s.toLong()
}

operator fun String.times(n: Int) = repeat(n)

/**
 * Converts string to md5 hash.
 * From the Kotlin template https://github.com/kotlin-hands-on/advent-of-code-kotlin-template/blob/main/src/Utils.kt
 */
fun String.md5() = BigInteger(1, MessageDigest.getInstance("MD5").digest(toByteArray()))
    .toString(16)
    .padStart(32, '0')