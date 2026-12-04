import kotlin.math.min

fun main() {
  fun part1(input: List<String>): Int {
    val w = input[0].length
    val h = input.size
    var squares = 0
    for (i in 0..<h) {
      for (j in 0..<w) {
        if (input[i][j] == '#') {
          for (k in 1..<min(h - i, w - j)) {
            if (input[i + k][j] == '#' && input[i][j + k] == '#' && input[i + k][j + k] == '#') {
              squares++
            }
          }
        }
      }
    }
    return squares
  }

  fun part2(input: List<String>): Int {
    val w = input[0].length
    val h = input.size
    var squares = 0
    for (i in 0..<h) {
      for (j in 0..<w) {
        if (input[i][j] == '#') {
          for (k in 0..<h - i) {
            for (l in 1..<w - j) {
              if (
                  i + l + k < h &&
                      i + l < h &&
                      j - k >= 0 &&
                      j + l - k >= 0 &&
                      input[i + k][j + l] == '#' &&
                      input[i + l][j - k] == '#' &&
                      input[i + l + k][j + l - k] == '#'
              ) {
                squares++
              }
            }
          }
        }
      }
    }
    return squares
  }

  check(
      part1(
          listOf(
              "#...#..",
              ".......",
              "..#...#",
              ".......",
              "#...#..",
              ".......",
              "..#...#",
          ),
      ) == 2,
  )
  check(
      part1(
          listOf(
              "#####",
              "#####",
              "#####",
              "#####",
              "#####",
          ),
      ) == 30,
  )

  check(
      part2(
          listOf(
              "#...#",
              ".....",
              ".....",
              ".....",
              "#...#",
          ),
      ) == 1,
  )
  check(
      part2(
          listOf(
              "..#....",
              "....#..",
              ".#....#",
              "...#...",
              "#....#.",
              "..#....",
              "....#..",
          ),
      ) == 6,
  )

  val input = readInput("Day03")
  part1(input).println()
  part2(input).println()
}
