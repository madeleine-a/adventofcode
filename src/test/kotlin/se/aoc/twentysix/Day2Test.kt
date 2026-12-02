package se.aoc.twentysix

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.CsvSource
import kotlin.streams.asSequence

internal class Day2Test {
    val day = Day2()
    val input = Day2::class.java.getResource("/twentysix/2_test.txt").readText()

    @Test
    fun part1() {
        val list = day.createList(input)
        assertEquals(16, day.part1(list))
    }

    @ParameterizedTest
    @CsvSource(
        "vrvbvg, 33",
        "rybryb, 32",
        "groovyyoyo, 55",
        "roygbvroygbvroygbv, 103"
    )
    fun part2(input: String, expected: Int) {
        val list = input.asSequence()
        assertEquals(expected, day.part2(list))
    }
}

