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
    private static final char DAMAGED = '.';

    private static final String CONNECTED_FROM_TOP = "|LJ";
    private static final String CONNECTED_FROM_BOTTOM = "|7F";
    private static final String CONNECTED_FROM_LEFT = "-7J";
    private static final String CONNECTED_FROM_RIGHT = "-FL";

    private static final String NOT_CONNECTED_FROM_TOP = "-F7";
    private static final String NOT_CONNECTED_FROM_BOTTOM = "-LJ";
    private static final String NOT_CONNECTED_FROM_LEFT = "|FL";
    private static final String NOT_CONNECTED_FROM_RIGHT = "|J7";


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
        do {
            print(input);
        } while (fixMainboard(input));

        return calculateTime(input);
    }

    private void print(char[][] input) {
        for (char[] row : input) {
            for (char character : row) {
                System.out.print(character);
            }
            System.out.print("\n");
        }
        System.out.println("-------------------------------------");
    }

    private boolean fixMainboard(char[][] input) {
        var changed = false;
        for (int row = 0; row < input.length; row++) {
            for (int col = 0; col < input[row].length; col++) {
                if (input[row][col] == DAMAGED) {
                    var newChar = getPosition(input, row, col);

                    if (newChar != DAMAGED) {
                        input[row][col] = newChar;
                        changed = true;
                    }

                }
            }
        }
        return changed;
    }

    private long calculateTime(char[][] input) {
        long result = 0;

        for (int row = 0; row < input.length; row++) {
            for (int col = 0; col < input[row].length; col++) {
                char key = input[row][col];
                if (key != OBSTRUCTION) {
                    long positionFactor = 1L + (1_000L * col) + row;
                    int orDefault = PRINT_TIMES.getOrDefault(key, 0);
                    result += orDefault * positionFactor;
                }
            }
        }

        return result;
    }

    private char getPosition(char[][] input, int row, int col) {
        if (isTopLeft(row, col, input)) {
            return 'F';
        } else if (isTopRight(row, col, input)) {
            return '7';
        } else if (isBottomLeft(row, col, input)) {
            return 'L';
        } else if (isBottomRight(row, col, input)) {
            return 'J';
        } else if (isHorizontal(row, col, input)) {
            return '-';
        } else if (isVertical(row, col, input)) {
            return '|';
        } else {
            return '.';
        }
    }

    private static boolean contains(String s, char c) {
        return s.indexOf(c) >= 0;
    }

    private static boolean isTopLeft(int row, int col, char[][] c) {
        char top = row == 0 ? '#' : c[row - 1][col];
        char bottom = row == c.length - 1 ? '#' : c[row + 1][col];
        char left = col == 0 ? '#' : c[row][col - 1];
        char right = col == c[0].length - 1 ? '#' : c[row][col + 1];

        return ((top == '#' || top == 'L' || top == 'J') && (left == '#' || left == 'J' || left == '7'))
                || (contains(CONNECTED_FROM_TOP, bottom) && contains(CONNECTED_FROM_LEFT, right));
    }

    private boolean isTopRight(int row, int col, char[][] c) {
        char top = row == 0 ? '#' : c[row - 1][col];
        char bottom = row == c.length - 1 ? '#' : c[row + 1][col];
        char left = col == 0 ? '#' : c[row][col - 1];
        char right = col == c[0].length - 1 ? '#' : c[row][col + 1];

        return ((top == '#' || top == 'L' || top == 'J') && (right == '#' || right == 'L' || right == 'F'))
                || (contains(CONNECTED_FROM_TOP, bottom) && contains(CONNECTED_FROM_RIGHT, left));
    }

    private boolean isBottomLeft(int row, int col, char[][] c) {
        char top = row == 0 ? '#' : c[row - 1][col];
        char bottom = row == c.length - 1 ? '#' : c[row + 1][col];
        char left = col == 0 ? '#' : c[row][col - 1];
        char right = col == c[0].length - 1 ? '#' : c[row][col + 1];

        return ((bottom == '#' || bottom == '7' || bottom == 'F') && (left == '#' || left == 'J' || left == '7'))
                || (contains(CONNECTED_FROM_BOTTOM, top) && contains(CONNECTED_FROM_LEFT, right));
    }

    private static boolean isBottomRight(int row, int col, char[][] c) {
        char top = row == 0 ? '#' : c[row - 1][col];
        char bottom = row == c.length - 1 ? '#' : c[row + 1][col];
        char left = col == 0 ? '#' : c[row][col - 1];
        char right = col == c[0].length - 1 ? '#' : c[row][col + 1];

        return ((bottom == '#' || bottom == '7' || bottom == 'F') && (right == '#' || right == 'L' || right == 'F'))
                || (contains(CONNECTED_FROM_BOTTOM, top) && contains(CONNECTED_FROM_RIGHT, left));
    }

    private static boolean isHorizontal(int row, int col, char[][] c) {
        char top = row == 0 ? '#' : c[row - 1][col];
        char bottom = row == c.length - 1 ? '#' : c[row + 1][col];
        char left = col == 0 ? '#' : c[row][col - 1];
        char right = col == c[0].length - 1 ? '#' : c[row][col + 1];

        return ((contains(CONNECTED_FROM_RIGHT, left)) && (contains(CONNECTED_FROM_LEFT, right)))
                || ((contains(NOT_CONNECTED_FROM_TOP, bottom) && contains(NOT_CONNECTED_FROM_BOTTOM, top)))
//                || ((contains(CONNECTED_FROM_RIGHT, left)) && (contains(NOT_CONNECTED_FROM_TOP, bottom)))
//                || ((contains(CONNECTED_FROM_LEFT, right)) && (contains(NOT_CONNECTED_FROM_BOTTOM, top)))
                ;
    }

    private static boolean isVertical(int row, int col, char[][] c) {
        char top = row == 0 ? '#' : c[row - 1][col];
        char bottom = row == c.length - 1 ? '#' : c[row + 1][col];
        char left = col == 0 ? '#' : c[row][col - 1];
        char right = col == c[0].length - 1 ? '#' : c[row][col + 1];

        return ((contains(CONNECTED_FROM_TOP, bottom)) && (contains(CONNECTED_FROM_BOTTOM, top)))
                || ((contains(NOT_CONNECTED_FROM_LEFT, right) && contains(NOT_CONNECTED_FROM_RIGHT, left)));
    }

    @Override
    public Long solve2(char[][] input) {
        return 0L;
    }

}
