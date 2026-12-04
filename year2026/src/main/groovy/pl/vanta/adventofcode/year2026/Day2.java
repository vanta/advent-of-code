package pl.vanta.adventofcode.year2026;

import pl.vanta.adventofcode.ParserSolver;

import static java.util.Comparator.comparing;
import static java.util.stream.Collectors.joining;

public class Day2 implements ParserSolver<char[], Integer> {
    @Override
    public int getDayNumber() {
        return 2;
    }

    @Override
    public char[] parse(String lines) {
        return lines.toCharArray();
    }

    @Override
    public Integer solve(char[] parsedInput) {
        var hops = 0;

        var previous = 'r';
        for (char current : parsedInput) {
            hops += dist(current, previous);
            previous = current;
        }

        return hops;
    }

    @Override
    public Integer solve2(char[] parsedInput) {
        var newInput = new String(parsedInput)
                .chars()
                .mapToObj(c -> (char) c)
                .sorted(comparing(this::distFromR).reversed())
                .map(String::valueOf)
                .collect(joining());

        return solve(newInput.toCharArray());
    }

    private int index(char c) {
        return switch (c) {
            case 'r' -> 6;
            case 'o' -> 1;
            case 'y' -> 2;
            case 'g' -> 3;
            case 'b' -> 4;
            case 'v' -> 5;
            default -> throw new IllegalArgumentException("invalid character " + c);
        };
    }

    private int dist(char c1, char c2) {
        int dist = c1 == c2 ? 6 : index(c1) - index(c2);
        if (dist < 0) {
            dist += 6;
        }
        return dist;
    }

    private int distFromR(char c) {
        return switch (c) {
            case 'r' -> 6;
            case 'o' -> 1;
            case 'y' -> 2;
            case 'g' -> 3;
            case 'b' -> 4;
            case 'v' -> 5;
            default -> throw new IllegalArgumentException("invalid character " + c);
        };
    }

}
