package pl.vanta.adventofcode.year2026;

import pl.vanta.adventofcode.ParserSolver;

import static java.lang.Integer.parseInt;
import static pl.vanta.adventofcode.year2026.Day8.PasswordParams;

public class Day8 implements ParserSolver<PasswordParams, String> {

    private static final String SHOVEL = "SHOVEL";
    private static final String X = "X";

    @Override
    public int getDayNumber() {
        return 8;
    }

    @Override
    public PasswordParams parse(String input) {
        var lines = input.lines().toList();

        var seed = lines.get(0).replace("Seed: ", "");
        var start = lines.get(1).replace("Password start: ", "");
        var length = lines.get(1).replace("Password length: ", "");

        return new PasswordParams(seed, parseInt(start), parseInt(length));
    }

    @Override
    public String solve(PasswordParams input) {
        return "";
    }

    @Override
    public String solve2(PasswordParams input) {
        return "";
    }

    public record PasswordParams(String seed, int start, int length) {
    }
}