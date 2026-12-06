package pl.vanta.adventofcode.year2021;

public class Day11 {
    private static final int DAYS = 100;
    private static final int MAX_ENERGY = 9;

    public static int[][] parse(String input) {
        return input.lines()
                .map(line -> line.trim().chars().map(c -> c - '0').toArray())
                .toArray(int[][]::new);
    }

    public static int solve(int[][] input) {
        int flashes = 0;

        for (int day = 0; day < DAYS; day++) {
            flashes += step(input);
        }

        return flashes;
    }

    // First step in which every octopus flashes
    public static long solve2(int[][] input) {
        int octopuses = input.length * input[0].length;
        int steps = 0;
        int flashes;

        do {
            flashes = step(input);
            steps++;
        } while (flashes != octopuses);

        return steps;
    }

    static int step(int[][] grid) {
        for (int[] row : grid) {
            for (int j = 0; j < row.length; j++) {
                row[j]++;
            }
        }

        boolean[][] flashed = new boolean[grid.length][grid[0].length];
        int flashes = 0;

        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[i].length; j++) {
                flashes += flash(grid, flashed, i, j);
            }
        }

        for (int[] row : grid) {
            for (int j = 0; j < row.length; j++) {
                if (row[j] > MAX_ENERGY) {
                    row[j] = 0;
                }
            }
        }

        return flashes;
    }

    // Flashes (i, j) if it has enough energy and has not flashed yet, then the neighbours it pushed over the limit
    private static int flash(int[][] grid, boolean[][] flashed, int i, int j) {
        if (grid[i][j] <= MAX_ENERGY || flashed[i][j]) {
            return 0;
        }

        flashed[i][j] = true;
        int flashes = 1;

        for (int di = -1; di <= 1; di++) {
            for (int dj = -1; dj <= 1; dj++) {
                int ni = i + di;
                int nj = j + dj;

                if ((di != 0 || dj != 0) && ni >= 0 && nj >= 0 && ni < grid.length && nj < grid[ni].length) {
                    grid[ni][nj]++;
                    flashes += flash(grid, flashed, ni, nj);
                }
            }
        }

        return flashes;
    }
}
