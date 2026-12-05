package pl.vanta.adventofcode.year2022;

import pl.vanta.adventofcode.ParserSolver;

import java.util.List;

public class Day2 implements ParserSolver<List<Day2.Round>, Integer> {
    @Override
    public int getDayNumber() {
        return 2;
    }

    @Override
    public List<Round> parse(String lines) {
        return lines.lines()
                .map(line -> line.split(" "))
                .map(parts -> new Round(parts[0], parts[1]))
                .toList();
    }

    @Override
    public Integer solve(List<Round> parsedInput) {
        return parsedInput.stream()
                .mapToInt(round -> map(round.second()).points(map(round.first())))
                .sum();
    }

    @Override
    public Integer solve2(List<Round> parsedInput) {
        return parsedInput.stream()
                .mapToInt(round -> {
                    var opponent = map(round.first());
                    return figureOut(opponent, mapResult(round.second())).points(opponent);
                })
                .sum();
    }

    static RockPaperScissors map(String s) {
        return switch (s) {
            case "A", "X" -> RockPaperScissors.ROCK;
            case "B", "Y" -> RockPaperScissors.PAPER;
            case "C", "Z" -> RockPaperScissors.SCISSORS;
            default -> throw new IllegalArgumentException("Unknown shape: " + s);
        };
    }

    static Result mapResult(String s) {
        return switch (s) {
            case "X" -> Result.LOSE;
            case "Y" -> Result.DRAW;
            case "Z" -> Result.WIN;
            default -> throw new IllegalArgumentException("Unknown result: " + s);
        };
    }

    static RockPaperScissors figureOut(RockPaperScissors opponent, Result expectedResult) {
        return switch (expectedResult) {
            case DRAW -> opponent;
            case WIN -> RockPaperScissors.values()[opponent.loseTo];
            case LOSE -> RockPaperScissors.values()[opponent.winsOver];
        };
    }

    record Round(String first, String second) {
    }

    enum Result {
        LOSE, DRAW, WIN
    }

    enum RockPaperScissors {
        ROCK(2, 1), PAPER(0, 2), SCISSORS(1, 0);

        private final int winsOver;
        private final int loseTo;

        RockPaperScissors(int winsOver, int loseTo) {
            this.winsOver = winsOver;
            this.loseTo = loseTo;
        }

        int points(RockPaperScissors opponent) {
            return ordinal() + 1 + resultPoints(opponent);
        }

        Result result(RockPaperScissors opponent) {
            if (this == opponent) {
                return Result.DRAW;
            } else if (winsOver == opponent.ordinal()) {
                return Result.WIN;
            } else {
                return Result.LOSE;
            }
        }

        private int resultPoints(RockPaperScissors opponent) {
            return switch (result(opponent)) {
                case WIN -> 6;
                case DRAW -> 3;
                case LOSE -> 0;
            };
        }
    }
}
