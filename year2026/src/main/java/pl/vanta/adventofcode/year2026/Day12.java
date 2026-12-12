package pl.vanta.adventofcode.year2026;

import pl.vanta.adventofcode.ParserSolver;

import java.util.List;

import static java.util.stream.Gatherers.windowFixed;

public class Day12 implements ParserSolver<List<Day12.Room>, Long> {

    @Override
    public int getDayNumber() {
        return 12;
    }

    @Override
    public List<Day12.Room> parse(String input) {
        var list = input.lines().toList();

        var size = 1 + (int) list.stream().skip(1).takeWhile(l -> !l.startsWith("Room")).count();
        var mapSize = (size - 5) / 2;

        return input.lines()
                .gather(windowFixed(size))
                .map(strings -> room(strings, mapSize))
                .toList();
    }

    private Room room(List<String> strings, int mapSize) {
        var name = strings.getFirst().charAt(6);
        var recursive = strings.stream()
                .skip(2)
                .limit(mapSize)
                .map(String::toCharArray)
                .toArray(char[][]::new);
        var mundane = strings.stream()
                .skip(2 + mapSize + 1)
                .limit(mapSize)
                .map(String::toCharArray)
                .map(this::toBooleans)
                .toArray(boolean[][]::new);

        return new Room(name, recursive, mundane);
    }

    private boolean[] toBooleans(char[] chars) {
        boolean[] result = new boolean[chars.length];
        for (int i = 0; i < chars.length; i++) {
            result[i] = chars[i] == '.';
        }
        return result;
    }

    @Override
    public Long solve(List<Day12.Room> input) {
        return 0L;
    }

    @Override
    public Long solve2(List<Day12.Room> input) {
        return 0L;
    }

    public record Room(char name, char[][] recursive, boolean[][] mundane) {
    }

    public record RoomDistances(char name, int td, int lr, int tl, int tr, int bl, int br) {}
}
