package pl.vanta.adventofcode.year2021;

import java.util.Arrays;
import java.util.PriorityQueue;

import static java.util.Comparator.comparingInt;

public class Day15 {
    private static final int TILES = 5;
    private static final int MAX_RISK = 9;
    private static final int[][] NEIGHBOURS = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};

    public static int[][] parse(String input) {
        return input.lines()
                .map(line -> line.trim().chars().map(c -> c - '0').toArray())
                .toArray(int[][]::new);
    }

    // Dijkstra from the top left to the bottom right corner; entering a cell costs its risk
    public static long solve(int[][] input) {
        int rows = input.length;
        int columns = input[0].length;
        int[][] distance = new int[rows][columns];
        for (int[] row : distance) {
            Arrays.fill(row, Integer.MAX_VALUE);
        }

        // Entries are {distance, row, column}; outdated entries are skipped when polled
        PriorityQueue<int[]> queue = new PriorityQueue<>(comparingInt(entry -> entry[0]));
        distance[0][0] = 0;
        queue.add(new int[]{0, 0, 0});

        while (!queue.isEmpty()) {
            int[] current = queue.poll();
            int i = current[1];
            int j = current[2];

            if (current[0] > distance[i][j]) {
                continue;
            }

            for (int[] offset : NEIGHBOURS) {
                int ni = i + offset[0];
                int nj = j + offset[1];

                if (ni >= 0 && nj >= 0 && ni < rows && nj < columns) {
                    int candidate = distance[i][j] + input[ni][nj];

                    if (candidate < distance[ni][nj]) {
                        distance[ni][nj] = candidate;
                        queue.add(new int[]{candidate, ni, nj});
                    }
                }
            }
        }

        return distance[rows - 1][columns - 1];
    }

    public static long solve2(int[][] input) {
        return solve(expand(input));
    }

    // Repeats the map 5 times in both directions; each tile adds 1 to the risk, wrapping from 9 back to 1
    static int[][] expand(int[][] input) {
        int rows = input.length;
        int columns = input[0].length;
        int[][] result = new int[rows * TILES][columns * TILES];

        for (int i = 0; i < result.length; i++) {
            for (int j = 0; j < result[i].length; j++) {
                int risk = input[i % rows][j % columns] + i / rows + j / columns;
                result[i][j] = (risk - 1) % MAX_RISK + 1;
            }
        }

        return result;
    }
}
