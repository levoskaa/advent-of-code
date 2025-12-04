import java.io.BufferedReader
import java.io.InputStreamReader

fun main() {
    val inputStream = object {}.javaClass.getResourceAsStream("/input.txt")
    val reader = BufferedReader(InputStreamReader(inputStream))

    val dial = Dial()
    var countOf0s = 0
    for (line in reader.lineSequence()) {
        dial.turn(line)
        if (dial.position == 0) {
            countOf0s++
        }
    }

    println(countOf0s)
}

class Dial() {

    var position = 50

    fun turn(rotation: String) {
        val direction = direction(rotation)
        val clicks = clicks(rotation)

        if (direction == 'R') {
            position += clicks
        } else {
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