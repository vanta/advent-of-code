package pl.vanta.adventofcode.year2021;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.function.IntUnaryOperator;
import java.util.stream.IntStream;

import static java.lang.Math.abs;

public class Day7 {
    public static List<Integer> parse(String input) {
        return Arrays.stream(input.trim().split(","))
                .map(String::trim)
                .map(Integer::parseInt)
                .toList();
    }

    public static int solve(List<Integer> positions) {
        return (int) minimalFuel(positions, distance -> distance);
    }

    public static long solve2(List<Integer> positions) {
        return minimalFuel(positions, distance -> distance * (distance + 1) / 2);
    }

    private static long minimalFuel(List<Integer> positions, IntUnaryOperator fuelForDistance) {
        int max = Collections.max(positions);

        return IntStream.rangeClosed(0, max)
                .mapToLong(target -> positions.stream()
                        .mapToLong(position -> fuelForDistance.applyAsInt(abs(position - target)))
                        .sum())
                .min()
                .orElseThrow();
    }
}
