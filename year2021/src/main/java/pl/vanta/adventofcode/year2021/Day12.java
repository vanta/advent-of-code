package pl.vanta.adventofcode.year2021;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class Day12 {
    private static final String START = "start";
    private static final String END = "end";

    public static List<Connection> parse(String input) {
        return input.lines()
                .map(line -> line.trim().split("-"))
                .map(parts -> new Connection(parts[0], parts[1]))
                .toList();
    }

    public static int solve(List<Connection> input) {
        return countPaths(buildGraph(input), START, new HashSet<>(), false);
    }

    public static long solve2(List<Connection> input) {
        return countPaths(buildGraph(input), START, new HashSet<>(), true);
    }

    private static Map<String, List<String>> buildGraph(List<Connection> connections) {
        Map<String, List<String>> graph = new HashMap<>();

        for (Connection connection : connections) {
            graph.computeIfAbsent(connection.from(), _ -> new ArrayList<>()).add(connection.to());
            graph.computeIfAbsent(connection.to(), _ -> new ArrayList<>()).add(connection.from());
        }

        return graph;
    }

    // Small caves on the current path are in visitedSmall; one of them may be entered again while canRevisit is true
    private static int countPaths(Map<String, List<String>> graph, String cave, Set<String> visitedSmall, boolean canRevisit) {
        if (cave.equals(END)) {
            return 1;
        }

        boolean small = isSmall(cave);
        boolean added = small && visitedSmall.add(cave);
        int paths = 0;

        for (String next : graph.get(cave)) {
            if (next.equals(START)) {
                continue;
            }

            if (!visitedSmall.contains(next)) {
                paths += countPaths(graph, next, visitedSmall, canRevisit);
            } else if (canRevisit) {
                paths += countPaths(graph, next, visitedSmall, false);
            }
        }

        if (added) {
            visitedSmall.remove(cave);
        }

        return paths;
    }

    private static boolean isSmall(String cave) {
        return cave.equals(cave.toLowerCase());
    }

    public record Connection(String from, String to) {
    }
}
