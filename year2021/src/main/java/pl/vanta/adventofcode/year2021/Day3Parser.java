package pl.vanta.adventofcode.year2021;

import java.util.List;

public class Day3Parser {
    public static List<String> parse(String input) {
        return input.lines()
                .map(String::trim)
                .toList();
    }
}
