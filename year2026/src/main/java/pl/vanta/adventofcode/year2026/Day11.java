package pl.vanta.adventofcode.year2026;

import pl.vanta.adventofcode.ParserSolver;

import java.util.List;
import java.util.function.Predicate;

import static java.lang.Long.parseLong;

public class Day11 implements ParserSolver<List<Day11.Acc>, Long> {

    private static final long ID = 2026;

    @Override
    public int getDayNumber() {
        return 11;
    }

    @Override
    public List<Day11.Acc> parse(String input) {
        return input.lines()
                .map(s -> s.substring(6))
                .map(this::map)
                .toList();
    }

    private Acc map(String s) {
        var a = s.trim().split(" ");

        if ("acc".equals(a[0])) {
            return new AddAcc(parseLong(a[2]), extractCondition(a));
        } else {
            return new SubAcc(parseLong(a[0]), extractCondition(a));
        }
    }

    private Predicate<Long> extractCondition(String[] a) {
        if (a.length > 3) {
            if (">".equals(a[5])) {
                return (Long l) -> l > parseLong(a[6]);
            } else {
                return (Long l) -> l < parseLong(a[6]);
            }
        }

        return (Long _) -> true;
    }

    @Override
    public Long solve(List<Day11.Acc> input) {
        long result = ID;

        for (Day11.Acc acc : input) {
            if (acc.shouldApply(result)) {
                result = acc.calc(result);
            }
        }

        return result;
    }

    @Override
    public Long solve2(List<Day11.Acc> input) {
        return 0L;
    }

    public interface Acc {
        long calc(long acc);

        boolean shouldApply(long acc);
    }

    public record AddAcc(long x, Predicate<Long> cond) implements Acc {
        @Override
        public long calc(long acc) {
            return acc + x;
        }

        @Override
        public boolean shouldApply(long acc) {
            return cond.test(acc);
        }
    }

    public record SubAcc(long x, Predicate<Long> cond) implements Acc {
        @Override
        public long calc(long acc) {
            return x - acc;
        }

        @Override
        public boolean shouldApply(long acc) {
            return cond.test(acc);
        }
    }
}
