import java.io.BufferedReader
import java.io.InputStreamReader

fun main() {
    val inputStream = object {}.javaClass.getResourceAsStream("/input.txt")
    val reader = BufferedReader(InputStreamReader(inputStream))

    val dial = Dial()
    for (line in reader.lineSequence()) {
        dial.turn(line)
    }

    println(dial.countOf0s)
}

class Dial() {

    var position = 50
    var countOf0s = 0

    fun turn(rotation: String) {
        val direction = direction(rotation)
        val clicks = clicks(rotation)

        // Account for the full rotations.
        countOf0s += clicks / 100
        var remainderRotation = clicks % 100

        if (direction == 'R') {
            if (position != 0 && position + remainderRotation >= 100) {
                // Account for partial rotations that cross 0.
                // We must skip this when starting from 0, because that was already handled by
                // the full rotation calculation.
                countOf0s++
            }
            position += clicks
        } else {
            if (position != 0 && position - remainderRotation <= 0) {
                // See comment above.
                countOf0s++
            }
            position -= clicks
        }

        position = normalize(position)
    }

    private fun direction(rotation: String) = rotation[0]

    private fun clicks(rotation: String) = Integer.parseInt(rotation.substring(1))

    private fun normalize(position: Int): Int {
        return ((position % 100) + 100) % 100
    }
}