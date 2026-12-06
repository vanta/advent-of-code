package pl.vanta.adventofcode.year2021;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Day9 {
    private static final int MAX_HEIGHT = 9;
    private static final int[][] NEIGHBOURS = {{-1, 0}, {0, -1}, {1, 0}, {0, 1}};

    public static int[][] parse(String input) {
        return input.lines()
                .map(line -> line.trim().chars().map(c -> c - '0').toArray())
                .toArray(int[][]::new);
    }

    public static int solve(int[][] input) {
        int result = 0;

        for (int i = 0; i < input.length; i++) {
            for (int j = 0; j < input[i].length; j++) {
                if (isLowest(input, i, j)) {
                    result += input[i][j] + 1;
                }
            }
        }

        return result;
    }

    public static long solve2(int[][] input) {
        List<Integer> basinSizes = new ArrayList<>();

        for (int i = 0; i < input.length; i++) {
            for (int j = 0; j < input[i].length; j++) {
                if (isLowest(input, i, j)) {
                    basinSizes.add(basinSize(input, i, j, new boolean[input.length][input[0].length]));
                }
            }
        }

        return basinSizes.stream()
                .sorted(Comparator.reverseOrder())
                .limit(3)
                .mapToLong(Integer::longValue)
                .reduce(1, Math::multiplyExact);
    }

    static boolean isLowest(int[][] input, int i, int j) {
        for (int[] offset : NEIGHBOURS) {
            int ni = i + offset[0];
            int nj = j + offset[1];

            if (inside(input, ni, nj) && input[i][j] >= input[ni][nj]) {
                return false;
            }
        }

        return true;
    }

    // Grows the basin uphill from (i, j), stopping at height 9
    private static int basinSize(int[][] input, int i, int j, boolean[][] visited) {
        visited[i][j] = true;
        int size = 1;

        for (int[] offset : NEIGHBOURS) {
            int ni = i + offset[0];
            int nj = j + offset[1];

            if (inside(input, ni, nj)
                    && !visited[ni][nj]
                    && input[ni][nj] < MAX_HEIGHT
                    && input[ni][nj] > input[i][j]) {
                size += basinSize(input, ni, nj, visited);
            }
        }

        return size;
    }

    private static boolean inside(int[][] input, int i, int j) {
        return i >= 0 && j >= 0 && i < input.length && j < input[i].length;
    }
}
