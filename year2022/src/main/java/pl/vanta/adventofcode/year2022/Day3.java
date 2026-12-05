package pl.vanta.adventofcode.year2022;

import pl.vanta.adventofcode.ParserSolver;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Gatherers;

public class Day3 implements ParserSolver<List<String>, Integer> {
    private static final int GROUP_SIZE = 3;

    @Override
    public int getDayNumber() {
        return 3;
    }

    @Override
    public List<String> parse(String lines) {
        return lines.lines().toList();
    }

    @Override
    public Integer solve(List<String> parsedInput) {
        return parsedInput.stream()
                .map(rucksack -> {
                    int half = rucksack.length() / 2;
                    return List.of(rucksack.substring(0, half), rucksack.substring(half));
                })
                .mapToInt(Day3::commonItemValue)
                .sum();
    }

    @Override
    public Integer solve2(List<String> parsedInput) {
        return parsedInput.stream()
                .gather(Gatherers.windowFixed(GROUP_SIZE))
                .mapToInt(Day3::commonItemValue)
                .sum();
    }

    private static int commonItemValue(List<String> parts) {
        return getValue(getCommon(parts).iterator().next());
    }

    static Set<Character> getCommon(List<String> parts) {
        Set<Character> common = new HashSet<>(chars(parts.getFirst()));
        parts.forEach(part -> common.retainAll(chars(part)));
        return common;
    }

    private static Set<Character> chars(String s) {
        return s.chars()
                .mapToObj(c -> (char) c)
                .collect(Collectors.toSet());
    }

    static int getValue(char c) {
        if (Character.isLowerCase(c)) {
            return c - 'a' + 1;
        } else if (Character.isUpperCase(c)) {
            return c - 'A' + 27;
        } else {
            return -1;
        }
    }
}
