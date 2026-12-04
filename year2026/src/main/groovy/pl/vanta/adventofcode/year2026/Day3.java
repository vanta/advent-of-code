package pl.vanta.adventofcode.year2026;

import pl.vanta.adventofcode.Location;
import pl.vanta.adventofcode.ParserSolver;

import java.util.*;
import java.util.stream.Stream;

public class Day3 implements ParserSolver<List<Location>, Integer> {

    private static final char TREE = '#';

    @Override
    public int getDayNumber() {
        return 3;
    }

    @Override
    public List<Location> parse(String lines) {
//        System.out.println(lines);
        var chars = Stream.of(lines.split("\n"))
                .map(String::toCharArray)
                .toArray(char[][]::new);

        var trees = new ArrayList<Location>();
        for (int i = 0; i < chars.length; i++) {
            for (int j = 0; j < chars[i].length; j++) {
                if (chars[i][j] == TREE) {
                    trees.add(new Location(i, j));
                }
            }
        }
        return trees;
    }

    @Override
    public Integer solve(List<Location> parsedInput) {
        var squares = 0;
        for (int a = 0; a < parsedInput.size(); a++) {
            for (int b = a + 1; b < parsedInput.size(); b++) {
                if (canFormSquare(parsedInput.get(a), parsedInput.get(b))) {
                    for (int c = b + 1; c < parsedInput.size(); c++) {
                        if (canFormSquare(parsedInput.get(a), parsedInput.get(b), parsedInput.get(c))) {
                            for (int d = c + 1; d < parsedInput.size(); d++) {
                                Location l1 = parsedInput.get(a);
                                Location l2 = parsedInput.get(b);
                                Location l3 = parsedInput.get(c);
                                Location l4 = parsedInput.get(d);
                                if (isSquare(l1, l2, l3, l4)) {
                                    squares++;
                                }
                            }
                        }
                    }
                }
            }
        }

        return squares;
    }

    private static List<Location> loadTrees(List<Location> parsedInput) {
        var trees = new ArrayList<Location>();


        return trees;
    }

    private static boolean canFormSquare(Location a, Location b) {
        int dx = Math.abs(a.x() - b.x());
        int dy = Math.abs(a.y() - b.y());
        if (dx == 0 && dy == 0) return false;
        if (dx == 0 || dy == 0) return true;
        return dx == dy;
    }

    private static boolean canFormSquare(Location a, Location b, Location c) {
        TreeSet<Integer> xs = new TreeSet<>(List.of(a.x(), b.x(), c.x()));
        TreeSet<Integer> ys = new TreeSet<>(List.of(a.y(), b.y(), c.y()));
        Set<Location> distinct = new HashSet<>(List.of(a, b, c));

        return xs.size() == 2 && ys.size() == 2
                && distinct.size() == 3
                && xs.last() - xs.first() == ys.last() - ys.first();
    }

    private boolean isSquare(Location l1, Location l2, Location l3, Location l4) {
        TreeSet<Integer> xs = new TreeSet<>();
        TreeSet<Integer> ys = new TreeSet<>();
        Set<Location> distinct = new HashSet<>();

        for (Location pt : new Location[]{l1, l2, l3, l4}) {
            xs.add(pt.x());
            ys.add(pt.y());
            distinct.add(pt);
        }

        return xs.size() == 2 && ys.size() == 2
                && distinct.size() == 4
                && xs.last() - xs.first() == ys.last() - ys.first();
    }

    @Override
    public Integer solve2(List<Location> parsedInput) {

        return 11;
    }

}
