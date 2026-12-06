package pl.vanta.adventofcode.year2021;

import java.util.List;

import static java.lang.Integer.parseInt;

public class Day3Solver {
    public static int solve(List<String> input) {
        int width = input.getFirst().length();
        var gamma = new StringBuilder();
        var epsilon = new StringBuilder();

        for (int i = 0; i < width; i++) {
            boolean onesWin = count(input, i) > 0;

            gamma.append(onesWin ? '1' : '0');
            epsilon.append(onesWin ? '0' : '1');
        }

        return parseInt(gamma.toString(), 2) * parseInt(epsilon.toString(), 2);
    }

    public static int solve2(List<String> input) {
        String oxygen = rating(input, 0, true);
        String co2 = rating(input, 0, false);

        return parseInt(oxygen, 2) * parseInt(co2, 2);
    }

    // Keeps the rows with the most (or least) common bit at currentBit until one row is left; ties keep '1' (or '0')
    static String rating(List<String> rows, int currentBit, boolean mostCommon) {
        if (rows.size() == 1) {
            return rows.getFirst();
        }

        boolean onesWin = count(rows, currentBit) >= 0;
        char kept = onesWin == mostCommon ? '1' : '0';

        var filtered = rows.stream()
                .filter(row -> row.charAt(currentBit) == kept)
                .toList();

        return rating(filtered, currentBit + 1, mostCommon);
    }

    // Number of '1' minus number of '0' at the given position
    static int count(List<String> rows, int bitIndex) {
        int count = 0;

        for (String row : rows) {
            count += row.charAt(bitIndex) == '1' ? 1 : -1;
        }

        return count;
    }
}
