package pl.vanta.adventofcode.year2026;

import pl.vanta.adventofcode.ParserSolver;

import static java.lang.Integer.parseInt;
import static org.apache.commons.lang3.StringUtils.reverse;
import static pl.vanta.adventofcode.year2026.Day8.PasswordParams;

public class Day8 implements ParserSolver<PasswordParams, String> {
    private static final long OFFSET = 100_000_000_000_000L;

    @Override
    public int getDayNumber() {
        return 8;
    }

    @Override
    public PasswordParams parse(String input) {
        var lines = input.lines().toList();

        var seed = lines.get(0).replace("Seed: ", "");
        var start = lines.get(1).replace("Password start: ", "");
        var length = lines.get(2).replace("Password length: ", "");

        return new PasswordParams(seed, parseInt(start), parseInt(length));
    }

    @Override
    public String solve(PasswordParams input) {
        var sb = new StringBuilder(input.seed);

        int step = 1;
        while (sb.length() <= input.length + input.start) {
            var copy = sb.substring(step - 1, step + step - 1);
            sb.append(reverse(copy));
            step++;
        }

        return sb.substring(input.start - 1, input.start + input.length - 1);
    }

    @Override
    public String solve2(PasswordParams input) {
        var newInput = new PasswordParams2(input.seed, input.start + OFFSET, input.length);

        var sb = new StringBuilder(newInput.seed);

        int step = 1;
        while (sb.length() <= newInput.length + newInput.start) {
            var copy = sb.substring(step - 1, step + step - 1);
            sb.append(reverse(copy));
            step++;
        }

//        return sb.substring(newInput.start - 1, input.newInput + newInput.length - 1);
        return "";
    }

    public record PasswordParams(String seed, int start, int length) {
    }
    public record PasswordParams2(String seed, long start, int length) {
    }
}