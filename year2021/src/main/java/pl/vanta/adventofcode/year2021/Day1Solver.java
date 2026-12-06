package pl.vanta.adventofcode.year2021;

import java.util.List;
import java.util.stream.IntStream;

public class Day1Solver {
    public static int solve(List<Integer> input) {
        return countIncreases(input, 1);
    }

    // Two 3-measurement windows share their middle values, so only the first and last measurement decide
    public static int solve2(List<Integer> input) {
        return countIncreases(input, 3);
    }

    private static int countIncreases(List<Integer> input, int distance) {
        return (int) IntStream.range(distance, input.size())
                .filter(i -> input.get(i) > input.get(i - distance))
                .count();
    }
}
