package pl.vanta.adventofcode.year2026;

import pl.vanta.adventofcode.Location;
import pl.vanta.adventofcode.ParserSolver;
import pl.vanta.adventofcode.UnorderedPair;

import java.util.Map;
import java.util.stream.Stream;

import static java.lang.Integer.parseInt;
import static java.util.stream.Collectors.toMap;

public class Day7 implements ParserSolver<Map<String, Day7.LocationInstruction>, Location> {

    private static final String SHOVEL = "SHOVEL";
    private static final String X = "X";

    @Override
    public int getDayNumber() {
        return 7;
    }

    @Override
    public Map<String, Day7.LocationInstruction> parse(String lines) {
        return Stream.of(lines.split("\n"))
                .map(s -> s.split("is"))
                .collect(toMap(
                        a -> a[0].trim(),
                        a -> map(a[1].trim()),
                        CombinedLocation::new
                ));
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
    public Location solve(Map<String, Day7.LocationInstruction> input) {
        return input.get(SHOVEL).getLocation(input);
    }

    @Override
    public Location solve2(Map<String, Day7.LocationInstruction> input) {
        return input.get(X).getLocation(input);
    }

    public interface LocationInstruction {
        Location getLocation(Map<String, Day7.LocationInstruction> input);
    }

    public record ExactLocation(int x, int y) implements LocationInstruction {
        @Override
        public Location getLocation(Map<String, Day7.LocationInstruction> input) {
            return new Location(x, y);
        }
    }

    public record BetweenLocation(UnorderedPair<String> betweenLocation) implements LocationInstruction {
        @Override
        public Location getLocation(Map<String, LocationInstruction> input) {
            var l1 = input.get(betweenLocation.first()).getLocation(input);
            var l2 = input.get(betweenLocation.second()).getLocation(input);

            return new Location((l1.x() + l2.x()) / 2, (l1.y() + l2.y()) / 2);
        }
    }

    public record FromLocation(int dx, int dy, String from) implements LocationInstruction {
        @Override
        public Location getLocation(Map<String, LocationInstruction> input) {
            var l = input.get(from).getLocation(input);

            return new Location(l.x() + dx, l.y() + dy);
        }
    }

    public record CombinedLocation(LocationInstruction li1, LocationInstruction li2) implements LocationInstruction {
        @Override
        public Location getLocation(Map<String, LocationInstruction> input) {
            var l1 = li1.getLocation(input);
            var l2 = li2.getLocation(input);

            assert l1.x() == l2.x() && l1.y() == l2.y();

            return l1;
        }
    }
}