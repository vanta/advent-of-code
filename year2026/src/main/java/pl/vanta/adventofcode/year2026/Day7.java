package pl.vanta.adventofcode.year2026;

import pl.vanta.adventofcode.Location;
import pl.vanta.adventofcode.ParserSolver;
import pl.vanta.adventofcode.UnorderedPair;

import java.util.Set;
import java.util.stream.Stream;

import static java.lang.Integer.parseInt;
import static java.util.stream.Collectors.toSet;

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
        return find(input, SHOVEL).locationInstruction().getLocation(input);
    }

    @Override
    public Location solve2(Set<Day7.Mapping> input) {
        return find(input, X).locationInstruction().getLocation(input);
    }

    private static Mapping find(Set<Mapping> input, String name) {
        return input.stream()
                .filter(m -> m.name().equals(name))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Invalid input: " + name));
    }

    public interface LocationInstruction {
        Location getLocation(Set<Mapping> input);
    }

    public record ExactLocation(int x, int y) implements LocationInstruction {
        @Override
        public Location getLocation(Set<Mapping> input) {
            return new Location(x, y);
        }
    }

    public record BetweenLocation(UnorderedPair<String> betweenLocation) implements LocationInstruction {
        @Override
        public Location getLocation(Set<Mapping> input) {
            var l1 = find(input, betweenLocation.first()).locationInstruction().getLocation(input);
            var l2 = find(input, betweenLocation.second()).locationInstruction().getLocation(input);

            return new Location((l1.x() + l2.x()) / 2, (l1.y() + l2.y()) / 2);
        }
    }

    public record FromLocation(int dx, int dy, String from) implements LocationInstruction {
        @Override
        public Location getLocation(Set<Mapping> input) {
            var l = find(input, from).locationInstruction().getLocation(input);

            return new Location(l.x() + dx, l.y() + dy);
        }
    }

    public record Mapping(String name, LocationInstruction locationInstruction) {
    }
}