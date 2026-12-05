package pl.vanta.adventofcode.year2026;

import pl.vanta.adventofcode.ParserSolver;

import static java.util.Comparator.comparingInt;

public class Day2 implements ParserSolver<String, Integer> {
    private static final String COLORS = "roygbv";
    private static final char START = 'r';

    @Override
    public int getDayNumber() {
        return 2;
    }

    @Override
    public String parse(String lines) {
        return lines.strip();
    }

    @Override
    public Integer solve(String parsedInput) {
        var hops = 0;
        var previous = START;

        for (char current : parsedInput.toCharArray()) {
            hops += dist(previous, current);
            previous = current;
        }

        return hops;
    }

    @Override
    public Integer solve2(String parsedInput) {
        var sorted = parsedInput.chars()
                .boxed()
                .sorted(comparingInt((Integer c) -> dist(START, (char) c.intValue())).reversed())
                .collect(StringBuilder::new, StringBuilder::appendCodePoint, StringBuilder::append)
                .toString();

        return solve(sorted);
    }

    private static int dist(char from, char to) {
        return Math.floorMod(index(to) - index(from) - 1, COLORS.length()) + 1;
    }

    private static int index(char c) {
        var index = COLORS.indexOf(c);
        if (index < 0) {
            throw new IllegalArgumentException("invalid character " + c);
        }
        return index;
    }
}
