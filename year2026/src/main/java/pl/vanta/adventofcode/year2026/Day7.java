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
                .map(s -> s.split(" is ", 2))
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
        return new Resolver(input).resolve(SHOVEL).orElseThrow();
    }

    @Override
    public Location solve2(Set<Day7.Mapping> input) {
        var all = addMoreRules(input);
        all.addAll(deriveRules(all));

        return new Resolver(all).resolve(X).orElseThrow();
    }

    private Set<Mapping> addMoreRules(Set<Mapping> input) {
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
        @Override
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

        Resolver(Set<Mapping> input) {
            rules = input.stream().collect(groupingBy(Mapping::name,
                    mapping(Mapping::locationInstruction, toList())));
        }

        Optional<Location> resolve(String name) {
            if (solved.containsKey(name)) return Optional.of(solved.get(name));
            if (!inProgress.add(name)) return Optional.empty();       // cycle: this path gives nothing

            for (var i : rules.getOrDefault(name, List.of())) {
                var l = i.getLocation(this);
                if (l.isPresent()) {
                    solved.put(name, l.get());
                    inProgress.remove(name);
                    return l;
                }
            }
            inProgress.remove(name);
            return Optional.empty();
        }
    }

    private static Set<Mapping> deriveRules(Set<Mapping> input) {
        var groups = new OffsetGroups();
        var betweens = new ArrayList<String[]>();              // {M, A, B}
        for (var m : input) {
            switch (m.locationInstruction()) {
                case FromLocation f -> groups.union(m.name(), f.from(), new Location(f.dx(), f.dy()));
                case BetweenLocation b ->
                        betweens.add(new String[]{m.name(), b.between().first(), b.between().second()});
                default -> {
                }
            }
        }

        var derived = new LinkedHashSet<Mapping>();
        boolean changed = true;
        while (changed) {
            changed = false;
            var samePair = new HashMap<List<String>, Object[]>();   // rule 5: {M, s}
            var sameMidEnd = new HashMap<List<String>, Object[]>(); // rule 6: {Y, k}

            for (var t : betweens) {
                String M = t[0], A = t[1], B = t[2];
                var fM = groups.find(M);
                var fA = groups.find(A);
                var fB = groups.find(B);

                // rule 3: A, B in one group  ->  M = A + (B - A)/2
                if (fA.root().equals(fB.root()))
                    changed |= link(groups, derived, M, A, half(fB.off().minus(fA.off())));

                // rule 4: M in the group of A (or B)  ->  other end = A + 2(M - A)
                if (fM.root().equals(fA.root()))
                    changed |= link(groups, derived, B, A, fM.off().minus(fA.off()).times(2));
                if (fM.root().equals(fB.root()))
                    changed |= link(groups, derived, A, B, fM.off().minus(fB.off()).times(2));

                // rule 5: same endpoint pair  ->  2M = rootA + rootB + s,  s = oA + oB
                //   M - M2 = (s - s2)/2   (halve only the difference, so everything stays int)
                var pair = fA.root().compareTo(fB.root()) <= 0
                        ? List.of(fA.root(), fB.root()) : List.of(fB.root(), fA.root());
                var s = fA.off().plus(fB.off());
                var prev5 = samePair.putIfAbsent(pair, new Object[]{M, s});
                if (prev5 != null)
                    changed |= link(groups, derived, M, (String) prev5[0], half(s.minus((Location) prev5[1])));

                // rule 6: same midpoint + one shared endpoint
                //   2M = X + Y  ->  Y = (2*rootM - rootX) + k,  k = 2*oM - oX
                for (var xy : List.of(new String[]{A, B}, new String[]{B, A})) {
                    var fX = groups.find(xy[0]);
                    var key = List.of(fM.root(), fX.root());
                    var k = fM.off().times(2).minus(fX.off());
                    var prev6 = sameMidEnd.putIfAbsent(key, new Object[]{xy[1], k});
                    if (prev6 != null)
                        changed |= link(groups, derived, xy[1], (String) prev6[0], k.minus((Location) prev6[1]));
                }
            }
        }
        return derived;
    }

    /**
     * Records a = b + d; if it is new, emits it as two From rules.
     */
    private static boolean link(OffsetGroups g, Set<Mapping> out, String a, String b, Location d) {
        if (!g.union(a, b, d)) return false;
        out.add(new Mapping(a, new FromLocation(d.x(), d.y(), b)));
        out.add(new Mapping(b, new FromLocation(-d.x(), -d.y(), a)));
        return true;
    }

    /**
     * Exact halving; an odd value would mean a point between grid cells.
     */
    private static Location half(Location d) {
        if (d.x() % 2 != 0 || d.y() % 2 != 0) throw new IllegalStateException("Odd offset: " + d);
        return new Location(d.x() / 2, d.y() / 2);
    }

    /**
     * Weighted union-find: each name = root + offset.
     */
    static final class OffsetGroups {
        record Found(String root, Location off) {
        }

        private final Map<String, String> parent = new HashMap<>();
        private final Map<String, Location> offset = new HashMap<>();   // name = parent + offset

        Found find(String v) {
            parent.putIfAbsent(v, v);
            offset.putIfAbsent(v, Location.ZERO);
            var p = parent.get(v);
            if (p.equals(v)) return new Found(v, Location.ZERO);
            var f = find(p);
            parent.put(v, f.root());
            offset.put(v, offset.get(v).plus(f.off()));
            return new Found(f.root(), offset.get(v));
        }

        /**
         * a = b + d. Returns false if already known (throws if contradictory).
         */
        boolean union(String a, String b, Location d) {
            var fa = find(a);
            var fb = find(b);
            if (fa.root().equals(fb.root())) {
                if (!fa.off().equals(fb.off().plus(d)))
                    throw new IllegalStateException("Contradiction: " + a + " vs " + b);
                return false;
            }
            parent.put(fa.root(), fb.root());
            offset.put(fa.root(), fb.off().plus(d).minus(fa.off()));
            return true;
        }
    }
}