fun main() {
  val map =
      mapOf(
          'r' to 0,
          'o' to 1,
          'y' to 2,
          'g' to 3,
          'b' to 4,
          'v' to 5,
      )
  fun dist(a: Char, b: Char): Int {
    val d = (6 + map[b]!! - map[a]!!) % 6
    return if (d == 0) 6 else d
  }
  fun part1(input: List<String>): Int {
    val program = input[0]
    return "r$program".zipWithNext().sumOf { (a, b) -> dist(a, b) }
  }

  fun part2(input: List<String>): Int {
    val program = input[0]
    return part1(
        listOf(
            program
                .toList()
                .sortedByDescending { if (map[it] != 0) map[it] else 6 }
                .joinToString(""),
        ),
    )
  }

  // Test if implementation meets criteria from the description, like:
  check(part1(listOf("roygbv")) == 11)
  check(part1(listOf("vbgyor")) == 30)
  check(part1(listOf("vvvvvv")) == 35)

  check(part2(listOf("rybryb")) == 32)
  check(part2(listOf("vrvbvg")) == 33)
  check(part2(listOf("groovyyoyo")) == 55)
  check(part2(listOf("roygbvroygbvroygbv")) == 103)

  // Read the input from the `src/Day01.txt` file.
  val input = readInput("Day02")
  part1(input).println()
  part2(input).println()
}
