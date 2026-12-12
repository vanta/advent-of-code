package pl.vanta.adventofcode.year2026;

import pl.vanta.adventofcode.ParserSolver;

import java.util.List;

public class Day11 implements ParserSolver<List<String>, Long> {

    public static final long ID = 2026;

    @Override
    public int getDayNumber() {
        return 11;
    }

    @Override
    public List<String> parse(String input) {
        return input.lines().toList();
    }

    @Override
    public Long solve(List<String> input) {
        return 0L;
    }

    @Override
    public Long solve2(List<String> input) {
        return 0L;
    }
}
