package se.aoc.twentysix


fun main() {
    val d = Day1()
    d.run()
}


class Day1 {
    fun run() {
        val input = Day1::class.java.getResource("/twentysix/1.txt").readText()
        val list = createList(input)

        println("Part 1")
        println(part1(list))

        println("Part 2")
        println(part2(list))
    }

    fun createList(str: String): Map<Int, Int> {
        val map = str.lines().groupingBy { it.toInt() }.eachCount()
        return map.toList().sortedByDescending { it.second }.toMap()
    }


    fun part1(input: Map<Int, Int> ): Number {
        return input.keys.asSequence().take(3).fold(1) { acc, i -> acc * i }
    }

    fun part2(input: Map<Int, Int>): Number {
        return input.keys.asSequence().drop((input.size - 3).coerceAtLeast(0))
            .fold(1) { acc, i -> acc * i }
    }


}
