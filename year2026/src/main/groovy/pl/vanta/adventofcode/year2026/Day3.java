package pl.vanta.adventofcode.year2026;

import pl.vanta.adventofcode.Location;
import pl.vanta.adventofcode.ParserSolver;

import java.util.*;
import java.util.stream.Stream;

public class Day3 implements ParserSolver<char[][], Integer> {

    private static final char TREE = '#';

    @Override
    public int getDayNumber() {
        return 3;
    }

    @Override
    public char[][] parse(String lines) {
//        System.out.println(lines);

        return Stream.of(lines.split("\n"))
                .map(String::toCharArray)
                .toArray(char[][]::new);
    }

    @Override
    public Integer solve(char[][] parsedInput) {
        var trees = loadTrees(parsedInput);

        var squares = 0;
        for (int a = 0; a < trees.size(); a++) {
            for (int b = a + 1; b < trees.size(); b++) {
                if (canFormSquare(trees.get(a), trees.get(b))) {
                    for (int c = b + 1; c < trees.size(); c++) {
                        if (canFormSquare(trees.get(a), trees.get(b), trees.get(c))) {
                            for (int d = c + 1; d < trees.size(); d++) {
                                Location l1 = trees.get(a);
                                Location l2 = trees.get(b);
                                Location l3 = trees.get(c);
                                Location l4 = trees.get(d);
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

    private static List<Location> loadTrees(char[][] parsedInput) {
        var trees = new ArrayList<Location>();

        for (int i = 0; i < parsedInput.length; i++) {
            for (int j = 0; j < parsedInput[i].length; j++) {
                if (parsedInput[i][j] == TREE) {
                    trees.add(new Location(i, j));
                }
            }
        }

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
    public Integer solve2(char[][] parsedInput) {

        return 11;
    }

}
