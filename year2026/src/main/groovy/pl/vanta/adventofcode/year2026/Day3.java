package pl.vanta.adventofcode.year2026;

import pl.vanta.adventofcode.Location;
import pl.vanta.adventofcode.ParserSolver;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

public class Day3 implements ParserSolver<List<Location>, Integer> {

    private static final char TREE = '#';

    @Override
    public int getDayNumber() {
        return 3;
    }

    @Override
    public List<Location> parse(String lines) {
        var rows = lines.split("\n");
        var trees = new ArrayList<Location>();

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
    public Integer solve(List<Location> trees) {
        var treeSet = new HashSet<>(trees);
        var squares = 0;

        for (var topLeft : trees) {
            for (var bottomRight : trees) {
                int size = bottomRight.x() - topLeft.x();

                if (size > 0 && bottomRight.y() - topLeft.y() == size
                        && treeSet.contains(new Location(topLeft.x(), bottomRight.y()))
                        && treeSet.contains(new Location(bottomRight.x(), topLeft.y()))) {
                    squares++;
                }
            }
        }

        return squares;
    }

    @Override
    public Integer solve2(List<Location> trees) {
        return 0;
    }
}
