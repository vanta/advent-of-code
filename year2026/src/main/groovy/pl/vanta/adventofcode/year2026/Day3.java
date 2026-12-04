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
        var squares = new HashSet<Square>();
        for (int a = 0; a < parsedInput.size(); a++) {
            for (int b = a + 1; b < parsedInput.size(); b++) {
                var l1 = parsedInput.get(a);
                var l2 = parsedInput.get(b);

                if (canFormSquare(l1, l2)) {
                    int dx = l1.x() - l2.x();
                    int dy = l1.y() - l2.y();

                    Location missign1, missing2;

                    if (dy == 0) { // horizontal side
                        int s = Math.abs(dx);
                        missign1 = new Location(l1.x(), l1.y() + s);
                        missing2 = new Location(l2.x(), l2.y() + s);

                        if (parsedInput.contains(missign1) && parsedInput.contains(missing2)) {
                            squares.add(new Square(Set.of(l1, l2, missign1, missing2)));
                        }

                        missign1 = new Location(l1.x(), l1.y() - s);
                        missing2 = new Location(l2.x(), l2.y() - s);

                        if (parsedInput.contains(missign1) && parsedInput.contains(missing2)) {
                            squares.add(new Square(Set.of(l1, l2, missign1, missing2)));
                        }
                    } else if (dx == 0) { // vertical side
                        int s = Math.abs(dy);
                        missign1 = new Location(l1.x() + s, l1.y());
                        missing2 = new Location(l2.x() + s, l2.y());

                        if (parsedInput.contains(missign1) && parsedInput.contains(missing2)) {
                            squares.add(new Square(Set.of(l1, l2, missign1, missing2)));
                        }

                        missign1 = new Location(l1.x() - s, l1.y());
                        missing2 = new Location(l2.x() - s, l2.y());

                        if (parsedInput.contains(missign1) && parsedInput.contains(missing2)) {
                            squares.add(new Square(Set.of(l1, l2, missign1, missing2)));
                        }
                    } else if (Math.abs(dx) == Math.abs(dy)) {  // diagonal
                        missign1 = new Location(l1.x(), l2.y());
                        missing2 = new Location(l2.x(), l1.y());

                        if (parsedInput.contains(missign1) && parsedInput.contains(missing2)) {
                            squares.add(new Square(Set.of(l1, l2, missign1, missing2)));
                        }
                    }
                }
            }
        }

        return squares.size();
    }

    private static Location missingCorner(Location a, Location b, Location c) {
        return new Location(a.x() ^ b.x() ^ c.x(), a.y() ^ b.y() ^ c.y());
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

    private boolean isSquare2(Location l1, Location l2, Location l3, Location l4) {
        return Stream.of(
                        l1.distanceSquared(l2),
                        l1.distanceSquared(l3),
                        l1.distanceSquared(l4),
                        l2.distanceSquared(l3),
                        l2.distanceSquared(l4),
                        l3.distanceSquared(l4)
                )
                .distinct()
                .count() == 2;
    }

    @Override
    public Integer solve2(List<Location> parsedInput) {
        var squares = 0;


        return squares;
    }

    private record Square(Set<Location> corners) {
    }
}
