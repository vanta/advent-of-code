package pl.vanta.adventofcode.year2026;

import pl.vanta.adventofcode.ParserSolver;

import java.util.List;

import static java.lang.Long.*;

public class Day11 implements ParserSolver<List<Day11.Op>, Long> {

    private static final long ID = 2026;

    @Override
    public int getDayNumber() {
        return 11;
    }

    @Override
    public List<Op> parse(String input) {
        return input.lines()
                .map(Day11::parseLine)
                .toList();
    }

    private static Op parseLine(String line) {
        var a = line.substring(6).trim().split(" ");

        boolean add = "acc".equals(a[0]);
        long x = parseLong(add ? a[2] : a[0]);
        long sign = add ? 1 : -1;

        long min = MIN_VALUE;
        long max = MAX_VALUE;
        if (a.length > 3) {
            long t = parseLong(a[6]);
            if (">".equals(a[5])) {
                min = t + 1;
            } else {
                max = t - 1;
            }
        }

        return new Op(x, sign, min, max);
    }

    @Override
    public Long solve(List<Op> input) {
        long acc = ID;

        for (Op op : input) {
            acc = op.apply(acc);
        }

        return acc;
    }

    @Override
    public Long solve2(List<Op> input) {
        return 0L;
    }

    public record Op(long x, long sign, long min, long max) {
        long apply(long acc) {
            return acc >= min && acc <= max
                    ? x + sign * acc
                    : acc;
        }
    }
}
