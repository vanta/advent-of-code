package pl.vanta.adventofcode.year2026;

import pl.vanta.adventofcode.Location;
import pl.vanta.adventofcode.ParserSolver;

import java.util.HashSet;
import java.util.Set;
import java.util.stream.Stream;

public class Day3 implements ParserSolver<char[][], Integer> {

    public static final char TREE = '#';

    @Override
    public int getDayNumber() {
        return 3;
    }

    @Override
    public char[][] parse(String lines) {
        return Stream.of(lines.split("\n"))
                .map(String::toCharArray)
                .toArray(char[][]::new);
    }

    @Override
    public Integer solve(char[][] parsedInput) {
        var trees = loadTrees(parsedInput);


        return 11;
    }

    private static Set<Location> loadTrees(char[][] parsedInput) {
        var trees = new HashSet<Location>();

        for (int i = 0; i < parsedInput.length; i++) {
            for (int j = 0; j < parsedInput[i].length; j++) {
                if (parsedInput[i][j] == TREE) {
                    trees.add(new Location(i, j));
                }
            }
        }

        return trees;
    }

    private boolean isSquare(Location l1, Location l2, Location l3, Location l4) {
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
    public Integer solve2(char[][] parsedInput) {

        return 11;
    }


}
