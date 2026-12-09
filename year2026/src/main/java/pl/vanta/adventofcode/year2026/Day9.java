package pl.vanta.adventofcode.year2026;

import pl.vanta.adventofcode.ParserSolver;

public class Day9 implements ParserSolver<char[][], Long> {

    @Override
    public int getDayNumber() {
        return 9;
    }

    @Override
    public char[][] parse(String input) {
        return input.lines()
                .map(String::toCharArray)
                .toArray(char[][]::new);
    }

    @Override
    public Long solve(char[][] input) {
        return 0L;
    }

    @Override
    public Long solve2(char[][] input) {
        return 0L;
    }
}
