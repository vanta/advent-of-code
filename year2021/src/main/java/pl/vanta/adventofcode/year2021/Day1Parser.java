package pl.vanta.adventofcode.year2021;

import java.util.List;

public class Day1Parser {
    public static List<Integer> parse(String input) {
        return input.lines()
                .map(String::trim)
                .map(Integer::parseInt)
                .toList();
    }
}
