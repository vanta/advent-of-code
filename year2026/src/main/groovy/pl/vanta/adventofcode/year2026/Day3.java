package pl.vanta.adventofcode.year2026;

import pl.vanta.adventofcode.Location;
import pl.vanta.adventofcode.ParserSolver;

import java.util.HashSet;
import java.util.Set;

public class Day3 implements ParserSolver<Set<Location>, Integer> {

    private static final char TREE = '#';

    @Override
    public int getDayNumber() {
        return 3;
    }

    @Override
    public Set<Location> parse(String lines) {
        var rows = lines.split("\n");
        var trees = new HashSet<Location>();

        for (int x = 0; x < rows.length; x++) {
            for (int y = 0; y < rows[x].length(); y++) {
                if (rows[x].charAt(y) == TREE) {
                    trees.add(new Location(x, y));
                }
            }
        }

        return trees;
    }

    @Override
    public Integer solve(Set<Location> trees) {
        var squares = 0;

        for (var topLeft : trees) {
            for (var bottomRight : trees) {
                int sizeX = bottomRight.x() - topLeft.x();
                int sizeY = bottomRight.y() - topLeft.y();

                if (sizeX > 0 && sizeY == sizeX
                        && trees.contains(new Location(topLeft.x(), bottomRight.y()))
                        && trees.contains(new Location(bottomRight.x(), topLeft.y()))) {
                    squares++;
                }
            }
        }

        return squares;
    }

    @Override
    public Integer solve2(Set<Location> trees) {
        var squares = 0;

        for (var a : trees) {
            for (var b : trees) {
                int dx = b.x() - a.x();
                int dy = b.y() - a.y();

                // a square's 4 directed sides are v, rot(v), -v, -rot(v):
                // exactly one of them has dx > 0 && dy >= 0, so each square is counted once
                if (dx > 0 && dy >= 0
                        && trees.contains(b.move(-dy, dx))
                        && trees.contains(a.move(-dy, dx))) {
                    squares++;
                }
            }
        }

        return squares;
    }
}
