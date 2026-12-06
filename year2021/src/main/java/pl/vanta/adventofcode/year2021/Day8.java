package pl.vanta.adventofcode.year2021;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class Day8 {
    // Segment counts of 1, 7, 4 and 8, the digits that can be told apart by length alone
    private static final Set<Integer> UNIQUE_LENGTHS = Set.of(2, 3, 4, 7);

    public static List<Line> parse(String input) {
        return input.lines()
                .map(line -> line.split("\\|"))
                .map(parts -> new Line(words(parts[0]), words(parts[1])))
                .toList();
    }

    private static List<String> words(String s) {
        return Arrays.asList(s.trim().split(" "));
    }

    public static int solve(List<Line> input) {
        return (int) input.stream()
                .flatMap(line -> line.outputs().stream())
                .filter(output -> UNIQUE_LENGTHS.contains(output.length()))
                .count();
    }

    public static long solve2(List<Line> input) {
        return input.stream()
                .mapToLong(Line::value)
                .sum();
    }

    public record Line(List<String> inputs, List<String> outputs) {
        int value() {
            Map<Set<Character>, Integer> digits = decode();

            int result = 0;
            for (String output : outputs) {
                result = result * 10 + digits.get(segments(output));
            }

            return result;
        }

        private Map<Set<Character>, Integer> decode() {
            List<Set<Character>> bySize = inputs.stream()
                    .sorted(Comparator.comparingInt(String::length))
                    .map(Line::segments)
                    .toList();

            var x1 = bySize.get(0);
            var x7 = bySize.get(1);
            var x4 = bySize.get(2);
            var x8 = bySize.get(9);
            List<Set<Character>> fiveSegments = new ArrayList<>(bySize.subList(3, 6));
            List<Set<Character>> sixSegments = new ArrayList<>(bySize.subList(6, 9));

            var x3 = take(fiveSegments, x7);
            var x9 = take(sixSegments, x3);
            var x0 = take(sixSegments, x1);
            var x6 = sixSegments.getFirst();

            Set<Character> x4WithoutX1 = new HashSet<>(x4);
            x4WithoutX1.removeAll(x1);
            var x5 = take(fiveSegments, x4WithoutX1);
            var x2 = fiveSegments.getFirst();

            Map<Set<Character>, Integer> digits = new HashMap<>();
            List.of(x0, x1, x2, x3, x4, x5, x6, x7, x8, x9)
                    .forEach(digit -> digits.put(digit, digits.size()));

            return digits;
        }

        // Removes and returns the first candidate that has all the given segments
        private static Set<Character> take(List<Set<Character>> candidates, Set<Character> required) {
            var found = candidates.stream()
                    .filter(candidate -> candidate.containsAll(required))
                    .findFirst()
                    .orElseThrow();

            candidates.remove(found);

            return found;
        }

        private static Set<Character> segments(String s) {
            return s.chars()
                    .mapToObj(c -> (char) c)
                    .collect(Collectors.toSet());
        }
    }
}
