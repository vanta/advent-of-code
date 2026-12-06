package pl.vanta.adventofcode.year2017.day2;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Solver2 {
    // Checksum: the sum over rows of the difference between the row's largest and smallest number
    public static int solve(String input) {
        return input.lines()
                .filter(line -> !line.isBlank())
                .map(line -> Arrays.stream(line.trim().split("\\s+"))
                        .map(Integer::parseInt)
                        .toList())
                .mapToInt(Solver2::findDiff)
                .sum();
    }

    public static int findDiff(List<Integer> numbers) {
        return Collections.max(numbers) - Collections.min(numbers);
    }
}
