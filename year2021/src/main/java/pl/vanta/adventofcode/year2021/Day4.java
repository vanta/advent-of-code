package pl.vanta.adventofcode.year2021;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Day4 {
    private static final int SIZE = 5;

    public static Bingo parse(String input) {
        List<String> lines = input.lines().toList();

        List<Integer> numbers = Arrays.stream(lines.getFirst().trim().split(","))
                .map(Integer::parseInt)
                .toList();

        List<Board> boards = new ArrayList<>();
        for (int i = 2; i + SIZE <= lines.size(); i += SIZE + 1) {
            boards.add(Board.parse(lines.subList(i, i + SIZE)));
        }

        return new Bingo(numbers, boards);
    }

    public static int solve(Bingo bingo) {
        for (int number : bingo.numbers()) {
            for (Board board : bingo.boards()) {
                if (board.mark(number)) {
                    return board.calculateScore(number);
                }
            }
        }

        return -1;
    }

    public static int solve2(Bingo bingo) {
        List<Board> boardsLeft = new ArrayList<>(bingo.boards());

        for (int number : bingo.numbers()) {
            for (Board board : List.copyOf(boardsLeft)) {
                if (board.mark(number)) {
                    if (boardsLeft.size() == 1) {
                        return board.calculateScore(number);
                    }

                    boardsLeft.remove(board);
                }
            }
        }

        return -1;
    }

    public record Bingo(List<Integer> numbers, List<Board> boards) {
    }

    public static class Board {
        private final int[][] numbers = new int[SIZE][];
        private final boolean[][] marked = new boolean[SIZE][SIZE];

        static Board parse(List<String> lines) {
            var board = new Board();

            for (int i = 0; i < SIZE; i++) {
                board.numbers[i] = Arrays.stream(lines.get(i).trim().split("\\s+"))
                        .mapToInt(Integer::parseInt)
                        .toArray();
            }

            return board;
        }

        boolean mark(int number) {
            for (int i = 0; i < SIZE; i++) {
                for (int j = 0; j < SIZE; j++) {
                    if (numbers[i][j] == number) {
                        marked[i][j] = true;
                    }
                }
            }

            return isWinning();
        }

        boolean isWinning() {
            for (int i = 0; i < SIZE; i++) {
                boolean row = true;
                boolean column = true;

                for (int j = 0; j < SIZE; j++) {
                    row &= marked[i][j];
                    column &= marked[j][i];
                }

                if (row || column) {
                    return true;
                }
            }

            return false;
        }

        int calculateScore(int number) {
            return number * sumUnmarkedNumbers();
        }

        int sumUnmarkedNumbers() {
            int sum = 0;

            for (int i = 0; i < SIZE; i++) {
                for (int j = 0; j < SIZE; j++) {
                    if (!marked[i][j]) {
                        sum += numbers[i][j];
                    }
                }
            }

            return sum;
        }
    }
}
