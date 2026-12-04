fun main() {
  fun shortestSequence(input: String): Int {
    len_loop@ for (len in 1..<input.length) {
      val seq = MutableList<Char?>(len) { null }
      for (chunk in input.chunked(len)) {
        for (i in chunk.indices) {
          if (chunk[i] == '?') continue
          if (seq[i] == null) {
            seq[i] = chunk[i]
            continue
          }
          if (chunk[i] != seq[i]) continue@len_loop
        }
      }
      return len
    }
    return input.length
  }

  fun part1(input: List<String>): Int {
    return input.sumOf { line ->
      shortestSequence(line)
    }
  }

  fun part2(input: List<String>): Int {
    val barcode = input.reduce { acc, str -> "$acc$str" }
    return part1(listOf(barcode))
  }

  // Test if implementation meets criteria from the description, like:
  check(
      part1(
          listOf(
              "rgbrgbrgbr",
              "?rv",
              "o??v???y",
              "??bg?v??",
              "??b?????",
              "???",
          ),
      ) == 16,
  )

  // Read the input from the `src/Day01.txt` file.
  val input = readInput("Day04")
  part1(input).println()
  part2(input).println()
}
