package pl.vanta.adventofcode.year2026;

import pl.vanta.adventofcode.ParserSolver;

import java.util.List;
import java.util.stream.Stream;

import static java.lang.String.join;

public class Day4 implements ParserSolver<List<String>, Integer> {

    private static final char WILDCARD = '?';

    @Override
    public int getDayNumber() {
        return 4;
    }

    @Override
    public List<String> parse(String lines) {
        return Stream.of(lines.split("\n"))
                .map(String::trim)
                .toList();
    }

    @Override
    public Integer solve(List<String> parsedInput) {
        return parsedInput.stream()
                .map(Day4::period)
                .map(String::length)
                .reduce(0, Integer::sum);
    }

    private static String period(String s) {
        int n = s.length();
        outer:
        for (int p = 1; p <= n; p++) {
            char[] unit = new char[p];
            java.util.Arrays.fill(unit, WILDCARD);
            for (int i = 0; i < n; i++) {
                char c = s.charAt(i);
                if (c == WILDCARD) continue;
                int r = i % p;
                if (unit[r] == WILDCARD) unit[r] = c;    // first known char for this slot
                else if (unit[r] != c) continue outer; // conflict, so p is not a period
            }
            return new String(unit);
        }
        return s; // only reached for the empty string
    }

    @Override
    public Integer solve2(List<String> parsedInput) {
        return period(join("", parsedInput)).length();
    }
}
