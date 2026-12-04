package pl.vanta.adventofcode.year2026;

import pl.vanta.adventofcode.ParserSolver;

import java.util.List;
import java.util.stream.Stream;

public class Day4 implements ParserSolver<List<String>, Integer> {

    @Override
    public int getDayNumber() {
        return 4;
    }

    @Override
    public List<String> parse(String lines) {
        return Stream.of(lines.split(","))
                .map(String::trim)
                .toList();
    }

    @Override
    public Integer solve(List<String> parsedInput) {

        return 0;
    }

    @Override
    public Integer solve2(List<String> parsedInput) {


        return 0;
    }
}
