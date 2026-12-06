package pl.vanta.adventofcode.year2026;

import pl.vanta.adventofcode.ParserSolver;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.stream.Stream;

import static com.google.common.collect.Sets.union;
import static java.lang.Integer.parseInt;
import static java.util.Arrays.stream;
import static java.util.stream.Collectors.toSet;

public class Day6 implements ParserSolver<Set<Day6.Light>, Integer> {

    @Override
    public int getDayNumber() {
        return 6;
    }

    @Override
    public Set<Day6.Light> parse(String lines) {
        return Stream.of(lines.split("\n"))
                .map(s -> s.split("-"))
                .map(a -> new Light(
                        parseInt(a[0]),
                        stream(a[1].split(",")).map(Integer::parseInt).collect(toSet())))
                .collect(toSet());
    }

    @Override
    public Integer solve(Set<Day6.Light> input) {
        var all = new HashMap<Integer, Set<Integer>>();

        for (Day6.Light light : input) {
            all.merge(light.number, light.neighbours, (s1, s2) -> new HashSet<>(union(s1, s2)));

            for (Integer neighbour : light.neighbours) {
                all.merge(neighbour, Set.of(light.number), (s1, s2) -> new HashSet<>(union(s1, s2)));
            }
        }

        var outer = outer(all);

        var result = aaaa(all, new HashSet<>(outer));

        return result.stream().findFirst().get();
    }

    private Set<Integer> aaaa(Map<Integer, Set<Integer>> all, Set<Integer> excluded) {
        if (all.size() == 1) {
            return all.keySet();
        }

        excluded.forEach(all::remove);

        var newExcluded = all.entrySet().stream()
                .filter(e -> e.getValue().stream().anyMatch(excluded::contains))
                .map(Map.Entry::getKey)
                .collect(toSet());

        return aaaa(all, newExcluded);
    }

    private Set<Integer> outer(Map<Integer, Set<Integer>> all) {
        return all.entrySet().stream()
                .filter(e -> e.getValue().size() != 4)
                .map(Map.Entry::getKey)
                .collect(toSet());
    }

    @Override
    public Integer solve2(Set<Day6.Light> input) {


        return 0;
    }

    public record Light(int number, Set<Integer> neighbours) {

    }
}