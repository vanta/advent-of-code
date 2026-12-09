package pl.vanta.adventofcode.year2026;

import pl.vanta.adventofcode.ParserSolver;

import java.util.Map;

public class Day9 implements ParserSolver<char[][], Long> {

    private static final char OBSTRUCTION = '#';
    private static final Map<Character, Integer> PRINT_TIMES = Map.of(
            '|', 2,
            '-', 3,
            'F', 5,
            '7', 7,
            'L', 11,
            'J', 13
    );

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
        return calculateTime(input);
    }

    long calculateTime(char[][] input) {
        long result = 0;

        for (int row = 0; row < input.length; row++) {
            for (int col = 0; col < input[row].length; col++) {
                char key = input[row][col];
                if (key != OBSTRUCTION) {
                    long positionFactor = 1L + (1_000L * col) + row;
                    int orDefault = PRINT_TIMES.getOrDefault(key, 0);
                    result += orDefault * positionFactor;
                    System.out.println("Position is: x=" + row + ", y=" + col + ", key=" + key + ", result is " + result);
                }
            }
        }

        return result;
    }

    @Override
    public Long solve2(char[][] input) {
        return 0L;
    }
}
