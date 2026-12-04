package pl.vanta.adventofcode.year2026;

import pl.vanta.adventofcode.ParserSolver;

import java.util.Comparator;
import java.util.List;
import java.util.Map.Entry;

import static java.util.Comparator.naturalOrder;
import static java.util.Comparator.reverseOrder;
import static java.util.Map.Entry.comparingByValue;
import static java.util.function.Function.identity;
import static java.util.stream.Collectors.counting;
import static java.util.stream.Collectors.groupingBy;

public class Day1 implements ParserSolver<List<Integer>, Integer> {
    private static final int TOP = 3;

    @Override
    public int getDayNumber() {
        return 1;
    }

    @Override
    public List<Integer> parse(String lines) {
        return lines.lines()
                .map(Integer::parseInt)
                .toList();
    }

    @Override
    public Integer solve(List<Integer> parsedInput) {
        return productOfTop(parsedInput, reverseOrder());
    }

    @Override
    public Integer solve2(List<Integer> parsedInput) {
        return productOfTop(parsedInput, naturalOrder());
    }

    private static int productOfTop(List<Integer> numbers, Comparator<Long> frequencyOrder) {
        return numbers.stream()
                .collect(groupingBy(identity(), counting()))
                .entrySet().stream()
                .sorted(comparingByValue(frequencyOrder))
                .limit(TOP)
                .map(Entry::getKey)
                .reduce(1, Math::multiplyExact);
    }
}
