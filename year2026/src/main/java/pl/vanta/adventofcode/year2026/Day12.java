package pl.vanta.adventofcode.year2026;

import pl.vanta.adventofcode.Location;
import pl.vanta.adventofcode.ParserSolver;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

import static java.util.function.Function.identity;
import static java.util.stream.Collectors.toMap;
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
        var roomMetrics = input.stream()
                .map(this::map)
                .collect(toMap(RoomMetrics::name, identity()));

        var roomTemplates = input.stream()
                .collect(toMap(Room::name, Room::recursive));

        char[][] start = roomTemplates.get('T');
        var roomsExpanded = start;

        for(int x = 0; x < 8; x++) {
            roomsExpanded = expand(roomsExpanded, roomTemplates, start.length);
        }

        return 0L;
    }

    private char[][] expand(char[][] template, Map<Character, char[][]> roomTemplates, int size) {
        var result = new char[template.length * size][template[0].length * size];

        for (int i = 0; i < template.length; i++) {
            for (int j = 0; j < template[0].length; j++) {
                var t = template[i][j];

                var templateToPut = roomTemplates.get(t);

                for (int k = 0; k < size; k++) {
                    for (int l = 0; l < size; l++) {
                        result[i * size + k][j * size + l] = templateToPut[k][l];
                    }
                }
            }
        }

        return result;
    }

    private RoomMetrics map(Room room) {
        var mid = room.mundane().length / 2;

        var top = new Location(0, mid);
        var bottom = new Location(room.mundane().length - 1, mid);
        var left = new Location(mid, 0);
        var right = new Location(mid, room.mundane().length - 1);

        return new RoomMetrics(room.name(),
                dist(room.mundane(), top, bottom),
                dist(room.mundane(), left, right),
                dist(room.mundane(), top, left),
                dist(room.mundane(), top, right),
                dist(room.mundane(), bottom, left),
                dist(room.mundane(), bottom, right)
        );
    }

    private int dist(boolean[][] room, Location from, Location to) {
        var queue = new LinkedList<Location>();
        queue.add(from);

        int[][] dist = emptyDist(room.length, room[0].length);
        dist[from.x()][from.y()] = 1;

        while (!queue.isEmpty()) {
            var l = queue.poll();

            if (l.equals(to)) {
                return dist[l.x()][l.y()];
            }

            l.neighboursWithinRange(room.length, room[0].length)
                    .stream()
                    .filter(n -> room[n.x()][n.y()])
                    .filter(n -> dist[n.x()][n.y()] == -1)
                    .forEach(n -> {
                        dist[n.x()][n.y()] = dist[l.x()][l.y()] + 1;
                        queue.add(n);
                    });
        }

        return -1;
    }

    private int[][] emptyDist(int x, int y) {
        int[][] arr = new int[x][y];

        for (int[] r : arr)
            Arrays.fill(r, -1);

        return arr;
    }

    @Override
    public Long solve2(List<Day12.Room> input) {
        return 0L;
    }

    public record Room(char name, char[][] recursive, boolean[][] mundane) {
    }

    private record RoomMetrics(char name, int tb, int lr, int tl, int tr, int bl, int br) {
    }
}
