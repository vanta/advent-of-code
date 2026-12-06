package pl.vanta.adventofcode.year2021;

import java.util.List;

public class Day2Parser {
    public static List<Day2Solver.Command> parse(String input) {
        return input.lines()
                .map(line -> line.trim().split(" "))
                .map(parts -> new Day2Solver.Command(parts[0], Integer.parseInt(parts[1])))
                .toList();
    }
}
