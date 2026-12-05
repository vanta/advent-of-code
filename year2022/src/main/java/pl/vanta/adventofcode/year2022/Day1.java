package pl.vanta.adventofcode.year2022;

import pl.vanta.adventofcode.ParserSolver;

import java.util.Arrays;
import java.util.List;
import java.util.stream.IntStream;

import static java.util.Comparator.reverseOrder;

public class Day1 implements ParserSolver<List<List<String>>, Integer> {
    private static final int TOP = 3;

    @Override
    public int getDayNumber() {
        return 1;
    }

    @Override
    public List<List<String>> parse(String lines) {
        return Arrays.stream(lines.split("\n\n"))
                .map(block -> block.lines().toList())
                .toList();
    }

    @Override
    public Integer solve(List<List<String>> parsedInput) {
        return calories(parsedInput)
                .max()
                .orElseThrow();
    }

    @Override
    public Integer solve2(List<List<String>> parsedInput) {
        return calories(parsedInput)
                .boxed()
                .sorted(reverseOrder())
                .limit(TOP)
                .mapToInt(Integer::intValue)
                .sum();
    }

    private static IntStream calories(List<List<String>> elves) {
        return elves.stream()
                .mapToInt(elf -> elf.stream()
                        .mapToInt(Integer::parseInt)
                        .sum());
    }
}
