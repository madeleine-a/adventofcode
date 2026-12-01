package se.aoc.twentysix

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

internal class Day1Test {
    val day = Day1()
    val input = Day1::class.java.getResource("/twentysix/1_test.txt").readText()

    @Test
    fun part1() {
        val list = day.createList(input)
        assertEquals(186276, day.part1(list))
    }

    @Test
    fun part2() {
        val list = day.createList(input)
        assertEquals(193050, day.part2(list))
    }
}

