import java.io.BufferedReader
import java.io.InputStreamReader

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
    val idStr = id.toString()
    for (length in 1..idStr.length / 2) {
        if (idStr.length % length != 0) {
            // We cannot break the number up into length long sections.
            continue
        }
        var repeating = true
        for (i in 0..<idStr.length - length) {
            if (idStr[i] != idStr[i + length]) {
                repeating = false
                break
            }
        }
        if (repeating) {
            return true
        }
    }
    return false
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