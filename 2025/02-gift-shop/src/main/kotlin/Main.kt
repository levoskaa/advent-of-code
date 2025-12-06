import java.io.BufferedReader
import java.io.InputStreamReader
import kotlin.math.log10
import kotlin.math.pow

fun main() {
    val inputStream = object {}.javaClass.getResourceAsStream("/input.txt")
    val reader = BufferedReader(InputStreamReader(inputStream))

    val line = reader.readAllAsString()
    val ranges = line.split(',').stream()
        .map(Range::of)
        .toList()

    var sum = 0L
    for (range in ranges) {
        for (i in range.start..range.end) {
            if (isRepeated(i)) {
                sum += i
            }
        }
    }

    println(sum)
}

fun isRepeated(id: Long): Boolean {
    val n = id.length()
    if (n % 2 == 1) {
        return false
    }
    val divisor = 10.toDouble().pow(n / 2).toLong()
    val firstHalf = id / divisor
    val secondHalf = id % divisor
    return firstHalf == secondHalf
}

fun Long.length(): Int {
    return log10(this.toDouble()).toInt() + 1
}

data class Range(
    val start: Long,
    val end: Long,
) {
    companion object {
        fun of(string: String): Range {
            val parts = string.split('-')
            val start = parts[0].trim().toLong()
            val end = parts[1].trim().toLong()

            return Range(start, end)
        }
    }
}