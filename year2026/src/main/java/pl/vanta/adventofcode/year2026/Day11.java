package pl.vanta.adventofcode.year2026;

import pl.vanta.adventofcode.ParserSolver;

import java.util.ArrayList;
import java.util.List;
import java.util.TreeMap;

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
        // counts.get(i) covers [lo, hi]: how many starting values reach each acc there so far
        List<Segment> counts = List.of(new Segment(MIN_VALUE, MAX_VALUE, 1));

        for (Op op : input) {
            counts = step(counts, op);
        }

        return counts.stream()
                .filter(s -> s.lo <= ID && ID <= s.hi)
                .findFirst()
                .orElseThrow()
                .count;
    }

    private static List<Segment> step(List<Segment> counts, Op op) {
        // counts may overlap after an op is applied: sum them with a sweep over start/end events
        TreeMap<Long, Long> events = new TreeMap<>();
        events.put(MIN_VALUE, 0L);

        for (Segment s : counts) {
            // where the condition is false, acc is unchanged
            if (s.lo < op.min) {
                addEvents(events, s.lo, Math.min(s.hi, op.min - 1), s.count);
            }
            if (s.hi > op.max) {
                addEvents(events, Math.max(s.lo, op.max + 1), s.hi, s.count);
            }
            // where it holds, the range moves: shifted by x, or mirrored for x - acc
            long lo = Math.max(s.lo, op.min);
            long hi = Math.min(s.hi, op.max);
            if (lo <= hi) {
                if (op.sign == 1) {
                    addEvents(events, op.map(lo), op.map(hi), s.count);
                } else {
                    addEvents(events, op.map(hi), op.map(lo), s.count);
                }
            }
        }

        List<Segment> result = new ArrayList<>();
        long count = 0;
        var it = events.entrySet().iterator();
        var e = it.next();
        while (e != null) {
            count += e.getValue();
            var next = it.hasNext() ? it.next() : null;
            long lo = e.getKey();
            long hi = next == null ? MAX_VALUE : next.getKey() - 1;

            if (!result.isEmpty() && result.getLast().count == count) {
                result.set(result.size() - 1, new Segment(result.getLast().lo, hi, count));
            } else {
                result.add(new Segment(lo, hi, count));
            }
            e = next;
        }
        return result;
    }

    private static void addEvents(TreeMap<Long, Long> events, long lo, long hi, long count) {
        events.merge(lo, count, Math::addExact);
        if (hi != MAX_VALUE) {
            events.merge(hi + 1, -count, Math::addExact);
        }
    }

    private record Segment(long lo, long hi, long count) {
    }

    public record Op(long x, long sign, long min, long max) {
        long apply(long acc) {
            return acc >= min && acc <= max
                    ? x + sign * acc
                    : acc;
        }

        /**
         * x + sign * acc, keeping MIN_VALUE / MAX_VALUE as -inf / +inf.
         */
        long map(long acc) {
            if (acc == MIN_VALUE || acc == MAX_VALUE) {
                boolean posInf = (acc == MAX_VALUE) == (sign == 1);
                return posInf ? MAX_VALUE : MIN_VALUE;
            }
            return x + sign * acc;
        }
    }
}
