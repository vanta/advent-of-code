package pl.vanta.adventofcode.year2026;

import pl.vanta.adventofcode.ParserSolver;

import java.util.HashSet;
import java.util.List;
import java.util.stream.Stream;

import static java.lang.Integer.parseInt;
import static java.lang.Integer.toOctalString;

public class Day5 implements ParserSolver<List<Day5.Button>, Integer> {

    @Override
    public int getDayNumber() {
        return 5;
    }

    @Override
    public List<Day5.Button> parse(String lines) {
        return Stream.of(lines.split(" "))
                .map(s -> s.substring(1, s.length() - 1))
                .map(Day5::map)
                .toList();
    }

    private static Button map(String str) {
        return switch (str) {
            case "bksp" -> new RemoveRight();
            case "oct" -> new Octal();
            case String s when str.contains("->") ->
                    new Replace(parseInt(s.substring(0, 1)), parseInt(s.substring(s.length() - 1)));
            case String s when str.startsWith("/") -> new Divide(parseInt(s.substring(1)));
            case String s when str.startsWith("*") -> new Multiply(parseInt(s.substring(1)));
            default -> new Append(parseInt(str));
        };
    }

    @Override
    public Integer solve(List<Day5.Button> parsedInput) {

        var values = new HashSet<Integer>();

        for (int x = 0; x < parsedInput.size(); x++) {
            for (int y = 0; y < parsedInput.size(); y++) {
                for (int z = 0; z < parsedInput.size(); z++) {
                    var b1 = parsedInput.get(x);
                    var b2 = parsedInput.get(y);
                    var b3 = parsedInput.get(z);

                    values.add(evaluate(b1));
                    values.add(evaluate(b2));
                    values.add(evaluate(b3));

                    values.add(evaluate(b1, b2));
                    values.add(evaluate(b2, b1));
                    values.add(evaluate(b2, b3));
                    values.add(evaluate(b3, b2));
                    values.add(evaluate(b1, b3));
                    values.add(evaluate(b3, b1));

                    values.add(evaluate(b1, b2, b3));
                    values.add(evaluate(b1, b3, b2));
                    values.add(evaluate(b2, b1, b3));
                    values.add(evaluate(b2, b3, b1));
                    values.add(evaluate(b3, b1, b2));
                    values.add(evaluate(b3, b2, b1));
                }
            }
        }

        return values.stream()
                .reduce(0, Integer::sum);
    }

    private int evaluate(Button b1) {
        return b1.press(0);
    }

    private int evaluate(Button b1, Button b2) {
        return b2.press(b1.press(0));
    }

    private int evaluate(Button b1, Button b2, Button b3) {
        return b3.press(b2.press(b1.press(0)));
    }

    @Override
    public Integer solve2(List<Day5.Button> parsedInput) {


        return 0;
    }

    public interface Button {
        int press(int currentValue);
    }

    record Append(int number) implements Button {
        @Override
        public int press(int currentValue) {
            return currentValue == 0
                    ? number
                    : parseInt(String.valueOf(currentValue) + number);

        }
    }

    record Multiply(int number) implements Button {
        @Override
        public int press(int currentValue) {
            return currentValue * number;
        }
    }

    record Divide(int number) implements Button {
        @Override
        public int press(int currentValue) {
            return currentValue / number;
        }
    }

    record Replace(int oldOne, int newOne) implements Button {
        @Override
        public int press(int currentValue) {
            return parseInt(String.valueOf(currentValue).replace("" + oldOne, "" + newOne));
        }
    }

    record Octal() implements Button {
        @Override
        public int press(int currentValue) {
            return parseInt(toOctalString(currentValue));
        }
    }

    record RemoveRight() implements Button {
        @Override
        public int press(int currentValue) {
            String s = String.valueOf(currentValue);

            return s.length() == 1
                    ? 0
                    : parseInt(s.substring(0, s.length() - 1));
        }
    }
}
