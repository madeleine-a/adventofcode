package se.aoc.twentysix


fun main() {
    val d = Day2()
    d.run()
}


class Day2 {
    companion object {
        val WAYPOINTS = "roygbv".toList()
    }

    fun run() {
        val input = Day2::class.java.getResource("/twentysix/2.txt").readText()
        val list = createList(input)

        println("Part 1")
        println(part1(list))

        println("Part 2")
        println(part2(list))
    }

    fun createList(str: String) = str.asSequence()

    fun part1(input: Sequence<Char>): Number {
        return calculateDistance(input)
    }

    fun calculateDistance(input: Sequence<Char>): Int {
        var position = 0
        return input.sumOf { i ->
            val found = (1..WAYPOINTS.size).first { offset ->
                WAYPOINTS[(position + offset) % WAYPOINTS.size] == i
            }
            position = (position + found) % WAYPOINTS.size
            found
        }
    }

    /*
     Rearrange the input so that the robot travels as far as possible.
     */
    fun part2(input: Sequence<Char>): Number {
        val furthestAwayOrder = getFurthestAwayOrder(input, 0)
        return calculateDistance(furthestAwayOrder.asSequence())
    }


    private fun getFurthestAwayOrder(input: Sequence<Char>, position: Int): String {
        val result = input.map { i ->
            i to (1..WAYPOINTS.size).first { offset ->
                WAYPOINTS[(position + offset) % WAYPOINTS.size] == i
            }
        }
        val max = result.maxByOrNull { it.second }!!
        val rest = input.minusElement(max.first)

        return if (!rest.iterator().hasNext()) max.first.toString()
        else max.first.toString() + getFurthestAwayOrder(rest, position)
    }
}
