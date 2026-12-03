package pl.vanta.adventofcode.year2026;

import pl.vanta.adventofcode.ParserSolver;

import java.util.List;
import java.util.Map.Entry;
import java.util.stream.Stream;

import static java.util.Comparator.reverseOrder;
import static java.util.Map.Entry.comparingByValue;
import static java.util.function.Function.identity;
import static java.util.stream.Collectors.counting;
import static java.util.stream.Collectors.groupingBy;

public class Day1 implements ParserSolver<List<Integer>, Integer> {
    @Override
    public int getDayNumber() {
        return 1;
    }

    @Override
    public List<Integer> parse(String lines) {
        return Stream.of(lines.split("\n"))
                .map(Integer::parseInt)
                .toList();
    }

    @Override
    public Integer solve(List<Integer> parsedInput) {
        return parsedInput.stream()
                .collect(groupingBy(identity(), counting()))
                .entrySet().stream()
                .sorted(comparingByValue(reverseOrder()))
                .limit(3)
                .map(Entry::getKey)
                .reduce(1, Math::multiplyExact);
    }

    @Override
    public Integer solve2(List<Integer> parsedInput) {
        return parsedInput.stream()
                .collect(groupingBy(identity(), counting()))
                .entrySet().stream()
                .sorted(comparingByValue())
                .limit(3)
                .map(Entry::getKey)
                .reduce(1, Math::multiplyExact);

    }

}
