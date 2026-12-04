fun main() {

  fun part1(input: List<String>): Int {
    val map = HashMap<String, Int>()
    for (e in input) {
      map[e] = map.getOrDefault(e, 0) + 1
    }
    return map.asSequence()
        .sortedByDescending { (_, v) -> v }
        .take(3)
        .map { it.key.toInt() }
        .reduce { acc, next -> acc * next }
  }

  fun part2(input: List<String>): Int {
    val map = HashMap<String, Int>()
    for (e in input) {
      map[e] = map.getOrDefault(e, 0) + 1
    }
    return map.asSequence()
        .sortedBy { (_, v) -> v }
        .take(3)
        .map { it.key.toInt() }
        .reduce { acc, next -> acc * next }
  }

  // Test if implementation meets criteria from the description, like:
  check(
      part1(
          listOf(
              "57",
              "57",
              "55",
              "57",
              "76",
              "78",
              "57",
              "45",
              "43",
              "78",
              "43",
              "76",
              "43",
              "78",
              "57",
              "45",
              "57",
              "76",
              "43",
              "43",
              "76",
          ),
      ) == 186276,
  )

  // Read the input from the `src/Day01.txt` file.
  val input = readInput("Day01")
  part1(input).println()
  part2(input).println()
}
