fun main() {

  val append = Regex("\\[(?<A>\\d+)]")
  val multiply = Regex("\\[\\*(?<A>\\d+)]")
  val divide = Regex("\\[/(?<A>\\d+)]")
  val replace = Regex("\\[(?<A>\\d+)->(?<B>\\d+)]")
  val oct = Regex("\\[oct]")
  val bksp = Regex("\\[bksp]")

  fun apply(num: Int, op: String): Int {
    append.find(op)?.let {
      val a = it.groups["A"]!!.value.toInt()
      return num * 10 + a
    }
    multiply.find(op)?.let {
      val a = it.groups["A"]!!.value.toInt()
      return num * a
    }
    divide.find(op)?.let {
      val a = it.groups["A"]!!.value.toInt()
      return num / a
    }
    replace.find(op)?.let {
      val a = it.groups["A"]!!.value
      val b = it.groups["B"]!!.value
      return num.toString().replace(a, b).toInt()
    }
    oct.find(op)?.let {
      return num.toString(8).toInt()
    }
    bksp.find(op)?.let {
      return num / 10
    }
    return num
  }

  fun part1(input: List<String>): Int {
    val buttons = input[0].split(" ")
    val distinct = mutableSetOf(0)
    for (button in buttons) {
      val res0 = apply(0, button)
      if (res0 == 0) continue
      distinct.add(res0)
      for (button in buttons) {
        val res1 = apply(res0, button)
        distinct.add(res1)
        for (button in buttons) {
          val res2 = apply(res1, button)
          distinct.add(res2)
        }
      }
    }
    return distinct.sum()
  }

  fun part2(input: List<String>): Int {
    val buttons = input[0].split(" ")
    val distinct = mutableSetOf(0)
    val stack = mutableListOf(0)
    while (stack.isNotEmpty()) {
      val num = stack.removeLast()
      for (button in buttons) {
        val newNum = apply(num, button)
        if (newNum < 10000 && !distinct.contains(newNum)) {
          distinct.add(newNum)
          stack.add(newNum)
        }
      }
    }
    return distinct.sum()
  }

  // Test if implementation meets criteria from the description, like:
  check(
      part1(
          listOf("[9] [*9] [/2] [1->9] [oct] [bksp]"),
      ) == 4268,
  )
  check(
      part2(
          listOf("[9] [*9] [/2] [1->9] [oct] [bksp]"),
      ) == 35332647,
  )

  // Read the input from the `src/Day01.txt` file.
  val input = readInput("Day05")
  part1(input).println()
  part2(input).println()
}
