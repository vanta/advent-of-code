package pl.vanta.adventofcode.year2021;

import java.util.Arrays;
import java.util.List;

public class Day6 {
    private static final int DAYS = 80;
    private static final int DAYS2 = 256;
    private static final int RESET_TIMER = 6;
    private static final int NEW_TIMER = 8;

    public static List<Integer> parse(String input) {
        return Arrays.stream(input.trim().split(","))
                .map(String::trim)
                .map(Integer::parseInt)
                .toList();
    }

    public static int solve(List<Integer> numbers) {
        return (int) simulate(numbers, DAYS);
    }

    public static long solve2(List<Integer> numbers) {
        return simulate(numbers, DAYS2);
    }

    // Counts fish per timer value instead of tracking each fish
    private static long simulate(List<Integer> numbers, int days) {
        long[] shoal = new long[NEW_TIMER + 1];
        numbers.forEach(timer -> shoal[timer]++);

        for (int day = 0; day < days; day++) {
            long spawning = shoal[0];

            System.arraycopy(shoal, 1, shoal, 0, NEW_TIMER);
            shoal[RESET_TIMER] += spawning;
            shoal[NEW_TIMER] = spawning;
        }

        return Arrays.stream(shoal).sum();
    }
}
