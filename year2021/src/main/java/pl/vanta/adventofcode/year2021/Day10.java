package pl.vanta.adventofcode.year2021;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;
import java.util.Map;
import java.util.Optional;

public class Day10 {
    private static final Map<Character, Character> CLOSING = Map.of('(', ')', '[', ']', '{', '}', '<', '>');
    private static final Map<Character, Integer> ERROR_POINTS = Map.of(')', 3, ']', 57, '}', 1197, '>', 25137);
    private static final Map<Character, Integer> COMPLETION_POINTS = Map.of(')', 1, ']', 2, '}', 3, '>', 4);

    public static String[] parse(String input) {
        return input.lines()
                .map(String::trim)
                .toArray(String[]::new);
    }

    public static int solve(String[] input) {
        int result = 0;

        for (String line : input) {
            var check = check(line);

            if (check.illegal().isPresent()) {
                result += ERROR_POINTS.get(check.illegal().get());
            }
        }

        return result;
    }

    public static long solve2(String[] input) {
        long[] scores = Arrays.stream(input)
                .map(Day10::check)
                .filter(check -> check.illegal().isEmpty())
                .mapToLong(check -> completionScore(check.missing()))
                .sorted()
                .toArray();

        return scores[scores.length / 2];
    }

    // Finds the first illegal closing character, or the closing characters missing at the end of the line
    private static Check check(String line) {
        Deque<Character> expected = new ArrayDeque<>();

        for (char c : line.toCharArray()) {
            if (CLOSING.containsKey(c)) {
                expected.push(CLOSING.get(c));
            } else if (expected.isEmpty() || expected.pop() != c) {
                return new Check(Optional.of(c), "");
            }
        }

        var missing = new StringBuilder();
        expected.forEach(missing::append);

        return new Check(Optional.empty(), missing.toString());
    }

    private static long completionScore(String missing) {
        long score = 0;

        for (char c : missing.toCharArray()) {
            score = score * 5 + COMPLETION_POINTS.get(c);
        }

        return score;
    }

    private record Check(Optional<Character> illegal, String missing) {
    }
}
