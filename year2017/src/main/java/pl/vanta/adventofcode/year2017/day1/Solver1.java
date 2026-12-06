package pl.vanta.adventofcode.year2017.day1;

import java.util.List;
import java.util.regex.MatchResult;
import java.util.regex.Pattern;

public class Solver1 {
    private static final Pattern REPEATED = Pattern.compile("(.)\\1+");

    // Sums the digits equal to the next one; the sequence is circular, so the last digit is compared with the first
    public static int solve(String input) {
        String digits = input.trim();
        int sum = 0;

        for (int i = 0; i < digits.length(); i++) {
            char current = digits.charAt(i);

            if (current == digits.charAt((i + 1) % digits.length())) {
                sum += Character.digit(current, 10);
            }
        }

        return sum;
    }

    // Runs of at least two identical characters, e.g. "baaabcc" -> ["aaa", "cc"]
    public static List<String> findGroups(String str) {
        return REPEATED.matcher(str)
                .results()
                .map(MatchResult::group)
                .toList();
    }
}
