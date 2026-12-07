package pl.vanta.adventofcode.year2026;

import pl.vanta.adventofcode.Location;
import pl.vanta.adventofcode.ParserSolver;
import pl.vanta.adventofcode.UnorderedPair;

import java.util.*;
import java.util.stream.Stream;

import static java.lang.Integer.parseInt;
import static java.util.stream.Collectors.*;

public class Day7 implements ParserSolver<Set<Day7.Mapping>, Location> {

    private static final String SHOVEL = "SHOVEL";
    private static final String X = "X";

    @Override
    public int getDayNumber() {
        return 7;
    }

    @Override
    public Set<Day7.Mapping> parse(String lines) {
        return Stream.of(lines.split("\n"))
                .map(s -> s.split("is"))
                .map(a -> new Mapping(a[0].trim(), map(a[1].trim())))
                .collect(toSet());

    }

    private static Day7.LocationInstruction map(String str) {
        return switch (str) {
            case String s when str.startsWith("at") -> {
                var at = s.replace("at", "").trim().split(",");
                yield new ExactLocation(parseInt(at[0].trim()), parseInt(at[1].trim()));
            }
            case String s when str.contains("from") -> {
                var from = s.split("from");
                var c = from[0].trim().split(",");
                yield new FromLocation(parseInt(c[0]), parseInt(c[1]), from[1].trim());
            }
            case String s when str.contains("between") -> {
                var between = s.replace("between", "").trim().split("and");
                yield new BetweenLocation(UnorderedPair.of(between[0].trim(), between[1].trim()));
            }
            default -> throw new IllegalArgumentException("Invalid input: " + str);
        };
    }

    @Override
    public Location solve(Set<Day7.Mapping> input) {
        return find(input, SHOVEL).stream()
                .findFirst().orElseThrow()
                .getLocation(new Resolver(input))
                .orElseThrow();
    }

    @Override
    public Location solve2(Set<Day7.Mapping> input) {
        var moreInput = addMoreRules(input);
//        moreInput = addMoreRules2(moreInput);

        return find(moreInput, X).stream()
                .findFirst().orElseThrow()
                .getLocation(new Resolver(input))
                .orElseThrow();
    }

    private Set<Day7.Mapping> addMoreRules(Set<Mapping> input) {
        var rules = new HashSet<Day7.Mapping>();

        for (Mapping mapping : input) {
            rules.add(mapping);

            if (mapping.locationInstruction() instanceof BetweenLocation(UnorderedPair<String> bl)) {
                rules.add(new Mapping(bl.second(), new ReflectionLocation(mapping.name, bl.first())));
                rules.add(new Mapping(bl.first(), new ReflectionLocation(mapping.name, bl.second())));
            } else if (mapping.locationInstruction() instanceof FromLocation(int dx, int dy, String from)) {
                rules.add(new Mapping(from, new FromLocation(-dx, -dy, mapping.name)));
            }
        }

        return rules;
    }

    private static Set<LocationInstruction> find(Set<Mapping> input, String name) {
        return input.stream()
                .filter(m -> m.name().equals(name))
                .map(Mapping::locationInstruction)
                .collect(toSet());
    }

    public interface LocationInstruction {
        Optional<Location> getLocation(Resolver r);
    }

    public record ExactLocation(int x, int y) implements LocationInstruction {
        @Override
        public Optional<Location> getLocation(Resolver r) {
            return Optional.of(new Location(x, y));
        }
    }

    public record BetweenLocation(UnorderedPair<String> between) implements LocationInstruction {
        @Override
        public Optional<Location> getLocation(Resolver r) {
            return r.resolve(between.first()).flatMap(a ->
                    r.resolve(between.second()).map(b ->
                            new Location((a.x() + b.x()) / 2, (a.y() + b.y()) / 2)));
        }
    }

    public record FromLocation(int dx, int dy, String from) implements LocationInstruction {
        @Override
        public Optional<Location> getLocation(Resolver r) {
            return r.resolve(from)
                    .map(l -> new Location(l.x() + dx, l.y() + dy));
        }
    }

    public record ReflectionLocation(String mid, String other) implements LocationInstruction {
        public Optional<Location> getLocation(Resolver r) {
            return r.resolve(mid).flatMap(m ->
                    r.resolve(other).map(o ->
                            new Location(2 * m.x() - o.x(), 2 * m.y() - o.y())));
        }
    }

    public record Mapping(String name, LocationInstruction locationInstruction) {
    }

    public static final class Resolver {
        private final Map<String, List<LocationInstruction>> rules;
        private final Map<String, Location> solved = new HashMap<>();
        private final Set<String> inProgress = new HashSet<>();

        public Resolver(Set<Mapping> input) {
            rules = input.stream().collect(groupingBy(Mapping::name,
                    mapping(Mapping::locationInstruction, toList())));
        }

        Optional<Location> resolve(String name) {
            if (solved.containsKey(name)) return Optional.of(solved.get(name));
            if (!inProgress.add(name)) return Optional.empty();
            try {
                for (var i : rules.getOrDefault(name, List.of())) {
                    var l = i.getLocation(this);
                    if (l.isPresent()) {
                        solved.put(name, l.get());
                        return l;
                    }
                }
                return Optional.empty();
            } finally {
                inProgress.remove(name);
            }
        }
    }
}