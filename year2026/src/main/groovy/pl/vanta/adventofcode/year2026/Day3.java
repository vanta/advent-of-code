package pl.vanta.adventofcode.year2026;

import pl.vanta.adventofcode.Location;
import pl.vanta.adventofcode.ParserSolver;

import java.util.*;
import java.util.stream.Stream;

public class Day3 implements ParserSolver<char[][], Integer> {

    public static final char TREE = '#';

    @Override
    public int getDayNumber() {
        return 3;
    }

    @Override
    public char[][] parse(String lines) {
        System.out.println(lines);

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
                for (int c = b + 1; c < trees.size(); c++) {
                    for (int d = c + 1; d < trees.size(); d++) {
                        Location l1 = trees.get(a);
                        Location l2 = trees.get(b);
                        Location l3 = trees.get(c);
                        Location l4 = trees.get(d);
                        if (isSquare(l1, l2, l3, l4)) {
                            System.out.printf("%s, %s, %s, %s can for ma square%n", l1, l2, l3, l4);
                            squares++;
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
