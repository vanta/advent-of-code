package pl.vanta.adventofcode.year2021;

import java.util.List;
import java.util.function.Predicate;
import java.util.stream.IntStream;
import java.util.stream.Stream;

import static java.lang.Integer.parseInt;
import static java.lang.Integer.signum;
import static java.lang.Math.abs;
import static java.lang.Math.max;

public class Day5 {
    private static final int SIZE = 1000;

    public static List<Line> parse(String input) {
        return input.lines()
                .map(line -> line.split("->"))
                .map(points -> new Line(Point.parse(points[0]), Point.parse(points[1])))
                .toList();
    }

    public static int solve(List<Line> lines) {
        return countIntersections(lines, Line::isHorizontalOrVertical);
    }

    public static int solve2(List<Line> lines) {
        return countIntersections(lines, line -> line.isHorizontalOrVertical() || line.isDiagonal());
    }

    private static int countIntersections(List<Line> lines, Predicate<Line> filter) {
        int[][] marked = new int[SIZE][SIZE];

        lines.stream()
                .filter(filter)
                .flatMap(Line::points)
                .forEach(point -> marked[point.x()][point.y()]++);

        int result = 0;
        for (int[] row : marked) {
            for (int count : row) {
                if (count > 1) {
                    result++;
                }
            }
        }

        return result;
    }

    public record Line(Point p1, Point p2) {
        boolean isHorizontalOrVertical() {
            return p1.y() == p2.y() || p1.x() == p2.x();
        }

        boolean isDiagonal() {
            return p1.x() - p1.y() == p2.x() - p2.y() || p1.x() + p1.y() == p2.x() + p2.y();
        }

        int length() {
            return max(abs(p1.x() - p2.x()), abs(p1.y() - p2.y()));
        }

        Stream<Point> points() {
            int dx = signum(p2.x() - p1.x());
            int dy = signum(p2.y() - p1.y());

            return IntStream.rangeClosed(0, length())
                    .mapToObj(i -> new Point(p1.x() + i * dx, p1.y() + i * dy));
        }
    }

    public record Point(int x, int y) {
        static Point parse(String s) {
            String[] parts = s.trim().split(",");

            return new Point(parseInt(parts[0]), parseInt(parts[1]));
        }
    }
}
