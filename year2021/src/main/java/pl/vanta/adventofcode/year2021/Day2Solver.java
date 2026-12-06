package pl.vanta.adventofcode.year2021;

import java.util.List;

public class Day2Solver {
    public static int solve(List<Command> input) {
        int forward = sum(input, "forward");
        int depth = sum(input, "down") - sum(input, "up");

        return forward * depth;
    }

    public static int solve2(List<Command> input) {
        var position = new Position(0, 0, 0);

        for (Command command : input) {
            position = position.apply(command);
        }

        return position.forward() * position.depth();
    }

    private static int sum(List<Command> input, String direction) {
        return input.stream()
                .filter(command -> command.direction().equals(direction))
                .mapToInt(Command::value)
                .sum();
    }

    public record Command(String direction, int value) {
    }

    record Position(int forward, int depth, int aim) {
        Position apply(Command command) {
            int value = command.value();

            return switch (command.direction()) {
                case "forward" -> new Position(forward + value, depth + aim * value, aim);
                case "up" -> new Position(forward, depth, aim - value);
                case "down" -> new Position(forward, depth, aim + value);
                default -> throw new IllegalArgumentException("Unknown direction: " + command.direction());
            };
        }
    }
}
