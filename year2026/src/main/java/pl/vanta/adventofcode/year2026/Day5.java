package pl.vanta.adventofcode.year2026;

import pl.vanta.adventofcode.ParserSolver;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Stream;

import static java.lang.Integer.parseInt;
import static java.lang.Integer.toOctalString;
import static java.util.stream.Collectors.toSet;

public class Day5 implements ParserSolver<List<Day5.Button>, Long> {

    private static final int MAX_PRESSES = 3;
    public static final int LIMIT = 9_999;

    @Override
    public int getDayNumber() {
        return 5;
    }

    @Override
    public List<Day5.Button> parse(String lines) {
        return Stream.of(lines.split(" "))
                .map(s -> s.substring(1, s.length() - 1))
                .map(Day5::map)
                .toList();
    }

    private static Button map(String str) {
        return switch (str) {
            case "bksp" -> new RemoveRight();
            case "oct" -> new Octal();
            case String s when str.contains("->") ->
                    new Replace(parseInt(s.substring(0, 1)), parseInt(s.substring(s.length() - 1)));
            case String s when str.startsWith("/") -> new Divide(parseInt(s.substring(1)));
            case String s when str.startsWith("*") -> new Multiply(parseInt(s.substring(1)));
            default -> new Append(parseInt(str));
        };
    }

    @Override
    public Long solve(List<Day5.Button> buttons) {
        return sum(reachableValues(buttons, MAX_PRESSES, Integer.MAX_VALUE));
    }

    @Override
    public Long solve2(List<Day5.Button> buttons) {
        return sum(reachableValues(buttons, Integer.MAX_VALUE, LIMIT));
    }

    private static Set<Integer> reachableValues(List<Button> buttons, int maxPresses, int limit) {
        var reachable = new HashSet<Integer>();
        var newFound = Set.of(0);

        for (int presses = 0; presses < maxPresses && !newFound.isEmpty(); presses++) {
            var next = newFound.stream()
                    .flatMap(value -> buttons.stream().map(button -> button.press(value)))
                    .filter(value -> value <= limit)
                    .collect(toSet());
            next.removeAll(reachable);
            reachable.addAll(next);
            newFound = next;
        }

        return reachable;
    }

    private static long sum(Set<Integer> values) {
        return values.stream()
                .mapToLong(Integer::longValue)
                .sum();
    }

    public interface Button {
        int press(int currentValue);
    }

    record Append(int number) implements Button {
        @Override
        public int press(int currentValue) {
            return currentValue == 0
                    ? number
                    : parseInt(String.valueOf(currentValue) + number);
        }
    }

    record Multiply(int number) implements Button {
        @Override
        public int press(int currentValue) {
            return currentValue * number;
        }
    }

    record Divide(int number) implements Button {
        @Override
        public int press(int currentValue) {
            return currentValue / number;
        }
    }

    record Replace(int oldOne, int newOne) implements Button {
        @Override
        public int press(int currentValue) {
            return parseInt(String.valueOf(currentValue).replace("" + oldOne, "" + newOne));
        }
    }

    record Octal() implements Button {
        @Override
        public int press(int currentValue) {
            return parseInt(toOctalString(currentValue));
        }
    }

    record RemoveRight() implements Button {
        @Override
        public int press(int currentValue) {
            String s = String.valueOf(currentValue);

            return s.length() == 1
                    ? 0
                    : parseInt(s.substring(0, s.length() - 1));
        }
    }
}
