package pl.vanta.adventofcode.year2021;

import java.util.HashMap;
import java.util.List;
import java.util.LongSummaryStatistics;
import java.util.Map;

public class Day14 {
    public static Input parse(String input) {
        List<String> lines = input.lines().map(String::trim).toList();
        Map<String, Character> rules = new HashMap<>();

        // "CH -> B"
        for (String line : lines.subList(2, lines.size())) {
            rules.put(line.substring(0, 2), line.charAt(6));
        }

        return new Input(lines.getFirst(), rules);
    }

    public static long solve(Input input) {
        return frequencyDiff(input, 10);
    }

    public static long solve2(Input input) {
        return frequencyDiff(input, 40);
    }

    // Tracks counts of adjacent pairs and of elements; the polymer itself grows too fast to build
    private static long frequencyDiff(Input input, int steps) {
        String template = input.template();
        Map<String, Long> pairs = new HashMap<>();
        Map<Character, Long> elements = new HashMap<>();

        for (int i = 0; i < template.length(); i++) {
            elements.merge(template.charAt(i), 1L, Long::sum);
            if (i + 1 < template.length()) {
                pairs.merge(template.substring(i, i + 2), 1L, Long::sum);
            }
        }

        for (int step = 0; step < steps; step++) {
            Map<String, Long> newPairs = new HashMap<>();

            pairs.forEach((pair, count) -> {
                Character inserted = input.rules().get(pair);

                if (inserted == null) {
                    newPairs.merge(pair, count, Long::sum);
                } else {
                    elements.merge(inserted, count, Long::sum);
                    newPairs.merge("" + pair.charAt(0) + inserted, count, Long::sum);
                    newPairs.merge("" + inserted + pair.charAt(1), count, Long::sum);
                }
            });

            pairs = newPairs;
        }

        LongSummaryStatistics stats = elements.values().stream()
                .mapToLong(Long::longValue)
                .summaryStatistics();

        return stats.getMax() - stats.getMin();
    }

    public record Input(String template, Map<String, Character> rules) {
    }
}
