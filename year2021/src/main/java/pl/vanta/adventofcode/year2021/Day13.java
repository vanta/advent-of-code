package pl.vanta.adventofcode.year2021;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import static java.util.Map.entry;

public class Day13 {
    // The puzzle's 4x6 font, plus the 5x5 square produced by the example input
    private static final Map<String, Character> GLYPHS = Map.ofEntries(
            glyph('A', ".##.", "#..#", "#..#", "####", "#..#", "#..#"),
            glyph('B', "###.", "#..#", "###.", "#..#", "#..#", "###."),
            glyph('C', ".##.", "#..#", "#...", "#...", "#..#", ".##."),
            glyph('E', "####", "#...", "###.", "#...", "#...", "####"),
            glyph('F', "####", "#...", "###.", "#...", "#...", "#..."),
            glyph('G', ".##.", "#..#", "#...", "#.##", "#..#", ".###"),
            glyph('H', "#..#", "#..#", "####", "#..#", "#..#", "#..#"),
            glyph('J', "..##", "...#", "...#", "...#", "#..#", ".##."),
            glyph('K', "#..#", "#.#.", "##..", "#.#.", "#.#.", "#..#"),
            glyph('L', "#...", "#...", "#...", "#...", "#...", "####"),
            glyph('O', "#####", "#...#", "#...#", "#...#", "#####"),
            glyph('P', "###.", "#..#", "#..#", "###.", "#...", "#..."),
            glyph('R', "###.", "#..#", "#..#", "###.", "#.#.", "#..#"),
            glyph('S', ".###", "#...", "#...", ".##.", "...#", "###."),
            glyph('U', "#..#", "#..#", "#..#", "#..#", "#..#", ".##."),
            glyph('Z', "####", "...#", "..#.", ".#..", "#...", "####")
    );

    public static Input parse(String input) {
        List<String> lines = input.lines().map(String::trim).toList();

        Set<Dot> dots = lines.stream()
                .filter(line -> line.contains(","))
                .map(line -> line.split(","))
                .map(parts -> new Dot(Integer.parseInt(parts[0]), Integer.parseInt(parts[1])))
                .collect(Collectors.toCollection(HashSet::new));

        List<Fold> folds = lines.stream()
                .filter(line -> line.startsWith("fold along "))
                .map(line -> line.substring("fold along ".length()).split("="))
                .map(parts -> new Fold(parts[0].charAt(0), Integer.parseInt(parts[1])))
                .toList();

        return new Input(dots, folds);
    }

    public static int solve(Input input) {
        return fold(input.dots(), input.folds().getFirst()).size();
    }

    public static String solve2(Input input) {
        Set<Dot> dots = input.dots();

        for (Fold fold : input.folds()) {
            dots = fold(dots, fold);
        }

        return read(dots);
    }

    // Mirrors every dot beyond the fold line onto the other side
    static Set<Dot> fold(Set<Dot> dots, Fold fold) {
        return dots.stream()
                .map(dot -> fold.orientation() == 'x'
                        ? new Dot(mirror(dot.x(), fold.value()), dot.y())
                        : new Dot(dot.x(), mirror(dot.y(), fold.value())))
                .collect(Collectors.toSet());
    }

    private static int mirror(int coordinate, int line) {
        return coordinate > line ? 2 * line - coordinate : coordinate;
    }

    // Letters are separated by columns without dots; each one is trimmed to its dots and looked up in GLYPHS
    static String read(Set<Dot> dots) {
        int minX = dots.stream().mapToInt(Dot::x).min().orElseThrow();
        int maxX = dots.stream().mapToInt(Dot::x).max().orElseThrow();
        int minY = dots.stream().mapToInt(Dot::y).min().orElseThrow();
        int maxY = dots.stream().mapToInt(Dot::y).max().orElseThrow();

        var result = new StringBuilder();
        List<String> letterRows = new ArrayList<>();

        for (int x = minX; x <= maxX + 1; x++) {
            int column = x;
            boolean empty = IntStream.rangeClosed(minY, maxY).noneMatch(y -> dots.contains(new Dot(column, y)));

            if (!empty) {
                if (letterRows.isEmpty()) {
                    IntStream.rangeClosed(minY, maxY).forEach(_ -> letterRows.add(""));
                }
                for (int y = minY; y <= maxY; y++) {
                    letterRows.set(y - minY, letterRows.get(y - minY) + (dots.contains(new Dot(x, y)) ? '#' : '.'));
                }
            } else if (!letterRows.isEmpty()) {
                String pattern = trim(letterRows);
                Character letter = GLYPHS.get(pattern);
                if (letter == null) {
                    throw new IllegalStateException("Unknown letter:\n" + pattern);
                }
                result.append(letter);
                letterRows.clear();
            }
        }

        return result.toString();
    }

    // Removes empty rows and columns around the dots and joins the rows with '\n'
    private static String trim(List<String> rows) {
        List<String> filled = rows.stream().filter(row -> row.contains("#")).toList();
        int first = filled.stream().mapToInt(row -> row.indexOf('#')).min().orElseThrow();
        int last = filled.stream().mapToInt(row -> row.lastIndexOf('#')).max().orElseThrow();

        return filled.stream()
                .map(row -> row.substring(first, last + 1))
                .collect(Collectors.joining("\n"));
    }

    private static Map.Entry<String, Character> glyph(char letter, String... rows) {
        return entry(trim(List.of(rows)), letter);
    }

    public record Input(Set<Dot> dots, List<Fold> folds) {
    }

    public record Fold(char orientation, int value) {
    }

    public record Dot(int x, int y) {
    }
}
